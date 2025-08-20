package sn.cmu.sitfac.domain;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import javax.persistence.*;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

/**
 * A FactureIndividuelRejet.
 */
@Entity
@Table(name = "facture_individuel_rejet")
public class FactureIndividuelRejet implements Serializable {

    private static final long serialVersionUID = 1L;
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "commentaire")
    private String commentaire;

    @Column(name = "date_rejet")
    private LocalDate dateRejet;

    @ManyToOne
    @JsonIgnoreProperties("factureIndividuelRejets")
    private FactureIndividuel factureIndividuel;

    @ManyToOne
    @JsonIgnoreProperties("factureIndividuelRejets")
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

    public FactureIndividuelRejet commentaire(String commentaire) {
        this.commentaire = commentaire;
        return this;
    }

    public void setCommentaire(String commentaire) {
        this.commentaire = commentaire;
    }

    public LocalDate getDateRejet() {
        return dateRejet;
    }

    public FactureIndividuelRejet dateRejet(LocalDate dateRejet) {
        this.dateRejet = dateRejet;
        return this;
    }

    public void setDateRejet(LocalDate dateRejet) {
        this.dateRejet = dateRejet;
    }

    public FactureIndividuel getFactureIndividuel() {
        return factureIndividuel;
    }

    public FactureIndividuelRejet factureIndividuel(FactureIndividuel factureIndividuel) {
        this.factureIndividuel = factureIndividuel;
        return this;
    }

    public void setFactureIndividuel(FactureIndividuel factureIndividuel) {
        this.factureIndividuel = factureIndividuel;
    }

    public MotifRejetFacture getMotifRejetFacture() {
        return motifRejetFacture;
    }

    public FactureIndividuelRejet motifRejetFacture(MotifRejetFacture motifRejetFacture) {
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
        FactureIndividuelRejet factureIndividuelRejet = (FactureIndividuelRejet) o;
        if (factureIndividuelRejet.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), factureIndividuelRejet.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return "FactureIndividuelRejet{" +
            "id=" + getId() +
            ", commentaire='" + getCommentaire() + "'" +
            ", dateRejet='" + getDateRejet() + "'" +
            "}";
    }
}
