package Natraj.example.Natraj.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import Natraj.example.Natraj.DTO.TheaterLayoutPricingRequestDTO;
import Natraj.example.Natraj.DTO.TheaterLayoutPricingResponseDTO;
import Natraj.example.Natraj.Response.ApiResponse;
import Natraj.example.Natraj.Service.TheaterLayoutPricingService;

@RestController
@RequestMapping("/api/layout-pricing")
@CrossOrigin(origins = "http://localhost:3000")
public class TheaterLayoutPricingController {

    @Autowired
    private TheaterLayoutPricingService service;

    @PostMapping
    public ApiResponse<TheaterLayoutPricingResponseDTO> addPricing(
            @RequestBody TheaterLayoutPricingRequestDTO dto){

        return new ApiResponse<>(
                "Layout pricing added successfully",
                service.addPricing(dto),
                "SUCCESS"
        );
    }

    @PutMapping("/{id}")
    public ApiResponse<TheaterLayoutPricingResponseDTO> updatePricing(
            @PathVariable Long id,
            @RequestBody TheaterLayoutPricingRequestDTO dto){

        return new ApiResponse<>(
                "Layout pricing updated successfully",
                service.updatePricing(id, dto),
                "SUCCESS"
        );
    }

    @GetMapping("/theater/{theaterId}")
    public ApiResponse<List<TheaterLayoutPricingResponseDTO>> getByTheater(
            @PathVariable Long theaterId){

        return new ApiResponse<>(
                "Layout pricing fetched",
                service.getPricingByTheater(theaterId),
                "SUCCESS"
        );
    }

    @DeleteMapping("/{id}")
    public ApiResponse<String> deletePricing(@PathVariable Long id){

        service.deletePricing(id);

        return new ApiResponse<>(
                "Layout pricing deleted successfully",
                null,
                "SUCCESS"
        );
    }
}