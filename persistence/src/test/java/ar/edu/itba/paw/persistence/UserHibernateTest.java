package ar.edu.itba.paw.persistence;

import ar.edu.itba.paw.models.*;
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

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.PersistenceException;
import javax.sql.DataSource;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(classes = TestConfig.class)
@Sql(scripts = {"/setup-test-data.sql"})
public class UserHibernateTest {
    private static final String NEW_USERNAME = "paw";
    private static final String NEW_EMAIL = "email@paw";

    private static final String USERNAME = "user1";
    private static final String EMAIL = "email1";
    private static final String PASSWORD = "pass";
    private static final int VAC_LEFT = 5;
    private static final boolean USER_ENABLED = false;
    private static final LocalDate DATE_OF_BIRTH = LocalDate.of(1990, 5, 15);
    private static final String LANGUAGE_TAG = "en_US";
    private static final UserArea USER_AREA = UserArea.DATA;

    private static final String LONG_STRING = "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" +
                                            "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" +
                                            "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa"+
                                            "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa";

    private static final long ENTERPRISE_ID = 1;
    private static final long ENTERPRISE_ID_3 = 3;
    private static final long ENTERPRISE_ID_5 = 5;

    private static final long USER_ID = 1;
    private static final long USER_ID_2= 2;

    private static final long TOTAL_USERS_ON_VACATION = 8;
    private static final long TOTAL_USERS = 34;

    private static final Long TEAM_BETA = 3L;
    private static final Long NO_TEAM = 0L;

    private static final boolean ASC = true;
    private static final boolean DESC = false;


    private final Logger LOGGER = LoggerFactory.getLogger(UserHibernateTest.class);

    @Autowired
    private DataSource dataSource;
    @Autowired
    private UserDao userDao;
    @PersistenceContext
    private EntityManager entityManager;

    private JdbcTemplate jdbcTemplate;

    @Before
    public void setUp(){
        jdbcTemplate = new JdbcTemplate(dataSource);
    }

    @Test
    @Transactional
    public void testCreate(){
        String sqlCondition = String.format(
                "username='%s' AND user_email='%s' AND password='%s' AND user_enabled=%s AND vac_left=%d AND birthday='%s' AND role=%d" +
                        "AND language_tag='%s' AND user_area=%d AND enterprise_id=%d",
                NEW_USERNAME,
                NEW_EMAIL,
                PASSWORD,
                USER_ENABLED,
                VAC_LEFT,
                java.sql.Date.valueOf(DATE_OF_BIRTH),
                UserRole.EMPLOYEE.getCode(),
                LANGUAGE_TAG,
                USER_AREA.getCode(),
                ENTERPRISE_ID
        );


        final Optional<User> user = userDao.create(NEW_USERNAME, NEW_EMAIL, DATE_OF_BIRTH, PASSWORD, VAC_LEFT,UserRole.EMPLOYEE.getCode(), LANGUAGE_TAG, USER_AREA,ENTERPRISE_ID );
        entityManager.flush();


        Assert.assertNotNull(user);
        Assert.assertTrue(user.isPresent());
        Assert.assertEquals(NEW_USERNAME, user.get().getUsername());
        Assert.assertEquals(NEW_EMAIL, user.get().getUserEmail());
        Assert.assertEquals(DATE_OF_BIRTH, user.get().getBirthday());
        Assert.assertEquals(PASSWORD, user.get().getPassword());
        Assert.assertEquals(VAC_LEFT, user.get().getVacLeft());
        Assert.assertEquals(UserRole.EMPLOYEE.getCode(), user.get().getRole());
        Assert.assertEquals(LANGUAGE_TAG, user.get().getLanguageTag());
        Assert.assertEquals(USER_AREA, user.get().getUserArea());
        Assert.assertEquals(ENTERPRISE_ID, user.get().getEnterprise().getId());
        Assert.assertEquals(1, JdbcTestUtils.countRowsInTableWhere(jdbcTemplate, "users",sqlCondition)); // solution: flush
    }

    @Test(expected = PersistenceException.class)
    @Transactional
    public void testCreateEmptyUsername(){
        userDao.create(null, NEW_EMAIL, DATE_OF_BIRTH, PASSWORD, VAC_LEFT,UserRole.EMPLOYEE.getCode(), LANGUAGE_TAG, USER_AREA, ENTERPRISE_ID);
        entityManager.flush();
    }

    @Test(expected = PersistenceException.class)
    @Transactional
    public void testCreateEmptyEmail(){
        userDao.create(NEW_USERNAME, null, DATE_OF_BIRTH, PASSWORD, VAC_LEFT,UserRole.EMPLOYEE.getCode(), LANGUAGE_TAG, USER_AREA, ENTERPRISE_ID);
        entityManager.flush();
    }

    @Test(expected = PersistenceException.class)
    @Transactional
    public void testCreateEmptyPassword(){
        userDao.create(NEW_USERNAME, NEW_EMAIL, DATE_OF_BIRTH, null, VAC_LEFT,UserRole.EMPLOYEE.getCode(), LANGUAGE_TAG, USER_AREA, ENTERPRISE_ID);
        entityManager.flush();
    }

    @Test(expected = PersistenceException.class)
    @Transactional
    public void testCreateNonexistentEnterprise(){
        userDao.create(NEW_USERNAME, NEW_EMAIL, DATE_OF_BIRTH, PASSWORD, VAC_LEFT,UserRole.EMPLOYEE.getCode(), LANGUAGE_TAG, USER_AREA, 99L);
        entityManager.flush();
    }

    @Test(expected = PersistenceException.class)
    @Transactional
    public void testCreateWithSameEmail(){
        userDao.create(NEW_USERNAME, EMAIL, DATE_OF_BIRTH, PASSWORD, VAC_LEFT,UserRole.EMPLOYEE.getCode(), LANGUAGE_TAG, USER_AREA, ENTERPRISE_ID);
        entityManager.flush();
    }

    @Test(expected = PersistenceException.class)
    @Transactional
    public void testCreateWithSameUsername(){
        userDao.create(USERNAME, NEW_EMAIL, DATE_OF_BIRTH, PASSWORD, VAC_LEFT,UserRole.EMPLOYEE.getCode(), LANGUAGE_TAG, USER_AREA, ENTERPRISE_ID);
        entityManager.flush();
    }

    @Test(expected = PersistenceException.class)
    @Transactional
    public void testCreateEmptyLanguageTag(){
        userDao.create(NEW_USERNAME, NEW_EMAIL, DATE_OF_BIRTH, PASSWORD, VAC_LEFT,UserRole.EMPLOYEE.getCode(), null, USER_AREA, ENTERPRISE_ID);
        entityManager.flush();
    }

    @Test(expected = PersistenceException.class)
    @Transactional
    public void testCreateLongUsername(){
        userDao.create(LONG_STRING, NEW_EMAIL, DATE_OF_BIRTH, PASSWORD, VAC_LEFT, UserRole.EMPLOYEE.getCode(), LANGUAGE_TAG, USER_AREA, ENTERPRISE_ID);
        entityManager.flush();
    }

    @Test(expected = PersistenceException.class)
    @Transactional
    public void testCreateLongEmail(){
        userDao.create(NEW_USERNAME, LONG_STRING, DATE_OF_BIRTH, PASSWORD, VAC_LEFT, UserRole.EMPLOYEE.getCode(), LANGUAGE_TAG, USER_AREA, ENTERPRISE_ID);
        entityManager.flush();
    }

    @Test(expected = PersistenceException.class)
    @Transactional
    public void testCreateLongPassword(){
        userDao.create(NEW_USERNAME, NEW_EMAIL, DATE_OF_BIRTH, LONG_STRING, VAC_LEFT, UserRole.EMPLOYEE.getCode(), LANGUAGE_TAG, USER_AREA, ENTERPRISE_ID);
        entityManager.flush();
    }


    @Test
    public void testFindById(){
        final Optional<User> userFound = userDao.findById(USER_ID);

        Assert.assertNotNull(userFound);
        Assert.assertTrue(userFound.isPresent());
        Assert.assertEquals(USER_ID, userFound.get().getUserId());
        Assert.assertEquals(1, JdbcTestUtils.countRowsInTableWhere(jdbcTemplate, "users","user_id=" + USER_ID));
    }

    @Test
    public void testFindByIdNotFound(){
        long userId = 99L;
        final Optional<User> user = userDao.findById(userId);

        Assert.assertNotNull(user);
        Assert.assertFalse(user.isPresent());
        Assert.assertEquals(0, JdbcTestUtils.countRowsInTableWhere(jdbcTemplate, "users","user_id="+userId));
    }

    @Test
    public void testFindByUsername(){
        final Optional<User> user_found = userDao.findByUsername(USERNAME);

        Assert.assertNotNull(user_found);
        Assert.assertTrue(user_found.isPresent());
        Assert.assertEquals(USERNAME, user_found.get().getUsername());
        Assert.assertEquals(1, JdbcTestUtils.countRowsInTableWhere(jdbcTemplate, "users","username='"+ USERNAME +"'"));
    }

    @Test
    public void testFindByUsernameNotFound(){
        final Optional<User> user = userDao.findByUsername("aaa");

        Assert.assertFalse(user.isPresent());
        Assert.assertEquals(0, JdbcTestUtils.countRowsInTableWhere(jdbcTemplate, "users","username='aaa'"));
    }


    @Test
    public void testFindByEmail(){
        final Optional<User> user = userDao.findByEmail(EMAIL);

        Assert.assertNotNull(user);
        Assert.assertTrue(user.isPresent());
        Assert.assertEquals(EMAIL, user.get().getUserEmail());
        Assert.assertEquals(1, JdbcTestUtils.countRowsInTableWhere(jdbcTemplate, "users","user_email='"+ EMAIL +"'"));
    }

    @Test
    public void testFindByEmailNotFound(){
        final Optional<User> user = userDao.findByEmail("email");

        Assert.assertFalse(user.isPresent());
        Assert.assertEquals(0, JdbcTestUtils.countRowsInTableWhere(jdbcTemplate, "users","user_email='email'"));
    }


    @Test
    public void testFindAllOnVacationUsersPageOne(){
        String sqlCondition = String.format(
                "user_state = %d",
                UserState.ON_VACATION.getCode()
        );

        int maxResult = 2;
        int firstResult = 0;

        List<User> list = userDao.findAllOnVacationUsers(ENTERPRISE_ID, maxResult, firstResult);
        Assert.assertNotNull(list);
        Assert.assertEquals(maxResult, list.size());
        Assert.assertEquals(1L, list.get(0).getUserId());
        Assert.assertEquals(2L, list.get(1).getUserId());
        Assert.assertEquals(TOTAL_USERS_ON_VACATION, JdbcTestUtils.countRowsInTableWhere(jdbcTemplate, "users", sqlCondition));

    }

    @Test
    public void testFindAllOnVacationUsersPageTwo(){
        String sqlCondition = String.format(
                "user_state = %d",
                UserState.ON_VACATION.getCode()
        );

        int maxResult = 2;
        int firstResult = 2;

        List<User> list = userDao.findAllOnVacationUsers(ENTERPRISE_ID, maxResult, firstResult);
        Assert.assertNotNull(list);
        Assert.assertEquals(2, list.size());
        Assert.assertEquals(6L, list.get(0).getUserId());
        Assert.assertEquals(20L, list.get(1).getUserId());
        Assert.assertEquals(TOTAL_USERS_ON_VACATION, JdbcTestUtils.countRowsInTableWhere(jdbcTemplate, "users", sqlCondition));
    }

    @Test
    public void testFindAllOnVacationUsersNone(){
        long thirdEnterprise = 3;
        String sqlCondition = String.format(
                "user_state = %d AND enterprise_id = %d",
                UserState.ON_VACATION.getCode(),
                thirdEnterprise
        );

        int maxResult = 2;
        int firstResult = 0;

        List<User> list = userDao.findAllOnVacationUsers(thirdEnterprise, maxResult, firstResult);
        Assert.assertNotNull(list);
        Assert.assertTrue(list.isEmpty());
        Assert.assertEquals(0, JdbcTestUtils.countRowsInTableWhere(jdbcTemplate, "users", sqlCondition));
    }

    @Test
    public void testFindAllOnVacationUsersNonexistentEnterprise(){
        String sqlCondition = String.format(
                "user_state = %d AND enterprise_id = %d",
                UserState.ON_VACATION.getCode(),
                99L
        );

        int maxResult = 2;
        int firstResult = 0;

        List<User> list = userDao.findAllOnVacationUsers(99L, maxResult, firstResult);
        Assert.assertNotNull(list);
        Assert.assertTrue(list.isEmpty());
        Assert.assertEquals(0, JdbcTestUtils.countRowsInTableWhere(jdbcTemplate, "users", sqlCondition));
    }

    @Test
    public void testGetUsersOnVacationQuantity(){
        String sqlCondition = String.format(
                "user_state = %d",
                UserState.ON_VACATION.getCode()
        );

        long totalSize = userDao.getUsersOnVacationQuantity(ENTERPRISE_ID);

        Assert.assertEquals(4L, totalSize);
        Assert.assertEquals(TOTAL_USERS_ON_VACATION, JdbcTestUtils.countRowsInTableWhere(jdbcTemplate, "users", sqlCondition));
    }

    @Test
    @Transactional
    public void findAllUsersFromEnterprisePageOne(){
        long maxResult = 2;
        long firstResult = 0;

        List<User> users = userDao.findAllUsersFromEnterprise(ENTERPRISE_ID, maxResult, firstResult);

        Assert.assertNotNull(users);
        Assert.assertEquals(2,users.size());
        Assert.assertEquals(ENTERPRISE_ID, users.get(0).getEnterprise().getId());
        Assert.assertEquals(ENTERPRISE_ID, users.get(1).getEnterprise().getId());
        Assert.assertEquals(USER_ID, users.get(0).getUserId());
        Assert.assertEquals(USER_ID_2, users.get(1).getUserId());
    }


    @Test
    @Transactional
    public void findAllUsersFromEnterprisePageTwo(){
        long maxResult = 2;
        long firstResult = 2;

        List<User> users = userDao.findAllUsersFromEnterprise(ENTERPRISE_ID, maxResult, firstResult);

        Assert.assertNotNull(users);
        Assert.assertEquals(2,users.size());
        Assert.assertEquals(ENTERPRISE_ID, users.get(0).getEnterprise().getId());
        Assert.assertEquals(ENTERPRISE_ID, users.get(1).getEnterprise().getId());
        Assert.assertEquals(3L, users.get(0).getUserId());
        Assert.assertEquals(5L, users.get(1).getUserId());
    }

    @Test
    @Transactional
    public void testFindAllUsersFromEnterpriseNoneFound(){
        String sqlCondition = String.format(
                "enterprise_id = %d",
                ENTERPRISE_ID_5
        );

        long maxResult = 2;
        long firstResult = 0;

        List<User> users = userDao.findAllUsersFromEnterprise(ENTERPRISE_ID_5, maxResult, firstResult);

        Assert.assertTrue(users.isEmpty());
        Assert.assertEquals(0, JdbcTestUtils.countRowsInTableWhere(jdbcTemplate, "users", sqlCondition));
    }

    // necesita flush para funcionar
    @Test
    @Transactional
    public void testDeleteUser(){
        userDao.delete(USER_ID);
        entityManager.flush();
        Assert.assertEquals(0, JdbcTestUtils.countRowsInTableWhere(jdbcTemplate, "users","user_id="+USER_ID));
    }

    @Test
    @Transactional
    public void testDeleteUserNotPresent(){

        int beforeFunc = JdbcTestUtils.countRowsInTable(jdbcTemplate, "users");

        userDao.delete(99L);
        entityManager.flush();

        int afterFunc = JdbcTestUtils.countRowsInTable(jdbcTemplate, "users");

        Assert.assertEquals(beforeFunc, afterFunc);
        Assert.assertEquals(TOTAL_USERS, beforeFunc);
        Assert.assertEquals(TOTAL_USERS, afterFunc);
    }

    @Test
    @Transactional
    public void testGetNextBirthday(){
        LocalDate dateFrom = LocalDate.of(1990,5,15);

        List<User> list = userDao.getNextBirthday(ENTERPRISE_ID, dateFrom);

        Assert.assertNotNull(list);
        Assert.assertEquals(10, list.size());
        Assert.assertEquals(1L, list.get(0).getUserId());
        Assert.assertEquals(11L, list.get(1).getUserId());
        Assert.assertEquals(2L, list.get(2).getUserId());
        Assert.assertEquals(3L, list.get(3).getUserId());
        Assert.assertEquals(21L, list.get(4).getUserId());
        Assert.assertEquals(5L, list.get(5).getUserId());
        Assert.assertEquals(12L, list.get(6).getUserId());
        Assert.assertEquals(26L, list.get(7).getUserId());
        Assert.assertEquals(20L, list.get(8).getUserId());
        Assert.assertEquals(6L, list.get(9).getUserId());
    }

    @Test
    @Transactional
    public void testGetNextBirthdayWithNextYear(){
        LocalDate dateFrom = LocalDate.of(1990, 8, 1);

        List<User> list = userDao.getNextBirthday(ENTERPRISE_ID, dateFrom);

        Assert.assertNotNull(list);
        Assert.assertEquals(21L, list.get(0).getUserId());
        Assert.assertEquals(5L, list.get(1).getUserId());
        Assert.assertEquals(12L, list.get(2).getUserId());
        Assert.assertEquals(26L, list.get(3).getUserId());
        Assert.assertEquals(20L, list.get(4).getUserId());
        Assert.assertEquals(6L, list.get(5).getUserId());
        Assert.assertEquals(13L, list.get(6).getUserId());
        Assert.assertEquals(14L, list.get(7).getUserId());
        Assert.assertEquals(29L, list.get(8).getUserId());
        Assert.assertEquals(10L, list.get(9).getUserId());
    }


    @Test
    @Transactional
    public void testGetNextBirthdayNotEnabledUsers(){
        LocalDate dateFrom = LocalDate.of(1990, 1, 1);

        List<User> list = userDao.getNextBirthday(ENTERPRISE_ID, dateFrom);

        Assert.assertNotNull(list);
        for(User user: list){
            Assert.assertTrue(user.getUserEnabled());
        }
    }

    @Test
    @Transactional
    public void testGetNextBirthdayFromOneEnterprise(){
        LocalDate dateFrom = LocalDate.of(1990, 1, 1);

        List<User> list = userDao.getNextBirthday(ENTERPRISE_ID_3, dateFrom);

        Assert.assertNotNull(list);
        Assert.assertEquals(2, list.size());
        Assert.assertEquals(25, list.get(0).getUserId());
        Assert.assertEquals(30, list.get(1).getUserId());
    }

    @Test
    @Transactional
    public void testGetNextBirthdayNoUsers(){
        LocalDate dateFrom = LocalDate.of(1990, 1, 1);

        List<User> list = userDao.getNextBirthday(ENTERPRISE_ID_5, dateFrom);

        Assert.assertNotNull(list);
        Assert.assertTrue(list.isEmpty());
    }

    @Test
    @Transactional
    public void testGetNextBirthdayLeapYear(){
        LocalDate dateFrom = LocalDate.of(1990, 2, 28);

        List<User> list = userDao.getNextBirthday(ENTERPRISE_ID, dateFrom);

        Assert.assertNotNull(list);
        Assert.assertEquals(29L, list.get(0).getUserId());
    }

    @Test
    @Transactional
    public void testFindByUserAreaPageOne(){
        long maxResult = 2;
        long firstResult = 0;

        List<User> list = userDao.findByUserArea(USER_AREA, ENTERPRISE_ID, NO_TEAM, ASC, maxResult, firstResult);

        Assert.assertNotNull(list);
        Assert.assertEquals(maxResult, list.size());
        Assert.assertEquals(14L, list.get(0).getUserId());
        Assert.assertEquals(USER_AREA, list.get(0).getUserArea());
        Assert.assertEquals(20L, list.get(1).getUserId());
        Assert.assertEquals(USER_AREA, list.get(1).getUserArea());
    }

    @Test
    @Transactional
    public void testFindByUserAreaPageTwo(){
        long maxResult = 2;
        long firstResult = 2;

        List<User> list = userDao.findByUserArea(USER_AREA, ENTERPRISE_ID, NO_TEAM, ASC, maxResult, firstResult);

        Assert.assertNotNull(list);
        Assert.assertEquals(1, list.size());
        Assert.assertEquals(21L, list.get(0).getUserId());
        Assert.assertEquals(USER_AREA, list.get(0).getUserArea());
    }

    @Test
    @Transactional
    public void testFindByUserAreaPageOneDesc(){
        long maxResult = 2;
        long firstResult = 0;

        List<User> list = userDao.findByUserArea(USER_AREA, ENTERPRISE_ID, NO_TEAM, DESC, maxResult, firstResult);

        Assert.assertNotNull(list);
        Assert.assertEquals(maxResult, list.size());
        Assert.assertEquals(21L, list.get(0).getUserId());
        Assert.assertEquals(USER_AREA, list.get(0).getUserArea());
        Assert.assertEquals(20L, list.get(1).getUserId());
        Assert.assertEquals(USER_AREA, list.get(1).getUserArea());
    }

    @Test
    @Transactional
    public void testFindByUserAreaPageTwoDesc(){
        long maxResult = 2;
        long firstResult = 2;

        List<User> list = userDao.findByUserArea(USER_AREA, ENTERPRISE_ID, NO_TEAM, DESC, maxResult, firstResult);

        Assert.assertNotNull(list);
        Assert.assertEquals(1, list.size());
        Assert.assertEquals(14L, list.get(0).getUserId());
        Assert.assertEquals(USER_AREA, list.get(0).getUserArea());
    }

    @Test
    @Transactional
    public void testFindByUserAreaNone(){
        String sqlCondition = String.format(
                "user_area = %d AND enterprise_id = %d",
                UserArea.FINANCE.getCode(),
                ENTERPRISE_ID
        );

        long maxResult = 2;
        long firstResult = 0;

        List<User> list = userDao.findByUserArea(UserArea.FINANCE, ENTERPRISE_ID, NO_TEAM, ASC, maxResult, firstResult);

        Assert.assertNotNull(list);
        Assert.assertTrue(list.isEmpty());
        Assert.assertEquals(0, JdbcTestUtils.countRowsInTableWhere(jdbcTemplate, "users",sqlCondition));
    }

    @Test
    @Transactional
    public void testFindByUserAreaWithTeamPageOne(){
        long maxResult = 2;
        long firstResult = 0;

        List<User> list = userDao.findByUserArea(UserArea.FRONT_END, 2L, TEAM_BETA, ASC, maxResult, firstResult);

        Assert.assertNotNull(list);
        Assert.assertEquals(maxResult, list.size());
        Assert.assertEquals(7L, list.get(0).getUserId());
        Assert.assertEquals(UserArea.FRONT_END, list.get(0).getUserArea());
        Assert.assertEquals(8L, list.get(1).getUserId());
        Assert.assertEquals(UserArea.FRONT_END, list.get(1).getUserArea());
    }

    @Test
    @Transactional
    public void testFindByUserAreaWithTeamPageTwo(){
        long maxResult = 2;
        long firstResult = 2;

        List<User> list = userDao.findByUserArea(UserArea.FRONT_END, 2L, TEAM_BETA, ASC, maxResult, firstResult);

        Assert.assertNotNull(list);
        Assert.assertEquals(1, list.size());
        Assert.assertEquals(9L, list.get(0).getUserId());
        Assert.assertEquals(UserArea.FRONT_END, list.get(0).getUserArea());
    }

    @Test
    @Transactional
    public void testFindByUserAreaWithTeamPageOneDesc(){
        long maxResult = 2;
        long firstResult = 0;

        List<User> list = userDao.findByUserArea(UserArea.FRONT_END, 2L, TEAM_BETA, DESC, maxResult, firstResult);

        Assert.assertNotNull(list);
        Assert.assertEquals(maxResult, list.size());
        Assert.assertEquals(9L, list.get(0).getUserId());
        Assert.assertEquals(UserArea.FRONT_END, list.get(0).getUserArea());
        Assert.assertEquals(8L, list.get(1).getUserId());
        Assert.assertEquals(UserArea.FRONT_END, list.get(1).getUserArea());
    }

    @Test
    @Transactional
    public void testFindByUserAreaWithTeamPageTwoDesc(){
        long maxResult = 2;
        long firstResult = 2;

        List<User> list = userDao.findByUserArea(UserArea.FRONT_END, 2L, TEAM_BETA, DESC, maxResult, firstResult);

        Assert.assertNotNull(list);
        Assert.assertEquals(1, list.size());
        Assert.assertEquals(7L, list.get(0).getUserId());
        Assert.assertEquals(UserArea.FRONT_END, list.get(0).getUserArea());
    }

    @Test
    public void testFindByUserAreaNonexistentTeam(){
        String sqlCondition = String.format(
                "team_id = %d",
                99L
        );

        long maxResult = 2;
        long firstResult = 0;

        List<User> list = userDao.findByUserArea(UserArea.FRONT_END, ENTERPRISE_ID, 99L, ASC, maxResult, firstResult);

        Assert.assertNotNull(list);
        Assert.assertTrue(list.isEmpty());
        Assert.assertEquals(0, JdbcTestUtils.countRowsInTableWhere(jdbcTemplate, "teams",sqlCondition));
    }

    @Test
    public void testFindByUserAreaPageBeyondRange(){
        long maxResult = 2;
        long firstResult = 999L;

        List<User> list = userDao.findByUserArea(UserArea.FRONT_END, 2L, TEAM_BETA, ASC, maxResult, firstResult);

        Assert.assertNotNull(list);
        Assert.assertTrue(list.isEmpty());
    }



    @Test
    public void testFindAllByEnterpriseAmount(){
        String sqlCondition = String.format(
                "enterprise_id = %d AND user_enabled = %b",
                ENTERPRISE_ID,
                true
        );

        int amount = userDao.findAllByEnterpriseAmount(ENTERPRISE_ID);
        Assert.assertEquals(14, amount);
        Assert.assertEquals(14, JdbcTestUtils.countRowsInTableWhere(jdbcTemplate, "users",sqlCondition));
    }

    @Test
    @Transactional
    public void testRequestEvaluations(){
        String beforeFuncCondition = String.format(
                "pending_evaluation = %b AND user_enabled = %b AND user_id IN (%s)",
                false,
                true,
                "30,25"
        );
        int beforeFunc = JdbcTestUtils.countRowsInTableWhere(jdbcTemplate, "users", beforeFuncCondition);

        int amount = userDao.requestEvaluations(ENTERPRISE_ID_3);

        String afterFuncCondition = String.format(
                "pending_evaluation = %b AND user_enabled = %b AND user_id IN (%s)",
                true,
                true,
                "30,25"
        );
        int afterFunc = JdbcTestUtils.countRowsInTableWhere(jdbcTemplate, "users", afterFuncCondition);

        Assert.assertEquals(amount, beforeFunc);
        Assert.assertEquals(amount, afterFunc);
        Assert.assertEquals(beforeFunc, afterFunc);
    }

    @Test
    @Transactional
    public void testRequestEvaluationsNoUsers(){
        int amount = userDao.requestEvaluations(ENTERPRISE_ID_5);

        Assert.assertEquals(0, amount);
    }

    @Test
    @Transactional
    public void testRequestEvaluationsNonexistentEnterprise(){
        int amount = userDao.requestEvaluations(999L);

        Assert.assertEquals(0, amount);
    }

    @Test
    @Transactional
    public void testRequestEvaluationsAlreadyRequested(){
        long enterprise4 = 4L;
        int amount = userDao.requestEvaluations(enterprise4);

        Assert.assertEquals(0, amount);
    }

    @Test
    @Transactional
    public void testMarkEvaluationAsDone(){
        String beforeFuncCondition = String.format(
                "pending_evaluation = %b AND user_enabled = %b AND user_id = %d",
                true,
                true,
                1
        );
        int beforeFunc = JdbcTestUtils.countRowsInTableWhere(jdbcTemplate, "users", beforeFuncCondition);

        int amount = userDao.markEvaluationAsDone(USER_ID);

        String afterFuncCondition = String.format(
                "pending_evaluation = %b AND user_enabled = %b AND user_id = %d",
                false,
                true,
                1
        );
        int afterFunc = JdbcTestUtils.countRowsInTableWhere(jdbcTemplate, "users", afterFuncCondition);

        Assert.assertEquals(amount, beforeFunc);
        Assert.assertEquals(amount, afterFunc);
        Assert.assertEquals(afterFunc, beforeFunc);
    }

    @Test
    @Transactional
    public void testMarkEvaluationAsDoneNonexistentUser(){
        int amount = userDao.markEvaluationAsDone(999L);
        Assert.assertEquals(0, amount);
    }

    @Test
    @Transactional
    public void testMarkEvaluationAsDoneAlreadyMarked(){
        long userId3 = 3L;
        int amount = userDao.markEvaluationAsDone(userId3);
        Assert.assertEquals(0, amount);
    }

    @Test
    @Transactional
    public void testCancelEvaluations(){
        String beforeFuncCondition = String.format(
                "pending_evaluation = %b AND user_enabled = %b AND user_id IN (%s)",
                true,
                true,
                "1,2,10,12,13"
        );
        int beforeFunc = JdbcTestUtils.countRowsInTableWhere(jdbcTemplate, "users", beforeFuncCondition);

        int amount = userDao.cancelEvaluations(ENTERPRISE_ID);

        String afterFuncCondition = String.format(
                "pending_evaluation = %b AND user_enabled = %b AND user_id IN (%s)",
                false,
                true,
                "1,2,10,12,13"
        );
        int afterFunc = JdbcTestUtils.countRowsInTableWhere(jdbcTemplate, "users", afterFuncCondition);

        Assert.assertEquals(amount, beforeFunc);
        Assert.assertEquals(amount, afterFunc);
        Assert.assertEquals(beforeFunc, afterFunc);
    }

    @Test
    @Transactional
    public void testCancelEvaluationsNoUser(){
        int amount = userDao.cancelEvaluations(ENTERPRISE_ID_5);

        Assert.assertEquals(0, amount);
    }

    @Test
    @Transactional
    public void testCancelEvaluationsNonexistentEnterprise(){
        int amount = userDao.cancelEvaluations(999L);

        Assert.assertEquals(0, amount);
    }

    @Test
    @Transactional
    public void testCancelEvaluationsAlreadyCancelled(){
        long enterprise6 = 6L;
        int amount = userDao.cancelEvaluations(enterprise6);

        Assert.assertEquals(0, amount);
    }

}
