package Natraj.example.Natraj.DTO;

public class SeatLayoutGroupDTO {

    private Long id;
    private String groupName;
    private String shortCode;
    private Integer sequenceNo;
    private Boolean status;

    public SeatLayoutGroupDTO() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getGroupName() {
        return groupName;
    }

    public void setGroupName(String groupName) {
        this.groupName = groupName;
    }

    public String getShortCode() {   // 🔥 THIS MUST EXIST
        return shortCode;
    }

    public void setShortCode(String shortCode) {  // 🔥 THIS MUST EXIST
        this.shortCode = shortCode;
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