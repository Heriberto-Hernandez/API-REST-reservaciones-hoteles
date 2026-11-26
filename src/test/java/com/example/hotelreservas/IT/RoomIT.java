package com.example.hotelreservas.IT;

import com.example.hotelreservas.model.Room;
import com.example.hotelreservas.repository.RoomRepo;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.test.web.servlet.MockMvc;

import java.awt.print.Book;
import java.math.BigDecimal;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.multipart;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.DEFINED_PORT)
@AutoConfigureMockMvc
public class RoomIT {
    @Autowired
    private RoomRepo repo;
    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private TestRestTemplate testRestTemplate;

    @BeforeEach
    void setUp() {
        repo.save(
                Room.builder()
                        .idRoom(1L)                             // ID único (Long)
                        .number("101")                          // Número de habitación (String)
                        .type("SUITE")                          // Tipo de habitación (String)
                        .description("Habitación de lujo con vista al mar") // Descripción (String)
                        .capacity(4)                            // Capacidad máxima de personas (int)
                        .pricePerNight(new BigDecimal("150.00")) // Precio por noche (BigDecimal)
                        .build()                                // 🔥 ¡No olvides el .build() al final!
        );
    }

    @AfterEach
    void tearDown() {
        repo.deleteById(1L);
    }
    @Test
    public void testFindById(){
        ResponseEntity<Room> response = testRestTemplate.getForEntity("http://localhost:8080/v1/rooms/1",Room.class);
        Assertions.assertEquals(HttpStatus.OK, response.getStatusCode());

// 2. Verifica que el cuerpo de la respuesta no sea nulo
        Assertions.assertNotNull(response.getBody());

// 3. Verifica que los datos del cliente devuelto sean los correctos
        Assertions.assertEquals("SUITE", response.getBody().getType());
    }
    @Test
    public void saveRoom() throws Exception {
        String jsonRoom = """
        {
            "idRoom": 2,
            "number": "102",
            "type": "DOBLE",
            "description": "Habitación estándar con dos camas matrimoniales",
            "capacity": 2,
            "pricePerNight": 85.50
        }
        """;
        mockMvc.perform(
                multipart(HttpMethod.POST,"http://localhost:8080/v1/rooms")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(jsonRoom)
        ).andExpect(status().isCreated());
    }
    @Test
    public void testFindAll(){
        ResponseEntity<Room[]> response= testRestTemplate.getForEntity("http://localhost:8080/v1/rooms", Room[].class);
        Assertions.assertEquals(1, response.getBody().length);
    }
    @Test
    public void deletedById(){
        ResponseEntity<Void> response = testRestTemplate.exchange(
                "http://localhost:8080/v1/rooms/1", // 1. ¿A qué URL le pegamos? (Con el ID al final)
                HttpMethod.DELETE,                    // 2. ¿Qué acción HTTP hacemos?
                null,                                 // 3. ¿Mandamos algún JSON en el cuerpo? (No, va null)
                Void.class                            // 4. ¿Qué tipo de cuerpo esperamos de vuelta? (Ninguno, Void.class)
        );
        Assertions.assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        Assertions.assertTrue(repo.findById(1L).isEmpty());
    }
    @Test
    public void updateRoom() throws Exception {
        // 1. Diseñamos el JSON con los datos nuevos (usamos el ID 1 de la habitación para modificarla)
        String jsonRoomModificado = """
    {
        "idRoom": 1,
        "number": "101",
        "type": "SUITE_PREMIUM",
        "description": "Habitación de súper lujo con jacuzzi y vista al mar",
        "capacity": 4,
        "pricePerNight": 250.00
    }
    """;

        // 2. Ejecutamos la petición PUT hacia el endpoint de rooms con el ID 1
        mockMvc.perform(put("/v1/rooms/1") // 👈 Ajusta la URL según tu @RequestMapping de Rooms
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(jsonRoomModificado))

                // 3. Validamos el estatus de respuesta (revisa si tu controlador da 200 o 201)
                // Si tu controlador devuelve HttpStatus.CREATED usa .isCreated(), si devuelve .ok() usa .isOk()
                .andExpect(status().isCreated())

                // 4. ¡La prueba de fuego! Verificamos que el JSON devuelto traiga los nuevos cambios
                .andExpect(jsonPath("$.type").value("SUITE_PREMIUM"))
                .andExpect(jsonPath("$.pricePerNight").value(250.00));
    }
}