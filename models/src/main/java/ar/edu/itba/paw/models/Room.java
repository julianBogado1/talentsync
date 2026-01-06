package ar.edu.itba.paw.models;

import javax.persistence.*;
import javax.validation.constraints.Min;
import java.util.List;

@Entity(name="Room")
@Table(name="rooms")
public class Room {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "rooms_id_seq")
    @SequenceGenerator(allocationSize = 1, sequenceName = "rooms_id_seq", name = "rooms_id_seq")
    private long id;

    @Column(name="building", length = 99, nullable = false)
    private String building;

    @Column(name="name", length = 99, nullable = false)
    private String name;

    @Column(name="floor")
    private long floor;

    @Column(name="capacity")
    private long capacity;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name ="enterprise_id", referencedColumnName = "id", nullable = false)
    private Enterprise enterprise;

    @OneToMany(mappedBy = "room", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<Reservation> reservationList;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "amenities",
            joinColumns = @JoinColumn(name = "room_id"),
            inverseJoinColumns = @JoinColumn(name = "amenity_id")
    )
    private List<Amenity> roomAmenities;
//    @OneToMany(mappedBy = "id", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
//    private List<AmenityInstance> amenityInstances;

    @OneToMany(mappedBy = "room", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<Event> eventList;


    /*default*/ Room(){
        //for hibernate
    }

    public Room(Enterprise enterprise, final String building, String name, long floor, long capacity){
        this.enterprise = enterprise;
        this.building = building;
        this.name = name;
        this.floor = floor;
        this.capacity = capacity;
    }

    public long getId() {return id;}
    public Enterprise getEnterprise() {return enterprise;}
    public String getBuilding() {return building;}
    public String getName() {return name;}
    public long getFloor() {return floor;}
    public long getCapacity() {return capacity;}
    public List<Reservation> getReservationList() {return reservationList;}
    public List<Event> getEventList() {
        return eventList;
    }

    public void setId(long id) {this.id = id;}
    public void setBuilding(String building) {this.building = building;}
    public void setName(String name) {this.name = name;}
    public void setFloor(long floor) {this.floor = floor;}
    public void setCapacity(long capacity) {this.capacity = capacity;}
    public void setEnterprise(Enterprise enterprise) {this.enterprise = enterprise;}
    public void setReservationList(List<Reservation> reservationList) {this.reservationList = reservationList;}
    public void setEventList(List<Event> eventList) {
        this.eventList = eventList;
    }

}
