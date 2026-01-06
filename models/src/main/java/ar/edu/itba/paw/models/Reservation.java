package ar.edu.itba.paw.models;

import javax.persistence.*;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;

@Entity(name = "Reservation")
@Table(name="reservations")
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "reservations_id_seq")
    @SequenceGenerator(allocationSize = 1, sequenceName = "reservations_id_seq", name = "reservations_id_seq")
    private long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name="room_id", referencedColumnName = "id")
    private Room room;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", referencedColumnName = "user_id", nullable = false)
    private User user;

    @Column(name="time_from", nullable=false)
    private LocalDateTime timeFrom;

    @Column(name="time_to", nullable=false)
    private LocalDateTime timeTo;

    /* default */ Reservation(){
        // empty for hibernate
    }

    public Reservation(Room room, User user,LocalDateTime timeFrom, LocalDateTime timeTo){
        this.room = room;
        this.user = user;
        this.timeFrom = timeFrom;
        this.timeTo = timeTo;
    }

    public Reservation(long id, Room room, User user,LocalDateTime timeFrom, LocalDateTime timeTo){
        this.id = id;
        this.room = room;
        this.user = user;
        this.timeFrom = timeFrom;
        this.timeTo = timeTo;
    }

    public long getId() {return id;}
    public Room getRoom() {
        return room;
    }
    public User getUser() {
        return user;
    }
    public LocalDateTime getTimeFrom() {return timeFrom;}
    public LocalDateTime getTimeTo() {return timeTo;}
    public Date getTimeFromDate() {
        return Date.from(timeFrom.atZone(ZoneId.systemDefault()).toInstant());
    }
    public Date getTimeToDate() {
        return Date.from(timeTo.atZone(ZoneId.systemDefault()).toInstant());
    }


    public void setId(long id) {this.id = id;}
    public void setRoom(Room room) {this.room = room;}
    public void setUser(User user) {this.user = user;}
    public void setTimeFrom(LocalDateTime timeFrom) {this.timeFrom = timeFrom;}
    public void setTimeTo(LocalDateTime timeTo) {this.timeTo = timeTo;}

    public String getInterval(){
        Duration duration = Duration.between(timeFrom, timeTo);
        long hours = duration.toHours();
        long minutes = duration.toMinutes() % 60;
        return hours + " hours and " + minutes + " minutes";
    }
}
