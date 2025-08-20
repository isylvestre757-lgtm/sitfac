package sn.cmu.sitfac.service.dto;
import java.time.LocalDate;
import javax.validation.constraints.*;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the Convention entity.
 */
public class ConventionDTO implements Serializable {

    private Long id;

    private LocalDate dateCreation;

    private Boolean etat;

    private String denomination;

    private LocalDate dateDebutPeriode;

    private LocalDate dateFinPeriode;

    private Double caution;

    @NotNull
    private Long structureAssureurId;

    @NotNull
    private Long structurePrestataireId;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getDateCreation() {
        return dateCreation;
    }

    public void setDateCreation(LocalDate dateCreation) {
        this.dateCreation = dateCreation;
    }

    public Boolean isEtat() {
        return etat;
    }

    public void setEtat(Boolean etat) {
        this.etat = etat;
    }

    public String getDenomination() {
        return denomination;
    }

    public void setDenomination(String denomination) {
        this.denomination = denomination;
    }

    public LocalDate getDateDebutPeriode() {
        return dateDebutPeriode;
    }

    public void setDateDebutPeriode(LocalDate dateDebutPeriode) {
        this.dateDebutPeriode = dateDebutPeriode;
    }

    public LocalDate getDateFinPeriode() {
        return dateFinPeriode;
    }

    public void setDateFinPeriode(LocalDate dateFinPeriode) {
        this.dateFinPeriode = dateFinPeriode;
    }

    public Double getCaution() {
        return caution;
    }

    public void setCaution(Double caution) {
        this.caution = caution;
    }

    public Long getStructureAssureurId() {
        return structureAssureurId;
    }

    public void setStructureAssureurId(Long structureAssureurId) {
        this.structureAssureurId = structureAssureurId;
    }

    public Long getStructurePrestataireId() {
        return structurePrestataireId;
    }

    public void setStructurePrestataireId(Long structurePrestataireId) {
        this.structurePrestataireId = structurePrestataireId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        ConventionDTO conventionDTO = (ConventionDTO) o;
        if (conventionDTO.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), conventionDTO.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return "ConventionDTO{" +
            "id=" + getId() +
            ", dateCreation='" + getDateCreation() + "'" +
            ", etat='" + isEtat() + "'" +
            ", denomination='" + getDenomination() + "'" +
            ", dateDebutPeriode='" + getDateDebutPeriode() + "'" +
            ", dateFinPeriode='" + getDateFinPeriode() + "'" +
            ", caution=" + getCaution() +
            ", structureAssureurId=" + getStructureAssureurId() +
            ", structurePrestataireId=" + getStructurePrestataireId() +
            "}";
    }
}
