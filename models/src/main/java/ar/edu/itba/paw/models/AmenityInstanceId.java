package ar.edu.itba.paw.models;

import javax.persistence.*;
import java.io.Serializable;


public class AmenityInstanceId implements Serializable {
    @Column(name = "amenity_id")
    private long id;

    @Column(name="room_id")
    private long room_id;

    /*default*/public AmenityInstanceId(){
        //for hibernate
    }

    public AmenityInstanceId(long id, long room_id) {
        this.id = id;
        this.room_id = room_id;
    }
    public void setId(long id) {
        this.id = id;
    }
    public long getId() {
        return id;
    }
    public void setRoomId(long room_id) {
        this.id = room_id;
    }
    public long getRoomId() {
        return room_id;
    }
}
