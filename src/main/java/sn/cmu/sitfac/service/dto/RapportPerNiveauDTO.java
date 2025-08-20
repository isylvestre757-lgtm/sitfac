package sn.cmu.sitfac.service.dto;

import java.io.Serializable;
import java.util.List;

/**
 * RapportRegionalDTO
 */
public class RapportPerNiveauDTO implements Serializable {

    private PyramideSanitaireDTO pyramideSanitaire ;
    private List<RapportRegionalDTO> rapportRegionaux;

    public PyramideSanitaireDTO getPyramideSanitaire() {
        return pyramideSanitaire;
    }

    public void setPyramideSanitaire(PyramideSanitaireDTO pyramideSanitaire) {
        this.pyramideSanitaire = pyramideSanitaire;
    }

    public List<RapportRegionalDTO> getRapportRegionaux() {
        return rapportRegionaux;
    }

    public void setRapportRegionaux(List<RapportRegionalDTO> rapportRegionaux) {
        this.rapportRegionaux = rapportRegionaux;
    }

     
    
    
}