package sn.cmu.sitfac.domain;

import java.io.Serializable;
import javax.persistence.*;

/**
 * A DetailFactureIndiv.
 */
@Entity
@Table(name = "detail_facture_indiv")
public class DetailFactureIndiv implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "accompagnant_nom")
    private String accompagnantNom;

    @Column(name = "accompagnant_prenom")
    private String accompagnantPrenom;

    @Column(name = "accompagnant_cni")
    private String accompagnantCni;

    @Column(name = "accompagnant_relation")
    private String accompagnantRelation;

    @Column(name = "accompagnant_tel")
    private String accompagnantTel;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public DetailFactureIndiv id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getAccompagnantNom() {
        return this.accompagnantNom;
    }

    public DetailFactureIndiv accompagnantNom(String accompagnantNom) {
        this.setAccompagnantNom(accompagnantNom);
        return this;
    }

    public void setAccompagnantNom(String accompagnantNom) {
        this.accompagnantNom = accompagnantNom;
    }

    public String getAccompagnantPrenom() {
        return this.accompagnantPrenom;
    }

    public DetailFactureIndiv accompagnantPrenom(String accompagnantPrenom) {
        this.setAccompagnantPrenom(accompagnantPrenom);
        return this;
    }

    public void setAccompagnantPrenom(String accompagnantPrenom) {
        this.accompagnantPrenom = accompagnantPrenom;
    }

    public String getAccompagnantCni() {
        return this.accompagnantCni;
    }

    public DetailFactureIndiv accompagnantCni(String accompagnantCni) {
        this.setAccompagnantCni(accompagnantCni);
        return this;
    }

    public void setAccompagnantCni(String accompagnantCni) {
        this.accompagnantCni = accompagnantCni;
    }

    public String getAccompagnantRelation() {
        return this.accompagnantRelation;
    }

    public DetailFactureIndiv accompagnantRelation(String accompagnantRelation) {
        this.setAccompagnantRelation(accompagnantRelation);
        return this;
    }

    public void setAccompagnantRelation(String accompagnantRelation) {
        this.accompagnantRelation = accompagnantRelation;
    }

    public String getAccompagnantTel() {
        return this.accompagnantTel;
    }

    public DetailFactureIndiv accompagnantTel(String accompagnantTel) {
        this.setAccompagnantTel(accompagnantTel);
        return this;
    }

    public void setAccompagnantTel(String accompagnantTel) {
        this.accompagnantTel = accompagnantTel;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof DetailFactureIndiv)) {
            return false;
        }
        return id != null && id.equals(((DetailFactureIndiv) o).id);
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "DetailFactureIndiv{" +
            "id=" + getId() +
            ", accompagnantNom='" + getAccompagnantNom() + "'" +
            ", accompagnantPrenom='" + getAccompagnantPrenom() + "'" +
            ", accompagnantCni='" + getAccompagnantCni() + "'" +
            ", accompagnantRelation='" + getAccompagnantRelation() + "'" +
            ", accompagnantTel='" + getAccompagnantTel() + "'" +
            "}";
    }
}
