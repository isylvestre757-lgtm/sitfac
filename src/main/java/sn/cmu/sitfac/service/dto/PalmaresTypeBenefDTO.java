package sn.cmu.sitfac.service.dto;

import java.io.Serializable;
import java.util.List;

public class PalmaresTypeBenefDTO implements Serializable{
    
    private List<PrestaBenefDTO> prestaBenef;
    private String dateDebut;
    private String dateFin;
    private Long idStructure;


    public PalmaresTypeBenefDTO() {
    }


    public PalmaresTypeBenefDTO(List<PrestaBenefDTO> prestaBenef, String dateDebut, String dateFin, Long idStructure) {
        this.prestaBenef = prestaBenef;
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.idStructure = idStructure;
    }


    public List<PrestaBenefDTO> getPrestaBenef() {
        return this.prestaBenef;
    }

    public void setPrestaBenef(List<PrestaBenefDTO> prestaBenef) {
        this.prestaBenef = prestaBenef;
    }

    public String getDateDebut() {
        return this.dateDebut;
    }

    public void setDateDebut(String dateDebut) {
        this.dateDebut = dateDebut;
    }

    public String getDateFin() {
        return this.dateFin;
    }

    public void setDateFin(String dateFin) {
        this.dateFin = dateFin;
    }

    public Long getIdStructure() {
        return this.idStructure;
    }

    public void setIdStructure(Long idStructure) {
        this.idStructure = idStructure;
    }

}
