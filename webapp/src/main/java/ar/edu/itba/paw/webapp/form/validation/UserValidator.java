package ar.edu.itba.paw.webapp.form.validation;

import ar.edu.itba.paw.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;

public class UserValidator implements ConstraintValidator<User, String> {

    private final UserService us;

    @Autowired
    public UserValidator(UserService us){
        this.us=us;
    }

    @Override
    public boolean isValid(String s, ConstraintValidatorContext constraintValidatorContext) {
        // Lets @NotEmpty handle it
        if(s.isEmpty()){
            return true;
        }
        return us.findByEmail(s).isPresent();
    }
}

