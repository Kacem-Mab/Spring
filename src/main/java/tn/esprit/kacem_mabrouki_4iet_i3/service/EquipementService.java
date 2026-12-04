package tn.esprit.kacem_mabrouki_4iet_i3.service;

import tn.esprit.kacem_mabrouki_4iet_i3.domain.Equipement;
import tn.esprit.kacem_mabrouki_4iet_i3.web.dto.EquipementDTO;
import java.util.List;

public interface EquipementService {
    List<Equipement> findAll();
    Equipement findById(Long id);
    Equipement save(EquipementDTO dto);
    Equipement update(Long id, EquipementDTO dto);
    void deleteById(Long id);
}