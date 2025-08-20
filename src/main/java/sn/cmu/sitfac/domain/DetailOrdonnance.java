package sn.cmu.sitfac.domain;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import javax.persistence.*;

import java.io.Serializable;
import java.util.Objects;

/**
 * A DetailOrdonnance.
 */
@Entity
@Table(name = "detail_ordonnance")
public class DetailOrdonnance implements Serializable {

    private static final long serialVersionUID = 1L;
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JsonIgnoreProperties("detailOrdonnances")
    private Ordonnance ordonnance;

    @ManyToOne
    @JsonIgnoreProperties("detailOrdonnances")
    private FactureIndividuel factureIndividuel;

    // jhipster-needle-entity-add-field - JHipster will add fields here, do not remove
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Ordonnance getOrdonnance() {
        return ordonnance;
    }

    public DetailOrdonnance ordonnance(Ordonnance ordonnance) {
        this.ordonnance = ordonnance;
        return this;
    }

    public void setOrdonnance(Ordonnance ordonnance) {
        this.ordonnance = ordonnance;
    }

    public FactureIndividuel getFactureIndividuel() {
        return factureIndividuel;
    }

    public DetailOrdonnance factureIndividuel(FactureIndividuel factureIndividuel) {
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
        DetailOrdonnance detailOrdonnance = (DetailOrdonnance) o;
        if (detailOrdonnance.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), detailOrdonnance.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return "DetailOrdonnance{" +
            "id=" + getId() +
            "}";
    }
}
