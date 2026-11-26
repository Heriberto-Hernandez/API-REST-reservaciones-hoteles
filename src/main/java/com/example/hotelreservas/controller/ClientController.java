package com.example.hotelreservas.controller;

import com.example.hotelreservas.model.Client;
import com.example.hotelreservas.service.ClientService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
// 🔥 AGREGA ESTOS TRES IMPORTS PARA REPARAR EL ERROR
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("v1/clients")
@Tag(name = "Client", description = "Client API operations")
public class ClientController {

    private final ClientService service;

    @Operation(summary = "Get all clients", description = "Retrieves a complete list of all registered clients in the hotel system.")
    @GetMapping
    public ResponseEntity<List<Client>> getAll() {
        List<Client> list = service.getAll();
        return ResponseEntity.ok(list);
    }

    @Operation(summary = "Get client by ID", description = "Retrieves the detailed information of a specific client using their unique identifier.")
    @GetMapping("/{id}")
    public ResponseEntity<Client> findId(@PathVariable("id") Long id) {
        Client client = service.findId(id);
        return ResponseEntity.ok(client);
    }

    @Operation(summary = "Create a new client", description = "Registers a new client in the system. Triggers validation rules on request body.")
    @PostMapping
    public ResponseEntity<Client> save(@Valid @RequestBody Client client) {
        Client newclient = service.save(client);
        return ResponseEntity.status(HttpStatus.CREATED).body(newclient);
    }

    @Operation(summary = "Update an existing client", description = "Updates the information of an existing client based on their ID and the provided request body.")
    @PutMapping("/{id}")
    public ResponseEntity<Client> update(@PathVariable("id") Long id, @Valid @RequestBody Client client) {
        Client newclient = service.update(id, client);
        return ResponseEntity.status(HttpStatus.CREATED).body(newclient);
    }

    @Operation(summary = "Delete a client", description = "Permanently removes a client from the system using their unique identifier.")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}