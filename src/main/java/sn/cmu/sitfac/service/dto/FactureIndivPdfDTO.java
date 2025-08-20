package sn.cmu.sitfac.service.dto;

import java.io.Serializable;
import java.util.List;
import java.util.Objects;

public class FactureIndivPdfDTO implements Serializable {

    // infos facture
    private String numFacture;
    private String dateFacture;
    private String serviceTraitant;
    private String medecinTraitant;

    // infos Etat CIvil Assure
    private String typePieceAssure;
    private String pieceAssure;
    private String nomAssure;
    private String prenomAssure;
    private String dateNaisAssure;
    private String lieuNaisAssure;
    private String sexeAssure;
    private String adresseAssure;
    private String matriculeAssure;
    private String telephoneAssure;

    // infos Assure
    private String codeAssure;
    private String inaAssure;
    private String regimeAssure;
    private String structureAssurance;
    private String typeBeneficiaire;
    private String periodeCouverture;

    // infos Accompagnant
    private String nomAccompagnant;
    private String prenomAccompagnant;
    private String telephoneAccompagnant;

    // Infos Point de prestatation
    private String codeStructure;
    private String libelleStructure;

    // infos prestation
    private List<DetailFactureIndivPrestaAvecLibelleDto> prestations;

    // infos forfait
    private List<DetailFactureIndivForfaitAvecLibelleDTO> forfaits;

    // Infos Montant
    private Double montantFacture;
    private Double ticketModerateur;
    private Double tiersPayant;

    private String agentFacturation;

    public FactureIndivPdfDTO() {

    }

    public FactureIndivPdfDTO(
            // infos facture
            String numFacture,
            String dateFacture,
            String serviceTraitant,
            String medecinTraitant,

            // infos Etat CIvil Assure
            String typePieceAssure,
            String pieceAssure,
            String nomAssure,
            String prenomAssure,
            String dateNaisAssure,
            String lieuNaisAssure,
            String sexeAssure,
            String adresseAssure,
            String telephoneAssure,
            String matriculeAssure,

            // infos Assure
            String codeAssure,
            String inaAssure,
            String regimeAssure,
            String structureAssurance,
            String typeBeneficiaire,
            String periodeCouverture,

            // infos Accompagnant
            String nomAccompagnant,
            String prenomAccompagnant,
            String telephoneAccompagnant,

            // Infos Point de prestatation
            String codeStructure,
            String libelleStructure,

            // infos prestation
            List<DetailFactureIndivPrestaAvecLibelleDto> prestations,

            // Infos Montant
            Double montantFacture,
            Double tiersPayant,
            Double ticketModerateur,

            // Agent Facturation
            String agentFacturation) {
        this.numFacture = numFacture;
        this.dateFacture = dateFacture;
        this.serviceTraitant = serviceTraitant;
        this.medecinTraitant = medecinTraitant;

        // infos Etat CIvil Assure
        this.typePieceAssure = typePieceAssure;
        this.pieceAssure = pieceAssure;
        this.nomAssure = nomAssure;
        this.prenomAssure = prenomAssure;
        this.dateNaisAssure = dateNaisAssure;
        this.lieuNaisAssure = lieuNaisAssure;
        this.sexeAssure = sexeAssure;
        this.adresseAssure = adresseAssure;
        this.telephoneAssure = telephoneAssure;

        // infos Assure
        this.matriculeAssure = matriculeAssure;
        this.codeAssure = codeAssure;
        this.inaAssure = inaAssure;
        this.regimeAssure = regimeAssure;
        this.structureAssurance = structureAssurance;
        this.typeBeneficiaire = typeBeneficiaire;
        this.periodeCouverture = periodeCouverture;

        // infos Accompagnant
        this.nomAccompagnant = nomAccompagnant;
        this.prenomAccompagnant = prenomAccompagnant;
        this.telephoneAccompagnant = telephoneAccompagnant;

        // Infos Point de prestatation
        this.codeStructure = codeStructure;
        this.libelleStructure = libelleStructure;

        // infos prestation
        this.prestations = prestations;

        // Infos Montant
        this.montantFacture = montantFacture;
        this.tiersPayant = tiersPayant;
        this.ticketModerateur = ticketModerateur;

        this.agentFacturation = agentFacturation;
    }

    public FactureIndivPdfDTO(
            // infos facture
            String numFacture,
            String dateFacture,
            String serviceTraitant,
            String medecinTraitant,

            // infos Etat CIvil Assure
            String typePieceAssure,
            String pieceAssure,
            String nomAssure,
            String prenomAssure,
            String dateNaisAssure,
            String lieuNaisAssure,
            String sexeAssure,
            String adresseAssure,
            String telephoneAssure,
            String matriculeAssure,

            // infos Assure
            String codeAssure,
            String inaAssure,
            String regimeAssure,
            String structureAssurance,
            String typeBeneficiaire,
            String periodeCouverture,

            // infos Accompagnant
            String nomAccompagnant,
            String prenomAccompagnant,
            String telephoneAccompagnant,

            // Infos Point de prestatation
            String codeStructure,
            String libelleStructure,

            // infos prestation
            List<DetailFactureIndivPrestaAvecLibelleDto> prestations,

            // infos prestation
            List<DetailFactureIndivForfaitAvecLibelleDTO> forfaits,

            // Infos Montant
            Double montantFacture,
            Double tiersPayant,
            Double ticketModerateur,

            // Agent Facturation
            String agentFacturation) {
        this.numFacture = numFacture;
        this.dateFacture = dateFacture;
        this.serviceTraitant = serviceTraitant;
        this.medecinTraitant = medecinTraitant;

        // infos Etat CIvil Assure
        this.typePieceAssure = typePieceAssure;
        this.pieceAssure = pieceAssure;
        this.nomAssure = nomAssure;
        this.prenomAssure = prenomAssure;
        this.dateNaisAssure = dateNaisAssure;
        this.lieuNaisAssure = lieuNaisAssure;
        this.sexeAssure = sexeAssure;
        this.adresseAssure = adresseAssure;
        this.telephoneAssure = telephoneAssure;

        // infos Assure
        this.matriculeAssure = matriculeAssure;
        this.codeAssure = codeAssure;
        this.inaAssure = inaAssure;
        this.regimeAssure = regimeAssure;
        this.structureAssurance = structureAssurance;
        this.typeBeneficiaire = typeBeneficiaire;
        this.periodeCouverture = periodeCouverture;

        // infos Accompagnant
        this.nomAccompagnant = nomAccompagnant;
        this.prenomAccompagnant = prenomAccompagnant;
        this.telephoneAccompagnant = telephoneAccompagnant;

        // Infos Point de prestatation
        this.codeStructure = codeStructure;
        this.libelleStructure = libelleStructure;

        // infos prestation
        this.prestations = prestations;

        // infos forfaits
        this.forfaits = forfaits;

        // Infos Montant
        this.montantFacture = montantFacture;
        this.tiersPayant = tiersPayant;
        this.ticketModerateur = ticketModerateur;

        this.agentFacturation = agentFacturation;
    }

    public String getNumFacture() {
        return numFacture;
    }

    public void setNumFacture(String numFacture) {
        this.numFacture = numFacture;
    }

    public String getDateFacture() {
        return dateFacture;
    }

    public void setDateFacture(String dateFacture) {
        this.dateFacture = dateFacture;
    }

    public String getServiceTraitant() {
        return serviceTraitant;
    }

    public void setServiceTraitant(String serviceTraitant) {
        this.serviceTraitant = serviceTraitant;
    }

    public String getMedecinTraitant() {
        return medecinTraitant;
    }

    public void setMedecinTraitant(String medecinTraitant) {
        this.medecinTraitant = medecinTraitant;
    }

    public String getTypePieceAssure() {
        return typePieceAssure;
    }

    public void setTypePieceAssure(String typePieceAssure) {
        this.typePieceAssure = typePieceAssure;
    }

    public String getPieceAssure() {
        return pieceAssure;
    }

    public void setPieceAssure(String pieceAssure) {
        this.pieceAssure = pieceAssure;
    }

    public String getNomAssure() {
        return nomAssure;
    }

    public void setNomAssure(String nomAssure) {
        this.nomAssure = nomAssure;
    }

    public String getPrenomAssure() {
        return prenomAssure;
    }

    public void setPrenomAssure(String prenomAssure) {
        this.prenomAssure = prenomAssure;
    }

    public String getDateNaisAssure() {
        return dateNaisAssure;
    }

    public void setDateNaisAssure(String dateNaisAssure) {
        this.dateNaisAssure = dateNaisAssure;
    }

    public String getLieuNaisAssure() {
        return lieuNaisAssure;
    }

    public void setLieuNaisAssure(String lieuNaisAssure) {
        this.lieuNaisAssure = lieuNaisAssure;
    }

    public String getSexeAssure() {
        return sexeAssure;
    }

    public void setSexeAssure(String sexeAssure) {
        this.sexeAssure = sexeAssure;
    }

    public String getAdresseAssure() {
        return adresseAssure;
    }

    public void setAdresseAssure(String adresseAssure) {
        this.adresseAssure = adresseAssure;
    }

    public String getMatriculeAssure() {
        return matriculeAssure;
    }

    public void setMatriculeAssure(String matriculeAssure) {
        this.matriculeAssure = matriculeAssure;
    }

    public String getTelephoneAssure() {
        return telephoneAssure;
    }

    public void setTelephoneAssure(String telephoneAssure) {
        this.telephoneAssure = telephoneAssure;
    }

    public String getCodeAssure() {
        return codeAssure;
    }

    public void setCodeAssure(String codeAssure) {
        this.codeAssure = codeAssure;
    }

    public String getInaAssure() {
        return inaAssure;
    }

    public void setInaAssure(String inaAssure) {
        this.inaAssure = inaAssure;
    }

    public String getRegimeAssure() {
        return regimeAssure;
    }

    public void setRegimeAssure(String regimeAssure) {
        this.regimeAssure = regimeAssure;
    }

    public String getStructureAssurance() {
        return structureAssurance;
    }

    public void setStructureAssurance(String structureAssurance) {
        this.structureAssurance = structureAssurance;
    }

    public String getTypeBeneficiaire() {
        return typeBeneficiaire;
    }

    public void setTypeBeneficiaire(String typeBeneficiaire) {
        this.typeBeneficiaire = typeBeneficiaire;
    }

    public String getPeriodeCouverture() {
        return periodeCouverture;
    }

    public void setPeriodeCouverture(String periodeCouverture) {
        this.periodeCouverture = periodeCouverture;
    }

    public String getNomAccompagnant() {
        return nomAccompagnant;
    }

    public void setNomAccompagnant(String nomAccompagnant) {
        this.nomAccompagnant = nomAccompagnant;
    }

    public String getPrenomAccompagnant() {
        return prenomAccompagnant;
    }

    public void setPrenomAccompagnant(String prenomAccompagnant) {
        this.prenomAccompagnant = prenomAccompagnant;
    }

    public String getTelephoneAccompagnant() {
        return telephoneAccompagnant;
    }

    public void setTelephoneAccompagnant(String telephoneAccompagnant) {
        this.telephoneAccompagnant = telephoneAccompagnant;
    }

    public String getCodeStructure() {
        return codeStructure;
    }

    public void setCodeStructure(String codeStructure) {
        this.codeStructure = codeStructure;
    }

    public String getLibelleStructure() {
        return libelleStructure;
    }

    public void setLibelleStructure(String libelleStructure) {
        this.libelleStructure = libelleStructure;
    }

    public List<DetailFactureIndivPrestaAvecLibelleDto> getPrestations() {
        return prestations;
    }

    public void setPrestations(List<DetailFactureIndivPrestaAvecLibelleDto> prestations) {
        this.prestations = prestations;
    }

    public List<DetailFactureIndivForfaitAvecLibelleDTO> getForfaits() {
        return forfaits;
    }

    public void setForfaits(List<DetailFactureIndivForfaitAvecLibelleDTO> forfaits) {
        this.forfaits = forfaits;
    }

    public Double getMontantFacture() {
        return montantFacture;
    }

    public void setMontantFacture(Double montantFacture) {
        this.montantFacture = montantFacture;
    }

    public Double getTicketModerateur() {
        return ticketModerateur;
    }

    public void setTicketModerateur(Double ticketModerateur) {
        this.ticketModerateur = ticketModerateur;
    }

    public Double getTiersPayant() {
        return tiersPayant;
    }

    public void setTiersPayant(Double tiersPayant) {
        this.tiersPayant = tiersPayant;
    }

    public String getAgentFacturation() {
        return agentFacturation;
    }

    public void setAgentFacturation(String agentFacturation) {
        this.agentFacturation = agentFacturation;
    }

    @Override
    public String toString() {
        return "FactureIndivPdfDTO [adresseAssure=" + adresseAssure + ", agentFacturation=" + agentFacturation
                + ", codeAssure=" + codeAssure + ", codeStructure=" + codeStructure + ", dateFacture=" + dateFacture
                + ", dateNaisAssure=" + dateNaisAssure + ", inaAssure=" + inaAssure + ", libelleStructure="
                + libelleStructure + ", lieuNaisAssure=" + lieuNaisAssure + ", matriculeAssure=" + matriculeAssure
                + ", medecinTraitant=" + medecinTraitant + ", montantFacture=" + montantFacture + ", nomAccompagnant="
                + nomAccompagnant + ", nomAssure=" + nomAssure + ", numFacture=" + numFacture + ", periodeCouverture="
                + periodeCouverture + ", pieceAssure=" + pieceAssure + ", prenomAccompagnant=" + prenomAccompagnant
                + ", prenomAssure=" + prenomAssure + ", prestations=" + prestations + ", forfaits=" + forfaits
                + ", regimeAssure=" + regimeAssure
                + ", serviceTraitant=" + serviceTraitant + ", sexeAssure=" + sexeAssure + ", structureAssurance="
                + structureAssurance + ", telephoneAccompagnant=" + telephoneAccompagnant + ", telephoneAssure="
                + telephoneAssure + ", ticketModerateur=" + ticketModerateur + ", tiersPayant=" + tiersPayant
                + ", typeBeneficiaire=" + typeBeneficiaire + ", typePieceAssure=" + typePieceAssure + "]";
    }

}