package Natraj.example.Natraj.Service;

import java.util.List;
import Natraj.example.Natraj.DTO.TheaterRequestDTO;
import Natraj.example.Natraj.DTO.TheaterResponseDTO;

public interface TheaterService {

    TheaterResponseDTO addTheater(TheaterRequestDTO dto);

    TheaterResponseDTO updateTheater(Long id, TheaterRequestDTO dto);

    List<TheaterResponseDTO> getAllTheaters();
}