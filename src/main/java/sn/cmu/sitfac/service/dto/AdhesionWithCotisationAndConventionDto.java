package sn.cmu.sitfac.service.dto;

/**
 * A DTO for the Adhesion entity.
 */
public class AdhesionWithCotisationAndConventionDto  {

    private AdhesionDTO adhesion;

    private CotisationDTO cotisation;

    private ConventionDTO convention;

    /* public AdhesionWithCotisationAndConventionDto(AdhesionDTO adhesion, CotisationDTO cotisation, ConventionDTO convention){
        this.adhesion = adhesion;
        this.cotisation = cotisation;
        this.convention = convention;
    } */

    /**
     * @return the adhesion
     */
    public AdhesionDTO getAdhesion() {
        return adhesion;
    }

    /**
     * @param adhesion the adhesion to set
     */
    public void setAdhesion(AdhesionDTO adhesion) {
        this.adhesion = adhesion;
    }

    public CotisationDTO getCotisation() {
        return cotisation;
    }

    public void setCotisation(CotisationDTO cotisation) {
        this.cotisation = cotisation;
    }

    public ConventionDTO getConvention() {
        return convention;
    }

    public void setConvention(ConventionDTO convention) {
        this.convention = convention;
    }

    
}
