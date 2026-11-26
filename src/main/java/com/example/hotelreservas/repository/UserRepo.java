package com.example.hotelreservas.repository;

import com.example.hotelreservas.model.Client;
import com.example.hotelreservas.model.UserInfo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<UserInfo, Long> {
    UserInfo findByUsername(String username);
}
