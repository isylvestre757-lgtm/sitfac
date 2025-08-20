package sn.cmu.sitfac.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import javax.persistence.*;
import javax.validation.constraints.*;

import java.io.Serializable;
import java.util.Objects;

/**
 * A DetailFactureGlobal.
 */
@Entity
@Table(name = "detail_facture_global")
public class DetailFactureGlobal implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties("detailFactureGlobals")
    private FactureGlobale factureGlobale;

    @OneToOne(optional = false)
    @NotNull
    @JoinColumn(unique = true)
    private FactureIndividuel factureIndividuel;

    // jhipster-needle-entity-add-field - JHipster will add fields here, do not
    // remove
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public FactureGlobale getFactureGlobale() {
        return factureGlobale;
    }

    public DetailFactureGlobal factureGlobale(FactureGlobale factureGlobale) {
        this.factureGlobale = factureGlobale;
        return this;
    }

    public void setFactureGlobale(FactureGlobale factureGlobale) {
        this.factureGlobale = factureGlobale;
    }

    public FactureIndividuel getFactureIndividuel() {
        return factureIndividuel;
    }

    public DetailFactureGlobal factureIndividuel(FactureIndividuel factureIndividuel) {
        this.factureIndividuel = factureIndividuel;
        return this;
    }

    public void setFactureIndividuel(FactureIndividuel factureIndividuel) {
        this.factureIndividuel = factureIndividuel;
    }
    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and
    // setters here, do not remove

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        DetailFactureGlobal detailFactureGlobal = (DetailFactureGlobal) o;
        if (detailFactureGlobal.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), detailFactureGlobal.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return "DetailFactureGlobal{" +
                "id=" + getId() +
                "}";
    }
}
