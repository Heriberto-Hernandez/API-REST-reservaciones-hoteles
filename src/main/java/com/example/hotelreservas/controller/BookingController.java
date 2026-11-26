package com.example.hotelreservas.controller;

import com.example.hotelreservas.model.Booking;
import com.example.hotelreservas.service.BookingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/v1/bookings")
public class BookingController {
    private final BookingService service;
    @GetMapping
    public ResponseEntity<List<Booking>> getAll() {
        List<Booking> list = service.getAll();
        return ResponseEntity.ok(list);
    }
    @GetMapping("/{id}")
    public ResponseEntity<Booking> findId(@PathVariable("id") Long id) {
        Booking booking = service.findId(id);
        return ResponseEntity.ok(booking);
    }
    @PostMapping
    public ResponseEntity<Booking> save(@Valid @RequestBody Booking booking) {
        Booking newbooking = service.save(booking);
        return ResponseEntity.status(HttpStatus.CREATED).body(newbooking);
    }
    @PutMapping("/{id}")
    public ResponseEntity<Booking> update(@PathVariable("id") Long id, @Valid @RequestBody Booking booking) {
        Booking newbooking = service.update(id,booking);
        return ResponseEntity.status(HttpStatus.CREATED).body(newbooking);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
