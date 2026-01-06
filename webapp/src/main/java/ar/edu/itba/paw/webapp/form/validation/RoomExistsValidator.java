package ar.edu.itba.paw.webapp.form.validation;

import ar.edu.itba.paw.services.RoomService;
import ar.edu.itba.paw.webapp.form.ReservationForm;
import org.springframework.beans.factory.annotation.Autowired;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;

public class RoomExistsValidator implements ConstraintValidator<RoomExists, ReservationForm> {
    private RoomService rs;

    @Autowired
    public RoomExistsValidator(RoomService rs) {
        this.rs = rs;
    }

    @Override
    public boolean isValid(ReservationForm form, ConstraintValidatorContext constraintValidatorContext) {
        return rs.roomMatches(form.getEnterpriseId(), form.getBuilding(), form.getName(), form.getFloor()).isPresent();
    }
}
