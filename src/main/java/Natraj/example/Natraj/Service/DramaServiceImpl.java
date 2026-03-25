package Natraj.example.Natraj.Service;

import Natraj.example.Natraj.Entity.Drama;
import Natraj.example.Natraj.Repository.DramaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DramaServiceImpl implements DramaService {

    @Autowired
    private DramaRepository dramaRepository;

    @Override
    public Drama saveDrama(Drama drama) {

        Integer maxSeq = dramaRepository.getMaxSequence();

        if(maxSeq == null){
            maxSeq = 0;
        }

        drama.setSequenceNo(maxSeq + 1);

        return dramaRepository.save(drama);
    }

    @Override
    public List<Drama> getAllDramas() {
        return dramaRepository.findAll();
    }

    @Override
    public Drama getDramaById(Long id) {
        return dramaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Drama not found"));
    }

    @Override
    public Drama updateDrama(Long id, Drama drama) {

        Drama existing = getDramaById(id);

        existing.setDramaName(drama.getDramaName());
        existing.setCastName(drama.getCastName());
        existing.setDescription(drama.getDescription());
        existing.setPosterImage(drama.getPosterImage());
        existing.setShortCode(drama.getShortCode());
        existing.setStatus(drama.getStatus());

        return dramaRepository.save(existing);
    }

    @Override
    public void deleteDrama(Long id) {
        dramaRepository.deleteById(id);
    }
}



