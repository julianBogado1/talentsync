package ar.edu.itba.paw.webapp.form.validation;

import ar.edu.itba.paw.models.Image;
import ar.edu.itba.paw.models.User;
import ar.edu.itba.paw.services.ImageService;
import ar.edu.itba.paw.services.UserService;
import ar.edu.itba.paw.webapp.auth.AuthUser;
import ar.edu.itba.paw.webapp.exception.UserNotFoundException;
import ar.edu.itba.paw.webapp.form.SettingsForm;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.multipart.MultipartFile;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;
import java.io.IOException;

public class ValidImageValidator implements ConstraintValidator<ValidImage, SettingsForm> {

    private final ImageService is;
    private final UserService us;
    private final Logger LOGGER = LoggerFactory.getLogger(ValidImageValidator.class);
    private static final int DEFAULT_IMAGE_ID = 1;

    @Autowired
    public ValidImageValidator(ImageService is, UserService us) {
        this.is = is;
        this.us = us;
    }

    @Override
    public boolean isValid(SettingsForm settingsForm, ConstraintValidatorContext constraintValidatorContext) {
        MultipartFile photo = settingsForm.getImage();
        Image image = is.getImage(DEFAULT_IMAGE_ID).get();
        AuthUser authUser = (AuthUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        User user = us.findById(authUser.getUserId()).orElseThrow(UserNotFoundException::new);

        if(photo==null || photo.isEmpty()){
            image = is.getImage(user.getPhoto().getId()).get();
        } else {
            try {
                image = is.uploadImage(settingsForm.getImage().getBytes());

            } catch (IOException e) {
                LOGGER.error("Error uploading image {}", e.getMessage());
            }
        }
        settingsForm.setUserImage(image);
        return true;
    }
}
