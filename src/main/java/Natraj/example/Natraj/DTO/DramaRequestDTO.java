package Natraj.example.Natraj.DTO;

public class DramaRequestDTO {

    private String dramaName;
    private String castName;
    private String description;
    private String shortCode;
    private Integer sequenceNo;
    private Boolean status;

    private String posterImage; // Base64 string

    // getters setters

    public String getDramaName() { return dramaName; }
    public void setDramaName(String dramaName) { this.dramaName = dramaName; }

    public String getCastName() { return castName; }
    public void setCastName(String castName) { this.castName = castName; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getShortCode() { return shortCode; }
    public void setShortCode(String shortCode) { this.shortCode = shortCode; }

    public Integer getSequenceNo() { return sequenceNo; }
    public void setSequenceNo(Integer sequenceNo) { this.sequenceNo = sequenceNo; }

    public Boolean getStatus() { return status; }
    public void setStatus(Boolean status) { this.status = status; }

    public String getPosterImage() { return posterImage; }
    public void setPosterImage(String posterImage) { this.posterImage = posterImage; }
}