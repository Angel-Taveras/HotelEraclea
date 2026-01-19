package com.pm.hoteleraclea.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class RoomType {



    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 50)
    private String name;
    @Column(nullable = false, columnDefinition = "TEXT")
    private String description;
    @Column(nullable = false)
    private BigDecimal basePrice;
    @Column(nullable = false)
    private boolean active;


    @OneToMany(mappedBy = "roomType", fetch = FetchType.LAZY)
    private List<Quote> quotes;

    @PrePersist
    protected void onCreate() {
        this.active = true;
    }

}
