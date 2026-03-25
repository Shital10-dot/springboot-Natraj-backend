package Natraj.example.Natraj.Entity;

import jakarta.persistence.*;

@Entity
@Table(name = "cities")
public class City_Entity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "city_name", nullable = false, unique = true, length = 100)
    private String cityName;

    @Column(name = "sequence_no", nullable = false)
    private Integer sequenceNo;

    @Column(name = "status")
    private Boolean status = true;

    // Default Constructor
    public City_Entity() {
    }

    // Parameterized Constructor
    public City_Entity(Long id, String cityName, Integer sequenceNo, Boolean status) {
        this.id = id;
        this.cityName = cityName;
        this.sequenceNo = sequenceNo;
        this.status = status;
    }

    // Getters & Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCityName() {
        return cityName;
    }

    public void setCityName(String cityName) {
        this.cityName = cityName;
    }

    public Integer getSequenceNo() {
        return sequenceNo;
    }

    public void setSequenceNo(Integer sequenceNo) {
        this.sequenceNo = sequenceNo;
    }

    public Boolean getStatus() {
        return status;
    }

    public void setStatus(Boolean status) {
        this.status = status;
    }
}