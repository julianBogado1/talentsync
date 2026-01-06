package ar.edu.itba.paw.webapp.form.validation;

import ar.edu.itba.paw.webapp.form.CreateUserForm;
import ar.edu.itba.paw.webapp.form.ReservationForm;
import ar.edu.itba.paw.webapp.form.SetUserDetailsForm;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;


public class PasswordsMatchValidator implements ConstraintValidator<PasswordsMatch, SetUserDetailsForm> {
    @Override
    public boolean isValid(SetUserDetailsForm setUserDetailsForm, ConstraintValidatorContext context) {
        if (setUserDetailsForm == null) {
            return true;
        }

        String password = setUserDetailsForm.getPassword();
        String repeatPassword = setUserDetailsForm.getRepeatPassword();

        // Let Size handle validation
        if(password.isBlank()){
            return true;
        }

        // if repeat password is blank it will not match
        if (!password.equals(repeatPassword)) {
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate(context.getDefaultConstraintMessageTemplate())
                    .addConstraintViolation();
            context.buildConstraintViolationWithTemplate("")
                    .addPropertyNode("password")
                    .addConstraintViolation();
            context.buildConstraintViolationWithTemplate("")
                    .addPropertyNode("repeatPassword")
                    .addConstraintViolation();
            return false;
        }
        return true;
    }
}
