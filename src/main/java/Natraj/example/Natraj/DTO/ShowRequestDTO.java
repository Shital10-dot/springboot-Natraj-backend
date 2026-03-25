package Natraj.example.Natraj.DTO;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class ShowRequestDTO {

    private Long theaterId;
    private Long dramaId;
    private Long distributorId;

    private LocalDate showDate;
    private LocalTime startTime;
    private LocalTime endTime;

    private String bookingStatus;

    private Integer totalSeats;
    private Integer availableSeats;

    private Boolean isActive;

    private List<ShowLayoutDTO> layouts;

    // ===== GETTERS & SETTERS =====

    public Long getTheaterId() {
        return theaterId;
    }

    public void setTheaterId(Long theaterId) {
        this.theaterId = theaterId;
    }

    public Long getDramaId() {
        return dramaId;
    }

    public void setDramaId(Long dramaId) {
        this.dramaId = dramaId;
    }

    public Long getDistributorId() {
        return distributorId;
    }

    public void setDistributorId(Long distributorId) {
        this.distributorId = distributorId;
    }

    public LocalDate getShowDate() {
        return showDate;
    }

    public void setShowDate(LocalDate showDate) {
        this.showDate = showDate;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalTime startTime) {
        this.startTime = startTime;
    }

    public LocalTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalTime endTime) {
        this.endTime = endTime;
    }

    public String getBookingStatus() {
        return bookingStatus;
    }

    public void setBookingStatus(String bookingStatus) {
        this.bookingStatus = bookingStatus;
    }

    public Integer getTotalSeats() {
        return totalSeats;
    }

    public void setTotalSeats(Integer totalSeats) {
        this.totalSeats = totalSeats;
    }

    public Integer getAvailableSeats() {
        return availableSeats;
    }

    public void setAvailableSeats(Integer availableSeats) {
        this.availableSeats = availableSeats;
    }

    public Boolean getIsActive() {
        return isActive;
    }

    public void setIsActive(Boolean isActive) {
        this.isActive = isActive;
    }

    public List<ShowLayoutDTO> getLayouts() {
        return layouts;
    }

    public void setLayouts(List<ShowLayoutDTO> layouts) {
        this.layouts = layouts;
    }
}