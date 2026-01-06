package ar.edu.itba.paw.webapp.form.validation;

import ar.edu.itba.paw.webapp.form.VacationsForm;
import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;
import java.time.LocalDate;
import java.util.Date;

public class DateRangeValidator implements ConstraintValidator<DateRange, VacationsForm> {

    @Override
    public boolean isValid(VacationsForm form, ConstraintValidatorContext context) {

        if (form == null) {
            return true;
        }

        LocalDate from = form.getFromDate();
        LocalDate to = form.getToDate();

        // Lets @NotNull handle validation
        if (from == null || to == null) {
            return true;
        }

        if (!from.isBefore(to)) {
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate(context.getDefaultConstraintMessageTemplate())
                    .addConstraintViolation();
            context.buildConstraintViolationWithTemplate("")
                    .addPropertyNode("fromDate")
                    .addConstraintViolation();

            context.buildConstraintViolationWithTemplate("")
                    .addPropertyNode("toDate")
                    .addConstraintViolation();
            return false;
        }

        return true;
    }
}
