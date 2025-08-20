package sn.cmu.sitfac.service.dto;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the MotifRejetFacture entity.
 */
public class MotifRejetFactureDTO implements Serializable {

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

        MotifRejetFactureDTO motifRejetFactureDTO = (MotifRejetFactureDTO) o;
        if (motifRejetFactureDTO.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), motifRejetFactureDTO.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return "MotifRejetFactureDTO{" +
            "id=" + getId() +
            ", code='" + getCode() + "'" +
            ", libelle='" + getLibelle() + "'" +
            "}";
    }
}
