package ar.edu.itba.paw.webapp.form.validation;

import ar.edu.itba.paw.services.EventService;
import ar.edu.itba.paw.services.ReservationService;
import ar.edu.itba.paw.services.RoomService;
import ar.edu.itba.paw.webapp.form.EventForm;
import ar.edu.itba.paw.webapp.form.ReservationForm;
import org.springframework.beans.factory.annotation.Autowired;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;

public class RoomAvailableValidator implements ConstraintValidator<RoomAvailable, EventForm> {

    private final EventService es;

    @Autowired
    public RoomAvailableValidator(EventService es, ReservationService rs) {
        this.es = es;
    }

    @Override
    public boolean isValid(EventForm eventForm, ConstraintValidatorContext context) {
        if(eventForm.getTimeFrom() == null){
            return true;
        }

        eventForm.setTimeTo(eventForm.getTimeFrom().plusMinutes(eventForm.getBookedMinutes()));
        boolean result = es.checkAvailability(eventForm.getRoomId(), eventForm.getTimeFrom(), eventForm.getTimeTo());
//        && rs.checkReservation(eventForm.getRoomId(), eventForm.getTimeFrom(), eventForm.getTimeTo());
        if(!result){
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate(context.getDefaultConstraintMessageTemplate())
                    .addConstraintViolation();
            context.buildConstraintViolationWithTemplate("")
                    .addPropertyNode("roomId")
                    .addConstraintViolation();
        }
        return result;
    }
}
