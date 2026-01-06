package ar.edu.itba.paw.webapp.form.validation;


import javax.validation.Constraint;
import javax.validation.Payload;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Constraint(validatedBy = NewEmailValidator.class)
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface NewEmail {
    String message() default "The email is already in use by another account.";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
