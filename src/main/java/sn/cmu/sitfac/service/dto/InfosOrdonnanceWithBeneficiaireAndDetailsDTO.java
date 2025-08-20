package sn.cmu.sitfac.service.dto;

import java.io.Serializable;
import java.util.List;

import sn.cmu.sitfac.service.DetailOrdonnanceMedicService;

/**
 * A DTO for the PersonnePhysique entity.
 */
public class InfosOrdonnanceWithBeneficiaireAndDetailsDTO implements Serializable {

    public InfosOrdonnanceWithBeneficiaireAndDetailsDTO() {

    }

   
    private OrdonnanceDTO ordonnance;

    private InfosBeneficiaireRechercheOrdonnanceDTO infosAssure;

    private PrestataireDTO prestataire;

    private List<DetailOrdonnanceMedicDTO> medicaments;

    private List<DetailOrdonnancePrestaDTO> prestations;

    public OrdonnanceDTO getOrdonnance() {
        return ordonnance;
    }

    public void setOrdonnance(OrdonnanceDTO ordonnance) {
        this.ordonnance = ordonnance;
    }

    public PrestataireDTO getPrestataire() {
        return prestataire;
    }

    public void setPrestataire(PrestataireDTO prestataire) {
        this.prestataire = prestataire;
    }

    public InfosBeneficiaireRechercheOrdonnanceDTO getInfosAssure() {
        return infosAssure;
    }

    public void setInfosAssure(InfosBeneficiaireRechercheOrdonnanceDTO infosAssure) {
        this.infosAssure = infosAssure;
    }

    public List<DetailOrdonnanceMedicDTO> getMedicaments() {
        return medicaments;
    }

    public void setMedicaments(List<DetailOrdonnanceMedicDTO> medicaments) {
        this.medicaments = medicaments;
    }

    public List<DetailOrdonnancePrestaDTO> getPrestations() {
        return prestations;
    }

    public void setPrestations(List<DetailOrdonnancePrestaDTO> prestations) {
        this.prestations = prestations;
    }

    

}
