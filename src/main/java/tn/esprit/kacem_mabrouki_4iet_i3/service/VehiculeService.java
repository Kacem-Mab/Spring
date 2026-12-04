package tn.esprit.kacem_mabrouki_4iet_i3.service;

import tn.esprit.kacem_mabrouki_4iet_i3.domain.Vehicule;
import tn.esprit.kacem_mabrouki_4iet_i3.web.dto.VehiculeDTO;
import java.util.List;

public interface VehiculeService {
    List<Vehicule> findAll();
    Vehicule findById(Long id);
    Vehicule save(VehiculeDTO dto);
    Vehicule update(Long id, VehiculeDTO dto);
    void deleteById(Long id);
}