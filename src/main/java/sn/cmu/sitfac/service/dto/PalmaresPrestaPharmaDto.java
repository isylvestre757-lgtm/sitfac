package sn.cmu.sitfac.service.dto;

public class PalmaresPrestaPharmaDto{

    private Long nbrFacture;
    private Long idPrestataire;
    private double montantTotalFacture;
    private Long nbrOrdonnance;
    private PrestataireDTO prestataire;
    private Long prestationId;
    private Long medicamentId;
    private double montantOrdonnance;
    private OrdonnanceDTO ordonnance;
    private MedicamentDTO medicament;

    public PalmaresPrestaPharmaDto() {
    }

    public PalmaresPrestaPharmaDto(Long nbrFacture, Long idPrestataire, double montantTotalFacture) {
        this.nbrFacture = nbrFacture;
        this.idPrestataire = idPrestataire;
        this.montantTotalFacture = montantTotalFacture;
    }

    public PalmaresPrestaPharmaDto(Long idPrestataire, Long nbrOrdonnance) {
        this.idPrestataire = idPrestataire;
        this.nbrOrdonnance = nbrOrdonnance;
    }

    public PalmaresPrestaPharmaDto(Long idPrestataire,Long medicamentId, Long nbrOrdonnance, 
            double montantOrdonnance) {
        this.idPrestataire = idPrestataire;
        this.medicamentId = medicamentId;
        this.nbrOrdonnance = nbrOrdonnance;
        this.montantOrdonnance = montantOrdonnance;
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

    public Long getNbrOrdonnance() {
        return nbrOrdonnance;
    }

    public void setNbrOrdonnance(Long nbrOrdonnance) {
        this.nbrOrdonnance = nbrOrdonnance;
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

    public double getMontantOrdonnance() {
        return montantOrdonnance;
    }

    public void setMontantOrdonnance(double montantOrdonnance) {
        this.montantOrdonnance = montantOrdonnance;
    }

    public OrdonnanceDTO getOrdonnance() {
        return ordonnance;
    }

    public void setOrdonnance(OrdonnanceDTO ordonnance) {
        this.ordonnance = ordonnance;
    }

    public Long getMedicamentId() {
        return medicamentId;
    }

    public void setMedicamentId(Long medicamentId) {
        this.medicamentId = medicamentId;
    }


    public MedicamentDTO getMedicament() {
        return medicament;
    }

    public void setMedicament(MedicamentDTO medicament) {
        this.medicament = medicament;
    }

    @Override
    public String toString() {
        return "PalmaresPrestaPharmaDto [idPrestataire=" + idPrestataire + ", medicament=" + medicament
                + ", medicamentId=" + medicamentId + ", montantOrdonnance=" + montantOrdonnance
                + ", montantTotalFacture=" + montantTotalFacture + ", nbrFacture=" + nbrFacture + ", nbrOrdonnance="
                + nbrOrdonnance + ", ordonnance=" + ordonnance + ", prestataire=" + prestataire + ", prestationId="
                + prestationId + "]";
    }

  

    
    
  
}