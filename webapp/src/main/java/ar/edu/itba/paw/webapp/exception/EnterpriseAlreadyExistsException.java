package ar.edu.itba.paw.webapp.exception;

public class EnterpriseAlreadyExistsException extends RuntimeException {
    private static final long serialVersionUID = 1L;
    public EnterpriseAlreadyExistsException() {
        super();
    }
    public EnterpriseAlreadyExistsException(String message) {
        super(message);
    }
}
