package sn.cmu.sitfac.service.dto;
import java.io.Serializable;

/**
 * A DTO for the DetailFactureIndivPresta entity.
 */
public class DetailFactureIndivForfaitAvecLibelleDTO implements Serializable {


    private Double montant;
    private float tauxCouverture;
    private Double partClient;
    private Double partAssureur;
    private String forfait;
    

   
    public Double getMontant() {
        return montant;
    }

    public void setMontant(Double montant) {
        this.montant = montant;
    }

    public float getTauxCouverture() {
        return tauxCouverture;
    }

    public void setTauxCouverture(float tauxCouverture) {
        this.tauxCouverture = tauxCouverture;
    }

    public Double getPartClient() {
        return partClient;
    }

    public void setPartClient(Double partClient) {
        this.partClient = partClient;
    }

    public Double getPartAssureur() {
        return partAssureur;
    }

    public void setPartAssureur(Double partAssureur) {
        this.partAssureur = partAssureur;
    }

    public String getForfait() {
        return forfait;
    }

    public void setForfait(String forfait) {
        this.forfait = forfait;
    }

    @Override
    public String toString() {
        return "DetailFactureIndivPrestaAvecLibelleDto [montant=" + montant +
                ", partAssureur=" + partAssureur + ", partClient=" + partClient +
                ", forfait=" + forfait +  ", tauxCouverture=" + tauxCouverture + "]";
    }

    public DetailFactureIndivForfaitAvecLibelleDTO(Double montant, float tauxCouverture,
            Double partClient, Double partAssureur, String forfait) {
        this.montant = montant;
        this.tauxCouverture = tauxCouverture;
        this.partClient = partClient;
        this.partAssureur = partAssureur;
        this.forfait = forfait;
    }

    public DetailFactureIndivForfaitAvecLibelleDTO() {

    }

    
}
