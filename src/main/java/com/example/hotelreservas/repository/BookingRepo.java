package com.example.hotelreservas.repository;

import com.example.hotelreservas.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepo extends JpaRepository<Booking, Long> {
}
