package sn.cmu.sitfac.domain;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import javax.persistence.*;

import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;

/**
 * A OrdonnanceTraitement.
 */
@Entity
@Table(name = "ordonnance_traitement")
public class OrdonnanceTraitement implements Serializable {

    private static final long serialVersionUID = 1L;
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "prestataire_id")
    private Long prestataireId;

    @Column(name = "prix")
    private Double prix;

    @Column(name = "user_insert_id")
    private Long userInsertId;

    @Column(name = "taux")
    private Double taux;

    @Column(name = "ticket_moderateur")
    private Double ticketModerateur;

    @Column(name = "tiers_payant")
    private Double tiersPayant;

    @Column(name = "quantite_fournie")
    private Double quantiteFournie;

    @Column(name = "date_traitement")
    private Instant dateTraitement;

    @Column(name = "prestation_medicament_id")
    private Long prestationMedicamentId;

    @Column(name = "assureur_id")
    private Long assureurId;

    @ManyToOne
    @JsonIgnoreProperties("ordonnanceTraitements")
    private Ordonnance ordonnance;

    // jhipster-needle-entity-add-field - JHipster will add fields here, do not remove
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getPrestataireId() {
        return prestataireId;
    }

    public OrdonnanceTraitement prestataireId(Long prestataireId) {
        this.prestataireId = prestataireId;
        return this;
    }

    public void setPrestataireId(Long prestataireId) {
        this.prestataireId = prestataireId;
    }

    public Double getPrix() {
        return prix;
    }

    public OrdonnanceTraitement prix(Double prix) {
        this.prix = prix;
        return this;
    }

    public void setPrix(Double prix) {
        this.prix = prix;
    }

    public Long getUserInsertId() {
        return userInsertId;
    }

    public OrdonnanceTraitement userInsertId(Long userInsertId) {
        this.userInsertId = userInsertId;
        return this;
    }

    public void setUserInsertId(Long userInsertId) {
        this.userInsertId = userInsertId;
    }

    public Double getTaux() {
        return taux;
    }

    public OrdonnanceTraitement taux(Double taux) {
        this.taux = taux;
        return this;
    }

    public void setTaux(Double taux) {
        this.taux = taux;
    }

    public Double getTicketModerateur() {
        return ticketModerateur;
    }

    public OrdonnanceTraitement ticketModerateur(Double ticketModerateur) {
        this.ticketModerateur = ticketModerateur;
        return this;
    }

    public void setTicketModerateur(Double ticketModerateur) {
        this.ticketModerateur = ticketModerateur;
    }

    public Double getTiersPayant() {
        return tiersPayant;
    }

    public OrdonnanceTraitement tiersPayant(Double tiersPayant) {
        this.tiersPayant = tiersPayant;
        return this;
    }

    public void setTiersPayant(Double tiersPayant) {
        this.tiersPayant = tiersPayant;
    }

    public Double getQuantiteFournie() {
        return quantiteFournie;
    }

    public OrdonnanceTraitement quantiteFournie(Double quantiteFournie) {
        this.quantiteFournie = quantiteFournie;
        return this;
    }

    public void setQuantiteFournie(Double quantiteFournie) {
        this.quantiteFournie = quantiteFournie;
    }

    public Instant getDateTraitement() {
        return dateTraitement;
    }

    public OrdonnanceTraitement dateTraitement(Instant dateTraitement) {
        this.dateTraitement = dateTraitement;
        return this;
    }

    public void setDateTraitement(Instant dateTraitement) {
        this.dateTraitement = dateTraitement;
    }

    public Long getPrestationMedicamentId() {
        return prestationMedicamentId;
    }

    public OrdonnanceTraitement prestationMedicamentId(Long prestationMedicamentId) {
        this.prestationMedicamentId = prestationMedicamentId;
        return this;
    }

    public void setPrestationMedicamentId(Long prestationMedicamentId) {
        this.prestationMedicamentId = prestationMedicamentId;
    }

    public Long getAssureurId() {
        return assureurId;
    }

    public OrdonnanceTraitement assureurId(Long assureurId) {
        this.assureurId = assureurId;
        return this;
    }

    public void setAssureurId(Long assureurId) {
        this.assureurId = assureurId;
    }

    public Ordonnance getOrdonnance() {
        return ordonnance;
    }

    public OrdonnanceTraitement ordonnance(Ordonnance ordonnance) {
        this.ordonnance = ordonnance;
        return this;
    }

    public void setOrdonnance(Ordonnance ordonnance) {
        this.ordonnance = ordonnance;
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
        OrdonnanceTraitement ordonnanceTraitement = (OrdonnanceTraitement) o;
        if (ordonnanceTraitement.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), ordonnanceTraitement.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return "OrdonnanceTraitement{" +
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
            "}";
    }
}
