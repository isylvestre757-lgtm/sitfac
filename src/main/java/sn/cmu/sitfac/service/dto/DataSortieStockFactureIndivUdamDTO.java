package sn.cmu.sitfac.service.dto;

import java.io.Serializable;
import java.util.List;

/**
 * A DTO for the list of DataSortieStockFactureIndivUdamDTO entity.
 */
public class DataSortieStockFactureIndivUdamDTO implements Serializable {

    private List<ForfaitChoisiDTO> forfaits;

    private Long idStructure;

    private Long idUser;

    private Long idFactureIndiv;

    public List<ForfaitChoisiDTO> getForfaits() {
        return forfaits;
    }

    public void setForfaits(List<ForfaitChoisiDTO> forfaits) {
        this.forfaits = forfaits;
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
