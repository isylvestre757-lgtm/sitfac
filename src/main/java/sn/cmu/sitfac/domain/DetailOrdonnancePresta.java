package sn.cmu.sitfac.domain;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import javax.persistence.*;

import java.io.Serializable;
import java.util.Objects;

/**
 * A DetailOrdonnancePresta.
 */
@Entity
@Table(name = "detail_ordonnance_presta")
public class DetailOrdonnancePresta implements Serializable {

    private static final long serialVersionUID = 1L;
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "prestation_id")
    private Long prestationId;

    @Column(name = "montant")
    private Double montant;

    @Column(name = "quantite_prescrite")
    private Integer quantitePrescrite;

    @Column(name = "quantite_fournie")
    private Integer quantiteFournie;

    @ManyToOne
    @JsonIgnoreProperties("detailOrdonnancePrestas")
    private Ordonnance ordonnance;

    // jhipster-needle-entity-add-field - JHipster will add fields here, do not remove
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getPrestationId() {
        return prestationId;
    }

    public DetailOrdonnancePresta prestationId(Long prestationId) {
        this.prestationId = prestationId;
        return this;
    }

    public void setPrestationId(Long prestationId) {
        this.prestationId = prestationId;
    }

    public Double getMontant() {
        return montant;
    }

    public DetailOrdonnancePresta montant(Double montant) {
        this.montant = montant;
        return this;
    }

    public void setMontant(Double montant) {
        this.montant = montant;
    }

    public Integer getQuantitePrescrite() {
        return quantitePrescrite;
    }

    public DetailOrdonnancePresta quantitePrescrite(Integer quantitePrescrite) {
        this.quantitePrescrite = quantitePrescrite;
        return this;
    }

    public void setQuantitePrescrite(Integer quantitePrescrite) {
        this.quantitePrescrite = quantitePrescrite;
    }

    public Integer getQuantiteFournie() {
        return quantiteFournie;
    }

    public DetailOrdonnancePresta quantiteFournie(Integer quantiteFournie) {
        this.quantiteFournie = quantiteFournie;
        return this;
    }

    public void setQuantiteFournie(Integer quantiteFournie) {
        this.quantiteFournie = quantiteFournie;
    }

    public Ordonnance getOrdonnance() {
        return ordonnance;
    }

    public DetailOrdonnancePresta ordonnance(Ordonnance ordonnance) {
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
        DetailOrdonnancePresta detailOrdonnancePresta = (DetailOrdonnancePresta) o;
        if (detailOrdonnancePresta.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), detailOrdonnancePresta.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return "DetailOrdonnancePresta{" +
            "id=" + getId() +
            ", prestationId=" + getPrestationId() +
            ", montant=" + getMontant() +
            ", quantitePrescrite=" + getQuantitePrescrite() +
            ", quantiteFournie=" + getQuantiteFournie() +
            "}";
    }
}
