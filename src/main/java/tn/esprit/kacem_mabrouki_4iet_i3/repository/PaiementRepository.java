package tn.esprit.kacem_mabrouki_4iet_i3.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.kacem_mabrouki_4iet_i3.domain.Paiement;

public interface PaiementRepository extends JpaRepository<Paiement, Long> {
}