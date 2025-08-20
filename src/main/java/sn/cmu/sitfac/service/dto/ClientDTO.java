package sn.cmu.sitfac.service.dto;
import java.time.Instant;
import java.time.LocalDate;
import java.io.Serializable;
import java.util.Objects;
import sn.cmu.sitfac.domain.enumeration.Genre;
import sn.cmu.sitfac.domain.enumeration.TypePiece;

import javax.persistence.Column;

/**
 * A DTO for the Client entity.
 */
public class ClientDTO implements Serializable {

    private Long id;

    private String nom;

    private String prenom;

    private String telephone;

    private String email;

    private String adresse;

    private String profession;

    private Long personnePhysiqueId;

    private Long prestataireId;

    private Long typeBeneficiaireId;

    private Long userIdInsert;

    private Instant dateInsert;

    private Long userIdUpdate;

    private Instant lastDateUpdate;

    private String numero;

    private Genre genre;

    private LocalDate dateNaissance;

    private String nomMere;

    private String prenomMere;

    private String prenomPere;

    private String cniPere;

    private String cniMere;

    private String piece;

    private TypePiece typePiece;


    private Long typeClientId;

    private String regionId;

    public String getRegionId() {
        return regionId;
    }

    public void setRegionId(String regionId) {
        this.regionId = regionId;
    }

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

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public String getProfession() {
        return profession;
    }

    public void setProfession(String profession) {
        this.profession = profession;
    }

    public Long getPersonnePhysiqueId() {
        return personnePhysiqueId;
    }

    public void setPersonnePhysiqueId(Long personnePhysiqueId) {
        this.personnePhysiqueId = personnePhysiqueId;
    }

    public Long getPrestataireId() {
        return prestataireId;
    }

    public void setPrestataireId(Long prestataireId) {
        this.prestataireId = prestataireId;
    }

    public Long getTypeBeneficiaireId() {
        return typeBeneficiaireId;
    }

    public void setTypeBeneficiaireId(Long typeBeneficiaireId) {
        this.typeBeneficiaireId = typeBeneficiaireId;
    }

    public Long getUserIdInsert() {
        return userIdInsert;
    }

    public void setUserIdInsert(Long userIdInsert) {
        this.userIdInsert = userIdInsert;
    }

    public Instant getDateInsert() {
        return dateInsert;
    }

    public void setDateInsert(Instant dateInsert) {
        this.dateInsert = dateInsert;
    }

    public Long getUserIdUpdate() {
        return userIdUpdate;
    }

    public void setUserIdUpdate(Long userIdUpdate) {
        this.userIdUpdate = userIdUpdate;
    }

    public Instant getLastDateUpdate() {
        return lastDateUpdate;
    }

    public void setLastDateUpdate(Instant lastDateUpdate) {
        this.lastDateUpdate = lastDateUpdate;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public Genre getGenre() {
        return genre;
    }

    public void setGenre(Genre genre) {
        this.genre = genre;
    }

    public LocalDate getDateNaissance() {
        return dateNaissance;
    }

    public void setDateNaissance(LocalDate dateNaissance) {
        this.dateNaissance = dateNaissance;
    }

    public String getNomMere() {
        return nomMere;
    }

    public void setNomMere(String nomMere) {
        this.nomMere = nomMere;
    }

    public String getPrenomMere() {
        return prenomMere;
    }

    public void setPrenomMere(String prenomMere) {
        this.prenomMere = prenomMere;
    }

    public String getPrenomPere() {
        return prenomPere;
    }

    public void setPrenomPere(String prenomPere) {
        this.prenomPere = prenomPere;
    }

    public String getCniPere() {
        return cniPere;
    }

    public void setCniPere(String cniPere) {
        this.cniPere = cniPere;
    }

    public String getCniMere() {
        return cniMere;
    }

    public void setCniMere(String cniMere) {
        this.cniMere = cniMere;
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

    public Long getTypeClientId() {
        return typeClientId;
    }

    public void setTypeClientId(Long typeClientId) {
        this.typeClientId = typeClientId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        ClientDTO clientDTO = (ClientDTO) o;
        if (clientDTO.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), clientDTO.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return "ClientDTO{" +
            "id=" + getId() +
            ", nom='" + getNom() + "'" +
            ", prenom='" + getPrenom() + "'" +
            ", telephone='" + getTelephone() + "'" +
            ", email='" + getEmail() + "'" +
            ", adresse='" + getAdresse() + "'" +
            ", profession='" + getProfession() + "'" +
            ", personnePhysiqueId=" + getPersonnePhysiqueId() +
            ", prestataireId=" + getPrestataireId() +
            ", typeBeneficiaireId=" + getTypeBeneficiaireId() +
            ", userIdInsert=" + getUserIdInsert() +
            ", dateInsert='" + getDateInsert() + "'" +
            ", userIdUpdate=" + getUserIdUpdate() +
            ", lastDateUpdate='" + getLastDateUpdate() + "'" +
            ", numero='" + getNumero() + "'" +
            ", genre='" + getGenre() + "'" +
            ", dateNaissance='" + getDateNaissance() + "'" +
            ", nomMere='" + getNomMere() + "'" +
            ", prenomMere='" + getPrenomMere() + "'" +
            ", prenomPere='" + getPrenomPere() + "'" +
            ", cniPere='" + getCniPere() + "'" +
            ", cniMere='" + getCniMere() + "'" +
            ", piece='" + getPiece() + "'" +
            ", typePiece='" + getTypePiece() + "'" +
            ", typeClient=" + getTypeClientId() +
            "}";
    }
}
