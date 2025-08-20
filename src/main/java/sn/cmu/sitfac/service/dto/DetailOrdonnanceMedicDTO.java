package sn.cmu.sitfac.service.dto;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the DetailOrdonnanceMedic entity.
 */
public class DetailOrdonnanceMedicDTO implements Serializable {

    private Long id;

    private Double montant;

    private Long medicamentId;

    private MedicamentDTO medicament;

    private Integer quantitePrescrite;

    private Integer quantiteFournie;

    private OrdonnanceDTO ordonnance;
    
    private String posologie;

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

    public Long getMedicamentId() {
        return medicamentId;
    }

    public void setMedicamentId(Long medicamentId) {
        this.medicamentId = medicamentId;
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

    public OrdonnanceDTO getOrdonnance() {
        return ordonnance;
    }

    public void setOrdonnance(OrdonnanceDTO ordonnance) {
        this.ordonnance = ordonnance;
    }

    public MedicamentDTO getMedicament() {
        return medicament;
    }

    public void setMedicament(MedicamentDTO medicament) {
        this.medicament = medicament;
    }
   

    public String getPosologie() {
		return posologie;
	}

	public void setPosologie(String posologie) {
		this.posologie = posologie;
	}

	@Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        DetailOrdonnanceMedicDTO detailOrdonnanceMedicDTO = (DetailOrdonnanceMedicDTO) o;
        if (detailOrdonnanceMedicDTO.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), detailOrdonnanceMedicDTO.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return "DetailOrdonnanceMedicDTO{" +
            "id=" + getId() +
            ", montant=" + getMontant() +
            ", medicamentId=" + getMedicamentId() +
            ", quantitePrescrite=" + getQuantitePrescrite() +
            ", quantiteFournie=" + getQuantiteFournie() +
            ", ordonnance=" + getOrdonnance() +
            ", posologie=" + getPosologie() +
            "}";
    }

    
}
