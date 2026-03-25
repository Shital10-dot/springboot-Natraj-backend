package Natraj.example.Natraj.Entity;

import jakarta.persistence.*;

@Entity
@Table(name = "theater_layout_pricing")
public class TheaterLayoutPricing {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;



    @Column(name = "theater_id")
    private Long theaterId;

    @Column(name = "layout_group_id")
    private Long layoutGroupId;

    @Column(name = "layout_name")
    private String layoutName;

    private Double price;
    private Double taxAmount;
    private Double totalPrice;
    private Integer sequenceNo;
    private Boolean status;

    // ❌ REMOVE THIS COMPLETELY
    // private LayoutGroup layoutGroup;

    // ✅ GETTERS

    public Long getId() { return id; }

    public Long getTheaterId() { return theaterId; }

    public Long getLayoutGroupId() { return layoutGroupId; }

    public Double getPrice() { return price; }

    public Double getTaxAmount() { return taxAmount; }

    public Double getTotalPrice() { return totalPrice; }

    public Integer getSequenceNo() { return sequenceNo; }

    public Boolean getStatus() { return status; }

    // ✅ ADD THIS

    public String getLayoutName() {
        return layoutName;
    }

    // ✅ SETTERS

    public void setTheaterId(Long theaterId) { this.theaterId = theaterId; }

    public void setLayoutGroupId(Long layoutGroupId) { this.layoutGroupId = layoutGroupId; }

    public void setPrice(Double price) { this.price = price; }

    public void setTaxAmount(Double taxAmount) { this.taxAmount = taxAmount; }

    public void setTotalPrice(Double totalPrice) { this.totalPrice = totalPrice; }

    public void setSequenceNo(Integer sequenceNo) { this.sequenceNo = sequenceNo; }

    public void setStatus(Boolean status) { this.status = status; }

    public void setLayoutName(String layoutName) {
        this.layoutName = layoutName;
    }



}