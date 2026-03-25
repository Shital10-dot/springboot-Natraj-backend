package Natraj.example.Natraj.DTO;

public class SeatLayoutRequestDTO {

    private Long theaterId;
    private Long layoutPricingId;
    private String rowName;
    private Integer startSeatNo;
    private Integer endSeatNo;

    private Boolean isAvailable;
    private Boolean isGap;
    private Boolean isBigGap;
    private Boolean isTopGap;

    // ===== GETTERS =====

    public Long getTheaterId() {
        return theaterId;
    }

    public Long getLayoutPricingId() {
        return layoutPricingId;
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

    // ===== SETTERS =====

    public void setTheaterId(Long theaterId) {
        this.theaterId = theaterId;
    }

    public void setLayoutPricingId(Long layoutPricingId) {
        this.layoutPricingId = layoutPricingId;
    }

    public void setRowName(String rowName) {
        this.rowName = rowName;
    }

    public void setStartSeatNo(Integer startSeatNo) {
        this.startSeatNo = startSeatNo;
    }

    public void setEndSeatNo(Integer endSeatNo) {
        this.endSeatNo = endSeatNo;
    }

    public void setIsAvailable(Boolean isAvailable) {
        this.isAvailable = isAvailable;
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
}