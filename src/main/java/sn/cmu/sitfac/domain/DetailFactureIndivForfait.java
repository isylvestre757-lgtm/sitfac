package sn.cmu.sitfac.domain;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import javax.persistence.*;

import java.io.Serializable;
import java.util.Objects;

/**
 * A DetailFactureIndivForfait.
 */
@Entity
@Table(name = "detail_facture_indiv_forfait")
public class DetailFactureIndivForfait implements Serializable {

    private static final long serialVersionUID = 1L;
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "montant")
    private Double montant;

    @Column(name = "taux_couverture")
    private Long tauxCouverture;

    @Column(name = "forfait_id")
    private Long forfaitId;

    @ManyToOne
    @JsonIgnoreProperties("detailFactureIndivForfaits")
    private FactureIndividuel factureIndividuel;

    // jhipster-needle-entity-add-field - JHipster will add fields here, do not remove
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Double getMontant() {
        return montant;
    }

    public DetailFactureIndivForfait montant(Double montant) {
        this.montant = montant;
        return this;
    }

    public void setMontant(Double montant) {
        this.montant = montant;
    }

    public Long getTauxCouverture() {
        return tauxCouverture;
    }

    public DetailFactureIndivForfait tauxCouverture(Long tauxCouverture) {
        this.tauxCouverture = tauxCouverture;
        return this;
    }

    public void setTauxCouverture(Long tauxCouverture) {
        this.tauxCouverture = tauxCouverture;
    }

    public Long getForfaitId() {
        return forfaitId;
    }

    public DetailFactureIndivForfait forfaitId(Long forfaitId) {
        this.forfaitId = forfaitId;
        return this;
    }

    public void setForfaitId(Long forfaitId) {
        this.forfaitId = forfaitId;
    }

    public FactureIndividuel getFactureIndividuel() {
        return factureIndividuel;
    }

    public DetailFactureIndivForfait factureIndividuel(FactureIndividuel factureIndividuel) {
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
        DetailFactureIndivForfait detailFactureIndivPresta = (DetailFactureIndivForfait) o;
        if (detailFactureIndivPresta.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), detailFactureIndivPresta.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return "DetailFactureIndivForfait{" +
            "id=" + getId() +
            ", montant=" + getMontant() +
            ", tauxCouverture=" + getTauxCouverture() +
            ", forfaitId=" + getForfaitId() +
            "}";
    }
}
