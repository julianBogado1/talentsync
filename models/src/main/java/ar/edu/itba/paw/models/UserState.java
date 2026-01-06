package ar.edu.itba.paw.models;

public enum UserState {
    ACTIVE(0),
    SICK(1),
    ON_VACATION(2);

    private final int code;

    UserState(int code) {
        this.code = code;
    }

    public int getCode() {
        return code;
    }
}
