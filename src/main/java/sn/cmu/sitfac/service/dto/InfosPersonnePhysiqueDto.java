package sn.cmu.sitfac.service.dto;
import java.io.Serializable;

/**
 * A DTO for the PersonnePhysique entity.
 */
public class InfosPersonnePhysiqueDto implements Serializable {

    public InfosPersonnePhysiqueDto() {
        
    }

    private Long id;
    
    private String prenom;

    private String nom;

    public InfosPersonnePhysiqueDto(Long id, String prenom, String nom) {
        this.id = id;
        this.prenom = prenom;
        this.nom = nom;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }


    @Override
    public String toString() {
        return "{" +
            " id='" + getId() + "'" +
            ", prenom='" + getPrenom() + "'" +
            ", nom='" + getNom() + "'" +
            "}";
    }
    
    
}
