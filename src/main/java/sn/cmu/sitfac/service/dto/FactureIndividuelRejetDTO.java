package sn.cmu.sitfac.service.dto;
import java.time.LocalDate;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the FactureIndividuelRejet entity.
 */
public class FactureIndividuelRejetDTO implements Serializable {

    private Long id;

    private String commentaire;

    private LocalDate dateRejet;


    private FactureIndividuelDTO factureIndividuel;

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

    public LocalDate getDateRejet() {
        return dateRejet;
    }

    public void setDateRejet(LocalDate dateRejet) {
        this.dateRejet = dateRejet;
    }

    
    
    public FactureIndividuelDTO getFactureIndividuel() {
		return factureIndividuel;
	}

	public void setFactureIndividuel(FactureIndividuelDTO factureIndividuel) {
		this.factureIndividuel = factureIndividuel;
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

        FactureIndividuelRejetDTO factureIndividuelRejetDTO = (FactureIndividuelRejetDTO) o;
        if (factureIndividuelRejetDTO.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), factureIndividuelRejetDTO.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return "FactureIndividuelRejetDTO{" +
            "id=" + getId() +
            ", commentaire='" + getCommentaire() + "'" +
            ", dateRejet='" + getDateRejet() + "'" +
            ", factureIndividuel=" + getFactureIndividuel() +
            ", motifRejetFacture=" + getMotifRejetFacture() +
            "}";
    }
}
