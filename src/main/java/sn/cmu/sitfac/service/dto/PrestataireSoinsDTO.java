package sn.cmu.sitfac.service.dto;

import java.time.Instant;
import java.time.LocalDate;
import java.io.Serializable;
import sn.cmu.sitfac.domain.enumeration.Sexe;
import sn.cmu.sitfac.domain.enumeration.TypePiece;
import sn.cmu.sitfac.domain.enumeration.EtatPrestataireSoins;

import java.time.Instant;
import java.io.Serializable;
import sn.cmu.sitfac.domain.enumeration.EtatServices;

/**
 * A DTO for the {@link sn.cmu.sitfac.domain.PrestataireSoins} entity.
 */
public class PrestataireSoinsDTO implements Serializable {
    
    private Long id;

    private String nom;

    private String prenom;

    private Sexe sexe;

    private String adresse;

    private String telephone;

    private LocalDate dateNaissance;

    private String email;

    private TypePiece typePiece;

    private String piece;

    private EtatPrestataireSoins etat;

    private Instant dateCreation;

    private Long idUserInsert;

    private Instant dateLastUpdate;

    private Long idLastUserUpdate;

    private Long specialiteId;

    private String specialite;

    private Long structureId;
    
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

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

    public Sexe getSexe() {
        return sexe;
    }

    public void setSexe(Sexe sexe) {
        this.sexe = sexe;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public LocalDate getDateNaissance() {
        return dateNaissance;
    }

    public void setDateNaissance(LocalDate dateNaissance) {
        this.dateNaissance = dateNaissance;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public TypePiece getTypePiece() {
        return typePiece;
    }

    public void setTypePiece(TypePiece typePiece) {
        this.typePiece = typePiece;
    }

    public String getPiece() {
        return piece;
    }

    public void setPiece(String piece) {
        this.piece = piece;
    }

    public EtatPrestataireSoins getEtat() {
        return etat;
    }

    public void setEtat(EtatPrestataireSoins etat) {
        this.etat = etat;
    }

    public Instant getDateCreation() {
        return dateCreation;
    }

    public void setDateCreation(Instant dateCreation) {
        this.dateCreation = dateCreation;
    }

    public Long getIdUserInsert() {
        return idUserInsert;
    }

    public void setIdUserInsert(Long idUserInsert) {
        this.idUserInsert = idUserInsert;
    }

    public Instant getDateLastUpdate() {
        return dateLastUpdate;
    }

    public void setDateLastUpdate(Instant dateLastUpdate) {
        this.dateLastUpdate = dateLastUpdate;
    }

    public Long getIdLastUserUpdate() {
        return idLastUserUpdate;
    }

    public void setIdLastUserUpdate(Long idLastUserUpdate) {
        this.idLastUserUpdate = idLastUserUpdate;
    }

    public Long getSpecialiteId() {
        return specialiteId;
    }

    public void setSpecialiteId(Long specialiteId) {
        this.specialiteId = specialiteId;
    }

    public String getSpecialite() {
        return specialite;
    }

    public void setSpecialite(String specialite) {
        this.specialite = specialite;
    }

    public Long getStructureId() {
        return structureId;
    }

    public void setStructureId(Long structureId) {
        this.structureId = structureId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof PrestataireSoinsDTO)) {
            return false;
        }

        return id != null && id.equals(((PrestataireSoinsDTO) o).id);
    }

    @Override
    public int hashCode() {
        return 31;
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "PrestataireSoinsDTO{" +
            "id=" + getId() +
            ", nom='" + getNom() + "'" +
            ", prenom='" + getPrenom() + "'" +
            ", sexe='" + getSexe() + "'" +
            ", adresse='" + getAdresse() + "'" +
            ", telephone='" + getTelephone() + "'" +
            ", dateNaissance='" + getDateNaissance() + "'" +
            ", email='" + getEmail() + "'" +
            ", typePiece='" + getTypePiece() + "'" +
            ", piece='" + getPiece() + "'" +
            ", etat='" + getEtat() + "'" +
            ", dateCreation='" + getDateCreation() + "'" +
            ", idUserInsert=" + getIdUserInsert() +
            ", dateLastUpdate='" + getDateLastUpdate() + "'" +
            ", idLastUserUpdate=" + getIdLastUserUpdate() +
            ", specialiteId=" + getSpecialiteId() +
            ", specialite='" + getSpecialite() + "'" +
            ", structureId=" + getStructureId() +
            "}";
    }
}
