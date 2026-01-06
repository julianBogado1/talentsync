package ar.edu.itba.paw.webapp.form.validation;

import ar.edu.itba.paw.models.User;
import ar.edu.itba.paw.services.UserService;
import ar.edu.itba.paw.webapp.auth.AuthUser;
import ar.edu.itba.paw.webapp.form.VacationsForm;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cglib.core.Local;
import org.springframework.security.core.context.SecurityContextHolder;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.Optional;

public class VacationDaysValidator implements ConstraintValidator<VacationDays, VacationsForm> {

    private final UserService us;
    private static final int DEFAULT_DAYS = 15;

    @Autowired
    public VacationDaysValidator(UserService us) {
        this.us = us;
    }

    @Override
    public boolean isValid(VacationsForm form, ConstraintValidatorContext context) {

        if(form == null){
            return true;
        }

        LocalDate fromDate = form.getFromDate();
        LocalDate toDate = form.getToDate();

        // Lets @NotNull or @DateRangeValidator handle validation
        if(fromDate == null || toDate == null || fromDate.isAfter(toDate)){
            return true;
        }

        // For now
        AuthUser authUser = (AuthUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        String username = authUser.getUsername().split("@")[0];    // Username -> email before @
        Optional<User> userOpt = us.findByEmail(authUser.getUsername());

        // Lets @User handle validation
        if(userOpt.isEmpty()){
            return true;
        }

        User user = userOpt.get();

        long daysRequested = ChronoUnit.DAYS.between(fromDate, toDate);

        return user.getVacLeft() >= daysRequested;
    }
}