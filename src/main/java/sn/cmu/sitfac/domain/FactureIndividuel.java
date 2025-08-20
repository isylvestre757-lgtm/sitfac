package sn.cmu.sitfac.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import javax.persistence.*;
import javax.validation.constraints.*;

import java.io.Serializable;
import java.time.Instant;
import java.time.LocalDate;
import java.util.Objects;

import sn.cmu.sitfac.domain.enumeration.NatureFacture;

import sn.cmu.sitfac.domain.enumeration.EtatFactureIndiv;

/**
 * A FactureIndividuel.
 */
@Entity
@Table(name = "facture_individuel")
public class FactureIndividuel implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @Column(name = "numero", nullable = false)
    private String numero;

    @Column(name = "insert_user_id")
    private Long insertUserId;

    @Column(name = "update_user_id")
    private Long updateUserId;

    @Column(name = "version")
    private Long version;

    @Column(name = "mode_identification")
    private String modeIdentification;

    @Column(name = "type_piece")
    private String typePiece;

    @Column(name = "nimero_piece")
    private String nimeroPiece;

    @Column(name = "montant")
    private Double montant;

    @Column(name = "personne_physique_id")
    private Long personnePhysiqueId;

    @Column(name = "prestataire_id")
    private Long prestataireId;

    @Column(name = "point_prestation_id")
    private Long pointPrestationId;

    @Column(name = "assureur_id")
    private Long assureurId;

    @Column(name = "service_id")
    private Long serviceId;

    @Column(name = "accompagnant_nom")
    private String accompagnantNom;

    @Column(name = "accompagnant_prenom")
    private String accompagnantPrenom;

    @Column(name = "accompagnant_cni")
    private String accompagnantCni;

    @Column(name = "accompagnant_relation")
    private String accompagnantRelation;

    @Column(name = "accompagnant_tel")
    private String accompagnantTel;

    @Column(name = "service_traitant")
    private String serviceTraitant;

    @Column(name = "medecin_traitant")
    private String medecinTraitant;

    @Column(name = "ticket_moderateur")
    private Double ticketModerateur;

    @Column(name = "tiers_payant")
    private Double tiersPayant;

    @Enumerated(EnumType.STRING)
    @Column(name = "nature_facture")
    private NatureFacture natureFacture;

    @Column(name = "data_object")
    private String dataObject;

    @Enumerated(EnumType.STRING)
    @Column(name = "etat")
    private EtatFactureIndiv etat;

    @Column(name = "is_accepted")
    private Boolean isAccepted;

    @Column(name = "type_beneficiaire_id")
    private Long typeBeneficiaireId;

    @Column(name = "cat_type_beneficiaire_id")
    private Long catTypeBeneficiaireId;

    @Column(name = "point_facturation_id")
    private Long pointFacturationId;

    @Column(name = "insert_date")
    private Instant insertDate;

    @Column(name = "update_date")
    private Instant updateDate;

    @Column(name = "date_emission")
    private Instant dateEmission;

    @Column(name = "date_reception")
    private Instant dateReception;

    @Column(name = "date_prestation")
    private LocalDate datePrestation;

    @Column(name = "is_corrected")
    private Boolean isCorrected;

    @Column(name = "id_type_structure")
    private Long idTypeStructure;

    @Column(name = "id_region")
    private Long idRegion;
    @ManyToOne
    @JsonIgnoreProperties("factureIndividuels")
    private Services services;

    @ManyToOne
    @JsonIgnoreProperties("factureIndividuels")
    private PrestataireSoins prestataireSoins;
    // abalde
    @Column(name = "provenance")
    private String provenance;

    @Column(name = "numero_ordre_patient")
    private String numeroOrdrePatient;

    @Column(name = "est_gratuit")
    private Boolean estGratuit;

    public Long getIdTypeStructure() {
        return idTypeStructure;
    }

    public void setIdTypeStructure(Long idTypeStructure) {
        this.idTypeStructure = idTypeStructure;
    }

    public Long getIdRegion() {
        return idRegion;
    }

    public void setIdRegion(Long idRegion) {
        this.idRegion = idRegion;
    }

    public Boolean getEstGratuit() {
        return estGratuit;
    }

    public void setEstGratuit(Boolean estGratuit) {
        this.estGratuit = estGratuit;
    }

    public String getNumeroOrdrePatient() {
        return numeroOrdrePatient;
    }

    public void setNumeroOrdrePatient(String numeroOrdrePatient) {
        this.numeroOrdrePatient = numeroOrdrePatient;
    }

    // jhipster-needle-entity-add-field - JHipster will add fields here, do not
    // remove
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNumero() {
        return numero;
    }

    public FactureIndividuel numero(String numero) {
        this.numero = numero;
        return this;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public Long getInsertUserId() {
        return insertUserId;
    }

    public FactureIndividuel insertUserId(Long insertUserId) {
        this.insertUserId = insertUserId;
        return this;
    }

    public void setInsertUserId(Long insertUserId) {
        this.insertUserId = insertUserId;
    }

    public Long getUpdateUserId() {
        return updateUserId;
    }

    public FactureIndividuel updateUserId(Long updateUserId) {
        this.updateUserId = updateUserId;
        return this;
    }

    public void setUpdateUserId(Long updateUserId) {
        this.updateUserId = updateUserId;
    }

    public Long getVersion() {
        return version;
    }

    public FactureIndividuel version(Long version) {
        this.version = version;
        return this;
    }

    public void setVersion(Long version) {
        this.version = version;
    }

    public String getModeIdentification() {
        return modeIdentification;
    }

    public FactureIndividuel modeIdentification(String modeIdentification) {
        this.modeIdentification = modeIdentification;
        return this;
    }

    public void setModeIdentification(String modeIdentification) {
        this.modeIdentification = modeIdentification;
    }

    public String getTypePiece() {
        return typePiece;
    }

    public FactureIndividuel typePiece(String typePiece) {
        this.typePiece = typePiece;
        return this;
    }

    public void setTypePiece(String typePiece) {
        this.typePiece = typePiece;
    }

    public String getNimeroPiece() {
        return nimeroPiece;
    }

    public FactureIndividuel nimeroPiece(String nimeroPiece) {
        this.nimeroPiece = nimeroPiece;
        return this;
    }

    public void setNimeroPiece(String nimeroPiece) {
        this.nimeroPiece = nimeroPiece;
    }

    public Double getMontant() {
        return montant;
    }

    public FactureIndividuel montant(Double montant) {
        this.montant = montant;
        return this;
    }

    public void setMontant(Double montant) {
        this.montant = montant;
    }

    public Long getPersonnePhysiqueId() {
        return personnePhysiqueId;
    }

    public FactureIndividuel personnePhysiqueId(Long personnePhysiqueId) {
        this.personnePhysiqueId = personnePhysiqueId;
        return this;
    }

    public void setPersonnePhysiqueId(Long personnePhysiqueId) {
        this.personnePhysiqueId = personnePhysiqueId;
    }

    public Long getPrestataireId() {
        return prestataireId;
    }

    public FactureIndividuel prestataireId(Long prestataireId) {
        this.prestataireId = prestataireId;
        return this;
    }

    public void setPrestataireId(Long prestataireId) {
        this.prestataireId = prestataireId;
    }

    public Long getPointPrestationId() {
        return pointPrestationId;
    }

    public FactureIndividuel pointPrestationId(Long pointPrestationId) {
        this.pointPrestationId = pointPrestationId;
        return this;
    }

    public void setPointPrestationId(Long pointPrestationId) {
        this.pointPrestationId = pointPrestationId;
    }

    public Long getAssureurId() {
        return assureurId;
    }

    public FactureIndividuel assureurId(Long assureurId) {
        this.assureurId = assureurId;
        return this;
    }

    public void setAssureurId(Long assureurId) {
        this.assureurId = assureurId;
    }

    public Long getServiceId() {
        return serviceId;
    }

    public FactureIndividuel serviceId(Long serviceId) {
        this.serviceId = serviceId;
        return this;
    }

    public void setServiceId(Long serviceId) {
        this.serviceId = serviceId;
    }

    public String getAccompagnantNom() {
        return accompagnantNom;
    }

    public FactureIndividuel accompagnantNom(String accompagnantNom) {
        this.accompagnantNom = accompagnantNom;
        return this;
    }

    public void setAccompagnantNom(String accompagnantNom) {
        this.accompagnantNom = accompagnantNom;
    }

    public String getAccompagnantPrenom() {
        return accompagnantPrenom;
    }

    public FactureIndividuel accompagnantPrenom(String accompagnantPrenom) {
        this.accompagnantPrenom = accompagnantPrenom;
        return this;
    }

    public void setAccompagnantPrenom(String accompagnantPrenom) {
        this.accompagnantPrenom = accompagnantPrenom;
    }

    public String getAccompagnantCni() {
        return accompagnantCni;
    }

    public FactureIndividuel accompagnantCni(String accompagnantCni) {
        this.accompagnantCni = accompagnantCni;
        return this;
    }

    public void setAccompagnantCni(String accompagnantCni) {
        this.accompagnantCni = accompagnantCni;
    }

    public String getAccompagnantRelation() {
        return accompagnantRelation;
    }

    public FactureIndividuel accompagnantRelation(String accompagnantRelation) {
        this.accompagnantRelation = accompagnantRelation;
        return this;
    }

    public void setAccompagnantRelation(String accompagnantRelation) {
        this.accompagnantRelation = accompagnantRelation;
    }

    public String getAccompagnantTel() {
        return accompagnantTel;
    }

    public FactureIndividuel accompagnantTel(String accompagnantTel) {
        this.accompagnantTel = accompagnantTel;
        return this;
    }

    public void setAccompagnantTel(String accompagnantTel) {
        this.accompagnantTel = accompagnantTel;
    }

    public String getServiceTraitant() {
        return serviceTraitant;
    }

    public FactureIndividuel serviceTraitant(String serviceTraitant) {
        this.serviceTraitant = serviceTraitant;
        return this;
    }

    public void setServiceTraitant(String serviceTraitant) {
        this.serviceTraitant = serviceTraitant;
    }

    public String getMedecinTraitant() {
        return medecinTraitant;
    }

    public FactureIndividuel medecinTraitant(String medecinTraitant) {
        this.medecinTraitant = medecinTraitant;
        return this;
    }

    public void setMedecinTraitant(String medecinTraitant) {
        this.medecinTraitant = medecinTraitant;
    }

    public Double getTicketModerateur() {
        return ticketModerateur;
    }

    public FactureIndividuel ticketModerateur(Double ticketModerateur) {
        this.ticketModerateur = ticketModerateur;
        return this;
    }

    public void setTicketModerateur(Double ticketModerateur) {
        this.ticketModerateur = ticketModerateur;
    }

    public Double getTiersPayant() {
        return tiersPayant;
    }

    public FactureIndividuel tiersPayant(Double tiersPayant) {
        this.tiersPayant = tiersPayant;
        return this;
    }

    public void setTiersPayant(Double tiersPayant) {
        this.tiersPayant = tiersPayant;
    }

    public NatureFacture getNatureFacture() {
        return natureFacture;
    }

    public FactureIndividuel natureFacture(NatureFacture natureFacture) {
        this.natureFacture = natureFacture;
        return this;
    }

    public void setNatureFacture(NatureFacture natureFacture) {
        this.natureFacture = natureFacture;
    }

    public String getDataObject() {
        return dataObject;
    }

    public FactureIndividuel dataObject(String dataObject) {
        this.dataObject = dataObject;
        return this;
    }

    public void setDataObject(String dataObject) {
        this.dataObject = dataObject;
    }

    public EtatFactureIndiv getEtat() {
        return etat;
    }

    public FactureIndividuel etat(EtatFactureIndiv etat) {
        this.etat = etat;
        return this;
    }

    public void setEtat(EtatFactureIndiv etat) {
        this.etat = etat;
    }

    public Boolean isIsAccepted() {
        return isAccepted;
    }

    public FactureIndividuel isAccepted(Boolean isAccepted) {
        this.isAccepted = isAccepted;
        return this;
    }

    public void setIsAccepted(Boolean isAccepted) {
        this.isAccepted = isAccepted;
    }

    public Long getTypeBeneficiaireId() {
        return typeBeneficiaireId;
    }

    public FactureIndividuel typeBeneficiaireId(Long typeBeneficiaireId) {
        this.typeBeneficiaireId = typeBeneficiaireId;
        return this;
    }

    public Long getCatTypeBeneficiaireId() {
        return catTypeBeneficiaireId;
    }

    public void setCatTypeBeneficiaireId(Long catTypeBeneficiaireId) {
        this.catTypeBeneficiaireId = catTypeBeneficiaireId;
    }

    public void setTypeBeneficiaireId(Long typeBeneficiaireId) {
        this.typeBeneficiaireId = typeBeneficiaireId;
    }

    public Long getPointFacturationId() {
        return pointFacturationId;
    }

    public FactureIndividuel pointFacturationId(Long pointFacturationId) {
        this.pointFacturationId = pointFacturationId;
        return this;
    }

    public void setPointFacturationId(Long pointFacturationId) {
        this.pointFacturationId = pointFacturationId;
    }

    public Instant getInsertDate() {
        return insertDate;
    }

    public FactureIndividuel insertDate(Instant insertDate) {
        this.insertDate = insertDate;
        return this;
    }

    public void setInsertDate(Instant insertDate) {
        this.insertDate = insertDate;
    }

    public Instant getUpdateDate() {
        return updateDate;
    }

    public FactureIndividuel updateDate(Instant updateDate) {
        this.updateDate = updateDate;
        return this;
    }

    public void setUpdateDate(Instant updateDate) {
        this.updateDate = updateDate;
    }

    public Instant getDateEmission() {
        return dateEmission;
    }

    public FactureIndividuel dateEmission(Instant dateEmission) {
        this.dateEmission = dateEmission;
        return this;
    }

    public void setDateEmission(Instant dateEmission) {
        this.dateEmission = dateEmission;
    }

    public Instant getDateReception() {
        return dateReception;
    }

    public FactureIndividuel dateReception(Instant dateReception) {
        this.dateReception = dateReception;
        return this;
    }

    public void setDateReception(Instant dateReception) {
        this.dateReception = dateReception;
    }

    public LocalDate getDatePrestation() {
        return datePrestation;
    }

    public FactureIndividuel datePrestation(LocalDate datePrestation) {
        this.datePrestation = datePrestation;
        return this;
    }

    public void setDatePrestation(LocalDate datePrestation) {
        this.datePrestation = datePrestation;
    }

    public Services getServices() {
        return services;
    }

    public FactureIndividuel services(Services services) {
        this.services = services;
        return this;
    }

    public void setServices(Services services) {
        this.services = services;
    }

    public PrestataireSoins getPrestataireSoins() {
        return prestataireSoins;
    }

    public FactureIndividuel prestataireSoins(PrestataireSoins prestataireSoins) {
        this.prestataireSoins = prestataireSoins;
        return this;
    }

    public void setPrestataireSoins(PrestataireSoins prestataireSoins) {
        this.prestataireSoins = prestataireSoins;
    }

    public String getProvenance() {
        return provenance;
    }

    public void setProvenance(String provenance) {
        this.provenance = provenance;
    }

    public Boolean isIsCorrected() {
        return isCorrected;
    }

    public FactureIndividuel isCorrected(Boolean isCorrected) {
        this.isCorrected = isCorrected;
        return this;
    }

    public void setIsCorrected(Boolean isCorrected) {
        this.isCorrected = isCorrected;
    }
    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and
    // setters here, do not remove

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        FactureIndividuel factureIndividuel = (FactureIndividuel) o;
        if (factureIndividuel.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), factureIndividuel.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return "FactureIndividuel{" +
                "id=" + getId() +
                ", numero='" + getNumero() + "'" +
                ", insertUserId=" + getInsertUserId() +
                ", updateUserId=" + getUpdateUserId() +
                ", version=" + getVersion() +
                ", modeIdentification='" + getModeIdentification() + "'" +
                ", typePiece='" + getTypePiece() + "'" +
                ", nimeroPiece='" + getNimeroPiece() + "'" +
                ", montant=" + getMontant() +
                ", personnePhysiqueId=" + getPersonnePhysiqueId() +
                ", prestataireId=" + getPrestataireId() +
                ", pointPrestationId=" + getPointPrestationId() +
                ", assureurId=" + getAssureurId() +
                ", serviceId=" + getServiceId() +
                ", accompagnantNom='" + getAccompagnantNom() + "'" +
                ", accompagnantPrenom='" + getAccompagnantPrenom() + "'" +
                ", accompagnantCni='" + getAccompagnantCni() + "'" +
                ", accompagnantRelation='" + getAccompagnantRelation() + "'" +
                ", accompagnantTel='" + getAccompagnantTel() + "'" +
                ", serviceTraitant='" + getServiceTraitant() + "'" +
                ", medecinTraitant='" + getMedecinTraitant() + "'" +
                ", ticketModerateur=" + getTicketModerateur() +
                ", tiersPayant=" + getTiersPayant() +
                ", natureFacture='" + getNatureFacture() + "'" +
                ", dataObject='" + getDataObject() + "'" +
                ", etat='" + getEtat() + "'" +
                ", isAccepted='" + isIsAccepted() + "'" +
                ", typeBeneficiaireId=" + getTypeBeneficiaireId() +
                ", pointFacturationId=" + getPointFacturationId() +
                ", insertDate='" + getInsertDate() + "'" +
                ", updateDate='" + getUpdateDate() + "'" +
                ", dateEmission='" + getDateEmission() + "'" +
                ", dateReception='" + getDateReception() + "'" +
                ", datePrestaion='" + getDatePrestation() + "'" +
                ", Proveance='" + getProvenance() + "'" +
                ", isCorrected='" + isIsCorrected() + "'" +
                "}";
    }
}
