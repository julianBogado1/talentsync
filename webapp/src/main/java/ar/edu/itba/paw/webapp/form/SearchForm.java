package ar.edu.itba.paw.webapp.form;

import ar.edu.itba.paw.webapp.form.validation.RoomsDateRange;
import ar.edu.itba.paw.webapp.form.validation.User;
import org.springframework.format.annotation.DateTimeFormat;

import javax.validation.constraints.*;
import java.time.LocalDateTime;
import java.util.List;
@RoomsDateRange(message = "{reservation.error.dateRange}")
public class SearchForm {
    @Future(message = "{reservation.error.future}")
    @NotNull(message = "{reservation.error.null}")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    private LocalDateTime from;

    @NotNull(message = "{event.error.minutes.notnull}")
    private long bookedMinutes;
    @Future(message = "{reservation.error.future}")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    private LocalDateTime to;

    @NotNull(message = "{reservation.error.null}")
    @Size(max=50, message = "{reservation.error.building.size}")
    private String building;
    private List<Long> selectedAMenities;
    public List<Long> getSelectedAMenities(){return selectedAMenities;}
    public void setSelectedAMenities(List<Long> selectedAMenities){this.selectedAMenities=selectedAMenities;}
    public LocalDateTime getFrom(){return from;}
    public LocalDateTime getTo(){return to;}
    public String getBuilding() {
        return building;
    }
    public void setBuilding(String building) {
        this.building = building;
    }
    public void setFrom(LocalDateTime from) {
        this.from = from;
    }
    public void setTo(LocalDateTime to) {
        this.to = to;
    }
    public long getBookedMinutes() {
        return bookedMinutes;
    }
    public void setBookedMinutes(long bookedMinutes) {
        this.bookedMinutes = bookedMinutes;
    }
}
