package sn.cmu.sitfac.domain;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import javax.persistence.*;

import java.io.Serializable;
import java.util.Objects;

/**
 * A DetailOrdonnanceMedic.
 */
@Entity
@Table(name = "detail_ordonnance_medic")
public class DetailOrdonnanceMedic implements Serializable {

    private static final long serialVersionUID = 1L;
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "montant")
    private Double montant;

    @Column(name = "medicament_id")
    private Long medicamentId;

    @Column(name = "quantite_prescrite")
    private Integer quantitePrescrite;

    @Column(name = "quantite_fournie")
    private Integer quantiteFournie;

    @Column(name = "posologie")
    private String posologie;

    @ManyToOne
    @JsonIgnoreProperties("detailOrdonnanceMedics")
    private Ordonnance ordonnance;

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

    public DetailOrdonnanceMedic montant(Double montant) {
        this.montant = montant;
        return this;
    }

    public void setMontant(Double montant) {
        this.montant = montant;
    }

    public Long getMedicamentId() {
        return medicamentId;
    }

    public DetailOrdonnanceMedic medicamentId(Long medicamentId) {
        this.medicamentId = medicamentId;
        return this;
    }

    public void setMedicamentId(Long medicamentId) {
        this.medicamentId = medicamentId;
    }

    public Integer getQuantitePrescrite() {
        return quantitePrescrite;
    }

    public DetailOrdonnanceMedic quantitePrescrite(Integer quantitePrescrite) {
        this.quantitePrescrite = quantitePrescrite;
        return this;
    }

    public void setQuantitePrescrite(Integer quantitePrescrite) {
        this.quantitePrescrite = quantitePrescrite;
    }

    public Integer getQuantiteFournie() {
        return quantiteFournie;
    }

    public DetailOrdonnanceMedic quantiteFournie(Integer quantiteFournie) {
        this.quantiteFournie = quantiteFournie;
        return this;
    }

    public void setQuantiteFournie(Integer quantiteFournie) {
        this.quantiteFournie = quantiteFournie;
    }

    public String getPosologie() {
        return posologie;
    }

    public DetailOrdonnanceMedic posologie(String posologie) {
        this.posologie = posologie;
        return this;
    }

    public void setPosologie(String posologie) {
        this.posologie = posologie;
    }

    public Ordonnance getOrdonnance() {
        return ordonnance;
    }

    public DetailOrdonnanceMedic ordonnance(Ordonnance ordonnance) {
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
        DetailOrdonnanceMedic detailOrdonnanceMedic = (DetailOrdonnanceMedic) o;
        if (detailOrdonnanceMedic.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), detailOrdonnanceMedic.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return "DetailOrdonnanceMedic{" +
            "id=" + getId() +
            ", montant=" + getMontant() +
            ", medicamentId=" + getMedicamentId() +
            ", quantitePrescrite=" + getQuantitePrescrite() +
            ", quantiteFournie=" + getQuantiteFournie() +
            ", posologie='" + getPosologie() + "'" +
            "}";
    }
}
