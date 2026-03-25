package Natraj.example.Natraj.DTO;

public class SeatLayoutResponseDTO {

    private Long id;
    private String rowName;
    private Integer startSeatNo;
    private Integer endSeatNo;
    private Integer sequenceNo;

    private Boolean isAvailable;
    private Boolean isGap;
    private Boolean isBigGap;
    private Boolean isTopGap;

    public SeatLayoutResponseDTO(Long id,String rowName,Integer startSeatNo,
                                 Integer endSeatNo,Integer sequenceNo,
                                 Boolean isAvailable,Boolean isGap,
                                 Boolean isBigGap,Boolean isTopGap){

        this.id=id;
        this.rowName=rowName;
        this.startSeatNo=startSeatNo;
        this.endSeatNo=endSeatNo;
        this.sequenceNo=sequenceNo;
        this.isAvailable=isAvailable;
        this.isGap=isGap;
        this.isBigGap=isBigGap;
        this.isTopGap=isTopGap;
    }

    // ===== GETTERS =====

    public Long getId() {
        return id;
    }

    public String getRowName() {
        return rowName;
    }

    public Integer getStartSeatNo() {
        return startSeatNo;
    }

    public Integer getEndSeatNo() {
        return endSeatNo;
    }

    public Integer getSequenceNo() {
        return sequenceNo;
    }

    public Boolean getIsAvailable() {
        return isAvailable;
    }

    public Boolean getIsGap() {
        return isGap;
    }

    public Boolean getIsBigGap() {
        return isBigGap;
    }

    public Boolean getIsTopGap() {
        return isTopGap;
    }
}