package sn.cmu.sitfac.service.dto;

import javax.validation.constraints.*;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the Prestation entity.
 */
public class PrestationTauxDto implements Serializable {

    private Long id;

    @NotNull
    private String code;

    @NotNull
    private String libelle;

    private Long taux;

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

        PrestationDTO prestationDTO = (PrestationDTO) o;
        if (prestationDTO.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), prestationDTO.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    public Long getTaux() {
        return taux;
    }

    public void setTaux(Long taux) {
        this.taux = taux;
    }

    @Override
    public String toString() {
        return "PrestationTauxDto [code=" + code + ", id=" + id + ", libelle=" + libelle + ", taux=" + taux
                +  "]";
    }

    
}
