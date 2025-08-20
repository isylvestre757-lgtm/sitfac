package sn.cmu.sitfac.service.dto;

import java.util.List;

/**
 * A DTO for the ForfaitChoisiDTO entity.
 */
public class ForfaitChoisiDTO  {
    private Long idFactureIndiv;
    private ForfaitDTO forfait;
    private Double montant;
    private float tauxCouverture;
    private Double partClient;
    private Double partAssureur;
 
    public ForfaitDTO getForfait() {
        return forfait;
    }

    public void setForfait(ForfaitDTO forfait) {
        this.forfait = forfait;
    }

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

    public Long getIdFactureIndiv() {
        return idFactureIndiv;
    }

    public void setIdFactureIndiv(Long idFactureIndiv) {
        this.idFactureIndiv = idFactureIndiv;
    }

    @Override
    public String toString() {
        return "ForfaitChoisiDTO [idFactureIndiv=" + idFactureIndiv + ", montant=" + montant + ", partAssureur="
                + partAssureur + ", partClient=" + partClient + ", forfait=" + forfait + ", tauxCouverture="
                + tauxCouverture + "]";
    }

    
}
