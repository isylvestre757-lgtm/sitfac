package sn.cmu.sitfac.service.dto;

import java.time.LocalDate;

public class ModelFactureSaisieDTO {

    private String structure;
    private LocalDate dateReception;
    private Long numeroFacture;
    private LocalDate periodeFact;
    private LocalDate dateFin;
    private LocalDate dateDebut;
    private Long montant;
    private Long nbPatient;
    private Long nbCasFacture;
    private String montantCertifié;
    private Long montantPaye;
    private LocalDate datePaiement;
    private String observation;
    private String typeBeneficiaire;
    private Long assureurId;



    public Long getAssureurId() {
        return assureurId;
    }

    public void setAssureurId(Long assureurId) {
        this.assureurId = assureurId;
    }

    public String getStructure() {
        return structure;
    }

    public void setStructure(String structure) {
        this.structure = structure;
    }

    public LocalDate getDateReception() {
        return dateReception;
    }

    public void setDateReception(LocalDate dateReception) {
        this.dateReception = dateReception;
    }

    public Long getNumeroFacture() {
        return numeroFacture;
    }

    public void setNumeroFacture(Long numeroFacture) {
        this.numeroFacture = numeroFacture;
    }

    public LocalDate getPeriodeFact() {
        return periodeFact;
    }

    public void setPeriodeFact(LocalDate periodeFact) {
        this.periodeFact = periodeFact;
    }

    public Long getMontant() {
        return montant;
    }

    public void setMontant(Long montant) {
        this.montant = montant;
    }

    public Long getNbPatient() {
        return nbPatient;
    }

    public void setNbPatient(Long nbPatient) {
        this.nbPatient = nbPatient;
    }

    public Long getNbCasFacture() {
        return nbCasFacture;
    }

    public void setNbCasFacture(Long nbCasFacture) {
        this.nbCasFacture = nbCasFacture;
    }

    public String getMontantCertifié() {
        return montantCertifié;
    }

    public void setMontantCertifié(String montantCertifié) {
        this.montantCertifié = montantCertifié;
    }

    public Long getMontantPaye() {
        return montantPaye;
    }

    public void setMontantPaye(Long montantPaye) {
        this.montantPaye = montantPaye;
    }

    public LocalDate getDatePaiement() {
        return datePaiement;
    }

    public void setDatePaiement(LocalDate datePaiement) {
        this.datePaiement = datePaiement;
    }

    public String getObservation() {
        return observation;
    }

    public void setObservation(String observation) {
        this.observation = observation;
    }

    public String getTypeBeneficiaire() {
        return typeBeneficiaire;
    }

    public void setTypeBeneficiaire(String typeBeneficiaire) {
        this.typeBeneficiaire = typeBeneficiaire;
    }
}
