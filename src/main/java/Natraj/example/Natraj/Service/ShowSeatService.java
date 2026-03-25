package Natraj.example.Natraj.Service;

import Natraj.example.Natraj.DTO.ShowSeatResponse;

public interface ShowSeatService {

    ShowSeatResponse getShowSeats(Long showId);

    void generateSeats(Long showId, Long theaterId);
}