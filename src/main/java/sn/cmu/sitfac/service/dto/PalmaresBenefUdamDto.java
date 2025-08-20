package sn.cmu.sitfac.service.dto;


public class PalmaresBenefUdamDto  {

    private Long nbrFacture;
    private Long idBeneficiaire;
    private double montantTotalFactureBeneficiaire;
    private BeneficiaireDTO beneficiaire;
    private Long nbrPrestation;

    public PalmaresBenefUdamDto(){

    }

    public PalmaresBenefUdamDto(Long nbrFacture, Long idBeneficiaire, double montantTotalFactureBeneficiaire) {
        this.nbrFacture = nbrFacture;
        this.idBeneficiaire = idBeneficiaire;
        this.montantTotalFactureBeneficiaire = montantTotalFactureBeneficiaire;
    }

    public PalmaresBenefUdamDto(Long idBeneficiaire, Long nbrPrestation){
        this.idBeneficiaire = idBeneficiaire;
        this.nbrPrestation = nbrPrestation;
    }

    public Long getNbrFacture() {
        return nbrFacture;
    }

    public void setNbrFacture(Long nbrFacture) {
        this.nbrFacture = nbrFacture;
    }

    public Long getIdBeneficiaire() {
        return idBeneficiaire;
    }

    public void setIdBeneficiaire(Long idBeneficiaire) {
        this.idBeneficiaire = idBeneficiaire;
    }

    public double getMontantTotalFactureBeneficiaire() {
        return montantTotalFactureBeneficiaire;
    }

    public void setMontantTotalFactureBeneficiaire(double montantTotalFactureBeneficiaire) {
        this.montantTotalFactureBeneficiaire = montantTotalFactureBeneficiaire;
    }




    public BeneficiaireDTO getBeneficiaire() {
        return beneficiaire;
    }

    public void setBeneficiaire(BeneficiaireDTO beneficiaire) {
        this.beneficiaire = beneficiaire;
    }



    @Override
    public String toString() {
        return "PalmaresBenefUdamDto [idBeneficiaire=" + idBeneficiaire + ", montantTotalFactureBeneficiaire="
                + montantTotalFactureBeneficiaire + ", nbrFacture=" + nbrFacture + ", nbrPrestation=" + nbrPrestation
                + ", beneficiaire=" + beneficiaire + "]";
    }

    public Long getNbrPrestation() {
        return nbrPrestation;
    }

    public void setNbrPrestation(Long nbrPrestation) {
        this.nbrPrestation = nbrPrestation;
    }




}
