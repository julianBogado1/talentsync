package ar.edu.itba.paw.persistence;


import ar.edu.itba.paw.models.*;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cglib.core.Local;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;
import org.springframework.test.jdbc.JdbcTestUtils;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.PersistenceException;
import javax.sql.DataSource;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(classes = TestConfig.class)
@Sql(scripts = {"/setup-test-data.sql"})
public class EventHibernateTest {
    private final static long ROOM_ID_1 = 1;
    private final static long ENTERPRISE_ID_1 = 1;
    private final static long EVENT_ID_1 = 1;
    private final static long EVENT_ID_2 = 2;
    private final static long USER_ID_1 = 1;
    private final static long USER_ID_2 = 2;
    private final static LocalDateTime EVENT_TIME_FROM = LocalDateTime.of(1990, 5, 15, 13, 0);

    private final static String NEW_EVENT_TITLE = "new event!";
    private final static String NEW_EVENT_DESCRIPTION = "new event description!";
    private final static LocalDateTime NEW_EVENT_TIME_FROM = LocalDateTime.of(1990, 5, 15, 13, 0);
    private final static LocalDateTime NEW_EVENT_TIME_TO = LocalDateTime.of(1990, 5, 15, 13, 15);

    @Autowired
    private DataSource dataSource;
    @Autowired
    private EventDao eventDao;
    @PersistenceContext
    private EntityManager entityManager;

    private JdbcTemplate jdbcTemplate;
    private Room room;
    private Enterprise enterprise;
    private Event event;
    private User user1;
    private User user2;


    @Before
    public void setUp() {
        jdbcTemplate = new JdbcTemplate(dataSource);
        room = entityManager.find(Room.class, ROOM_ID_1);
        enterprise = entityManager.find(Enterprise.class, ENTERPRISE_ID_1);
        event = entityManager.find(Event.class, EVENT_ID_1);
        user1 = entityManager.find(User.class, USER_ID_1);
        user2 = entityManager.find(User.class, USER_ID_2);
    }

    @Test
    @Transactional
    public void testCreate(){
        String sqlCondition = String.format(
                "room_id = %d AND enterprise_id = %d AND time_from = '%s' AND time_to = '%s' AND event_title = '%s' AND event_description = '%s'",
                ROOM_ID_1,
                ENTERPRISE_ID_1,
                Timestamp.valueOf(NEW_EVENT_TIME_FROM),
                Timestamp.valueOf(NEW_EVENT_TIME_TO),
                NEW_EVENT_TITLE,
                NEW_EVENT_DESCRIPTION
        );

        Optional<Event> event = eventDao.create(room, enterprise, NEW_EVENT_TITLE, NEW_EVENT_DESCRIPTION, NEW_EVENT_TIME_FROM, NEW_EVENT_TIME_TO);
        entityManager.flush();

        Assert.assertNotNull(event);
        Assert.assertTrue(event.isPresent());
        Assert.assertEquals(ROOM_ID_1, event.get().getRoom().getId());
        Assert.assertEquals(ENTERPRISE_ID_1, event.get().getEnterprise().getId());
        Assert.assertEquals(NEW_EVENT_TITLE, event.get().getTitle());
        Assert.assertEquals(NEW_EVENT_DESCRIPTION,event.get().getDescription());
        Assert.assertEquals(NEW_EVENT_TIME_FROM, event.get().getTimeFrom());
        Assert.assertEquals(NEW_EVENT_TIME_TO, event.get().getTimeTo());

        Assert.assertEquals(1, JdbcTestUtils.countRowsInTableWhere(jdbcTemplate, "events",sqlCondition));
    }

    @Test(expected = PersistenceException.class)
    @Transactional
    public void testCreateWithEmptyRoom(){
        eventDao.create(null, enterprise, NEW_EVENT_TITLE, NEW_EVENT_DESCRIPTION, NEW_EVENT_TIME_FROM, NEW_EVENT_TIME_TO);
        entityManager.flush();
    }

    @Test(expected = PersistenceException.class)
    @Transactional
    public void testCreateWithEmptyEnterprise(){
        eventDao.create(room, null, NEW_EVENT_TITLE, NEW_EVENT_DESCRIPTION, NEW_EVENT_TIME_FROM, NEW_EVENT_TIME_TO);
        entityManager.flush();
    }

    @Test(expected = PersistenceException.class)
    @Transactional
    public void testCreateWithEmptyTitle(){
        eventDao.create(room, enterprise, null, NEW_EVENT_DESCRIPTION, NEW_EVENT_TIME_FROM, NEW_EVENT_TIME_TO);
        entityManager.flush();
    }

    @Test(expected = PersistenceException.class)
    @Transactional
    public void testCreateWithEmptyDescription(){
        eventDao.create(room, enterprise, NEW_EVENT_TITLE, null, NEW_EVENT_TIME_FROM, NEW_EVENT_TIME_TO);
        entityManager.flush();
    }

    @Test(expected = PersistenceException.class)
    @Transactional
    public void testCreateWithEmptyTimeFrom(){
        eventDao.create(null, enterprise, NEW_EVENT_TITLE, NEW_EVENT_DESCRIPTION, null, NEW_EVENT_TIME_TO);
        entityManager.flush();
    }

    @Test(expected = PersistenceException.class)
    @Transactional
    public void testCreateWithEmptyTimeTo(){
        eventDao.create(null, enterprise, NEW_EVENT_TITLE, NEW_EVENT_DESCRIPTION, NEW_EVENT_TIME_FROM, null);
        entityManager.flush();
    }

    @Test
    public void testFindEventById(){
        Optional<Event> event = eventDao.findById(EVENT_ID_1);

        Assert.assertNotNull(event);
        Assert.assertTrue(event.isPresent());
        Assert.assertEquals(EVENT_ID_1, event.get().getId());
        Assert.assertEquals(ROOM_ID_1, event.get().getRoom().getId());
    }

    @Test
    public void testFindEventByIdNotPresent(){
        Optional<Event> event = eventDao.findById(99);

        Assert.assertNotNull(event);
        Assert.assertFalse(event.isPresent());
    }

    @Test
    public void testFindAllByUserPageOne(){
        long maxResult = 2;
        long firstResult = 0;

        List<Event> eventLis = eventDao.findAllByUser(user1,maxResult,firstResult, EVENT_TIME_FROM);

        Assert.assertNotNull(eventLis);
        Assert.assertEquals(2, eventLis.size());
        Assert.assertEquals(2L, eventLis.get(0).getId());
        Assert.assertEquals(3L, eventLis.get(1).getId());
    }

    @Test
    public void testFindAllByUserPageTwo(){
        long maxResult = 2;
        long firstResult = 2;

        List<Event> eventLis = eventDao.findAllByUser(user1,maxResult,firstResult, EVENT_TIME_FROM);

        Assert.assertNotNull(eventLis);
        Assert.assertEquals(1, eventLis.size());
        Assert.assertEquals(4L, eventLis.get(0).getId());
    }

    @Test
    public void testFindAllByUserTotalSize(){
        long amount = eventDao.findAllByUserTotalSize(user1, EVENT_TIME_FROM);
        Assert.assertEquals(3, amount);
    }

    @Test
    public void testFindAllByUserTotalSizeNullUSer(){
        long amount = eventDao.findAllByUserTotalSize(null, EVENT_TIME_FROM);
        Assert.assertEquals(0, amount);
    }

    @Test
    public void testFindAllPageOne(){
        long firstResult = 0;
        long maxResult = 2;

        List<Event> events = eventDao.findAll(maxResult,firstResult,EVENT_TIME_FROM, ENTERPRISE_ID_1);
        Assert.assertNotNull(events);
        Assert.assertEquals(2, events.size());
        Assert.assertEquals(1L, events.get(0).getId());
        Assert.assertEquals(2L, events.get(1).getId());
    }

    @Test
    public void testFindAllPageTwo(){
        long firstResult = 2;
        long maxResult = 2;

        List<Event> events = eventDao.findAll(maxResult,firstResult,EVENT_TIME_FROM, ENTERPRISE_ID_1);
        Assert.assertNotNull(events);
        Assert.assertEquals(2, events.size());
        Assert.assertEquals(3L, events.get(0).getId());
        Assert.assertEquals(4L, events.get(1).getId());

    }

    @Test
    public void testFindAllTotalSize(){
        long totalEvents = 4L;
        long total = eventDao.findAllTotalSize(EVENT_TIME_FROM, ENTERPRISE_ID_1);

        Assert.assertEquals(totalEvents, total);
    }

    @Test
    public void testFindAllTotalSizeNoneForDate(){
        long totalEvents = 0L;
        long total = eventDao.findAllTotalSize(LocalDateTime.of(2026, 1, 1, 13, 0), ENTERPRISE_ID_1);

        Assert.assertEquals(totalEvents, total);
    }

    @Test
    public void testFindAllTotalSizeNoneForEnterprise(){
        long totalEvents = 0L;
        long total = eventDao.findAllTotalSize(EVENT_TIME_FROM, 4L);

        Assert.assertEquals(totalEvents, total);
    }

    @Test
    public void testFindAllTotalSizeNonexistentEnterprise(){
        long totalEvents = 0L;
        long total = eventDao.findAllTotalSize(EVENT_TIME_FROM, 99L);

        Assert.assertEquals(totalEvents, total);
    }

    @Test
    public void testFindAllByAttendingUserPageOne(){
        long firstResult = 0;
        long maxResult = 2;

        List<EventParticipant> events = eventDao.findAllByAttendingUser(user1,maxResult,firstResult,EVENT_TIME_FROM);
        Assert.assertNotNull(events);
        Assert.assertEquals(2, events.size());
        Assert.assertEquals(2L, events.get(0).getEvent().getId());
        Assert.assertEquals(1L, events.get(1).getEvent().getId());
    }

    @Test
    public void testFindAllByAttendingUserPageTwo(){
        long firstResult = 2;
        long maxResult = 2;

        List<EventParticipant> events = eventDao.findAllByAttendingUser(user1,maxResult,firstResult,EVENT_TIME_FROM);
        Assert.assertNotNull(events);
        Assert.assertEquals(maxResult, events.size());
        Assert.assertEquals(3L, events.get(0).getEvent().getId());
        Assert.assertEquals(4L, events.get(1).getEvent().getId());
    }

    @Test
    public void testFindAllByAttendingUserTotalSize(){
        long amount = eventDao.findAllByAttendingUserTotalSize(EVENT_TIME_FROM, user1);
        Assert.assertEquals(4,amount);
    }

    @Test
    public void testFindAllByAttendingUserTotalSizeNull(){
        long amount = eventDao.findAllByAttendingUserTotalSize(EVENT_TIME_FROM, null);

        Assert.assertEquals(0, amount);
    }

    @Test
    public void getUpcoming(){
        List<Event> eventLis = eventDao.getUpcoming( EVENT_TIME_FROM, user1);

        Assert.assertNotNull(eventLis);
        Assert.assertEquals(3, eventLis.size());
        Assert.assertEquals(2L, eventLis.get(0).getId());
        Assert.assertEquals(3L, eventLis.get(1).getId());
        Assert.assertEquals(4L, eventLis.get(2).getId());
    }

}
