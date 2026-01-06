package ar.edu.itba.paw.webapp.controller;

import ar.edu.itba.paw.models.User;
import ar.edu.itba.paw.services.UserService;
import ar.edu.itba.paw.webapp.auth.AuthUser;
import ar.edu.itba.paw.webapp.exception.UserNotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.servlet.ViewResolver;

import java.util.Optional;

@ControllerAdvice
public class AuthUserAdvice {
    private static final Logger LOGGER = LoggerFactory.getLogger(AuthUserAdvice.class);
    private final UserService us;

    @Autowired
    public AuthUserAdvice(UserService us) {
        this.us = us;
    }
    @ModelAttribute("authUser")
    public AuthUser getAuthUser() {
        LOGGER.info("Getteamos Auth de Spring Security");
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null) {
            LOGGER.info("No Existe la Auth");
            return null;
        }

        Object principal = authentication.getPrincipal();
        if (principal == null || "anonymousUser".equals(principal)) {
            LOGGER.info("la Principal es Null o Annonymous");
            return null;
        }

        if (principal instanceof AuthUser) {
            AuthUser authUser = (AuthUser) principal;
            return authUser;
        }

        return null;
    }
}
