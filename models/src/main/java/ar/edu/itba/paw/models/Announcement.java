package ar.edu.itba.paw.models;

import javax.persistence.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Entity
@Table(name = "announcements")
public class Announcement {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "announcement_id_seq")
    @SequenceGenerator(allocationSize = 1, sequenceName = "announcement_id_seq", name = "announcement_id_seq")
    @Column(name = "announcement_id")
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "photo_id")
    private  Image banner;

    @Column(length=99, nullable = false)  //otros params -> unique=true
    private  String title;

    @Column(name="description", length=499)
    private  String description;

    @Column(name="date", nullable=false)
    private  LocalDateTime date;

    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "enterprise_id", referencedColumnName = "id", nullable = false)
    private  Enterprise enterprise;

    @Transient
    private static DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMMM d, yyyy HH:mm");


    /*default*/ Announcement(){
        //for hibernate
    }

    public Announcement(String title, String description, Image banner, final LocalDateTime date, Enterprise enterprise) {
        this.title = title;
        this.description = description;
        this.banner = banner;
        this.date = date;
        this.enterprise = enterprise;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public Image getBanner() {
        return banner;
    }
    public LocalDateTime getDate() {
        return date;
    }
    public Enterprise getEnterprise() {
        return enterprise;
    }
    public String getFormattedDate() {
        return date.format(formatter);
    }
}
