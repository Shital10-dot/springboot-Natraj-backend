package Natraj.example.Natraj.Entity;

import jakarta.persistence.*;

@Entity
@Table(name = "seat_layout_details")
public class SeatLayoutDetail {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "theater_id")
    private Long theaterId;

    @Column(name = "layout_pricing_id")
    private Long layoutPricingId;

    @Column(name = "row_name")
    private String rowName;

    @Column(name = "start_seat_no")
    private Integer startSeatNo;

    @Column(name = "end_seat_no")
    private Integer endSeatNo;

    @Column(name = "is_available")
    private Boolean isAvailable;

    @Column(name = "is_gap")
    private Boolean isGap;

    @Column(name = "is_big_gap")
    private Boolean isBigGap;

    @Column(name = "is_top_gap")
    private Boolean isTopGap;

    @Column(name = "sequence_no")
    private Integer sequenceNo;

    // ===== GETTERS =====

    public Long getId() {
        return id;
    }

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

    public Integer getSequenceNo() {
        return sequenceNo;
    }

    // ===== SETTERS =====

    public void setId(Long id) {
        this.id = id;
    }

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

    public void setSequenceNo(Integer sequenceNo) {
        this.sequenceNo = sequenceNo;
    }
}