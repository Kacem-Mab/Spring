package tn.esprit.kacem_mabrouki_4iet_i3.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.kacem_mabrouki_4iet_i3.domain.Agence;
import tn.esprit.kacem_mabrouki_4iet_i3.domain.Employe;
import tn.esprit.kacem_mabrouki_4iet_i3.repository.AgenceRepository;
import tn.esprit.kacem_mabrouki_4iet_i3.repository.EmployeRepository;
import tn.esprit.kacem_mabrouki_4iet_i3.service.EmployeService;
import tn.esprit.kacem_mabrouki_4iet_i3.web.dto.EmployeDTO;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class EmployeServiceImpl implements EmployeService {

    private final EmployeRepository employeRepository;
    private final AgenceRepository agenceRepository;

    @Override
    public List<Employe> findAll() {
        return employeRepository.findAll();
    }

    @Override
    public Employe findById(Long id) {
        return employeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employe not found with id: " + id));
    }

    @Override
    public Employe save(EmployeDTO dto) {
        Employe employe = new Employe();
        employe.setNom(dto.getNom());
        employe.setPrenom(dto.getPrenom());
        employe.setRole(dto.getRole());

        if (dto.getAgenceId() != null) {
            Agence agence = agenceRepository.findById(dto.getAgenceId())
                    .orElseThrow(() -> new RuntimeException("Agence not found with id: " + dto.getAgenceId()));
            employe.setAgence(agence);
        }

        return employeRepository.save(employe);
    }

    @Override
    public Employe update(Long id, EmployeDTO dto) {
        Employe employe = findById(id);

        employe.setNom(dto.getNom());
        employe.setPrenom(dto.getPrenom());
        employe.setRole(dto.getRole());

        if (dto.getAgenceId() != null) {
            Agence agence = agenceRepository.findById(dto.getAgenceId())
                    .orElseThrow(() -> new RuntimeException("Agence not found with id: " + dto.getAgenceId()));
            employe.setAgence(agence);
        }

        return employeRepository.save(employe);
    }

    @Override
    public void deleteById(Long id) {
        if (!employeRepository.existsById(id)) {
            throw new RuntimeException("Employe not found with id: " + id);
        }
        employeRepository.deleteById(id);
    }
}