package tn.esprit.kacem_mabrouki_4iet_i3.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.kacem_mabrouki_4iet_i3.domain.Agence;
import tn.esprit.kacem_mabrouki_4iet_i3.domain.Equipement;
import tn.esprit.kacem_mabrouki_4iet_i3.domain.Vehicule;
import tn.esprit.kacem_mabrouki_4iet_i3.repository.AgenceRepository;
import tn.esprit.kacem_mabrouki_4iet_i3.repository.EquipementRepository;
import tn.esprit.kacem_mabrouki_4iet_i3.repository.VehiculeRepository;
import tn.esprit.kacem_mabrouki_4iet_i3.service.VehiculeService;
import tn.esprit.kacem_mabrouki_4iet_i3.web.dto.VehiculeDTO;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
@Transactional
public class VehiculeServiceImpl implements VehiculeService {

    private final VehiculeRepository vehiculeRepository;
    private final AgenceRepository agenceRepository;
    private final EquipementRepository equipementRepository;

    @Override
    public List<Vehicule> findAll() {
        return vehiculeRepository.findAll();
    }

    @Override
    public Vehicule findById(Long id) {
        return vehiculeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Vehicule not found with id: " + id));
    }

    @Override
    public Vehicule save(VehiculeDTO dto) {
        if (vehiculeRepository.existsByImmatriculation(dto.getImmatriculation())) {
            throw new RuntimeException("Immatriculation already exists: " + dto.getImmatriculation());
        }

        Vehicule vehicule = new Vehicule();
        vehicule.setImmatriculation(dto.getImmatriculation());
        vehicule.setMarque(dto.getMarque());
        vehicule.setModele(dto.getModele());
        vehicule.setCategorie(dto.getCategorie());
        vehicule.setStatut(dto.getStatut() != null ? dto.getStatut() : tn.esprit.kacem_mabrouki_4iet_i3.domain.StatuVehicule.DISPONIBLE);
        vehicule.setTarifJournalier(dto.getTarifJournalier() != null ? dto.getTarifJournalier() : BigDecimal.ZERO);

        if (dto.getAgenceId() != null) {
            Agence agence = agenceRepository.findById(dto.getAgenceId())
                    .orElseThrow(() -> new RuntimeException("Agence not found with id: " + dto.getAgenceId()));
            vehicule.setAgence(agence);
        }

        if (dto.getEquipementIds() != null && !dto.getEquipementIds().isEmpty()) {
            Set<Equipement> equipements = new HashSet<>();
            for (Long equipementId : dto.getEquipementIds()) {
                Equipement equipement = equipementRepository.findById(equipementId)
                        .orElseThrow(() -> new RuntimeException("Equipement not found with id: " + equipementId));
                equipements.add(equipement);
            }
            vehicule.setEquipements(equipements);
        }

        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule update(Long id, VehiculeDTO dto) {
        Vehicule vehicule = findById(id);

        if (!vehicule.getImmatriculation().equals(dto.getImmatriculation())
                && vehiculeRepository.existsByImmatriculation(dto.getImmatriculation())) {
            throw new RuntimeException("Immatriculation already exists: " + dto.getImmatriculation());
        }

        vehicule.setImmatriculation(dto.getImmatriculation());
        vehicule.setMarque(dto.getMarque());
        vehicule.setModele(dto.getModele());
        vehicule.setCategorie(dto.getCategorie());
        vehicule.setStatut(dto.getStatut());
        vehicule.setTarifJournalier(dto.getTarifJournalier());

        if (dto.getAgenceId() != null) {
            Agence agence = agenceRepository.findById(dto.getAgenceId())
                    .orElseThrow(() -> new RuntimeException("Agence not found with id: " + dto.getAgenceId()));
            vehicule.setAgence(agence);
        }

        if (dto.getEquipementIds() != null) {
            Set<Equipement> equipements = new HashSet<>();
            for (Long equipementId : dto.getEquipementIds()) {
                Equipement equipement = equipementRepository.findById(equipementId)
                        .orElseThrow(() -> new RuntimeException("Equipement not found with id: " + equipementId));
                equipements.add(equipement);
            }
            vehicule.setEquipements(equipements);
        }

        return vehiculeRepository.save(vehicule);
    }

    @Override
    public void deleteById(Long id) {
        if (!vehiculeRepository.existsById(id)) {
            throw new RuntimeException("Vehicule not found with id: " + id);
        }
        vehiculeRepository.deleteById(id);
    }
}