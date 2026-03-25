package Natraj.example.Natraj.Controller;

import java.util.List;

import Natraj.example.Natraj.DTO.SeatPreviewDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import Natraj.example.Natraj.DTO.SeatLayoutRequestDTO;
import Natraj.example.Natraj.DTO.SeatLayoutResponseDTO;
import Natraj.example.Natraj.Response.ApiResponse;
import Natraj.example.Natraj.Service.SeatLayoutDetailService;

@RestController
@RequestMapping("/api/seat-layout-details")
@CrossOrigin(origins = "http://localhost:3000")
public class SeatLayoutDetailController {

    @Autowired
    private SeatLayoutDetailService service;

    @PostMapping
    public ApiResponse<SeatLayoutResponseDTO> addSeatLayout(@RequestBody SeatLayoutRequestDTO dto) {

        return new ApiResponse<>(
                "Seat layout added successfully",
                service.addSeatLayout(dto),
                "SUCCESS"
        );
    }

    @PutMapping("/{id}")
    public ApiResponse<SeatLayoutResponseDTO> updateSeatLayout(
            @PathVariable Long id,
            @RequestBody SeatLayoutRequestDTO dto) {

        return new ApiResponse<>(
                "Seat layout updated successfully",
                service.updateSeatLayout(id, dto),
                "SUCCESS"
        );
    }

    @GetMapping("/layout/{layoutPricingId}")
    public ApiResponse<List<SeatLayoutResponseDTO>> getSeatLayout(
            @PathVariable Long layoutPricingId) {

        return new ApiResponse<>(
                "Seat layout fetched successfully",
                service.getSeatLayout(layoutPricingId),
                "SUCCESS"
        );
    }

    @DeleteMapping("/{id}")
    public ApiResponse<String> deleteSeatLayout(@PathVariable Long id) {

        service.deleteSeatLayout(id);

        return new ApiResponse<>(
                "Seat layout deleted",
                "Deleted",
                "SUCCESS"
        );
    }

    @Autowired
    private SeatLayoutDetailService seatLayoutDetailService;
    @GetMapping("/theater/{theaterId}/preview")
    public ApiResponse getSeatPreview(@PathVariable Long theaterId){

        List<SeatPreviewDTO> data = seatLayoutDetailService.getSeatPreviewByTheater(theaterId);

        return new ApiResponse("Seat preview fetched successfully", data, "SUCCESS");
    }
}