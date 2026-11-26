package com.example.hotelreservas.test;

import com.example.hotelreservas.model.Client;
import com.example.hotelreservas.model.Room;
import com.example.hotelreservas.repository.RoomRepo;
import com.example.hotelreservas.service.RoomService;
import com.example.hotelreservas.service.impl.RoomImpl;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@ExtendWith(MockitoExtension.class)

public class RoomImplTest {
    @Mock
    private RoomRepo roomRepo;
    @InjectMocks
    private RoomImpl room;
    @Test
    public void saveTest(){
        Room roomEntregado=new Room(1L,"5","Individual","Habitacion con vista al mar",1, BigDecimal.valueOf(200.0));
        Mockito.when(roomRepo.save(Mockito.any(Room.class))).thenReturn(roomEntregado);
        final Room roomEsperado=room.save(new Room(1L,"5","Individual","Habitacion con vista al mar",1, BigDecimal.valueOf(200.0)));
        Assertions.assertEquals(roomEntregado,roomEsperado);
        Mockito.verify(roomRepo,Mockito.times(1)).save(Mockito.any(Room.class));
    }
    @Test
    public void findAllTest(){
        List<Room> listaRoom = List.of(
                new Room(1L,"5","Individual","Habitacion con vista al mar",1, BigDecimal.valueOf(200.0)),
                new Room(2L,"2","Individual","Habitacion con vista al mar",1, BigDecimal.valueOf(100.0))
        );
        Mockito.when(roomRepo.findAll()).thenReturn(listaRoom);
        List<Room> resultado= room.getAll();
        Assertions.assertEquals(listaRoom, resultado);
        Assertions.assertNotNull(resultado);
        Mockito.verify(roomRepo,Mockito.times(1)).findAll();
    }
    @Test
    public void findIdTest(){
        Room roomBuscado= new Room(1L,"5","Individual","Habitacion con vista al mar",1, BigDecimal.valueOf(200.0));
        Mockito.when(roomRepo.findById(1L)).thenReturn(Optional.of(roomBuscado));
        Room roomNuevo = room.findId(1L);
        Assertions.assertEquals(1L,roomBuscado.getIdRoom());
        Mockito.verify(roomRepo,Mockito.times(1)).findById(1L);
    }
    @Test
    public void updateTest(){
        Room roomEntregado= new Room(null,"5","Individual","Habitacion con vista al mar",1, BigDecimal.valueOf(200.0));
        Room roomDevuelto= new Room(1L,"5","Individual","Habitacion con vista al mar",1, BigDecimal.valueOf(200.0));
        Long id = 1L;
        Mockito.when(roomRepo.save(Mockito.any(Room.class))).thenReturn(roomDevuelto);
        Room resultado = room.update(id,roomEntregado);
        Assertions.assertEquals(roomEntregado,roomDevuelto);
        Mockito.verify(roomRepo,Mockito.times(1)).save(Mockito.any(Room.class));
    }
    @Test
    public void deleteTest() {
        Long idABorrar = 1L;
        Room roomExistente = new Room(); // Creamos un objeto cualquiera
        roomExistente.setIdRoom(idABorrar);

        // IMPORTANTE: Simulamos que al buscarlo, SÍ lo encuentra
        Mockito.when(roomRepo.findById(idABorrar)).thenReturn(Optional.of(roomExistente));

        // 2. ACT
        room.delete(idABorrar);

        // 3. VERIFY
        // Verificamos que primero lo buscó
        Mockito.verify(roomRepo, Mockito.times(1)).findById(idABorrar);
        // Verificamos que finalmente lo borró
        Mockito.verify(roomRepo, Mockito.times(1)).delete(Mockito.any(Room.class));
    }
}
