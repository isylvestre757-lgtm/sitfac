package sn.cmu.sitfac.domain;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import javax.persistence.*;

import java.io.Serializable;
import java.time.Instant;
import java.time.LocalDate;
import java.util.Objects;

import sn.cmu.sitfac.domain.enumeration.Genre;

import sn.cmu.sitfac.domain.enumeration.TypePiece;

/**
 * A Client.
 */
@Entity
@Table(name = "client")
public class Client implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nom")
    private String nom;

    @Column(name = "prenom")
    private String prenom;

    @Column(name = "telephone")
    private String telephone;

    @Column(name = "email")
    private String email;

    @Column(name = "adresse")
    private String adresse;

    @Column(name = "profession")
    private String profession;

    @Column(name = "personne_physique_id")
    private Long personnePhysiqueId;

    @Column(name = "prestataire_id")
    private Long prestataireId;

    @Column(name = "type_beneficiaire_id")
    private Long typeBeneficiaireId;

    @Column(name = "user_id_insert")
    private Long userIdInsert;

    @Column(name = "date_insert")
    private Instant dateInsert;

    @Column(name = "user_id_update")
    private Long userIdUpdate;

    @Column(name = "last_date_update")
    private Instant lastDateUpdate;

    @Column(name = "numero")
    private String numero;

    @Enumerated(EnumType.STRING)
    @Column(name = "genre")
    private Genre genre;

    @Column(name = "date_naissance")
    private LocalDate dateNaissance;

    @Column(name = "nom_mere")
    private String nomMere;

    @Column(name = "prenom_mere")
    private String prenomMere;

    @Column(name = "prenom_pere")
    private String prenomPere;

    @Column(name = "cni_pere")
    private String cniPere;

    @Column(name = "cni_mere")
    private String cniMere;

    @Column(name = "piece")
    private String piece;

    @Column(name = "region_id")
    private String regionId;


    @Enumerated(EnumType.STRING)
    @Column(name = "type_piece")
    private TypePiece typePiece;

    @ManyToOne
    @JsonIgnoreProperties("clients")
    private TypeClient typeClient;

    // jhipster-needle-entity-add-field - JHipster will add fields here, do not remove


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

    public Client nom(String nom) {
        this.nom = nom;
        return this;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public Client prenom(String prenom) {
        this.prenom = prenom;
        return this;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getTelephone() {
        return telephone;
    }

    public Client telephone(String telephone) {
        this.telephone = telephone;
        return this;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public String getEmail() {
        return email;
    }

    public Client email(String email) {
        this.email = email;
        return this;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAdresse() {
        return adresse;
    }

    public Client adresse(String adresse) {
        this.adresse = adresse;
        return this;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public String getProfession() {
        return profession;
    }

    public Client profession(String profession) {
        this.profession = profession;
        return this;
    }

    public void setProfession(String profession) {
        this.profession = profession;
    }

    public Long getPersonnePhysiqueId() {
        return personnePhysiqueId;
    }

    public Client personnePhysiqueId(Long personnePhysiqueId) {
        this.personnePhysiqueId = personnePhysiqueId;
        return this;
    }

    public void setPersonnePhysiqueId(Long personnePhysiqueId) {
        this.personnePhysiqueId = personnePhysiqueId;
    }

    public Long getPrestataireId() {
        return prestataireId;
    }

    public Client prestataireId(Long prestataireId) {
        this.prestataireId = prestataireId;
        return this;
    }

    public void setPrestataireId(Long prestataireId) {
        this.prestataireId = prestataireId;
    }

    public Long getTypeBeneficiaireId() {
        return typeBeneficiaireId;
    }

    public Client typeBeneficiaireId(Long typeBeneficiaireId) {
        this.typeBeneficiaireId = typeBeneficiaireId;
        return this;
    }

    public void setTypeBeneficiaireId(Long typeBeneficiaireId) {
        this.typeBeneficiaireId = typeBeneficiaireId;
    }

    public Long getUserIdInsert() {
        return userIdInsert;
    }

    public Client userIdInsert(Long userIdInsert) {
        this.userIdInsert = userIdInsert;
        return this;
    }

    public void setUserIdInsert(Long userIdInsert) {
        this.userIdInsert = userIdInsert;
    }

    public Instant getDateInsert() {
        return dateInsert;
    }

    public Client dateInsert(Instant dateInsert) {
        this.dateInsert = dateInsert;
        return this;
    }

    public void setDateInsert(Instant dateInsert) {
        this.dateInsert = dateInsert;
    }

    public Long getUserIdUpdate() {
        return userIdUpdate;
    }

    public Client userIdUpdate(Long userIdUpdate) {
        this.userIdUpdate = userIdUpdate;
        return this;
    }

    public void setUserIdUpdate(Long userIdUpdate) {
        this.userIdUpdate = userIdUpdate;
    }

    public Instant getLastDateUpdate() {
        return lastDateUpdate;
    }

    public Client lastDateUpdate(Instant lastDateUpdate) {
        this.lastDateUpdate = lastDateUpdate;
        return this;
    }

    public void setLastDateUpdate(Instant lastDateUpdate) {
        this.lastDateUpdate = lastDateUpdate;
    }

    public String getNumero() {
        return numero;
    }

    public Client numero(String numero) {
        this.numero = numero;
        return this;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public Genre getGenre() {
        return genre;
    }

    public Client genre(Genre genre) {
        this.genre = genre;
        return this;
    }

    public void setGenre(Genre genre) {
        this.genre = genre;
    }

    public LocalDate getDateNaissance() {
        return dateNaissance;
    }

    public Client dateNaissance(LocalDate dateNaissance) {
        this.dateNaissance = dateNaissance;
        return this;
    }

    public void setDateNaissance(LocalDate dateNaissance) {
        this.dateNaissance = dateNaissance;
    }

    public String getNomMere() {
        return nomMere;
    }

    public Client nomMere(String nomMere) {
        this.nomMere = nomMere;
        return this;
    }

    public void setNomMere(String nomMere) {
        this.nomMere = nomMere;
    }

    public String getPrenomMere() {
        return prenomMere;
    }

    public Client prenomMere(String prenomMere) {
        this.prenomMere = prenomMere;
        return this;
    }

    public void setPrenomMere(String prenomMere) {
        this.prenomMere = prenomMere;
    }

    public String getPrenomPere() {
        return prenomPere;
    }

    public Client prenomPere(String prenomPere) {
        this.prenomPere = prenomPere;
        return this;
    }

    public void setPrenomPere(String prenomPere) {
        this.prenomPere = prenomPere;
    }

    public String getCniPere() {
        return cniPere;
    }

    public Client cniPere(String cniPere) {
        this.cniPere = cniPere;
        return this;
    }

    public void setCniPere(String cniPere) {
        this.cniPere = cniPere;
    }

    public String getCniMere() {
        return cniMere;
    }

    public Client cniMere(String cniMere) {
        this.cniMere = cniMere;
        return this;
    }

    public void setCniMere(String cniMere) {
        this.cniMere = cniMere;
    }

    public String getPiece() {
        return piece;
    }

    public Client piece(String piece) {
        this.piece = piece;
        return this;
    }

    public void setPiece(String piece) {
        this.piece = piece;
    }

    public TypePiece getTypePiece() {
        return typePiece;
    }

    public Client typePiece(TypePiece typePiece) {
        this.typePiece = typePiece;
        return this;
    }

    public void setTypePiece(TypePiece typePiece) {
        this.typePiece = typePiece;
    }

    public TypeClient getTypeClient() {
        return typeClient;
    }

    public Client typeClient(TypeClient typeClient) {
        this.typeClient = typeClient;
        return this;
    }

    public void setTypeClient(TypeClient typeClient) {
        this.typeClient = typeClient;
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
        Client client = (Client) o;
        if (client.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), client.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return "Client{" +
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
            "}";
    }
}
