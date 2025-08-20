package sn.cmu.sitfac.domain;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import javax.persistence.*;

import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;

/**
 * A FactureGlobaleRejet.
 */
@Entity
@Table(name = "facture_globale_rejet")
public class FactureGlobaleRejet implements Serializable {

    private static final long serialVersionUID = 1L;
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "commentaire")
    private String commentaire;

    @Column(name = "date_rejet")
    private Instant dateRejet;

    @ManyToOne
    @JsonIgnoreProperties("factureGlobaleRejets")
    private FactureGlobale factureGlobale;

    @ManyToOne
    @JsonIgnoreProperties("factureGlobaleRejets")
    private MotifRejetFacture motifRejetFacture;

    // jhipster-needle-entity-add-field - JHipster will add fields here, do not remove
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCommentaire() {
        return commentaire;
    }

    public FactureGlobaleRejet commentaire(String commentaire) {
        this.commentaire = commentaire;
        return this;
    }

    public void setCommentaire(String commentaire) {
        this.commentaire = commentaire;
    }

    public Instant getDateRejet() {
        return dateRejet;
    }

    public FactureGlobaleRejet dateRejet(Instant dateRejet) {
        this.dateRejet = dateRejet;
        return this;
    }

    public void setDateRejet(Instant dateRejet) {
        this.dateRejet = dateRejet;
    }

    public FactureGlobale getFactureGlobale() {
        return factureGlobale;
    }

    public FactureGlobaleRejet factureGlobale(FactureGlobale factureGlobale) {
        this.factureGlobale = factureGlobale;
        return this;
    }

    public void setFactureGlobale(FactureGlobale factureGlobale) {
        this.factureGlobale = factureGlobale;
    }

    public MotifRejetFacture getMotifRejetFacture() {
        return motifRejetFacture;
    }

    public FactureGlobaleRejet motifRejetFacture(MotifRejetFacture motifRejetFacture) {
        this.motifRejetFacture = motifRejetFacture;
        return this;
    }

    public void setMotifRejetFacture(MotifRejetFacture motifRejetFacture) {
        this.motifRejetFacture = motifRejetFacture;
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
        FactureGlobaleRejet factureGlobaleRejet = (FactureGlobaleRejet) o;
        if (factureGlobaleRejet.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), factureGlobaleRejet.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return "FactureGlobaleRejet{" +
            "id=" + getId() +
            ", commentaire='" + getCommentaire() + "'" +
            ", dateRejet='" + getDateRejet() + "'" +
            "}";
    }
}
