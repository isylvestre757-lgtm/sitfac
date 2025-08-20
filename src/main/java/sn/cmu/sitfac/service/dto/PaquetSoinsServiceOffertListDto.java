package sn.cmu.sitfac.service.dto;
import java.util.List;

/**
 * A DTO for the PaquetSoinsServiceOffertListDto.
 */
public class PaquetSoinsServiceOffertListDto {

    private List<PaquetSoinsServiceOffertDTO> paquetSoinsServiceOfferts;

    public List<PaquetSoinsServiceOffertDTO> getPaquetSoinsServiceOfferts() {
        return paquetSoinsServiceOfferts;
    }

    public void setPaquetSoinsServiceOfferts(List<PaquetSoinsServiceOffertDTO> paquetSoinsServiceOfferts) {
        this.paquetSoinsServiceOfferts = paquetSoinsServiceOfferts;
    }

    
}
