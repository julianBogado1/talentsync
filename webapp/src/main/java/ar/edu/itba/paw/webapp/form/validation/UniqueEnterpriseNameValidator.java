package ar.edu.itba.paw.webapp.form.validation;

import ar.edu.itba.paw.services.EnterpriseService;
import org.springframework.beans.factory.annotation.Autowired;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;

public class UniqueEnterpriseNameValidator implements ConstraintValidator<UniqueEnterpriseName, String> {


    private final EnterpriseService es;

    @Autowired
    public UniqueEnterpriseNameValidator(EnterpriseService es) {
        this.es = es;
    }

    @Override
    public boolean isValid(String s, ConstraintValidatorContext constraintValidatorContext) {
        return es.findByName(s).isEmpty();  //checks that enterprise name is not already assigned
    }
}
