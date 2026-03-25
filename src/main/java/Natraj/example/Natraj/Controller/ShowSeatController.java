package Natraj.example.Natraj.Controller;

import Natraj.example.Natraj.DTO.SeatSegmentDTO;
import Natraj.example.Natraj.DTO.ShowSeatResponse;
import Natraj.example.Natraj.Service.BookingService;
import Natraj.example.Natraj.Service.ShowSeatService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/show-seats")
@CrossOrigin
public class ShowSeatController {

    @Autowired
    private ShowSeatService showSeatService;   // ✅ renamed

    @Autowired
    private BookingService bookingService;     // ✅ correct variable

    // OLD API
    @GetMapping("/{showId}")
    public ShowSeatResponse getSeats(@PathVariable Long showId) {
        return showSeatService.getShowSeats(showId);
    }

    // NEW API (for layout + booking)
    @GetMapping("/{showId}/{theaterId}")
    public ResponseEntity<?> getSeatsWithLayout(
            @PathVariable Long showId,
            @PathVariable Long theaterId) {

        List<SeatSegmentDTO> data =
                bookingService.getShowSeats(showId, theaterId);

        return ResponseEntity.ok(data);
    }
}