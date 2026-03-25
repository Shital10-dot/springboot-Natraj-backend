package Natraj.example.Natraj.Repository;

import Natraj.example.Natraj.Entity.ShowSeatBooking;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ShowSeatBookingRepository extends JpaRepository<ShowSeatBooking, Long> {

    List<ShowSeatBooking> findByShowId(Long showId);

    void deleteByShowId(Long showId);
}