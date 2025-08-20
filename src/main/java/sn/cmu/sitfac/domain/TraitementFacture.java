package sn.cmu.sitfac.domain;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import javax.persistence.*;

import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;

/**
 * A TraitementFacture.
 */
@Entity
@Table(name = "traitement_facture")
public class TraitementFacture implements Serializable {

    private static final long serialVersionUID = 1L;
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id")
    private Long userId;

    @Column(name = "date_traitement")
    private Instant dateTraitement;

    @Column(name = "etat_traitement")
    private String etatTraitement;

    @Column(name = "montant")
    private Double montant;

    @Column(name = "ticket_moderateur")
    private Double ticketModerateur;

    @Column(name = "prestataire_id")
    private Long prestataireId;

    @Column(name = "service_traitant")
    private String serviceTraitant;

    @Column(name = "assureur_id")
    private Long assureurId;

    @Column(name = "motif")
    private String motif;


    @Column(name = "commentaire")
    private String commentaire;

    @Column(name = "ina")
    private String ina;

    @Column(name = "tiers_payant")
    private Double tiersPayant;

    @Column(name = "assure_id")
    private Long assureId;

    @ManyToOne
    @JsonIgnoreProperties("traitementFactures")
    private FactureGlobale factureGlobale;

    @ManyToOne
    @JsonIgnoreProperties("traitementFactures")
    private FactureIndividuel factureIndividuel;

    // jhipster-needle-entity-add-field - JHipster will add fields here, do not remove
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUserId() {
        return userId;
    }

    public TraitementFacture userId(Long userId) {
        this.userId = userId;
        return this;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Instant getDateTraitement() {
        return dateTraitement;
    }

    public TraitementFacture dateTraitement(Instant dateTraitement) {
        this.dateTraitement = dateTraitement;
        return this;
    }

    public void setDateTraitement(Instant dateTraitement) {
        this.dateTraitement = dateTraitement;
    }

    public String getEtatTraitement() {
        return etatTraitement;
    }

    public TraitementFacture etatTraitement(String etatTraitement) {
        this.etatTraitement = etatTraitement;
        return this;
    }

    public void setEtatTraitement(String etatTraitement) {
        this.etatTraitement = etatTraitement;
    }

    public Double getMontant() {
        return montant;
    }

    public TraitementFacture montant(Double montant) {
        this.montant = montant;
        return this;
    }

    public void setMontant(Double montant) {
        this.montant = montant;
    }

    public Double getTicketModerateur() {
        return ticketModerateur;
    }

    public TraitementFacture ticketModerateur(Double ticketModerateur) {
        this.ticketModerateur = ticketModerateur;
        return this;
    }

    public void setTicketModerateur(Double ticketModerateur) {
        this.ticketModerateur = ticketModerateur;
    }

    public Long getPrestataireId() {
        return prestataireId;
    }

    public TraitementFacture prestataireId(Long prestataireId) {
        this.prestataireId = prestataireId;
        return this;
    }

    public void setPrestataireId(Long prestataireId) {
        this.prestataireId = prestataireId;
    }

    public String getServiceTraitant() {
        return serviceTraitant;
    }

    public TraitementFacture serviceTraitant(String serviceTraitant) {
        this.serviceTraitant = serviceTraitant;
        return this;
    }

    public void setServiceTraitant(String serviceTraitant) {
        this.serviceTraitant = serviceTraitant;
    }

    public Long getAssureurId() {
        return assureurId;
    }

    public TraitementFacture assureurId(Long assureurId) {
        this.assureurId = assureurId;
        return this;
    }

    public void setAssureurId(Long assureurId) {
        this.assureurId = assureurId;
    }

    public String getMotif() {
        return motif;
    }

    public TraitementFacture motif(String motif) {
        this.motif = motif;
        return this;
    }

    public void setMotif(String motif) {
        this.motif = motif;
    }

    public String getCommentaire() {
        return commentaire;
    }

    public TraitementFacture commentaire(String commentaire) {
        this.commentaire = commentaire;
        return this;
    }

    public void setCommentaire(String commentaire) {
        this.commentaire = commentaire;
    }

    public String getIna() {
        return ina;
    }

    public TraitementFacture ina(String ina) {
        this.ina = ina;
        return this;
    }

    public void setIna(String ina) {
        this.ina = ina;
    }

    public Double getTiersPayant() {
        return tiersPayant;
    }

    public TraitementFacture tiersPayant(Double tiersPayant) {
        this.tiersPayant = tiersPayant;
        return this;
    }

    public void setTiersPayant(Double tiersPayant) {
        this.tiersPayant = tiersPayant;
    }

    public Long getAssureId() {
        return assureId;
    }

    public TraitementFacture assureId(Long assureId) {
        this.assureId = assureId;
        return this;
    }

    public void setAssureId(Long assureId) {
        this.assureId = assureId;
    }

    public FactureGlobale getFactureGlobale() {
        return factureGlobale;
    }

    public TraitementFacture factureGlobale(FactureGlobale factureGlobale) {
        this.factureGlobale = factureGlobale;
        return this;
    }

    public void setFactureGlobale(FactureGlobale factureGlobale) {
        this.factureGlobale = factureGlobale;
    }

    public FactureIndividuel getFactureIndividuel() {
        return factureIndividuel;
    }

    public TraitementFacture factureIndividuel(FactureIndividuel factureIndividuel) {
        this.factureIndividuel = factureIndividuel;
        return this;
    }

    public void setFactureIndividuel(FactureIndividuel factureIndividuel) {
        this.factureIndividuel = factureIndividuel;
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
        TraitementFacture traitementFacture = (TraitementFacture) o;
        if (traitementFacture.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), traitementFacture.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return "TraitementFacture{" +
            "id=" + getId() +
            ", userId=" + getUserId() +
            ", dateTraitement='" + getDateTraitement() + "'" +
            ", etatTraitement='" + getEtatTraitement() + "'" +
            ", montant=" + getMontant() +
            ", ticketModerateur=" + getTicketModerateur() +
            ", prestataireId=" + getPrestataireId() +
            ", serviceTraitant='" + getServiceTraitant() + "'" +
            ", assureurId=" + getAssureurId() +
            ", commentaire='" + getCommentaire() + "'" +
            ", ina='" + getIna() + "'" +
            ", tiersPayant=" + getTiersPayant() +
            ", assureId=" + getAssureId() +
            "}";
    }
}
