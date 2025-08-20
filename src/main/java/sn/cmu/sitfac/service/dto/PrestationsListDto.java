package sn.cmu.sitfac.service.dto;

import java.util.List;

/**
 * A DTO for the PrestationsListDto entity.
 */
public class PrestationsListDto  {

    private  List<PrestationDTO> prestations;

    public List<PrestationDTO> getPrestations() {
        return prestations;
    }

    public void setPrestations(List<PrestationDTO> prestations) {
        this.prestations = prestations;
    }

    
   
}
