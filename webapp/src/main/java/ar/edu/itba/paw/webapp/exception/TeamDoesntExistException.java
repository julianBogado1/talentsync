package ar.edu.itba.paw.webapp.exception;

public class TeamDoesntExistException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public TeamDoesntExistException() {
        super();
    }

    public TeamDoesntExistException(String message) {
        super(message);
    }

}
