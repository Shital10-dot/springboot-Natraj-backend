package Natraj.example.Natraj.DTO;

public class ShowLayoutDTO {

    private Long theaterLayoutPricingId;
    private Double price;
    private String layoutName;
    private Double taxPercent;
    private Double taxAmount;
    private Double totalPrice;
    private Long layoutId;

    // ===== GETTERS & SETTERS =====

    public Double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(Double totalPrice) {
        this.totalPrice = totalPrice;
    }

    public Double getTaxAmount() {
        return taxAmount;
    }

    public void setTaxAmount(Double taxAmount) {
        this.taxAmount = taxAmount;
    }

    public Long getTheaterLayoutPricingId() {
        return theaterLayoutPricingId;
    }

    public void setTheaterLayoutPricingId(Long theaterLayoutPricingId) {
        this.theaterLayoutPricingId = theaterLayoutPricingId;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String getLayoutName() {
        return layoutName;
    }

    public void setLayoutName(String layoutName) {
        this.layoutName = layoutName;
    }

    public Long getLayoutId() {
        return layoutId;
    }

    public void setLayoutId(Long layoutId) {
        this.layoutId = layoutId;
    }
}