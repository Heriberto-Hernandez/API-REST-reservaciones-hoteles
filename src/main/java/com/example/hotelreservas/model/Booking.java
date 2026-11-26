package com.example.hotelreservas.model;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import jakarta.persistence.*;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.FutureOrPresent;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Builder
public class Booking {
    @Id
    private Long idReserva;
    @ManyToOne
    @JoinColumn(name="id_client", nullable = false)
    private Client client;
    @ManyToOne
    @JoinColumn(name="id_room", nullable = false)
    private Room room;
    @FutureOrPresent
    @Column(nullable = false)
    private LocalDate dateStart;
    @Future
    @Column(nullable = false)
    private LocalDate dateEnd;
    @Column(length = 50, nullable = false)
    private BigDecimal total;
    @Column(length = 50, nullable = false)
    private String state;
}
