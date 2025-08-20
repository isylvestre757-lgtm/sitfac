package sn.cmu.sitfac.service.dto;
import java.time.Instant;
import java.io.Serializable;
import java.util.Objects;
import sn.cmu.sitfac.domain.enumeration.NatureOrdonnance;
import sn.cmu.sitfac.domain.enumeration.EtatOrdonnance;

/**
 * A DTO for the Ordonnance entity.
 */
public class OrdonnanceDTO implements Serializable {

    private Long id;

    private Long personnePhysiqueId;

    private Long prestataireId;

    private String numero;

    private NatureOrdonnance natureOrdonnance;

    private Long userInsertId;

    private Long userUpdateId;

    private EtatOrdonnance etat;

    private Instant dateDelivrance;

    private Instant dateLastUpdate;


    public OrdonnanceDTO() {
    }


    public OrdonnanceDTO(Long id,Long personnePhysiqueId, Long prestataireId, String numero, NatureOrdonnance natureOrdonnance,
            EtatOrdonnance etat, Instant dateDelivrance) {
                this.id=id;
        this.personnePhysiqueId = personnePhysiqueId;
        this.prestataireId = prestataireId;
        this.numero = numero;
        this.natureOrdonnance = natureOrdonnance;
        this.etat = etat;
        this.dateDelivrance = dateDelivrance;
    }

    
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getPersonnePhysiqueId() {
        return personnePhysiqueId;
    }

    public void setPersonnePhysiqueId(Long personnePhysiqueId) {
        this.personnePhysiqueId = personnePhysiqueId;
    }

    public Long getPrestataireId() {
        return prestataireId;
    }

    public void setPrestataireId(Long prestataireId) {
        this.prestataireId = prestataireId;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public NatureOrdonnance getNatureOrdonnance() {
        return natureOrdonnance;
    }

    public void setNatureOrdonnance(NatureOrdonnance natureOrdonnance) {
        this.natureOrdonnance = natureOrdonnance;
    }

    public Long getUserInsertId() {
        return userInsertId;
    }

    public void setUserInsertId(Long userInsertId) {
        this.userInsertId = userInsertId;
    }

    public Long getUserUpdateId() {
        return userUpdateId;
    }

    public void setUserUpdateId(Long userUpdateId) {
        this.userUpdateId = userUpdateId;
    }

    public EtatOrdonnance getEtat() {
        return etat;
    }

    public void setEtat(EtatOrdonnance etat) {
        this.etat = etat;
    }

    public Instant getDateDelivrance() {
        return dateDelivrance;
    }

    public void setDateDelivrance(Instant dateDelivrance) {
        this.dateDelivrance = dateDelivrance;
    }

    public Instant getDateLastUpdate() {
        return dateLastUpdate;
    }

    public void setDateLastUpdate(Instant dateLastUpdate) {
        this.dateLastUpdate = dateLastUpdate;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        OrdonnanceDTO ordonnanceDTO = (OrdonnanceDTO) o;
        if (ordonnanceDTO.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), ordonnanceDTO.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return "OrdonnanceDTO{" +
            "id=" + getId() +
            ", personnePhysiqueId=" + getPersonnePhysiqueId() +
            ", prestataireId=" + getPrestataireId() +
            ", numero='" + getNumero() + "'" +
            ", natureOrdonnance='" + getNatureOrdonnance() + "'" +
            ", userInsertId=" + getUserInsertId() +
            ", userUpdateId=" + getUserUpdateId() +
            ", etat='" + getEtat() + "'" +
            ", dateDelivrance='" + getDateDelivrance() + "'" +
            ", dateLastUpdate='" + getDateLastUpdate() + "'" +
            "}";
    }

    
}
