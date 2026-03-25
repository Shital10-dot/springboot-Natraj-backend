package Natraj.example.Natraj.DTO;

public class CityDTO {

    private Long id;
    private String cityName;
    private Integer sequenceNo;
    private Boolean status;

    public CityDTO() {}

    public CityDTO(Long id, String cityName, Integer sequenceNo, Boolean status) {
        this.id = id;
        this.cityName = cityName;
        this.sequenceNo = sequenceNo;
        this.status = status;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getCityName() { return cityName; }
    public void setCityName(String cityName) { this.cityName = cityName; }

    public Integer getSequenceNo() { return sequenceNo; }
    public void setSequenceNo(Integer sequenceNo) { this.sequenceNo = sequenceNo; }

    public Boolean getStatus() { return status; }
    public void setStatus(Boolean status) { this.status = status; }
}