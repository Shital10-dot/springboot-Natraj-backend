package Natraj.example.Natraj.Service;

import java.util.List;
import Natraj.example.Natraj.DTO.SeatLayoutGroupDTO;

public interface SeatLayoutGroupService {

    SeatLayoutGroupDTO save(SeatLayoutGroupDTO dto);

    SeatLayoutGroupDTO update(Long id, SeatLayoutGroupDTO dto);

    List<SeatLayoutGroupDTO> getAll();
}