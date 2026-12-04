package tn.esprit.kacem_mabrouki_4iet_i3.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.kacem_mabrouki_4iet_i3.domain.Agence;
import tn.esprit.kacem_mabrouki_4iet_i3.repository.AgenceRepository;
import tn.esprit.kacem_mabrouki_4iet_i3.service.AgenceService;
import tn.esprit.kacem_mabrouki_4iet_i3.web.dto.AgenceDTO;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class AgenceServiceImpl implements AgenceService {

    private final AgenceRepository agenceRepository;

    @Override
    public List<Agence> findAll() {
        return agenceRepository.findAll();
    }

    @Override
    public Agence findById(Long id) {
        return agenceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Agence not found with id: " + id));
    }

    @Override
    public Agence save(AgenceDTO dto) {
        if (agenceRepository.existsByNom(dto.getNom())) {
            throw new RuntimeException("Agence with nom already exists: " + dto.getNom());
        }

        Agence agence = new Agence();
        agence.setNom(dto.getNom());
        agence.setVille(dto.getVille());
        agence.setAdresse(dto.getAdresse());
        agence.setTelephone(dto.getTelephone());
        return agenceRepository.save(agence);
    }

    @Override
    public Agence update(Long id, AgenceDTO dto) {
        Agence agence = findById(id);

        if (!agence.getNom().equals(dto.getNom())
                && agenceRepository.existsByNom(dto.getNom())) {
            throw new RuntimeException("Agence with nom already exists: " + dto.getNom());
        }

        agence.setNom(dto.getNom());
        agence.setVille(dto.getVille());
        agence.setAdresse(dto.getAdresse());
        agence.setTelephone(dto.getTelephone());
        return agenceRepository.save(agence);
    }

    @Override
    public void deleteById(Long id) {
        if (!agenceRepository.existsById(id)) {
            throw new RuntimeException("Agence not found with id: " + id);
        }
        agenceRepository.deleteById(id);
    }
}