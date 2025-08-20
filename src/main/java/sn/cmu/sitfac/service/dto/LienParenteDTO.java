package sn.cmu.sitfac.service.dto;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the LienParente entity.
 */
public class LienParenteDTO implements Serializable {

    private Long id;

    private String code;

    private String libelle;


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

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        LienParenteDTO lienParenteDTO = (LienParenteDTO) o;
        if (lienParenteDTO.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), lienParenteDTO.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return "LienParenteDTO{" +
            "id=" + getId() +
            ", code='" + getCode() + "'" +
            ", libelle='" + getLibelle() + "'" +
            "}";
    }
}
