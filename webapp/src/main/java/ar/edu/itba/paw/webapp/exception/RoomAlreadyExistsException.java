package ar.edu.itba.paw.webapp.exception;

public class RoomAlreadyExistsException extends RuntimeException{
    public RoomAlreadyExistsException() {
        super();
    }
    public RoomAlreadyExistsException(String message) {
        super(message);
    }
}
