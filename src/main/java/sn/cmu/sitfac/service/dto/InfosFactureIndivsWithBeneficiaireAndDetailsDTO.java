package sn.cmu.sitfac.service.dto;

import java.io.Serializable;
import java.util.List;


/**
 * A DTO for the PersonnePhysique entity.
 */
public class InfosFactureIndivsWithBeneficiaireAndDetailsDTO implements Serializable {

    public InfosFactureIndivsWithBeneficiaireAndDetailsDTO() {

    }

    private FactureIndividuelDTO facture;

    private InfosAssureRechercheFactureIndivUdamDTO infosbeneficiaire;

    private String assureur;

    public FactureIndividuelDTO getFacture() {
        return facture;
    }

    public void setFacture(FactureIndividuelDTO facture) {
        this.facture = facture;
    }

    public InfosAssureRechercheFactureIndivUdamDTO getInfosBeneficiaire() {
        return infosbeneficiaire;
    }

    public void setInfosBeneficiaire(InfosAssureRechercheFactureIndivUdamDTO infosbeneficiaire) {
        this.infosbeneficiaire = infosbeneficiaire;
    }


    public String getAssureur() {
        return assureur;
    }

    public void setAssureur(String assureur) {
        this.assureur = assureur;
    }


    @Override
    public String toString() {
        return "InfosFactureIndivsWithBeneficiaireAndDetailsDTO [assureur=" + assureur + ", facture=" + facture
                + ", infosbeneficiaire=" + infosbeneficiaire + "]";
    }



}
