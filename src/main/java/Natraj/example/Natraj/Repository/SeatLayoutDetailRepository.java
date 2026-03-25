package Natraj.example.Natraj.Repository;

import java.util.List;

import Natraj.example.Natraj.Entity.SeatLayoutDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface SeatLayoutDetailRepository extends JpaRepository<SeatLayoutDetail, Long> {

    List<SeatLayoutDetail> findByLayoutPricingId(Long layoutPricingId);

    List<SeatLayoutDetail> findByTheaterId(Long theaterId);

    boolean existsByLayoutPricingIdAndRowNameAndStartSeatNoAndEndSeatNo(
            Long layoutPricingId,
            String rowName,
            Integer startSeatNo,
            Integer endSeatNo
    );

    @Query("SELECT COALESCE(MAX(s.sequenceNo),0) FROM SeatLayoutDetail s WHERE s.layoutPricingId = :layoutPricingId")
    Integer getMaxSequence(Long layoutPricingId);

    // ✅ FIXED (LEFT JOIN SAFE)
    @Query(value = """
        SELECT 
            COALESCE(g.group_name, 'N/A') AS layoutName,
            s.row_name AS rowName,
            s.start_seat_no AS startSeatNo,
            s.end_seat_no AS endSeatNo,
            s.is_gap AS isGap,
            s.is_big_gap AS isBigGap,
            s.is_top_gap AS isTopGap,
            s.sequence_no AS sequenceNo
        FROM seat_layout_details s
        JOIN theater_layout_pricing p 
            ON s.layout_pricing_id = p.id
        LEFT JOIN seat_layout_groups g 
            ON p.layout_group_id = g.id
        WHERE s.theater_id = :theaterId
        ORDER BY p.sequence_no, s.sequence_no
    """, nativeQuery = true)
    List<Object[]> getSeatPreviewByTheaterId(Long theaterId);

    List<SeatLayoutDetail> findByTheaterIdOrderBySequenceNo(Long theaterId);
}