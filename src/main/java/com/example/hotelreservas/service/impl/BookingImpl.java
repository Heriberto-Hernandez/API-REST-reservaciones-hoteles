package com.example.hotelreservas.service.impl;

import com.example.hotelreservas.exceptions.NotFoundException;
import com.example.hotelreservas.model.Booking;
import com.example.hotelreservas.model.Room;
import com.example.hotelreservas.repository.BookingRepo;
import com.example.hotelreservas.service.BookingService;
import com.example.hotelreservas.service.RoomService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.awt.print.Book;
import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class BookingImpl implements BookingService {
    private final BookingRepo repo;
    private final RoomService roomService;

    @Override
    public Booking save(Booking booking) {
        Room room = roomService.findId(booking.getRoom().getIdRoom());
        long days = java.time.temporal.ChronoUnit.DAYS.between(
                booking.getDateStart(),
                booking.getDateEnd()
        );

        // 3. Validación de seguridad (Ingeniería básica: no días negativos)
        if (days <= 0) days = 1;

        // 4. Calculamos el total: Precio * Días
        // Usamos BigDecimal porque es dinero (regla de oro en Java)
        BigDecimal total = room.getPricePerNight().multiply(new BigDecimal(days));

        // 5. Seteamos el total antes de guardar
        booking.setTotal(total);
        return repo.save(booking);
    }

    @Override
    public List<Booking> getAll() {
        return repo.findAll();
    }
    @Cacheable(value = "rooms",key="#id")
    @Override
    public Booking findId(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new NotFoundException(id));
    }

    @Override
    public Booking update(Long id, Booking booking) {
        booking.setIdReserva(id);
        return repo.save(booking);
    }

    @Override
    public void delete(Long id) {
        Booking booking = repo.findById(id)
                .orElseThrow(() -> new NotFoundException(id));
        repo.delete(booking);
    }
}
