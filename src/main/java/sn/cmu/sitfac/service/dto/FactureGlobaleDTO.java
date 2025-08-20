package sn.cmu.sitfac.service.dto;
import java.io.Serializable;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

import javax.validation.constraints.NotNull;

import sn.cmu.sitfac.domain.enumeration.EtatFactureGlobale;

/**
 * A DTO for the FactureGlobale entity.
 */
public class FactureGlobaleDTO implements Serializable {

    private Long id;

    @NotNull
    private String code;

    @NotNull
    private String numero;

    private Instant insertDate;

    private Instant updateDate;

    private Long insertUserId;

    private Long updateUserId;

    private Long version;

    private Instant dateEmission;

    private Instant dateReception;

    private Double montant;

    private LocalDate dateDebut;

    private LocalDate dateFin;

    private List<FactureIndividuelDTO> listFacturesIndivs;

	private Long prestataireId;

    private Long assureurId;

    private PrestataireDTO prestataire;

    private MutuelleDTO assureur;


    @NotNull
    private Integer nbrFacturesIndiv;

    private String description;

    private EtatFactureGlobale etat;

    private Integer nbrPatient;

    private Double tiersPayant;

    private Double ticketModerateur;

    private Long typeBeneficiaireId;

    private TypeBeneficiaireDTO typeBeneficiaire;

    private Long typeStructureId;

    private Long regionId;

    private Long departementId;


    private String codeStructure;
    private String typeStructure;

    private Long communeId;

    private String codeDistrict;

    private String codeTypeStructure;

    private Long idUserInterventionDistrict;

    private Instant dateInterventionDistrict;

    private Long idUserEnvoiDistrict;

    private Instant dateEnvoiDistrict;
    private Boolean estGratuit;

    public Boolean getEstGratuit() {
        return estGratuit;
    }

    public void setEstGratuit(Boolean estGratuit) {
        this.estGratuit = estGratuit;
    }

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

	public Double getMontant() {
        return montant;
    }

    public void setMontant(Double montant) {
        this.montant = montant;
    }

    public LocalDate getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(LocalDate dateDebut) {
        this.dateDebut = dateDebut;
    }

    public LocalDate getDateFin() {
        return dateFin;
    }

    public void setDateFin(LocalDate dateFin) {
        this.dateFin = dateFin;
    }

    public Long getPrestataireId() {
        return prestataireId;
    }

    public void setPrestataireId(Long prestataireId) {
        this.prestataireId = prestataireId;
    }

    public Long getAssureurId() {
        return assureurId;
    }

    public void setAssureurId(Long assureurId) {
        this.assureurId = assureurId;
    }

    public Integer getNbrFacturesIndiv() {
        return nbrFacturesIndiv;
    }

    public void setNbrFacturesIndiv(Integer nbrFacturesIndiv) {
        this.nbrFacturesIndiv = nbrFacturesIndiv;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public EtatFactureGlobale getEtat() {
        return etat;
    }

    public void setEtat(EtatFactureGlobale etat) {
        this.etat = etat;
    }

    public Integer getNbrPatient() {
        return nbrPatient;
    }

    public void setNbrPatient(Integer nbrPatient) {
        this.nbrPatient = nbrPatient;
    }

    public Double getTiersPayant() {
        return tiersPayant;
    }

    public void setTiersPayant(Double tiersPayant) {
        this.tiersPayant = tiersPayant;
    }

    public Double getTicketModerateur() {
        return ticketModerateur;
    }

    public void setTicketModerateur(Double ticketModerateur) {
        this.ticketModerateur = ticketModerateur;
    }

    public Long getTypeBeneficiaireId() {
        return typeBeneficiaireId;
    }

    public void setTypeBeneficiaireId(Long typeBeneficiaireId) {
        this.typeBeneficiaireId = typeBeneficiaireId;
    }



    public TypeBeneficiaireDTO getTypeBeneficiaire() {
		return typeBeneficiaire;
	}

	public void setTypeBeneficiaire(TypeBeneficiaireDTO typeBeneficiaire) {
		this.typeBeneficiaire = typeBeneficiaire;
	}

	public PrestataireDTO getPrestataire() {
		return prestataire;
	}

	public void setPrestataire(PrestataireDTO prestataire) {
		this.prestataire = prestataire;
	}

	public MutuelleDTO getAssureur() {
		return assureur;
	}

	public void setAssureur(MutuelleDTO assureur) {
		this.assureur = assureur;
	}





	public List<FactureIndividuelDTO> getListFacturesIndivs() {
		return listFacturesIndivs;
	}

	public void setListFacturesIndivs(List<FactureIndividuelDTO> listFacturesIndivs) {
		this.listFacturesIndivs = listFacturesIndivs;
    }

    public String getCodeDistrict() {
        return codeDistrict;
    }

    public void setCodeDistrict(String codeDistrict) {
        this.codeDistrict = codeDistrict;
    }

    public Long getIdUserInterventionDistrict() {
        return idUserInterventionDistrict;
    }

    public void setIdUserInterventionDistrict(Long idUserInterventionDistrict) {
        this.idUserInterventionDistrict = idUserInterventionDistrict;
    }

    public Instant getDateInterventionDistrict() {
        return dateInterventionDistrict;
    }

    public void setDateInterventionDistrict(Instant dateInterventionDistrict) {
        this.dateInterventionDistrict = dateInterventionDistrict;
    }

    ////////////////////////////
    public Long getIdUserEnvoiDistrict() {
        return idUserEnvoiDistrict;
    }

    public void setIdUserEnvoiDistrict(Long idUserEnvoiDistrict) {
        this.idUserEnvoiDistrict = idUserEnvoiDistrict;
    }

    public Instant getDateEnvoiDistrict() {
        return dateEnvoiDistrict;
    }

    public void setDateEnvoiDistrict(Instant dateEnvoiDistrict) {
        this.dateEnvoiDistrict = dateEnvoiDistrict;
    }

    public String getCodeStructure() {
        return codeStructure;
    }

    public void setCodeStructure(String codeStructure) {
        this.codeStructure = codeStructure;
    }

    public String getTypeStructure() {
        return typeStructure;
    }

    public void setTypeStructure(String typeStructure) {
        this.typeStructure = typeStructure;
    }

    public String getCodeTypeStructure() {
        return codeTypeStructure;
    }

    public void setCodeTypeStructure(String codeTypeStructure) {
        this.codeTypeStructure = codeTypeStructure;
    }




	@Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        FactureGlobaleDTO factureGlobaleDTO = (FactureGlobaleDTO) o;
        if (factureGlobaleDTO.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), factureGlobaleDTO.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }



    public Long getTypeStructureId() {
        return typeStructureId;
    }

    public void setTypeStructureId(Long typeStructureId) {
        this.typeStructureId = typeStructureId;
    }

    public Long getRegionId() {
        return regionId;
    }

    public void setRegionId(Long regionId) {
        this.regionId = regionId;
    }

    public Long getDepartementId() {
        return departementId;
    }

    public void setDepartementId(Long departementId) {
        this.departementId = departementId;
    }

    public Long getCommuneId() {
        return communeId;
    }

    public void setCommuneId(Long communeId) {
        this.communeId = communeId;
    }

    @Override
    public String toString() {
        return "FactureGlobaleDTO{" +
            "id=" + getId() +
            ", code='" + getCode() + "'" +
            ", numero='" + getNumero() + "'" +
            ", insertDate='" + getInsertDate() + "'" +
            ", updateDate='" + getUpdateDate() + "'" +
            ", insertUserId=" + getInsertUserId() +
            ", updateUserId=" + getUpdateUserId() +
            ", version=" + getVersion() +
            ", dateEmission='" + getDateEmission() + "'" +
            ", dateReception='" + getDateReception() + "'" +
            ", montant=" + getMontant() +
            ", dateDebut='" + getDateDebut() + "'" +
            ", dateFin='" + getDateFin() + "'" +
            ", regionId=" + getRegionId() +
            ", prestataireId=" + getPrestataireId() +
            ", codeDistrict=" + getCodeDistrict() +
            ", codeTypeStructure=" + getTypeStructure() +
            ", assureurId=" + getAssureurId() +
            ", nbrFacturesIndiv=" + getNbrFacturesIndiv() +
            ", description='" + getDescription() + "'" +
            ", etat='" + getEtat() + "'" +
            ", nbrPatient=" + getNbrPatient() +
            ", tiersPayant=" + getTiersPayant() +
            ", ticketModerateur=" + getTicketModerateur() +
            ", typeBeneficiaireId=" + getTypeBeneficiaireId() +
            "}";
    }


}
