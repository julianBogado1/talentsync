package ar.edu.itba.paw.webapp.exception;

public class TeamNotCreatedException extends RuntimeException {
    public TeamNotCreatedException() {
        super();
    }

    public TeamNotCreatedException(String message) {
        super(message);
    }
}
