package Natraj.example.Natraj.DTO;

public class TheaterLayoutPricingResponseDTO {

    private Long id;
    private Long theaterId;
    private Long layoutGroupId;
    private String layoutName;
    private Double price;
    private Double taxAmount;
    private Double totalPrice;
    private Integer sequenceNo;
    private Boolean status;

    public TheaterLayoutPricingResponseDTO(
            Long id,
            Long theaterId,
            Long layoutGroupId,
            String layoutName,
            Double price,
            Double taxAmount,
            Double totalPrice,
            Integer sequenceNo,
            Boolean status
    ) {
        this.id = id;
        this.theaterId = theaterId;
        this.layoutGroupId = layoutGroupId;
        this.layoutName = layoutName;
        this.price = price;
        this.taxAmount = taxAmount;
        this.totalPrice = totalPrice;
        this.sequenceNo = sequenceNo;
        this.status = status;
    }

    public Long getId() { return id; }

    public Long getTheaterId() { return theaterId; }

    public Long getLayoutGroupId() { return layoutGroupId; }

    public String getLayoutName() { return layoutName; }

    public Double getPrice() { return price; }

    public Double getTaxAmount() { return taxAmount; }

    public Double getTotalPrice() { return totalPrice; }

    public Integer getSequenceNo() { return sequenceNo; }

    public Boolean getStatus() { return status; }
}