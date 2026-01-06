package ar.edu.itba.paw.webapp.exception;

public class EnterpriseNotFoundException extends RuntimeException {
    private static final long serialVersionUID = 1L;
    public EnterpriseNotFoundException() {
        super();
    }
    public EnterpriseNotFoundException(String message) {
        super(message);
    }
}
