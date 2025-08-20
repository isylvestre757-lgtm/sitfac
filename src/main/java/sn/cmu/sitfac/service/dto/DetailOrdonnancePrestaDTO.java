package sn.cmu.sitfac.service.dto;
import java.util.Objects;

/**
 * A DTO for the DetailOrdonnancePresta entity.
 */
public class DetailOrdonnancePrestaDTO  {

    private Long id;

    private Long prestationId;

    private PrestationDTO prestation;

    private Double montant;

    private Integer quantitePrescrite;

    private Integer quantiteFournie;

    private OrdonnanceDTO ordonnance;

    private Double tauxCouverture;

    



    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getPrestationId() {
        return prestationId;
    }

    public void setPrestationId(Long prestationId) {
        this.prestationId = prestationId;
    }

    public Double getMontant() {
        return montant;
    }

    public void setMontant(Double montant) {
        this.montant = montant;
    }

    public Integer getQuantitePrescrite() {
        return quantitePrescrite;
    }

    public void setQuantitePrescrite(Integer quantitePrescrite) {
        this.quantitePrescrite = quantitePrescrite;
    }

    public Integer getQuantiteFournie() {
        return quantiteFournie;
    }

    public void setQuantiteFournie(Integer quantiteFournie) {
        this.quantiteFournie = quantiteFournie;
    }

    public PrestationDTO getPrestation() {
        return prestation;
    }

    public void setPrestation(PrestationDTO prestation) {
        this.prestation = prestation;
    }
    
    public OrdonnanceDTO getOrdonnance() {
        return ordonnance;
    }

    public void setOrdonnance(OrdonnanceDTO ordonnance) {
        this.ordonnance = ordonnance;
    }

    
    
    

    @Override
    public String toString() {
        return "DetailOrdonnancePrestaDTO [id=" + id + ", montant=" + montant + ", ordonnance=" + ordonnance
                + ", prestation=" + prestation + ", prestationId=" + prestationId + ", quantiteFournie="
                + quantiteFournie + ", quantitePrescrite=" + quantitePrescrite + "]";
    }

    public Double getTauxCouverture() {
        return tauxCouverture;
    }

    public void setTauxCouverture(Double tauxCouverture) {
        this.tauxCouverture = tauxCouverture;
    }

    

    
}
