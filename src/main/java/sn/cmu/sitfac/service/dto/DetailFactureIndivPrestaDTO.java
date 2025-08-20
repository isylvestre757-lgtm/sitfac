package sn.cmu.sitfac.service.dto;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the DetailFactureIndivPresta entity.
 */
public class DetailFactureIndivPrestaDTO implements Serializable {



    private Long id;

    private Double montant;

    private Integer quantite;

    private String mesure;

    private Long tauxCouverture;

    private Long prestationId;

    private PrestationDTO prestation;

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

    public String getMesure() {
        return mesure;
    }

    public void setMesure(String mesure) {
        this.mesure = mesure;
    }

    public Long getTauxCouverture() {
        return tauxCouverture;
    }

    public void setTauxCouverture(Long tauxCouverture) {
        this.tauxCouverture = tauxCouverture;
    }

    public Long getPrestationId() {
        return prestationId;
    }

    public void setPrestationId(Long prestationId) {
        this.prestationId = prestationId;
    }

    public PrestationDTO getPrestation() {
        return this.prestation;
    }

    public void setPrestation(PrestationDTO prestation) {
        this.prestation = prestation;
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

        DetailFactureIndivPrestaDTO detailFactureIndivPrestaDTO = (DetailFactureIndivPrestaDTO) o;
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
        return "DetailFactureIndivPrestaDTO{" +
            "id=" + getId() +
            ", montant=" + getMontant() +
            ", quantite=" + getQuantite() +
            ", mesure='" + getMesure() + "'" +
            ", tauxCouverture=" + getTauxCouverture() +
            ", prestationId=" + getPrestationId() +
            ", factureIndividuel=" + getFactureIndividuel() +
            ", prestation=" + getPrestation() +
            ", Proveance='"+ getProvenance() +
            "}";
    }

    public FactureIndividuelDTO getFactureIndividuel() {
        return factureIndividuel;
    }

    public void setFactureIndividuel(FactureIndividuelDTO factureIndividuel) {
        this.factureIndividuel = factureIndividuel;
    }
    public DetailFactureIndivPrestaDTO() {

    }
    public DetailFactureIndivPrestaDTO(Long id, Double montant, Integer quantite, String mesure, Long tauxCouverture,
            Long prestationId, FactureIndividuelDTO factureIndividuel) {
        this.id = id;
        this.montant = montant;
        this.quantite = quantite;
        this.mesure = mesure;
        this.tauxCouverture = tauxCouverture;
        this.prestationId = prestationId;
        this.factureIndividuel = factureIndividuel;
    }
}
