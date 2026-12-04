package tn.esprit.kacem_mabrouki_4iet_i3.service;

import tn.esprit.kacem_mabrouki_4iet_i3.domain.Client;
import tn.esprit.kacem_mabrouki_4iet_i3.web.dto.ClientDTO;
import java.util.List;

public interface ClientService {
    List<Client> findAll();
    Client findById(Long id);
    Client save(ClientDTO dto);
    Client update(Long id, ClientDTO dto);
    void deleteById(Long id);
}