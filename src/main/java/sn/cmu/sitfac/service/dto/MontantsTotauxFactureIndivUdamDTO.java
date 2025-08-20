package sn.cmu.sitfac.service.dto;

import java.util.List;

/**
 * A DTO for the FactureIndivAvecDetail entity.
 */
public class MontantsTotauxFactureIndivUdamDTO  {

    private Double mntTotal;

    private Double ticketModerateur;

    private Double tiersPayant ;

    public MontantsTotauxFactureIndivUdamDTO(Double mntTotal, Double ticketModerateur, Double tiersPayant){
        this.mntTotal = mntTotal;
        this.ticketModerateur = ticketModerateur;
        this.tiersPayant = tiersPayant;
    }

    public Double getMntTotal() {
        return mntTotal;
    }



    public void setMntTotal(Double mntTotal) {
        this.mntTotal = mntTotal;
    }

    public Double getTicketModerateur() {
        return ticketModerateur;
    }

    public void setTicketModerateur(Double ticketModerateur) {
        this.ticketModerateur = ticketModerateur;
    }

    public Double getTiersPayant() {
        return tiersPayant;
    }

    public void setTiersPayant(Double tiersPayant) {
        this.tiersPayant = tiersPayant;
    }

    @Override
    public String toString() {
        return "MontantsTotauxFactureIndivUdamDTO [mntTotal=" + mntTotal + ", ticketModerateur=" + ticketModerateur
                + ", tiersPayant=" + tiersPayant + "]";
    }


}
