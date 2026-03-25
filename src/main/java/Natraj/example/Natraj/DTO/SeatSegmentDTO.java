package Natraj.example.Natraj.DTO;

import java.util.List;

public class SeatSegmentDTO {

    private String layoutName;
    private String rowName;
    private Integer sequenceNo;

    private Integer startSeatNo;
    private Integer endSeatNo;

    private Boolean isGap;
    private Boolean isBigGap;
    private Boolean isTopGap;

    private List<SeatDTO> seats;



    // ===== GETTERS =====

    public String getLayoutName() {
        return layoutName;
    }

    public String getRowName() {
        return rowName;
    }

    public Integer getSequenceNo() {
        return sequenceNo;
    }

    public Integer getStartSeatNo() {
        return startSeatNo;
    }

    public Integer getEndSeatNo() {
        return endSeatNo;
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

    public List<SeatDTO> getSeats() {
        return seats;
    }

    // ===== SETTERS =====

    public void setLayoutName(String layoutName) {
        this.layoutName = layoutName;
    }

    public void setRowName(String rowName) {
        this.rowName = rowName;
    }

    public void setSequenceNo(Integer sequenceNo) {
        this.sequenceNo = sequenceNo;
    }

    public void setStartSeatNo(Integer startSeatNo) {
        this.startSeatNo = startSeatNo;
    }

    public void setEndSeatNo(Integer endSeatNo) {
        this.endSeatNo = endSeatNo;
    }

    public void setIsGap(Boolean isGap) {
        this.isGap = isGap;
    }

    public void setIsBigGap(Boolean isBigGap) {
        this.isBigGap = isBigGap;
    }

    public void setIsTopGap(Boolean isTopGap) {
        this.isTopGap = isTopGap;
    }

    public void setSeats(List<SeatDTO> seats) {
        this.seats = seats;
    }
}