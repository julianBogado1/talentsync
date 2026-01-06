package ar.edu.itba.paw.models;

import javax.persistence.*;
@Entity(name="AmenityInstance")
@Table(name = "amenities")
public class AmenityInstance {
    @EmbeddedId
    private AmenityInstanceId id;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("amenityId")
    @JoinColumn(name = "amenity_id", nullable = false)
    private Amenity amenity;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("roomId")
    @JoinColumn(name="room_id", nullable = false)
    private Room room;

    /*default*/public AmenityInstance(){
        //for hibernate
    }

    public AmenityInstance(Amenity amenity, Room room) {
        this.amenity = amenity;
        this.room = room;
        this.id = new AmenityInstanceId(amenity.getId(),room.getId());
    }

    public AmenityInstanceId getId() {
        return id;
    }

    public void setId(AmenityInstanceId id) {
        this.id = id;
    }

    public Amenity getAmenity() {
        return amenity;
    }

    public void setAmenity(Amenity amenity) {
        this.amenity = amenity;
    }

    public Room getRoom() {
        return room;
    }

    public void setRoom(Room room) {
        this.room = room;
    }
}
