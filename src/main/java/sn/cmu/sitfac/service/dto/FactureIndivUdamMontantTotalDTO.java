package sn.cmu.sitfac.service.dto;

import java.io.Serializable;
import java.util.List;


/**
 * A DTO for the Cotisation entity.
 */
public class FactureIndivUdamMontantTotalDTO implements Serializable {


    private List<InfosFactureIndivsWithBeneficiaireAndDetailsDTO> factures;

    private MontantsTotauxFactureIndivUdamDTO montantTotal ;

    public List<InfosFactureIndivsWithBeneficiaireAndDetailsDTO> getFactures() {
        return factures;
    }

    public void setFactures(List<InfosFactureIndivsWithBeneficiaireAndDetailsDTO> factures) {
        this.factures = factures;
    }

    public MontantsTotauxFactureIndivUdamDTO getMontantTotal() {
        return montantTotal;
    }

    public void setMontantTotal(MontantsTotauxFactureIndivUdamDTO montantTotal) {
        this.montantTotal = montantTotal;
    }

    @Override
    public String toString() {
        return "FactureIndivUdamMontantTotalDTO [factures=" + factures + ", montantTotal=" + montantTotal + "]";
    }



}
