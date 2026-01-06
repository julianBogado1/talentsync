package ar.edu.itba.paw.webapp.exception;

public class OverlappingReservationException extends RuntimeException{
    public OverlappingReservationException() {
        super();
    }
    public OverlappingReservationException(String message) {
        super(message);
    }
}
