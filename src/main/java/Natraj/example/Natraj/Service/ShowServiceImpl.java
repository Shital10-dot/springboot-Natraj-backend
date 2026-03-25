package Natraj.example.Natraj.Service;

import Natraj.example.Natraj.DTO.ShowDTO;
import Natraj.example.Natraj.DTO.ShowLayoutDTO;
import Natraj.example.Natraj.DTO.ShowRequestDTO;
import Natraj.example.Natraj.Entity.*;
import Natraj.example.Natraj.Repository.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ShowServiceImpl implements ShowService {

    @Autowired
    private ShowLayoutPricingRepository showLayoutPricingRepository;

    @Autowired
    private TheaterLayoutPricingRepository theaterLayoutPricingRepository;

    @Autowired
    private TheaterRepository theaterRepository;

    @Autowired
    private DramaRepository dramaRepository;

    @Autowired
    private DistributorRepository distributorRepository;

    @Autowired
    private ShowRepository showRepository;

    @Autowired
    private SeatLayoutDetailRepository seatLayoutDetailRepository;

    @Autowired
    private ShowSeatBookingRepository showSeatBookingRepository;




    private void generateSeatsForShow(Long showId, Long layoutPricingId) {

        List<SeatLayoutDetail> seatList =
                seatLayoutDetailRepository.findByLayoutPricingId(layoutPricingId);

        for (SeatLayoutDetail s : seatList) {

            for (int i = s.getStartSeatNo(); i <= s.getEndSeatNo(); i++) {

                ShowSeatBooking seat = new ShowSeatBooking();

                seat.setShowId(showId);
                seat.setLayoutPricingId(layoutPricingId);
                seat.setRowName(s.getRowName());
                seat.setSeatNo(i);
                seat.setStatus("AVAILABLE");

                showSeatBookingRepository.save(seat);
            }
        }
    }



    // ================= DTO CONVERT =================
    private ShowDTO convertToDTO(Show show) {

        ShowDTO dto = new ShowDTO();

        dto.setId(show.getId());
        dto.setTheaterName(show.getTheater().getTheaterName());
        dto.setDramaName(show.getDrama().getDramaName());
        dto.setDistributorName(show.getDistributor().getName());

        dto.setShowDate(show.getShowDate());
        dto.setStartTime(show.getStartTime());
        dto.setEndTime(show.getEndTime());

        dto.setBookingStatus(show.getBookingStatus());
        dto.setTotalSeats(show.getTotalSeats());
        dto.setAvailableSeats(show.getAvailableSeats());
        dto.setIsActive(show.getIsActive());
        dto.setTheaterId(show.getTheater().getId()); // ⭐ ADD THIS

        // 🔥 GET SHOW LAYOUT
        List<ShowLayoutPricing> layoutList =
                showLayoutPricingRepository.findByShowId(show.getId());

        // 🔥 FALLBACK IF EMPTY
        if (layoutList.isEmpty()) {

            List<TheaterLayoutPricing> tlpList =
                    theaterLayoutPricingRepository.findByTheaterId(show.getTheater().getId());

            List<ShowLayoutDTO> defaultLayouts = tlpList.stream().map(tlp -> {

                ShowLayoutDTO ld = new ShowLayoutDTO();

                ld.setTheaterLayoutPricingId(tlp.getId());
                ld.setLayoutName(tlp.getLayoutName());
                ld.setPrice(tlp.getPrice());
                ld.setTaxAmount(tlp.getTaxAmount());
                ld.setTotalPrice(tlp.getTotalPrice());

                return ld;

            }).toList();

            dto.setLayouts(defaultLayouts);
            return dto;
        }

        // 🔥 NORMAL FLOW
        List<ShowLayoutDTO> layouts = layoutList.stream().map(l -> {

            ShowLayoutDTO ld = new ShowLayoutDTO();

            ld.setTheaterLayoutPricingId(
                    l.getTheaterLayoutPricing().getId()
            );

            ld.setLayoutName(
                    l.getTheaterLayoutPricing().getLayoutName()
            );

            ld.setPrice(l.getPrice());
            ld.setTaxAmount(l.getTaxAmount());
            ld.setTotalPrice(l.getTotalPrice());

            return ld;

        }).toList();

        dto.setLayouts(layouts);

        return dto;
    }

    // ================= ADD SHOW =================
    @Override
    public ShowDTO addShow(ShowRequestDTO dto) {

        Show show = new Show();

        show.setTheater(theaterRepository.findById(dto.getTheaterId()).get());
        show.setDrama(dramaRepository.findById(dto.getDramaId()).get());
        show.setDistributor(distributorRepository.findById(dto.getDistributorId()).get());

        show.setShowDate(dto.getShowDate());
        show.setStartTime(dto.getStartTime());
        show.setEndTime(dto.getEndTime());
        show.setBookingStatus(dto.getBookingStatus());

        show.setTotalSeats(dto.getTotalSeats());
        show.setAvailableSeats(dto.getAvailableSeats());
        show.setIsActive(dto.getIsActive());

        Show savedShow = showRepository.save(show);

        // 🔥 AUTO COPY FROM THEATER
        List<TheaterLayoutPricing> theaterLayouts =
                theaterLayoutPricingRepository.findByTheaterId(dto.getTheaterId());

        for (TheaterLayoutPricing tlp : theaterLayouts) {

            ShowLayoutPricing slp = new ShowLayoutPricing();

            slp.setShow(savedShow);
            slp.setTheaterLayoutPricing(tlp);

            slp.setPrice(tlp.getPrice());
            slp.setTaxAmount(tlp.getTaxAmount());
            slp.setTotalPrice(tlp.getTotalPrice());

            showLayoutPricingRepository.save(slp);

            // 🔥🔥 ADD THIS LINE HERE (VERY IMPORTANT)
            generateSeatsForShow(savedShow.getId(), tlp.getId());
        }

        return convertToDTO(savedShow);
    }

    // ================= UPDATE SHOW =================
    @Override
    public ShowDTO updateShow(Long id, ShowRequestDTO dto) {

        Show existing = showRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Show not found"));

        existing.setTheater(theaterRepository.findById(dto.getTheaterId()).get());
        existing.setDrama(dramaRepository.findById(dto.getDramaId()).get());
        existing.setDistributor(distributorRepository.findById(dto.getDistributorId()).get());

        existing.setShowDate(dto.getShowDate());
        existing.setStartTime(dto.getStartTime());
        existing.setEndTime(dto.getEndTime());
        existing.setBookingStatus(dto.getBookingStatus());

        existing.setTotalSeats(dto.getTotalSeats());
        existing.setAvailableSeats(dto.getAvailableSeats());
        existing.setIsActive(dto.getIsActive());

        Show updatedShow = showRepository.save(existing);

        // 🔥 DELETE OLD
        showLayoutPricingRepository.deleteByShowId(id);

        // 🔥 DELETE OLD SEATS
        showSeatBookingRepository.deleteByShowId(id);

        // 🔥 SAVE UPDATED
        if (dto.getLayouts() != null) {

            for (ShowLayoutDTO l : dto.getLayouts()) {

                if (l.getTheaterLayoutPricingId() == null) continue;

                TheaterLayoutPricing tlp = theaterLayoutPricingRepository
                        .findById(l.getTheaterLayoutPricingId())
                        .orElse(null);

                if (tlp == null) continue;

                ShowLayoutPricing slp = new ShowLayoutPricing();

                slp.setShow(updatedShow);
                slp.setTheaterLayoutPricing(tlp);

                slp.setPrice(l.getPrice());
                slp.setTaxAmount(tlp.getTaxAmount());
                slp.setTotalPrice(l.getPrice() + tlp.getTaxAmount());

                showLayoutPricingRepository.save(slp);

                // 🔥 GENERATE AGAIN
                generateSeatsForShow(updatedShow.getId(), tlp.getId());
            }
        }

        return convertToDTO(updatedShow);
    }

    // ================= GET =================
    @Override
    public ShowDTO getShowById(Long id) {
        return convertToDTO(showRepository.findById(id).get());
    }

    @Override
    public List<ShowDTO> getAllShows() {
        return showRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    @Override
    public void deleteShow(Long id) {
        showRepository.deleteById(id);
    }
}