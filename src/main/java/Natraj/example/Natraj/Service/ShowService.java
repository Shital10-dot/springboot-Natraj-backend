package Natraj.example.Natraj.Service;

import Natraj.example.Natraj.DTO.ShowDTO;
import Natraj.example.Natraj.DTO.ShowRequestDTO;

import java.util.List;

public interface ShowService {

    ShowDTO addShow(ShowRequestDTO dto);

    List<ShowDTO> getAllShows();

    ShowDTO getShowById(Long id);

    ShowDTO updateShow(Long id, ShowRequestDTO dto);

    void deleteShow(Long id);
}