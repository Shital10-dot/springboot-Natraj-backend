package Natraj.example.Natraj.Entity;

import jakarta.persistence.*;

@Entity
@Table(name = "show_layout_pricing")
public class ShowLayoutPricing {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "show_id")
    private Show show;

    @ManyToOne
    @JoinColumn(name = "theater_layout_pricing_id")
    private TheaterLayoutPricing theaterLayoutPricing;

    private Double price;
    private Double taxAmount;
    private Double totalPrice;

    // ===== GETTERS & SETTERS =====

    public Long getId() {
        return id;
    }

    public Show getShow() {
        return show;
    }

    public void setShow(Show show) {
        this.show = show;
    }

    public TheaterLayoutPricing getTheaterLayoutPricing() {
        return theaterLayoutPricing;
    }

    public void setTheaterLayoutPricing(TheaterLayoutPricing theaterLayoutPricing) {
        this.theaterLayoutPricing = theaterLayoutPricing;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Double getTaxAmount() {
        return taxAmount;
    }

    public void setTaxAmount(Double taxAmount) {
        this.taxAmount = taxAmount;
    }

    public Double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(Double totalPrice) {
        this.totalPrice = totalPrice;
    }

    public void setTheaterLayoutPricingId(Long theaterLayoutPricingId) {
        this.theaterLayoutPricing = theaterLayoutPricing;
    }
}