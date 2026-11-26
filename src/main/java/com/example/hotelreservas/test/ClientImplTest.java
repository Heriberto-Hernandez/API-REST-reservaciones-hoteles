package com.example.hotelreservas.test;

import com.example.hotelreservas.exceptions.NotFoundException;
import com.example.hotelreservas.model.Client;
import com.example.hotelreservas.repository.ClientRepo;
import com.example.hotelreservas.service.impl.ClientImpl;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@ExtendWith(MockitoExtension.class)
public class ClientImplTest {

    @Mock
    private ClientRepo clientRepo;

    @InjectMocks
    private ClientImpl client;

    @DisplayName("1. Test Save: Verificar que el cliente se guarde y retorne los datos")
    @Test
    public void TestSave(){
        Client clienteEsperado = new Client(1L,"Juan","Perez","juan@gmail.com","5678879787", LocalDate.now());
        Mockito.when(clientRepo.save(Mockito.any(Client.class))).thenReturn(clienteEsperado);

        final Client resultado = client.save(new Client(1L,"Juan","Perez","juan@gmail.com","5678879787", LocalDate.now()));

        Assertions.assertEquals(clienteEsperado, resultado);
        Assertions.assertNotNull(resultado);
    }

    @DisplayName("2. Test GetAll: Verificar que se obtenga la lista completa de clientes")
    @Test
    void testGetAll() {
        List<Client> listaSimulada = List.of(
                new Client(1L, "Juan", "Perez", "juan@gmail.com", "5678879787", LocalDate.now()),
                new Client(2L, "Maria", "Lopez", "maria@gmail.com", "5678879788", LocalDate.now())
        );

        Mockito.when(clientRepo.findAll()).thenReturn(listaSimulada);

        List<Client> resultado = client.getAll();

        Assertions.assertEquals(2, resultado.size());
        Assertions.assertFalse(resultado.isEmpty());
    }

    @DisplayName("3. Test FindById: Verificar la búsqueda de un cliente por su ID")
    @Test
    public void TestFindById(){
        Client clienteEsperado = new Client(1L,"Juan","Perez","juan@gmail.com","5678879787", LocalDate.now());
        Mockito.when(clientRepo.findById(1L)).thenReturn(Optional.of(clienteEsperado));

        Client resultado = client.findId(1L);

        Assertions.assertNotNull(resultado);
        Assertions.assertEquals(1L, resultado.getIdClient());
    }

    @DisplayName("4. Test Update: Verificar que el ID se asigne correctamente antes de actualizar")
    @Test
    public void TestUpdate(){
        Long id = 1L;
        Client clienteEnviado = new Client(null,"Juan","Perez","juan@gmail.com","5678879787", LocalDate.now());
        Client clienteActualizado = new Client(id,"Juan","Perez","juan@gmail.com","5678879787", LocalDate.now());

        Mockito.when(clientRepo.save(Mockito.any(Client.class))).thenReturn(clienteActualizado);

        // RECIBIMOS EL RESULTADO
        Client resultado = client.update(id, clienteEnviado);

        // ASSERTIONS FALTANTES
        Assertions.assertNotNull(resultado);
        Assertions.assertEquals(id, resultado.getIdClient());
    }

    @DisplayName("5. Test Delete: Verificar que se llame al repositorio para eliminar")
    @Test
    void testDelete() {
        Long idABorrar = 1L;

        client.delete(idABorrar);

        Mockito.verify(clientRepo, Mockito.times(1)).deleteById(idABorrar);
    }
    @Test
    @DisplayName("Test Delete Client: Debe lanzar NotFoundException cuando el ID no existe")
    public void deleteThrowsNotFoundExceptionTest() {
        // 1. ARRANGE: Preparamos el ID que va a fallar
        Long idInexistente = 99L;

        // Configuramos el Mock: Cuando busque este ID, que devuelva un Optional vacío
        Mockito.when(clientRepo.findById(idInexistente)).thenReturn(Optional.empty());

        // 2. ACT & ASSERT: Ejecutamos y verificamos la excepción al mismo tiempo
        // assertThrows captura la excepción y verifica que sea exactamente del tipo que esperas
        NotFoundException excepcionLanzada = Assertions.assertThrows(
                NotFoundException.class,
                () -> client.delete(idInexistente)
        );

        // Opcional (Punto extra de Ingeniería): Puedes verificar que el mensaje de error sea el correcto
        // Supongamos que tu excepción dice algo como "Client with ID 99 not found"
        Assertions.assertTrue(excepcionLanzada.getMessage().contains(idInexistente.toString()));

        // 3. VERIFY: Comportamiento crucial de seguridad
        // Verificamos que se buscó el cliente una vez
        Mockito.verify(clientRepo, Mockito.times(1)).findById(idInexistente);

        // ¡REGLA DE ORO!: Aseguramos que el método .delete() NUNCA se ejecutó
        Mockito.verify(clientRepo, Mockito.never()).delete(Mockito.any(Client.class));
    }
}