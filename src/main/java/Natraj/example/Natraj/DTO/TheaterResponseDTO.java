package Natraj.example.Natraj.DTO;

import java.math.BigDecimal;

public class TheaterResponseDTO {

    private Long id;
    private Long cityId;
    private String cityName;
    private String theaterName;
    private String theaterAddress;
    private BigDecimal latitude;
    private BigDecimal longitude;
    private String layoutImage;
    private Integer sequenceNo;
    private Boolean status;

    public TheaterResponseDTO(Long id, Long cityId, String cityName,
                              String theaterName, String theaterAddress,
                              BigDecimal latitude, BigDecimal longitude,
                              String layoutImage, Integer sequenceNo,
                              Boolean status) {
        this.id = id;
        this.cityId = cityId;
        this.cityName = cityName;
        this.theaterName = theaterName;
        this.theaterAddress = theaterAddress;
        this.latitude = latitude;
        this.longitude = longitude;
        this.layoutImage = layoutImage;
        this.sequenceNo = sequenceNo;
        this.status = status;
    }

    // 🔥 ADD THESE GETTERS

    public Long getId() { return id; }
    public Long getCityId() { return cityId; }
    public String getCityName() { return cityName; }
    public String getTheaterName() { return theaterName; }
    public String getTheaterAddress() { return theaterAddress; }
    public BigDecimal getLatitude() { return latitude; }
    public BigDecimal getLongitude() { return longitude; }
    public String getLayoutImage() { return layoutImage; }
    public Integer getSequenceNo() { return sequenceNo; }
    public Boolean getStatus() { return status; }
}