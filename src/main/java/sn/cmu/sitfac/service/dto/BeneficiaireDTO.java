package sn.cmu.sitfac.service.dto;

import sn.cmu.sitfac.domain.enumeration.Sexe;

import javax.persistence.Lob;
import java.io.Serializable;
import java.time.*;
import java.util.Objects;

/**
 * A DTO for the {@link sn.cmu.sitfac.domain.Beneficiaire} entity.
 */
public class BeneficiaireDTO implements Serializable {

    private Long id;
    private Long adhesionId;
    private String code;

    private String nom;

    private String prenom;

    private String adresse;

    private String dateNaissance;

    private String lieuNaissance;

    private String telephone;

    private String email;

    private Sexe sexe;

    @Lob
    private byte[] photo;

    private String photoContentType;

    private String numeroPiece;

    private String activitePrincipal;

    private Long structureId;

    private Long userInsertId;

    private Long userUpdateId;

    private Instant dateInsert;

    private Instant dateUpdate;

    private TypeBeneficiaireDTO typeBeneficiaire;

    private String typePiece;

    private GroupeDTO groupe;

    private LocalDate dateDebutc;

    private LocalDate dateFinc;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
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

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public String getDateNaissance() {
        return dateNaissance;
    }

    public void setDateNaissance(String dateNaissance) {
        this.dateNaissance = dateNaissance;
    }

    public String getLieuNaissance() {
        return lieuNaissance;
    }

    public void setLieuNaissance(String lieuNaissance) {
        this.lieuNaissance = lieuNaissance;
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

    public Sexe getSexe() {
        return sexe;
    }

    public void setSexe(Sexe sexe) {
        this.sexe = sexe;
    }

    public byte[] getPhoto() {
        return photo;
    }

    public void setPhoto(byte[] photo) {
        this.photo = photo;
    }

    public String getPhotoContentType() {
        return photoContentType;
    }

    public void setPhotoContentType(String photoContentType) {
        this.photoContentType = photoContentType;
    }

    public String getNumeroPiece() {
            return numeroPiece;
        }

    public void setNumeroPiece(String numeroPiece) {
        this.numeroPiece = numeroPiece;
    }

    public String getActivitePrincipal() {
        return activitePrincipal;
    }

    public void setActivitePrincipal(String activitePrincipal) {
        this.activitePrincipal = activitePrincipal;
    }

    public Long getStructureId() {
        return structureId;
    }

    public void setStructureId(Long structureId) {
        this.structureId = structureId;
    }

    public Long getUserInsertId() {
        return userInsertId;
    }

    public void setUserInsertId(Long userInsertId) {
        this.userInsertId = userInsertId;
    }

    public Long getUserUpdateId() {
        return userUpdateId;
    }

    public void setUserUpdateId(Long userUpdateId) {
        this.userUpdateId = userUpdateId;
    }

    public Instant getDateInsert() {
        return dateInsert;
    }

    public void setDateInsert(Instant dateInsert) {
        this.dateInsert = dateInsert;
    }

    public Instant getDateUpdate() {
        return dateUpdate;
    }

    public void setDateUpdate(Instant dateUpdate) {
        this.dateUpdate = dateUpdate;
    }

    public TypeBeneficiaireDTO getTypeBeneficiaire() {
        return typeBeneficiaire;
    }

    public void setTypeBeneficiaire(TypeBeneficiaireDTO typeBeneficiaire) {
        this.typeBeneficiaire = typeBeneficiaire;
    }

    public String getTypePiece() {
        return typePiece;
    }

    public void setTypePiece(String typePiece) {
        this.typePiece = typePiece;
    }

public GroupeDTO getGroupe() {
        return groupe;
    }

    public void setGroupe(GroupeDTO groupe) {
        this.groupe = groupe;
    }

public LocalDate getDateDebutc() {
    return dateDebutc;
}

public void setDateDebutc(LocalDate dateDebutc) {
    this.dateDebutc = dateDebutc;
}

public LocalDate getDateFinc() {
    return dateFinc;
}

public void setDateFinc(LocalDate dateFinc) {
    this.dateFinc = dateFinc;
}

@Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof BeneficiaireDTO)) {
            return false;
        }

        BeneficiaireDTO beneficiaireDTO = (BeneficiaireDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, beneficiaireDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

@Override
public String toString() {
    return "BeneficiaireDTO{" +
        "id=" + id +
        ", code='" + code + '\'' +
        ", nom='" + nom + '\'' +
        ", prenom='" + prenom + '\'' +
        ", adresse='" + adresse + '\'' +
        ", dateNaissance='" + dateNaissance + '\'' +
        ", lieuNaissance='" + lieuNaissance + '\'' +
        ", telephone='" + telephone + '\'' +
        ", email='" + email + '\'' +
        ", sexe=" + sexe +
        ", photo=" + java.util.Arrays.toString(photo) +
        ", photoContentType='" + photoContentType + '\'' +
        ", numeroPiece='" + numeroPiece + '\'' +
        ", activitePrincipal='" + activitePrincipal + '\'' +
        ", structureId=" + structureId +
        ", userInsertId=" + userInsertId +
        ", userUpdateId=" + userUpdateId +
        ", dateInsert=" + dateInsert +
        ", dateUpdate=" + dateUpdate +
        ", typeBeneficiaire=" + typeBeneficiaire +
        ", typePiece=" + typePiece +
        ", groupe=" + groupe +
        '}';
}

public Long getAdhesionId() {
    return adhesionId;
}

public void setAdhesionId(Long adhesionId) {
    this.adhesionId = adhesionId;
}
}
