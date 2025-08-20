package sn.cmu.sitfac.service.dto;
import java.io.Serializable;
import java.util.List;

/**
 * A DTO for the InfosDashboardDto.
 */
public class InfosDashboardDto implements Serializable {

    public InfosDashboardDto() {
        
    }

    private Long nbreFacture;

    private Long nbrePatient;

    private Long nbreMoyenPatient;

    private Long moyenneFactureParPatient;

    private Long nbreFactureEnvoyee;

    private Long nbreFactureEnTraitement;

    private Long nbreFactureReglee;

    private Double montantTotal;

    private Double montantMoyen;
    
    private List<InfosFactureIndividuelleFiltreDto> lastFactures;


    public Long getNbreFacture() {
        return this.nbreFacture;
    }

    public void setNbreFacture(Long nbreFacture) {
        this.nbreFacture = nbreFacture;
    }

    public Long getNbrePatient() {
        return this.nbrePatient;
    }

    public void setNbrePatient(Long nbrePatient) {
        this.nbrePatient = nbrePatient;
    }

    public Long getNbreMoyenPatient() {
        return this.nbreMoyenPatient;
    }

    public void setNbreMoyenPatient(Long nbreMoyenPatient) {
        this.nbreMoyenPatient = nbreMoyenPatient;
    }

    public Long getMoyenneFactureParPatient() {
        return this.moyenneFactureParPatient;
    }

    public void setMoyenneFactureParPatient(Long moyenneFactureParPatient) {
        this.moyenneFactureParPatient = moyenneFactureParPatient;
    }

    public Long getNbreFactureEnvoyee() {
        return this.nbreFactureEnvoyee;
    }

    public void setNbreFactureEnvoyee(Long nbreFactureEnvoyee) {
        this.nbreFactureEnvoyee = nbreFactureEnvoyee;
    }

    public Long getNbreFactureEnTraitement() {
        return this.nbreFactureEnTraitement;
    }

    public void setNbreFactureEnTraitement(Long nbreFactureEnTraitement) {
        this.nbreFactureEnTraitement = nbreFactureEnTraitement;
    }

    public Long getNbreFactureReglee() {
        return this.nbreFactureReglee;
    }

    public void setNbreFactureReglee(Long nbreFactureReglee) {
        this.nbreFactureReglee = nbreFactureReglee;
    }

    public Double getMontantTotal() {
        return this.montantTotal;
    }

    public void setMontantTotal(Double montantTotal) {
        this.montantTotal = montantTotal;
    }

    public Double getMontantMoyen() {
        return this.montantMoyen;
    }

    public void setMontantMoyen(Double montantMoyen) {
        this.montantMoyen = montantMoyen;
    }

    

    public List<InfosFactureIndividuelleFiltreDto> getLastFactures() {
        return this.lastFactures;
    }

    public void setLastFactures(List<InfosFactureIndividuelleFiltreDto> lastFactures) {
        this.lastFactures = lastFactures;
    }

    @Override
    public String toString() {
        return "{" +
            " nbreFacture='" + getNbreFacture() + "'" +
            ", nbrePatient='" + getNbrePatient() + "'" +
            ", nbreMoyenPatient='" + getNbreMoyenPatient() + "'" +
            ", moyenneFactureParPatient='" + getMoyenneFactureParPatient() + "'" +
            ", nbreFactureEnvoyee='" + getNbreFactureEnvoyee() + "'" +
            ", nbreFactureEnTraitement='" + getNbreFactureEnTraitement() + "'" +
            ", nbreFactureReglee='" + getNbreFactureReglee() + "'" +
            ", montantTotal='" + getMontantTotal() + "'" +
            ", montantMoyen='" + getMontantMoyen() + "'" +
            ", lastFactures='" + getLastFactures() + "'" +
            "}";
    }

    


}
