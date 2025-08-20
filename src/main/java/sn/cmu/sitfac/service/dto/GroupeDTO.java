package sn.cmu.sitfac.service.dto;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the Groupe entity.
 */
public class GroupeDTO implements Serializable {

    private Long id;

    private String denomination;

    private String description;

    private TypeGroupeDTO typeGroupe;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDenomination() {
        return denomination;
    }

    public void setDenomination(String denomination) {
        this.denomination = denomination;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

   
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        GroupeDTO groupeDTO = (GroupeDTO) o;
        if (groupeDTO.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), groupeDTO.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return "GroupeDTO{" +
            "id=" + getId() +
            ", denomination='" + getDenomination() + "'" +
            ", description='" + getDescription() + "'" +
            ", typeGroupe=" + getTypeGroupe() +
            "}";
    }

    /**
     * @return the typeGroupe
     */
    public TypeGroupeDTO getTypeGroupe() {
        return typeGroupe;
    }

    /**
     * @param typeGroupe the typeGroupe to set
     */
    public void setTypeGroupe(TypeGroupeDTO typeGroupe) {
        this.typeGroupe = typeGroupe;
    }
}
