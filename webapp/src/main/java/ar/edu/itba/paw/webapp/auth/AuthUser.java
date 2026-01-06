package ar.edu.itba.paw.webapp.auth;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.User;

import java.util.Collection;

public class AuthUser extends User {
    private static final long serialVersionUID = 1L;

    private String name;
    private final long userid;
    private final long enterpriseId;
    private int vacLeft;
    private int userState;
    private int role;
    private String languageTag;

    public AuthUser(String username, String password, Collection<? extends GrantedAuthority> authorities, String name, long userid, long enterpriseId, int role, int userState, int vacLeft, String languageTag) {
        super(username, password, authorities);
        this.name = name;
        this.userid = userid;
        this.enterpriseId = enterpriseId;
        this.role = role;
        this.userState = userState;
        this.vacLeft = vacLeft;
        this.languageTag = languageTag;
    }

    public AuthUser(String username, String password, boolean enabled, boolean accountNonExpired, boolean credentialsNonExpired, boolean accountNonLocked, Collection<? extends GrantedAuthority> authorities, String name, long userid, long enterpriseId, int vacLeft, int userState, int role, String languageTag) {
        super(username, password, enabled, accountNonExpired, credentialsNonExpired, accountNonLocked, authorities);
        this.name = name;
        this.userid = userid;
        this.enterpriseId = enterpriseId;
        this.vacLeft = vacLeft;
        this.userState = userState;
        this.role = role;
        this.languageTag = languageTag;
    }

    // Setters
    public void setRole(int role) {
        this.role = role;
    }
    public void setUserState(int userState) { this.userState = userState;}
    public void setVacLeft(int vacLeft) { this.vacLeft = vacLeft;}
    public void setName(String name) { this.name = name;}

    public void setLanguageTag(String languageTag) {
        this.languageTag = languageTag;
    }

    // Getters
    public int getRole() {
        return role;
    }
    public int getUserState() {
        return userState;
    }
    public String getName() {
        return name;
    }
    public long getUserId() {
        return userid;
    }
    public long getEnterpriseId() {
        return enterpriseId;
    }
    public int getVacLeft() {
        return vacLeft;
    }

    public String getLanguageTag() {
        return languageTag;
    }
}
