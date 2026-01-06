package ar.edu.itba.paw.models;

import javax.persistence.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Entity
@Table(name = "events")
public class Event {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "events_event_id_seq")
    @SequenceGenerator(allocationSize = 1, sequenceName = "events_event_id_seq", name = "events_event_id_seq")
    @Column(name = "event_id")
    private long id;

    @Column(name="event_title", length=99, nullable = false)
    private String title;

    @Column(name="event_description", length=499, nullable = false)
    private String description;

    @Column(name="time_from", nullable=false)
    private LocalDateTime timeFrom;

    @Column(name="time_to", nullable=false)
    private LocalDateTime timeTo;

    @Transient
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMMM d, yyyy HH:mm");

    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "enterprise_id", nullable = false)
    private Enterprise enterprise;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name="room_id", nullable = false)
    private Room room;

    @OneToMany(mappedBy = "event", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<EventParticipant> eventParticipants;

    /*default*/ Event() {
        //for hibernate
    }

    public Event(Enterprise enterprise, final Room room, final String title, final String description, final LocalDateTime timeFrom, final LocalDateTime timeTo) {
        this.enterprise = enterprise;
        this.room = room;
        this.title = title;
        this.description = description;
        this.timeFrom = timeFrom;
        this.timeTo = timeTo;
    }

    public String getFormattedFrom(){
        return timeFrom.format(formatter);
    }
    public String getFormattedTo(){
        return timeTo.format(formatter);
    }

    public long getId() {
        return id;
    }

    public Room getRoom() {
        return room;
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
    public int getDay() {
        return timeTo.getDayOfMonth();
    }
    public String getMonth() {return timeTo.getMonth().toString();}
    public String getInterval() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");
        return timeFrom.format(formatter) + " - " + timeTo.format(formatter);
    }
    public Enterprise getEnterprise() {
        return enterprise;
    }
    public void setId(long id) {
        this.id = id;
    }
    public void setRoom(Room room) {
        this.room = room;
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
    public void setEnterprise(Enterprise enterprise) {
        this.enterprise = enterprise;
    }
    public List<EventParticipant> getEventParticipants() {
        return eventParticipants;
    }
    public void setEventParticipants(List<EventParticipant> eventParticipants) {
        this.eventParticipants = eventParticipants;
    }
}
