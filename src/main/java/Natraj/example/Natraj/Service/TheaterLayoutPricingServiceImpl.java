package Natraj.example.Natraj.Service;

import java.util.List;

import Natraj.example.Natraj.Entity.LayoutGroup;
import Natraj.example.Natraj.Repository.LayoutGroupRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import Natraj.example.Natraj.DTO.TheaterLayoutPricingRequestDTO;
import Natraj.example.Natraj.DTO.TheaterLayoutPricingResponseDTO;
import Natraj.example.Natraj.Entity.TheaterLayoutPricing;
import Natraj.example.Natraj.Repository.TheaterLayoutPricingRepository;

@Service
public class TheaterLayoutPricingServiceImpl implements TheaterLayoutPricingService {

    @Autowired
    private TheaterLayoutPricingRepository repository;

    @Autowired
    private LayoutGroupRepository layoutGroupRepository;

    // ================= ADD =================
    @Override
    public TheaterLayoutPricingResponseDTO addPricing(TheaterLayoutPricingRequestDTO dto){

        Integer maxSeq = repository.getMaxSequenceByTheater(dto.getTheaterId());
        if (maxSeq == null) maxSeq = 0;

        TheaterLayoutPricing pricing = new TheaterLayoutPricing();

        pricing.setTheaterId(dto.getTheaterId());
        pricing.setLayoutGroupId(dto.getLayoutGroupId());
        pricing.setPrice(dto.getPrice());
        pricing.setTaxAmount(dto.getTaxAmount());
        pricing.setTotalPrice(dto.getTotalPrice());

        // ✅ FETCH NAME FROM layout_group
        LayoutGroup group = layoutGroupRepository
                .findById(dto.getLayoutGroupId())
                .orElse(null);

        pricing.setLayoutName(
                group != null ? group.getLayoutName() : "Unknown"
        );

        // AUTO SEQUENCE
        pricing.setSequenceNo(maxSeq + 1);
        pricing.setStatus(true);

        TheaterLayoutPricing saved = repository.save(pricing);

        return map(saved);
    }

    // ================= UPDATE =================
    @Override
    public TheaterLayoutPricingResponseDTO updatePricing(Long id, TheaterLayoutPricingRequestDTO dto){

        TheaterLayoutPricing pricing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pricing not found"));

        pricing.setPrice(dto.getPrice());
        pricing.setTaxAmount(dto.getTaxAmount());
        pricing.setTotalPrice(dto.getTotalPrice());
        pricing.setSequenceNo(dto.getSequenceNo());
        pricing.setStatus(dto.getStatus());

        TheaterLayoutPricing updated = repository.save(pricing);

        return map(updated);
    }

    @Override
    public void deletePricing(Long id) {
        repository.deleteById(id);
    }

    // ================= GET =================
    @Override
    public List<TheaterLayoutPricingResponseDTO> getPricingByTheater(Long theaterId){

        return repository.findByTheaterId(theaterId)
                .stream()
                .map(this::map)
                .toList();
    }

    // ================= MAPPER =================
    private TheaterLayoutPricingResponseDTO map(TheaterLayoutPricing p){

        return new TheaterLayoutPricingResponseDTO(
                p.getId(),
                p.getTheaterId(),
                p.getLayoutGroupId(),
                p.getLayoutName() != null ? p.getLayoutName() : "Unknown",
                p.getPrice(),
                p.getTaxAmount(),
                p.getTotalPrice(),
                p.getSequenceNo(),
                p.getStatus()
        );
    }
}