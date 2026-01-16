package com.pm.hoteleraclea.entity;


import com.pm.hoteleraclea.Enum.Status;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Quote {


    @Id
    private String id;
    private String costumerName;
    private String costumerEmail;
    private String costumerPhone;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    private double totalPrice;
    private LocalDate   createAt;

    @Enumerated(EnumType.STRING)
    @Column(nullable=false)
    private Status status;





}
