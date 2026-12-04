package tn.esprit.kacem_mabrouki_4iet_i3.service;

import tn.esprit.kacem_mabrouki_4iet_i3.domain.Agence;
import tn.esprit.kacem_mabrouki_4iet_i3.web.dto.AgenceDTO;
import java.util.List;

public interface AgenceService {
    List<Agence> findAll();
    Agence findById(Long id);
    Agence save(AgenceDTO dto);
    Agence update(Long id, AgenceDTO dto);
    void deleteById(Long id);
}