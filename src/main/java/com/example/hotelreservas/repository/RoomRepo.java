package com.example.hotelreservas.repository;

import com.example.hotelreservas.model.Room;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoomRepo extends JpaRepository<Room, Long> {
}
