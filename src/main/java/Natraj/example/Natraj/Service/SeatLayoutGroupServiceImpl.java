package Natraj.example.Natraj.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

import Natraj.example.Natraj.DTO.SeatLayoutGroupDTO;
import Natraj.example.Natraj.Entity.SeatLayoutGroup;
import Natraj.example.Natraj.Repository.SeatLayoutGroupRepository;

@Service
public class SeatLayoutGroupServiceImpl implements SeatLayoutGroupService {

    @Autowired
    private SeatLayoutGroupRepository repository;

    @Autowired
    private SeatLayoutGroupRepository seatLayoutGroupRepository;

    @Override
    public SeatLayoutGroupDTO save(SeatLayoutGroupDTO dto) {

        if (repository.existsByShortCode(dto.getShortCode())) {
            throw new RuntimeException("Short Code already exists");
        }

        SeatLayoutGroup entity = new SeatLayoutGroup();
        entity.setGroupName(dto.getGroupName());
        entity.setShortCode(dto.getShortCode());
        // ✅ AUTO GENERATE SEQUENCE
        Integer maxSeq = seatLayoutGroupRepository.getMaxSequenceNo();
        entity.setSequenceNo(maxSeq + 1);
        entity.setStatus(dto.getStatus());

        SeatLayoutGroup saved = repository.save(entity);

        dto.setId(saved.getId());
        return dto;
    }

    @Override
    public SeatLayoutGroupDTO update(Long id, SeatLayoutGroupDTO dto) {

        SeatLayoutGroup entity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Seat Layout Group not found"));

        entity.setGroupName(dto.getGroupName());
        entity.setShortCode(dto.getShortCode());
        entity.setSequenceNo(dto.getSequenceNo());
        entity.setStatus(dto.getStatus());

        SeatLayoutGroup updated = repository.save(entity);

        dto.setId(updated.getId());
        return dto;
    }

    @Override
    public List<SeatLayoutGroupDTO> getAll() {

        return repository.findAll()
                .stream()
                .map(e -> {
                    SeatLayoutGroupDTO dto = new SeatLayoutGroupDTO();
                    dto.setId(e.getId());
                    dto.setGroupName(e.getGroupName());
                    dto.setShortCode(e.getShortCode());
                    dto.setSequenceNo(e.getSequenceNo());
                    dto.setStatus(e.getStatus());
                    return dto;
                })
                .collect(Collectors.toList());
    }
}
