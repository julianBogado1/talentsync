package ar.edu.itba.paw.webapp.form.validation;

import ar.edu.itba.paw.services.RoomService;
import ar.edu.itba.paw.webapp.form.RoomForm;
import org.springframework.beans.factory.annotation.Autowired;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;

public class UniqueRoomValidator implements ConstraintValidator<UniqueRoom, RoomForm> {
    private final RoomService rs;

    @Autowired
    public UniqueRoomValidator(RoomService rs) {
        this.rs = rs;
    }

    @Override
    public boolean isValid(RoomForm form, ConstraintValidatorContext constraintValidatorContext) {
        long enterpriseId = form.getEnterprise();
        String building = form.getBuilding();
        String name = form.getName();
        int floor = form.getFloor();
        return rs.roomMatches(enterpriseId,building,name,floor).isEmpty();
    }
}
