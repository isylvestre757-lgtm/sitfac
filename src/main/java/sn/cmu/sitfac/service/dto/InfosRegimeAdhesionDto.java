package sn.cmu.sitfac.service.dto;
import java.io.Serializable;
/**
 * A DTO for the InfosRegimeAdhesionDto.
 */
public class InfosRegimeAdhesionDto implements Serializable {

    private Long idAssure;

    private String codeAssure;

    private Long typeBeneficiaireId;

    private String typeBeneficiaire;

    private Long structureId;

    private Long regimeId;

    private String regime;

    private String codeRegime;

    public Long getIdAssure() {
        return idAssure;
    }

    public void setIdAssure(Long idAssure) {
        this.idAssure = idAssure;
    }

    public String getCodeAssure() {
        return codeAssure;
    }

    public void setCodeAssure(String codeAssure) {
        this.codeAssure = codeAssure;
    }

    public Long getTypeBeneficiaireId() {
        return typeBeneficiaireId;
    }

    public void setTypeBeneficiaireId(Long typeBeneficiaireId) {
        this.typeBeneficiaireId = typeBeneficiaireId;
    }

    public String getTypeBeneficiaire() {
        return typeBeneficiaire;
    }

    public void setTypeBeneficiaire(String typeBeneficiaire) {
        this.typeBeneficiaire = typeBeneficiaire;
    }

    public Long getStructureId() {
        return structureId;
    }

    public void setStructureId(Long structureId) {
        this.structureId = structureId;
    }

    public Long getRegimeId() {
        return regimeId;
    }

    public void setRegimeId(Long regimeId) {
        this.regimeId = regimeId;
    }

    public String getRegime() {
        return regime;
    }

    public void setRegime(String regime) {
        this.regime = regime;
    }

    public String getCodeRegime() {
        return codeRegime;
    }

    public void setCodeRegime(String codeRegime) {
        this.codeRegime = codeRegime;
    }

    @Override
    public String toString() {
        return "InfosRegimeAdhesionDto [codeAssure=" + codeAssure + ", codeRegime=" + codeRegime + ", idAssure="
                + idAssure + ", regime=" + regime + ", regimeId=" + regimeId + ", structureId=" + structureId
                + ", typeBeneficiaire=" + typeBeneficiaire + ", typeBeneficiaireId=" + typeBeneficiaireId + "]";
    }

    

    


}
