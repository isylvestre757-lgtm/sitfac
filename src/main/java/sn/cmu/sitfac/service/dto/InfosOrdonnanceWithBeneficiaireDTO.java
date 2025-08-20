package sn.cmu.sitfac.service.dto;
import java.io.Serializable;

/**
 * A DTO for the PersonnePhysique entity.
 */
public class InfosOrdonnanceWithBeneficiaireDTO implements Serializable {

    public InfosOrdonnanceWithBeneficiaireDTO() {
        
    }

    private OrdonnanceDTO ordonnance;

    private BeneficiaireDTO  infosAssure;

    public OrdonnanceDTO getOrdonnance() {
        return ordonnance;
    }

    public void setOrdonnance(OrdonnanceDTO ordonnance) {
        this.ordonnance = ordonnance;
    }

    public BeneficiaireDTO getInfosAssure() {
        return infosAssure;
    }

    public void setInfosAssure(BeneficiaireDTO infosAssure) {
        this.infosAssure = infosAssure;
    }

    

}
