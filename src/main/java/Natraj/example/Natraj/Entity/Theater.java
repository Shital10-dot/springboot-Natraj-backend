package Natraj.example.Natraj.Entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "theaters")
public class Theater {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "city_id", nullable = false)
    private City_Entity city;

    @Column(name = "theater_name", nullable = false)
    private String theaterName;

    @Column(name = "theater_address", nullable = false)
    private String theaterAddress;

    private BigDecimal latitude;
    private BigDecimal longitude;

    @Column(name = "layout_image", nullable = false)
    private String layoutImage;

    @Column(name = "sequence_no", nullable = false)
    private Integer sequenceNo;

    private Boolean status = true;

    // Getters & Setters

    public Long getId() { return id; }
    public City_Entity getCity() { return city; }
    public String getTheaterName() { return theaterName; }
    public String getTheaterAddress() { return theaterAddress; }
    public BigDecimal getLatitude() { return latitude; }
    public BigDecimal getLongitude() { return longitude; }
    public String getLayoutImage() { return layoutImage; }
    public Integer getSequenceNo() { return sequenceNo; }
    public Boolean getStatus() { return status; }

    public void setId(Long id) { this.id = id; }
    public void setCity(City_Entity city) { this.city = city; }
    public void setTheaterName(String theaterName) { this.theaterName = theaterName; }
    public void setTheaterAddress(String theaterAddress) { this.theaterAddress = theaterAddress; }
    public void setLatitude(BigDecimal latitude) { this.latitude = latitude; }
    public void setLongitude(BigDecimal longitude) { this.longitude = longitude; }
    public void setLayoutImage(String layoutImage) { this.layoutImage = layoutImage; }
    public void setSequenceNo(Integer sequenceNo) { this.sequenceNo = sequenceNo; }
    public void setStatus(Boolean status) { this.status = status; }
}