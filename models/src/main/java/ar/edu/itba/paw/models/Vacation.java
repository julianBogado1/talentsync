package ar.edu.itba.paw.models;

import javax.persistence.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

@Entity
@Table(name = "vacations")
public class Vacation {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "vacations_vacation_id_seq")
    @SequenceGenerator(sequenceName = "vacations_vacation_id_seq", name = "vacations_vacation_id_seq", allocationSize = 1)
    @Column(name="vacation_id", nullable = false)
    private Long vacationId;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(name = "from_date", nullable = false)
    private LocalDate fromDate;

    @Column(name = "to_date", nullable = false)
    private LocalDate toDate;

    @Transient
    private int durationInDays;

    @Enumerated(EnumType.ORDINAL)
    @Column(name = "state", nullable = false)
    private VacationState vacationState;


    /*default*/ Vacation() {}

    public Vacation(User user, LocalDate fromDate, LocalDate toDate, VacationState state) {
        this.user = user;
        this.fromDate = fromDate;
        this.toDate = toDate;
        this.durationInDays = (int) ChronoUnit.DAYS.between(fromDate, toDate) + 1;
        this.vacationState = state;
    }

    public long getVacationId() {
        return vacationId;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public LocalDate getFromDate() {
        return fromDate;
    }

    public LocalDate getToDate() {
        return toDate;
    }

    public int getDurationInDays() {
        return durationInDays;
    }

    public VacationState getVacationState(){
        return vacationState;
    }
    public void setVacationState(VacationState vacationState) {
        this.vacationState = vacationState;
    }

    public void setVacationId(Long id){
        this.vacationId = id;
    }

    @PostLoad
    private void calculateDuration() {
        this.durationInDays = (int) ChronoUnit.DAYS.between(fromDate, toDate) + 1;
    }

    public String getFromDateFormatted() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMMM d, yyyy", Locale.getDefault());
        return fromDate.format(formatter);
    }

    public String getToDateFormatted() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMMM d, yyyy", Locale.getDefault());
        return toDate.format(formatter);
    }

    @Transient
    public  String getSpan() {
        if (fromDate != null && toDate != null) {
            return fromDate.format(DateTimeFormatter.ofPattern("MMMM d, yyyy", Locale.getDefault()))+ " --- " + toDate.format(DateTimeFormatter.ofPattern("MMMM d, yyyy", Locale.getDefault()));
        }
        return "No Information";
    }

}