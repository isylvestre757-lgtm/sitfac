package sn.cmu.sitfac.service.dto;
import javax.validation.constraints.*;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the NatureOperation entity.
 */
public class NatureOperationDTO implements Serializable {

    private Long id;

    @NotNull
    private String code;

    @NotNull
    private String libelle;

    private String impacterCaisse;


    private Long typeOperationId;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public String getImpacterCaisse() {
        return impacterCaisse;
    }

    public void setImpacterCaisse(String impacterCaisse) {
        this.impacterCaisse = impacterCaisse;
    }

    public Long getTypeOperationId() {
        return typeOperationId;
    }

    public void setTypeOperationId(Long typeOperationId) {
        this.typeOperationId = typeOperationId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        NatureOperationDTO natureOperationDTO = (NatureOperationDTO) o;
        if (natureOperationDTO.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), natureOperationDTO.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return "NatureOperationDTO{" +
            "id=" + getId() +
            ", code='" + getCode() + "'" +
            ", libelle='" + getLibelle() + "'" +
            ", impacterCaisse='" + getImpacterCaisse() + "'" +
            ", typeOperation=" + getTypeOperationId() +
            "}";
    }
}
