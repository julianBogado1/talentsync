package ar.edu.itba.paw.webapp.form.validation;

import ar.edu.itba.paw.webapp.form.EventForm;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class EventDateValidator implements ConstraintValidator<EventDateRange, EventForm> {

    @Override
    public boolean isValid(EventForm form, ConstraintValidatorContext context) {
        // Lets @NotNull handle validation
        if (form == null || form.getTimeFrom() == null || form.getRoomId()==null) {
            return true;
        }

        form.setTimeTo(form.getTimeFrom().plusMinutes(form.getBookedMinutes()));
        LocalDateTime from = form.getTimeFrom();
        LocalDateTime to = form.getTimeTo();

        if (!from.isBefore(to)) {
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate(context.getDefaultConstraintMessageTemplate())
                    .addConstraintViolation();
            context.buildConstraintViolationWithTemplate("")
                    .addPropertyNode("timeFrom")
                    .addConstraintViolation();

            context.buildConstraintViolationWithTemplate("")
                    .addPropertyNode("timeTo")
                    .addConstraintViolation();
            return false;
        }

        return true;
    }
}
