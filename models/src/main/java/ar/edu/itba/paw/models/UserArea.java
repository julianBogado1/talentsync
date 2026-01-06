package ar.edu.itba.paw.models;

import java.util.ArrayList;
import java.util.List;

public enum UserArea {
    NOT_ASSIGNED(0, "NOT ASSIGNED", "NO ASIGNADO"),
    FRONT_END(1, "FRONT END", "DESARROLLADOR DE FRENTE"),
    BACK_END(2,  "BACK END", "DESARROLLADOR DE FONDO"),
    FULL_STACK(3, "FULL STACK", "DESARROLLADOR COMPLETO"),
    DATA(4,  "DATA", "DATA"),
    HR(5,   "HR", "RRHH"),
    MANAGEMENT(6, "MANAGEMENT", "ADMINISTRATIVO"),
    FINANCE(7, "FINANCE", "FINANZAS"),
    ALL(8,"ALL","TODOS");

    private final int code;
    private final String nameUs;
    private final String nameEs;

    UserArea(int code,  String nameUs, String nameEs) {
        this.nameEs = nameEs;
        this.nameUs = nameUs;
        this.code = code;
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

    public String getLocalizedName(String lang) {
        return switch (lang.toLowerCase()) {
            case "es-es" -> nameEs;
            case "en-us", "en" -> nameUs;
            default -> nameUs; // default language
        };
    }

    public static String getNameByCode(int code, String lang) {
        UserArea role = fromCode(code);
        return role.getLocalizedName(lang);
    }

    public static List<String> getNamesByLanguage(String lang) {
        List<String> list = new ArrayList<>();
        for  (UserArea role : UserArea.values()) {
            list.add(role.getLocalizedName(lang));
        }
        return list;
    }

    public static UserArea fromCode(int code) {
        for (UserArea ua : UserArea.values()) {
            if (ua.getCode() == code) {
                return ua;
            }
        }
        throw new IllegalArgumentException("Invalid code for User Area: " + code);
    }
}
