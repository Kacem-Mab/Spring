package tn.esprit.kacem_mabrouki_4iet_i3.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.kacem_mabrouki_4iet_i3.domain.Client;
import tn.esprit.kacem_mabrouki_4iet_i3.domain.Reservation;
import tn.esprit.kacem_mabrouki_4iet_i3.domain.StatuReservation;
import tn.esprit.kacem_mabrouki_4iet_i3.domain.StatuVehicule;
import tn.esprit.kacem_mabrouki_4iet_i3.domain.Vehicule;
import tn.esprit.kacem_mabrouki_4iet_i3.repository.ClientRepository;
import tn.esprit.kacem_mabrouki_4iet_i3.repository.ReservationRepository;
import tn.esprit.kacem_mabrouki_4iet_i3.repository.VehiculeRepository;
import tn.esprit.kacem_mabrouki_4iet_i3.service.ReservationService;
import tn.esprit.kacem_mabrouki_4iet_i3.web.dto.ReservationDTO;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ReservationServiceImpl implements ReservationService {

    private final ReservationRepository reservationRepository;
    private final VehiculeRepository vehiculeRepository;
    private final ClientRepository clientRepository;

    @Override
    public List<Reservation> findAll() {
        return reservationRepository.findAll();
    }

    @Override
    public Reservation findById(Long id) {
        return reservationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reservation not found with id: " + id));
    }

    @Override
    public Reservation save(ReservationDTO dto) {
        Vehicule vehicule = vehiculeRepository.findById(dto.getVehiculeId())
                .orElseThrow(() -> new RuntimeException("Vehicule not found with id: " + dto.getVehiculeId()));

        Client client = clientRepository.findById(dto.getClientId())
                .orElseThrow(() -> new RuntimeException("Client not found with id: " + dto.getClientId()));

        // Check if vehicle is available
        if (vehicule.getStatut() != StatuVehicule.DISPONIBLE) {
            throw new RuntimeException("Vehicule is not available for reservation");
        }

        // Check date overlap
        if (dto.getDateDebut().isAfter(dto.getDateFin())) {
            throw new RuntimeException("Date debut must be before date fin");
        }

        Reservation reservation = new Reservation();
        reservation.setDateDebut(dto.getDateDebut());
        reservation.setDateFin(dto.getDateFin());
        reservation.setStatut(dto.getStatut() != null ? dto.getStatut() : StatuReservation.EN_ATTENTE);
        reservation.setVehicule(vehicule);
        reservation.setClient(client);

        return reservationRepository.save(reservation);
    }

    @Override
    public Reservation update(Long id, ReservationDTO dto) {
        Reservation reservation = findById(id);

        if (dto.getVehiculeId() != null) {
            Vehicule vehicule = vehiculeRepository.findById(dto.getVehiculeId())
                    .orElseThrow(() -> new RuntimeException("Vehicule not found with id: " + dto.getVehiculeId()));
            reservation.setVehicule(vehicule);
        }

        if (dto.getClientId() != null) {
            Client client = clientRepository.findById(dto.getClientId())
                    .orElseThrow(() -> new RuntimeException("Client not found with id: " + dto.getClientId()));
            reservation.setClient(client);
        }

        if (dto.getDateDebut() != null) reservation.setDateDebut(dto.getDateDebut());
        if (dto.getDateFin() != null) reservation.setDateFin(dto.getDateFin());
        if (dto.getStatut() != null) reservation.setStatut(dto.getStatut());

        if (reservation.getDateDebut().isAfter(reservation.getDateFin())) {
            throw new RuntimeException("Date debut must be before date fin");
        }

        return reservationRepository.save(reservation);
    }

    @Override
    public void deleteById(Long id) {
        if (!reservationRepository.existsById(id)) {
            throw new RuntimeException("Reservation not found with id: " + id);
        }
        reservationRepository.deleteById(id);
    }
}