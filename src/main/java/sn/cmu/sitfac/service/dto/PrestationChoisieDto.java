package sn.cmu.sitfac.service.dto;

import java.util.List;

/**
 * A DTO for the PrestationChoisieDto entity.
 */
public class PrestationChoisieDto  {
    private Long idFactureIndiv;
    private PrestationDTO prestation;
    private Double montant;
    private int qteNbreJour;
    private String mesure;
    private float tauxCouverture;
    private Double partClient;
    private Double partAssureur;
    private List<PrestationProduitStockDto> produits;

    public PrestationDTO getPrestation() {
        return prestation;
    }

    public void setPrestation(PrestationDTO prestation) {
        this.prestation = prestation;
    }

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

    public List<PrestationProduitStockDto> getProduits() {
        return produits;
    }

    public void setProduits(List<PrestationProduitStockDto> produits) {
        this.produits = produits;
    }

    public Long getIdFactureIndiv() {
        return idFactureIndiv;
    }

    public void setIdFactureIndiv(Long idFactureIndiv) {
        this.idFactureIndiv = idFactureIndiv;
    }

    
}
