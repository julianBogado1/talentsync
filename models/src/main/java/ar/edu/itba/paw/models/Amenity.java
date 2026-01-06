package ar.edu.itba.paw.models;

import javax.persistence.*;
import java.util.List;

@Entity(name="Amenity")
@Table(
        name = "amenity_types",
        uniqueConstraints = @UniqueConstraint(columnNames = {"enterprise_id", "name"})
)
public class Amenity {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "amenities_id_seq")
    @SequenceGenerator(allocationSize = 1, sequenceName = "amenities_id_seq", name = "amenities_id_seq")
    @Column(name = "id")
    private long id;

    @Column(name="name", length = 99, nullable = false)
    private String name;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name ="enterprise_id", referencedColumnName = "id", nullable = false)
    private Enterprise enterprise;

    @OneToMany(mappedBy = "amenity", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<AmenityInstance> amenityInstances;

    /*default*/public Amenity(){
        //for hibernate
    }

    public Amenity(String name, Enterprise enterpriseId) {
        this.name = name;
        this.enterprise = enterpriseId;
    }
    public void setName(final String name) {
        this.name = name;
    }
    public long getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public Enterprise getEnterprise() {return enterprise;}
}