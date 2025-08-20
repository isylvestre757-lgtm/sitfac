package sn.cmu.sitfac.domain;


import javax.persistence.*;

import java.io.Serializable;
import java.time.Instant;


/**
 * A TarifPrestaStructure.
 */
@Entity
@Table(name = "montantPrestaStructure")
public class TarifPrestaStructure implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "montant")
    private Double montant;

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

    @Column(name = "prestation_id")
    private Long prestation_id;

    // jhipster-needle-entity-add-field - JHipster will add fields here
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    



    public Double getMontant() {
        return montant;
    }

    public void setMontant(Double montant) {
        this.montant = montant;
    }

    public Long getPrestation_id() {
        return prestation_id;
    }

    public void setPrestation_id(Long prestation_id) {
        this.prestation_id = prestation_id;
    }

    public Instant getDate_creation() {
        return date_creation;
    }

    public void setDate_creation(Instant date_creation) {
        this.date_creation = date_creation;
    }

    public Long getId_user_insert() {
        return id_user_insert;
    }

    public void setId_user_insert(Long id_user_insert) {
        this.id_user_insert = id_user_insert;
    }

    public Instant getDate_last_update() {
        return date_last_update;
    }
    public void setDate_last_update(Instant date_last_update) {
        this.date_last_update = date_last_update;
    }

    public Long getId_last_user_update() {
        return id_last_user_update;
    }

    public void setId_last_user_update(Long id_last_user_update) {
        this.id_last_user_update = id_last_user_update;
    }

    public Long getStructure_id() {
        return structure_id;
    }
    public void setStructure_id(Long structure_id) {
        this.structure_id = structure_id;
    }
    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

 

    @Override
    public int hashCode() {
        return 31;
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        // TODO Auto-generated method stub
        return super.clone();
    }

    @Override
    public boolean equals(Object obj) {
        // TODO Auto-generated method stub
        return super.equals(obj);
    }

    @Override
    protected void finalize() throws Throwable {
        // TODO Auto-generated method stub
        super.finalize();
    }

    @Override
    public String toString() {
        return "TarifPrestaStructure [id=" + id + ", montant=" + montant + ", date_creation=" + date_creation
                + ", id_user_insert=" + id_user_insert + ", date_last_update=" + date_last_update
                + ", id_last_user_update=" + id_last_user_update + ", structure_id=" + structure_id + ", prestation_id="
                + prestation_id + "]";
    }

   
}
