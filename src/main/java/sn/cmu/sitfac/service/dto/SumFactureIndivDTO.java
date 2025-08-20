package sn.cmu.sitfac.service.dto; 
import java.io.Serializable;
 

/**
 * A DTO for the FactureIndividuel entity.
 */
 
public class SumFactureIndivDTO implements Serializable {
 
    private Long prestataireId;
 
    private Long assureurId;

    private StructureDTO prestataire;
 
    private StructureDTO assureur;
     
    private Double montantTotal;
    
    public SumFactureIndivDTO(Long prestataireId,Long assureurId,Double montantTotal){
        this.prestataireId=prestataireId;
        this.assureurId=assureurId;
        this.montantTotal=montantTotal;
    }
     
    public Double getMontantTotal() {
        return montantTotal;
    }

    public void setMontantTotal(Double montantTotal) {
        this.montantTotal = montantTotal;
    }

    public Long getPrestataireId() {
        return prestataireId;
    }

    public void setPrestataireId(Long prestataireId) {
        this.prestataireId = prestataireId;
    }

    public Long getAssureurId() {
        return assureurId;
    }

    public void setAssureurId(Long assureurId) {
        this.assureurId = assureurId;
    }

     

    @Override
    public String toString() {
        return "SumFactureIndivDTO [assureurId=" + assureurId + ", montantTotal=" + montantTotal + ", prestataireId="
                + prestataireId + "]";
    }

    public StructureDTO getPrestataire() {
        return prestataire;
    }

    public void setPrestataire(StructureDTO prestataire) {
        this.prestataire = prestataire;
    }

    public StructureDTO getAssureur() {
        return assureur;
    }

    public void setAssureur(StructureDTO assureur) {
        this.assureur = assureur;
    }

    
 
}
