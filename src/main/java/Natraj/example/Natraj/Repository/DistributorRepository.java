package Natraj.example.Natraj.Repository;

import Natraj.example.Natraj.Entity.Distributor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DistributorRepository extends JpaRepository<Distributor, Long> {
}