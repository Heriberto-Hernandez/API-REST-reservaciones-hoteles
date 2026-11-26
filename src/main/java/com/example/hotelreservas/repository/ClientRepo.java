package com.example.hotelreservas.repository;

import com.example.hotelreservas.model.Client;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepo extends JpaRepository<Client, Long> {
}
