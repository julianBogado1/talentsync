package ar.edu.itba.paw.models;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Locale;

public class VacationFromUser {

    private long vacationId;  // necessary?
    private String username;
    private LocalDate fromDate;
    private LocalDate toDate;
    private int durationInDays;
    private VacationState vacationState;    //maybe reusable

    /*default*/VacationFromUser() {
        // For Hibernate
    }
    public VacationFromUser(long vacationId, String username, LocalDate fromDate, LocalDate toDate, VacationState state){
        this.vacationId=vacationId;
        this.username=username;
        this.fromDate=fromDate;
        this.toDate=toDate;
        this.durationInDays= (int) ChronoUnit.DAYS.between(fromDate, toDate);
        this.vacationState=state;
    }

    public long getVacationId() {
        return vacationId;
    }

    public String getUsername() {
        return username;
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

    public String getFromDateFormatted() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMMM d, yyyy", Locale.getDefault());
        return fromDate.format(formatter);
    }

    public String getToDateFormatted() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMMM d, yyyy", Locale.getDefault());
        return toDate.format(formatter);
    }
}
