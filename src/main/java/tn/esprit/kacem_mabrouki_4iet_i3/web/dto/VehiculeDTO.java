package tn.esprit.kacem_mabrouki_4iet_i3.web.dto;

import tn.esprit.kacem_mabrouki_4iet_i3.domain.CategorieVehicule;
import tn.esprit.kacem_mabrouki_4iet_i3.domain.StatuVehicule;

import java.math.BigDecimal;
import java.util.Set;

public class VehiculeDTO {
    private String immatriculation;
    private String marque;
    private String modele;
    private CategorieVehicule categorie;
    private StatuVehicule statut;
    private BigDecimal tarifJournalier;
    private Long agenceId;
    private Set<Long> equipementIds;

    public String getImmatriculation() {
        return immatriculation;
    }

    public void setImmatriculation(String immatriculation) {
        this.immatriculation = immatriculation;
    }

    public String getMarque() {
        return marque;
    }

    public void setMarque(String marque) {
        this.marque = marque;
    }

    public String getModele() {
        return modele;
    }

    public void setModele(String modele) {
        this.modele = modele;
    }

    public CategorieVehicule getCategorie() {
        return categorie;
    }

    public void setCategorie(CategorieVehicule categorie) {
        this.categorie = categorie;
    }

    public StatuVehicule getStatut() {
        return statut;
    }

    public void setStatut(StatuVehicule statut) {
        this.statut = statut;
    }

    public BigDecimal getTarifJournalier() {
        return tarifJournalier;
    }

    public void setTarifJournalier(BigDecimal tarifJournalier) {
        this.tarifJournalier = tarifJournalier;
    }

    public Long getAgenceId() {
        return agenceId;
    }

    public void setAgenceId(Long agenceId) {
        this.agenceId = agenceId;
    }

    public Set<Long> getEquipementIds() {
        return equipementIds;
    }

    public void setEquipementIds(Set<Long> equipementIds) {
        this.equipementIds = equipementIds;
    }
}
