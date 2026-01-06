package ar.edu.itba.paw.models;

import javax.persistence.*;

@Entity(name="EventParticipant")
@Table(name="event_participants")
public class EventParticipant {
    @EmbeddedId
    private EventParticipantId id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "event_id")
    @MapsId("eventId")
    private Event event;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    @MapsId("userId")
    private User user;

    @Column(name = "attending")
    private boolean attending;


    /* default */EventParticipant() {}

    public EventParticipant(Event event, User user, boolean attending) {
        this.event = event;
        this.user = user;
        this.attending = attending;
        this.id = new EventParticipantId(event.getId(), user.getUserId());
    }

    public Event getEvent() {
        return event;
    }
    public boolean isAttending() {
        return attending;
    }
    public void setAttending(boolean attending) {
        this.attending = attending;
    }
}
