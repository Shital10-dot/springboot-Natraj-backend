package Natraj.example.Natraj.DTO;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class ShowDTO {

    private Long id;

    private String theaterName;
    private String dramaName;
    private String distributorName;

    private LocalDate showDate;
    private LocalTime startTime;
    private LocalTime endTime;

    private String bookingStatus;
    private Long theaterId;

    private int totalSeats;
    private int availableSeats;

    private Boolean isActive;
    private List<ShowLayoutDTO> layouts;

    // Getters and Setters

    public Long getTheaterId() {
        return theaterId;
    }

    public void setTheaterId(Long theaterId) {
        this.theaterId = theaterId;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTheaterName() { return theaterName; }
    public void setTheaterName(String theaterName) { this.theaterName = theaterName; }

    public String getDramaName() { return dramaName; }
    public void setDramaName(String dramaName) { this.dramaName = dramaName; }

    public String getDistributorName() { return distributorName; }
    public void setDistributorName(String distributorName) { this.distributorName = distributorName; }

    public LocalDate getShowDate() { return showDate; }
    public void setShowDate(LocalDate showDate) { this.showDate = showDate; }

    public LocalTime getStartTime() { return startTime; }
    public void setStartTime(LocalTime startTime) { this.startTime = startTime; }

    public LocalTime getEndTime() { return endTime; }
    public void setEndTime(LocalTime endTime) { this.endTime = endTime; }

    public String getBookingStatus() { return bookingStatus; }
    public void setBookingStatus(String bookingStatus) { this.bookingStatus = bookingStatus; }

    public int getTotalSeats() { return totalSeats; }
    public void setTotalSeats(int totalSeats) { this.totalSeats = totalSeats; }

    public int getAvailableSeats() { return availableSeats; }
    public void setAvailableSeats(int availableSeats) { this.availableSeats = availableSeats; }

    public Boolean getIsActive() { return isActive; }
    public void setIsActive(Boolean isActive) { this.isActive = isActive; }

    public List<ShowLayoutDTO> getLayouts() {
        return layouts;
    }

    public void setLayouts(List<ShowLayoutDTO> layouts) {
        this.layouts = layouts;
    }
}