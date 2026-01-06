package ar.edu.itba.paw.services;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

import javax.mail.MessagingException;
import javax.mail.internet.MimeMessage;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.MessageSource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.scheduling.annotation.Async;

@Transactional
@Service
public class EmailServiceImpl implements EmailService {

    private JavaMailSender emailSender;
    private TemplateEngine templateEngine;
    private MessageSource messageSource;

    @Autowired
    @Qualifier("basePath")
    private String basePath;

    @Autowired
    public EmailServiceImpl(final JavaMailSender emailSender, final TemplateEngine templateEngine, final MessageSource messageSource) {
        this.emailSender = emailSender;
        this.templateEngine = templateEngine;
        this.messageSource = messageSource;
    }

    private static DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMMM d, yyyy HH:mm");
    private String emailFromString = "talentsync@paw.com";
    private static final Logger LOGGER = LoggerFactory.getLogger(EmailServiceImpl.class);

    private void sendSimpleMessageTemplate(String to, String subject, Map<String, Object> templateModel, String templateName, Locale locale) throws MessagingException {
        Context context = new Context(locale);
        context.setVariables(templateModel);
        String htmlBody = templateEngine.process(templateName, context);

        MimeMessage message = emailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");
        helper.setTo(to);
        helper.setSubject(subject);
        helper.setText(htmlBody, true);
        helper.setFrom(emailFromString);

        emailSender.send(message);
    }

    @Override
    @Async
    public void sendEnterpriseCreateEmail(Locale locale, String username, String userEmail, String enterpriseName){
        //  Email content
        String subject = messageSource.getMessage("welcoming.subject", new Object[]{enterpriseName}, locale);

        Map<String, Object> templateModel = new HashMap<>();
        if ( locale.getLanguage().equals("es") )
            templateModel.put("lang","es");
        else
            templateModel.put("lang","en");
        templateModel.put("username", username);
        templateModel.put("enterpriseName", enterpriseName);

        try{
            sendSimpleMessageTemplate(userEmail, subject, templateModel, "create-enterprise", locale);
        } catch (MessagingException e) {
            LOGGER.error("Error sending join enterprise email to {}: {}", userEmail, e.getMessage(), e);
        }
    }

    @Override
    @Async
    public void sendJoinEnterpriseEmail(String url, Locale locale, String username, String userEmail, String enterpriseName) {
        //  Email content
        String subject = messageSource.getMessage("enterprise.subject", new Object[]{enterpriseName}, locale);

        Map<String, Object> templateModel = new HashMap<>();
        templateModel.put("username", username);
        templateModel.put("verificationUrl", url);
        templateModel.put("enterpriseName", enterpriseName);
        templateModel.put("lang", locale.toLanguageTag());

        try{
            sendSimpleMessageTemplate(userEmail, subject, templateModel, "join-enterprise", locale);
        } catch (MessagingException e) {
            LOGGER.error("Error sending join enterprise email to {}: {}", userEmail, e.getMessage(), e);
        }
    }

    @Override
    @Async
    public void sendAnnouncementEmail(Locale locale, long imageId, String title, String description, LocalDateTime date, long announcementPhoto, String userEmail) {
        Map<String, Object> templateModel = new HashMap<>();
        templateModel.put("title", title);
        templateModel.put("description", description);
        templateModel.put("date", date.format(formatter));
        templateModel.put("photoId", announcementPhoto);
        templateModel.put("base_url", basePath+"images/"+imageId);
        templateModel.put("lang", locale.toLanguageTag());
        String subject = messageSource.getMessage("announcement.subject", null, locale);
        try {
            sendSimpleMessageTemplate(userEmail, subject, templateModel, "announcement", locale);
        } catch (MessagingException e) {
            LOGGER.error("Error announcement mail to {}: {}", userEmail, e.getMessage(), e);
        }
    }

    @Override
    @Async
    public void eventInteractionEmail(Locale locale, String templateName, String username, String userEmail, String title, String description, LocalDateTime from, LocalDateTime to, String roomName, String building, long floor) {
        Map<String, Object> templateModel = new HashMap<>();
        templateModel.put("username", username);
        templateModel.put("title", title);
        templateModel.put("description", description);
        templateModel.put("timeFrom", from.format(formatter));
        templateModel.put("timeTo", to.format(formatter));
        templateModel.put("roomName", roomName);
        templateModel.put("building", building);
        templateModel.put("floor", floor);
        templateModel.put("profile_url", basePath+"profile");
        String subject = messageSource.getMessage("event.subject."+templateName, null, locale);
        try {
            sendSimpleMessageTemplate(userEmail, subject, templateModel, templateName, locale);
        } catch (MessagingException e) {
            LOGGER.error("Error sending event email to {}: {}", userEmail, e.getMessage(), e);
        }
    }


    @Override
    @Async
    public void sendVacationRequestEmail(Locale locale, String to) {
        Map<String, Object> templateModel = new HashMap<>();
        templateModel.put("lang", locale.toLanguageTag());
        String subject = messageSource.getMessage("vacation.request.subject", null, locale);
        try{
            sendSimpleMessageTemplate(to, subject, templateModel, "vacation-request-mail", locale);
        } catch (MessagingException e) {
            LOGGER.error("Error sending vacation request email to {}: {}", to, e.getMessage(), e);
        }
    }

    @Async
    protected void sendVacationResponseEmail(Locale locale, String to, String subject, String templateName){
        Map<String, Object> templateModel = new HashMap<>();
        templateModel.put("lang", locale.toLanguageTag());
        try{
            sendSimpleMessageTemplate(to, subject, templateModel, templateName, locale);
        }catch (MessagingException e) {
            LOGGER.error("Error sending vacation response email to {}: {}", to, e.getMessage(), e);
        }
    }

    @Override
    @Async
    public void sendVacationConfirmationEmail(Locale locale, String userEmail) {
        String subject = messageSource.getMessage("vacation.confirmation.subject", null, locale);
        sendVacationResponseEmail(locale, userEmail, subject, "vacation-confirmation-email");
    }

    @Override
    @Async
    public void sendVacationRejectionEmail(Locale locale, String userEmail) {
        String subject = messageSource.getMessage("vacation.rejection.subject", null, locale);
        sendVacationResponseEmail(locale, userEmail,subject, "vacation-rejection-email");
    }
}
