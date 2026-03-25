package Natraj.example.Natraj.Entity;

import jakarta.persistence.*;

@Entity
@Table(name = "show_seat_booking")
public class ShowSeatBooking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "layout_pricing_id")
    private TheaterLayoutPricing layoutPricing;

    private Long showId;
    private Long layoutPricingId;
    private String rowName;
    private Integer seatNo;
    private String status;

    public Long getId() { return id; }

    public Long getShowId() { return showId; }
    public void setShowId(Long showId) { this.showId = showId; }

    public Long getLayoutPricingId() { return layoutPricingId; }
    public void setLayoutPricingId(Long layoutPricingId) { this.layoutPricingId = layoutPricingId; }

    public String getRowName() { return rowName; }
    public void setRowName(String rowName) { this.rowName = rowName; }

    public Integer getSeatNo() { return seatNo; }
    public void setSeatNo(Integer seatNo) { this.seatNo = seatNo; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}