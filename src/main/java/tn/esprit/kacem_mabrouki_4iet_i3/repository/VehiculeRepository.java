package tn.esprit.kacem_mabrouki_4iet_i3.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.kacem_mabrouki_4iet_i3.domain.Vehicule;

public interface VehiculeRepository extends JpaRepository<Vehicule, Long> {
    boolean existsByImmatriculation(String immatriculation);
}