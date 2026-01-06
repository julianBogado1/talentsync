package ar.edu.itba.paw.models;

import javax.persistence.*;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "enterprise")
public class Enterprise {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "enterprise_id_seq")
    @SequenceGenerator(sequenceName = "enterprise_id_seq", name="enterprise_id_seq", allocationSize = 1)
    private long id;

    @Column(name = "name", unique = true, nullable = false)
    private String name;

    @Column(name = "mission")
    private String mission;

    @Column(name = "e_values")
    private String values;

    @Column(name = "creation_date")
    private LocalDate creationDate;

    @OneToMany(orphanRemoval = true, mappedBy = "enterprise", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<Announcement> announcements;

    @OneToMany(orphanRemoval = true, mappedBy = "enterprise", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<Event> events;

    @OneToMany(orphanRemoval = true, mappedBy = "enterprise", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<Room> rooms;

    @OneToOne(orphanRemoval = true)
    @JoinColumn(name = "photo_id")
    private Image photo;

    /*default*/ Enterprise() {
        //for hibernate
    }
    public Enterprise( final long id, final String mission, final String values) {
        this.id = id;
        this.mission = mission;
        this.values = values;
    }

    public Enterprise( final String name, final String mission, final String values, final Image photo, LocalDate creationDate) {
        this.name = name;
        this.mission = mission;
        this.values = values;
        this.photo = photo;
        this.creationDate = creationDate;
    }

    public Enterprise(final long id, final String name, final String mission, final String values, final Image photo, LocalDate creationDate) {
        this.id = id;
        this.name = name;
        this.mission = mission;
        this.values = values;
        this.photo = photo;
        this.creationDate = creationDate;
    }

    // Setters

    public void setName(final String name) {
        this.name = name;
    }
    public void setMission(final String mission) {
        this.mission = mission;
    }
    public void setValues(final String values) {
        this.values = values;
    }
    public void setCreationDate(LocalDate creationDate) {
        this.creationDate = creationDate;
    }
    public void setPhoto(Image photo) {
        this.photo = photo;
    }
    public void setId(long id) {
        this.id = id;
    }

    // Getters
    public long getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public String getMission() {
        return mission;
    }
    public String getValues() {
        return values;
    }
    public Image getPhoto() {
        return photo;
    }
    public LocalDate getCreationDate() {
        return creationDate;
    }
    public List<Event> getEvents(){
        return this.events;
    }

}
