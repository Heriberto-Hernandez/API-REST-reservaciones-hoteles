package com.example.hotelreservas.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Builder
public class Room {
    @Id
    private Long idRoom;
    @Column(length = 50, nullable = false)
    private String number;
    @Column(length = 50, nullable = false)
    private String type;
    @Column(length = 50, nullable = false)
    private String description;
    @Column(length = 50, nullable = false)
    private int capacity;
    @Column(length = 50, nullable = false)
    private BigDecimal pricePerNight;
}
