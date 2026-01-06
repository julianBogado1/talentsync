package ar.edu.itba.paw.webapp.form.validation;

import ar.edu.itba.paw.services.RoomService;
import ar.edu.itba.paw.webapp.form.ReservationForm;
import org.springframework.beans.factory.annotation.Autowired;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;

public class RoomIdExistsValidator implements ConstraintValidator<RoomIdExists, Long> {

    private final RoomService rs;

    @Autowired
    public RoomIdExistsValidator(RoomService rs) {
        this.rs = rs;
    }

    @Override
    public boolean isValid(Long roomId, ConstraintValidatorContext constraintValidatorContext) {
        System.out.println("####INSIDE ROOM VALIDATION");
        if(roomId == null){
            return true;
        }

        return rs.findByID(roomId).isPresent();
    }
}
