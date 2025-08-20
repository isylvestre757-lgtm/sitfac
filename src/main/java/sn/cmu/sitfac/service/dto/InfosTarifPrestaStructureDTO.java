package sn.cmu.sitfac.service.dto;

import java.io.Serializable;
import java.time.Instant;
import java.util.Arrays;
import java.util.Objects;

/**
 * A DTO for the {@link sn.cmu.udam.domain.PaquetSoinUnitePrestation} entity.
 */
public class InfosTarifPrestaStructureDTO implements Serializable {

    private Long id;

    private Instant dateCreation;

    private Instant dateSuppression;

   // private Boolean etat;

    private Long userInsertId;

    private Long userDeleteId;

    private Long structureId;


    private Double montant;

   private  TarifPrestaStructureDTO[] prestationsChoisis;
   //private  InfosTarifPrestaStructureDTO[] infosTarifPrestaStructure;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Instant getDateCreation() {
        return dateCreation;
    }

    public void setDateCreation(Instant dateCreation) {
        this.dateCreation = dateCreation;
    }

    public Instant getDateSuppression() {
        return dateSuppression;
    }

    

    public void setDateSuppression(Instant dateSuppression) {
        this.dateSuppression = dateSuppression;
    }
    public TarifPrestaStructureDTO[] getPrestationsChoisis() {
        return prestationsChoisis;
    }

    public void setPrestationsChoisis(TarifPrestaStructureDTO[] prestationsChoisis) {
        this.prestationsChoisis = prestationsChoisis;
    }

   /*  public InfosTarifPrestaStructureDTO[] getInfosTarifPrestaStructure() {
        return infosTarifPrestaStructure;
    }

    public void setInfosTarifPrestaStructure(InfosTarifPrestaStructureDTO[] infosTarifPrestaStructure) {
        this.infosTarifPrestaStructure = infosTarifPrestaStructure;
    }
 */
    public Double getMontant() {
        return montant;
    }

    public void setMontant(Double montant) {
        this.montant = montant;
    }

    public Long getUserInsertId() {
        return userInsertId;
    }

    public void setUserInsertId(Long userInsertId) {
        this.userInsertId = userInsertId;
    }

    public Long getUserDeleteId() {
        return userDeleteId;
    }

    public void setUserDeleteId(Long userDeleteId) {
        this.userDeleteId = userDeleteId;
    }

   

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof InfosTarifPrestaStructureDTO)) {
            return false;
        }

        InfosTarifPrestaStructureDTO paquetSoinUnitePrestationDTO = (InfosTarifPrestaStructureDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, paquetSoinUnitePrestationDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    @Override
    public String toString() {
        return "InfosTarifPrestaStructureDTO [id=" + id + ", dateCreation=" + dateCreation + ", dateSuppression="
                + dateSuppression + ", userInsertId=" + userInsertId + ", userDeleteId=" + userDeleteId + ", montant="
                + montant + ", prestationsChoisis=" + Arrays.toString(prestationsChoisis)+ "]";
    }

    public Long getStructureId() {
        return structureId;
    }

    public void setStructureId(Long structureId) {
        this.structureId = structureId;
    }

        
}
