package sn.cmu.sitfac.service.dto;

import java.io.Serializable;

/**
 * RapportRegionalDTO
 */
public class RapportTypeBeneficiaireDTO implements Serializable {

    private Long prestataireId ;
    private Long typeBeneficiaireId;
    private Long nombreMois;
    private Double montant;

    public Long getPrestataireId() {
        return prestataireId;
    }

    public void setPrestataireId(Long prestataireId) {
        this.prestataireId = prestataireId;
    }

     

     

    public Double getMontant() {
        return montant;
    }

    public void setMontant(Double montant) {
        this.montant = montant;
    }

    

    public Long getTypeBeneficiaireId() {
        return typeBeneficiaireId;
    }

    public void setTypeBeneficiaireId(Long typeBeneficiaireId) {
        this.typeBeneficiaireId = typeBeneficiaireId;
    }

    public Long getNombreMois() {
        return nombreMois;
    }

    public void setNombreMois(Long nombreMois) {
        this.nombreMois = nombreMois;
    }

    public RapportTypeBeneficiaireDTO(Long prestataireId, Long nombreMois, Double montant) {
        this.prestataireId = prestataireId;
        this.nombreMois = nombreMois;
        this.montant = montant;
    }


    
}