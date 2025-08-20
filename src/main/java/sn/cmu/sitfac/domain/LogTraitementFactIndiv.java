package sn.cmu.sitfac.domain;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import javax.persistence.*;

import java.io.Serializable;
import java.util.Objects;

import sn.cmu.sitfac.domain.enumeration.EtatFactureIndiv;

/**
 * A LogTraitementFactIndiv.
 */
@Entity
@Table(name = "log_traitement_fact_indiv")
public class LogTraitementFactIndiv implements Serializable {

    private static final long serialVersionUID = 1L;
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "assureur_id")
    private Long assureurId;

    @Column(name = "prestataire_id")
    private Long prestataireId;

    @Column(name = "commentaire")
    private String commentaire;

    @Enumerated(EnumType.STRING)
    @Column(name = "etat")
    private EtatFactureIndiv etat;

    @ManyToOne
    private FactureIndividuel factureIndividuel;

    @ManyToOne
    private FactureGlobale factureGlobale;

    // jhipster-needle-entity-add-field - JHipster will add fields here, do not remove
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getAssureurId() {
        return assureurId;
    }

    public LogTraitementFactIndiv assureurId(Long assureurId) {
        this.assureurId = assureurId;
        return this;
    }

    public void setAssureurId(Long assureurId) {
        this.assureurId = assureurId;
    }

    public Long getPrestataireId() {
        return prestataireId;
    }

    public LogTraitementFactIndiv prestataireId(Long prestataireId) {
        this.prestataireId = prestataireId;
        return this;
    }

    public void setPrestataireId(Long prestataireId) {
        this.prestataireId = prestataireId;
    }

    public String getCommentaire() {
        return commentaire;
    }

    public LogTraitementFactIndiv commentaire(String commentaire) {
        this.commentaire = commentaire;
        return this;
    }

    public void setCommentaire(String commentaire) {
        this.commentaire = commentaire;
    }

    public EtatFactureIndiv getEtat() {
        return etat;
    }

    public LogTraitementFactIndiv etat(EtatFactureIndiv etat) {
        this.etat = etat;
        return this;
    }

    public void setEtat(EtatFactureIndiv etat) {
        this.etat = etat;
    }

    public FactureIndividuel getFactureIndividuel() {
        return factureIndividuel;
    }

    public LogTraitementFactIndiv factureIndividuel(FactureIndividuel factureIndividuel) {
        this.factureIndividuel = factureIndividuel;
        return this;
    }

    public void setFactureIndividuel(FactureIndividuel factureIndividuel) {
        this.factureIndividuel = factureIndividuel;
    }

    public FactureGlobale getFactureGlobale() {
        return factureGlobale;
    }

    public LogTraitementFactIndiv factureGlobale(FactureGlobale factureGlobale) {
        this.factureGlobale = factureGlobale;
        return this;
    }

    public void setFactureGlobale(FactureGlobale factureGlobale) {
        this.factureGlobale = factureGlobale;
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
        LogTraitementFactIndiv logTraitementFactIndiv = (LogTraitementFactIndiv) o;
        if (logTraitementFactIndiv.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), logTraitementFactIndiv.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return "LogTraitementFactIndiv{" +
            "id=" + getId() +
            ", assureurId=" + getAssureurId() +
            ", prestataireId=" + getPrestataireId() +
            ", commentaire='" + getCommentaire() + "'" +
            ", etat='" + getEtat() + "'" +
            "}";
    }
}
