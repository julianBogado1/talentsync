package ar.edu.itba.paw.models;

public enum VacationState {
    PENDING(0),
    ACCEPTED(1),
    REJECTED(2);

    private final int code;

    VacationState(int code) {
        this.code = code;
    }

    public int getCode() {
        return code;
    }
}
