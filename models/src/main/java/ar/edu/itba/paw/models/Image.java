package ar.edu.itba.paw.models;


import javax.persistence.*;

@Entity
@Table(name = "photos")
public class Image {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "photos_id_seq")
    @SequenceGenerator(allocationSize = 1, sequenceName = "photos_id_seq", name = "photos_id_seq")
    @Column(name = "id")
    private Long id;

    @Column(name = "photo")
    private byte[] image;

    /*defaul*/ Image() {
        //for hibernate
    }
    public Image(byte[] image) {
        this.image = image;
    }
    public Image(long id, byte[] image) {
        this.id = id;
        this.image = image;
    }

    public void setImage(byte[] image) {
        this.image = image;
    }
    public void setId(Long id) {this.id = id;}

    public byte[] getImage() {
        return image;
    }

    public long getId() {
        return id;
    }

}
