package sn.cmu.sitfac.service.dto;

import java.util.List;

/**
 * A DTO for the MontantTotalSuiviActesFactureIndivDto.
 */
public class MontantTotalSuiviActesFactureIndivDto  {

    private MontantsTotauxFactureIndivDto mntTotal;

    private List<SuiviActesFactureIndivDto> suiviActes;

    public MontantsTotauxFactureIndivDto getMntTotal() {
        return mntTotal;
    }

    public void setMntTotal(MontantsTotauxFactureIndivDto mntTotal) {
        this.mntTotal = mntTotal;
    }

    public List<SuiviActesFactureIndivDto> getSuiviActes() {
        return suiviActes;
    }

    public void setSuiviActes(List<SuiviActesFactureIndivDto> suiviActes) {
        this.suiviActes = suiviActes;
    }

}
