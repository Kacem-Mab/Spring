package tn.esprit.kacem_mabrouki_4iet_i3.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.kacem_mabrouki_4iet_i3.domain.Client;
import tn.esprit.kacem_mabrouki_4iet_i3.repository.ClientRepository;
import tn.esprit.kacem_mabrouki_4iet_i3.service.ClientService;
import tn.esprit.kacem_mabrouki_4iet_i3.web.dto.ClientDTO;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ClientServiceImpl implements ClientService {

    private final ClientRepository clientRepository;

    @Override
    public List<Client> findAll() {
        return clientRepository.findAll();
    }

    @Override
    public Client findById(Long id) {
        return clientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Client not found with id: " + id));
    }

    @Override
    public Client save(ClientDTO dto) {
        if (clientRepository.existsByEmail(dto.getEmail())) {
            throw new RuntimeException("Client with email already exists: " + dto.getEmail());
        }
        if (clientRepository.existsByNumPermis(dto.getNumPermis())) {
            throw new RuntimeException("Client with numPermis already exists: " + dto.getNumPermis());
        }

        Client client = new Client();
        client.setNom(dto.getNom());
        client.setPrenom(dto.getPrenom());
        client.setEmail(dto.getEmail());
        client.setTelephone(dto.getTelephone());
        client.setNumPermis(dto.getNumPermis());
        client.setDateInscription(dto.getDateInscription() != null ? dto.getDateInscription() : LocalDate.now());
        return clientRepository.save(client);
    }

    @Override
    public Client update(Long id, ClientDTO dto) {
        Client client = findById(id);

        if (!client.getEmail().equals(dto.getEmail())
                && clientRepository.existsByEmail(dto.getEmail())) {
            throw new RuntimeException("Client with email already exists: " + dto.getEmail());
        }
        if (!client.getNumPermis().equals(dto.getNumPermis())
                && clientRepository.existsByNumPermis(dto.getNumPermis())) {
            throw new RuntimeException("Client with numPermis already exists: " + dto.getNumPermis());
        }

        client.setNom(dto.getNom());
        client.setPrenom(dto.getPrenom());
        client.setEmail(dto.getEmail());
        client.setTelephone(dto.getTelephone());
        client.setNumPermis(dto.getNumPermis());
        client.setDateInscription(dto.getDateInscription());
        return clientRepository.save(client);
    }

    @Override
    public void deleteById(Long id) {
        if (!clientRepository.existsById(id)) {
            throw new RuntimeException("Client not found with id: " + id);
        }
        clientRepository.deleteById(id);
    }
}