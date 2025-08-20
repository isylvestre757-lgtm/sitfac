package sn.cmu.sitfac.domain;



import javax.persistence.*;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

/**
 * A EnrolUser.
 */
@Entity
@Table(name = "enrol_user")
public class EnrolUser implements Serializable {

    private static final long serialVersionUID = 1L;
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "numero_enrolement")
    private String numeroEnrolement;

    @Column(name = "date_enrolement")
    private LocalDate dateEnrolement;

    @Column(name = "user_enrolement_id")
    private Long userEnrolementId;

    @Column(name = "structure_id")
    private Long structureId;

    @Column(name = "numero_lecteur_carte")
    private String numeroLecteurCarte;

    @Column(name = "numero_lecteur_empreinte")
    private String numeroLecteurEmpreinte;

    @Column(name = "mode_lecture")
    private String modeLecture;

    @Column(name = "mode_identification")
    private String modeIdentification;

    @Column(name = "type_piece")
    private String typePiece;

    @Column(name = "numero_piece")
    private String numeroPiece;

    @Column(name = "data_object")
    private String dataObject;

    @Column(name = "etat")
    private String etat;

    @Column(name = "login")
    private String login;

    @Column(name = "prenom")
    private String prenom;

    @Column(name = "nom")
    private String nom;

    @Column(name = "adresse")
    private String adresse;

    @Column(name = "date_expiration")
    private LocalDate dateExpiration;

    @Column(name = "date_delivrance")
    private LocalDate dateDelivrance;

    @Column(name = "date_naissance")
    private LocalDate dateNaissance;

    @Column(name = "genre")
    private String genre;

    // jhipster-needle-entity-add-field - JHipster will add fields here, do not remove
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNumeroEnrolement() {
        return numeroEnrolement;
    }

    public EnrolUser numeroEnrolement(String numeroEnrolement) {
        this.numeroEnrolement = numeroEnrolement;
        return this;
    }

    public void setNumeroEnrolement(String numeroEnrolement) {
        this.numeroEnrolement = numeroEnrolement;
    }

    public LocalDate getDateEnrolement() {
        return dateEnrolement;
    }

    public EnrolUser dateEnrolement(LocalDate dateEnrolement) {
        this.dateEnrolement = dateEnrolement;
        return this;
    }

    public void setDateEnrolement(LocalDate dateEnrolement) {
        this.dateEnrolement = dateEnrolement;
    }

    public Long getUserEnrolementId() {
        return userEnrolementId;
    }

    public EnrolUser userEnrolementId(Long userEnrolementId) {
        this.userEnrolementId = userEnrolementId;
        return this;
    }

    public void setUserEnrolementId(Long userEnrolementId) {
        this.userEnrolementId = userEnrolementId;
    }

    public Long getStructureId() {
        return structureId;
    }

    public EnrolUser structureId(Long structureId) {
        this.structureId = structureId;
        return this;
    }

    public void setStructureId(Long structureId) {
        this.structureId = structureId;
    }

    public String getNumeroLecteurCarte() {
        return numeroLecteurCarte;
    }

    public EnrolUser numeroLecteurCarte(String numeroLecteurCarte) {
        this.numeroLecteurCarte = numeroLecteurCarte;
        return this;
    }

    public void setNumeroLecteurCarte(String numeroLecteurCarte) {
        this.numeroLecteurCarte = numeroLecteurCarte;
    }

    public String getNumeroLecteurEmpreinte() {
        return numeroLecteurEmpreinte;
    }

    public EnrolUser numeroLecteurEmpreinte(String numeroLecteurEmpreinte) {
        this.numeroLecteurEmpreinte = numeroLecteurEmpreinte;
        return this;
    }

    public void setNumeroLecteurEmpreinte(String numeroLecteurEmpreinte) {
        this.numeroLecteurEmpreinte = numeroLecteurEmpreinte;
    }

    public String getModeLecture() {
        return modeLecture;
    }

    public EnrolUser modeLecture(String modeLecture) {
        this.modeLecture = modeLecture;
        return this;
    }

    public void setModeLecture(String modeLecture) {
        this.modeLecture = modeLecture;
    }

    public String getModeIdentification() {
        return modeIdentification;
    }

    public EnrolUser modeIdentification(String modeIdentification) {
        this.modeIdentification = modeIdentification;
        return this;
    }

    public void setModeIdentification(String modeIdentification) {
        this.modeIdentification = modeIdentification;
    }

    public String getTypePiece() {
        return typePiece;
    }

    public EnrolUser typePiece(String typePiece) {
        this.typePiece = typePiece;
        return this;
    }

    public void setTypePiece(String typePiece) {
        this.typePiece = typePiece;
    }

    public String getNumeroPiece() {
        return numeroPiece;
    }

    public EnrolUser numeroPiece(String numeroPiece) {
        this.numeroPiece = numeroPiece;
        return this;
    }

    public void setNumeroPiece(String numeroPiece) {
        this.numeroPiece = numeroPiece;
    }

    public String getDataObject() {
        return dataObject;
    }

    public EnrolUser dataObject(String dataObject) {
        this.dataObject = dataObject;
        return this;
    }

    public void setDataObject(String dataObject) {
        this.dataObject = dataObject;
    }

    public String getEtat() {
        return etat;
    }

    public EnrolUser etat(String etat) {
        this.etat = etat;
        return this;
    }

    public void setEtat(String etat) {
        this.etat = etat;
    }

    public String getLogin() {
        return login;
    }

    public EnrolUser login(String login) {
        this.login = login;
        return this;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getPrenom() {
        return prenom;
    }

    public EnrolUser prenom(String prenom) {
        this.prenom = prenom;
        return this;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getNom() {
        return nom;
    }

    public EnrolUser nom(String nom) {
        this.nom = nom;
        return this;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getAdresse() {
        return adresse;
    }

    public EnrolUser adresse(String adresse) {
        this.adresse = adresse;
        return this;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public LocalDate getDateExpiration() {
        return dateExpiration;
    }

    public EnrolUser dateExpiration(LocalDate dateExpiration) {
        this.dateExpiration = dateExpiration;
        return this;
    }

    public void setDateExpiration(LocalDate dateExpiration) {
        this.dateExpiration = dateExpiration;
    }

    public LocalDate getDateDelivrance() {
        return dateDelivrance;
    }

    public EnrolUser dateDelivrance(LocalDate dateDelivrance) {
        this.dateDelivrance = dateDelivrance;
        return this;
    }

    public void setDateDelivrance(LocalDate dateDelivrance) {
        this.dateDelivrance = dateDelivrance;
    }

    public LocalDate getDateNaissance() {
        return dateNaissance;
    }

    public EnrolUser dateNaissance(LocalDate dateNaissance) {
        this.dateNaissance = dateNaissance;
        return this;
    }

    public void setDateNaissance(LocalDate dateNaissance) {
        this.dateNaissance = dateNaissance;
    }

    public String getGenre() {
        return genre;
    }

    public EnrolUser genre(String genre) {
        this.genre = genre;
        return this;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }
    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here, do not remove

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        EnrolUser enrolUser = (EnrolUser) o;
        if (enrolUser.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), enrolUser.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return "EnrolUser{" +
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
