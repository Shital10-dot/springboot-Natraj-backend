package Natraj.example.Natraj.DTO;

public class TheaterLayoutPricingRequestDTO {

    private Long theaterId;
    private Long layoutGroupId;
    private Double price;
    private Double taxAmount;
    private Double totalPrice;
    private Integer sequenceNo;
    private Boolean status;

    // Getters

    public Long getTheaterId() {
        return theaterId;
    }

    public Long getLayoutGroupId() {
        return layoutGroupId;
    }

    public Double getPrice() {
        return price;
    }

    public Double getTaxAmount() {
        return taxAmount;
    }

    public Double getTotalPrice() {
        return totalPrice;
    }

    public Integer getSequenceNo() {
        return sequenceNo;
    }

    public Boolean getStatus() {
        return status;
    }

    // Setters

    public void setTheaterId(Long theaterId) {
        this.theaterId = theaterId;
    }

    public void setLayoutGroupId(Long layoutGroupId) {
        this.layoutGroupId = layoutGroupId;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public void setTaxAmount(Double taxAmount) {
        this.taxAmount = taxAmount;
    }

    public void setTotalPrice(Double totalPrice) {
        this.totalPrice = totalPrice;
    }

    public void setSequenceNo(Integer sequenceNo) {
        this.sequenceNo = sequenceNo;
    }

    public void setStatus(Boolean status) {
        this.status = status;
    }
}