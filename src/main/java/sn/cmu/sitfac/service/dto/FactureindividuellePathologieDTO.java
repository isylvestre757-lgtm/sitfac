package sn.cmu.sitfac.service.dto;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the FactureindividuellePathologie entity.
 */
public class FactureindividuellePathologieDTO implements Serializable {

    private Long id;


    private Long factureIndividuelId;

    private Long pathologieId;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getFactureIndividuelId() {
        return factureIndividuelId;
    }

    public void setFactureIndividuelId(Long factureIndividuelId) {
        this.factureIndividuelId = factureIndividuelId;
    }

    public Long getPathologieId() {
        return pathologieId;
    }

    public void setPathologieId(Long pathologieId) {
        this.pathologieId = pathologieId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        FactureindividuellePathologieDTO factureindividuellePathologieDTO = (FactureindividuellePathologieDTO) o;
        if (factureindividuellePathologieDTO.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), factureindividuellePathologieDTO.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return "FactureindividuellePathologieDTO{" +
            "id=" + getId() +
            ", factureIndividuel=" + getFactureIndividuelId() +
            ", pathologie=" + getPathologieId() +
            "}";
    }
}
