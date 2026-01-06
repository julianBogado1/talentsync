package ar.edu.itba.paw.models;

public class Defaults {
    private final static int DEFAULT_VACATIONS = 20;
    private final static long DEFAULT_ENTERPRISE_PHOTO=32;
    private final static long DEFAULT_USER_PHOTO=32;
    private final static long DEFAULT_LOGO_ID=2;

    public static int getDefaultVacations() {
        return DEFAULT_VACATIONS;
    }
    public static long getDefaultEnterprisePhoto() {
        return DEFAULT_ENTERPRISE_PHOTO;
    }
    public static long getDefaultUserPhoto() {
        return DEFAULT_USER_PHOTO;
    }
    public static long getDefaultLogoId() {
        return DEFAULT_LOGO_ID;
    }
}
