package ar.edu.itba.paw.persistence;

import ar.edu.itba.paw.models.Vacation;
import ar.edu.itba.paw.models.VacationFromUser;
import ar.edu.itba.paw.models.VacationState;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;
import org.springframework.test.jdbc.JdbcTestUtils;
import org.springframework.transaction.annotation.Transactional;

import javax.sql.DataSource;
import java.sql.Date;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(classes = TestConfig.class)
@Sql(scripts = {"/setup-test-data.sql"})
public class VacationHibernateTest {

    @Autowired
    private VacationDao vacationDao;
    @Autowired
    private DataSource dataSource;

    private JdbcTemplate jdbcTemplate;

    private final Logger LOGGER = LoggerFactory.getLogger(VacationHibernateTest.class);

    private final static long USER_ID_1 = 1;
    private final static long ENTERPRISE_ID_1 = 1;
    private final static LocalDate FROM_DATE_1 = LocalDate.of(1990, 5, 15);
    private final static LocalDate TO_DATE_1 = LocalDate.of(1990, 5, 17);
    private final static VacationState STATE = VacationState.PENDING;
    private final static long VACATION_ID = 1;

    private final int TOTAL_VACATIONS_IN_TABLE = 12;

    @Before
    public void setUp() {
        jdbcTemplate = new JdbcTemplate(dataSource);
    }


    @Test
    public void testGetVacationsByUserId() {
        String sqlCondition = String.format(
                "user_id = %d",
                USER_ID_1
        );
        long vacationRequestsForUser1 = 6;
        long maxResult = 6;
        long firstResult = 0;

        List<Vacation> list = vacationDao.getVacationsByUserId(USER_ID_1, maxResult, firstResult);
        Assert.assertNotNull(list);
        Assert.assertEquals(vacationRequestsForUser1, list.size());
        Assert.assertEquals(vacationRequestsForUser1, JdbcTestUtils.countRowsInTableWhere(jdbcTemplate, "vacations", sqlCondition));
    }

    @Test
    public void testGetVacationsByUserIdOffsetAndLimitFirst() {
        long vacationRequestsForUser1 = 2;
        long maxResult = 2;
        long firstResult = 0;

        List<Vacation> list = vacationDao.getVacationsByUserId(USER_ID_1, maxResult, firstResult);
        Assert.assertNotNull(list);
        Assert.assertEquals(vacationRequestsForUser1, list.size());
        Assert.assertEquals(1L, list.get(0).getVacationId());
        Assert.assertEquals(2L, list.get(1).getVacationId());
        Assert.assertEquals(TOTAL_VACATIONS_IN_TABLE, JdbcTestUtils.countRowsInTable(jdbcTemplate, "vacations"));
    }

    @Test
    public void testGetVacationsByUserIdOffsetAndLimitSecond() {
        long vacationRequestsForUser1 = 2;
        long maxResult = 2;
        long firstResult = 2;

        List<Vacation> list = vacationDao.getVacationsByUserId(USER_ID_1, maxResult, firstResult);
        Assert.assertNotNull(list);
        Assert.assertEquals(vacationRequestsForUser1, list.size());
        Assert.assertEquals(3L, list.get(0).getVacationId());
        Assert.assertEquals(5L, list.get(1).getVacationId());
        Assert.assertEquals(TOTAL_VACATIONS_IN_TABLE, JdbcTestUtils.countRowsInTable(jdbcTemplate, "vacations"));
    }

    @Test
    public void testNoneVacationsByUserId() {
        long USER_ID_3 = 3;
        String sqlCondition = String.format(
                "user_id = %d",
                USER_ID_3
        );

        long maxResult = 5;
        long firstResult = 0;

        List<Vacation> list = vacationDao.getVacationsByUserId(USER_ID_3, firstResult, maxResult);
        Assert.assertNotNull(list);
        Assert.assertTrue(list.isEmpty());
        Assert.assertEquals(0, JdbcTestUtils.countRowsInTableWhere(jdbcTemplate, "vacations", sqlCondition));
    }

    @Test
    public void testVacationByUserIdNonexistentUser(){
        String sqlCondition = String.format(
                "user_id = %d",
                99L
        );

        long maxResult = 5;
        long firstResult = 0;

        List<Vacation> list = vacationDao.getVacationsByUserId(99L, firstResult, maxResult);
        Assert.assertNotNull(list);
        Assert.assertTrue(list.isEmpty());
        Assert.assertEquals(0, JdbcTestUtils.countRowsInTableWhere(jdbcTemplate, "vacations", sqlCondition));
    }

    @Test
    @Transactional
    public void testGetVacationById() {
        String sqlCondition = String.format(
                "vacation_id = %d AND user_id = %d AND from_date = '%s' AND to_date = '%s' AND state = %d",
                VACATION_ID,
                USER_ID_1,
                java.sql.Date.valueOf(FROM_DATE_1),
                java.sql.Date.valueOf(TO_DATE_1),
                STATE.getCode()
        );

        Optional<Vacation> vacation = vacationDao.getVacationById(VACATION_ID);

        Assert.assertNotNull(vacation);
        Assert.assertTrue(vacation.isPresent());
        Assert.assertEquals(USER_ID_1, vacation.get().getUser().getUserId());
        Assert.assertEquals(FROM_DATE_1, vacation.get().getFromDate());
        Assert.assertEquals(TO_DATE_1, vacation.get().getToDate());
        Assert.assertEquals(STATE, vacation.get().getVacationState());
        Assert.assertEquals(1, JdbcTestUtils.countRowsInTableWhere(jdbcTemplate, "vacations", sqlCondition));
    }

    @Test
    public void testGetVacationByIdNotFound() {
        String sqlCondition = String.format(
                "vacation_id = %d",
                100L
        );

        Optional<Vacation> vacation = vacationDao.getVacationById(100L);

        Assert.assertNotNull(vacation);
        Assert.assertTrue(vacation.isEmpty());
        Assert.assertEquals(0, JdbcTestUtils.countRowsInTableWhere(jdbcTemplate, "vacations", sqlCondition));
    }

    @Test
    public void testGetPendingVacations() {
        String sqlCondition = String.format(
                "state = %d AND user_id IN (SELECT user_id FROM users WHERE enterprise_id = %d)",
                VacationState.PENDING.getCode(),
                ENTERPRISE_ID_1
        );
        long maxResult = 5;
        long firstResult = 0;
        int pendingVacationsQuantity = 4;

        List<VacationFromUser> vacations = vacationDao.getPendingVacations(ENTERPRISE_ID_1, maxResult, firstResult);

        Assert.assertNotNull(vacations);
        Assert.assertEquals(pendingVacationsQuantity, vacations.size());
        Assert.assertEquals(pendingVacationsQuantity, JdbcTestUtils.countRowsInTableWhere(jdbcTemplate, "vacations", sqlCondition));
    }

    @Test
    public void testGetPendingVacationsOffsetAndLimitFirst() {
        long maxResult = 2;
        long firstResult = 0;

        List<VacationFromUser> list = vacationDao.getPendingVacations(ENTERPRISE_ID_1, maxResult, firstResult);
        Assert.assertNotNull(list);
        Assert.assertEquals(maxResult, list.size());
        Assert.assertEquals(1L, list.get(0).getVacationId());
        Assert.assertEquals(2L, list.get(1).getVacationId());
        Assert.assertEquals(TOTAL_VACATIONS_IN_TABLE, JdbcTestUtils.countRowsInTable(jdbcTemplate, "vacations"));
    }

    @Test
    public void testGetPendingVacationsOffsetAndLimitSecond() {
        long maxResult = 2;
        long firstResult = 2;

        List<VacationFromUser> list = vacationDao.getPendingVacations(ENTERPRISE_ID_1, maxResult, firstResult);
        Assert.assertNotNull(list);
        Assert.assertEquals(maxResult, list.size());
        Assert.assertEquals(4L, list.get(0).getVacationId());
        Assert.assertEquals(6L, list.get(1).getVacationId());
        Assert.assertEquals(TOTAL_VACATIONS_IN_TABLE, JdbcTestUtils.countRowsInTable(jdbcTemplate, "vacations"));
    }

    @Test
    public void testNonePendingVacations() {
        long ENTERPRISE_ID_2 = 2;
        String sqlCondition = String.format(
                "user_id IN (SELECT user_id FROM users WHERE enterprise_id = %d) AND state = %d",
                ENTERPRISE_ID_2,
                STATE.getCode()
        );
        long maxResult = 5;
        long firstResult = 0;

        List<VacationFromUser> list = vacationDao.getPendingVacations(ENTERPRISE_ID_2, maxResult, firstResult);
        Assert.assertNotNull(list);
        Assert.assertTrue(list.isEmpty());
        Assert.assertEquals(0, JdbcTestUtils.countRowsInTableWhere(jdbcTemplate, "vacations", sqlCondition));
    }


    @Test
    public void testGetPendingVacationsQuantity() {
        long expectedPendingVacationsQuantity = 4L;
        String sqlCondition = String.format(
                "user_id IN (SELECT user_id FROM users WHERE enterprise_id = %d) AND state = %d",
                ENTERPRISE_ID_1,
                STATE.getCode()
        );

        long pendingVacationsQuantity = vacationDao.getPendingVacationsQuantity(ENTERPRISE_ID_1);

        Assert.assertEquals(expectedPendingVacationsQuantity, pendingVacationsQuantity);
        Assert.assertEquals(pendingVacationsQuantity, JdbcTestUtils.countRowsInTableWhere(jdbcTemplate, "vacations", sqlCondition));
    }


    @Test
    public void testGetAcceptedVacationsByUserId() {
        String sqlCondition = String.format(
                "state = %d AND user_id = %d",
                VacationState.ACCEPTED.getCode(),
                USER_ID_1
        );
        long maxResult = 5;
        long firstResult = 0;
        int acceptedVacationsQuantity = 3;

        List<Vacation> vacations = vacationDao.getAcceptedVacationsByUserId(USER_ID_1, maxResult, firstResult);

        Assert.assertNotNull(vacations);
        Assert.assertEquals(acceptedVacationsQuantity, vacations.size());
        Assert.assertEquals(acceptedVacationsQuantity, JdbcTestUtils.countRowsInTableWhere(jdbcTemplate, "vacations", sqlCondition));
    }

    @Test
    public void testGetAcceptedVacationsByUserIdPageOne() {
        long maxResult = 2;
        long firstResult = 0;

        List<Vacation> list = vacationDao.getAcceptedVacationsByUserId(USER_ID_1, maxResult, firstResult);
        Assert.assertNotNull(list);
        Assert.assertEquals(maxResult, list.size());
        Assert.assertEquals(3L, list.get(0).getVacationId());
        Assert.assertEquals(5L, list.get(1).getVacationId());
        Assert.assertEquals(TOTAL_VACATIONS_IN_TABLE, JdbcTestUtils.countRowsInTable(jdbcTemplate, "vacations"));
    }

    @Test
    public void testGetAcceptedVacationsByUserIdPageTwo() {
        long maxResult = 2;
        long firstResult = 2;

        List<Vacation> list = vacationDao.getAcceptedVacationsByUserId(USER_ID_1, maxResult, firstResult);
        Assert.assertNotNull(list);
        Assert.assertEquals(1, list.size());
        Assert.assertEquals(9L, list.get(0).getVacationId());
        Assert.assertEquals(TOTAL_VACATIONS_IN_TABLE, JdbcTestUtils.countRowsInTable(jdbcTemplate, "vacations"));
    }


    @Test
    @Transactional
    public void testGetAcceptedVacationsByUserIdNonexistentUser() {
        long firstResult = 0;
        long maxResult = 2;

        List<Vacation> list = vacationDao.getAcceptedVacationsByUserId(99L, maxResult, firstResult);

        Assert.assertNotNull(list);
        Assert.assertTrue(list.isEmpty());
    }


    @Test
    public void testGetAcceptedVacationsByUserIdQuantity() {
        long expectedAcceptedVacationsQuantity = 3L;
        String sqlCondition = String.format(
                "user_id = %d AND state = %d",
                USER_ID_1,
                VacationState.ACCEPTED.getCode()
        );

        long acceptedVacationsQuantity = vacationDao.getAcceptedVacationsByUserIdQuantity(USER_ID_1);

        Assert.assertEquals(expectedAcceptedVacationsQuantity, acceptedVacationsQuantity);
        Assert.assertEquals(expectedAcceptedVacationsQuantity, JdbcTestUtils.countRowsInTableWhere(jdbcTemplate, "vacations", sqlCondition));
    }


    @Test
    public void testGetVacationsByUserIdQuantity() {
        long expectedTotalSize = 6L;
        String sqlCondition = String.format(
                "user_id = %d",
                USER_ID_1
        );

        long totalSize = vacationDao.getVacationsByUserIdQuantity(USER_ID_1);

        Assert.assertEquals(expectedTotalSize, totalSize);
        Assert.assertEquals(expectedTotalSize, JdbcTestUtils.countRowsInTableWhere(jdbcTemplate, "vacations", sqlCondition));
    }

    @Test
    @Transactional
    public void testDeleteOldVacations() {
        LocalDate limitDate = LocalDate.of(2025, 8, 27);
        int expectedVacationReqLeft = 4;
        String sqlCondition = String.format(
                "to_date >= DATE '%s'",
                Date.valueOf(limitDate)
        );

        vacationDao.deleteOldVacations(limitDate);

        Assert.assertEquals(expectedVacationReqLeft, JdbcTestUtils.countRowsInTableWhere(jdbcTemplate, "vacations", sqlCondition));
    }

    @Test
    public void testGetAcceptedVacations() {
        String sqlCondition = String.format(
                "state = %d",
                VacationState.ACCEPTED.getCode()
        );

        List<Vacation> list = vacationDao.getAcceptedVacations();

        Assert.assertNotNull(list);
        Assert.assertEquals(4, list.size());
        Assert.assertEquals(4, JdbcTestUtils.countRowsInTableWhere(jdbcTemplate, "vacations", sqlCondition));
    }

    @Test
    @Transactional
    public void testGetFutureVacationsPageOne(){
        long firstResult = 0;
        long maxResult = 2;

        List<VacationFromUser> list = vacationDao.getFutureVacations(ENTERPRISE_ID_1, maxResult, firstResult);

        Assert.assertNotNull(list);
        Assert.assertFalse(list.isEmpty());
        Assert.assertEquals(5L, list.get(0).getVacationId());
        Assert.assertEquals(9L, list.get(1).getVacationId());
    }

    @Test
    @Transactional
    public void testGetFutureVacationsPageTwo(){
        long firstResult = 2;
        long maxResult = 2;

        List<VacationFromUser> list = vacationDao.getFutureVacations(ENTERPRISE_ID_1, maxResult, firstResult);

        Assert.assertNotNull(list);
        Assert.assertFalse(list.isEmpty());
        Assert.assertEquals(10L, list.get(0).getVacationId());
        Assert.assertEquals(3L, list.get(1).getVacationId());
    }

    @Test
    @Transactional
    public void testGetFutureVacationsNonexistentEnterprise(){
        long firstResult = 0;
        long maxResult = 2;

        List<VacationFromUser> list = vacationDao.getFutureVacations(999L, maxResult, firstResult);

        Assert.assertTrue(list.isEmpty());
    }

    @Test
    @Transactional
    public void testGetFutureVacationsNoUsersForEnterprise(){
        long firstResult = 0;
        long maxResult = 2;

        List<VacationFromUser> list = vacationDao.getFutureVacations(5L, maxResult, firstResult);

        Assert.assertTrue(list.isEmpty());
    }

    @Test
    @Transactional
    public void testGetFutureVacationsNoAcceptedRequests(){
        long firstResult = 0;
        long maxResult = 2;

        List<VacationFromUser> list = vacationDao.getFutureVacations(4L, maxResult, firstResult);

        Assert.assertTrue(list.isEmpty());
    }

    @Test
    public void testGetFutureVacationsQuantity(){
        long expectedAmount = 4L;

        long amount = vacationDao.getFutureVacationsQuantity(ENTERPRISE_ID_1);

        Assert.assertEquals(expectedAmount, amount);
    }

    @Test
    public void testGetFutureVacationsQuantityNonexistentEnterprise(){
        long expectedAmount = 0;

        long amount = vacationDao.getFutureVacationsQuantity(999L);

        Assert.assertEquals(expectedAmount, amount);
    }

    @Test
    public void testGetFutureVacationsQuantityNoAcceptedRequests(){
        long expectedAmount = 0;

        long amount = vacationDao.getFutureVacationsQuantity(4L);

        Assert.assertEquals(expectedAmount, amount);
    }

    @Test
    public void testGetFutureVacationsQuantityNoUsersForEnterprise(){
        long expectedAmount = 0;

        long amount = vacationDao.getFutureVacationsQuantity(5L);

        Assert.assertEquals(expectedAmount, amount);
    }

}