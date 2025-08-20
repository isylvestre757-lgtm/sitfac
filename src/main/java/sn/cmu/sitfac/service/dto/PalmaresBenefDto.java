package sn.cmu.sitfac.service.dto;


public class PalmaresBenefDto  {

    private Long nbrFacture;
    private Long idPersonnePhysique;
    private double montantTotalFacturePersonne;
    private PersonnePhysiqueDTO personnePhysique;
    private Long nbrPrestation;

    public PalmaresBenefDto(){

    }

    public PalmaresBenefDto(Long nbrFacture, Long idPersonnePhysique, double montantTotalFacturePersonne) {
        this.nbrFacture = nbrFacture;
        this.idPersonnePhysique = idPersonnePhysique;
        this.montantTotalFacturePersonne = montantTotalFacturePersonne;
    }

    public PalmaresBenefDto(Long idPersonnePhysique, Long nbrPrestation){
        this.idPersonnePhysique = idPersonnePhysique;
        this.nbrPrestation = nbrPrestation;
    }

    public Long getNbrFacture() {
        return nbrFacture;
    }

    public void setNbrFacture(Long nbrFacture) {
        this.nbrFacture = nbrFacture;
    }

    public Long getIdPersonnePhysique() {
        return idPersonnePhysique;
    }

    public void setIdPersonnePhysique(Long idPersonnePhysique) {
        this.idPersonnePhysique = idPersonnePhysique;
    }

    public double getMontantTotalFacturePersonne() {
        return montantTotalFacturePersonne;
    }

    public void setMontantTotalFacturePersonne(double montantTotalFacturePersonne) {
        this.montantTotalFacturePersonne = montantTotalFacturePersonne;
    }




    public PersonnePhysiqueDTO getPersonnePhysique() {
        return personnePhysique;
    }

    public void setPersonnePhysique(PersonnePhysiqueDTO personnePhysique) {
        this.personnePhysique = personnePhysique;
    }



    @Override
    public String toString() {
        return "PalmaresBenefDto [idPersonnePhysique=" + idPersonnePhysique + ", montantTotalFacturePersonne="
                + montantTotalFacturePersonne + ", nbrFacture=" + nbrFacture + ", nbrPrestation=" + nbrPrestation
             //   + ", personnePhysique=" + personnePhysique
              + "]";
    }

    public Long getNbrPrestation() {
        return nbrPrestation;
    }

    public void setNbrPrestation(Long nbrPrestation) {
        this.nbrPrestation = nbrPrestation;
    }




}
