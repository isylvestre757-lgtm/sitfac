package sn.cmu.sitfac.service.dto;
import java.io.Serializable;

/**
 * A DTO for the DetailFactureIndivPresta entity.
 */
public class DetailFactureIndivPrestaAvecLibelleDto implements Serializable {

    private Double montant;
    private int qteNbreJour;
    private String mesure;
    private float tauxCouverture;
    private Double partClient;
    private Double partAssureur;
    private String prestation;

    public Double getMontant() {
        return montant;
    }

    public void setMontant(Double montant) {
        this.montant = montant;
    }

    public int getQteNbreJour() {
        return qteNbreJour;
    }

    public void setQteNbreJour(int qteNbreJour) {
        this.qteNbreJour = qteNbreJour;
    }

    public String getMesure() {
        return mesure;
    }

    public void setMesure(String mesure) {
        this.mesure = mesure;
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

    public String getPrestation() {
        return prestation;
    }

    public void setPrestation(String prestation) {
        this.prestation = prestation;
    }

    @Override
    public String toString() {
        return "DetailFactureIndivPrestaAvecLibelleDto [mesure=" + mesure + ", montant=" + montant + ", partAssureur="
                + partAssureur + ", partClient=" + partClient + ", prestation=" + prestation + ", qteNbreJour="
                + qteNbreJour + ", tauxCouverture=" + tauxCouverture + "]";
    }

    public DetailFactureIndivPrestaAvecLibelleDto(Double montant, int qteNbreJour, String mesure, float tauxCouverture,
            Double partClient, Double partAssureur, String prestation) {
        this.montant = montant;
        this.qteNbreJour = qteNbreJour;
        this.mesure = mesure;
        this.tauxCouverture = tauxCouverture;
        this.partClient = partClient;
        this.partAssureur = partAssureur;
        this.prestation = prestation;
    }

    public DetailFactureIndivPrestaAvecLibelleDto() {

    }

    
    

    
}
