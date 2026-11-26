package com.example.hotelreservas.service;

import com.example.hotelreservas.model.Room;

import java.util.List;

public interface RoomService {
    Room save (Room room);
    List<Room> getAll();
    Room findId(Long id);
    Room update (Long id, Room room);
    void delete (Long id);
}
