package sn.cmu.sitfac.service.dto;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the DetailFactureIndivPresta entity.
 */
public class DetailFactureIndivForfaitDTO implements Serializable {



    private Long id;

    private Double montant;

    private Integer quantite;

    private Long tauxCouverture;

    private Long forfaitId;

    private ForfaitDTO forfait;

      // abalde
      private String provenance;

    private FactureIndividuelDTO factureIndividuel;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Double getMontant() {
        return montant;
    }

    public void setMontant(Double montant) {
        this.montant = montant;
    }

    public Integer getQuantite() {
        return quantite;
    }

    public void setQuantite(Integer quantite) {
        this.quantite = quantite;
    }

    public Long getTauxCouverture() {
        return tauxCouverture;
    }

    public void setTauxCouverture(Long tauxCouverture) {
        this.tauxCouverture = tauxCouverture;
    }

    public Long getForfaitId() {
        return forfaitId;
    }

    public void setForfaitId(Long forfaitId) {
        this.forfaitId = forfaitId;
    }

    public ForfaitDTO getForfait() {
        return this.forfait;
    }

    public void setForfait(ForfaitDTO forfait) {
        this.forfait = forfait;
    }

    public String getProvenance() {
        return provenance;
    }

    public void setProvenance(String provenance){
        this.provenance = provenance;
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        DetailFactureIndivForfaitDTO detailFactureIndivPrestaDTO = (DetailFactureIndivForfaitDTO) o;
        if (detailFactureIndivPrestaDTO.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), detailFactureIndivPrestaDTO.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return "DetailFactureIndivForfaitDTO{" +
            "id=" + getId() +
            ", montant=" + getMontant() +
            ", quantite=" + getQuantite() +
            ", tauxCouverture=" + getTauxCouverture() +
            ", forfaitId=" + getForfaitId() +
            ", factureIndividuel=" + getFactureIndividuel() +
            ", forfait=" + getForfait() +
            ", Proveance='"+ getProvenance() +
            "}";
    }

    public FactureIndividuelDTO getFactureIndividuel() {
        return factureIndividuel;
    }

    public void setFactureIndividuel(FactureIndividuelDTO factureIndividuel) {
        this.factureIndividuel = factureIndividuel;
    }
    public DetailFactureIndivForfaitDTO() {

    }
    public DetailFactureIndivForfaitDTO(Long id, Double montant, Integer quantite, String mesure, Long tauxCouverture,
            Long forfaitId, FactureIndividuelDTO factureIndividuel) {
        this.id = id;
        this.montant = montant;
        this.quantite = quantite;
        this.tauxCouverture = tauxCouverture;
        this.forfaitId = forfaitId;
        this.factureIndividuel = factureIndividuel;
    }
}
