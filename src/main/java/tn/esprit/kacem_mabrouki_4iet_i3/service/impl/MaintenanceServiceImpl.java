package tn.esprit.kacem_mabrouki_4iet_i3.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.kacem_mabrouki_4iet_i3.domain.Maintenance;
import tn.esprit.kacem_mabrouki_4iet_i3.domain.Vehicule;
import tn.esprit.kacem_mabrouki_4iet_i3.repository.MaintenanceRepository;
import tn.esprit.kacem_mabrouki_4iet_i3.repository.VehiculeRepository;
import tn.esprit.kacem_mabrouki_4iet_i3.service.MaintenanceService;
import tn.esprit.kacem_mabrouki_4iet_i3.web.dto.MaintenanceDTO;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class MaintenanceServiceImpl implements MaintenanceService {

    private final MaintenanceRepository maintenanceRepository;
    private final VehiculeRepository vehiculeRepository;

    @Override
    public List<Maintenance> findAll() {
        return maintenanceRepository.findAll();
    }

    @Override
    public Maintenance findById(Long id) {
        return maintenanceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Maintenance not found with id: " + id));
    }

    @Override
    public Maintenance save(MaintenanceDTO dto) {
        Vehicule vehicule = vehiculeRepository.findById(dto.getVehiculeId())
                .orElseThrow(() -> new RuntimeException("Vehicule not found with id: " + dto.getVehiculeId()));

        Maintenance maintenance = new Maintenance();
        maintenance.setDateDebut(dto.getDateDebut() != null ? dto.getDateDebut() : LocalDate.now());
        maintenance.setDateFin(dto.getDateFin());
        maintenance.setDescription(dto.getDescription());
        maintenance.setVehicule(vehicule);

        return maintenanceRepository.save(maintenance);
    }

    @Override
    public Maintenance update(Long id, MaintenanceDTO dto) {
        Maintenance maintenance = findById(id);

        if (dto.getDateDebut() != null) maintenance.setDateDebut(dto.getDateDebut());
        if (dto.getDateFin() != null) maintenance.setDateFin(dto.getDateFin());
        if (dto.getDescription() != null) maintenance.setDescription(dto.getDescription());

        if (dto.getVehiculeId() != null) {
            Vehicule vehicule = vehiculeRepository.findById(dto.getVehiculeId())
                    .orElseThrow(() -> new RuntimeException("Vehicule not found with id: " + dto.getVehiculeId()));
            maintenance.setVehicule(vehicule);
        }

        return maintenanceRepository.save(maintenance);
    }

    @Override
    public void deleteById(Long id) {
        if (!maintenanceRepository.existsById(id)) {
            throw new RuntimeException("Maintenance not found with id: " + id);
        }
        maintenanceRepository.deleteById(id);
    }
}