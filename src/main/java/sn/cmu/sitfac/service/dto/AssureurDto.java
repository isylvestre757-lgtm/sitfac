package sn.cmu.sitfac.service.dto;
import java.io.Serializable;

/**
 * A DTO for the AssureurDto.
 */
public class AssureurDto implements Serializable {

    public AssureurDto() {
        
    }

    private Long structureId;

    private Long mutuelleId;

    private String libelle;

    public Long getStructureId() {
        return structureId;
    }

    public void setStructureId(Long structureId) {
        this.structureId = structureId;
    }

    public Long getMutuelleId() {
        return mutuelleId;
    }

    public void setMutuelleId(Long mutuelleId) {
        this.mutuelleId = mutuelleId;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    

    
}
