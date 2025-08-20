package sn.cmu.sitfac.service.dto;

import javax.validation.constraints.*;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the TypePrestataire entity.
 */
public class TypePrestataireDTO implements Serializable {

    private Long id;

    @NotNull
    private String code;

    @NotNull
    private String libelle;

    private TableValeurDTO categorie;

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

  

    public TableValeurDTO getCategorie() {
		return categorie;
	}

	public void setCategorie(TableValeurDTO categorie) {
		this.categorie = categorie;
	}

	@Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        TypePrestataireDTO typePrestataireDTO = (TypePrestataireDTO) o;
        if (typePrestataireDTO.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), typePrestataireDTO.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return "TypePrestataireDTO{" +
            "id=" + getId() +
            ", code='" + getCode() + "'" +
            ", libelle='" + getLibelle() + "'" +
            ", categorie=" + getCategorie() +
            "}";
    }
}
