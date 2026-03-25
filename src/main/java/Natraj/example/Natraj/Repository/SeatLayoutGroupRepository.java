package Natraj.example.Natraj.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import Natraj.example.Natraj.Entity.SeatLayoutGroup;
import org.springframework.data.jpa.repository.Query;

public interface SeatLayoutGroupRepository
        extends JpaRepository<SeatLayoutGroup, Long> {

    @Query("SELECT COALESCE(MAX(s.sequenceNo), 0) FROM SeatLayoutGroup s")
    Integer getMaxSequenceNo();
    boolean existsByShortCode(String shortCode);
}