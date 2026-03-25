package Natraj.example.Natraj.Service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import Natraj.example.Natraj.DTO.CityDTO;
import Natraj.example.Natraj.Entity.City_Entity;
import Natraj.example.Natraj.Repository.CityRepository;

@Service
public class CityServiceImpl implements CityService {

    @Autowired
    private CityRepository cityRepository;

    @Override
    public CityDTO saveCity(CityDTO dto) {

        City_Entity entity = new City_Entity();
        entity.setCityName(dto.getCityName());
        Integer maxSeq = cityRepository.getMaxSequenceNo();
        entity.setSequenceNo(maxSeq + 1);
        entity.setStatus(dto.getStatus());

        City_Entity saved = cityRepository.save(entity);

        return new CityDTO(
                saved.getId(),
                saved.getCityName(),
                saved.getSequenceNo(),
                saved.getStatus()
        );
    }

    @Override
    public List<CityDTO> getAllCities() {

        return cityRepository.findAll()
                .stream()
                .map(city -> new CityDTO(
                        city.getId(),
                        city.getCityName(),
                        city.getSequenceNo(),
                        city.getStatus()
                ))
                .collect(Collectors.toList());
    }

    @Override
    public CityDTO getCityById(Long id) {

        City_Entity city = cityRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("City not found"));

        return new CityDTO(
                city.getId(),
                city.getCityName(),
                city.getSequenceNo(),
                city.getStatus()
        );
    }

    @Override
    public void deleteCity(Long id) {
        cityRepository.deleteById(id);
    }

    @Override
    public CityDTO updateCity(Long id, CityDTO dto) {

        City_Entity city = cityRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("City not found"));

        city.setCityName(dto.getCityName());
        city.setSequenceNo(dto.getSequenceNo());
        city.setStatus(dto.getStatus());

        City_Entity updated = cityRepository.save(city);

        return new CityDTO(
                updated.getId(),
                updated.getCityName(),
                updated.getSequenceNo(),
                updated.getStatus()
        );
    }
}
