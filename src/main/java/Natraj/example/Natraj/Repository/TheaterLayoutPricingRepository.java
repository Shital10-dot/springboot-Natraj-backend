package Natraj.example.Natraj.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import Natraj.example.Natraj.Entity.TheaterLayoutPricing;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;



public interface TheaterLayoutPricingRepository
        extends JpaRepository<TheaterLayoutPricing, Long>{

    List<TheaterLayoutPricing> findByTheaterId(Long theaterId);

    @Query("SELECT COALESCE(MAX(t.sequenceNo),0) FROM TheaterLayoutPricing t WHERE t.theaterId = :theaterId")
    Integer getMaxSequenceByTheater(@Param("theaterId") Long theaterId);
}