package Natraj.example.Natraj.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

import java.util.List;
import java.util.Map;

import Natraj.example.Natraj.DTO.CityDTO;
import Natraj.example.Natraj.Service.CityService;


@RestController
@RequestMapping("/api/cities")
@CrossOrigin
public class CityController {

    @Autowired
    private CityService cityService;

    @PostMapping
    public CityDTO saveCity(@RequestBody CityDTO dto) {
        return cityService.saveCity(dto);
    }

    @GetMapping
    public List<CityDTO> getAllCities() {
        return cityService.getAllCities();
    }

    @GetMapping("/{id}")
    public CityDTO getCityById(@PathVariable Long id) {
        return cityService.getCityById(id);
    }

    @DeleteMapping("/{id}")
    public String deleteCity(@PathVariable Long id) {
        cityService.deleteCity(id);
        return "City deleted successfully";
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateCity(@PathVariable Long id,
                                        @RequestBody CityDTO dto) {
        try {
            CityDTO updatedCity = cityService.updateCity(id, dto);

            return ResponseEntity.ok().body(
                    Map.of(
                            "status", "SUCCESS",
                            "message", "City updated successfully",
                            "data", updatedCity
                    )
            );

        } catch (RuntimeException e) {

            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                    Map.of(
                            "status", "FAILURE",
                            "message", e.getMessage()
                    )
            );
        }
    }
}