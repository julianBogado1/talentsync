package ar.edu.itba.paw.webapp.exception;

public class SelfEvaluationNotCreatedException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public SelfEvaluationNotCreatedException() {
        super("Self evaluation not created");
    }
    public SelfEvaluationNotCreatedException(String message) {
        super(message);
    }
}
