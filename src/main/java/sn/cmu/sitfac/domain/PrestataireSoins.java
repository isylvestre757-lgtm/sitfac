package sn.cmu.sitfac.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import javax.persistence.*;

import java.io.Serializable;
import java.time.Instant;
import java.time.LocalDate;

import sn.cmu.sitfac.domain.enumeration.Sexe;

import sn.cmu.sitfac.domain.enumeration.TypePiece;

import sn.cmu.sitfac.domain.enumeration.EtatPrestataireSoins;

/**
 * A PrestataireSoins.
 */
@Entity
@Table(name = "prestataire_soins")
public class PrestataireSoins implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nom")
    private String nom;

    @Column(name = "prenom")
    private String prenom;

    @Enumerated(EnumType.STRING)
    @Column(name = "sexe")
    private Sexe sexe;

    @Column(name = "adresse")
    private String adresse;

    @Column(name = "telephone")
    private String telephone;

    @Column(name = "date_naissance")
    private LocalDate dateNaissance;

    @Column(name = "email")
    private String email;

    @Enumerated(EnumType.STRING)
    @Column(name = "type_piece")
    private TypePiece typePiece;

    @Column(name = "piece")
    private String piece;

    @Enumerated(EnumType.STRING)
    @Column(name = "etat")
    private EtatPrestataireSoins etat;

    @Column(name = "date_creation")
    private Instant dateCreation;

    @Column(name = "id_user_insert")
    private Long idUserInsert;

    @Column(name = "date_last_update")
    private Instant dateLastUpdate;

    @Column(name = "id_last_user_update")
    private Long idLastUserUpdate;

    @Column(name = "specialite_id")
    private Long specialiteId;

    @Column(name = "specialite")
    private String specialite;

    @Column(name = "structure_id")
    private Long structureId;

    // jhipster-needle-entity-add-field - JHipster will add fields here
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public PrestataireSoins nom(String nom) {
        this.nom = nom;
        return this;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public PrestataireSoins prenom(String prenom) {
        this.prenom = prenom;
        return this;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public Sexe getSexe() {
        return sexe;
    }

    public PrestataireSoins sexe(Sexe sexe) {
        this.sexe = sexe;
        return this;
    }

    public void setSexe(Sexe sexe) {
        this.sexe = sexe;
    }

    public String getAdresse() {
        return adresse;
    }

    public PrestataireSoins adresse(String adresse) {
        this.adresse = adresse;
        return this;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public String getTelephone() {
        return telephone;
    }

    public PrestataireSoins telephone(String telephone) {
        this.telephone = telephone;
        return this;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public LocalDate getDateNaissance() {
        return dateNaissance;
    }

    public PrestataireSoins dateNaissance(LocalDate dateNaissance) {
        this.dateNaissance = dateNaissance;
        return this;
    }

    public void setDateNaissance(LocalDate dateNaissance) {
        this.dateNaissance = dateNaissance;
    }

    public String getEmail() {
        return email;
    }

    public PrestataireSoins email(String email) {
        this.email = email;
        return this;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public TypePiece getTypePiece() {
        return typePiece;
    }

    public PrestataireSoins typePiece(TypePiece typePiece) {
        this.typePiece = typePiece;
        return this;
    }

    public void setTypePiece(TypePiece typePiece) {
        this.typePiece = typePiece;
    }

    public String getPiece() {
        return piece;
    }

    public PrestataireSoins piece(String piece) {
        this.piece = piece;
        return this;
    }

    public void setPiece(String piece) {
        this.piece = piece;
    }

    public EtatPrestataireSoins getEtat() {
        return etat;
    }

    public PrestataireSoins etat(EtatPrestataireSoins etat) {
        this.etat = etat;
        return this;
    }

    public void setEtat(EtatPrestataireSoins etat) {
        this.etat = etat;
    }

    public Instant getDateCreation() {
        return dateCreation;
    }

    public PrestataireSoins dateCreation(Instant dateCreation) {
        this.dateCreation = dateCreation;
        return this;
    }

    public void setDateCreation(Instant dateCreation) {
        this.dateCreation = dateCreation;
    }

    public Long getIdUserInsert() {
        return idUserInsert;
    }

    public PrestataireSoins idUserInsert(Long idUserInsert) {
        this.idUserInsert = idUserInsert;
        return this;
    }

    public void setIdUserInsert(Long idUserInsert) {
        this.idUserInsert = idUserInsert;
    }

    public Instant getDateLastUpdate() {
        return dateLastUpdate;
    }

    public PrestataireSoins dateLastUpdate(Instant dateLastUpdate) {
        this.dateLastUpdate = dateLastUpdate;
        return this;
    }

    public void setDateLastUpdate(Instant dateLastUpdate) {
        this.dateLastUpdate = dateLastUpdate;
    }

    public Long getIdLastUserUpdate() {
        return idLastUserUpdate;
    }

    public PrestataireSoins idLastUserUpdate(Long idLastUserUpdate) {
        this.idLastUserUpdate = idLastUserUpdate;
        return this;
    }

    public void setIdLastUserUpdate(Long idLastUserUpdate) {
        this.idLastUserUpdate = idLastUserUpdate;
    }

    public Long getSpecialiteId() {
        return specialiteId;
    }

    public PrestataireSoins specialiteId(Long specialiteId) {
        this.specialiteId = specialiteId;
        return this;
    }

    public void setSpecialiteId(Long specialiteId) {
        this.specialiteId = specialiteId;
    }

    public String getSpecialite() {
        return specialite;
    }

    public PrestataireSoins specialite(String specialite) {
        this.specialite = specialite;
        return this;
    }

    public void setSpecialite(String specialite) {
        this.specialite = specialite;
    }

    public Long getStructureId() {
        return structureId;
    }

    public PrestataireSoins structureId(Long structureId) {
        this.structureId = structureId;
        return this;
    }

    public void setStructureId(Long structureId) {
        this.structureId = structureId;
    }
    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof PrestataireSoins)) {
            return false;
        }
        return id != null && id.equals(((PrestataireSoins) o).id);
    }

    @Override
    public int hashCode() {
        return 31;
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "PrestataireSoins{" +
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
            "}";
    }
}
