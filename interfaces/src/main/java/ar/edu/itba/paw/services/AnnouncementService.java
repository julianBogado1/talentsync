package ar.edu.itba.paw.services;

import ar.edu.itba.paw.models.Announcement;
import ar.edu.itba.paw.models.Paginator;
import ar.edu.itba.paw.models.User;

import java.util.List;
import java.util.Optional;

public interface AnnouncementService {

    /**
     * Creates an announcement and sends an email with it to all users of given enterprise.
     * @param title       the title of the announcement.
     * @param description the description of the announcement.
     * @param user        user creating the announcement.
     * @param image       the image of the announcement.
     * @return an Optional containing the new announcement, or an empty Optional if wasn´t created.
     */
    Optional<Announcement> createAnnouncement(String title, String description, User user , byte[] image);

//    void deleteAnnouncement(long id);

    /**
     * Returns all announcements.
     *
     * @param enterpriseId the id of the enterprise the employee works at.
     * @param paginator    announcement to start from.
     * @return a List of announcements.
     */
    List<Announcement> findAll(long enterpriseId, Paginator paginator);

    /**
     * Returns total size of announcements.
     * @param enterpriseId the id of the enterprise the employee works at.
     * @return count of total announcements.
     */
    long findAllTotalSize(long enterpriseId);


    /**
     * Returns a list of upcoming announcements.
     * @param enterpriseId the user seeing the announcements.
     * @return List of the 5 upcoming announcements.
     */
    List<Announcement> getUpcoming(long enterpriseId);
}
