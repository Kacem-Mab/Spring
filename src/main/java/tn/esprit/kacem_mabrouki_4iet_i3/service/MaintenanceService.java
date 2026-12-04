package tn.esprit.kacem_mabrouki_4iet_i3.service;

import tn.esprit.kacem_mabrouki_4iet_i3.domain.Maintenance;
import tn.esprit.kacem_mabrouki_4iet_i3.web.dto.MaintenanceDTO;
import java.util.List;

public interface MaintenanceService {
    List<Maintenance> findAll();
    Maintenance findById(Long id);
    Maintenance save(MaintenanceDTO dto);
    Maintenance update(Long id, MaintenanceDTO dto);
    void deleteById(Long id);
}