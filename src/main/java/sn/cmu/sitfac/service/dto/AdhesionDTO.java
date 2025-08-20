package sn.cmu.sitfac.service.dto;
import java.time.LocalDate;
import javax.validation.constraints.*;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the Adhesion entity.
 */
public class AdhesionDTO implements Serializable {

    private Long id;

    @NotNull
    private Long structureId;

    @NotNull
    private LocalDate dateAdhesion;

    private Double droitAdhesion;

    private PersonnePhysiqueDTO assure;

    private TitulaireDTO titulaire;

    private GroupeDTO groupe;

    private TypeAssureDTO typeAssure;

    private LienParenteDTO lienParente;

    private TypeBeneficiaireDTO typeBeneficiaire;

    private String codeAssure;
    
    private Boolean estPayee;

    private Boolean operationFinanceExist;

    public Boolean getEstPayee() {
		return estPayee;
	}

	public void setEstPayee(Boolean estPayee) {
		this.estPayee = estPayee;
	}

	public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getStructureId() {
        return structureId;
    }

    public void setStructureId(Long structureId) {
        this.structureId = structureId;
    }

    public LocalDate getDateAdhesion() {
        return dateAdhesion;
    }

    public void setDateAdhesion(LocalDate dateAdhesion) {
        this.dateAdhesion = dateAdhesion;
    }

    public Double getDroitAdhesion() {
        return droitAdhesion;
    }

    public void setDroitAdhesion(Double droitAdhesion) {
        this.droitAdhesion = droitAdhesion;
    }

     

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        AdhesionDTO adhesionDTO = (AdhesionDTO) o;
        if (adhesionDTO.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), adhesionDTO.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return "AdhesionDTO{" +
            "id=" + getId() +
            ", structureId=" + getStructureId() +
            ", dateAdhesion='" + getDateAdhesion() + "'" +
            ", droitAdhesion=" + getDroitAdhesion() +
            ", assure=" + getAssure() +
            ", titulaire=" + getTitulaire() +
            ", groupe=" + getGroupe() +
            ", typeAssure=" + getTypeAssure() +
            ", lienParente=" + getLienParente() +
            ", typeBeneficiaire=" + getTypeBeneficiaire() +
            ", estPayee=" + getEstPayee() +
            ", operationFinanceExist=" + getOperationFinanceExist() +
            "}";
    }

    /**
     * @return the assure
     */
    public PersonnePhysiqueDTO getAssure() {
        return assure;
    }

    /**
     * @param assure the assure to set
     */
    public void setAssure(PersonnePhysiqueDTO assure) {
        this.assure = assure;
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

    /**
     * @return the typeAssure
     */
    public TypeAssureDTO getTypeAssure() {
        return typeAssure;
    }

    /**
     * @param typeAssure the typeAssure to set
     */
    public void setTypeAssure(TypeAssureDTO typeAssure) {
        this.typeAssure = typeAssure;
    }

    /**
     * @return the lienParente
     */
    public LienParenteDTO getLienParente() {
        return lienParente;
    }

    /**
     * @param lienParente the lienParente to set
     */
    public void setLienParente(LienParenteDTO lienParente) {
        this.lienParente = lienParente;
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

    public String getCodeAssure() {
        return codeAssure;
    }

    public void setCodeAssure(String codeAssure) {
        this.codeAssure = codeAssure;
    }

    public Boolean getOperationFinanceExist() {
        return operationFinanceExist;
    }

    public void setOperationFinanceExist(Boolean operationFinanceExist) {
        this.operationFinanceExist = operationFinanceExist;
    }
}
