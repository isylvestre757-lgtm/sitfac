package sn.cmu.sitfac.service.dto;

import java.time.Instant;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the OrdonnanceTraitement entity.
 */
public class OrdonnanceTraitementDTO implements Serializable {

    private Long id;

    private Long prestataireId;

    private PrestataireDTO prestataire;

    private Double prix;

    private Long userInsertId;

    private Double taux;

    private Double ticketModerateur;

    private Double tiersPayant;

    private Double quantiteFournie;

    private Instant dateTraitement;

    private Long prestationMedicamentId;

    private Long assureurId;

    private OrdonnanceDTO ordonnance;

    public Long getId() {
        return id;
    }

    public PrestataireDTO getPrestataire() {
        return prestataire;
    }

    public void setPrestataire(PrestataireDTO prestataire) {
        this.prestataire = prestataire;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getPrestataireId() {
        return prestataireId;
    }

    public void setPrestataireId(Long prestataireId) {
        this.prestataireId = prestataireId;
    }

    public Double getPrix() {
        return prix;
    }

    public void setPrix(Double prix) {
        this.prix = prix;
    }

    public Long getUserInsertId() {
        return userInsertId;
    }

    public void setUserInsertId(Long userInsertId) {
        this.userInsertId = userInsertId;
    }

    public Double getTaux() {
        return taux;
    }

    public void setTaux(Double taux) {
        this.taux = taux;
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

    public Double getQuantiteFournie() {
        return quantiteFournie;
    }

    public void setQuantiteFournie(Double quantiteFournie) {
        this.quantiteFournie = quantiteFournie;
    }

    public Instant getDateTraitement() {
        return dateTraitement;
    }

    public void setDateTraitement(Instant dateTraitement) {
        this.dateTraitement = dateTraitement;
    }

    public Long getPrestationMedicamentId() {
        return prestationMedicamentId;
    }

    public void setPrestationMedicamentId(Long prestationMedicamentId) {
        this.prestationMedicamentId = prestationMedicamentId;
    }

    public Long getAssureurId() {
        return assureurId;
    }

    public void setAssureurId(Long assureurId) {
        this.assureurId = assureurId;
    }

    

    public OrdonnanceDTO getOrdonnance() {
		return ordonnance;
	}

	public void setOrdonnance(OrdonnanceDTO ordonnance) {
		this.ordonnance = ordonnance;
	}

	@Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        OrdonnanceTraitementDTO ordonnanceTraitementDTO = (OrdonnanceTraitementDTO) o;
        if (ordonnanceTraitementDTO.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), ordonnanceTraitementDTO.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return "OrdonnanceTraitementDTO{" +
            "id=" + getId() +
            ", prestataireId=" + getPrestataireId() +
            ", prix=" + getPrix() +
            ", userInsertId=" + getUserInsertId() +
            ", taux=" + getTaux() +
            ", ticketModerateur=" + getTicketModerateur() +
            ", tiersPayant=" + getTiersPayant() +
            ", quantiteFournie=" + getQuantiteFournie() +
            ", dateTraitement='" + getDateTraitement() + "'" +
            ", prestationMedicamentId=" + getPrestationMedicamentId() +
            ", assureurId=" + getAssureurId() +
            ", ordonnance=" + getOrdonnance() +
            "}";
    }
}
