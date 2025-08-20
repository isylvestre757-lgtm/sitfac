package sn.cmu.sitfac.service.dto;
import java.io.Serializable;

/**
 * A DTO for the PersonnePhysique entity.
 */
public class InfosOrdonnanceWithAssureDto implements Serializable {

    public InfosOrdonnanceWithAssureDto() {
        
    }

    private OrdonnanceDTO ordonnance;

    private InfosAssureRechercheOrdonnanceDto infosAssure;

    public OrdonnanceDTO getOrdonnance() {
        return ordonnance;
    }

    public void setOrdonnance(OrdonnanceDTO ordonnance) {
        this.ordonnance = ordonnance;
    }

    public InfosAssureRechercheOrdonnanceDto getInfosAssure() {
        return infosAssure;
    }

    public void setInfosAssure(InfosAssureRechercheOrdonnanceDto infosAssure) {
        this.infosAssure = infosAssure;
    }

    

}
