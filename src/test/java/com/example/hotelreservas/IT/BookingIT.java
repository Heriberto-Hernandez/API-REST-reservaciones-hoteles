package com.example.hotelreservas.IT;

import com.example.hotelreservas.repository.BookingRepo;
import com.example.hotelreservas.service.RoomService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.DEFINED_PORT)
@AutoConfigureMockMvc
public class BookingIT {
    @Autowired
    private TestRestTemplate restTemplate;
    @Autowired
    private BookingRepo repo;
    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private RoomService roomService;

    @BeforeEach
    void setUp() {
       repo.save();
    }

    @Test
    public void testFindById(){

    }
}
