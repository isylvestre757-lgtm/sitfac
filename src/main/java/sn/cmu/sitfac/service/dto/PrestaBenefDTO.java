package sn.cmu.sitfac.service.dto;

import java.io.Serializable;

public class PrestaBenefDTO implements Serializable{
    
    private TypeBenefDTO typeBeneficiaire;
    private Long nombrePresta;


    public PrestaBenefDTO() {
    }


    public PrestaBenefDTO(TypeBenefDTO typeBeneficiaire, Long nombrePresta) {
        this.typeBeneficiaire = typeBeneficiaire;
        this.nombrePresta = nombrePresta;
    }


    public TypeBenefDTO getTypeBeneficiaire() {
        return this.typeBeneficiaire;
    }

    public void setTypeBeneficiaire(TypeBenefDTO typeBeneficiaire) {
        this.typeBeneficiaire = typeBeneficiaire;
    }

    public Long getNombrePresta() {
        return this.nombrePresta;
    }

    public void setNombrePresta(Long nombrePresta) {
        this.nombrePresta = nombrePresta;
    }



}
