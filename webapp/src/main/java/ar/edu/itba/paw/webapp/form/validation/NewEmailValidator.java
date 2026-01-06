package ar.edu.itba.paw.webapp.form.validation;

import ar.edu.itba.paw.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;

public class NewEmailValidator implements ConstraintValidator<NewEmail, String> {

    private final UserService us;

    @Autowired
    public NewEmailValidator(UserService us) {
        this.us = us;
    }
    @Override
    public boolean isValid(String s, ConstraintValidatorContext constraintValidatorContext) {
        return us.findByEmail(s).isEmpty();  //valid input if email not present
    }
}
