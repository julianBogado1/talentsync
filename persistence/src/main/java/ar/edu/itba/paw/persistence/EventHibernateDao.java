package ar.edu.itba.paw.persistence;

import ar.edu.itba.paw.models.*;
import ar.edu.itba.paw.services.RoomService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import javax.persistence.TypedQuery;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class EventHibernateDao implements EventDao {

    @PersistenceContext
    private EntityManager em;

    private final Logger LOGGER = LoggerFactory.getLogger(EventHibernateDao.class);

    // tested
    @Override
    public Optional<Event> create(Room room, Enterprise enterprise, String title, String description, LocalDateTime timeFrom, LocalDateTime timeTo) {
        Event e = new Event(enterprise,room, title, description, timeFrom, timeTo);
        em.persist(e);
        return Optional.of(e);
    }

    // tested
    @Override
    public Optional<Event> findById(long id) {
        return Optional.ofNullable(em.find(Event.class, id));
    }

    // tested
    @Override
    public List<Event> findAllByUser(User user, long size, long page, LocalDateTime now) {
        String sql =
                """
                SELECT e.event_id
                FROM 
                    events e 
                    JOIN rooms r 
                        ON e.room_id=r.id 
                    JOIN event_participants p 
                        ON e.event_id=p.event_id 
                WHERE p.user_id = :user_id 
                AND time_from >= :now 
                AND r.enterprise_id = :enterprise_id
                AND p.attending = true
                """;
        Query nativeQuery = em.createNativeQuery(sql)
                .setParameter("user_id", user.getUserId())
                .setParameter("now", now)
                .setParameter("enterprise_id", user.getEnterprise().getId())
                .setFirstResult((int) page)  //safe cast checked in paginator
                .setMaxResults((int) size);

        @SuppressWarnings("unchecked")
        List<Long> filteredIds = ((List<Number>) nativeQuery.getResultList())
                .stream()
                .map(Number::longValue)
                .collect(Collectors.toList());

        return em.createQuery("from Event e where e.id in :ids", Event.class)
                .setParameter("ids", filteredIds)
                .getResultList();
    }

    @Override
    public Optional<EventParticipant> findEventParticipant(long eventId, long userId) {
        EventParticipantId id = new EventParticipantId(eventId, userId);
        EventParticipant participant = em.find(EventParticipant.class, id);
        return Optional.ofNullable(participant);
    }

    // tested
    @Override
    public long findAllByUserTotalSize(User user, LocalDateTime now) {
        if(user == null){
            return 0;
        }

        String sql =
                """
                SELECT COUNT(*)
                FROM
                    events e 
                    JOIN rooms r 
                        ON e.room_id=r.id 
                    JOIN event_participants p 
                        ON e.event_id=p.event_id 
                WHERE p.user_id = :user_id 
                AND time_from >= :time_from 
                AND r.enterprise_id = :enterprise_id
                AND p.attending = true
                """;
        Query nativeQuery = em.createNativeQuery(sql)
                .setParameter("user_id", user.getUserId())
                .setParameter("time_from", now)
                .setParameter("enterprise_id", user.getEnterprise().getId());
        return ((Number)nativeQuery.getSingleResult()).longValue();
    }

    @Override
    public boolean checkAvailability(long roomId, LocalDateTime timeFrom, LocalDateTime timeTo) {
        Query nativeQuery = em.createNativeQuery(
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

    // tested
    @Override
    public List<Event> findAll(long size, long offset, LocalDateTime now, long enterpriseId) {
        return em.createQuery("from Event e where e.enterprise.id = :enterpriseId and e.timeFrom >= :timeFrom", Event.class)
                .setParameter("enterpriseId", enterpriseId)
                .setParameter("timeFrom", now)
                .setFirstResult((int) offset)  //safe cast checked in paginator
                .setMaxResults((int) size)
                .getResultList();
    }

    // tested
    @Override
    public long findAllTotalSize(LocalDateTime now, long enterpriseId) {
        return em.createQuery("select count(e) from Event e where e.enterprise.id = :enterpriseId and e.timeFrom >= :timeFrom", Long.class)
                .setParameter("enterpriseId", enterpriseId)
                .setParameter("timeFrom", now)
                .getSingleResult();
    }

    // tested
    @Override
    public List<EventParticipant> findAllByAttendingUser(User user, long size, long page, LocalDateTime now) {
        Query nativeQuery = em.createNativeQuery(
        """
        SELECT
            e.event_id
        FROM
            events AS e
        WHERE
            time_from >= :now AND e.enterprise_id = :enterprise_id ORDER BY time_from asc
        """);

        nativeQuery.setParameter("enterprise_id", user.getEnterprise().getId());
        nativeQuery.setParameter("now", now);
        nativeQuery.setFirstResult((int)page);  //safe cast checked in paginator
        nativeQuery.setMaxResults((int)size);

        @SuppressWarnings("unchecked")
        List<Long> filteredIds = ((List<Number>) nativeQuery.getResultList()).stream().map(Number::longValue).collect(Collectors.toList());


        String hql = """
            SELECT e, ep.attending
            FROM Event e
            LEFT JOIN e.eventParticipants ep
                ON ep.user = :user AND ep.attending = true
            WHERE e.id IN :eventIds
            ORDER BY e.timeFrom ASC
        """;

        TypedQuery<Object[]> query = em.createQuery(hql, Object[].class)
                .setParameter("user", user)
                .setParameter("eventIds", filteredIds);

        List<Object[]> results = query.getResultList();
        List<EventParticipant> eventParticipants = new ArrayList<>();

        for (Object[] result : results) {
            Event event = (Event) result[0];
            Boolean attending = (Boolean) result[1];
            eventParticipants.add(new EventParticipant(event, user, Boolean.TRUE.equals(attending)));
        }

        return eventParticipants;
    }

    // tested
    @Override
    public long findAllByAttendingUserTotalSize(LocalDateTime now, User user) {
        if(user == null){
            return 0;
        }

        Query nativeQuery = em.createNativeQuery(
                """
                SELECT
                    COUNT(*)
                FROM
                    events AS e
                WHERE
                    time_from >= :time_from AND e.enterprise_id = :enterprise_id
                """);
        nativeQuery.setParameter("enterprise_id", user.getEnterprise().getId());
        nativeQuery.setParameter("time_from", now);
        return ((Number)nativeQuery.getSingleResult()).longValue();
    }

    //
    @Override
    public List<Event> getUpcoming(LocalDateTime now, User user) {
        if(now == null || user == null){
            return List.of();
        }

        String hql =
        """
        select e from Event e join e.eventParticipants ep
        where ep.id.userId = :userId and e.timeFrom >= :timeFrom and e.enterprise.id = :enterpriseId
        """;

        TypedQuery<Event> query = em.createQuery(hql, Event.class)
                .setParameter("userId", user.getUserId())
                .setParameter("timeFrom", now)
                .setParameter("enterpriseId", user.getEnterprise().getId())
                .setMaxResults(5);
        return query.getResultList();
    }

}
