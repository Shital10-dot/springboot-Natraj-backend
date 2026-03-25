package Natraj.example.Natraj.Service;

import java.util.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import Natraj.example.Natraj.DTO.*;
import Natraj.example.Natraj.Entity.*;
import Natraj.example.Natraj.Repository.*;

@Service
public class BookingService {

    @Autowired
    private SeatLayoutDetailRepository layoutRepo;

    @Autowired
    private ShowSeatBookingRepository bookingRepo;

    public List<SeatSegmentDTO> getShowSeats(Long showId, Long theaterId) {

        List<SeatLayoutDetail> layouts =
                layoutRepo.findByTheaterIdOrderBySequenceNo(theaterId);

        List<ShowSeatBooking> bookings =
                bookingRepo.findByShowId(showId);

        // 🔥 Map for fast lookup
        Map<String, String> bookingMap = new HashMap<>();

        for (ShowSeatBooking b : bookings) {
            String key = b.getRowName() + "_" + b.getSeatNo();
            bookingMap.put(key, b.getStatus());
        }

        List<SeatSegmentDTO> response = new ArrayList<>();

        for (SeatLayoutDetail layout : layouts) {

            SeatSegmentDTO dto = new SeatSegmentDTO();

            dto.setRowName(layout.getRowName());
            dto.setSequenceNo(layout.getSequenceNo());
            dto.setStartSeatNo(layout.getStartSeatNo());
            dto.setEndSeatNo(layout.getEndSeatNo());
            dto.setIsGap(layout.getIsGap());
            dto.setIsBigGap(layout.getIsBigGap());
            dto.setIsTopGap(layout.getIsTopGap());

            // 👉 TODO (optional if you have layout table)
            dto.setLayoutName("Layout");

            List<SeatDTO> seatList = new ArrayList<>();

            for (int i = layout.getStartSeatNo(); i <= layout.getEndSeatNo(); i++) {

                String key = layout.getRowName() + "_" + i;

                String status = bookingMap.getOrDefault(key, "AVAILABLE");

                seatList.add(new SeatDTO(i, status));
            }

            dto.setSeats(seatList);

            response.add(dto);
        }

        return response;
    }
}