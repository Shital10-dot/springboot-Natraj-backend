package Natraj.example.Natraj.Repository;


import org.springframework.data.jpa.repository.JpaRepository;
import Natraj.example.Natraj.Entity.Theater;

public interface TheaterRepository extends JpaRepository<Theater, Long> {
}