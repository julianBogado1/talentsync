package ar.edu.itba.paw.persistence;

import ar.edu.itba.paw.models.*;
import ar.edu.itba.paw.models.RoomReservation;
import ar.edu.itba.paw.services.RoomService;
import ar.edu.itba.paw.services.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import javax.persistence.TypedQuery;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Primary
@Repository
public class ReservationHibernateDao implements ReservationDao{

    private static final Logger LOGGER = LoggerFactory.getLogger(ReservationHibernateDao.class);

    @PersistenceContext
    private EntityManager entityManager;

    // tested
    @Override
    public Reservation create(long roomId, long userId, LocalDateTime timeFrom, LocalDateTime timeTo) {
        Room room = entityManager.getReference(Room.class, roomId);
        User user = entityManager.getReference(User.class, userId);
        Reservation reservation = new Reservation(
                room,
                user,
                timeFrom,
                timeTo
        );
        entityManager.persist(reservation);
        return reservation;
    }

    @Override
    public List<Reservation> findByUser(long userId, int size, int page) {
        Query nativeQuery = entityManager.createNativeQuery("SELECT id FROM reservations WHERE user_id = :userId")
                .setParameter("userId", userId)
                .setFirstResult((int)page) //safe cast checked in paginator
                .setMaxResults((int)size);
        @SuppressWarnings("unchecked")
        List<Long> filteredIds = ((List<Number>) nativeQuery.getResultList()).stream().map(Number::longValue).collect(Collectors.toList());
        TypedQuery<Reservation> query = entityManager.createQuery("from Reservation where id in (:ids)", Reservation.class)
                .setParameter("ids", filteredIds);
        return query.getResultList();
    }

    // tested
    @Override
    public boolean checkReservation(long roomId, LocalDateTime timeFrom, LocalDateTime timeTo) {
        Query nativeQuery = entityManager.createNativeQuery(
                "SELECT 1 FROM (" +
                        "   SELECT 1 FROM events e " +
                        "   WHERE e.room_id = :roomId " +
                        "   AND (e.time_from < :timeTo AND e.time_to > :timeFrom) " +
                        "   UNION " +
                        "   SELECT 1 FROM reservations r " +
                        "   WHERE r.room_id = :roomId " +
                        "   AND (r.time_from < :timeTo AND r.time_to > :timeFrom) " +
                        ")"
        );

        nativeQuery.setParameter("roomId", roomId)
                .setParameter("timeFrom", timeFrom)
                .setParameter("timeTo", timeTo);

        return nativeQuery.getResultList().isEmpty();
    }

    @Override
    public void delete(long id) {
         Reservation reservation = entityManager.find(Reservation.class, id);
         if(reservation != null){
             entityManager.remove(reservation);
             LOGGER.info("Reservation {} deleted", reservation.getId());
             return;
         }
         LOGGER.error("Tried to delete reservation id: {} and was not found", id);
    }

    // tested
    @Override
    public List<RoomReservation> reservationsByUserId(long userId, long size, long page, LocalDateTime now) {

        Query nativeQuery = entityManager.createNativeQuery(
                "SELECT r.id FROM reservations r WHERE r.user_id = :userId AND r.time_to >= :now"
        ).setParameter("userId", userId)
                .setParameter("now", now)
                .setFirstResult((int)page) //safe cast checked in paginator
                .setMaxResults((int)size);
        LOGGER.info( "Reservations : {}", nativeQuery.getResultList() );
        if (nativeQuery.getResultList().isEmpty()) {
            return List.of();
        }
        @SuppressWarnings("unchecked")
        List<Long> filteredIds = ((List<Number>) nativeQuery.getResultList()).stream().map(Number::longValue).collect(Collectors.toList());
        TypedQuery<RoomReservation> query = entityManager.createQuery(
                "SELECT new ar.edu.itba.paw.models.RoomReservation(r.building, r.name, r.floor, r.capacity, res.timeFrom, res.timeTo, res.id) " +
                    "FROM Room r JOIN r.reservationList res " +  // Usando el nombre exacto de tu atributo
                    "WHERE res.id IN (:ids)", RoomReservation.class
                ).setParameter("ids", filteredIds);
        return query.getResultList();
    }

    // tested
    @Override
    public long reservationsByUserIdTotalSize(long userId, LocalDateTime now) {
        return entityManager.createNativeQuery(
                        "SELECT r.id FROM reservations r WHERE r.user_id = :userId AND r.time_to >= :now"
                ).setParameter("userId", userId)
                .setParameter("now", now).getResultList().size();
    }

    // not tested
    @Override
    public long[] findMostReservationsInTheWeek(long enterpriseId) {
        Query nativeQuery = entityManager.createNativeQuery(
                "SELECT EXTRACT(DOW FROM r.time_from) as dayOfTheWeek, COUNT(*) as totalReservations " +
                        "FROM reservations r " +
                        "JOIN rooms rs ON r.room_id = rs.id " +
                        "WHERE rs.enterprise_id = :enterpriseId " +
                        "GROUP BY dayOfTheWeek " +
                        "ORDER BY dayOfTheWeek"
        );
        nativeQuery.setParameter("enterpriseId", enterpriseId);

        @SuppressWarnings("unchecked")
        List<Object[]> resultList = nativeQuery.getResultList();

        long[] result = new long[7];

        for (Object[] row : resultList) {
            int dayOfWeek = ((Number) row[0]).intValue();
            long count = ((Number) row[1]).longValue();
            result[dayOfWeek] = count;
        }

        return result;
    }

    // not tested
    @Override
    public List<Room>  findMostReservedRoomForWeekDay(long enterpriseId) {
        // Consulta SQL nativa optimizada para PostgreSQL
        Query nativeQuery = entityManager.createNativeQuery(
                "WITH ranked_rooms AS (" +
                        "  SELECT " +
                        "    EXTRACT(DOW FROM r.time_from) as day_of_week, " +
                        "    r.room_id, " +
                        "    COUNT(*) as reservation_count, " +
                        "    ROW_NUMBER() OVER (PARTITION BY EXTRACT(DOW FROM r.time_from) ORDER BY COUNT(*) DESC) as rank " +
                        "  FROM reservations r " +
                        "  JOIN rooms rs ON r.room_id = rs.id " +
                        "  WHERE rs.enterprise_id = :enterpriseId " +
                        "  GROUP BY EXTRACT(DOW FROM r.time_from), r.room_id " +
                        ") " +
                        "SELECT day_of_week, room_id FROM ranked_rooms WHERE rank = 1 ORDER BY day_of_week"
        );
        nativeQuery.setParameter("enterpriseId", enterpriseId);

        @SuppressWarnings("unchecked")
        List<Object[]> resultList = nativeQuery.getResultList();

        List<Room> result = new ArrayList<>(Collections.nCopies(7, (Room) null)); // Initialize with 7 null rooms

        for (Object[] row : resultList) {
            int dayOfWeek = ((Number) row[0]).intValue(); // 0-6
            long roomId = ((Number) row[1]).longValue();
            Room room = entityManager.find(Room.class, roomId);
            if (room != null) {
                result.set(dayOfWeek, room); // Set the room at the correct day index
            }
        }

        return result;
    }

}
