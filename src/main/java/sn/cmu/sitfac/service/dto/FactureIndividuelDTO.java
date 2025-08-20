package sn.cmu.sitfac.service.dto;

import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;
import java.time.LocalDate;

import javax.persistence.Column;
import javax.validation.constraints.NotNull;

import sn.cmu.sitfac.domain.enumeration.EtatFactureIndiv;
import sn.cmu.sitfac.domain.enumeration.NatureFacture;
import sn.cmu.sitfac.domain.enumeration.TypeFacturation;

/**
 * A DTO for the FactureIndividuel entity.
 */
public class FactureIndividuelDTO implements Serializable {

    private Long id;

    @NotNull
    private String numero;

    private Instant insertDate;

    private Instant updateDate;

    private Long insertUserId;

    private Long updateUserId;

    private Long version;

    private String modeIdentification;

    private String typePiece;

    private String nimeroPiece;

    private Instant dateEmission;

    private Instant dateReception;

    private Double montant;

    private Long personnePhysiqueId;

    private PersonnePhysiqueDTO personnePhysique;

    private String codeBeneficiaire;

    private PrestataireDTO prestataire;

    private Long prestataireId;

    private Long pointPrestationId;

    private Long assureurId;

    private MutuelleDTO assureur;

    private Long serviceId;

    private String accompagnantNom;

    private String accompagnantPrenom;

    private String accompagnantCni;

    private String accompagnantRelation;

    private String accompagnantTel;

    private String serviceTraitant;

    private String medecinTraitant;

    private Double ticketModerateur;

    private Double tiersPayant;

    private NatureFacture natureFacture;

    private String dataObject;

    private EtatFactureIndiv etat;

    private Boolean isAccepted;

    private Long typeBeneficiaireId;

    private TypeBeneficiaireDTO typeBeneficiaire;

    private Long catTypeBeneficiaireId;

    private CategorieTBDTO catTypeBeneficiaire;

    private AdhesionDTO adhesion;

    private LocalDate datePrestation;

    private ServicesDTO services;

    private PrestataireSoinsDTO prestataireSoins;

    // abalde
    private String provenance;

    private TypeFacturation typeFacturation;

    private Boolean isCorrected;
    private Boolean estGratuit;

    private String numeroOrdrePatient;

    private Long idTypeStructure;

    private Long idRegion;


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

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public Long getInsertUserId() {
        return insertUserId;
    }

    public void setInsertUserId(Long insertUserId) {
        this.insertUserId = insertUserId;
    }

    public Long getUpdateUserId() {
        return updateUserId;
    }

    public void setUpdateUserId(Long updateUserId) {
        this.updateUserId = updateUserId;
    }

    public Long getVersion() {
        return version;
    }

    public void setVersion(Long version) {
        this.version = version;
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

    public String getNimeroPiece() {
        return nimeroPiece;
    }

    

    public Long getCatTypeBeneficiaireId() {
        return catTypeBeneficiaireId;
    }

    public void setCatTypeBeneficiaireId(Long catTypeBeneficiaireId) {
        this.catTypeBeneficiaireId = catTypeBeneficiaireId;
    }

    public CategorieTBDTO getCatTypeBeneficiaire() {
        return catTypeBeneficiaire;
    }

    public void setCatTypeBeneficiaire(CategorieTBDTO catTypeBeneficiaire) {
        this.catTypeBeneficiaire = catTypeBeneficiaire;
    }

    public void setNimeroPiece(String nimeroPiece) {
        this.nimeroPiece = nimeroPiece;
    }

    public Double getMontant() {
        return montant;
    }

    public void setMontant(Double montant) {
        this.montant = montant;
    }

    public Long getPersonnePhysiqueId() {
        return personnePhysiqueId;
    }

    public void setPersonnePhysiqueId(Long personnePhysiqueId) {
        this.personnePhysiqueId = personnePhysiqueId;
    }

    public PrestataireDTO getPrestataire() {
        return prestataire;
    }

    public void setPrestataire(PrestataireDTO prestataire) {
        this.prestataire = prestataire;
    }

    public Long getPointPrestationId() {
        return pointPrestationId;
    }

    public void setPointPrestationId(Long pointPrestationId) {
        this.pointPrestationId = pointPrestationId;
    }

    public Long getAssureurId() {
        return assureurId;
    }

    public void setAssureurId(Long assureurId) {
        this.assureurId = assureurId;
    }

    public Long getServiceId() {
        return serviceId;
    }

    public void setServiceId(Long serviceId) {
        this.serviceId = serviceId;
    }

    public String getAccompagnantNom() {
        return accompagnantNom;
    }

    public void setAccompagnantNom(String accompagnantNom) {
        this.accompagnantNom = accompagnantNom;
    }

    public String getAccompagnantPrenom() {
        return accompagnantPrenom;
    }

    public void setAccompagnantPrenom(String accompagnantPrenom) {
        this.accompagnantPrenom = accompagnantPrenom;
    }

    public String getAccompagnantCni() {
        return accompagnantCni;
    }

    public void setAccompagnantCni(String accompagnantCni) {
        this.accompagnantCni = accompagnantCni;
    }

    public String getAccompagnantRelation() {
        return accompagnantRelation;
    }

    public void setAccompagnantRelation(String accompagnantRelation) {
        this.accompagnantRelation = accompagnantRelation;
    }

    public String getAccompagnantTel() {
        return accompagnantTel;
    }

    public void setAccompagnantTel(String accompagnantTel) {
        this.accompagnantTel = accompagnantTel;
    }

    public String getServiceTraitant() {
        return serviceTraitant;
    }

    public void setServiceTraitant(String serviceTraitant) {
        this.serviceTraitant = serviceTraitant;
    }

    public String getMedecinTraitant() {
        return medecinTraitant;
    }

    public void setMedecinTraitant(String medecinTraitant) {
        this.medecinTraitant = medecinTraitant;
    }

    public Double getTicketModerateur() {
        return ticketModerateur;
    }

    public void setTicketModerateur(Double ticketModerateur) {
        this.ticketModerateur = ticketModerateur;
    }

    public Double getTiersPayant() {
        return tiersPayant;
    }

    public void setTiersPayant(Double tiersPayant) {
        this.tiersPayant = tiersPayant;
    }

    public NatureFacture getNatureFacture() {
        return natureFacture;
    }

    public void setNatureFacture(NatureFacture natureFacture) {
        this.natureFacture = natureFacture;
    }

    public String getDataObject() {
        return dataObject;
    }

    public void setDataObject(String dataObject) {
        this.dataObject = dataObject;
    }

    public EtatFactureIndiv getEtat() {
        return etat;
    }

    public void setEtat(EtatFactureIndiv etat) {
        this.etat = etat;
    }

    public Boolean isIsAccepted() {
        return isAccepted;
    }

    public void setIsAccepted(Boolean isAccepted) {
        this.isAccepted = isAccepted;
    }

    public Long getTypeBeneficiaireId() {
        return typeBeneficiaireId;
    }

    public void setTypeBeneficiaireId(Long typeBeneficiaireId) {
        this.typeBeneficiaireId = typeBeneficiaireId;
    }

    public Long getPrestataireId() {
        return prestataireId;
    }

    public void setPrestataireId(Long prestataireId) {
        this.prestataireId = prestataireId;
    }

    public MutuelleDTO getAssureur() {
        return assureur;
    }

    public void setAssureur(MutuelleDTO assureur) {
        this.assureur = assureur;
    }

    public TypeBeneficiaireDTO getTypeBeneficiaire() {
        return typeBeneficiaire;
    }

    public void setTypeBeneficiaire(TypeBeneficiaireDTO typeBeneficiaire) {
        this.typeBeneficiaire = typeBeneficiaire;
    }

    public Instant getInsertDate() {
        return insertDate;
    }

    public void setInsertDate(Instant insertDate) {
        this.insertDate = insertDate;
    }

    public Instant getUpdateDate() {
        return updateDate;
    }

    public void setUpdateDate(Instant updateDate) {
        this.updateDate = updateDate;
    }

    public Instant getDateEmission() {
        return dateEmission;
    }

    public void setDateEmission(Instant dateEmission) {
        this.dateEmission = dateEmission;
    }

    public Instant getDateReception() {
        return dateReception;
    }

    public void setDateReception(Instant dateReception) {
        this.dateReception = dateReception;
    }

    public Boolean getIsAccepted() {
        return isAccepted;
    }

    public AdhesionDTO getAdhesion() {
        return adhesion;
    }

    public void setAdhesion(AdhesionDTO adhesion) {
        this.adhesion = adhesion;
    }

    public String getCodeBeneficiaire() {
        return codeBeneficiaire;
    }

    public void setCodeBeneficiaire(String codeBeneficiaire) {
        this.codeBeneficiaire = codeBeneficiaire;
    }

/**
     * @return the personnePhysique
     */
    public PersonnePhysiqueDTO getPersonnePhysique() {
        return personnePhysique;
    }

    /**
     * @param personnePhysique the personnePhysique to set
     */
    public void setPersonnePhysique(PersonnePhysiqueDTO personnePhysique) {
        this.personnePhysique = personnePhysique;
    }

    public LocalDate getDatePrestation() {
        return datePrestation;
    }

    public void setDatePrestation(LocalDate datePrestation) {
        this.datePrestation = datePrestation;
    }

    public ServicesDTO getServices() {
        return this.services;
    }

    public void setServices(ServicesDTO services) {
        this.services = services;
    }

    public PrestataireSoinsDTO getPrestataireSoins() {
        return this.prestataireSoins;
    }

    public void setPrestataireSoins(PrestataireSoinsDTO prestataireSoins) {
        this.prestataireSoins = prestataireSoins;
    }

    public String getProvenance() {
        return provenance;
    }

    public void setProvenance(String provenance) {
        this.provenance = provenance;
    }

    public TypeFacturation getTypeFacturation() {
        return typeFacturation;
    }

    public void setTypeFacturation(TypeFacturation typeFacturation) {
        this.typeFacturation = typeFacturation;
    }

    public Boolean isIsCorrected() {
        return isCorrected;
    }

    public void setIsCorrected(Boolean isCorrected) {
        this.isCorrected = isCorrected;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        FactureIndividuelDTO factureIndividuelDTO = (FactureIndividuelDTO) o;
        if (factureIndividuelDTO.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), factureIndividuelDTO.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return "FactureIndividuelDTO [accompagnantCni=" + accompagnantCni + ", accompagnantNom=" + accompagnantNom
                + ", accompagnantPrenom=" + accompagnantPrenom + ", accompagnantRelation=" + accompagnantRelation
                + ", accompagnantTel=" + accompagnantTel + ", adhesion=" + adhesion + ", assureur=" + assureur
                + ", assureurId=" + assureurId + ", dataObject=" + dataObject + ", dateEmission=" + dateEmission
                + ", dateReception=" + dateReception + ", etat=" + etat + ", id=" + id + ", insertDate=" + insertDate
                + ", insertUserId=" + insertUserId + ", isAccepted=" + isAccepted + ", modeIdentification="
                + modeIdentification + ", montant=" + montant + ", natureFacture=" + natureFacture + ", nimeroPiece="
                + nimeroPiece + ", numero=" + numero + ", personnePhysiqueId=" + personnePhysiqueId
                + ", personnePhysique=" + getPersonnePhysique()
                + ", pointPrestationId=" + pointPrestationId + ", prestataire=" + prestataire + ", prestataireId="
                + prestataireId + ", serviceId=" + serviceId + ", serviceTraitant=" + serviceTraitant
                + ", medecinTraitant=" + medecinTraitant
                + ", ticketModerateur=" + ticketModerateur + ", tiersPayant=" + tiersPayant + ", typeBeneficiaire="
                + typeBeneficiaire + ", typeBeneficiaireId=" + typeBeneficiaireId + ", typePiece=" + typePiece
                + ", updateDate=" + updateDate + ", updateUserId=" + updateUserId + ", version=" + version
                + ", datePrestation=" + datePrestation + ", typeFacturation=" + typeFacturation
                + ", Proveance=" + provenance
                + ", isCorrected=" + isIsCorrected() + "]";
    }

}
