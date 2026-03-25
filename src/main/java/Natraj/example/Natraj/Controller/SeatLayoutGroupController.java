package Natraj.example.Natraj.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

import Natraj.example.Natraj.DTO.SeatLayoutGroupDTO;
import Natraj.example.Natraj.Service.SeatLayoutGroupService;

@RestController
@RequestMapping("/api/seat-layout-groups")
@CrossOrigin
public class SeatLayoutGroupController {

    @Autowired
    private SeatLayoutGroupService service;

    @GetMapping
    public ResponseEntity<?> getAll() {
        List<SeatLayoutGroupDTO> list = service.getAll();

        return ResponseEntity.ok(
                Map.of(
                        "status", "SUCCESS",
                        "message", "Seat Layout Groups fetched successfully",
                        "data", list
                )
        );
    }

    @PostMapping
    public ResponseEntity<?> save(@RequestBody SeatLayoutGroupDTO dto) {
        try {
            SeatLayoutGroupDTO saved = service.save(dto);

            return ResponseEntity.ok(
                    Map.of(
                            "status", "SUCCESS",
                            "message", "Seat Layout Group added successfully",
                            "data", saved
                    )
            );
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
                    Map.of(
                            "status", "FAILURE",
                            "message", e.getMessage()
                    )
            );
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id,
                                    @RequestBody SeatLayoutGroupDTO dto) {
        try {
            SeatLayoutGroupDTO updated = service.update(id, dto);

            return ResponseEntity.ok(
                    Map.of(
                            "status", "SUCCESS",
                            "message", "Seat Layout Group updated successfully",
                            "data", updated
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