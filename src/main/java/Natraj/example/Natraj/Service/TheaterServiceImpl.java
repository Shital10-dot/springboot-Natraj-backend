package Natraj.example.Natraj.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import Natraj.example.Natraj.Entity.Theater;
import Natraj.example.Natraj.Entity.City_Entity;
import Natraj.example.Natraj.Repository.TheaterRepository;
import Natraj.example.Natraj.Repository.CityRepository;
import Natraj.example.Natraj.DTO.TheaterRequestDTO;
import Natraj.example.Natraj.DTO.TheaterResponseDTO;

@Service
public class TheaterServiceImpl implements TheaterService {

    @Autowired
    private TheaterRepository theaterRepository;

    @Autowired
    private CityRepository cityRepository;

    @Override
    public TheaterResponseDTO addTheater(TheaterRequestDTO dto) {

        City_Entity city = cityRepository.findById(dto.getCityId())
                .orElseThrow(() -> new RuntimeException("City not found"));

        Theater theater = new Theater();
        theater.setCity(city);
        theater.setTheaterName(dto.getTheaterName());
        theater.setTheaterAddress(dto.getTheaterAddress());
        theater.setLatitude(dto.getLatitude());
        theater.setLongitude(dto.getLongitude());
        theater.setLayoutImage(dto.getLayoutImage());
        theater.setSequenceNo(dto.getSequenceNo());
        theater.setStatus(dto.getStatus());

        Theater saved = theaterRepository.save(theater);

        return mapToResponse(saved);
    }

    @Override
    public List<TheaterResponseDTO> getAllTheaters() {
        return theaterRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    private TheaterResponseDTO mapToResponse(Theater theater) {
        return new TheaterResponseDTO(
                theater.getId(),
                theater.getCity().getId(),
                theater.getCity().getCityName(),
                theater.getTheaterName(),
                theater.getTheaterAddress(),
                theater.getLatitude(),
                theater.getLongitude(),
                theater.getLayoutImage(),
                theater.getSequenceNo(),
                theater.getStatus()
        );
    }
    @Override
    public TheaterResponseDTO updateTheater(Long id, TheaterRequestDTO dto) {

        Theater theater = theaterRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Theater not found"));

        City_Entity city = cityRepository.findById(dto.getCityId())
                .orElseThrow(() -> new RuntimeException("City not found"));

        theater.setCity(city);
        theater.setTheaterName(dto.getTheaterName());
        theater.setTheaterAddress(dto.getTheaterAddress());
        theater.setLatitude(dto.getLatitude());
        theater.setLongitude(dto.getLongitude());
        theater.setLayoutImage(dto.getLayoutImage());
        theater.setSequenceNo(dto.getSequenceNo());
        theater.setStatus(dto.getStatus());

        Theater updated = theaterRepository.save(theater);

        return mapToResponse(updated);
    }
}