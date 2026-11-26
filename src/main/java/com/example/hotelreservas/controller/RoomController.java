package com.example.hotelreservas.controller;

import com.example.hotelreservas.model.Room;
import com.example.hotelreservas.service.RoomService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/v1/rooms")
public class RoomController {
    private final RoomService service;
    @GetMapping
    public ResponseEntity<List<Room>> getAll() {
        List<Room> list = service.getAll();
        return ResponseEntity.ok(list);
    }
    @GetMapping("/{id}")
    public ResponseEntity<Room> findId(@PathVariable("id") Long id) {
        Room room = service.findId(id);
        return ResponseEntity.ok(room);
    }
    @PostMapping
    public ResponseEntity<Room> save(@Valid @RequestBody Room room) {
        Room newroom = service.save(room);
        return ResponseEntity.status(HttpStatus.CREATED).body(newroom);
    }
    @PutMapping("/{id}")
    public ResponseEntity<Room> update(@PathVariable("id") Long id, @Valid @RequestBody Room room) {
        Room newroom = service.update(id,room);
        return ResponseEntity.status(HttpStatus.CREATED).body(newroom);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
