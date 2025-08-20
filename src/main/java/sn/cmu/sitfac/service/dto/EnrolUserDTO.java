package sn.cmu.sitfac.service.dto;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonIgnore;

/**
 * A DTO for the EnrolUser entity.
 */
public class EnrolUserDTO implements Serializable {

    private Long id;

    private String numeroEnrolement;

    private LocalDate dateEnrolement;

    private Long userEnrolementId;

    private Long structureId;

    private String numeroLecteurCarte;

    private String numeroLecteurEmpreinte;

    private String modeLecture;

    private String modeIdentification;

    private String typePiece;

    private String numeroPiece;

    private String dataObject;

    private String etat;

    private String login;

    private String prenom;

    private String nom;

    private String adresse;

    @JsonIgnore
    private LocalDate dateExpiration;

    @JsonIgnore
    private LocalDate dateDelivrance;

    @JsonIgnore
    private LocalDate dateNaissance;

    private String genre;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNumeroEnrolement() {
        return numeroEnrolement;
    }

    public void setNumeroEnrolement(String numeroEnrolement) {
        this.numeroEnrolement = numeroEnrolement;
    }

    public LocalDate getDateEnrolement() {
        return dateEnrolement;
    }

    public void setDateEnrolement(LocalDate dateEnrolement) {
        this.dateEnrolement = dateEnrolement;
    }

    public Long getUserEnrolementId() {
        return userEnrolementId;
    }

    public void setUserEnrolementId(Long userEnrolementId) {
        this.userEnrolementId = userEnrolementId;
    }

    public Long getStructureId() {
        return structureId;
    }

    public void setStructureId(Long structureId) {
        this.structureId = structureId;
    }

    public String getNumeroLecteurCarte() {
        return numeroLecteurCarte;
    }

    public void setNumeroLecteurCarte(String numeroLecteurCarte) {
        this.numeroLecteurCarte = numeroLecteurCarte;
    }

    public String getNumeroLecteurEmpreinte() {
        return numeroLecteurEmpreinte;
    }

    public void setNumeroLecteurEmpreinte(String numeroLecteurEmpreinte) {
        this.numeroLecteurEmpreinte = numeroLecteurEmpreinte;
    }

    public String getModeLecture() {
        return modeLecture;
    }

    public void setModeLecture(String modeLecture) {
        this.modeLecture = modeLecture;
    }

    public String getModeIdentification() {
        return modeIdentification;
    }

    public void setModeIdentification(String modeIdentification) {
        this.modeIdentification = modeIdentification;
    }

    public String getTypePiece() {
        return typePiece;
    }

    public void setTypePiece(String typePiece) {
        this.typePiece = typePiece;
    }

    public String getNumeroPiece() {
        return numeroPiece;
    }

    public void setNumeroPiece(String numeroPiece) {
        this.numeroPiece = numeroPiece;
    }

    public String getDataObject() {
        return dataObject;
    }

    public void setDataObject(String dataObject) {
        this.dataObject = dataObject;
    }

    public String getEtat() {
        return etat;
    }

    public void setEtat(String etat) {
        this.etat = etat;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public LocalDate getDateExpiration() {
        return dateExpiration;
    }

    public void setDateExpiration(LocalDate dateExpiration) {
        this.dateExpiration = dateExpiration;
    }

    public LocalDate getDateDelivrance() {
        return dateDelivrance;
    }

    public void setDateDelivrance(LocalDate dateDelivrance) {
        this.dateDelivrance = dateDelivrance;
    }

    public LocalDate getDateNaissance() {
        return dateNaissance;
    }

    public void setDateNaissance(LocalDate dateNaissance) {
        this.dateNaissance = dateNaissance;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        EnrolUserDTO enrolUserDTO = (EnrolUserDTO) o;
        if (enrolUserDTO.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), enrolUserDTO.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return "EnrolUserDTO{" +
            "id=" + getId() +
            ", numeroEnrolement='" + getNumeroEnrolement() + "'" +
            ", dateEnrolement='" + getDateEnrolement() + "'" +
            ", userEnrolementId=" + getUserEnrolementId() +
            ", structureId=" + getStructureId() +
            ", numeroLecteurCarte='" + getNumeroLecteurCarte() + "'" +
            ", numeroLecteurEmpreinte='" + getNumeroLecteurEmpreinte() + "'" +
            ", modeLecture='" + getModeLecture() + "'" +
            ", modeIdentification='" + getModeIdentification() + "'" +
            ", typePiece='" + getTypePiece() + "'" +
            ", numeroPiece='" + getNumeroPiece() + "'" +
            ", dataObject='" + getDataObject() + "'" +
            ", etat='" + getEtat() + "'" +
            ", login='" + getLogin() + "'" +
            ", prenom='" + getPrenom() + "'" +
            ", nom='" + getNom() + "'" +
            ", adresse='" + getAdresse() + "'" +
            ", dateExpiration='" + getDateExpiration() + "'" +
            ", dateDelivrance='" + getDateDelivrance() + "'" +
            ", dateNaissance='" + getDateNaissance() + "'" +
            ", genre='" + getGenre() + "'" +
            "}";
    }
}
