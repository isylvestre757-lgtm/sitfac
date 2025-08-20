package sn.cmu.sitfac.service.dto;

import java.time.Instant;
import java.io.Serializable;
import sn.cmu.sitfac.domain.enumeration.EtatServices;

/**
 * A DTO for the {@link sn.cmu.sitfac.domain.Services} entity.
 */
public class ServicesDTO implements Serializable {
    
    private Long id;

    private String code;

    private String libelle;

    private EtatServices etat;

    private Instant date_creation;

    private Long id_user_insert;

    private Instant date_last_update;

    private Long id_last_user_update;

    private Long structure_id;

    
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

    public EtatServices getEtat() {
        return etat;
    }

    public void setEtat(EtatServices etat) {
        this.etat = etat;
    }

    public Instant getDate_creation() {
        return date_creation;
    }

    public void setDate_creation(Instant date_creation) {
        this.date_creation = date_creation;
    }

    public Long getId_user_insert() {
        return id_user_insert;
    }

    public void setId_user_insert(Long id_user_insert) {
        this.id_user_insert = id_user_insert;
    }

    public Instant getDate_last_update() {
        return date_last_update;
    }

    public void setDate_last_update(Instant date_last_update) {
        this.date_last_update = date_last_update;
    }

    public Long getId_last_user_update() {
        return id_last_user_update;
    }

    public void setId_last_user_update(Long id_last_user_update) {
        this.id_last_user_update = id_last_user_update;
    }

    public Long getStructure_id() {
        return structure_id;
    }

    public void setStructure_id(Long structure_id) {
        this.structure_id = structure_id;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ServicesDTO)) {
            return false;
        }

        return id != null && id.equals(((ServicesDTO) o).id);
    }

    @Override
    public int hashCode() {
        return 31;
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ServicesDTO{" +
            "id=" + getId() +
            ", code='" + getCode() + "'" +
            ", libelle='" + getLibelle() + "'" +
            ", etat='" + getEtat() + "'" +
            ", date_creation='" + getDate_creation() + "'" +
            ", id_user_insert=" + getId_user_insert() +
            ", date_last_update='" + getDate_last_update() + "'" +
            ", id_last_user_update=" + getId_last_user_update() +
            ", structure_id=" + getStructure_id() +
            "}";
    }
}
