package tn.esprit.kacem_mabrouki_4iet_i3.service;

import tn.esprit.kacem_mabrouki_4iet_i3.domain.Contrat;
import tn.esprit.kacem_mabrouki_4iet_i3.web.dto.ContratDTO;
import java.util.List;

public interface ContratService {
    List<Contrat> findAll();
    Contrat findById(Long id);
    Contrat save(ContratDTO dto);
    Contrat update(Long id, ContratDTO dto);
    void deleteById(Long id);
}