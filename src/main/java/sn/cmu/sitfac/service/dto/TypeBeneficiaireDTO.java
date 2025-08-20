package sn.cmu.sitfac.service.dto;
import javax.validation.constraints.*;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the TypeBeneficiaire entity.
 */
public class TypeBeneficiaireDTO implements Serializable {

    private Long id;

    
    private String code;

    
    private String libelle;

    private Long tauxCotisation;

    private Double partBeneficiaire;

    private Double partGeneral;

    private Double partEtat;

    @NotNull
    private Long structureId;

    
    private Long typeStructureId;

    private Double droitAdhesion;

    private Double partSubventionAdhesion;

    private Double ticketModerateur;


    private TypeSubventionDTO typeSubvention;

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

    public Long getTauxCotisation() {
        return tauxCotisation;
    }

    public void setTauxCotisation(Long tauxCotisation) {
        this.tauxCotisation = tauxCotisation;
    }

    public Double getPartBeneficiaire() {
        return partBeneficiaire;
    }

    public void setPartBeneficiaire(Double partBeneficiaire) {
        this.partBeneficiaire = partBeneficiaire;
    }

    public Double getPartGeneral() {
        return partGeneral;
    }

    public void setPartGeneral(Double partGeneral) {
        this.partGeneral = partGeneral;
    }

    public Double getPartEtat() {
        return partEtat;
    }

    public void setPartEtat(Double partEtat) {
        this.partEtat = partEtat;
    }

    public Long getStructureId() {
        return structureId;
    }

    public void setStructureId(Long structureId) {
        this.structureId = structureId;
    }

    public Long getTypeStructureId() {
        return typeStructureId;
    }

    public void setTypeStructureId(Long typeStructureId) {
        this.typeStructureId = typeStructureId;
    }

    public Double getDroitAdhesion() {
        return droitAdhesion;
    }

    public void setDroitAdhesion(Double droitAdhesion) {
        this.droitAdhesion = droitAdhesion;
    }

    public Double getPartSubventionAdhesion() {
        return partSubventionAdhesion;
    }

    public void setPartSubventionAdhesion(Double partSubventionAdhesion) {
        this.partSubventionAdhesion = partSubventionAdhesion;
    }

    public Double getTicketModerateur() {
        return ticketModerateur;
    }

    public void setTicketModerateur(Double ticketModerateur) {
        this.ticketModerateur = ticketModerateur;
    }

    

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        TypeBeneficiaireDTO typeBeneficiaireDTO = (TypeBeneficiaireDTO) o;
        if (typeBeneficiaireDTO.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), typeBeneficiaireDTO.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return "TypeBeneficiaireDTO{" +
            "id=" + getId() +
            ", code='" + getCode() + "'" +
            ", libelle='" + getLibelle() + "'" +
            ", tauxCotisation=" + getTauxCotisation() +
            ", partBeneficiaire=" + getPartBeneficiaire() +
            ", partGeneral=" + getPartGeneral() +
            ", partEtat=" + getPartEtat() +
            ", structureId=" + getStructureId() +
            ", typeStructureId=" + getTypeStructureId() +
            ", droitAdhesion=" + getDroitAdhesion() +
            ", partSubventionAdhesion=" + getPartSubventionAdhesion() +
            ", ticketModerateur=" + getTicketModerateur() +
            ", typeSubvention=" + getTypeSubvention() +
            "}";
    }

    public TypeSubventionDTO getTypeSubvention() {
        return typeSubvention;
    }

    public void setTypeSubvention(TypeSubventionDTO typeSubvention) {
        this.typeSubvention = typeSubvention;
    }
}
