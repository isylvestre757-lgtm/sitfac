package sn.cmu.sitfac.service.dto;

import java.util.List;

/**
 * A DTO for the PrestationsListDto entity.
 */
public class DetailOrdonnancePrestasListDto  {

    private  List<DetailOrdonnancePrestaDTO> detailOrdonnancePrestas;

    public List<DetailOrdonnancePrestaDTO> getDetailOrdonnancePrestas() {
        return detailOrdonnancePrestas;
    }

    public void setDetailOrdonnancePrestas(List<DetailOrdonnancePrestaDTO> detailOrdonnancePrestas) {
        this.detailOrdonnancePrestas = detailOrdonnancePrestas;
    }

    

    
   
}
