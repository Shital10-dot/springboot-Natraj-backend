package Natraj.example.Natraj.Entity;

import jakarta.persistence.*;

@Entity
@Table(name = "seat_layout_groups")
public class SeatLayoutGroup {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "group_name", nullable = false)
    private String groupName;

    @Column(name = "short_code", nullable = false, unique = true)
    private String shortCode;

    @Column(name = "sequence_no")
    private Integer sequenceNo;

    @Column(name = "status")
    private Boolean status;

    // 🔥 Default Constructor
    public SeatLayoutGroup() {}

    // 🔥 Getters and Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getGroupName() {
        return groupName;
    }

    public void setGroupName(String groupName) {   // 🔥 MUST EXIST
        this.groupName = groupName;
    }

    public String getShortCode() {
        return shortCode;
    }

    public void setShortCode(String shortCode) {   // 🔥 MUST EXIST
        this.shortCode = shortCode;
    }

    public Integer getSequenceNo() {
        return sequenceNo;
    }

    public void setSequenceNo(Integer sequenceNo) {
        this.sequenceNo = sequenceNo;
    }

    public Boolean getStatus() {
        return status;
    }

    public void setStatus(Boolean status) {
        this.status = status;
    }
}