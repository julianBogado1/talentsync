package ar.edu.itba.paw.persistence;

import ar.edu.itba.paw.models.Announcement;
import ar.edu.itba.paw.models.Image;
import ar.edu.itba.paw.models.User;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface AnnouncementDao {

    /**
     * Creates an announcement.
     *
     * @param title       the title of the announcement.
     * @param description the description of the announcement.
     * @param banner   the image of the announcement.
     * @param user        user creating the announcement.
     * @param date        the date the announcement wa created.
     * @return an Optional containing the new announcement, or an empty Optional if wasn´t created.
     */
    Optional<Announcement> createAnnouncement(String title, String description, Image banner, User user, LocalDateTime date);

//    void deleteAnnouncement(long id);

    /**
     * Returns all announcements.
     *
     * @param enterpriseId the id of the enterprise the employee works at.
     * @param size         amount of announcements to return.
     * @param page         announcement to start from.
     * @return a List of announcements.
     */
    List<Announcement> findAll(long enterpriseId, long size, long page);

    /**
     * Returns total size of announcements.
     *
     * @param enterpriseId the id of the enterprise the employee works at.
     * @return count of total announcements.
     */
    long findAllTotalSize(long enterpriseId);


    /**
     * Returns a list of upcoming announcements.
     *
     * @param enterpriseId the user seeing the announcements.
     * @return List of the 5 upcoming announcements.
     */
    List<Announcement> getUpcoming(long enterpriseId);
}
