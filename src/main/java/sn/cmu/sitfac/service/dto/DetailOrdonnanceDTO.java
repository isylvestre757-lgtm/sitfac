package sn.cmu.sitfac.service.dto;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the DetailOrdonnance entity.
 */
public class DetailOrdonnanceDTO implements Serializable {

    private Long id;


    private OrdonnanceDTO ordonnance;

    private FactureIndividuelDTO factureIndividuel;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
     
    
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        DetailOrdonnanceDTO detailOrdonnanceDTO = (DetailOrdonnanceDTO) o;
        if (detailOrdonnanceDTO.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), detailOrdonnanceDTO.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return "DetailOrdonnanceDTO{" +
            "id=" + getId() +
            ", ordonnance=" + getOrdonnance() +
            ", factureIndividuel=" + getFactureIndividuel() +
            "}";
    }

    public OrdonnanceDTO getOrdonnance() {
        return ordonnance;
    }

    public void setOrdonnance(OrdonnanceDTO ordonnance) {
        this.ordonnance = ordonnance;
    }

    public FactureIndividuelDTO getFactureIndividuel() {
        return factureIndividuel;
    }

    public void setFactureIndividuel(FactureIndividuelDTO factureIndividuel) {
        this.factureIndividuel = factureIndividuel;
    }
}
