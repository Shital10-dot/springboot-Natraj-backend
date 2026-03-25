package Natraj.example.Natraj.Service;

import java.util.List;
import Natraj.example.Natraj.DTO.CityDTO;

public interface CityService {

    CityDTO saveCity(CityDTO cityDTO);

    CityDTO updateCity(Long id, CityDTO cityDTO);

    List<CityDTO> getAllCities();

    CityDTO getCityById(Long id);

    void deleteCity(Long id);
}