package ar.edu.itba.paw.webapp.form.validation;

import ar.edu.itba.paw.webapp.form.SearchForm;
import ar.edu.itba.paw.webapp.form.VacationsForm;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class RoomsDateRangeValidator implements ConstraintValidator<RoomsDateRange, SearchForm> {
    @Override
    public boolean isValid(SearchForm form, ConstraintValidatorContext context) {

        if (form == null) {
            return true;
        }

        if (form.getFrom() == null) {
            return true;
        }
        form.setTo(form.getFrom().plusMinutes(form.getBookedMinutes()));
        LocalDateTime from = form.getFrom();
        LocalDateTime to = form.getTo();

        if (from == null || to == null) {
            return true;
        }

        if (!from.isBefore(to)) {
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate(context.getDefaultConstraintMessageTemplate())
                    .addConstraintViolation();
            context.buildConstraintViolationWithTemplate("")
                    .addPropertyNode("from")
                    .addConstraintViolation();

            context.buildConstraintViolationWithTemplate("")
                    .addPropertyNode("to")
                    .addConstraintViolation();
            return false;
        }

        return true;
    }
}
