package ar.edu.itba.paw.models;

import javax.persistence.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@Entity(name = "User")
@Table(name= "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "users_user_id_seq")
    @SequenceGenerator(sequenceName = "users_user_id_seq", name="users_user_id_seq", allocationSize = 1)
    @Column(name = "user_id")
    private Long userId;

    @Column(name="username", length=99, unique=true, nullable = false)
    private String username;

    @Column(name="password", length = 99, nullable = false)
    private String password;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "enterprise_id", referencedColumnName = "id", nullable = false)
    private Enterprise enterprise;

    @Column(name = "vac_left")
    private int vacLeft;

    @Column(name="user_email", unique=true, length=99, nullable = false)
    private String userEmail;

    @Column(name="user_state")
    private int userState;

    @Column(name="role")
    private int role;

    @Column(name="user_enabled", nullable=false, columnDefinition = "boolean default true")
    private boolean userEnabled;

    @OneToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "photo_id", referencedColumnName = "id")
    private Image photo;

    @Column(name = "birthday")
    private LocalDate birthday;

    @Column(name = "job_title")
    private String title;

    @Column(name = "bio")
    private String bio;

    @Column(name = "language_tag", nullable = false)
    private String languageTag;

    @Enumerated(EnumType.ORDINAL)
    @Column(name = "user_area")
    private UserArea userArea;

//    @ManyToMany(fetch = FetchType.LAZY)
//    @JoinTable(
//            name = "event_participants",
//            joinColumns = @JoinColumn(name = "user_id"),
//            inverseJoinColumns = @JoinColumn(name = "event_id")
//    )
//    private List<Event> eventsAttending;
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<EventParticipant> eventsAttending;

    @OneToMany(orphanRemoval = true, mappedBy = "user", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<Vacation> vacationList;

    @OneToMany(orphanRemoval = true, mappedBy = "user", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<TeamParticipant> teamParticipants;

    @Column(name = "pending_evaluation")
    private Boolean pendingEvaluation;

    @OneToMany(orphanRemoval = true, mappedBy = "user", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<SelfEvaluation> selfEvaluations;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<Reservation> reservations;

    /*default*/ User(){
        //for hibernate
    }
    public User(long userId){
        this.userId = userId;
    }
    public User(long userId, String username, String userEmail, String password, int vacLeft, int userState, int role, boolean userEnabled, Image photo, LocalDate birthday, String title, String bio, String languageTag, UserArea userArea) {}

    public User(long userId, String password){
        this.userId = userId;
        this.password = password;
    }

    public User(long userId, int userRole){
        this.userId = userId;
        this.role = userRole;
    }

    public User(long userId, String password, String title, String bio){
        this.userId = userId;
        this.password = password;
        this.title = title;
        this.bio = bio;
    }

    public User(long userId, String title, String bio, Image photo, String languageTag){
        this.userId = userId;
        this.title = title;
        this.bio = bio;
        this.photo = photo;
        this.languageTag = languageTag;
    }

    public User( long userId, Enterprise enterprise, String username, String userEmail, String password, int vacLeft, int userState, int role, boolean userEnabled, Image photo, LocalDate birthday, String title, String bio, String languageTag, UserArea userArea) {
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
        this.pendingEvaluation = false;
    }

    public User( Enterprise enterprise, String username, String userEmail, String password, int vacLeft, int userState, int role, boolean userEnabled, Image photo, LocalDate birthday, String title, String bio, String languageTag, UserArea userArea) {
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
        this.pendingEvaluation = false;
    }

    //Getters
    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public long getUserId() {
        return userId;
    }

    public Enterprise getEnterprise() {
        return enterprise;
    }

    public int getVacLeft() {
        return vacLeft;
    }

    public int getUserState(){
        return userState;
    }

    public int getRole() {
        return role;
    }

    public boolean getUserEnabled() {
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

    public List<Vacation> getVacationList() { return vacationList; }

    public List<EventParticipant> getEventsAttending() {
        return eventsAttending;
    }


    // Setters


    public void setEventsAttending(List<EventParticipant> eventsAttending) {
        this.eventsAttending = eventsAttending;
    }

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

    public void setPendingEvaluation(Boolean pending) {
        this.pendingEvaluation = pending;
    }

    public Boolean getPendingEvaluation() {
        return this.pendingEvaluation;
    }



    @Override
    public String toString() {
        return "User{" +
                "id=" + userId +
                ", username='" + username + '\'' +
                ", email='" + userEmail + '\'' +
                ", birthday=" + birthday +
                ", role=" + role +
                ", enabled=" + userEnabled +
                '}';
    }

    public void addVacation(Vacation vacation){
        if(vacationList == null){
            this.vacationList = new ArrayList<>();
        }
        this.vacationList.add(vacation);
        vacation.setUser(this);
    }
}