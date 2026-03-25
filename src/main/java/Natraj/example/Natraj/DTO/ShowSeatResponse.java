package Natraj.example.Natraj.DTO;

import java.util.List;

public class ShowSeatResponse {

    private SeatCountDTO counts;
    private List<ShowSeatDTO> data;

    public SeatCountDTO getCounts() { return counts; }
    public void setCounts(SeatCountDTO counts) { this.counts = counts; }

    public List<ShowSeatDTO> getData() { return data; }
    public void setData(List<ShowSeatDTO> data) { this.data = data; }
}