package Natraj.example.Natraj.Repository;

import Natraj.example.Natraj.Entity.Drama;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface DramaRepository extends JpaRepository<Drama, Long> {

    @Query("SELECT COALESCE(MAX(d.sequenceNo),0) FROM Drama d")
    Integer getMaxSequence();
}