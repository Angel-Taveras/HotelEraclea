package com.pm.hoteleraclea.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Discount {



    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100,unique = true)    private String code;
    private Double percentage;
    @Column(nullable = false)
    private boolean active;
    @Column(nullable = false)
    private LocalDate startDate;
    @Column(nullable = false)
    private LocalDate endDate;



    public boolean isValid() {
        LocalDate now = LocalDate.now();

        return active
                && !now.isBefore(startDate)
                && !now.isAfter(endDate);
    }
}
