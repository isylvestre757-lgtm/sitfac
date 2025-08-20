package sn.cmu.sitfac.domain;


import javax.persistence.*;
import javax.validation.constraints.*;

import java.io.Serializable;
import java.time.Instant;
import java.time.LocalDate;

import sn.cmu.sitfac.domain.enumeration.EtatFactureGlobale;

/**
 * A FactureGlobale.
 */
@Entity
@Table(name = "facture_globale")
public class FactureGlobale implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @Column(name = "code", nullable = false)
    private String code;

    @NotNull
    @Column(name = "numero", nullable = false)
    private String numero;

    @Column(name = "insert_user_id")
    private Long insertUserId;

    @Column(name = "update_user_id")
    private Long updateUserId;

    @Column(name = "version")
    private Long version;

    @Column(name = "montant")
    private Double montant;

    @Column(name = "date_debut")
    private LocalDate dateDebut;

    @Column(name = "date_fin")
    private LocalDate dateFin;

    @Column(name = "prestataire_id")
    private Long prestataireId;

    @Column(name = "assureur_id")
    private Long assureurId;

    @NotNull
    @Column(name = "nbr_factures_indiv", nullable = false)
    private Integer nbrFacturesIndiv;

    @Column(name = "description")
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(name = "etat")
    private EtatFactureGlobale etat;

    @Column(name = "nbr_patient")
    private Integer nbrPatient;

    @Column(name = "tiers_payant")
    private Double tiersPayant;

    @Column(name = "ticket_moderateur")
    private Double ticketModerateur;

    @Column(name = "type_beneficiaire_id")
    private Long typeBeneficiaireId;

    @Column(name = "insert_date")
    private Instant insertDate;

    @Column(name = "update_date")
    private Instant updateDate;

    @Column(name = "date_emission")
    private Instant dateEmission;

    @Column(name = "date_reception")
    private Instant dateReception;

    @Column(name = "type_structure_id")
    private Long typeStructureId;

    @Column(name = "region_id")
    private Long regionId;

    @Column(name = "departement_id")
    private Long departementId;

    @Column(name = "commune_id")
    private Long communeId;

    @Column(name = "id_user_envoi_district")
    private Long idUserEnvoiDistrict;

    @Column(name = "date_envoi_district")
    private Instant dateEnvoiDistrict;

    @Column(name = "code_district")
    private String codeDistrict;

    @Column(name = "code_type_structure")
    private String codeTypeStructure;



    @Column(name = "est_gratuit")
    private Boolean estGratuit;

    @Column(name = "id_user_intervention_district")
    private Long idUserInterventionDistrict;

    @Column(name = "date_intervention_district")
    private Instant dateInterventionDistrict;

    // jhipster-needle-entity-add-field - JHipster will add fields here
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public FactureGlobale code(String code) {
        this.code = code;
        return this;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getNumero() {
        return numero;
    }

    public FactureGlobale numero(String numero) {
        this.numero = numero;
        return this;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public Long getInsertUserId() {
        return insertUserId;
    }

    public FactureGlobale insertUserId(Long insertUserId) {
        this.insertUserId = insertUserId;
        return this;
    }

    public void setInsertUserId(Long insertUserId) {
        this.insertUserId = insertUserId;
    }

    public Long getUpdateUserId() {
        return updateUserId;
    }

    public FactureGlobale updateUserId(Long updateUserId) {
        this.updateUserId = updateUserId;
        return this;
    }

    public void setUpdateUserId(Long updateUserId) {
        this.updateUserId = updateUserId;
    }

    public Long getVersion() {
        return version;
    }

    public FactureGlobale version(Long version) {
        this.version = version;
        return this;
    }

    public void setVersion(Long version) {
        this.version = version;
    }

    public Double getMontant() {
        return montant;
    }

    public FactureGlobale montant(Double montant) {
        this.montant = montant;
        return this;
    }

    public void setMontant(Double montant) {
        this.montant = montant;
    }

    public LocalDate getDateDebut() {
        return dateDebut;
    }

    public FactureGlobale dateDebut(LocalDate dateDebut) {
        this.dateDebut = dateDebut;
        return this;
    }
    public Boolean getEstGratuit() {
        return estGratuit;
    }

    public void setEstGratuit(Boolean estGratuit) {
        this.estGratuit = estGratuit;
    }

    public void setDateDebut(LocalDate dateDebut) {
        this.dateDebut = dateDebut;
    }

    public LocalDate getDateFin() {
        return dateFin;
    }

    public FactureGlobale dateFin(LocalDate dateFin) {
        this.dateFin = dateFin;
        return this;
    }

    public void setDateFin(LocalDate dateFin) {
        this.dateFin = dateFin;
    }

    public Long getPrestataireId() {
        return prestataireId;
    }

    public FactureGlobale prestataireId(Long prestataireId) {
        this.prestataireId = prestataireId;
        return this;
    }

    public void setPrestataireId(Long prestataireId) {
        this.prestataireId = prestataireId;
    }

    public Long getAssureurId() {
        return assureurId;
    }

    public FactureGlobale assureurId(Long assureurId) {
        this.assureurId = assureurId;
        return this;
    }

    public void setAssureurId(Long assureurId) {
        this.assureurId = assureurId;
    }

    public Integer getNbrFacturesIndiv() {
        return nbrFacturesIndiv;
    }

    public FactureGlobale nbrFacturesIndiv(Integer nbrFacturesIndiv) {
        this.nbrFacturesIndiv = nbrFacturesIndiv;
        return this;
    }

    public void setNbrFacturesIndiv(Integer nbrFacturesIndiv) {
        this.nbrFacturesIndiv = nbrFacturesIndiv;
    }

    public String getDescription() {
        return description;
    }

    public FactureGlobale description(String description) {
        this.description = description;
        return this;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public EtatFactureGlobale getEtat() {
        return etat;
    }

    public FactureGlobale etat(EtatFactureGlobale etat) {
        this.etat = etat;
        return this;
    }

    public void setEtat(EtatFactureGlobale etat) {
        this.etat = etat;
    }

    public Integer getNbrPatient() {
        return nbrPatient;
    }

    public FactureGlobale nbrPatient(Integer nbrPatient) {
        this.nbrPatient = nbrPatient;
        return this;
    }

    public void setNbrPatient(Integer nbrPatient) {
        this.nbrPatient = nbrPatient;
    }

    public Double getTiersPayant() {
        return tiersPayant;
    }

    public FactureGlobale tiersPayant(Double tiersPayant) {
        this.tiersPayant = tiersPayant;
        return this;
    }

    public void setTiersPayant(Double tiersPayant) {
        this.tiersPayant = tiersPayant;
    }

    public Double getTicketModerateur() {
        return ticketModerateur;
    }

    public FactureGlobale ticketModerateur(Double ticketModerateur) {
        this.ticketModerateur = ticketModerateur;
        return this;
    }

    public void setTicketModerateur(Double ticketModerateur) {
        this.ticketModerateur = ticketModerateur;
    }

    public Long getTypeBeneficiaireId() {
        return typeBeneficiaireId;
    }

    public FactureGlobale typeBeneficiaireId(Long typeBeneficiaireId) {
        this.typeBeneficiaireId = typeBeneficiaireId;
        return this;
    }

    public void setTypeBeneficiaireId(Long typeBeneficiaireId) {
        this.typeBeneficiaireId = typeBeneficiaireId;
    }

    public Instant getInsertDate() {
        return insertDate;
    }

    public FactureGlobale insertDate(Instant insertDate) {
        this.insertDate = insertDate;
        return this;
    }

    public void setInsertDate(Instant insertDate) {
        this.insertDate = insertDate;
    }

    public Instant getUpdateDate() {
        return updateDate;
    }

    public FactureGlobale updateDate(Instant updateDate) {
        this.updateDate = updateDate;
        return this;
    }

    public void setUpdateDate(Instant updateDate) {
        this.updateDate = updateDate;
    }

    public Instant getDateEmission() {
        return dateEmission;
    }

    public FactureGlobale dateEmission(Instant dateEmission) {
        this.dateEmission = dateEmission;
        return this;
    }

    public void setDateEmission(Instant dateEmission) {
        this.dateEmission = dateEmission;
    }

    public Instant getDateReception() {
        return dateReception;
    }

    public FactureGlobale dateReception(Instant dateReception) {
        this.dateReception = dateReception;
        return this;
    }

    public void setDateReception(Instant dateReception) {
        this.dateReception = dateReception;
    }

    public Long getTypeStructureId() {
        return typeStructureId;
    }

    public FactureGlobale typeStructureId(Long typeStructureId) {
        this.typeStructureId = typeStructureId;
        return this;
    }

    public void setTypeStructureId(Long typeStructureId) {
        this.typeStructureId = typeStructureId;
    }

    public Long getRegionId() {
        return regionId;
    }

    public FactureGlobale regionId(Long regionId) {
        this.regionId = regionId;
        return this;
    }

    public void setRegionId(Long regionId) {
        this.regionId = regionId;
    }

    public Long getDepartementId() {
        return departementId;
    }

    public FactureGlobale departementId(Long departementId) {
        this.departementId = departementId;
        return this;
    }

    public void setDepartementId(Long departementId) {
        this.departementId = departementId;
    }

    public Long getCommuneId() {
        return communeId;
    }

    public FactureGlobale communeId(Long communeId) {
        this.communeId = communeId;
        return this;
    }

    public void setCommuneId(Long communeId) {
        this.communeId = communeId;
    }

    public String getCodeDistrict() {
        return codeDistrict;
    }

    public FactureGlobale codeDistrict(String codeDistrict) {
        this.codeDistrict = codeDistrict;
        return this;
    }

    public void setCodeDistrict(String codeDistrict) {
        this.codeDistrict = codeDistrict;
    }



    public String getCodeTypeStructure() {
        return codeTypeStructure;
    }

    public void setCodeTypeStructure(String codeTypeStructure) {
        this.codeTypeStructure = codeTypeStructure;
    }

    public Long getIdUserInterventionDistrict() {
        return idUserInterventionDistrict;
    }

    public FactureGlobale idUserInterventionDistrict(Long idUserInterventionDistrict) {
        this.idUserInterventionDistrict = idUserInterventionDistrict;
        return this;
    }

    public void setIdUserInterventionDistrict(Long idUserInterventionDistrict) {
        this.idUserInterventionDistrict = idUserInterventionDistrict;
    }

    public Instant getDateInterventionDistrict() {
        return dateInterventionDistrict;
    }

    public FactureGlobale dateInterventionDistrict(Instant dateInterventionDistrict) {
        this.dateInterventionDistrict = dateInterventionDistrict;
        return this;
    }

    public void setDateInterventionDistrict(Instant dateInterventionDistrict) {
        this.dateInterventionDistrict = dateInterventionDistrict;
    }

    /////////////////////////////////////

    public Long getIdUserEnvoiDistrict() {
        return idUserEnvoiDistrict;
    }

    public FactureGlobale idUserEnvoiDistrict(Long idUserEnvoiDistrict) {
        this.idUserEnvoiDistrict = idUserEnvoiDistrict;
        return this;
    }

    public void setIdUserEnvoiDistrict(Long idUserEnvoiDistrict) {
        this.idUserEnvoiDistrict = idUserEnvoiDistrict;
    }

    public Instant getDateEnvoiDistrict() {
        return dateEnvoiDistrict;
    }

    public FactureGlobale dateEnvoiDistrict(Instant dateEnvoiDistrict) {
        this.dateEnvoiDistrict = dateEnvoiDistrict;
        return this;
    }

    public void setDateEnvoiDistrict(Instant dateEnvoiDistrict) {
        this.dateEnvoiDistrict = dateEnvoiDistrict;
    }
    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof FactureGlobale)) {
            return false;
        }
        return id != null && id.equals(((FactureGlobale) o).id);
    }

    @Override
    public int hashCode() {
        return 31;
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "FactureGlobale{" +
            "id=" + getId() +
            ", code='" + getCode() + "'" +
            ", numero='" + getNumero() + "'" +
            ", insertUserId=" + getInsertUserId() +
            ", updateUserId=" + getUpdateUserId() +
            ", version=" + getVersion() +
            ", montant=" + getMontant() +
            ", dateDebut='" + getDateDebut() + "'" +
            ", dateFin='" + getDateFin() + "'" +
            ", prestataireId=" + getPrestataireId() +
            ", assureurId=" + getAssureurId() +
            ", nbrFacturesIndiv=" + getNbrFacturesIndiv() +
            ", description='" + getDescription() + "'" +
            ", etat='" + getEtat() + "'" +
            ", nbrPatient=" + getNbrPatient() +
            ", tiersPayant=" + getTiersPayant() +
            ", ticketModerateur=" + getTicketModerateur() +
            ", typeBeneficiaireId=" + getTypeBeneficiaireId() +
            ", insertDate='" + getInsertDate() + "'" +
            ", updateDate='" + getUpdateDate() + "'" +
            ", dateEmission='" + getDateEmission() + "'" +
            ", dateReception='" + getDateReception() + "'" +
            ", typeStructureId=" + getTypeStructureId() +
            ", regionId=" + getRegionId() +
            ", departementId=" + getDepartementId() +
            ", communeId=" + getCommuneId() +
            ", codeDistrict='" + getCodeDistrict() + "'" +
            ", codeTypeStructure='" + getCodeTypeStructure() + "'" +
            ", idUserInterventionDistrict=" + getIdUserInterventionDistrict() +
            ", dateInterventionDistrict='" + getDateInterventionDistrict() + "'" +
            "}";
    }
}
