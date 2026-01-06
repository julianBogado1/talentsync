package ar.edu.itba.paw.services;


import java.time.LocalDateTime;
import java.util.Locale;

public interface EmailService {

    /**
     * Send join enterprise email
     *
     * @param url
     * @param locale
     * @param username
     * @param userEmail
     * @param enterpriseName
     */
    void sendJoinEnterpriseEmail(String url, Locale locale, String username, String userEmail, String enterpriseName);

    /**
     * Send event interaction email
     *
     * @param locale
     * @param templateName
     * @param username
     * @param userEmail
     * @param title
     * @param description
     * @param from
     * @param to
     * @param roomName
     * @param building
     * @param floor
     */
    void eventInteractionEmail(Locale locale, String templateName, String username, String userEmail, String title, String description, LocalDateTime from, LocalDateTime to, String roomName, String building, long floor);

    /**
     * Send vacation request email
     * @param locale
     * @param to
     */
    void sendVacationRequestEmail(Locale locale, String to);

    /**
     * Send vacation confirmation email
     * @param locale
     * @param userEmail
     */
    void sendVacationConfirmationEmail(Locale locale, String userEmail);

    /**
     * Send vacation rejection email
     * @param locale
     * @param userEmail
     */
    void sendVacationRejectionEmail(Locale locale, String userEmail);

    /**
     * Send create enterprise email
     *
     * @param locale
     * @param username
     * @param userEmail
     * @param enterpriseName
     */
    void sendEnterpriseCreateEmail(Locale locale, String username, String userEmail, String enterpriseName);

    /**
     * Send announcement email
     *
     * @param locale
     * @param imageId
     * @param title
     * @param description
     * @param date
     * @param announcementPhoto
     * @param userEmail
     */
    void sendAnnouncementEmail(Locale locale, long imageId, String title, String description, LocalDateTime date, long announcementPhoto, String userEmail);
}