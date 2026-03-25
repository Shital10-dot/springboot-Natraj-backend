package Natraj.example.Natraj.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import Natraj.example.Natraj.Entity.City_Entity;
import org.springframework.data.jpa.repository.Query;


public interface CityRepository extends JpaRepository<City_Entity, Long> {

    @Query("SELECT COALESCE(MAX(c.sequenceNo), 0) FROM City_Entity c")
    Integer getMaxSequenceNo();

    boolean existsByCityName(String cityName);
}