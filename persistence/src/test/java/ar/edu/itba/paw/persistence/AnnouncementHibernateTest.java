package ar.edu.itba.paw.persistence;

import ar.edu.itba.paw.models.Announcement;
import ar.edu.itba.paw.models.Image;
import ar.edu.itba.paw.models.User;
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
import java.util.Optional;

@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(classes = TestConfig.class)
@Sql(scripts = {"/setup-test-data.sql"})
public class AnnouncementHibernateTest {

    private final static long BANNER_ID = 32L;
    private final static long ENTERPRISE_ID = 1L;
    private final static long ENTERPRISE_ID_5 = 5L;
    private final static String TITLE = "My new announcement!";
    private final static String DESCRIPTION = "My new description!";
    private final static LocalDateTime DATE_TIME = LocalDateTime.of(1990, 5, 15, 13, 0);
    private final static String LONG_STRING = "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" +
                                            "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" +
                                            "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" +
                                            "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" +
                                            "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" +
                                            "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" +
                                            "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa" +
                                            "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa";

    private Image banner;
    private User user;

    @Autowired
    private DataSource dataSource;

    @Autowired
    private AnnouncementDao announcementDao;

    @PersistenceContext
    private EntityManager entityManager;

    private JdbcTemplate jdbcTemplate;

    @Before
    public void setUp() {
        jdbcTemplate = new JdbcTemplate(dataSource);
        banner = entityManager.find(Image.class, BANNER_ID);
        user = entityManager.find(User.class, 1L);
    }

    @Test
    @Transactional
    public void testCreateAnnouncement(){
        String sqlCondition = String.format(
                "title = '%s' AND description = '%s' AND photo_id = %d AND enterprise_id = %d AND date = '%s'",
                TITLE,
                DESCRIPTION,
                BANNER_ID,
                ENTERPRISE_ID,
                Timestamp.valueOf(DATE_TIME)
        );

        Optional<Announcement> result = announcementDao.createAnnouncement(TITLE, DESCRIPTION, banner, user, DATE_TIME);
        entityManager.flush();

        Assert.assertNotNull(result);
        Assert.assertTrue(result.isPresent());
        Assert.assertEquals(TITLE, result.get().getTitle());
        Assert.assertEquals(DESCRIPTION, result.get().getDescription());
        Assert.assertEquals(BANNER_ID, result.get().getBanner().getId());
        Assert.assertEquals(ENTERPRISE_ID, result.get().getEnterprise().getId());
        Assert.assertEquals(DATE_TIME, result.get().getDate());
        Assert.assertEquals(1, JdbcTestUtils.countRowsInTableWhere(jdbcTemplate, "announcements", sqlCondition));
    }

    @Test(expected = PersistenceException.class)
    @Transactional
    public void testCreateAnnouncementNullTitle(){
        announcementDao.createAnnouncement(null, DESCRIPTION, banner, user, DATE_TIME);
        entityManager.flush();
    }

    @Test(expected = PersistenceException.class)
    @Transactional
    public void testCreateAnnouncementNullDate(){
        announcementDao.createAnnouncement(TITLE, DESCRIPTION, banner, user, null);
        entityManager.flush();
    }

    @Test(expected = PersistenceException.class)
    @Transactional
    public void testCreateAnnouncementLongTitle(){
        announcementDao.createAnnouncement(LONG_STRING, DESCRIPTION, banner, user, DATE_TIME);
        entityManager.flush();
    }

    @Test(expected = PersistenceException.class)
    @Transactional
    public void testCreateAnnouncementLongDescription(){
        announcementDao.createAnnouncement(TITLE, LONG_STRING, banner, user, DATE_TIME);
        entityManager.flush();
    }

    @Test
    @Transactional
    public void testFindAllPageOne(){
        long maxResult = 2;
        long firstResult = 0;

        List<Announcement> list = announcementDao.findAll(ENTERPRISE_ID, maxResult, firstResult);

        Assert.assertNotNull(list);
        Assert.assertFalse(list.isEmpty());
        Assert.assertEquals(maxResult, list.size());
        Assert.assertEquals(1L, list.get(0).getId().longValue());
        Assert.assertEquals(2L, list.get(1).getId().longValue());
    }

    @Test
    @Transactional
    public void testFindAllPageTwo(){
        long maxResult = 2;
        long firstResult = 2;

        List<Announcement> list = announcementDao.findAll(ENTERPRISE_ID, maxResult, firstResult);

        Assert.assertNotNull(list);
        Assert.assertFalse(list.isEmpty());
        Assert.assertEquals(maxResult, list.size());
        Assert.assertEquals(6L, list.get(0).getId().longValue());
        Assert.assertEquals(7L, list.get(1).getId().longValue());
    }

    @Test
    @Transactional
    public void testFindAllNoAnnouncementsFound(){
        String sqlCondition = String.format(
                "enterprise_id = %d",
                ENTERPRISE_ID_5
        );
        long maxResult = 2;
        long firstResult = 0;

        List<Announcement> list = announcementDao.findAll(ENTERPRISE_ID_5, maxResult, firstResult);

        Assert.assertNotNull(list);
        Assert.assertTrue(list.isEmpty());
        Assert.assertEquals(0, JdbcTestUtils.countRowsInTableWhere(jdbcTemplate, "announcements", sqlCondition));
    }

    @Test
    @Transactional
    public void testFindAllNonexistentEnterprise(){
        String sqlCondition = String.format(
                "enterprise_id = %d",
                999L
        );

        long maxResult = 2;
        long firstResult = 0;

        List<Announcement> list = announcementDao.findAll(999L, maxResult, firstResult);

        Assert.assertNotNull(list);
        Assert.assertTrue(list.isEmpty());
        Assert.assertEquals(0, JdbcTestUtils.countRowsInTableWhere(jdbcTemplate, "announcements", sqlCondition));
    }

    // Note
    // Test cases are the same as findAll function.
    @Test
    @Transactional
    public void testGetUpcoming(){
        List<Announcement> list = announcementDao.getUpcoming(ENTERPRISE_ID);

        Assert.assertNotNull(list);
        Assert.assertFalse(list.isEmpty());
        Assert.assertEquals(1L, list.get(0).getId().longValue());
        Assert.assertEquals(2L, list.get(1).getId().longValue());
        Assert.assertEquals(6L, list.get(2).getId().longValue());
        Assert.assertEquals(7L, list.get(3).getId().longValue());
    }
}
