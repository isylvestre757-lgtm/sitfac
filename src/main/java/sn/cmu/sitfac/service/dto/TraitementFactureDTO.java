package sn.cmu.sitfac.service.dto;
import java.time.Instant;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the TraitementFacture entity.
 */
public class TraitementFactureDTO implements Serializable {

    private Long id;

    private Long userId;

    private Instant dateTraitement;

    private String etatTraitement;

    private Double montant;

    private Double ticketModerateur;

    private Long assureId;

    private Long prestataireId;

    private String serviceTraitant;

    private Long assureurId;

    private String motif;

    private String commentaire;

    private String ina;

    private Double tiersPayant;

    private FactureGlobaleDTO factureGlobale;

    private FactureIndividuelDTO factureIndividuel;

    private AdhesionDTO adhesion;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Instant getDateTraitement() {
        return dateTraitement;
    }

    public void setDateTraitement(Instant dateTraitement) {
        this.dateTraitement = dateTraitement;
    }

    public String getEtatTraitement() {
        return etatTraitement;
    }

    public void setEtatTraitement(String etatTraitement) {
        this.etatTraitement = etatTraitement;
    }

    public Double getMontant() {
        return montant;
    }

    public void setMontant(Double montant) {
        this.montant = montant;
    }

    public Double getTicketModerateur() {
        return ticketModerateur;
    }

    public void setTicketModerateur(Double ticketModerateur) {
        this.ticketModerateur = ticketModerateur;
    }

   

    public Long getPrestataireId() {
        return prestataireId;
    }

    public void setPrestataireId(Long prestataireId) {
        this.prestataireId = prestataireId;
    }

    public String getServiceTraitant() {
        return serviceTraitant;
    }

    public void setServiceTraitant(String serviceTraitant) {
        this.serviceTraitant = serviceTraitant;
    }

    public Long getAssureurId() {
        return assureurId;
    }

    public void setAssureurId(Long assureurId) {
        this.assureurId = assureurId;
    }

    public String getMotif() {
        return motif;
    }

    public void setMotif(String motif) {
        this.motif = motif;
    }

    public String getCommentaire() {
        return commentaire;
    }

    public void setCommentaire(String commentaire) {
        this.commentaire = commentaire;
    }

    public String getIna() {
        return ina;
    }

    public void setIna(String ina) {
        this.ina = ina;
    }

    public Double getTiersPayant() {
        return tiersPayant;
    }

    public void setTiersPayant(Double tiersPayant) {
        this.tiersPayant = tiersPayant;
    }


    public FactureGlobaleDTO getFactureGlobale() {
		return factureGlobale;
	}

	public void setFactureGlobale(FactureGlobaleDTO factureGlobale) {
		this.factureGlobale = factureGlobale;
	}

	public FactureIndividuelDTO getFactureIndividuel() {
		return factureIndividuel;
	}

	public void setFactureIndividuel(FactureIndividuelDTO factureIndividuel) {
		this.factureIndividuel = factureIndividuel;
	}

    

	@Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        TraitementFactureDTO traitementFactureDTO = (TraitementFactureDTO) o;
        if (traitementFactureDTO.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), traitementFactureDTO.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return "TraitementFactureDTO{" +
            "id=" + getId() +
            ", userId=" + getUserId() +
            ", dateTraitement='" + getDateTraitement() + "'" +
            ", etatTraitement='" + getEtatTraitement() + "'" +
            ", montant=" + getMontant() +
            ", ticketModerateur=" + getTicketModerateur() +
            ", assureId=" + getAssureId() +
            ", prestataireId=" + getPrestataireId() +
            ", serviceTraitant='" + getServiceTraitant() + "'" +
            ", assureurId=" + getAssureurId() +
            ", commentaire='" + getCommentaire() + "'" +
            ", ina='" + getIna() + "'" +
            ", tiersPayant=" + getTiersPayant() +
            ", factureGlobale=" + getFactureGlobale() +
            ", factureIndividuel=" + getFactureIndividuel() +
            "}";
    }

    public AdhesionDTO getAdhesion() {
        return adhesion;
    }

    public void setAdhesion(AdhesionDTO adhesion) {
        this.adhesion = adhesion;
    }

    public Long getAssureId() {
        return assureId;
    }

    public void setAssureId(Long assureId) {
        this.assureId = assureId;
    }
}
