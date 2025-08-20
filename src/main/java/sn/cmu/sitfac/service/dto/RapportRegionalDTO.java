package sn.cmu.sitfac.service.dto;

import java.io.Serializable;

/**
 * RapportRegionalDTO
 */
public class RapportRegionalDTO implements Serializable {

    private Long prestataireId ;
    private PrestataireDTO prestataire;
    private Long pyramideSanitaireId;

    private Long nombreMoisSesame = 0L;
    private Double montantSesame;

    private Long nombreMoisCesarienne = 0L;
    private Double montantCesarienne;

    private Long nombreMois0A5ans = 0L;;
    private Double montant0A5ans;

    private Long nombreMoisDialyse = 0L;
    private Double montantDialyse;

    private Long nombreMoisTotalAnnee = 0L;
    private Double montantTotalAnnee;

    private Long typeBeneficiaireId;
    private TypeBeneficiaireDTO typeBeneficiaire;

    public Long getPrestataireId() {
        return prestataireId;
    }

    public void setPrestataireId(Long prestataireId) {
        this.prestataireId = prestataireId;
    }

    public PrestataireDTO getPrestataire() {
        return prestataire;
    }

    public void setPrestataire(PrestataireDTO prestataire) {
        this.prestataire = prestataire;
    }

    public Long getNombreMoisSesame() {
        return nombreMoisSesame;
    }

    public void setNombreMoisSesame(Long nombreMoisSesame) {
        this.nombreMoisSesame = nombreMoisSesame;
    }

    public Double getMontantSesame() {
        return montantSesame;
    }

    public void setMontantSesame(Double montantSesame) {
        this.montantSesame = montantSesame;
    }

    public Long getNombreMoisCesarienne() {
        return nombreMoisCesarienne;
    }

    public void setNombreMoisCesarienne(Long nombreMoisCesarienne) {
        this.nombreMoisCesarienne = nombreMoisCesarienne;
    }

    public Double getMontantCesarienne() {
        return montantCesarienne;
    }

    public void setMontantCesarienne(Double montantCesarienne) {
        this.montantCesarienne = montantCesarienne;
    }

    public Long getNombreMois0A5ans() {
        return nombreMois0A5ans;
    }

    public void setNombreMois0A5ans(Long nombreMois0A5ans) {
        this.nombreMois0A5ans = nombreMois0A5ans;
    }

    public Double getMontant0A5ans() {
        return montant0A5ans;
    }

    public void setMontant0A5ans(Double montant0a5ans) {
        montant0A5ans = montant0a5ans;
    }

    public Long getNombreMoisDialyse() {
        return nombreMoisDialyse;
    }

    public void setNombreMoisDialyse(Long nombreMoisDialyse) {
        this.nombreMoisDialyse = nombreMoisDialyse;
    }

    public Double getMontantDialyse() {
        return montantDialyse;
    }

    public void setMontantDialyse(Double montantDialyse) {
        this.montantDialyse = montantDialyse;
    }

    public Long getNombreMoisTotalAnnee() {
        return nombreMoisTotalAnnee;
    }

    public void setNombreMoisTotalAnnee(Long nombreMoisTotalAnnee) {
        this.nombreMoisTotalAnnee = nombreMoisTotalAnnee;
    }

    public Double getMontantTotalAnnee() {
        return montantTotalAnnee;
    }

    public void setMontantTotalAnnee(Double montantTotalAnnee) {
        this.montantTotalAnnee = montantTotalAnnee;
    }

    public Long getTypeBeneficiaireId() {
        return typeBeneficiaireId;
    }

    public void setTypeBeneficiaireId(Long typeBeneficiaireId) {
        this.typeBeneficiaireId = typeBeneficiaireId;
    }

    public TypeBeneficiaireDTO getTypeBeneficiaire() {
        return typeBeneficiaire;
    }

    public void setTypeBeneficiaire(TypeBeneficiaireDTO typeBeneficiaire) {
        this.typeBeneficiaire = typeBeneficiaire;
    }

    

    public RapportRegionalDTO(Long prestataireId) {
        this.prestataireId = prestataireId;
    }

    public RapportRegionalDTO(Long prestataireId, Long typeBeneficiaireId) {
        this.prestataireId = prestataireId;
        this.typeBeneficiaireId = typeBeneficiaireId;
    }

    public Long getPyramideSanitaireId() {
        return pyramideSanitaireId;
    }

    public void setPyramideSanitaireId(Long pyramideSanitaireId) {
        this.pyramideSanitaireId = pyramideSanitaireId;
    }

    
    
    
}