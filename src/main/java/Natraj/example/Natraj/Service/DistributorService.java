package Natraj.example.Natraj.Service;

import Natraj.example.Natraj.DTO.DistributorRequestDTO;
import Natraj.example.Natraj.Entity.Distributor;

import java.util.List;

public interface DistributorService {

    Object addDistributor(DistributorRequestDTO request);

    Object getAllDistributors();

    Object updateDistributor(Long id, DistributorRequestDTO request);

    List<Distributor> getDistributorsByTheater(Long theaterId);
}