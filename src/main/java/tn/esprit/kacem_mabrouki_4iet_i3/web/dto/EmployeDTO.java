package tn.esprit.kacem_mabrouki_4iet_i3.web.dto;

import tn.esprit.kacem_mabrouki_4iet_i3.domain.RoleEmploye;

public class EmployeDTO {
    private String nom;
    private String prenom;
    private RoleEmploye role;
    private Long agenceId;

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public RoleEmploye getRole() {
        return role;
    }

    public void setRole(RoleEmploye role) {
        this.role = role;
    }

    public Long getAgenceId() {
        return agenceId;
    }

    public void setAgenceId(Long agenceId) {
        this.agenceId = agenceId;
    }
}