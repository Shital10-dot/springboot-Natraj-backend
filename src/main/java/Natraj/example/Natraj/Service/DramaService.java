package Natraj.example.Natraj.Service;

import Natraj.example.Natraj.Entity.Drama;
import java.util.List;

public interface DramaService {

    Drama saveDrama(Drama drama);

    List<Drama> getAllDramas();

    Drama getDramaById(Long id);

    Drama updateDrama(Long id, Drama drama);

    void deleteDrama(Long id);
}