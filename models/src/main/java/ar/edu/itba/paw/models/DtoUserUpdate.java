package ar.edu.itba.paw.models;

import javax.persistence.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

public class DtoUserUpdate {

    private Long userId;
    private String username;
    private String password;
    private Enterprise enterprise;
    private Integer vacLeft;
    private String userEmail;
    private Integer userState;
    private Integer role;
    private Boolean userEnabled;
    private Image photo;
    private LocalDate birthday;
    private String title;
    private String bio;
    private String languageTag;
    private UserArea userArea;

    public DtoUserUpdate(long userId){
        this.userId = userId;
    }
    public DtoUserUpdate(long userId, String password){
        this.userId = userId;
        this.password = password;
    }

    public DtoUserUpdate(long userId, int userRole){
        this.userId = userId;
        this.role = userRole;
    }

    public DtoUserUpdate(Long userId, String password, String title, String bio ) {
        this.userId = userId;
        this.username = null;
        this.userEmail = null;
        this.password = password;
        this.enterprise = null;
        this.vacLeft = null;
        this.userState = null;
        this.role = null;
        this.userEnabled = null;
        this.photo = null;
        this.birthday = null;
        this.title = title;
        this.bio = bio;
        this.languageTag =null;
        this.userArea = null;
    }
    public DtoUserUpdate(Long userId, String title, String bio, String languageTag, Image photo) {
        this.userId = userId;
        this.username = null;
        this.userEmail = null;
        this.password = null;
        this.enterprise = null;
        this.vacLeft = null;
        this.userState = null;
        this.role = null;
        this.userEnabled = null;
        this.photo = photo;
        this.birthday = null;
        this.title = title;
        this.bio = bio;
        this.languageTag =languageTag;
        this.userArea = null;
    }

    public DtoUserUpdate(Long userId, Enterprise enterprise, String username, String userEmail, String password, Integer vacLeft, Integer userState, Integer role, Boolean userEnabled, Image photo, LocalDate birthday, String title, String bio, String languageTag, UserArea userArea) {
        this.userId = userId;
        this.username = username;
        this.userEmail = userEmail;
        this.password = password;
        this.enterprise = enterprise;
        this.vacLeft = vacLeft;
        this.userState = userState;
        this.role = role;
        this.userEnabled = userEnabled;
        this.photo = photo;
        this.birthday = birthday;
        this.title = title;
        this.bio = bio;
        this.languageTag =languageTag;
        this.userArea = userArea;
    }

    //Getters
    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public Long getUserId() {
        return userId;
    }

    public Enterprise getEnterprise() {
        return enterprise;
    }

    public Integer getVacLeft() {
        return vacLeft;
    }

    public Integer getUserState(){
        return userState;
    }

    public Integer getRole() {
        return role;
    }

    public Boolean getUserEnabled() {
        return userEnabled;
    }

    public String getUserEmail(){
        return userEmail;
    }

    public Image getPhoto() {
        return photo;
    }

    public LocalDate getBirthday() {
        return birthday;
    }

    public LocalDate getNextBirthday() {
        LocalDate now = LocalDate.now();
        LocalDate thisBirthday = LocalDate.of(now.getYear(),birthday.getMonthValue(),birthday.getDayOfMonth());
        if (thisBirthday.isBefore(now) || thisBirthday.isEqual(now)) {
            thisBirthday = thisBirthday.plusYears(1);
        }
        return thisBirthday;
    }

    public String getTitle() {
        return title;
    }

    public String getBio() {
        return bio;
    }

    public long getCountdown(){
        LocalDate now = LocalDate.now();
        LocalDate thisBirthday = getNextBirthday();
        return ChronoUnit.DAYS.between(now,thisBirthday);
    }
    public String getLanguageTag() {
        return languageTag;
    }

    public UserArea getUserArea() {
        return userArea;
    }


    // Setters
    public void setVacLeft(final int vacLeft) {
        this.vacLeft = vacLeft;
    }
    public void setPassword(final String password) {
        this.password = password;
    }
    public void setEnterprise(Enterprise enterprise) {
        this.enterprise = enterprise;
    }
    public void setUserState(int userState) {
        this.userState = userState;
    }
    public void setRole(final int role) {
        this.role = role;
    }
    public void setUserEnabled(boolean userEnabled) {
        this.userEnabled = userEnabled;
    }
    public void setUserEmail(final String userEmail) {
        this.userEmail = userEmail;
    }
    public void setPhoto(final Image photo) {
        this.photo = photo;
    }

    public void setBirthday(final LocalDate birthday) {
        this.birthday = birthday;
    }
    public void setTitle(final String title) {
        this.title = title;
    }
    public void setBio(final String bio) {
        this.bio = bio;
    }
    public void setLanguageTag(String languageTag) {
        this.languageTag = languageTag;
    }
    public void setUserArea(final UserArea userArea) {
        this.userArea = userArea;
    }
    public void setUsername(final String username) {
        this.username = username;
    }


}
