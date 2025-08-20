package sn.cmu.sitfac.service.dto;
import javax.validation.constraints.*;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the TypeGroupe entity.
 */
public class TypeGroupeDTO implements Serializable {

    private Long id;

    @NotNull
    private String code;

    @NotNull
    private String libelle;

    private Double droitAdhesion;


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

    public Double getDroitAdhesion() {
        return droitAdhesion;
    }

    public void setDroitAdhesion(Double droitAdhesion) {
        this.droitAdhesion = droitAdhesion;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        TypeGroupeDTO typeGroupeDTO = (TypeGroupeDTO) o;
        if (typeGroupeDTO.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), typeGroupeDTO.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return "TypeGroupeDTO{" +
            "id=" + getId() +
            ", code='" + getCode() + "'" +
            ", libelle='" + getLibelle() + "'" +
            ", droitAdhesion=" + getDroitAdhesion() +
            "}";
    }
}
