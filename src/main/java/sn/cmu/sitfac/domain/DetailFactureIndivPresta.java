package sn.cmu.sitfac.domain;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import javax.persistence.*;

import java.io.Serializable;
import java.util.Objects;

/**
 * A DetailFactureIndivPresta.
 */
@Entity
@Table(name = "detail_facture_indiv_presta")
public class DetailFactureIndivPresta implements Serializable {

    private static final long serialVersionUID = 1L;
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "montant")
    private Double montant;

    @Column(name = "quantite")
    private Integer quantite;

    @Column(name = "mesure")
    private String mesure;

    @Column(name = "taux_couverture")
    private Long tauxCouverture;

    @Column(name = "prestation_id")
    private Long prestationId;

    @ManyToOne
    @JsonIgnoreProperties("detailFactureIndivPrestas")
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

    public DetailFactureIndivPresta montant(Double montant) {
        this.montant = montant;
        return this;
    }

    public void setMontant(Double montant) {
        this.montant = montant;
    }

    public Integer getQuantite() {
        return quantite;
    }

    public DetailFactureIndivPresta quantite(Integer quantite) {
        this.quantite = quantite;
        return this;
    }

    public void setQuantite(Integer quantite) {
        this.quantite = quantite;
    }

    public String getMesure() {
        return mesure;
    }

    public DetailFactureIndivPresta mesure(String mesure) {
        this.mesure = mesure;
        return this;
    }

    public void setMesure(String mesure) {
        this.mesure = mesure;
    }

    public Long getTauxCouverture() {
        return tauxCouverture;
    }

    public DetailFactureIndivPresta tauxCouverture(Long tauxCouverture) {
        this.tauxCouverture = tauxCouverture;
        return this;
    }

    public void setTauxCouverture(Long tauxCouverture) {
        this.tauxCouverture = tauxCouverture;
    }

    public Long getPrestationId() {
        return prestationId;
    }

    public DetailFactureIndivPresta prestationId(Long prestationId) {
        this.prestationId = prestationId;
        return this;
    }

    public void setPrestationId(Long prestationId) {
        this.prestationId = prestationId;
    }

    public FactureIndividuel getFactureIndividuel() {
        return factureIndividuel;
    }

    public DetailFactureIndivPresta factureIndividuel(FactureIndividuel factureIndividuel) {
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
        DetailFactureIndivPresta detailFactureIndivPresta = (DetailFactureIndivPresta) o;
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
        return "DetailFactureIndivPresta{" +
            "id=" + getId() +
            ", montant=" + getMontant() +
            ", quantite=" + getQuantite() +
            ", mesure='" + getMesure() + "'" +
            ", tauxCouverture=" + getTauxCouverture() +
            ", prestationId=" + getPrestationId() +
            "}";
    }
}
