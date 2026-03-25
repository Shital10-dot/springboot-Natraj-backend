package Natraj.example.Natraj.Service;

import Natraj.example.Natraj.DTO.DistributorRequestDTO;
import Natraj.example.Natraj.Entity.Distributor;
import Natraj.example.Natraj.Entity.Theater;
import Natraj.example.Natraj.Repository.DistributorRepository;
import Natraj.example.Natraj.Repository.TheaterRepository;

import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class DistributorServiceImpl implements DistributorService {

    private final DistributorRepository distributorRepository;
    private final TheaterRepository theaterRepository;

    public DistributorServiceImpl(
            DistributorRepository distributorRepository,
            TheaterRepository theaterRepository
    ) {
        this.distributorRepository = distributorRepository;
        this.theaterRepository = theaterRepository;
    }

    @Override
    public Object addDistributor(DistributorRequestDTO request) {

        Distributor distributor = new Distributor();

        distributor.setName(request.getName());
        distributor.setEmail(request.getEmail());
        distributor.setMobileNo(request.getMobileNo());
        distributor.setPassword(request.getPassword());
        distributor.setAddress(request.getAddress());
        distributor.setStatus(request.getStatus());

        List<Theater> theaters =
                theaterRepository.findAllById(request.getTheaterIds());

        distributor.setTheaters(theaters);

        distributorRepository.save(distributor);

        return Map.of(
                "message", "Distributor added successfully",
                "data", distributor,
                "status", "SUCCESS"
        );
    }

    @Override
    public Object getAllDistributors() {

        List<Distributor> list = distributorRepository.findAll();

        List<Map<String, Object>> response = new ArrayList<>();

        for (Distributor d : list) {

            List<String> theaterNames =
                    d.getTheaters()
                            .stream()
                            .map(Theater::getTheaterName)
                            .toList();

            List<Long> theaterIds =
                    d.getTheaters()
                            .stream()
                            .map(Theater::getId)
                            .toList();

            Map<String, Object> map = new HashMap<>();

            map.put("id", d.getId());
            map.put("name", d.getName());
            map.put("email", d.getEmail());
            map.put("mobileNo", d.getMobileNo());
            map.put("password", d.getPassword());
            map.put("address", d.getAddress());
            map.put("status", d.getStatus());
            map.put("theaters", theaterNames);
            map.put("theaterIds", theaterIds);

            response.add(map);
        }

        return Map.of(
                "message", "Distributors fetched successfully",
                "data", response,
                "status", "SUCCESS"
        );
    }

    @Override
    public Object updateDistributor(Long id, DistributorRequestDTO request) {

        Distributor distributor =
                distributorRepository.findById(id).orElseThrow();

        distributor.setName(request.getName());
        distributor.setEmail(request.getEmail());
        distributor.setMobileNo(request.getMobileNo());
        distributor.setPassword(request.getPassword());
        distributor.setAddress(request.getAddress());
        distributor.setStatus(request.getStatus());

        List<Theater> theaters =
                theaterRepository.findAllById(request.getTheaterIds());

        distributor.setTheaters(theaters);

        distributorRepository.save(distributor);

        return Map.of(
                "message", "Distributor updated successfully",
                "data", distributor,
                "status", "SUCCESS"
        );
    }

    @Override
    public List<Distributor> getDistributorsByTheater(Long theaterId) {

        List<Distributor> allDistributors = distributorRepository.findAll();

        List<Distributor> result = new ArrayList<>();

        for (Distributor distributor : allDistributors) {

            boolean exists = distributor.getTheaters()
                    .stream()
                    .anyMatch(t -> t.getId().equals(theaterId));

            if (exists) {
                result.add(distributor);
            }
        }

        return result;
    }
}

