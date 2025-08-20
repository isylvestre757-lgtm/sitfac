package sn.cmu.sitfac.service.dto;

import java.io.Serializable;

public class IndicateurDTO implements Serializable {

    private Long nbFactIndiv;
    private Long mtnFactTotal;
    private Long mtnMoyenFact;
    private Long nbTotalPatient;
    private Long nbMoyenPatient;
    private Long nbFactPatient;
    private Long nbFactEnvoye;
    private Long nbfactTraitement;
    private Long nbFactRegle;

    public Long getNbFactIndiv() {
        return nbFactIndiv;
    }

    public void setNbFactIndiv(Long nbFactIndiv) {
        this.nbFactIndiv = nbFactIndiv;
    }

    public Long getMtnFactTotal() {
        return mtnFactTotal;
    }

    public void setMtnFactTotal(Long mtnFactTotal) {
        this.mtnFactTotal = mtnFactTotal;
    }

    public Long getMtnMoyenFact() {
        return mtnMoyenFact;
    }

    public void setMtnMoyenFact(Long mtnMoyenFact) {
        this.mtnMoyenFact = mtnMoyenFact;
    }

    public Long getNbTotalPatient() {
        return nbTotalPatient;
    }

    public void setNbTotalPatient(Long nbTotalPatient) {
        this.nbTotalPatient = nbTotalPatient;
    }

    public Long getNbMoyenPatient() {
        return nbMoyenPatient;
    }

    public void setNbMoyenPatient(Long nbMoyenPatient) {
        this.nbMoyenPatient = nbMoyenPatient;
    }

    public Long getNbFactPatient() {
        return nbFactPatient;
    }

    public void setNbFactPatient(Long nbFactPatient) {
        this.nbFactPatient = nbFactPatient;
    }

    public Long getNbFactEnvoye() {
        return nbFactEnvoye;
    }

    public void setNbFactEnvoye(Long nbFactEnvoye) {
        this.nbFactEnvoye = nbFactEnvoye;
    }

    public Long getNbfactTraitement() {
        return nbfactTraitement;
    }

    public void setNbfactTraitement(Long nbfactTraitement) {
        this.nbfactTraitement = nbfactTraitement;
    }

    public Long getNbFactRegle() {
        return nbFactRegle;
    }

    public void setNbFactRegle(Long nbFactRegle) {
        this.nbFactRegle = nbFactRegle;
    }
}
