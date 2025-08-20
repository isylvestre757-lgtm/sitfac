package sn.cmu.sitfac.service.dto;

import java.io.Serializable;
import java.util.List;

/**
 * A DTO for the list of DataSortieStockFactureIndivDto entity.
 */
public class DataSortieStockFactureIndivDto implements Serializable {

    private List<PrestationChoisieDto> prestations;

    private Long idStructure;

    private Long idUser;

    private Long idFactureIndiv;

    public List<PrestationChoisieDto> getPrestations() {
        return prestations;
    }

    public void setPrestations(List<PrestationChoisieDto> prestations) {
        this.prestations = prestations;
    }

    public Long getIdStructure() {
        return idStructure;
    }

    public void setIdStructure(Long idStructure) {
        this.idStructure = idStructure;
    }

    public Long getIdUser() {
        return idUser;
    }

    public void setIdUser(Long idUser) {
        this.idUser = idUser;
    }

    public Long getIdFactureIndiv() {
        return idFactureIndiv;
    }

    public void setIdFactureIndiv(Long idFactureIndiv) {
        this.idFactureIndiv = idFactureIndiv;
    }
 
    
    
    
}
