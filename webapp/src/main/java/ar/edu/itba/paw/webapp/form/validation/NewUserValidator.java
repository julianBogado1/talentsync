package ar.edu.itba.paw.webapp.form.validation;

import ar.edu.itba.paw.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;

public class NewUserValidator implements ConstraintValidator<NewUser, String> {
    private final UserService us;

    @Autowired
    public NewUserValidator(UserService us) {
        this.us = us;
    }

    @Override
    public boolean isValid(String s, ConstraintValidatorContext constraintValidatorContext) {
        return us.findByUsername(s).isEmpty();  //valid input if username not present
    }
}
