package Natraj.example.Natraj.Service;

import Natraj.example.Natraj.DTO.*;
import Natraj.example.Natraj.Entity.SeatLayoutDetail;
import Natraj.example.Natraj.Entity.ShowSeatBooking;
import Natraj.example.Natraj.Repository.SeatLayoutDetailRepository;
import Natraj.example.Natraj.Repository.ShowRepository;
import Natraj.example.Natraj.Repository.ShowSeatBookingRepository;
import Natraj.example.Natraj.Repository.TheaterLayoutPricingRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class ShowSeatServiceImpl implements ShowSeatService {

    @Autowired
    private ShowSeatBookingRepository repository;

    @Autowired
    private ShowRepository showRepository;

    @Autowired
    private SeatLayoutDetailRepository layoutRepository;

    @Autowired
    private TheaterLayoutPricingRepository pricingRepository;

    // ✅ MAIN API
    @Override
    public ShowSeatResponse getShowSeats(Long showId) {

        List<ShowSeatBooking> list = repository.findByShowId(showId);

        // ✅ AUTO GENERATE IF EMPTY
        if (list == null || list.isEmpty()) {

            // 🔥 GET theaterId FROM SHOW TABLE
            Long theaterId = showRepository.findTheaterIdByShowId(showId);

            if (theaterId != null) {
                generateSeats(showId, theaterId);
                list = repository.findByShowId(showId); // reload
            }
        }

        // ✅ STILL EMPTY → RETURN SAFE RESPONSE
        if (list == null || list.isEmpty()) {

            ShowSeatResponse response = new ShowSeatResponse();

            SeatCountDTO count = new SeatCountDTO();
            count.setBooked(0);
            count.setAvailable(0);
            count.setNotAvailable(0);
            count.setCart(0);

            response.setCounts(count);
            response.setData(new ArrayList<>());

            return response;
        }

        // ✅ FETCH LAYOUT NAMES
        Map<Long, String> layoutMap = pricingRepository.findAll()
                .stream()
                .collect(Collectors.toMap(
                        p -> p.getId(),
                        p -> p.getLayoutName() != null ? p.getLayoutName() : "Unknown"
                ));

        List<ShowSeatDTO> dtoList = new ArrayList<>();

        long booked = 0, available = 0, notAvailable = 0, cart = 0;

        for (ShowSeatBooking s : list) {

            ShowSeatDTO dto = new ShowSeatDTO();

            dto.setLayoutName(layoutMap.getOrDefault(s.getLayoutPricingId(), "Unknown"));
            dto.setRowName(s.getRowName());
            dto.setSeatNo(s.getRowName() + s.getSeatNo());
            dto.setStatus(s.getStatus());

            dtoList.add(dto);

            if (s.getStatus() != null) {
                switch (s.getStatus()) {
                    case "BOOKED" -> booked++;
                    case "AVAILABLE" -> available++;
                    case "BLOCKED" -> notAvailable++;
                    case "CART" -> cart++;
                }
            }
        }

        SeatCountDTO count = new SeatCountDTO();
        count.setBooked(booked);
        count.setAvailable(available);
        count.setNotAvailable(notAvailable);
        count.setCart(cart);

        ShowSeatResponse response = new ShowSeatResponse();
        response.setCounts(count);
        response.setData(dtoList);

        return response;
    }

    // ✅ AUTO SEAT GENERATION
    @Override
    public void generateSeats(Long showId, Long theaterId) {

        List<SeatLayoutDetail> layoutList = layoutRepository.findByTheaterId(theaterId);

        List<ShowSeatBooking> seats = new ArrayList<>();

        for (SeatLayoutDetail l : layoutList) {

            for (int i = l.getStartSeatNo(); i <= l.getEndSeatNo(); i++) {

                ShowSeatBooking s = new ShowSeatBooking();

                s.setShowId(showId);
                s.setLayoutPricingId(l.getLayoutPricingId());
                s.setRowName(l.getRowName());
                s.setSeatNo(i);
                s.setStatus("AVAILABLE");

                seats.add(s);
            }
        }

        repository.saveAll(seats);
    }
}