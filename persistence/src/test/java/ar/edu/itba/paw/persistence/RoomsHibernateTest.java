package ar.edu.itba.paw.persistence;


import ar.edu.itba.paw.models.Room;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.simple.SimpleJdbcInsert;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;
import org.springframework.test.jdbc.JdbcTestUtils;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.PersistenceException;
import javax.sql.DataSource;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(classes = TestConfig.class)
@Sql(scripts = {"/setup-test-data.sql"})
public class RoomsHibernateTest {

    //private Logger LOGGER = LoggerFactory.getLogger(RoomJdbcDao.class);

    private static final long ENTERPRISE_ID_1 = 1;
    private static final long ENTERPRISE_ID_2 = 2;
    private static final long ROOM_ID_1 = 1;
    private static final long ROOM_ID_2 = 2;
    private static final String BUILDING = "Madero";
    private static final String NAME_1 = "Sala 1";
    private static final String NAME_2 = "Sala 2";
    private static final String NEW_ROOM_NAME = "Sala 3";
    private static final int FLOOR = 1;
    private static final int FLOOR_2 = 0;
    private static final int CAPACITY = 10;
    private static final LocalDateTime START_DATE_1 = LocalDateTime.of(2017, 1, 1, 13, 0);
    private static final LocalDateTime END_DATE_1 = LocalDateTime.of(2017, 1, 1, 14, 0);
    private static final LocalDateTime START_DATE_2 = LocalDateTime.of(2017, 1, 1, 8, 0);
    private static final LocalDateTime END_DATE_2 = LocalDateTime.of(2017, 1, 1, 10, 0);

    private static final String LONG_STRING = "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" +
            "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" +
            "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa"+
            "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa";

    @Autowired
    private DataSource dataSource;
    @Autowired
    private RoomDao roomDao;
    @PersistenceContext
    EntityManager entityManager;

    private JdbcTemplate jdbcTemplate;

    @Before
    public void setUp() {
        jdbcTemplate = new JdbcTemplate(dataSource);
    }

    @Test
    @Transactional
    public void testCreateRoom(){
        String sqlCondition = String.format(
                "enterprise_id = %d AND building = '%s' AND name = '%s' AND floor = %d AND capacity = %d",
                ENTERPRISE_ID_1,
                BUILDING,
                NEW_ROOM_NAME,
                FLOOR,
                CAPACITY
        );

        Room room = roomDao.create(ENTERPRISE_ID_1, BUILDING, NEW_ROOM_NAME, FLOOR, CAPACITY);
        entityManager.flush();

        Assert.assertEquals(ENTERPRISE_ID_1, room.getEnterprise().getId());
        Assert.assertEquals(BUILDING, room.getBuilding());
        Assert.assertEquals(NEW_ROOM_NAME, room.getName());
        Assert.assertEquals(FLOOR, room.getFloor());
        Assert.assertEquals(CAPACITY, room.getCapacity());
        Assert.assertEquals(1, JdbcTestUtils.countRowsInTableWhere(jdbcTemplate, "rooms", sqlCondition));
    }

    @Test(expected = PersistenceException.class)
    @Transactional
    public void testCreateRoomNonexistentEnterprise(){
        roomDao.create(99L, BUILDING, NEW_ROOM_NAME, FLOOR, CAPACITY);
        entityManager.flush();
    }

    @Test(expected = PersistenceException.class)
    @Transactional
    public void testCreateRoomNullBuilding(){
        roomDao.create(ENTERPRISE_ID_1, null, NEW_ROOM_NAME, FLOOR, CAPACITY);
        entityManager.flush();
    }

    @Test(expected = PersistenceException.class)
    @Transactional
    public void testCreateRoomNullName(){
        roomDao.create(ENTERPRISE_ID_1, BUILDING, null, FLOOR, CAPACITY);
        entityManager.flush();
    }

    @Test(expected = PersistenceException.class)
    @Transactional
    public void testCreateRoomLongBuildingName(){
        roomDao.create(ENTERPRISE_ID_1, LONG_STRING, NEW_ROOM_NAME, FLOOR, CAPACITY);
        entityManager.flush();
    }

    @Test(expected = PersistenceException.class)
    @Transactional
    public void testCreateRoomLongName(){
        roomDao.create(ENTERPRISE_ID_1, BUILDING, LONG_STRING, FLOOR, CAPACITY);
        entityManager.flush();
    }

    @Test
    @Transactional
    public void testDeleteRoom(){
        roomDao.delete(ROOM_ID_1);
        entityManager.flush();

        Assert.assertEquals(4, JdbcTestUtils.countRowsInTable(jdbcTemplate, "rooms"));
    }

    @Test
    @Transactional
    public void testDeleteRoomNotPresent(){
        roomDao.delete(99);

        Assert.assertEquals(5, JdbcTestUtils.countRowsInTable(jdbcTemplate, "rooms"));
    }

    @Test
    public void testFindRoomMatch(){
        String sqlCondition = String.format(
                "enterprise_id = %d AND building = '%s' AND name = '%s' AND floor = %d",
                ENTERPRISE_ID_1,
                BUILDING,
                NAME_1,
                FLOOR
        );

        Optional<Room> room = roomDao.roomMatches(ENTERPRISE_ID_1,BUILDING,NAME_1,FLOOR);

        Assert.assertNotNull(room);
        Assert.assertTrue(room.isPresent());
        Assert.assertEquals(ROOM_ID_1, room.get().getId());
        Assert.assertEquals(ENTERPRISE_ID_1, room.get().getEnterprise().getId());
        Assert.assertEquals(BUILDING, room.get().getBuilding());
        Assert.assertEquals(NAME_1, room.get().getName());
        Assert.assertEquals(FLOOR, room.get().getFloor());
        Assert.assertEquals(1, JdbcTestUtils.countRowsInTableWhere(jdbcTemplate, "rooms", sqlCondition));
    }

    @Test
    public void testFindRoomMatchNotPresent(){
        String sqlCondition = String.format(
                "enterprise_id = %d AND building = '%s' AND name = '%s' AND floor = %d",
                ENTERPRISE_ID_1,
                BUILDING,
                NAME_2,
                FLOOR_2
        );

        Optional<Room> room = roomDao.roomMatches(ENTERPRISE_ID_1,BUILDING,NAME_2,FLOOR_2);

        Assert.assertNotNull(room);
        Assert.assertFalse(room.isPresent());
        Assert.assertEquals(0, JdbcTestUtils.countRowsInTableWhere(jdbcTemplate, "rooms", sqlCondition));
    }

    @Test
    public void testFindRoomById(){
        String sqlCondition = String.format(
                "id = %d",
                ROOM_ID_1
        );

        Optional<Room> room = roomDao.findByID(ROOM_ID_1);

        Assert.assertNotNull(room);
        Assert.assertTrue(room.isPresent());
        Assert.assertEquals(ROOM_ID_1, room.get().getId());
        Assert.assertEquals(1, JdbcTestUtils.countRowsInTableWhere(jdbcTemplate, "rooms", sqlCondition));
    }

    @Test
    public void testFindRoomByIdNotPresent(){
        String sqlCondition = String.format(
                "id = %d",
                99L
        );

        Optional<Room> room = roomDao.findByID(99L);

        Assert.assertNotNull(room);
        Assert.assertFalse(room.isPresent());
        Assert.assertEquals(0, JdbcTestUtils.countRowsInTableWhere(jdbcTemplate, "rooms", sqlCondition));
    }

    @Test
    @Transactional
    public void testFindByName(){
        String sqlCondition = String.format(
                "name = '%s'",
                NAME_1
        );

        Optional<Room> room = roomDao.findByName(NAME_1);

        Assert.assertNotNull(room);
        Assert.assertTrue(room.isPresent());
        Assert.assertEquals(NAME_1, room.get().getName());
    }

    @Test
    @Transactional
    public void testFindByNameNotFound(){
        String sqlCondition = String.format(
                "name = '%s'",
                NEW_ROOM_NAME
        );

        Optional<Room> room = roomDao.findByName(NEW_ROOM_NAME);

        Assert.assertNotNull(room);
        Assert.assertFalse(room.isPresent());
        Assert.assertEquals(0, JdbcTestUtils.countRowsInTableWhere(jdbcTemplate, "rooms", sqlCondition));
    }

    @Test
    @Transactional
    public void testFindAllPageOne(){
        long firstResult = 0;
        long maxResult = 2;

        List<Room> list = roomDao.findAll(ENTERPRISE_ID_1, maxResult, firstResult);

        Assert.assertNotNull(list);
        Assert.assertFalse(list.isEmpty());
        Assert.assertEquals(maxResult, list.size());
        Assert.assertEquals(1L, list.get(0).getId());
        Assert.assertEquals(2L, list.get(1).getId());
    }

    @Test
    @Transactional
    public void testFindAllPageTwo(){
        long firstResult = 2;
        long maxResult = 2;

        List<Room> list = roomDao.findAll(ENTERPRISE_ID_1, maxResult, firstResult);

        Assert.assertNotNull(list);
        Assert.assertFalse(list.isEmpty());
        Assert.assertEquals(1, list.size());
        Assert.assertEquals(3L, list.get(0).getId());
    }

    @Test
    @Transactional
    public void testFindAllNoRoomsForEnterprise(){
        long firstResult = 0;
        long maxResult = 2;

        List<Room> list = roomDao.findAll(3L, maxResult, firstResult);

        Assert.assertNotNull(list);
        Assert.assertTrue(list.isEmpty());
    }

    @Test
    @Transactional
    public void testFindAllNonexistentEnterprise(){
        long firstResult = 0;
        long maxResult = 2;

        List<Room> list = roomDao.findAll(99L, maxResult, firstResult);

        Assert.assertNotNull(list);
        Assert.assertTrue(list.isEmpty());
    }

    @Test
    public void testGetRoomsByEnterpriseAmount(){
        long amount = roomDao.getRoomsByEnterpriseAmount(ENTERPRISE_ID_1);
        Assert.assertEquals(3L, amount);
    }

    @Test
    public void testGetRoomsByEnterpriseAmountNoRoomsForEnterprise(){
        long amount = roomDao.getRoomsByEnterpriseAmount(3L);
        Assert.assertEquals(0, amount);
    }

    @Test
    public void testGetRoomsByEnterpriseAmountNonexistentEnterprise(){
        long amount = roomDao.getRoomsByEnterpriseAmount(99L);
        Assert.assertEquals(0, amount);
    }

    @Test
    public void testFindAllBuildings(){
        List<String> buildings = roomDao.findAllBuildings(ENTERPRISE_ID_1);

        Assert.assertNotNull(buildings);
        Assert.assertEquals(2, buildings.size());
    }

    @Test
    public void testFindAllBuildingsNotPresent(){
        List<String> buildings = roomDao.findAllBuildings(99);

        Assert.assertNotNull(buildings);
        Assert.assertEquals(0, buildings.size());
    }

    @Test
    public void testFindAvailableRooms(){
        List<Long> amenities = new ArrayList<Long>();
        amenities.add((long)1);
        amenities.add((long)2);
        List<Room> rooms = roomDao.findAvailableRooms(ENTERPRISE_ID_1, BUILDING, START_DATE_1,END_DATE_1, amenities, 20,0 );

        Assert.assertNotNull(rooms);
        Assert.assertEquals(1, rooms.size());
        Assert.assertEquals(ROOM_ID_1, rooms.get(0).getId());
    }

    @Test
    public void testFindAvailableRoomsTotalSize(){
        List<Long> amenities = new ArrayList<Long>();
        amenities.add((long)1);
        amenities.add((long)2);
        long amount = roomDao.findAvailableRoomsTotalSize(ENTERPRISE_ID_1, BUILDING, START_DATE_1,END_DATE_1, amenities);

        Assert.assertEquals(1, amount);
    }

    @Test
    public void testFindRooms(){
        List<Room> list = roomDao.findRooms(ENTERPRISE_ID_1);

        Assert.assertNotNull(list);
        Assert.assertFalse(list.isEmpty());
        Assert.assertEquals(1L, list.get(0).getId());
        Assert.assertEquals(2L, list.get(1).getId());
        Assert.assertEquals(3L, list.get(2).getId());
    }

    @Test
    public void testFindRoomsNoRoomsForEnterprise(){
        List<Room> list = roomDao.findRooms(3L);

        Assert.assertNotNull(list);
        Assert.assertTrue(list.isEmpty());
    }

    @Test
    public void testFindRoomsNonexistentEnterprise(){
        List<Room> list = roomDao.findRooms(99L);

        Assert.assertNotNull(list);
        Assert.assertTrue(list.isEmpty());
    }

}
