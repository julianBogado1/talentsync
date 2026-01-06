package ar.edu.itba.paw.webapp.form;

import ar.edu.itba.paw.webapp.form.validation.EventDateRange;
import ar.edu.itba.paw.webapp.form.validation.RoomAvailable;
import ar.edu.itba.paw.webapp.form.validation.RoomExists;
import ar.edu.itba.paw.webapp.form.validation.RoomIdExists;
import org.springframework.cglib.core.Local;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.format.annotation.NumberFormat;
import javax.validation.constraints.Future;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.time.LocalDateTime;

@RoomAvailable(message = "{event.error.room.notavailable}")
@EventDateRange(message = "{event.error.date.range}")
public class EventForm {
    @Size(min = 1, max = 98, message = "{event.error.title.size}")
    private String title;

    @Size(min = 1, max = 499, message = "{event.error.description.size}")
    private String description;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    @Future(message = "{event.error.date.future}")
    @NotNull(message = "{event.error.timeFrom.notNull}")
    private LocalDateTime timeFrom;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    private LocalDateTime timeTo;

    @NotNull(message = "{event.error.minutes.notnull}")
    private long bookedMinutes;

    @NotNull(message = "{event.error.room.notnull}")
    @RoomIdExists(message = "{event.error.room.notfound}")
    private Long roomId;


    public EventForm(String title, String description, LocalDateTime timeFrom, LocalDateTime timeTo, Long roomId) {
        this.title = title;
        this.description = description;
        this.timeFrom = timeFrom;
        this.timeTo = timeTo;
        this.roomId = roomId;
    }

    public String getTitle() {
        return title;
    }
    public String getDescription() {
        return description;
    }
    public LocalDateTime getTimeFrom() {
        return timeFrom;
    }
    public LocalDateTime getTimeTo() {
        return timeTo;
    }
    public Long getRoomId() {
        return roomId;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public void setTimeFrom(LocalDateTime timeFrom) {
        this.timeFrom = timeFrom;
    }
    public void setTimeTo(LocalDateTime timeTo) {
        this.timeTo = timeTo;
    }
    public void setRoomId(Long roomId) {
        this.roomId = roomId;
    }
    public long getBookedMinutes() {
        return bookedMinutes;
    }
    public void setBookedMinutes(long bookedMinutes) {
        this.bookedMinutes = bookedMinutes;
    }

}
