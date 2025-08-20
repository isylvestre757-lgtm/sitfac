package sn.cmu.sitfac.service.dto;
import javax.validation.constraints.*;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the DetailFactureGlobal entity.
 */
public class DetailFactureGlobalDTO implements Serializable {

    private Long id;


    private Long factureGlobaleId;

    private Long factureIndividuelId;

    private FactureGlobaleDTO factureGlobale;
    private FactureIndividuelDTO factureIndividuel;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getFactureGlobaleId() {
        return factureGlobaleId;
    }

    public void setFactureGlobaleId(Long factureGlobaleId) {
        this.factureGlobaleId = factureGlobaleId;
    }

    public Long getFactureIndividuelId() {
        return factureIndividuelId;
    }

    public void setFactureIndividuelId(Long factureIndividuelId) {
        this.factureIndividuelId = factureIndividuelId;
    }

    

    public FactureGlobaleDTO getFactureGlobale() {
        return factureGlobale;
    }

    public void setFactureGlobale(FactureGlobaleDTO factureGlobale) {
        this.factureGlobale = factureGlobale;
    }

    public FactureIndividuelDTO getFactureIndividuel() {
        return factureIndividuel;
    }

    public void setFactureIndividuel(FactureIndividuelDTO factureIndividuel) {
        this.factureIndividuel = factureIndividuel;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        DetailFactureGlobalDTO detailFactureGlobalDTO = (DetailFactureGlobalDTO) o;
        if (detailFactureGlobalDTO.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), detailFactureGlobalDTO.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return "DetailFactureGlobalDTO{" +
            "id=" + getId() +
            ", factureGlobale=" + getFactureGlobaleId() +
            ", factureIndividuel=" + getFactureIndividuelId() +
            "}";
    }
}
