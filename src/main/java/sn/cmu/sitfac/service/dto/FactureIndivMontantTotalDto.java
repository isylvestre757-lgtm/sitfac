package sn.cmu.sitfac.service.dto;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;


/**
 * A DTO for the Cotisation entity.
 */
public class FactureIndivMontantTotalDto implements Serializable {

    
    private List<InfosFactureIndivsWithAssureAndDetailsDto> factures;

    private MontantsTotauxFactureIndivDto montantTotal ;

    public List<InfosFactureIndivsWithAssureAndDetailsDto> getFactures() {
        return factures;
    }

    public void setFactures(List<InfosFactureIndivsWithAssureAndDetailsDto> factures) {
        this.factures = factures;
    }

    public MontantsTotauxFactureIndivDto getMontantTotal() {
        return montantTotal;
    }

    public void setMontantTotal(MontantsTotauxFactureIndivDto montantTotal) {
        this.montantTotal = montantTotal;
    }

    @Override
    public String toString() {
        return "FactureIndivMontantTotalDto [factures=" + factures + ", montantTotal=" + montantTotal + "]";
    }

    
    
}
