package sn.cmu.sitfac.domain;



import javax.persistence.*;

import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;

import sn.cmu.sitfac.domain.enumeration.NatureOrdonnance;

import sn.cmu.sitfac.domain.enumeration.EtatOrdonnance;

/**
 * A Ordonnance.
 */
@Entity
@Table(name = "ordonnance")
public class Ordonnance implements Serializable {

    private static final long serialVersionUID = 1L;
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "personne_physique_id")
    private Long personnePhysiqueId;

    @Column(name = "prestataire_id")
    private Long prestataireId;

    @Column(name = "numero")
    private String numero;

    @Enumerated(EnumType.STRING)
    @Column(name = "nature_ordonnance")
    private NatureOrdonnance natureOrdonnance;

    @Column(name = "user_insert_id")
    private Long userInsertId;

    @Column(name = "user_update_id")
    private Long userUpdateId;

    @Enumerated(EnumType.STRING)
    @Column(name = "etat")
    private EtatOrdonnance etat;

    @Column(name = "date_delivrance")
    private Instant dateDelivrance;

    @Column(name = "date_last_update")
    private Instant dateLastUpdate;

    // jhipster-needle-entity-add-field - JHipster will add fields here, do not remove
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getPersonnePhysiqueId() {
        return personnePhysiqueId;
    }

    public Ordonnance personnePhysiqueId(Long personnePhysiqueId) {
        this.personnePhysiqueId = personnePhysiqueId;
        return this;
    }

    public void setPersonnePhysiqueId(Long personnePhysiqueId) {
        this.personnePhysiqueId = personnePhysiqueId;
    }

    public Long getPrestataireId() {
        return prestataireId;
    }

    public Ordonnance prestataireId(Long prestataireId) {
        this.prestataireId = prestataireId;
        return this;
    }

    public void setPrestataireId(Long prestataireId) {
        this.prestataireId = prestataireId;
    }

    public String getNumero() {
        return numero;
    }

    public Ordonnance numero(String numero) {
        this.numero = numero;
        return this;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public NatureOrdonnance getNatureOrdonnance() {
        return natureOrdonnance;
    }

    public Ordonnance natureOrdonnance(NatureOrdonnance natureOrdonnance) {
        this.natureOrdonnance = natureOrdonnance;
        return this;
    }

    public void setNatureOrdonnance(NatureOrdonnance natureOrdonnance) {
        this.natureOrdonnance = natureOrdonnance;
    }

    public Long getUserInsertId() {
        return userInsertId;
    }

    public Ordonnance userInsertId(Long userInsertId) {
        this.userInsertId = userInsertId;
        return this;
    }

    public void setUserInsertId(Long userInsertId) {
        this.userInsertId = userInsertId;
    }

    public Long getUserUpdateId() {
        return userUpdateId;
    }

    public Ordonnance userUpdateId(Long userUpdateId) {
        this.userUpdateId = userUpdateId;
        return this;
    }

    public void setUserUpdateId(Long userUpdateId) {
        this.userUpdateId = userUpdateId;
    }

    public EtatOrdonnance getEtat() {
        return etat;
    }

    public Ordonnance etat(EtatOrdonnance etat) {
        this.etat = etat;
        return this;
    }

    public void setEtat(EtatOrdonnance etat) {
        this.etat = etat;
    }

    public Instant getDateDelivrance() {
        return dateDelivrance;
    }

    public Ordonnance dateDelivrance(Instant dateDelivrance) {
        this.dateDelivrance = dateDelivrance;
        return this;
    }

    public void setDateDelivrance(Instant dateDelivrance) {
        this.dateDelivrance = dateDelivrance;
    }

    public Instant getDateLastUpdate() {
        return dateLastUpdate;
    }

    public Ordonnance dateLastUpdate(Instant dateLastUpdate) {
        this.dateLastUpdate = dateLastUpdate;
        return this;
    }

    public void setDateLastUpdate(Instant dateLastUpdate) {
        this.dateLastUpdate = dateLastUpdate;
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
        Ordonnance ordonnance = (Ordonnance) o;
        if (ordonnance.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), ordonnance.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return "Ordonnance{" +
            "id=" + getId() +
            ", personnePhysiqueId=" + getPersonnePhysiqueId() +
            ", prestataireId=" + getPrestataireId() +
            ", numero='" + getNumero() + "'" +
            ", natureOrdonnance='" + getNatureOrdonnance() + "'" +
            ", userInsertId=" + getUserInsertId() +
            ", userUpdateId=" + getUserUpdateId() +
            ", etat='" + getEtat() + "'" +
            ", dateDelivrance='" + getDateDelivrance() + "'" +
            ", dateLastUpdate='" + getDateLastUpdate() + "'" +
            "}";
    }
}
