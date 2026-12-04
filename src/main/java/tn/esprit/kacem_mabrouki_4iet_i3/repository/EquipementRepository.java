package tn.esprit.kacem_mabrouki_4iet_i3.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.kacem_mabrouki_4iet_i3.domain.Equipement;

public interface EquipementRepository extends JpaRepository<Equipement, Long> {
    boolean existsByLibelle(String libelle);
}