package Natraj.example.Natraj.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import Natraj.example.Natraj.Entity.Show;

public interface ShowRepository extends JpaRepository<Show, Long> {

    // ✅ CORRECT QUERY
    @Query("SELECT s.theater.id FROM Show s WHERE s.id = :showId")
    Long findTheaterIdByShowId(@Param("showId") Long showId);
}