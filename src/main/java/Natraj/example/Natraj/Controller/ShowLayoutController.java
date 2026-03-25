package Natraj.example.Natraj.Controller;

import Natraj.example.Natraj.DTO.ShowLayoutDTO;
import Natraj.example.Natraj.Entity.LayoutGroup;
import Natraj.example.Natraj.Entity.ShowLayoutPricing;
import Natraj.example.Natraj.Repository.LayoutGroupRepository;
import Natraj.example.Natraj.Repository.ShowLayoutPricingRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/show-layout")
@CrossOrigin
public class ShowLayoutController {

    @Autowired
    private LayoutGroupRepository layoutGroupRepository;

    @Autowired
    private ShowLayoutPricingRepository repository;

    @GetMapping("/{showId}")
    public List<ShowLayoutDTO> getLayouts(@PathVariable Long showId) {

        List<ShowLayoutPricing> list = repository.findByShowId(showId);

        return list.stream().map(l -> {

            ShowLayoutDTO dto = new ShowLayoutDTO();

            dto.setTheaterLayoutPricingId(
                    l.getTheaterLayoutPricing().getId()
            );

            // ✅ ADD HERE
            dto.setLayoutName(
                    layoutGroupRepository
                            .findById(l.getTheaterLayoutPricing().getLayoutGroupId())
                            .map(LayoutGroup::getLayoutName)
                            .orElse("Unknown")
            );



            return dto;

        }).toList();
    }

}