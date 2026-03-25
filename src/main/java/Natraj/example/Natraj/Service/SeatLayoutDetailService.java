package Natraj.example.Natraj.Service;

import java.util.List;

import Natraj.example.Natraj.DTO.SeatLayoutRequestDTO;
import Natraj.example.Natraj.DTO.SeatLayoutResponseDTO;
import Natraj.example.Natraj.DTO.SeatPreviewDTO;

public interface SeatLayoutDetailService {

    SeatLayoutResponseDTO addSeatLayout(SeatLayoutRequestDTO dto);

    SeatLayoutResponseDTO updateSeatLayout(Long id, SeatLayoutRequestDTO dto);

    List<SeatLayoutResponseDTO> getSeatLayout(Long layoutPricingId);

    List<SeatPreviewDTO> getSeatPreviewByTheater(Long theaterId);

    void deleteSeatLayout(Long id);
}