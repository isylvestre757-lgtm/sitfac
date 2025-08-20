package sn.cmu.sitfac.service.dto;

import java.time.Instant;
import java.io.Serializable;

/**
 * A DTO for the {@link sn.cmu.sitfac.domain.TarifPrestaStructure} entity.
 */
public class TarifPrestaStructureDTO implements Serializable {
    
    private Long id;

    private Instant date_creation;

    private Long id_user_insert;

    private Instant date_last_update;

    private Long id_last_user_update;

    private Long structure_id;

    private Long prestation_id;

    private Double montant;

    
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TarifPrestaStructureDTO)) {
            return false;
        }

        return id != null && id.equals(((TarifPrestaStructureDTO) o).id);
    }

    @Override
    public int hashCode() {
        return 31;
    }

    public Long getPrestation_id() {
        return prestation_id;
    }

    public void setPrestation_id(Long prestation_id) {
        this.prestation_id = prestation_id;
    }

    public Double getMontant() {
        return montant;
    }

    public void setMontant(Double montant) {
        this.montant = montant;
    }

    @Override
    public String toString() {
        return "TarifPrestaStructureDTO [id=" + id + ", date_creation=" + date_creation + ", id_user_insert="
                + id_user_insert + ", date_last_update=" + date_last_update + ", id_last_user_update="
                + id_last_user_update + ", structure_id=" + structure_id + ", prestation_id=" + prestation_id
                + ", montant=" + montant + "]";
    }

    

}
