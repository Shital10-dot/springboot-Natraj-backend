package Natraj.example.Natraj.Repository;

import Natraj.example.Natraj.Entity.ShowLayoutPricing;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ShowLayoutPricingRepository extends JpaRepository<ShowLayoutPricing, Long> {

    // 🔥 custom delete for update
    void deleteByShowId(Long showId);

    @Query("SELECT s FROM ShowLayoutPricing s WHERE s.show.id = :showId")
    List<ShowLayoutPricing> findByShowId(Long showId);



}