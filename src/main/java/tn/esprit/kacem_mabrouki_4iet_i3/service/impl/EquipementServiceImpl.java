package tn.esprit.kacem_mabrouki_4iet_i3.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.kacem_mabrouki_4iet_i3.domain.Equipement;
import tn.esprit.kacem_mabrouki_4iet_i3.repository.EquipementRepository;
import tn.esprit.kacem_mabrouki_4iet_i3.service.EquipementService;
import tn.esprit.kacem_mabrouki_4iet_i3.web.dto.EquipementDTO;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class EquipementServiceImpl implements EquipementService {

    private final EquipementRepository equipementRepository;

    @Override
    public List<Equipement> findAll() {
        return equipementRepository.findAll();
    }

    @Override
    public Equipement findById(Long id) {
        return equipementRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Equipement not found with id: " + id));
    }

    @Override
    public Equipement save(EquipementDTO dto) {
        if (equipementRepository.existsByLibelle(dto.getLibelle())) {
            throw new RuntimeException("Equipement with libelle already exists: " + dto.getLibelle());
        }

        Equipement equipement = new Equipement();
        equipement.setLibelle(dto.getLibelle());
        return equipementRepository.save(equipement);
    }

    @Override
    public Equipement update(Long id, EquipementDTO dto) {
        Equipement equipement = findById(id);

        if (!equipement.getLibelle().equals(dto.getLibelle())
                && equipementRepository.existsByLibelle(dto.getLibelle())) {
            throw new RuntimeException("Equipement with libelle already exists: " + dto.getLibelle());
        }

        equipement.setLibelle(dto.getLibelle());
        return equipementRepository.save(equipement);
    }

    @Override
    public void deleteById(Long id) {
        if (!equipementRepository.existsById(id)) {
            throw new RuntimeException("Equipement not found with id: " + id);
        }
        equipementRepository.deleteById(id);
    }
}