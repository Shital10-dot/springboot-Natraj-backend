package Natraj.example.Natraj.Controller;

import Natraj.example.Natraj.DTO.DramaRequestDTO;
import Natraj.example.Natraj.DTO.DramaResponseDTO;
import Natraj.example.Natraj.Entity.Drama;
import Natraj.example.Natraj.Service.DramaService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/dramas")
@CrossOrigin
public class DramaController {

    @Autowired
    private DramaService dramaService;

    /* ADD DRAMA */

    @PostMapping
    public DramaResponseDTO saveDrama(@RequestBody DramaRequestDTO request) {

        Drama drama = new Drama();

        drama.setDramaName(request.getDramaName());
        drama.setCastName(request.getCastName());
        drama.setDescription(request.getDescription());
        drama.setShortCode(request.getShortCode());
        drama.setSequenceNo(request.getSequenceNo());
        drama.setStatus(request.getStatus());

        // store base64 directly
        drama.setPosterImage(request.getPosterImage());

        Drama saved = dramaService.saveDrama(drama);

        return new DramaResponseDTO(
                saved.getId(),
                saved.getDramaName(),
                saved.getCastName(),
                saved.getDescription(),
                saved.getPosterImage(),
                saved.getShortCode(),
                saved.getSequenceNo(),
                saved.getStatus()
        );
    }

    /* GET ALL */

    @GetMapping
    public List<DramaResponseDTO> getAll() {

        return dramaService.getAllDramas()
                .stream()
                .map(d -> new DramaResponseDTO(
                        d.getId(),
                        d.getDramaName(),
                        d.getCastName(),
                        d.getDescription(),
                        d.getPosterImage(), // base64 returned
                        d.getShortCode(),
                        d.getSequenceNo(),
                        d.getStatus()))
                .collect(Collectors.toList());
    }

    /* UPDATE */

    @PutMapping("/{id}")
    public DramaResponseDTO updateDrama(
            @PathVariable Long id,
            @RequestBody DramaRequestDTO request) {

        Drama drama = new Drama();

        drama.setDramaName(request.getDramaName());
        drama.setCastName(request.getCastName());
        drama.setDescription(request.getDescription());
        drama.setShortCode(request.getShortCode());
        drama.setSequenceNo(request.getSequenceNo());
        drama.setStatus(request.getStatus());

        if (request.getPosterImage() != null && !request.getPosterImage().isEmpty()) {
            drama.setPosterImage(request.getPosterImage());
        }

        Drama updated = dramaService.updateDrama(id, drama);

        return new DramaResponseDTO(
                updated.getId(),
                updated.getDramaName(),
                updated.getCastName(),
                updated.getDescription(),
                updated.getPosterImage(),
                updated.getShortCode(),
                updated.getSequenceNo(),
                updated.getStatus()
        );
    }



}