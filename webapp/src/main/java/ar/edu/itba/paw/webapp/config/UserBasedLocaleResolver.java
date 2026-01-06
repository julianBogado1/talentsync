package ar.edu.itba.paw.webapp.config;

import ar.edu.itba.paw.webapp.auth.AuthUser;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.servlet.LocaleResolver;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.Locale;


public class UserBasedLocaleResolver implements LocaleResolver {

    private final Locale DEFAULT_LOCALE = Locale.ENGLISH;
    private final Logger LOGGER = LoggerFactory.getLogger(UserBasedLocaleResolver.class);


    @Override
    public Locale resolveLocale(HttpServletRequest request) {
        try {
            Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
            if (principal instanceof AuthUser authUser) {
                return Locale.forLanguageTag(authUser.getLanguageTag());
            }
        } catch (NullPointerException e) {
            LOGGER.error("User not authenticated: {}", e.getMessage());
        }

        // Fallback to browser language
        String headerLang = request.getHeader("Accept-Language");
        if (headerLang != null && !headerLang.isEmpty()) {
            return request.getLocale();
        }

        return DEFAULT_LOCALE;
    }

    @Deprecated
    @Override
    public void setLocale(HttpServletRequest request, HttpServletResponse response, Locale locale) {
        // ...
    }
}
