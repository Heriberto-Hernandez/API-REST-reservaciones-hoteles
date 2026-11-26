package com.example.hotelreservas.service.impl;

import com.example.hotelreservas.exceptions.NotFoundException;
import com.example.hotelreservas.model.Client;
import com.example.hotelreservas.repository.ClientRepo;
import com.example.hotelreservas.service.ClientService;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class ClientImpl implements ClientService {
    private final ClientRepo repo;
    @Override
    public Client save(Client client) {
        return repo.save(client);
    }

    @Override
    public List<Client> getAll() {
        return repo.findAll();
    }
    @Cacheable(value = "clients", key = "#id")
    @Override
    public Client findId(Long id) {
        log.info("Finding Product with id {}",id);
        return repo.findById(id)
                .orElseThrow(() -> new NotFoundException(id));
    }

    @Override
    public Client update(Long id, Client client) {
        client.setIdClient(id);
        return repo.save(client);
    }

    @Override
    public void delete(Long id) {
        Client client = repo.findById(id)
                .orElseThrow(() -> new NotFoundException(id));
        repo.delete(client);
    }
}
