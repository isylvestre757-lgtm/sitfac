package sn.cmu.sitfac.service.dto;

import java.io.Serializable;
import java.util.List;

import sn.cmu.sitfac.service.DetailOrdonnanceMedicService;

/**
 * A DTO for the PersonnePhysique entity.
 */
public class InfosFactureIndivsWithAssureAndDetailsDto implements Serializable {

    public InfosFactureIndivsWithAssureAndDetailsDto() {

    }

    private FactureIndividuelDTO facture;

    private InfosAssureRechercheFactureIndivDto infosAssure;

    private String assureur;

    public FactureIndividuelDTO getFacture() {
        return facture;
    }

    public void setFacture(FactureIndividuelDTO facture) {
        this.facture = facture;
    }

    public InfosAssureRechercheFactureIndivDto getInfosAssure() {
        return infosAssure;
    }

    public void setInfosAssure(InfosAssureRechercheFactureIndivDto infosAssure) {
        this.infosAssure = infosAssure;
    }

    public String getAssureur() {
        return assureur;
    }

    public void setAssureur(String assureur) {
        this.assureur = assureur;
    }





}
