package com.example.hotelreservas.IT;

import com.example.hotelreservas.model.Client;
import com.example.hotelreservas.repository.ClientRepo;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.multipart;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

// 1. CAMBIA ESTE IMPORT ESPECÍFICO:
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.DEFINED_PORT)
@AutoConfigureMockMvc
public class ClientIT {
    @Autowired
    private TestRestTemplate restTemplate;
    @Autowired
    private ClientRepo repo;
    @Autowired
    private MockMvc mockMvc;

    @BeforeEach
    void setUp(){
            repo.save(
                    Client.builder().idClient(1L)
                            .name("Juan")
                            .lastname("Perez")
                            .email("juan@gmail.com")
                            .phone("55667723")
                            .registrationDate(LocalDate.now())
                            .build()
            );
            repo.save(
                    Client.builder().idClient(3L)
                            .name("Carlos")
                            .lastname("Perez")
                            .email("carlos@gmail.com")
                            .phone("6377886786")
                            .registrationDate(LocalDate.now())
                            .build()
            );
    }

    @AfterEach
    void tearDown() {
        repo.deleteById(1L);
    }

    @Test
    public void TestFindById(){
        ResponseEntity<Client> response = restTemplate.getForEntity("http://localhost:8080/v1/clients/1", Client.class);

        // 1. Verifica que el código de estado de la respuesta HTTP sea 200 OK
        Assertions.assertEquals(HttpStatus.OK, response.getStatusCode());

// 2. Verifica que el cuerpo de la respuesta no sea nulo
        Assertions.assertNotNull(response.getBody());

// 3. Verifica que los datos del cliente devuelto sean los correctos
        Assertions.assertEquals("Juan", response.getBody().getName());
        Assertions.assertEquals("Perez", response.getBody().getLastname());
        Assertions.assertEquals("juan@gmail.com", response.getBody().getEmail());
    }
    @Test
    public void saveClient() throws Exception {

        String jsonCliente = """
        {
            "idClient": 2,
            "name": "Maria",
            "lastname": "Lopez",
            "email": "maria@gmail.com",
            "phone": "5511223344",
            "registrationDate": "2026-06-09"
        }
        """;

         mockMvc.perform(
                multipart(HttpMethod.POST,"http://localhost:8080/v1/clients")
                        .contentType(MediaType.APPLICATION_JSON) // 👈 Le avisamos a Spring que va un JSON
                        .content(jsonCliente)
        ).andExpect(status().isCreated());
    }
    @Test
    public void testFindAll(){
        ResponseEntity<Client[]> newResponse = restTemplate.getForEntity("http://localhost:8080/v1/clients", Client[].class);
        Assertions.assertEquals(2, newResponse.getBody().length);
    }
    @Test
    public void deletedById(){
        ResponseEntity<Void> response = restTemplate.exchange(
                "http://localhost:8080/v1/clients/1", // 1. ¿A qué URL le pegamos? (Con el ID al final)
                HttpMethod.DELETE,                    // 2. ¿Qué acción HTTP hacemos?
                null,                                 // 3. ¿Mandamos algún JSON en el cuerpo? (No, va null)
                Void.class                            // 4. ¿Qué tipo de cuerpo esperamos de vuelta? (Ninguno, Void.class)
        );
        Assertions.assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        Assertions.assertTrue(repo.findById(1L).isEmpty());
    }
    @Test
    public void updateClient() throws Exception {
        // 1. Diseñamos el JSON con los datos nuevos (usamos el ID 1 de Juan para modificarlo)
        String jsonModificado = """
    {
        "idClient": 1,
        "name": "Juan Carlos",
        "lastname": "Perez",
        "email": "juan_nuevo@gmail.com",
        "phone": "55667723",
        "registrationDate": "2026-06-10"
    }
    """;

        // 2. Ejecutamos la petición PUT hacia el ID 1
        mockMvc.perform(put("/v1/clients/1") // 👈 Usamos put() y le pasamos el ID en la URL
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(jsonModificado))

                // 3. Validamos que el servidor responda 200 OK
                // 🔥 Cambia .isOk() por .isCreated()
                .andExpect(status().isCreated())

                // 4. ¡La prueba de fuego! Verificamos que el JSON devuelto traiga los cambios
                .andExpect(jsonPath("$.name").value("Juan Carlos"))
                .andExpect(jsonPath("$.email").value("juan_nuevo@gmail.com"));
    }
}
