package sn.cmu.sitfac.service.dto;
import java.io.Serializable;
import java.util.List;
/**
 * A DTO for the {@link sn.cmu.sitfac.domain. PrestationStructure} entity.
 */
public class  PrestationStructureDTO implements Serializable {
    
    private Long id;
    private Long prestationId;
    //private PrestationDTO prestation;
    private Long structureId;
    
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
   
    public Long getPrestationId() {
        return prestationId;
    }

    public void setPrestationId(Long prestationId) {
        this.prestationId = prestationId;
    }

    public Long getStructureId() {
        return structureId;
    }

    public void setStructureId(Long structureId) {
        this.structureId = structureId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof  PrestationStructureDTO)) {
            return false;
        }

        return id != null && id.equals((( PrestationStructureDTO) o).id);
    }

    @Override
    public int hashCode() {
        return 31;
    }

    // prettier-ignore
    @Override
    public String toString() {
        return " PrestationStructureDTO{" +
            "id=" + getId() +
            ", prestation=" + getPrestationId()+
            ", structureId=" + getStructureId() +
            "}";
    }
}
