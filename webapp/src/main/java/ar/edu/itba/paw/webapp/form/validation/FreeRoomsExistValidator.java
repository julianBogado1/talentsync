package ar.edu.itba.paw.webapp.form.validation;

import ar.edu.itba.paw.models.Room;
import ar.edu.itba.paw.models.User;
import ar.edu.itba.paw.services.ReservationService;
import ar.edu.itba.paw.services.RoomService;
import ar.edu.itba.paw.services.UserService;
import ar.edu.itba.paw.webapp.form.ReservationForm;
import org.springframework.beans.factory.annotation.Autowired;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;
import java.util.Optional;

public class FreeRoomsExistValidator implements ConstraintValidator<FreeRoomsExist, ReservationForm> {

    private UserService us;
    private ReservationService rs;
    private RoomService roomService;

    @Autowired
    public FreeRoomsExistValidator(UserService us, ReservationService rs, RoomService roomService) {
        this.us = us;
        this.rs = rs;
        this.roomService = roomService;
    }
    @Override
    public boolean isValid(ReservationForm reservationForm, ConstraintValidatorContext constraintValidatorContext) {
        Optional<Room> roomId = roomService.findByName(reservationForm.getName());
        Optional<User> userId = us.findByEmail(reservationForm.getEmail());

        if(roomId.isEmpty()|| userId.isEmpty()){
            return false;
        }

        return rs.checkReservation(roomId.get().getId(),
                reservationForm.getFrom(), reservationForm.getTo());
    }
}
