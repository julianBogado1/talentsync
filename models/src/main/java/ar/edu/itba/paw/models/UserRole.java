package ar.edu.itba.paw.models;

import java.util.ArrayList;
import java.util.List;

public enum UserRole {
    ADMIN(0,"ADMINISTRADOR", "ADMIN"),
    MANAGER(3,"COORDINADOR", "MANAGER"),
    HR(1,"RRHH", "HR"),
    EMPLOYEE(2, "EMPLEADO", "EMPLOYEE");
    private final int code;
    private final String nameEs;
    private final String nameUs;

    private UserRole(int code, String nameEs, String nameUs) {
        this.code = code;
        this.nameEs = nameEs;
        this.nameUs = nameUs;
    }

    public String getNameEs() {
        return nameEs;
    }

    public String getNameUs() {
        return nameUs;
    }

    public int getCode() {
        return code;
    }

    public static UserRole fromCode(int code) {
        for (UserRole role : UserRole.values()) {
            if (role.getCode() == code) {
                return role;
            }
        }
        throw new IllegalArgumentException("No existe un rol con el código: " + code);
    }

    public String getLocalizedName(String lang) {
        return switch (lang.toLowerCase()) {
            case "es-es" -> nameEs;
            case "en-us", "en" -> nameUs;
            default -> nameUs; // default language
        };
    }

    public static String getNameByCode(int code, String lang) {
        UserRole role = fromCode(code);
        return role.getLocalizedName(lang);
    }

    public static List<String> getNamesByLanguage(String lang) {
        List<String> list = new ArrayList<>();
        for  (UserRole role : UserRole.values()) {
            list.add(role.getLocalizedName(lang));
        }
        return list;
    }

}