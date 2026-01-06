package ar.edu.itba.paw.persistence;


import ar.edu.itba.paw.models.Reservation;
import ar.edu.itba.paw.models.RoomReservation;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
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
import java.time.LocalDateTime;
import java.util.List;

@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(classes = TestConfig.class)
@Sql(scripts = {"/setup-test-data.sql"})
public class ReservationHibernateTest {
    private static final int TOTAL_RESERVATIONS = 9;

    // NEW RESERVATION
    private static final LocalDateTime NEW_START_DATE = LocalDateTime.of(2017, 1, 1, 12, 0);
    private static final LocalDateTime NEW_END_DATE = LocalDateTime.of(2017, 1, 1, 13, 0);

    // ROOMS ENTERPRISE 1
    private static final long RESERVATION_ID_1 = 1;
    private static final long USER_ID_1 = 1;
    private static final long ROOM_ID_1 = 1;
    private static final LocalDateTime START_DATE_1 = LocalDateTime.of(2017, 1, 1, 10, 0);
    private static final LocalDateTime END_DATE_1 = LocalDateTime.of(2017, 1, 1, 11, 0);

    // OVERLAPPING DATES
    private static final LocalDateTime START_DATE_2 = LocalDateTime.of(2017, 1, 1, 11, 0);
    private static final LocalDateTime END_DATE_2 = LocalDateTime.of(2017, 1, 1, 12, 0);
    private static final LocalDateTime START_DATE_3 = LocalDateTime.of(2017, 1, 1, 9, 0);
    private static final LocalDateTime END_DATE_3 = LocalDateTime.of(2017, 1, 1, 10, 0);
    private static final LocalDateTime START_DATE_4 = LocalDateTime.of(2017, 1, 1, 16, 0);
    private static final LocalDateTime END_DATE_4 = LocalDateTime.of(2017, 1, 1, 17, 0);
    private static final LocalDateTime END_DATE_5 = LocalDateTime.of(2017, 1, 1, 18, 0);
    private static final LocalDateTime START_DATE_6 = LocalDateTime.of(2017, 1, 1, 15, 0);

    // USER 2
    private final static long USER_ID_2 = 2L;
    private final static LocalDateTime END_DATE = LocalDateTime.of(2017, 2, 2, 11, 0);

    @Autowired
    private DataSource dataSource;

    @Autowired
    ReservationDao reservationDao;

    @PersistenceContext
    EntityManager entityManager;

    private JdbcTemplate jdbcTemplate;

    @Before
    public void setUp() {
        jdbcTemplate = new JdbcTemplate(dataSource);
    }

    @Test
    @Transactional
    public void testCreate(){
        String sqlCondition = String.format(
                "room_id=%d and user_id=%d and time_from='%s' and time_to='%s'",
                ROOM_ID_1,
                USER_ID_1,
                Timestamp.valueOf(NEW_START_DATE),
                Timestamp.valueOf(NEW_END_DATE));

        Reservation reservation = reservationDao.create(ROOM_ID_1, USER_ID_1, NEW_START_DATE, NEW_END_DATE);
        entityManager.flush();

        Assert.assertNotNull(reservation);
        Assert.assertEquals(ROOM_ID_1, reservation.getRoom().getId());
        Assert.assertEquals(USER_ID_1, reservation.getUser().getUserId());
        Assert.assertEquals(NEW_START_DATE, reservation.getTimeFrom());
        Assert.assertEquals(NEW_END_DATE, reservation.getTimeTo());
        Assert.assertEquals(1, JdbcTestUtils.countRowsInTableWhere(jdbcTemplate, "reservations", sqlCondition ));
    }

    @Test(expected = PersistenceException.class)
    @Transactional
    public void testCreateWithNonexistentUser(){
        reservationDao.create(ROOM_ID_1, 99L, NEW_START_DATE, NEW_END_DATE);
        entityManager.flush();
    }

    @Test(expected = PersistenceException.class)
    @Transactional
    public void testCreateWithNonexistentRoom(){
        reservationDao.create(99L, USER_ID_1, NEW_START_DATE, NEW_END_DATE);
        entityManager.flush();
    }

    @Test
    public void testCheckReservationWithOverlap(){
        String sqlCondition = String.format(
                "room_id=%d and time_from='%s' and time_to='%s'",
                ROOM_ID_1,
                Timestamp.valueOf(START_DATE_1),
                Timestamp.valueOf(END_DATE_1));

        boolean available = reservationDao.checkReservation(ROOM_ID_1, START_DATE_1, END_DATE_1);

        Assert.assertFalse(available);
        Assert.assertEquals(1, JdbcTestUtils.countRowsInTableWhere(jdbcTemplate, "reservations", sqlCondition ));
    }

    @Test
    public void testCheckReservationWithNoOverlap(){
        String sqlCondition = String.format(
                "room_id=%d and time_from='%s' and time_to='%s'",
                ROOM_ID_1,
                Timestamp.valueOf(NEW_START_DATE),
                Timestamp.valueOf(NEW_END_DATE));

        boolean available = reservationDao.checkReservation(ROOM_ID_1, NEW_START_DATE, NEW_END_DATE);

        Assert.assertTrue(available);
        Assert.assertEquals(0, JdbcTestUtils.countRowsInTableWhere(jdbcTemplate, "reservations", sqlCondition ));
    }

    @Test
    public void checkReservationWithExistingStartTimeEqualToNewEndTime(){
        String sqlCondition = String.format(
                "room_id=%d and time_from='%s' and time_to='%s'",
                ROOM_ID_1,
                Timestamp.valueOf(START_DATE_6),
                Timestamp.valueOf(START_DATE_4));

        String sqlCondition2 = String.format(
                "room_id=%d and time_from='%s' and time_to='%s'",
                ROOM_ID_1,
                Timestamp.valueOf(START_DATE_4),
                Timestamp.valueOf(END_DATE_4));

        boolean available = reservationDao.checkReservation(ROOM_ID_1, START_DATE_6, START_DATE_4);

        Assert.assertTrue(available);
        Assert.assertEquals(0, JdbcTestUtils.countRowsInTableWhere(jdbcTemplate, "reservations", sqlCondition ));
        Assert.assertEquals(1, JdbcTestUtils.countRowsInTableWhere(jdbcTemplate, "reservations", sqlCondition2 ));
    }

    @Test
    public void checkReservationWithExistingEndTimeEqualToNewStartTime(){
        String sqlCondition = String.format(
                "room_id=%d and time_from='%s' and time_to='%s'",
                ROOM_ID_1,
                Timestamp.valueOf(END_DATE_4),
                Timestamp.valueOf(END_DATE_5));

        String sqlCondition2 = String.format(
                "room_id=%d and time_from='%s' and time_to='%s'",
                ROOM_ID_1,
                Timestamp.valueOf(START_DATE_4),
                Timestamp.valueOf(END_DATE_4));

        boolean available = reservationDao.checkReservation(ROOM_ID_1, END_DATE_4, END_DATE_5);

        Assert.assertTrue(available);
        Assert.assertEquals(0, JdbcTestUtils.countRowsInTableWhere(jdbcTemplate, "reservations", sqlCondition ));
        Assert.assertEquals(1, JdbcTestUtils.countRowsInTableWhere(jdbcTemplate, "reservations", sqlCondition2 ));
    }

    @Test
    public void testCheckReservationInBetween(){
        String sqlCondition = String.format(
                "room_id=%d and time_from='%s' and time_to='%s'",
                ROOM_ID_1,
                Timestamp.valueOf(LocalDateTime.of(2017, 1, 1, 10, 10)),
                Timestamp.valueOf(LocalDateTime.of(2017, 1, 1, 10, 30)));

        String sqlCondition2 = String.format(
                "room_id=%d and time_from='%s' and time_to='%s'",
                ROOM_ID_1,
                Timestamp.valueOf(START_DATE_1),
                Timestamp.valueOf(END_DATE_1));

        boolean available = reservationDao.checkReservation(ROOM_ID_1, LocalDateTime.of(2017, 1, 1, 10, 10), LocalDateTime.of(2017, 1, 1, 10, 30));

        Assert.assertFalse(available);
        Assert.assertEquals(0, JdbcTestUtils.countRowsInTableWhere(jdbcTemplate, "reservations", sqlCondition ));
        Assert.assertEquals(1, JdbcTestUtils.countRowsInTableWhere(jdbcTemplate, "reservations", sqlCondition2 ));
    }

    @Test
    public void testCheckReservationWrappingAnother(){
        String sqlCondition = String.format(
                "room_id=%d and time_from='%s' and time_to='%s'",
                ROOM_ID_1,
                Timestamp.valueOf(LocalDateTime.of(2017, 1, 1, 9, 45)),
                Timestamp.valueOf(LocalDateTime.of(2017, 1, 1, 11, 15)));

        String sqlCondition2 = String.format(
                "room_id=%d and time_from='%s' and time_to='%s'",
                ROOM_ID_1,
                Timestamp.valueOf(START_DATE_1),
                Timestamp.valueOf(END_DATE_1));

        boolean available = reservationDao.checkReservation(ROOM_ID_1, LocalDateTime.of(2017, 1, 1, 10, 10), LocalDateTime.of(2017, 1, 1, 10, 30));

        Assert.assertFalse(available);
        Assert.assertEquals(0, JdbcTestUtils.countRowsInTableWhere(jdbcTemplate, "reservations", sqlCondition ));
        Assert.assertEquals(1, JdbcTestUtils.countRowsInTableWhere(jdbcTemplate, "reservations", sqlCondition2 ));
    }

    @Test
    @Transactional
    public void testFindReservationByUserPageOne(){
        int firstResult = 0;
        int maxResult = 2;
        List<Reservation> reservations = reservationDao.findByUser(USER_ID_1, maxResult, firstResult);

        Assert.assertNotNull(reservations);
        Assert.assertEquals(maxResult, reservations.size());
        Assert.assertEquals(1L, reservations.get(0).getId());
        Assert.assertEquals(1L, reservations.get(0).getUser().getUserId());
        Assert.assertEquals(3L, reservations.get(1).getId());
        Assert.assertEquals(1L, reservations.get(1).getUser().getUserId());
    }

    @Test
    @Transactional
    public void testFindReservationByUserPageTwo(){
        int firstResult = 2;
        int maxResult = 2;
        List<Reservation> reservations = reservationDao.findByUser(USER_ID_1, maxResult, firstResult);

        Assert.assertNotNull(reservations);
        Assert.assertEquals(maxResult, reservations.size());
        Assert.assertEquals(4L, reservations.get(0).getId());
        Assert.assertEquals(1L, reservations.get(0).getUser().getUserId());
        Assert.assertEquals(5L, reservations.get(1).getId());
        Assert.assertEquals(1L, reservations.get(1).getUser().getUserId());
    }

    @Test
    public void testFindReservationByUserNotPresent(){
        String sqlCondition = String.format(
                "user_id=%d",
                99);

        List<Reservation> reservations = reservationDao.findByUser(99, 10, 0);

        Assert.assertNotNull(reservations);
        Assert.assertEquals(0, reservations.size());
        Assert.assertEquals(0, JdbcTestUtils.countRowsInTableWhere(jdbcTemplate, "reservations", sqlCondition ));
    }

    @Test
    @Transactional
    public void testDeleteReservation(){
        reservationDao.delete(RESERVATION_ID_1);
        entityManager.flush();
        Assert.assertEquals(0, JdbcTestUtils.countRowsInTableWhere(jdbcTemplate, "reservations","id="+RESERVATION_ID_1));
    }

    @Test
    @Transactional
    public void testDeleteReservationNotPresent(){
        int beforeFunc = JdbcTestUtils.countRowsInTable(jdbcTemplate,"reservations");

        reservationDao.delete(99);
        entityManager.flush();

        int afterFunc = JdbcTestUtils.countRowsInTable(jdbcTemplate,"reservations");

        Assert.assertEquals(beforeFunc, afterFunc);
        Assert.assertEquals(TOTAL_RESERVATIONS, beforeFunc);
        Assert.assertEquals(TOTAL_RESERVATIONS, afterFunc);
    }

    @Test
    @Transactional
    public void testReservationsByUserIdTotalSize(){
        String sqlCondition = String.format(
                "user_id = %d AND time_from >= '%s'",
                USER_ID_2,
                Timestamp.valueOf(END_DATE)
        );

        long amount = reservationDao.reservationsByUserIdTotalSize(USER_ID_2, END_DATE);

        Assert.assertEquals(3L, amount);
        Assert.assertEquals(3L, JdbcTestUtils.countRowsInTableWhere(jdbcTemplate, "reservations", sqlCondition));
    }


    @Test
    @Transactional
    public void testReservationsByUserIdTotalSizeNonexistentUser(){
        String sqlCondition = String.format(
                "user_id = %d AND time_from >= '%s'",
                99L,
                Timestamp.valueOf(END_DATE)
        );

        long amount = reservationDao.reservationsByUserIdTotalSize(99L, END_DATE);

        Assert.assertEquals(0, amount);
        Assert.assertEquals(0, JdbcTestUtils.countRowsInTableWhere(jdbcTemplate, "reservations", sqlCondition));
    }

    @Test
    @Transactional
    public void testReservationsByUserIdNoReservationsForUser(){
        String sqlCondition = String.format(
                "user_id = %d AND time_from >= '%s'",
                3L,
                Timestamp.valueOf(END_DATE)
        );

        long amount = reservationDao.reservationsByUserIdTotalSize(3L, END_DATE);

        Assert.assertEquals(0, amount);
        Assert.assertEquals(0, JdbcTestUtils.countRowsInTableWhere(jdbcTemplate, "reservations", sqlCondition));
    }

    @Test
    @Transactional
    public void testReservationsByUserIdNoReservationsForUserInTheTime(){
        String sqlCondition = String.format(
                "user_id = %d AND time_from >= '%s'",
                USER_ID_2,
                Timestamp.valueOf(LocalDateTime.of(2018,1,1,11,0))
        );

        long amount = reservationDao.reservationsByUserIdTotalSize(USER_ID_2, LocalDateTime.of(2018,1,1,11,0));

        Assert.assertEquals(0, amount);
        Assert.assertEquals(0, JdbcTestUtils.countRowsInTableWhere(jdbcTemplate, "reservations", sqlCondition));
    }

    @Test
    @Transactional
    public void testReservationsByUserIdPageOne(){
        long maxResult = 2;
        long firstResult = 0;

        List<RoomReservation> list = reservationDao.reservationsByUserId(USER_ID_2, maxResult, firstResult, END_DATE);

        Assert.assertNotNull(list);
        Assert.assertFalse(list.isEmpty());
        Assert.assertEquals(maxResult, list.size());
        Assert.assertEquals(7L, list.get(0).getId());
        Assert.assertEquals(8L, list.get(1).getId());
    }

    @Test
    @Transactional
    public void testReservationsByUserIdPageTwo(){
        long maxResult = 2;
        long firstResult = 2;

        List<RoomReservation> list = reservationDao.reservationsByUserId(USER_ID_2, maxResult, firstResult, END_DATE);

        Assert.assertNotNull(list);
        Assert.assertFalse(list.isEmpty());
        Assert.assertEquals(1, list.size());
        Assert.assertEquals(9L, list.get(0).getId());
    }

    @Test
    @Transactional
    public void testReservationByUserIdNonexistentUser(){
        long maxResult = 2;
        long firstResult = 0;

        List<RoomReservation> list = reservationDao.reservationsByUserId(99L, maxResult, firstResult, END_DATE);

        Assert.assertNotNull(list);
        Assert.assertTrue(list.isEmpty());
    }

    @Test
    @Transactional
    public void testReservationByUserIdNoReservationsForUser(){
        long maxResult = 2;
        long firstResult = 0;

        List<RoomReservation> list = reservationDao.reservationsByUserId(3L, maxResult, firstResult, END_DATE);

        Assert.assertNotNull(list);
        Assert.assertTrue(list.isEmpty());
    }

    @Test
    @Transactional
    public void testReservationByUserIdNoReservationsForUserInTheTime(){
        long maxResult = 2;
        long firstResult = 0;

        List<RoomReservation> list = reservationDao.reservationsByUserId(USER_ID_2, maxResult, firstResult, LocalDateTime.of(2018,1,1,11,0));

        Assert.assertNotNull(list);
        Assert.assertTrue(list.isEmpty());
    }

}
