package sn.cmu.sitfac.service.dto;
import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;

import sn.cmu.sitfac.domain.enumeration.EtatRegistreAchat;

/**
 * A DTO for the RegistreAchat entity.
 */
public class RegistreAchatDTO implements Serializable {

    private Long id;

    private Long structureAssureurId;

    private Long userIdInsert;

    private Long userIdUpdate;

    private Instant dateEnregistrement;

    private String referenceFacture;

    private String libelle;

    private String description;

    private Double montant;

    private EtatRegistreAchat etat;

    private Instant dateInsert;

    private Instant dateReception;

    private Long prestataireId;

    private String fournisseur;


    private CategorieDepenseDTO categorieDepense;

    private Double montantRestant;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

     
 

	public Long getStructureAssureurId() {
		return structureAssureurId;
	}

	public void setStructureAssureurId(Long structureAssureurId) {
		this.structureAssureurId = structureAssureurId;
	}

	public Long getUserIdInsert() {
        return userIdInsert;
    }

    public void setUserIdInsert(Long userIdInsert) {
        this.userIdInsert = userIdInsert;
    }

    public Long getUserIdUpdate() {
        return userIdUpdate;
    }

    public void setUserIdUpdate(Long userIdUpdate) {
        this.userIdUpdate = userIdUpdate;
    }

    public Instant getDateEnregistrement() {
        return dateEnregistrement;
    }

    public void setDateEnregistrement(Instant dateEnregistrement) {
        this.dateEnregistrement = dateEnregistrement;
    }

    public String getReferenceFacture() {
        return referenceFacture;
    }

    public void setReferenceFacture(String referenceFacture) {
        this.referenceFacture = referenceFacture;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Double getMontant() {
        return montant;
    }

    public void setMontant(Double montant) {
        this.montant = montant;
    }

    public EtatRegistreAchat getEtat() {
        return etat;
    }

    public void setEtat(EtatRegistreAchat etat) {
        this.etat = etat;
    }

    public Instant getDateInsert() {
        return dateInsert;
    }

    public void setDateInsert(Instant dateInsert) {
        this.dateInsert = dateInsert;
    }

    public Instant getDateReception() {
        return dateReception;
    }

    public void setDateReception(Instant dateReception) {
        this.dateReception = dateReception;
    }

    public Long getPrestataireId() {
        return prestataireId;
    }

    public void setPrestataireId(Long prestataireId) {
        this.prestataireId = prestataireId;
    }

    public String getFournisseur() {
        return fournisseur;
    }

    public void setFournisseur(String fournisseur) {
        this.fournisseur = fournisseur;
    }

    

    public CategorieDepenseDTO getCategorieDepense() {
		return categorieDepense;
	}

	public void setCategorieDepense(CategorieDepenseDTO categorieDepense) {
		this.categorieDepense = categorieDepense;
    }
    
    

	@Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        RegistreAchatDTO registreAchatDTO = (RegistreAchatDTO) o;
        if (registreAchatDTO.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), registreAchatDTO.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return "RegistreAchatDTO{" +
            "id=" + getId() +
            ", structureAssureurId=" + getStructureAssureurId() +
            ", userIdInsert=" + getUserIdInsert() +
            ", userIdUpdate=" + getUserIdUpdate() +
            ", dateEnregistrement='" + getDateEnregistrement() + "'" +
            ", referenceFacture='" + getReferenceFacture() + "'" +
            ", libelle='" + getLibelle() + "'" +
            ", description='" + getDescription() + "'" +
            ", montant=" + getMontant() +
            ", montantRestant=" + getMontantRestant() +
            ", etat='" + getEtat() + "'" +
            ", dateInsert='" + getDateInsert() + "'" +
            ", dateReception='" + getDateReception() + "'" +
            ", prestataireId=" + getPrestataireId() +
            ", fournisseur='" + getFournisseur() + "'" +
            ", categorieDepense=" + getCategorieDepense() +
            "}";
    }

    public Double getMontantRestant() {
        return montantRestant;
    }

    public void setMontantRestant(Double montantRestant) {
        this.montantRestant = montantRestant;
    }
}
