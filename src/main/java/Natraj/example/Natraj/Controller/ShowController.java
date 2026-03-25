package Natraj.example.Natraj.Controller;

import Natraj.example.Natraj.DTO.ShowDTO;
import Natraj.example.Natraj.DTO.ShowRequestDTO;
import Natraj.example.Natraj.Service.ShowService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/shows")
@CrossOrigin
public class ShowController {

    @Autowired
    private ShowService showService;

    // ✅ ADD SHOW
    @PostMapping
    public ResponseEntity<?> addShow(@RequestBody ShowRequestDTO dto) {
        return ResponseEntity.ok(showService.addShow(dto));
    }

    // ✅ GET ALL
    @GetMapping
    public ResponseEntity<List<ShowDTO>> getAllShows() {
        return ResponseEntity.ok(showService.getAllShows());
    }

    // ✅ GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<ShowDTO> getShowById(@PathVariable Long id) {
        return ResponseEntity.ok(showService.getShowById(id));
    }

    // ✅ UPDATE SHOW
    @PutMapping("/{id}")
    public ResponseEntity<?> updateShow(
            @PathVariable Long id,
            @RequestBody ShowRequestDTO dto
    ) {
        return ResponseEntity.ok(showService.updateShow(id, dto));
    }

    // ✅ DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteShow(@PathVariable Long id) {
        showService.deleteShow(id);
        return ResponseEntity.ok("Show deleted successfully");
    }
}