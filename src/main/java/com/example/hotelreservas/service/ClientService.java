package com.example.hotelreservas.service;

import com.example.hotelreservas.model.Client;

import java.util.List;

public interface ClientService {
    Client save (Client client);
    List<Client> getAll();
    Client findId(Long id);
    Client update (Long id, Client client);
    void delete (Long id);
}
