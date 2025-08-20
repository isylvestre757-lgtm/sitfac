package sn.cmu.sitfac.service.dto;
import java.time.Instant;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the FactureGlobaleRejet entity.
 */
public class FactureGlobaleRejetDTO implements Serializable {

    private Long id;

    private String commentaire;

    private Instant dateRejet;


    private FactureGlobaleDTO factureGlobale;

    private MotifRejetFactureDTO motifRejetFacture;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCommentaire() {
        return commentaire;
    }

    public void setCommentaire(String commentaire) {
        this.commentaire = commentaire;
    }

    public Instant getDateRejet() {
        return dateRejet;
    }

    public void setDateRejet(Instant dateRejet) {
        this.dateRejet = dateRejet;
    }

    
    
    public FactureGlobaleDTO getFactureGlobale() {
		return factureGlobale;
	}

	public void setFactureGlobale(FactureGlobaleDTO factureGlobale) {
		this.factureGlobale = factureGlobale;
	}

	public MotifRejetFactureDTO getMotifRejetFacture() {
		return motifRejetFacture;
	}

	public void setMotifRejetFacture(MotifRejetFactureDTO motifRejetFacture) {
		this.motifRejetFacture = motifRejetFacture;
	}

	@Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        FactureGlobaleRejetDTO factureGlobaleRejetDTO = (FactureGlobaleRejetDTO) o;
        if (factureGlobaleRejetDTO.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), factureGlobaleRejetDTO.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return "FactureGlobaleRejetDTO{" +
            "id=" + getId() +
            ", commentaire='" + getCommentaire() + "'" +
            ", dateRejet='" + getDateRejet() + "'" +
            ", factureGlobale=" + getFactureGlobale() +
            ", motifRejetFacture=" + getMotifRejetFacture() +
            "}";
    }
}
