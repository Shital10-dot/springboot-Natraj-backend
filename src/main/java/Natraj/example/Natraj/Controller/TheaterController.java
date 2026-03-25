package Natraj.example.Natraj.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import Natraj.example.Natraj.DTO.TheaterRequestDTO;
import Natraj.example.Natraj.DTO.TheaterResponseDTO;
import Natraj.example.Natraj.Response.ApiResponse;
import Natraj.example.Natraj.Service.TheaterService;

@RestController
@RequestMapping("/api/theaters")
@CrossOrigin(origins = "http://localhost:3000")
public class TheaterController {

    @Autowired
    private TheaterService theaterService;

    @PostMapping
    public ApiResponse<TheaterResponseDTO> addTheater(
            @RequestBody TheaterRequestDTO dto) {

        return new ApiResponse<>(
                "Theater added successfully",
                theaterService.addTheater(dto),
                "SUCCESS"
        );
    }

    @GetMapping
    public ApiResponse<List<TheaterResponseDTO>> getAllTheaters() {

        return new ApiResponse<>(
                "Theaters fetched successfully",
                theaterService.getAllTheaters(),
                "SUCCESS"
        );
    }

    @PutMapping("/{id}")
    public ApiResponse<TheaterResponseDTO> updateTheater(
            @PathVariable Long id,
            @RequestBody TheaterRequestDTO dto) {

        return new ApiResponse<>(
                "Theater updated successfully",
                theaterService.updateTheater(id, dto),
                "SUCCESS"
        );
    }
}