package Natraj.example.Natraj.DTO;

public class SeatDTO {

    private Integer seatNo;
    private String status;

    public SeatDTO(Integer seatNo, String status) {
        this.seatNo = seatNo;
        this.status = status;
    }

    public Integer getSeatNo() { return seatNo; }
    public String getStatus() { return status; }
}