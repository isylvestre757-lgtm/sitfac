package sn.cmu.sitfac.domain;


import javax.persistence.*;

import java.io.Serializable;
import java.time.Instant;

import sn.cmu.sitfac.domain.enumeration.EtatServices;

/**
 * A Services.
 */
@Entity
@Table(name = "services")
public class Services implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "code")
    private String code;

    @Column(name = "libelle")
    private String libelle;

    @Enumerated(EnumType.STRING)
    @Column(name = "etat")
    private EtatServices etat;

    @Column(name = "date_creation")
    private Instant date_creation;

    @Column(name = "id_user_insert")
    private Long id_user_insert;

    @Column(name = "date_last_update")
    private Instant date_last_update;

    @Column(name = "id_last_user_update")
    private Long id_last_user_update;

    @Column(name = "structure_id")
    private Long structure_id;

    // jhipster-needle-entity-add-field - JHipster will add fields here
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public Services code(String code) {
        this.code = code;
        return this;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLibelle() {
        return libelle;
    }

    public Services libelle(String libelle) {
        this.libelle = libelle;
        return this;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public EtatServices getEtat() {
        return etat;
    }

    public Services etat(EtatServices etat) {
        this.etat = etat;
        return this;
    }

    public void setEtat(EtatServices etat) {
        this.etat = etat;
    }

    public Instant getDate_creation() {
        return date_creation;
    }

    public Services date_creation(Instant date_creation) {
        this.date_creation = date_creation;
        return this;
    }

    public void setDate_creation(Instant date_creation) {
        this.date_creation = date_creation;
    }

    public Long getId_user_insert() {
        return id_user_insert;
    }

    public Services id_user_insert(Long id_user_insert) {
        this.id_user_insert = id_user_insert;
        return this;
    }

    public void setId_user_insert(Long id_user_insert) {
        this.id_user_insert = id_user_insert;
    }

    public Instant getDate_last_update() {
        return date_last_update;
    }

    public Services date_last_update(Instant date_last_update) {
        this.date_last_update = date_last_update;
        return this;
    }

    public void setDate_last_update(Instant date_last_update) {
        this.date_last_update = date_last_update;
    }

    public Long getId_last_user_update() {
        return id_last_user_update;
    }

    public Services id_last_user_update(Long id_last_user_update) {
        this.id_last_user_update = id_last_user_update;
        return this;
    }

    public void setId_last_user_update(Long id_last_user_update) {
        this.id_last_user_update = id_last_user_update;
    }

    public Long getStructure_id() {
        return structure_id;
    }

    public Services structure_id(Long structure_id) {
        this.structure_id = structure_id;
        return this;
    }

    public void setStructure_id(Long structure_id) {
        this.structure_id = structure_id;
    }
    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Services)) {
            return false;
        }
        return id != null && id.equals(((Services) o).id);
    }

    @Override
    public int hashCode() {
        return 31;
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Services{" +
            "id=" + getId() +
            ", code='" + getCode() + "'" +
            ", libelle='" + getLibelle() + "'" +
            ", etat='" + getEtat() + "'" +
            ", date_creation='" + getDate_creation() + "'" +
            ", id_user_insert=" + getId_user_insert() +
            ", date_last_update='" + getDate_last_update() + "'" +
            ", id_last_user_update=" + getId_last_user_update() +
            ", structure_id=" + getStructure_id() +
            "}";
    }
}
