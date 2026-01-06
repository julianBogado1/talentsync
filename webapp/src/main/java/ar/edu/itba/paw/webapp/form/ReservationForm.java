package ar.edu.itba.paw.webapp.form;

import ar.edu.itba.paw.webapp.form.validation.*;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.format.annotation.NumberFormat;

import javax.validation.constraints.*;

import java.time.LocalDateTime;

@FreeRoomsExist(message = "{reservation.error.freeRooms}")
@RoomExists(message = "{reservation.error.name}")
public class ReservationForm {

    private long enterpriseId;

    @NotNull(message = "{reservation.error.null}")
    @Email(message = "{reservation.error.email}")
    @User(message = "{reservation.error.user}")
    private String email;


    @Future(message = "{reservation.error.future}")
    @NotNull(message = "{reservation.error.null}")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    private LocalDateTime from;

    @Future(message = "{reservation.error.future}")
    @NotNull(message = "{reservation.error.null}")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    private LocalDateTime to;

    @NotNull(message = "{reservation.error.null}")
    @Size(max=50, message = "{reservation.error.building.size}")
    private String building;

    @NotNull(message = "{reservation.error.null}")
    @Digits(integer = 10, fraction = 0, message ="{reservation.error.digits}")
    private int floor;

    @NotNull(message = "{reservation.error.null}")
    private String name;

    public String getEmail() {
        return email;
    }
    public LocalDateTime getFrom(){return from;}
    public LocalDateTime getTo(){return to;}
    public String getBuilding() {
        return building;
    }
    public void setBuilding(String building) {
        this.building = building;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public void setFrom(LocalDateTime from) {
        this.from = from;
    }
    public void setTo(LocalDateTime to) {
        this.to = to;
    }
    public int getFloor() {
        return floor;
    }
    public void setFloor(int floor) {
        this.floor = floor;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public long getEnterpriseId() {
        return enterpriseId;
    }
    public void setEnterpriseId(long enterpriseId) {
        this.enterpriseId = enterpriseId;
    }
}
