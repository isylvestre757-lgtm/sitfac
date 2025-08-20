package sn.cmu.sitfac.service.dto;


public class PalmaresUdamDto  {

    private String nomBen;
    private String prenomBen;
    private String nomBenP;
    private String prenomBenP;
    private double montantTotalFactureBenef;
    private Long nbFacture;
    private Long nbrPrestation;

    private String actePlusPrescritLib;
    private Long actePlusPrescritNbPrestation;

    private String actePlusCherLib;
    private double actePlusCherMontant;

    private String structureLib;
    private double nbPrestationStructure;


    public String getNomBen() {
        return nomBen;
    }

    public void setNomBen(String nomBen) {
        this.nomBen = nomBen;
    }

    public String getPrenomBen() {
        return prenomBen;
    }

    public void setPrenomBen(String prenomBen) {
        this.prenomBen = prenomBen;
    }

    public double getMontantTotalFactureBenef() {
        return montantTotalFactureBenef;
    }

    public void setMontantTotalFactureBenef(double montantTotalFactureBenef) {
        this.montantTotalFactureBenef = montantTotalFactureBenef;
    }

    public String getNomBenP() {
        return nomBenP;
    }

    public void setNomBenP(String nomBenP) {
        this.nomBenP = nomBenP;
    }

    public String getPrenomBenP() {
        return prenomBenP;
    }

    public void setPrenomBenP(String prenomBenP) {
        this.prenomBenP = prenomBenP;
    }


    public Long getNbFacture() {
        return nbFacture;
    }

    public void setNbFacture(Long nbFacture) {
        this.nbFacture = nbFacture;
    }

    public Long getNbrPrestation() {
        return nbrPrestation;
    }

    public void setNbrPrestation(Long nbrPrestation) {
        this.nbrPrestation = nbrPrestation;
    }

    public String getActePlusPrescritLib() {
        return actePlusPrescritLib;
    }

    public void setActePlusPrescritLib(String actePlusPrescritLib) {
        this.actePlusPrescritLib = actePlusPrescritLib;
    }

    public Long getActePlusPrescritNbPrestation() {
        return actePlusPrescritNbPrestation;
    }

    public void setActePlusPrescritNbPrestation(Long actePlusPrescritNbPrestation) {
        this.actePlusPrescritNbPrestation = actePlusPrescritNbPrestation;
    }

    public String getActePlusCherLib() {
        return actePlusCherLib;
    }

    public void setActePlusCherLib(String actePlusCherLib) {
        this.actePlusCherLib = actePlusCherLib;
    }

    public double getActePlusCherMontant() {
        return actePlusCherMontant;
    }

    public void setActePlusCherMontant(double actePlusCherMontant) {
        this.actePlusCherMontant = actePlusCherMontant;
    }

    public String getStructureLib() {
        return structureLib;
    }

    public void setStructureLib(String structureLib) {
        this.structureLib = structureLib;
    }

    public double getNbPrestationStructure() {
        return nbPrestationStructure;
    }

    public void setNbPrestationStructure(double nbPrestationStructure) {
        this.nbPrestationStructure = nbPrestationStructure;
    }

    @Override
    public String toString() {
        return "PalmaresUdamDto{" +
            "nomBen='" + nomBen + '\'' +
            ", prenomBen='" + prenomBen + '\'' +
            ", nomBenP='" + nomBenP + '\'' +
            ", prenomBenP='" + prenomBenP + '\'' +
            ", montantTotalFactureBenef=" + montantTotalFactureBenef +
            ", nbFacture=" + nbFacture +
            ", nbrPrestation=" + nbrPrestation +
            ", actePlusPrescritLib='" + actePlusPrescritLib + '\'' +
            ", actePlusPrescritNbPrestation=" + actePlusPrescritNbPrestation +
            ", actePlusCherLib='" + actePlusCherLib + '\'' +
            ", actePlusCherMontant=" + actePlusCherMontant +
            ", structureLib='" + structureLib + '\'' +
            ", nbPrestationStructure=" + nbPrestationStructure +
            '}';
    }
}
