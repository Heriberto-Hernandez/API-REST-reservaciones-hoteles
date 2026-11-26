package com.example.hotelreservas.service.impl;

import com.example.hotelreservas.exceptions.NotFoundException;
import com.example.hotelreservas.model.Room;
import com.example.hotelreservas.repository.RoomRepo;
import com.example.hotelreservas.service.RoomService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
@Slf4j
public class RoomImpl implements RoomService {
    private final RoomRepo repo;
    @Override
    public Room save(Room room) {
        return repo.save(room);
    }

    @Override
    public List<Room> getAll() {
        return repo.findAll();
    }
    @Cacheable(value = "rooms",key="#id")
    @Override
    public Room findId(Long id) {

        return repo.findById(id)
                .orElseThrow(() -> new NotFoundException(id));
    }

    @Override
    public Room update(Long id, Room room) {
        room.setIdRoom(id);
        return repo.save(room);
    }

    @Override
    public void delete(Long id) {
        Room room = repo.findById(id)
                .orElseThrow(() -> new NotFoundException(id));
         repo.delete(room); }
}
