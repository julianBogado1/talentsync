package ar.edu.itba.paw.webapp.form;

import ar.edu.itba.paw.webapp.form.validation.PasswordsMatch;

import javax.validation.constraints.*;

@PasswordsMatch(message = "{setUser.form.PassDontMatch}")
public class SetUserDetailsForm {

    private long userId;

    @Size(min=8, message = "{Size.setUserDetailsForm.password.regexp}")
    private String password;


    private String repeatPassword;


    private String jobTitle;

    @Size(max = 400, message = "{Biography must have less than {max} characters}")
    private String bio;


    public long getUserId() {
        return userId;
    }

    public void setUserId(long userId) {
        this.userId = userId;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRepeatPassword() {
        return repeatPassword;
    }

    public void setRepeatPassword(String repeatPassword) {
        this.repeatPassword = repeatPassword;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
    }

    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }
}
