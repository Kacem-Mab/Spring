package tn.esprit.kacem_mabrouki_4iet_i3.service;

import tn.esprit.kacem_mabrouki_4iet_i3.domain.Reservation;
import tn.esprit.kacem_mabrouki_4iet_i3.web.dto.ReservationDTO;
import java.util.List;

public interface ReservationService {
    List<Reservation> findAll();
    Reservation findById(Long id);
    Reservation save(ReservationDTO dto);
    Reservation update(Long id, ReservationDTO dto);
    void deleteById(Long id);
}