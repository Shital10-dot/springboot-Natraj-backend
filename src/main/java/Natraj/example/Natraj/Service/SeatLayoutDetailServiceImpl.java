package Natraj.example.Natraj.Service;

import Natraj.example.Natraj.DTO.*;
import Natraj.example.Natraj.Entity.SeatLayoutDetail;
import Natraj.example.Natraj.Repository.SeatLayoutDetailRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class SeatLayoutDetailServiceImpl implements SeatLayoutDetailService {

    @Autowired
    private SeatLayoutDetailRepository repository;

    @Override
    public SeatLayoutResponseDTO addSeatLayout(SeatLayoutRequestDTO dto) {

        boolean exists = repository.existsByLayoutPricingIdAndRowNameAndStartSeatNoAndEndSeatNo(
                dto.getLayoutPricingId(),
                dto.getRowName(),
                dto.getStartSeatNo(),
                dto.getEndSeatNo()
        );

        if (exists) {
            throw new RuntimeException("Duplicate seat layout already exists");
        }

        Integer maxSeq = repository.getMaxSequence(dto.getLayoutPricingId());

        SeatLayoutDetail seat = new SeatLayoutDetail();

        seat.setTheaterId(dto.getTheaterId());
        seat.setLayoutPricingId(dto.getLayoutPricingId());
        seat.setRowName(dto.getRowName());
        seat.setStartSeatNo(dto.getStartSeatNo());
        seat.setEndSeatNo(dto.getEndSeatNo());

        seat.setIsAvailable(dto.getIsAvailable());
        seat.setIsGap(dto.getIsGap());
        seat.setIsBigGap(dto.getIsBigGap());
        seat.setIsTopGap(dto.getIsTopGap());

        // ✅ FIX NULL
        seat.setSequenceNo((maxSeq == null ? 0 : maxSeq) + 1);

        SeatLayoutDetail saved = repository.save(seat);

        return map(saved);
    }

    @Override
    public SeatLayoutResponseDTO updateSeatLayout(Long id, SeatLayoutRequestDTO dto) {

        SeatLayoutDetail seat = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Seat not found"));

        seat.setRowName(dto.getRowName());
        seat.setStartSeatNo(dto.getStartSeatNo());
        seat.setEndSeatNo(dto.getEndSeatNo());
        seat.setIsAvailable(dto.getIsAvailable());
        seat.setIsGap(dto.getIsGap());
        seat.setIsBigGap(dto.getIsBigGap());
        seat.setIsTopGap(dto.getIsTopGap());

        return map(repository.save(seat));
    }

    @Override
    public List<SeatLayoutResponseDTO> getSeatLayout(Long layoutPricingId) {

        return repository.findByLayoutPricingId(layoutPricingId)
                .stream()
                .map(this::map)
                .toList();
    }

    @Override
    public void deleteSeatLayout(Long id) {
        repository.deleteById(id);
    }

    @Override
    public List<SeatPreviewDTO> getSeatPreviewByTheater(Long theaterId) {

        List<Object[]> rows = repository.getSeatPreviewByTheaterId(theaterId);

        List<SeatPreviewDTO> result = new ArrayList<>();

        for (Object[] r : rows) {

            SeatPreviewDTO dto = new SeatPreviewDTO();

            dto.setLayoutName((String) r[0]);
            dto.setRowName((String) r[1]);
            dto.setStartSeatNo((Integer) r[2]);
            dto.setEndSeatNo((Integer) r[3]);
            dto.setIsGap((Boolean) r[4]);
            dto.setIsBigGap((Boolean) r[5]);
            dto.setIsTopGap((Boolean) r[6]);
            dto.setSequenceNo((Integer) r[7]);

            result.add(dto);
        }

        return result;
    }

    private SeatLayoutResponseDTO map(SeatLayoutDetail s) {

        return new SeatLayoutResponseDTO(
                s.getId(),
                s.getRowName(),
                s.getStartSeatNo(),
                s.getEndSeatNo(),
                s.getSequenceNo(),
                s.getIsAvailable(),
                s.getIsGap(),
                s.getIsBigGap(),
                s.getIsTopGap()
        );
    }
}