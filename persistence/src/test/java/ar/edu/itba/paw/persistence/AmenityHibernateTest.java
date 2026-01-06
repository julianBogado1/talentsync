package ar.edu.itba.paw.persistence;


import ar.edu.itba.paw.models.Amenity;
import ar.edu.itba.paw.models.Enterprise;
import ar.edu.itba.paw.models.Room;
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
import java.util.ArrayList;
import java.util.List;

@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(classes = TestConfig.class)
@Sql(scripts = {"/setup-test-data.sql"})
public class AmenityHibernateTest {
    private static final long AMENITY_ID = 1;
    private static final String AMENITY_NAME = "Silla";
    private static final long ENTERPRISE_ID_1 = 1;
    private static final long ROOM_ID = 3;

    private static final String EXISTENT_AMENITY_NAME = "inodoro";

    private Enterprise enterprise;
    private Room room;

    @Autowired
    private DataSource dataSource;
    @Autowired
    private AmenityDao amenityDao;

    @PersistenceContext
    private EntityManager entityManager;

    private JdbcTemplate jdbcTemplate;

    @Before
    public void setUp() {
        jdbcTemplate = new JdbcTemplate(dataSource);
        enterprise = entityManager.find(Enterprise.class, ENTERPRISE_ID_1);
        room = entityManager.find(Room.class, ROOM_ID);
    }

    @Test
    @Transactional
    public void testCreateAmenity(){
        String sqlCondition = String.format(
                "name = '%s' AND enterprise_id = %d",
                AMENITY_NAME,
                ENTERPRISE_ID_1
        );

        Amenity amenity = amenityDao.createAmenity(AMENITY_NAME, enterprise);
        entityManager.flush();

        Assert.assertNotNull(amenity);
        Assert.assertEquals(AMENITY_NAME, amenity.getName());
        Assert.assertEquals(enterprise.getId(), amenity.getEnterprise().getId());
        Assert.assertEquals(1, JdbcTestUtils.countRowsInTableWhere(jdbcTemplate, "amenity_types", sqlCondition));
    }

    @Test(expected = PersistenceException.class)
    @Transactional
    public void testCreateAmenityWithRepeatedNameAndEnterprise(){
        amenityDao.createAmenity(EXISTENT_AMENITY_NAME, enterprise);
        entityManager.flush();
    }

    @Test(expected = PersistenceException.class)
    @Transactional
    public void testCreateAmenityWithNullName(){
        amenityDao.createAmenity(null, enterprise);
        entityManager.flush();
    }

    @Test(expected = PersistenceException.class)
    @Transactional
    public void testCreateAmenityWithNullEnterprise(){
        amenityDao.createAmenity(AMENITY_NAME, null);
        entityManager.flush();
    }

    @Test(expected = PersistenceException.class)
    @Transactional
    public void testCreateAmenityWithLongName(){
        String name = "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa";
        amenityDao.createAmenity(name, enterprise);
        entityManager.flush();
    }

    @Test
    public void testFindByEnterprise(){
        List<Amenity> amenityList = amenityDao.findByEnterprise(enterprise);

        Assert.assertNotNull(amenityList);
        Assert.assertEquals(3, amenityList.size());
        Assert.assertTrue(amenityList.stream().anyMatch(a -> a.getId() == AMENITY_ID));
        Assert.assertTrue(amenityList.stream().anyMatch(a -> a.getId() == 2));

    }

    @Test
    public void testFindByEnterpriseNotPresent(){
        List<Amenity> amenityList = amenityDao.findByEnterprise(null);

        Assert.assertNotNull(amenityList);
        Assert.assertEquals(0, amenityList.size());

    }


    @Test
    @Transactional
    public void testProcessAmenities(){
        String sqlCondition = String.format(
                "room_id = %d AND amenity_id IN (%s)",
                ROOM_ID,
                "3,4"
        );

        List<Long> amenityList = new ArrayList<>();
        amenityList.add(3L);
        amenityList.add(4L);

        amenityDao.processAmenities(room, amenityList);
        entityManager.flush();

        Assert.assertEquals(2, JdbcTestUtils.countRowsInTableWhere(jdbcTemplate, "amenities", sqlCondition));
    }

    @Test
    @Transactional
    public void testProcessAmenitiesNullRoom(){
        String sqlCondition = String.format(
                "room_id = %d AND amenity_id IN (%s)",
                ROOM_ID,
                "3,4"
        );

        List<Long> amenityList = new ArrayList<>();
        amenityList.add(3L);
        amenityList.add(4L);

        amenityDao.processAmenities(null, amenityList);

        Assert.assertEquals(0, JdbcTestUtils.countRowsInTableWhere(jdbcTemplate, "amenities", sqlCondition));
    }

    @Test
    @Transactional
    public void testProcessAmenitiesNullAmenityList(){
        String sqlCondition = String.format(
                "room_id = %d AND amenity_id IN (%s)",
                ROOM_ID,
                "1,2"
        );

        int beforeFuncAmount = JdbcTestUtils.countRowsInTableWhere(jdbcTemplate, "amenities", sqlCondition);

        amenityDao.processAmenities(room, null);

        int afterFuncAmount = JdbcTestUtils.countRowsInTableWhere(jdbcTemplate, "amenities", sqlCondition);

        Assert.assertEquals(beforeFuncAmount, afterFuncAmount);
    }

    @Transactional
    @Test
    public void testProcessAmenitiesEmptyAmenitiesList(){
        String sqlCondition = String.format(
                "room_id = %d AND amenity_id IN (%s)",
                ROOM_ID,
                "1,2"
        );

        int beforeFuncAmount = JdbcTestUtils.countRowsInTableWhere(jdbcTemplate, "amenities", sqlCondition);

        List<Long> emptyList = new ArrayList<Long>();
        amenityDao.processAmenities(room, emptyList);

        int afterFuncAmount = JdbcTestUtils.countRowsInTableWhere(jdbcTemplate, "amenities", sqlCondition);

        Assert.assertEquals(beforeFuncAmount, afterFuncAmount);
    }
}
