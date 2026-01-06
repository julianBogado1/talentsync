package ar.edu.itba.paw.persistence;

import ar.edu.itba.paw.models.Enterprise;
import ar.edu.itba.paw.models.Room;
import ar.edu.itba.paw.models.User;
import ar.edu.itba.paw.services.EnterpriseService;
import ar.edu.itba.paw.services.ReservationService;
import org.postgresql.core.NativeQuery;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import javax.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class RoomHibernateDao implements RoomDao{

    private final Logger LOGGER = LoggerFactory.getLogger(RoomHibernateDao.class);

    @PersistenceContext
    private EntityManager em;

    // tested
    @Override
    public Room create(long enterpriseId, String building, String name, long floor, long capacity) {
        Enterprise enterprise = em.getReference(Enterprise.class, enterpriseId);

        Room room = new Room(
                enterprise,
                building,
                name,
                floor,
                capacity
        );

        em.persist(room);
        return room;
    }

    // tested
    @Override
    public void delete(long id) {

        Room room = em.find(Room.class, id);
        if ( room == null ) {
            return;
        }
        em.remove(room);
    }

    //tested
    @Override
    public Optional<Room> roomMatches(long enterpriseId, String building, String name, int floor) {
        TypedQuery<Room> query = em.createQuery("SELECT r FROM Room r WHERE r.enterprise.id = :enterpriseId AND r.building = :building AND r.name = :name AND r.floor = :floor", Room.class)
                .setParameter("enterpriseId", enterpriseId)
                .setParameter("building", building)
                .setParameter("name", name)
                .setParameter("floor", (long) floor);

        return query.getResultList().stream().findFirst();
    }

    // tested
    @Override
    public Optional<Room> findByID(long id) {
        return Optional.ofNullable(em.find(Room.class, id));
    }

    // tested
    @Override
    public Optional<Room> findByName(String name) {
        TypedQuery<Room> query = em.createQuery("SELECT r FROM Room r WHERE r.name = :name", Room.class)
                .setParameter("name", name);

        return query.getResultList().stream().findFirst();
    }

    //tested
    @Override
    public List<Room> findAll(long enterpriseId, long size, long page) {
        Query nativeQuery = em.createNativeQuery("SELECT r.id FROM rooms r WHERE r.enterprise_id = :enterpriseId");
        nativeQuery.setParameter("enterpriseId", enterpriseId);
        nativeQuery.setFirstResult((int)page); //safe cast checked int paginator
        nativeQuery.setMaxResults((int)size);
        @SuppressWarnings("unchecked")
        List<Long> filteredIds = ((List<Number>) nativeQuery.getResultList()).stream().map(Number::longValue).collect(Collectors.toList());
        final TypedQuery<Room> query = em.createQuery("from Room where id IN :filteredIds",Room.class);
        query.setParameter("filteredIds", filteredIds);
        return query.getResultList();
    }

    // tested
    @Override
    public long getRoomsByEnterpriseAmount(long enterpriseId) {
        return em.createNativeQuery("SELECT r.id FROM rooms r WHERE r.enterprise_id = :enterpriseId")
                .setParameter("enterpriseId", enterpriseId)
                .getResultList().size();
    }

    // tested
    @Override
    public List<String> findAllBuildings(long id) {
        return em.createQuery(
                "SELECT DISTINCT r.building FROM Room r WHERE r.enterprise.id = :enterpriseId", String.class)
                .setParameter("enterpriseId", id)
                .getResultList();
    }

    @Deprecated
    @Override
    public List<String> findAllFloors(long enterpriseId) {
        return em.createQuery(
                        "SELECT DISTINCT r.floor FROM Room r WHERE r.enterprise.id = :enterpriseId", String.class)
                .setParameter("enterpriseId", enterpriseId).getResultList();
    }

    @Deprecated
    @Override
    public List<String> findAllRoomNames(long enterpriseId) {
        return em.createQuery(
                        "SELECT r.name FROM Room r WHERE r.enterprise.id = :enterpriseId", String.class)
                .setParameter("enterpriseId", enterpriseId)
                .getResultList();
    }


    private String findAvailableRoomsQueryBuilder(int groupBySize, String select) {
        String query = select + "FROM rooms r WHERE r.building = :building AND enterprise_id = :enterpriseId AND NOT EXISTS (SELECT 1 FROM reservations res WHERE res.room_id = r.id AND ((res.time_from <= :from AND res.time_to >= :to) OR (res.time_from >= :from AND res.time_from < :from) OR (res.time_to > :to AND res.time_to <= :to)))";

        if (groupBySize > 0) {
            query += " AND r.id IN (SELECT room_id FROM amenities WHERE amenity_id IN ( :amy ) GROUP BY room_id HAVING COUNT(DISTINCT amenity_id) ="+groupBySize+ ")";
        }
        return query;
    }

    // tested
    @Override
    @SuppressWarnings("unchecked")
    public List<Room> findAvailableRooms(long enterpriseId, String building, LocalDateTime From, LocalDateTime To, List<Long> amenities, long size, long page) {


        int amenityCounter = amenities != null ? amenities.size() : 0;
        String select = "SELECT r.id ";
        String queryString = findAvailableRoomsQueryBuilder(amenityCounter, select);
        Query nativeQuery;
        // Add amenity parameters if they exist
        if (amenityCounter > 0) {
            nativeQuery = em.createNativeQuery(queryString)
                    .setParameter("enterpriseId", enterpriseId)
                    .setParameter("building", building)
                    .setParameter("from", From)
                    .setParameter("to", To)
                    .setParameter("amy", amenities)
                    .setFirstResult((int)page) //safe cast checked in paginator
                    .setMaxResults((int)size);

        }else {
            nativeQuery = em.createNativeQuery(queryString)
                    .setParameter("enterpriseId", enterpriseId)
                    .setParameter("building", building)
                    .setParameter("from", From)
                    .setParameter("to", To)
                    .setFirstResult((int)page) //safe cast checked in paginator
                    .setMaxResults((int)size);
        }

        List<Long> filteredIds = ((List<Number>) nativeQuery.getResultList()).stream().map(Number::longValue).toList();

        final TypedQuery<Room> query = em.createQuery("from Room where id IN :filteredIds",Room.class);
        query.setParameter("filteredIds", filteredIds);
        return query.getResultList();
    }

    //tested
    @Override
    public long findAvailableRoomsTotalSize(long enterpriseId, String building, LocalDateTime From, LocalDateTime To, List<Long> amenities) {

        int amenityCounter;
        if(amenities != null){ amenityCounter = amenities.size();}
        else{ amenityCounter = 0;}
        String select = "SELECT COUNT(*) ";
        String query = findAvailableRoomsQueryBuilder(amenityCounter, select);
        Query nativeQuery;
        if (amenityCounter > 0) {
            nativeQuery = em.createNativeQuery(query)
                    .setParameter("enterpriseId", enterpriseId)
                    .setParameter("building", building)
                    .setParameter("from", From)
                    .setParameter("to", To)
                    .setParameter("amy", amenities);

        }else {
            nativeQuery = em.createNativeQuery(query)
                    .setParameter("enterpriseId", enterpriseId)
                    .setParameter("building", building)
                    .setParameter("from", From)
                    .setParameter("to", To);
        }
        return ((Number)nativeQuery.getSingleResult()).longValue();
    }

    @Override
    public List<Room> findRooms(long enterpriseId) {
        return em.createQuery(
                "SELECT r FROM Room r WHERE r.enterprise.id = :enterpriseId",
                Room.class
        ).setParameter("enterpriseId", enterpriseId).getResultList();
        
    }

}
