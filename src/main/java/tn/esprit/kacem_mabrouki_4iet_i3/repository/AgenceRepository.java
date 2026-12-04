package tn.esprit.kacem_mabrouki_4iet_i3.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.kacem_mabrouki_4iet_i3.domain.Agence;

public interface AgenceRepository extends JpaRepository<Agence, Long> {
    boolean existsByNom(String nom);
}