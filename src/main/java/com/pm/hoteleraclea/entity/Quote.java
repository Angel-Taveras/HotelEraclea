package com.pm.hoteleraclea.entity;


import com.pm.hoteleraclea.Enum.Status;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Quote {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = true)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "roomType_id", nullable = false)
    private RoomType roomType;

    @Column(name = "guest_name",nullable = true, length = 55)
    private String guestName;
    @Column(name = "guest_email" , nullable = true, length = 55)
    private String guestEmail;
    @Column(name = "guest_phone",nullable = true, length = 55)
    private String guestPhone;
    @Column(nullable = false)
    private LocalDate checkInDate;
    @Column(nullable = false)
    private LocalDate checkOutDate;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal fixedPrice;
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal appliedDiscount;
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal totalPrice;

    @Column(nullable = false, updatable = false)
    private LocalDate   createdAt;
    @Column(nullable = false)
    private LocalDate   expiredAt;

    @Enumerated(EnumType.STRING)
    @Column(nullable=false)
    private Status status;

  @PrePersist
protected void onCreate(){
    this.createdAt = LocalDate.now();

    if(this.expiredAt == null){
        this.expiredAt = LocalDate.now().plusDays(30);
    }

    if(this.status == null){
        this.status = Status.PENDING;
    }


}



}
