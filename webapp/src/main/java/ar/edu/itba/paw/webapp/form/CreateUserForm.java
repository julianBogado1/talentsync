package ar.edu.itba.paw.webapp.form;

import ar.edu.itba.paw.models.UserArea;
import ar.edu.itba.paw.models.UserRole;
import ar.edu.itba.paw.webapp.form.validation.NewEmail;
import ar.edu.itba.paw.webapp.form.validation.NewUser;
import org.springframework.format.annotation.DateTimeFormat;

import javax.validation.constraints.*;
import java.time.LocalDate;


public class CreateUserForm {

    @Size(min = 1, max = 50, message = "{Size.createUserForm.username.regexp}")
    @NewUser()
    private String username;

    @Email
    @NewEmail()
    @NotBlank
    private String email;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @NotNull
    @Past
    private LocalDate birthday;

    @NotNull
    private UserRole role;

    @NotNull
    private long enterpriseId;

    private UserArea userArea;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public LocalDate getBirthday() {
        return birthday;
    }

    public void setBirthday(LocalDate birthday) {
        this.birthday = birthday;
    }

    public UserRole getRole() {
        return role;
    }

    public void setRole(UserRole role) {
        this.role = role;
    }

    public long getEnterpriseId() {
        return enterpriseId;
    }

    public void setEnterpriseId(long enterpriseId){
        this.enterpriseId = enterpriseId;
    }

    public UserArea getUserArea() {
        return userArea;
    }

    public void setUserArea(UserArea userArea) {
        this.userArea = userArea;
    }
}
