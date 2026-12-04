package tn.esprit.kacem_mabrouki_4iet_i3.web.dto;

import tn.esprit.kacem_mabrouki_4iet_i3.domain.StatuReservation;
import java.time.LocalDate;

public class ReservationDTO {
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private StatuReservation statut;
    private Long vehiculeId;
    private Long clientId;

    public LocalDate getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(LocalDate dateDebut) {
        this.dateDebut = dateDebut;
    }

    public LocalDate getDateFin() {
        return dateFin;
    }

    public void setDateFin(LocalDate dateFin) {
        this.dateFin = dateFin;
    }

    public StatuReservation getStatut() {
        return statut;
    }

    public void setStatut(StatuReservation statut) {
        this.statut = statut;
    }

    public Long getVehiculeId() {
        return vehiculeId;
    }

    public void setVehiculeId(Long vehiculeId) {
        this.vehiculeId = vehiculeId;
    }

    public Long getClientId() {
        return clientId;
    }

    public void setClientId(Long clientId) {
        this.clientId = clientId;
    }
}