package sn.cmu.sitfac.service.dto;
import java.io.Serializable;
import java.util.Objects;
import sn.cmu.sitfac.domain.enumeration.EtatFactureIndiv;

/**
 * A DTO for the LogTraitementFactIndiv entity.
 */
public class LogTraitementFactIndivDTO implements Serializable {

    private Long id;

    private Long assureurId;

    private Long prestataireId;

    private String commentaire;

    private EtatFactureIndiv etat;


    private Long factureIndividuelId;

    private Long factureGlobaleId;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getAssureurId() {
        return assureurId;
    }

    public void setAssureurId(Long assureurId) {
        this.assureurId = assureurId;
    }

    public Long getPrestataireId() {
        return prestataireId;
    }

    public void setPrestataireId(Long prestataireId) {
        this.prestataireId = prestataireId;
    }

    public String getCommentaire() {
        return commentaire;
    }

    public void setCommentaire(String commentaire) {
        this.commentaire = commentaire;
    }

    public EtatFactureIndiv getEtat() {
        return etat;
    }

    public void setEtat(EtatFactureIndiv etat) {
        this.etat = etat;
    }

    public Long getFactureIndividuelId() {
        return factureIndividuelId;
    }

    public void setFactureIndividuelId(Long factureIndividuelId) {
        this.factureIndividuelId = factureIndividuelId;
    }

    public Long getFactureGlobaleId() {
        return factureGlobaleId;
    }

    public void setFactureGlobaleId(Long factureGlobaleId) {
        this.factureGlobaleId = factureGlobaleId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        LogTraitementFactIndivDTO logTraitementFactIndivDTO = (LogTraitementFactIndivDTO) o;
        if (logTraitementFactIndivDTO.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), logTraitementFactIndivDTO.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return "LogTraitementFactIndivDTO{" +
            "id=" + getId() +
            ", assureurId=" + getAssureurId() +
            ", prestataireId=" + getPrestataireId() +
            ", commentaire='" + getCommentaire() + "'" +
            ", etat='" + getEtat() + "'" +
            ", factureIndividuel=" + getFactureIndividuelId() +
            ", factureGlobale=" + getFactureGlobaleId() +
            "}";
    }
}
