package com.example.hotelreservas.test;

import com.example.hotelreservas.model.Booking;
import com.example.hotelreservas.model.Client;
import com.example.hotelreservas.model.Room;
import com.example.hotelreservas.repository.BookingRepo;
import com.example.hotelreservas.service.RoomService;
import com.example.hotelreservas.service.impl.BookingImpl;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
@ExtendWith(MockitoExtension.class)
public class BookingImplTest {
    @Mock
    private BookingRepo bookingRepo;

    @Mock
    private RoomService roomService;

    @InjectMocks
    private BookingImpl booking;

    private Client juan;
    private Room habitacion101;

    @Test
    @DisplayName("Test Save Booking: Debe calcular el total correctamente y guardar")
    public void saveTest() {
        // 1. ARRANGE: Preparamos los datos
        Long roomId = 101L;

        // Simulamos la habitación que el servicio buscará
        Room roomSimulada = new Room();
        roomSimulada.setIdRoom(roomId);
        roomSimulada.setPricePerNight(BigDecimal.valueOf(500.00)); // $500 por noche

        // Simulamos el cliente (solo para que el objeto Booking no esté vacío)
        Client clientSimulado = new Client();
        clientSimulado.setIdClient(1L);

        // Creamos la reserva para el test (3 días: del 10 al 13)
        Booking bookingEnviado = new Booking();
        bookingEnviado.setIdReserva(1L);
        bookingEnviado.setClient(clientSimulado);
        bookingEnviado.setRoom(roomSimulada);
        bookingEnviado.setDateStart(LocalDate.of(2026, 5, 10));
        bookingEnviado.setDateEnd(LocalDate.of(2026, 5, 13));
        bookingEnviado.setState("disponible");
        // CONFIGURAMOS LOS MOCKS
        // Cuando el código llame a roomService.findId, regresamos nuestra habitación de $500
        Mockito.when(roomService.findId(roomId)).thenReturn(roomSimulada);

        // Cuando guarde, que regrese el mismo objeto
        Mockito.when(bookingRepo.save(Mockito.any(Booking.class))).thenAnswer(i -> i.getArguments()[0]);

        // 2. ACT: Ejecutamos
        Booking resultado = booking.save(bookingEnviado);

        // 3. ASSERT: La prueba de fuego (Matemáticas)
        // 3 días * 500 = 1500
        Assertions.assertNotNull(resultado);
        Assertions.assertEquals(BigDecimal.valueOf(1500.00), resultado.getTotal());

        // 4. VERIFY: Comportamiento
        Mockito.verify(roomService, Mockito.times(1)).findId(roomId);
        Mockito.verify(bookingRepo, Mockito.times(1)).save(Mockito.any(Booking.class));
    }
}
