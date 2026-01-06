package ar.edu.itba.paw.services;

import ar.edu.itba.paw.models.*;
import ar.edu.itba.paw.persistence.AnnouncementDao;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

@Transactional
@Service
public class AnnouncementServiceImpl implements AnnouncementService{

    private final AnnouncementDao announcementDao;
    private final ImageService imageService;
    private final EmailService es;
    private final UserService us;
    private final EnterpriseService enterpriseService;
    private final Logger LOGGER = LoggerFactory.getLogger(AnnouncementServiceImpl.class);
    private final static int DEFAULT_SIZE = 20;
    private final static int INITIAL_PAGE = 1;

    @Autowired
    public AnnouncementServiceImpl(final AnnouncementDao announcementDao, ImageService imageService, EmailService es, UserService us, EnterpriseService enterpriseService) {
        this.announcementDao = announcementDao;
        this.imageService = imageService;
        this.es = es;
        this.us = us;
        this.enterpriseService = enterpriseService;
    }

    public Optional<Announcement> createAnnouncement(String title, String description , User user, byte[] image) {
        Image uploadedImage = imageService.uploadImage(image);
        Optional<Announcement> toReturn = announcementDao.createAnnouncement(title, description, uploadedImage, user, LocalDateTime.now());
        if (toReturn.isPresent()){
            Paginator paginator = Paginator.validatePages(INITIAL_PAGE, DEFAULT_SIZE);
            int size = paginator.getLimit();
            int page = paginator.getOffset();
            List<User> usersByEnterprise = us.findAllUsersFromEnterprise(user.getEnterprise().getId(),size,page);
            while(!usersByEnterprise.isEmpty()){
                for(User u: usersByEnterprise){
                    es.sendAnnouncementEmail(Locale.forLanguageTag(u.getLanguageTag()), uploadedImage.getId(), toReturn.get().getTitle(),toReturn.get().getDescription() ,toReturn.get().getDate() ,toReturn.get().getBanner().getId(), user.getUserEmail() );
                    LOGGER.info("Email sent to {} users", size);
                }
                page+=size;
                usersByEnterprise = us.findAllUsersFromEnterprise(user.getEnterprise().getId(),size,page);
            }
        }
        return toReturn;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Announcement> findAll(long enterpriseId, Paginator paginator) {
        return announcementDao.findAll(enterpriseId, paginator.getLimit(), paginator.getOffset());
    }

    @Override
    @Transactional(readOnly = true)
    public long findAllTotalSize(long enterpriseId) {
        return announcementDao.findAllTotalSize(enterpriseId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Announcement> getUpcoming(long enterpriseId) {
        return announcementDao.getUpcoming(enterpriseId);
    }
}
