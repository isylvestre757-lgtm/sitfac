package sn.cmu.sitfac.service.dto;
import java.time.LocalDate;
import javax.validation.constraints.*;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the Cotisation entity.
 */
public class CotisationDTO implements Serializable {

    private Long id;
 
    private Double montant;

    private LocalDate dateDebut;

    private LocalDate dateFin;

    private String statut;

    @NotNull
    private Long structureId;

    private Long userInsert;

    private LocalDate dateCreation;

    private PersonnePhysiqueDTO personnePhysique;

    private TitulaireDTO titulaire;

    private TypeBeneficiaireDTO typeBeneficiaire;

    private GroupeDTO groupe;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    

    public LocalDate getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(LocalDate dateDebut) {
        this.dateDebut = dateDebut;
    }

    public LocalDate getDateFin() {
        return dateFin;
    }

    public void setDateFin(LocalDate dateFin) {
        this.dateFin = dateFin;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public Long getStructureId() {
        return structureId;
    }

    public void setStructureId(Long structureId) {
        this.structureId = structureId;
    }

    public Long getUserInsert() {
        return userInsert;
    }

    public void setUserInsert(Long userInsert) {
        this.userInsert = userInsert;
    }

    public LocalDate getDateCreation() {
        return dateCreation;
    }

    public void setDateCreation(LocalDate dateCreation) {
        this.dateCreation = dateCreation;
    }

    

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        CotisationDTO cotisationDTO = (CotisationDTO) o;
        if (cotisationDTO.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), cotisationDTO.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return "CotisationDTO{" +
            "id=" + getId() +
            ", montant='" + getMontant() + "'" +
            ", dateDebut='" + getDateDebut() + "'" +
            ", dateFin='" + getDateFin() + "'" +
            ", statut='" + getStatut() + "'" +
            ", structureId=" + getStructureId() +
            ", userInsert=" + getUserInsert() +
            ", dateCreation='" + getDateCreation() + "'" +
            ", personnePhysique=" + getPersonnePhysique() +
            ", titulaire=" + getTitulaire() +
            ", typeBeneficiaire=" + getTypeBeneficiaire() +
            ", groupe=" + getGroupe() +
            "}";
    }

    /**
     * @return the personnePhysique
     */
    public PersonnePhysiqueDTO getPersonnePhysique() {
        return personnePhysique;
    }

    /**
     * @param personnePhysique the personnePhysique to set
     */
    public void setPersonnePhysique(PersonnePhysiqueDTO personnePhysique) {
        this.personnePhysique = personnePhysique;
    }

    /**
     * @return the titulaire
     */
    public TitulaireDTO getTitulaire() {
        return titulaire;
    }

    /**
     * @param titulaire the titulaire to set
     */
    public void setTitulaire(TitulaireDTO titulaire) {
        this.titulaire = titulaire;
    }

    /**
     * @return the typeBeneficiaire
     */
    public TypeBeneficiaireDTO getTypeBeneficiaire() {
        return typeBeneficiaire;
    }

    /**
     * @param typeBeneficiaire the typeBeneficiaire to set
     */
    public void setTypeBeneficiaire(TypeBeneficiaireDTO typeBeneficiaire) {
        this.typeBeneficiaire = typeBeneficiaire;
    }

    /**
     * @return the groupe
     */
    public GroupeDTO getGroupe() {
        return groupe;
    }

    /**
     * @param groupe the groupe to set
     */
    public void setGroupe(GroupeDTO groupe) {
        this.groupe = groupe;
    }

    public Double getMontant() {
        return montant;
    }

    public void setMontant(Double montant) {
        this.montant = montant;
    }
}
