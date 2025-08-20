package sn.cmu.sitfac.domain;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import javax.persistence.*;

import java.io.Serializable;
import java.util.Objects;

/**
 * A FactureindividuellePathologie.
 */
@Entity
@Table(name = "factureindividuelle_pathologie")
public class FactureindividuellePathologie implements Serializable {

    private static final long serialVersionUID = 1L;
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private FactureIndividuel factureIndividuel;

    @ManyToOne
    private Pathologie pathologie;

    // jhipster-needle-entity-add-field - JHipster will add fields here, do not remove
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public FactureIndividuel getFactureIndividuel() {
        return factureIndividuel;
    }

    public FactureindividuellePathologie factureIndividuel(FactureIndividuel factureIndividuel) {
        this.factureIndividuel = factureIndividuel;
        return this;
    }

    public void setFactureIndividuel(FactureIndividuel factureIndividuel) {
        this.factureIndividuel = factureIndividuel;
    }

    public Pathologie getPathologie() {
        return pathologie;
    }

    public FactureindividuellePathologie pathologie(Pathologie pathologie) {
        this.pathologie = pathologie;
        return this;
    }

    public void setPathologie(Pathologie pathologie) {
        this.pathologie = pathologie;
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
        FactureindividuellePathologie factureindividuellePathologie = (FactureindividuellePathologie) o;
        if (factureindividuellePathologie.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), factureindividuellePathologie.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return "FactureindividuellePathologie{" +
            "id=" + getId() +
            "}";
    }
}
