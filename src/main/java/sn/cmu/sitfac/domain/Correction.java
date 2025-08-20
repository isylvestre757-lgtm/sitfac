package sn.cmu.sitfac.domain;

import java.io.Serializable;
import java.time.Instant;
import javax.persistence.*;

/**
 * A Correction.
 */
@Entity
@Table(name = "correction")
public class Correction implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "facture_globale_id")
    private Long factureGlobaleId;

    @Column(name = "facture_individuel_id")
    private Long factureIndividuelId;

    @Column(name = "nouvelle_facture_indiv_id")
    private Long nouvelleFactureIndivId;

    @Column(name = "user_insert")
    private Long userInsert;

    @Column(name = "date_insert")
    private Instant dateInsert;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Correction id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getFactureGlobaleId() {
        return this.factureGlobaleId;
    }

    public Correction factureGlobaleId(Long factureGlobaleId) {
        this.setFactureGlobaleId(factureGlobaleId);
        return this;
    }

    public void setFactureGlobaleId(Long factureGlobaleId) {
        this.factureGlobaleId = factureGlobaleId;
    }

    public Long getFactureIndividuelId() {
        return this.factureIndividuelId;
    }

    public Correction factureIndividuelId(Long factureIndividuelId) {
        this.setFactureIndividuelId(factureIndividuelId);
        return this;
    }

    public void setFactureIndividuelId(Long factureIndividuelId) {
        this.factureIndividuelId = factureIndividuelId;
    }

    public Long getNouvelleFactureIndivId() {
        return this.nouvelleFactureIndivId;
    }

    public Correction nouvelleFactureIndivId(Long nouvelleFactureIndivId) {
        this.setNouvelleFactureIndivId(nouvelleFactureIndivId);
        return this;
    }

    public void setNouvelleFactureIndivId(Long nouvelleFactureIndivId) {
        this.nouvelleFactureIndivId = nouvelleFactureIndivId;
    }

    public Long getUserInsert() {
        return this.userInsert;
    }

    public Correction userInsert(Long userInsert) {
        this.setUserInsert(userInsert);
        return this;
    }

    public void setUserInsert(Long userInsert) {
        this.userInsert = userInsert;
    }

    public Instant getDateInsert() {
        return this.dateInsert;
    }

    public Correction dateInsert(Instant dateInsert) {
        this.setDateInsert(dateInsert);
        return this;
    }

    public void setDateInsert(Instant dateInsert) {
        this.dateInsert = dateInsert;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Correction)) {
            return false;
        }
        return id != null && id.equals(((Correction) o).id);
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Correction{" +
            "id=" + getId() +
            ", factureGlobaleId=" + getFactureGlobaleId() +
            ", factureIndividuelId=" + getFactureIndividuelId() +
            ", nouvelleFactureIndivId=" + getNouvelleFactureIndivId() +
            ", userInsert=" + getUserInsert() +
            ", dateInsert='" + getDateInsert() + "'" +
            "}";
    }
}
