package sn.cmu.sitfac.service.dto;


public class PalmaresPrestataireDto{
    private Long nbrFacture;
    private Long idPrestataire;
    private double montantTotalFacture;
    private Long nbrPrestation;
    private PrestataireDTO prestataire;
    private Long prestationId;
    private double montantPrestation;
    private PrestationDTO prestation;

    public PalmaresPrestataireDto(){
        
    }

    public PalmaresPrestataireDto(Long nbrFacture,Long idPrestataire,double montantTotalFacture){
        this.nbrFacture = nbrFacture;
        this.idPrestataire = idPrestataire;
        this.montantTotalFacture = montantTotalFacture;
    }

    public PalmaresPrestataireDto(Long idPrestataire, Long nbrPrestation){
        this.idPrestataire = idPrestataire;
        this.nbrPrestation = nbrPrestation;
    }

    public PalmaresPrestataireDto(Long idPrestataire,Long prestationId, Long nbrPrestation, double montantPrestation){
        this.idPrestataire = idPrestataire;
        this.prestationId= prestationId;
        this.nbrPrestation = nbrPrestation;
        this.montantPrestation = montantPrestation;
    }

    public Long getNbrFacture() {
        return nbrFacture;
    }

    public void setNbrFacture(Long nbrFacture) {
        this.nbrFacture = nbrFacture;
    }

    public Long getIdPrestataire() {
        return idPrestataire;
    }

    public void setIdPrestataire(Long idPrestataire) {
        this.idPrestataire = idPrestataire;
    }

    public double getMontantTotalFacture() {
        return montantTotalFacture;
    }

    public void setMontantTotalFacture(double montantTotalFacture) {
        this.montantTotalFacture = montantTotalFacture;
    }

    public Long getNbrPrestation() {
        return nbrPrestation;
    }

    public void setNbrPrestation(Long nbrPrestation) {
        this.nbrPrestation = nbrPrestation;
    }

    public PrestataireDTO getPrestataire() {
        return prestataire;
    }

    public void setPrestataire(PrestataireDTO prestataire) {
        this.prestataire = prestataire;
    }
    
    public Long getPrestationId() {
        return prestationId;
    }

    public void setPrestationId(Long prestationId) {
        this.prestationId = prestationId;
    }

    public double getMontantPrestation() {
        return montantPrestation;
    }

    public void setMontantPrestation(double montantPrestation) {
        this.montantPrestation = montantPrestation;
    }

    public PrestationDTO getPrestation() {
        return prestation;
    }

    public void setPrestation(PrestationDTO prestation) {
        this.prestation = prestation;
    }

    @Override
    public String toString() {
        return "PalmaresPrestataireDto [idPrestataire=" + idPrestataire + ", montantPrestation=" + montantPrestation
                + ", montantTotalFacture=" + montantTotalFacture + ", nbrFacture=" + nbrFacture + ", nbrPrestation="
                + nbrPrestation + ", prestataire=" + prestataire + ", prestation=" + prestation + ", prestationId="
                + prestationId + "]";
    }



    
}