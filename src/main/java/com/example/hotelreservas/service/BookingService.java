package com.example.hotelreservas.service;

import com.example.hotelreservas.model.Booking;

import java.util.List;

public interface BookingService {
    Booking save (Booking booking);
    List<Booking> getAll();
    Booking findId(Long id);
    Booking update (Long id, Booking booking);
    void delete (Long id);
}
