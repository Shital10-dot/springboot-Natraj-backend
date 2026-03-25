
package Natraj.example.Natraj.DTO;

import lombok.Data;

@Data
public class SeatPreviewDTO {

    private String layoutName;
    private String rowName;
    private Integer startSeatNo;
    private Integer endSeatNo;
    private Boolean isGap;
    private Boolean isBigGap;
    private Boolean isTopGap;
    private Integer sequenceNo;

}