package Natraj.example.Natraj.Entity;

import jakarta.persistence.*;

@Entity
@Table(name = "seat_layout_groups")  // ✅ CORRECT TABLE
public class LayoutGroup {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "group_name")  // ✅ CORRECT COLUMN
    private String layoutName;

    public Long getId() {
        return id;
    }

    public String getLayoutName() {
        return layoutName;
    }
}