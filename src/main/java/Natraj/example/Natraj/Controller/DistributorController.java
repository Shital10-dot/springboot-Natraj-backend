package Natraj.example.Natraj.Controller;

import Natraj.example.Natraj.DTO.DistributorRequestDTO;
import Natraj.example.Natraj.Entity.Distributor;
import Natraj.example.Natraj.Service.DistributorService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/distributors")
@CrossOrigin("*")
public class DistributorController {

    private final DistributorService distributorService;

    public DistributorController(DistributorService distributorService) {
        this.distributorService = distributorService;
    }

    @PostMapping
    public Object addDistributor(
            @RequestBody DistributorRequestDTO request
    ) {
        return distributorService.addDistributor(request);
    }

    @GetMapping
    public Object getAllDistributors() {
        return distributorService.getAllDistributors();
    }

    @PutMapping("/{id}")
    public Object updateDistributor(
            @PathVariable Long id,
            @RequestBody DistributorRequestDTO request
    ) {
        return distributorService.updateDistributor(id, request);
    }

    

    @GetMapping("/theater/{theaterId}")
    public List<Distributor> getDistributorsByTheater(
            @PathVariable Long theaterId
    ) {

        return distributorService.getDistributorsByTheater(theaterId);

    }
}

