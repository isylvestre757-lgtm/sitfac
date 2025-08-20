package sn.cmu.sitfac.domain;

import javax.persistence.*;

import java.io.Serializable;



/**
 * A  PrestationStructure.
 */
@Entity
@Table(name = "prestation_structure")
public class  PrestationStructure implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "prestation_id")
    private Long prestationId;
    @Column(name = "structure_id")
    private Long structureId;

    // jhipster-needle-entity-add-field - JHipster will add fields here
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    
    public Long getPrestationId() {
        return prestationId;
    }

    public  PrestationStructure prestationId(Long prestationId) {
        this.prestationId = prestationId;
        return this;
    }

    public void setPrestationId(Long prestationId) {
        this.prestationId = prestationId;
    }
    

    public Long getStructureId() {
        return structureId;
    }

    public  PrestationStructure structureId(Long structureId) {
        this.structureId = structureId;
        return this;
    }

    public void setStructureId(Long structureId) {
        this.structureId = structureId;
    }
    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof  PrestationStructure)) {
            return false;
        }
        return id != null && id.equals((( PrestationStructure) o).id);
    }

    @Override
    public int hashCode() {
        return 31;
    }

    // prettier-ignore
    @Override
    public String toString() {
        return " PrestationStructure{" +
            "id=" + getId() +
            ", prestationId='" + getPrestationId() + "'" +
            ", structureId='" + getStructureId() + "'" +
            "}";
    }
}
