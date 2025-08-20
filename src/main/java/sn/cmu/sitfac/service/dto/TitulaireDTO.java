package sn.cmu.sitfac.service.dto;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the Titulaire entity.
 */
public class TitulaireDTO implements Serializable {

    private Long id;


    private PersonnePhysiqueDTO souscripteur;

    private Boolean estEmploye;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public PersonnePhysiqueDTO getSouscripteur() {
        return souscripteur;
    }

    public void setSouscripteur(PersonnePhysiqueDTO personnePhysique) {
        this.souscripteur = personnePhysique;
    }

    public Boolean getEstEmploye() {
        return estEmploye;
    }

    public void setEstEmploye(Boolean estEmploye) {
        this.estEmploye = estEmploye;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        TitulaireDTO titulaireDTO = (TitulaireDTO) o;
        if (titulaireDTO.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), titulaireDTO.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return "TitulaireDTO{" +
            "id=" + getId() +
            ", souscripteur=" + getSouscripteur() +
            ", estEmploye=" + getEstEmploye() +
            "}";
    }
}
