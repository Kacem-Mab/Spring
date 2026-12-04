package tn.esprit.kacem_mabrouki_4iet_i3.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.kacem_mabrouki_4iet_i3.domain.Contrat;
import tn.esprit.kacem_mabrouki_4iet_i3.domain.Paiement;
import tn.esprit.kacem_mabrouki_4iet_i3.repository.ContratRepository;
import tn.esprit.kacem_mabrouki_4iet_i3.repository.PaiementRepository;
import tn.esprit.kacem_mabrouki_4iet_i3.service.PaiementService;
import tn.esprit.kacem_mabrouki_4iet_i3.web.dto.PaiementDTO;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class PaiementServiceImpl implements PaiementService {

    private final PaiementRepository paiementRepository;
    private final ContratRepository contratRepository;

    @Override
    public List<Paiement> findAll() {
        return paiementRepository.findAll();
    }

    @Override
    public Paiement findById(Long id) {
        return paiementRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Paiement not found with id: " + id));
    }

    @Override
    public Paiement save(PaiementDTO dto) {
        Contrat contrat = contratRepository.findById(dto.getContratId())
                .orElseThrow(() -> new RuntimeException("Contrat not found with id: " + dto.getContratId()));

        Paiement paiement = new Paiement();
        paiement.setMontant(dto.getMontant() != null ? dto.getMontant() : BigDecimal.ZERO);
        paiement.setDatePaiement(dto.getDatePaiement() != null ? dto.getDatePaiement() : LocalDate.now());
        paiement.setModePaiement(dto.getModePaiement());
        paiement.setContrat(contrat);

        return paiementRepository.save(paiement);
    }

    @Override
    public Paiement update(Long id, PaiementDTO dto) {
        Paiement paiement = findById(id);

        if (dto.getMontant() != null) paiement.setMontant(dto.getMontant());
        if (dto.getDatePaiement() != null) paiement.setDatePaiement(dto.getDatePaiement());
        if (dto.getModePaiement() != null) paiement.setModePaiement(dto.getModePaiement());

        if (dto.getContratId() != null) {
            Contrat contrat = contratRepository.findById(dto.getContratId())
                    .orElseThrow(() -> new RuntimeException("Contrat not found with id: " + dto.getContratId()));
            paiement.setContrat(contrat);
        }

        return paiementRepository.save(paiement);
    }

    @Override
    public void deleteById(Long id) {
        if (!paiementRepository.existsById(id)) {
            throw new RuntimeException("Paiement not found with id: " + id);
        }
        paiementRepository.deleteById(id);
    }
}