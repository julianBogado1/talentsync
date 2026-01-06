package ar.edu.itba.paw.persistence;

import ar.edu.itba.paw.models.Enterprise;
import ar.edu.itba.paw.models.Image;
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
import java.util.List;
import java.util.Optional;

@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(classes = TestConfig.class)
@Sql(scripts = {"/setup-test-data.sql"})
public class EnterpriseHibernateTest {
    // SET 1
    private static final long ENTERPRISE_ID_1 = 1;
    private static final String NAME1 = "AAA";
    private static final String MISSION1= "build1";
    private static final String VALUES1 = "work1";
    // SET 4
    private static final long ENTERPRISE_ID_4 = 4;
    private static final String NAME4 = "DDD";
    private static final String MISSION4 = "build4";
    private static final String VALUES4 = "work4";
    // nonexistent set
    private static final String NEW_NAME = "new enterprise";
    private static final String NEW_MISSION = "new building";
    private static final String NEW_VALUES = "new values";
    private static final long PHOTO_ID = 1;

    private Image image;
    private final static int TOTAL_ENTERPRISE_QUANTITY = 6;
    private final static String LONG_STRING = "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" +
                                                "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" +
                                                "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" +
                                                "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" +
                                                "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" +
                                                "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" +
                                                "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" +
                                                "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa";

    @Autowired
    private DataSource dataSource;
    @Autowired
    private EnterpriseDao enterpriseDao;
    @PersistenceContext
    private EntityManager entityManager;

    private JdbcTemplate jdbcTemplate;

    @Before
    public void setUp() {
        jdbcTemplate = new JdbcTemplate(dataSource);
        image = entityManager.find(Image.class, PHOTO_ID);
    }

    @Test
    @Transactional
    public void testCreateEnterprise(){
        final Optional<Enterprise> enterprise = enterpriseDao.create(NEW_NAME, NEW_MISSION, NEW_VALUES, image);
        entityManager.flush();

        Assert.assertNotNull(enterprise);
        Assert.assertTrue(enterprise.isPresent());
        Assert.assertEquals(NEW_NAME, enterprise.get().getName());
        Assert.assertEquals(NEW_MISSION, enterprise.get().getMission());
        Assert.assertEquals(NEW_VALUES, enterprise.get().getValues());

        String sqlCondition = String.format(
                "name='%s' AND mission='%s' AND e_values='%s'",
                NEW_NAME, NEW_MISSION, NEW_VALUES);
        Assert.assertEquals(1, JdbcTestUtils.countRowsInTableWhere(jdbcTemplate, "enterprise", sqlCondition ));
    }

    @Test(expected = PersistenceException.class)
    @Transactional
    public void testCreateEnterpriseNonexistentPhoto(){
        Image invalidImage = new Image(99L, null);
        enterpriseDao.create(NEW_NAME, NEW_MISSION, NEW_VALUES, invalidImage);
        entityManager.flush();
    }


    @Test(expected = PersistenceException.class)
    @Transactional
    public void testCreateEnterpriseNullName(){
        enterpriseDao.create(null, NEW_MISSION, NEW_VALUES, image);
        entityManager.flush();
    }


    @Test(expected = PersistenceException.class)
    @Transactional
    public void testCreateEnterpriseSameName(){
        enterpriseDao.create(NAME1, NEW_MISSION, NEW_VALUES, image);
        entityManager.flush();
    }

    @Test(expected = PersistenceException.class)
    @Transactional
    public void testCreateEnterpriseWithLongName(){
        enterpriseDao.create(LONG_STRING, NEW_MISSION, NEW_VALUES, image);
        entityManager.flush();
    }


    @Test(expected = PersistenceException.class)
    @Transactional
    public void testCreateEnterpriseWithLongMission(){
        enterpriseDao.create(NEW_NAME, LONG_STRING, NEW_VALUES, image);
        entityManager.flush();
    }


    @Test(expected = PersistenceException.class)
    @Transactional
    public void testCreateEnterpriseWithLongValues(){
        enterpriseDao.create(NEW_NAME, NEW_MISSION, LONG_STRING, image);
        entityManager.flush();
    }


    @Test
    public void testFindById(){
        final Optional<Enterprise> enterprise = enterpriseDao.findById(ENTERPRISE_ID_1);
        String sqlCondition = String.format(
                "id = %d AND name = '%s' AND mission = '%s' AND e_values = '%s'",
                ENTERPRISE_ID_1,
                NAME1,
                MISSION1,
                VALUES1
        );

        Assert.assertNotNull(enterprise);
        Assert.assertTrue(enterprise.isPresent());
        Assert.assertEquals(NAME1, enterprise.get().getName());
        Assert.assertEquals(MISSION1, enterprise.get().getMission());
        Assert.assertEquals(VALUES1, enterprise.get().getValues());

        Assert.assertEquals(1, JdbcTestUtils.countRowsInTableWhere(jdbcTemplate, "enterprise", sqlCondition));
    }

    @Test
    public void testFindByIdNotPresent(){
        final Optional<Enterprise> enterprise = enterpriseDao.findById(99L);

        Assert.assertNotNull(enterprise);
        Assert.assertFalse(enterprise.isPresent());
        Assert.assertEquals(0, JdbcTestUtils.countRowsInTableWhere(jdbcTemplate, "enterprise", "id="+99 ));
    }

    @Test
    public void testFindByName(){
        String sqlCondition = String.format(
                "name = '%s' AND mission = '%s' AND e_values = '%s'",
                NAME4,
                MISSION4,
                VALUES4
        );

        final Optional<Enterprise> enterprise = enterpriseDao.findByName(NAME4);

        Assert.assertNotNull(enterprise);
        Assert.assertTrue(enterprise.isPresent());
        Assert.assertEquals(NAME4, enterprise.get().getName());
        Assert.assertEquals(MISSION4, enterprise.get().getMission());
        Assert.assertEquals(VALUES4, enterprise.get().getValues());

        Assert.assertEquals(1, JdbcTestUtils.countRowsInTableWhere(jdbcTemplate, "enterprise", sqlCondition ));
    }

    @Test
    public void findByNameNotPresent() {
        String name = "JULIO";
        String sqlCondition = String.format(
                "name = '%s'",
                name
        );

        final Optional<Enterprise> enterprise = enterpriseDao.findByName(name);

        Assert.assertNotNull(enterprise);
        Assert.assertFalse(enterprise.isPresent());
        Assert.assertEquals(0, JdbcTestUtils.countRowsInTableWhere(jdbcTemplate, "enterprise", sqlCondition));
    }

    @Test
    public void testFindAllPageOne(){
        long maxResult = 2L;
        long firstResult = 0;

        List<Enterprise> enterprises = enterpriseDao.findAll(maxResult, firstResult);

        Assert.assertNotNull(enterprises);
        Assert.assertEquals(2, enterprises.size());
        Assert.assertEquals(1L,enterprises.get(0).getId());
        Assert.assertEquals(2L, enterprises.get(1).getId());
    }

    @Test
    public void testFindAllPageTwo(){
        long maxResult = 2L;
        long firstResult = 2;

        List<Enterprise> enterprises = enterpriseDao.findAll(maxResult, firstResult);

        Assert.assertNotNull(enterprises);
        Assert.assertEquals(2, enterprises.size());
        Assert.assertEquals(3L,enterprises.get(0).getId());
        Assert.assertEquals(4L, enterprises.get(1).getId());
    }

    @Test
    public void testFindAllHighPageNumber(){
        long maxResult = 2L;
        long firstResult = 99L;

        List<Enterprise> enterprises = enterpriseDao.findAll(maxResult, firstResult);

        Assert.assertNotNull(enterprises);
        Assert.assertTrue(enterprises.isEmpty());
    }

    @Test
    @Transactional
    public void testFindEnterprisesAmount(){
        long enterpriseAmount = enterpriseDao.findEnterprisesAmount();
        Assert.assertEquals(TOTAL_ENTERPRISE_QUANTITY, enterpriseAmount);
    }
}
