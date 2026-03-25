package Natraj.example.Natraj.Service;

import java.util.List;

import Natraj.example.Natraj.DTO.TheaterLayoutPricingRequestDTO;
import Natraj.example.Natraj.DTO.TheaterLayoutPricingResponseDTO;

public interface TheaterLayoutPricingService {

    TheaterLayoutPricingResponseDTO addPricing(TheaterLayoutPricingRequestDTO dto);

    TheaterLayoutPricingResponseDTO updatePricing(Long id, TheaterLayoutPricingRequestDTO dto);

    List<TheaterLayoutPricingResponseDTO> getPricingByTheater(Long theaterId);
    void deletePricing(Long id);
}
