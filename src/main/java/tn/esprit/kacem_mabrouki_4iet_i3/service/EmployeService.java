package tn.esprit.kacem_mabrouki_4iet_i3.service;

import tn.esprit.kacem_mabrouki_4iet_i3.domain.Employe;
import tn.esprit.kacem_mabrouki_4iet_i3.web.dto.EmployeDTO;
import java.util.List;

public interface EmployeService {
    List<Employe> findAll();
    Employe findById(Long id);
    Employe save(EmployeDTO dto);
    Employe update(Long id, EmployeDTO dto);
    void deleteById(Long id);
}