package com.example.salessystem.service;

import com.example.salessystem.model.Client;
import com.example.salessystem.repository.ClientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClientService {

    private final ClientRepository clientRepository;

    @Autowired
    public ClientService(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    // 1- Fetch clients
    public List<Client> findAllClients() {
        return clientRepository.findAll();
    }

    // 2- Create new client
    public Client createClient(Client client) {
        return clientRepository.save(client);
    }

    // 3- Edit existing client
    public Optional<Client> updateClient(Long id, Client updatedDetails) {
        return clientRepository.findById(id).map(client -> {
            client.setName(updatedDetails.getName());
            client.setLastName(updatedDetails.getLastName());
            client.setMobile(updatedDetails.getMobile());
            return clientRepository.save(client);
        });
    }
}
