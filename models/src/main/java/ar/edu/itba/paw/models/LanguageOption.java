package ar.edu.itba.paw.models;

public enum LanguageOption {
    ENGLISH(0, "en-US"),
    SPANISH(1, "es-ES");

    private final int code;
    private final String tag;

    LanguageOption(int code, String tag){
        this.code=code;
        this.tag=tag;
    }

    public int getCode() {
        return code;
    }

    public String getTag() {
        return tag;
    }
}
