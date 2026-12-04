package tn.esprit.kacem_mabrouki_4iet_i3.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.kacem_mabrouki_4iet_i3.domain.Contrat;
import tn.esprit.kacem_mabrouki_4iet_i3.domain.Reservation;
import tn.esprit.kacem_mabrouki_4iet_i3.repository.ContratRepository;
import tn.esprit.kacem_mabrouki_4iet_i3.repository.ReservationRepository;
import tn.esprit.kacem_mabrouki_4iet_i3.service.ContratService;
import tn.esprit.kacem_mabrouki_4iet_i3.web.dto.ContratDTO;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ContratServiceImpl implements ContratService {

    private final ContratRepository contratRepository;
    private final ReservationRepository reservationRepository;

    @Override
    public List<Contrat> findAll() {
        return contratRepository.findAll();
    }

    @Override
    public Contrat findById(Long id) {
        return contratRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Contrat not found with id: " + id));
    }

    @Override
    public Contrat save(ContratDTO dto) {
        Reservation reservation = reservationRepository.findById(dto.getReservationId())
                .orElseThrow(() -> new RuntimeException("Reservation not found with id: " + dto.getReservationId()));

        if (reservation.getContrat() != null) {
            throw new RuntimeException("Reservation already has a contrat");
        }

        Contrat contrat = new Contrat();
        contrat.setDateSignature(dto.getDateSignature() != null ? dto.getDateSignature() : LocalDate.now());
        contrat.setMontantTotal(dto.getMontantTotal() != null ? dto.getMontantTotal() : BigDecimal.ZERO);
        contrat.setValide(dto.isValide());
        contrat.setReservation(reservation);

        return contratRepository.save(contrat);
    }

    @Override
    public Contrat update(Long id, ContratDTO dto) {
        Contrat contrat = findById(id);

        if (dto.getDateSignature() != null) contrat.setDateSignature(dto.getDateSignature());
        if (dto.getMontantTotal() != null) contrat.setMontantTotal(dto.getMontantTotal());
        contrat.setValide(dto.isValide());

        return contratRepository.save(contrat);
    }

    @Override
    public void deleteById(Long id) {
        if (!contratRepository.existsById(id)) {
            throw new RuntimeException("Contrat not found with id: " + id);
        }
        contratRepository.deleteById(id);
    }
}