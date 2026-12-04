package tn.esprit.kacem_mabrouki_4iet_i3.service;

import tn.esprit.kacem_mabrouki_4iet_i3.domain.Paiement;
import tn.esprit.kacem_mabrouki_4iet_i3.web.dto.PaiementDTO;
import java.util.List;

public interface PaiementService {
    List<Paiement> findAll();
    Paiement findById(Long id);
    Paiement save(PaiementDTO dto);
    Paiement update(Long id, PaiementDTO dto);
    void deleteById(Long id);
}