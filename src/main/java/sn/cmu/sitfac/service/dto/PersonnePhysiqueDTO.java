package sn.cmu.sitfac.service.dto;

import java.time.LocalDate;
import javax.validation.constraints.*;

import org.springframework.cloud.cloudfoundry.com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Objects;
import sn.cmu.sitfac.domain.enumeration.TypePiece;
import sn.cmu.sitfac.domain.enumeration.TypePiece;
import sn.cmu.sitfac.domain.enumeration.Genre;

/**
 * A DTO for the PersonnePhysique entity.
 */
public class PersonnePhysiqueDTO implements Serializable {

    private Long id;

    @NotNull
    private String prenom;

    @NotNull
    private String nom;

    @NotNull
    @DateTimeFormat(iso = DateTimeFormat.ISO.TIME)
    @JsonFormat(pattern = "YYYY-MM-dd HH:mm")
    private LocalDate dateNaissance;

    private String lieuNaissance;

    private String adresse;

    private String telephone;

    @NotNull
    private String piece;

    @NotNull
    private TypePiece typePiece;

    @NotNull
    private String immatriculation;

    private String email;
    private String typeBeneficiaire;
    private String code;
    private String datePEC;

    private Genre genre;

    public String getDatePEC() {
        return datePEC;
    }

    public void setDatePEC(String datePEC) {
        this.datePEC = datePEC;
    }

    public String getTypeBeneficiaire() {
        return typeBeneficiaire;
    }

    public void setTypeBeneficiaire(String typeBeneficiaire) {
        this.typeBeneficiaire = typeBeneficiaire;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public LocalDate getDateNaissance() {
        return dateNaissance;
    }

    public void setDateNaissance(LocalDate dateNaissance) {
        this.dateNaissance = dateNaissance;
    }

    public String getLieuNaissance() {
        return lieuNaissance;
    }

    public void setLieuNaissance(String lieuNaissance) {
        this.lieuNaissance = lieuNaissance;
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

    public String getPiece() {
        return piece;
    }

    public void setPiece(String piece) {
        this.piece = piece;
    }

    public TypePiece getTypePiece() {
        return typePiece;
    }

    public void setTypePiece(TypePiece typePiece) {
        this.typePiece = typePiece;
    }

    public String getImmatriculation() {
        return immatriculation;
    }

    public void setImmatriculation(String immatriculation) {
        this.immatriculation = immatriculation;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Genre getGenre() {
        return genre;
    }

    public void setGenre(Genre genre) {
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

        PersonnePhysiqueDTO personnePhysiqueDTO = (PersonnePhysiqueDTO) o;
        if (personnePhysiqueDTO.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), personnePhysiqueDTO.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return "PersonnePhysiqueDTO{" +
            "id=" + getId() +
            ", prenom='" + getPrenom() + "'" +
            ", nom='" + getNom() + "'" +
            ", dateNaissance='" + getDateNaissance() + "'" +
            ", lieuNaissance='" + getLieuNaissance() + "'" +
            ", adresse='" + getAdresse() + "'" +
            ", telephone='" + getTelephone() + "'" +
            ", piece='" + getPiece() + "'" +
            ", typePiece='" + getTypePiece() + "'" +
            ", immatriculation='" + getImmatriculation() + "'" +
            ", email='" + getEmail() + "'" +
            ", genre='" + getGenre() + "'" +
            "}";
    }
}
