package Natraj.example.Natraj.Entity;

import jakarta.persistence.*;

@Entity
@Table(name = "dramas")
public class Drama {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "drama_name")
    private String dramaName;

    @Column(name = "cast_name")
    private String castName;

    private String description;

    @Lob
    @Column(name = "poster_image", columnDefinition = "LONGTEXT")
    private String posterImage;

    @Column(name = "short_code")
    private String shortCode;

    @Column(name = "sequence_no")
    private Integer sequenceNo;

    private Boolean status;

    /* GETTERS & SETTERS */

    public Long getId() { return id; }

    public void setId(Long id) { this.id = id; }

    public String getDramaName() { return dramaName; }

    public void setDramaName(String dramaName) { this.dramaName = dramaName; }

    public String getCastName() { return castName; }

    public void setCastName(String castName) { this.castName = castName; }

    public String getDescription() { return description; }

    public void setDescription(String description) { this.description = description; }

    public String getPosterImage() { return posterImage; }

    public void setPosterImage(String posterImage) { this.posterImage = posterImage; }

    public String getShortCode() { return shortCode; }

    public void setShortCode(String shortCode) { this.shortCode = shortCode; }

    public Integer getSequenceNo() { return sequenceNo; }

    public void setSequenceNo(Integer sequenceNo) { this.sequenceNo = sequenceNo; }

    public Boolean getStatus() { return status; }

    public void setStatus(Boolean status) { this.status = status; }
}