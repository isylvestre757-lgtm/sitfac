package sn.cmu.sitfac.service.dto;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the Caisse entity.
 */
public class CaisseDTO implements Serializable {

    private Long id;

    private Long structureId;

    private Integer numero;

    private String nomCaisse;

    private Double solde;


    private Long typeCaisseId;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getStructureId() {
        return structureId;
    }

    public void setStructureId(Long structureId) {
        this.structureId = structureId;
    }

    public Integer getNumero() {
        return numero;
    }

    public void setNumero(Integer numero) {
        this.numero = numero;
    }

    public String getNomCaisse() {
        return nomCaisse;
    }

    public void setNomCaisse(String nomCaisse) {
        this.nomCaisse = nomCaisse;
    }

    public Double getSolde() {
        return solde;
    }

    public void setSolde(Double solde) {
        this.solde = solde;
    }

    public Long getTypeCaisseId() {
        return typeCaisseId;
    }

    public void setTypeCaisseId(Long typeCaisseId) {
        this.typeCaisseId = typeCaisseId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        CaisseDTO caisseDTO = (CaisseDTO) o;
        if (caisseDTO.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), caisseDTO.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return "CaisseDTO{" +
            "id=" + getId() +
            ", structureId=" + getStructureId() +
            ", numero=" + getNumero() +
            ", nomCaisse='" + getNomCaisse() + "'" +
            ", solde=" + getSolde() +
            ", typeCaisse=" + getTypeCaisseId() +
            "}";
    }
}
