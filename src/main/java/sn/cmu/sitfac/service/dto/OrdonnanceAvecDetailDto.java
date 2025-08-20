package sn.cmu.sitfac.service.dto;

import java.util.List;

/**
 * A DTO for the FactureIndivAvecDetail entity.
 */
public class OrdonnanceAvecDetailDto  {

    private OrdonnanceDTO ordonnance;

    private List<DetailOrdonnanceMedicDTO> medicaments;

    private List<DetailOrdonnancePrestaDTO> prestations;

    private String natureOrdonnance;

    private UserInfosDTO userInfos ;

    private InfosOrdonnanceDto infosOrdonnance;

    public OrdonnanceDTO getOrdonnance() {
        return ordonnance;
    }

    public void setOrdonnance(OrdonnanceDTO ordonnance) {
        this.ordonnance = ordonnance;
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

    public String getNatureOrdonnance() {
        return natureOrdonnance;
    }

    public void setNatureOrdonnance(String natureOrdonnance) {
        this.natureOrdonnance = natureOrdonnance;
    }

    public InfosOrdonnanceDto getInfosOrdonnance() {
        return infosOrdonnance;
    }

    public void setInfosOrdonnance(InfosOrdonnanceDto infosOrdonnance) {
        this.infosOrdonnance = infosOrdonnance;
    }

    public UserInfosDTO getUserInfos() {
        return userInfos;
    }

    public void setUserInfos(UserInfosDTO userInfos) {
        this.userInfos = userInfos;
    }

    
    

    
}
