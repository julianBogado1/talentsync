package ar.edu.itba.paw.webapp.exception;

public class UserNotCreatedException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public UserNotCreatedException() {
        super("User not created, wrong arguments!");
    }
    public UserNotCreatedException(String message) {
        super(message);
    }
}
