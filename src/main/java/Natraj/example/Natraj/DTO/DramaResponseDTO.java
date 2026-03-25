package Natraj.example.Natraj.DTO;

public class DramaResponseDTO {

    private Long id;
    private String dramaName;
    private String castName;
    private String description;
    private String posterImage;
    private String shortCode;
    private Integer sequenceNo;
    private Boolean status;

    public DramaResponseDTO(Long id,String dramaName,String castName,
                            String description,String posterImage,
                            String shortCode,Integer sequenceNo,
                            Boolean status) {

        this.id = id;
        this.dramaName = dramaName;
        this.castName = castName;
        this.description = description;
        this.posterImage = posterImage;
        this.shortCode = shortCode;
        this.sequenceNo = sequenceNo;
        this.status = status;
    }

    // getters
    public Long getId() { return id; }
    public String getDramaName() { return dramaName; }
    public String getCastName() { return castName; }
    public String getDescription() { return description; }
    public String getPosterImage() { return posterImage; }
    public String getShortCode() { return shortCode; }
    public Integer getSequenceNo() { return sequenceNo; }
    public Boolean getStatus() { return status; }
}