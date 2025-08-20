package sn.cmu.sitfac.service.dto;

import java.time.LocalDate;
import java.util.List;

import org.springframework.cloud.cloudfoundry.com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import sn.cmu.sitfac.service.dto.PrestationChoisieDto;

/**
 * A DTO for the PersonnePhysique entity.
 */
public class InfosFactureIndividuelleDto implements Serializable {
    public InfosFactureIndividuelleDto() {
        
    }

    public InfosFactureIndividuelleDto(
        Long idAssure,
        String prenom,
        String nom,
        LocalDate dateNaissance,
        String lieuNaissance,
        String adresse,
        String telephone,
        String piece,
        String typePiece,
        String immatriculation,
        String email,
        String genre,
        Long typeBeneficiaireId,
        String typeBeneficiaire,
        LocalDate dateFinCotisation,
        Long structureAffiliationId,
        Long conventionId,
        String convention,
        LocalDate dateFinConvention
    ){
        this.idAssure = idAssure;
        this.prenom = prenom;
        this.nom = nom;
        this.dateNaissance = dateNaissance;
        this.lieuNaissance = lieuNaissance;
        this.adresse = adresse;
        this.telephone = telephone;
        this.piece = piece;
        this.typePiece = typePiece;
        this.immatriculation = immatriculation;
        this.email = email;
        this.genre = genre;
        this.typeBeneficiaireId = typeBeneficiaireId;
        this.typeBeneficiaire = typeBeneficiaire;
        this.dateFinCotisation = dateFinCotisation;
        this.structureAffiliationId = structureAffiliationId;
        this.conventionId = conventionId;
        this.convention = convention;
        this.dateFinConvention = dateFinConvention;
    }

    private Long idAssure;

    private String codeAssure;

    private String prenom;

    private String nom;

    @DateTimeFormat(iso = DateTimeFormat.ISO.TIME)
    @JsonFormat(pattern = "YYYY-MM-dd HH:mm")
    private LocalDate dateNaissance;

    private String lieuNaissance;

    private String adresse;

    private String telephone;

    private String piece;

    private String typePiece;

    private String immatriculation;

    private String email;

    private String genre;

    private Long typeBeneficiaireId;

    private String typeBeneficiaire;

    private TypeBeneficiaireDTO typeBenef;

    private Long typeStructureId;

    private String regime;

    private List<String> regimes;

    private String msgErreur;

    private ClientDTO client;

    @DateTimeFormat(iso = DateTimeFormat.ISO.TIME)
    @JsonFormat(pattern = "YYYY-MM-dd HH:mm")
    private LocalDate dateDebutCotisation;

    @DateTimeFormat(iso = DateTimeFormat.ISO.TIME)
    @JsonFormat(pattern = "YYYY-MM-dd HH:mm")
    private LocalDate dateFinCotisation;

    private Long structureAffiliationId;

    private String structureAffiliation;

    private Long conventionId;

    private String convention;

    private String periodeCouverture;

    

    @DateTimeFormat(iso = DateTimeFormat.ISO.TIME)
    @JsonFormat(pattern = "YYYY-MM-dd HH:mm")
    private LocalDate dateFinConvention;

    List<ServiceoffertPrestationDTO> sops;

    List<ServicesByTypeBeneficiaireDto>  pstbsDTO;

    private String modeIdentification;
    private Long idEnrollement;

    private int nbreRegime;

    private String choixRegime;

    private List<InfosRegimeAdhesionDto> infosRegimes;

    private FactureIndividuelDTO factureIndividuel;

    private List<DetailFactureIndivPrestaAvecLibelleDto> prestationChoisies;

    
    public Long getIdAssure() {
        return idAssure;
    }

    public void setIdAssure(Long idAssure) {
        this.idAssure = idAssure;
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

    public LocalDate getDateNaissance() {
        return dateNaissance;
    }

    public void setDateNaissance(LocalDate dateNaissance) {
        this.dateNaissance = dateNaissance;
    }

    public String getLieuNaissance() {
        return lieuNaissance;
    }

    public void setLieuNaissance(String lieuNaissance) {
        this.lieuNaissance = lieuNaissance;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public String getPiece() {
        return piece;
    }

    public void setPiece(String piece) {
        this.piece = piece;
    }

    public String getTypePiece() {
        return typePiece;
    }

    public void setTypePiece(String typePiece) {
        this.typePiece = typePiece;
    }

    public String getImmatriculation() {
        return immatriculation;
    }

    public void setImmatriculation(String immatriculation) {
        this.immatriculation = immatriculation;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public Long getTypeBeneficiaireId() {
        return typeBeneficiaireId;
    }

    public void setTypeBeneficiaireId(Long typeBeneficiaireId) {
        this.typeBeneficiaireId = typeBeneficiaireId;
    }

    public String getTypeBeneficiaire() {
        return typeBeneficiaire;
    }

    public void setTypeBeneficiaire(String typeBeneficiaire) {
        this.typeBeneficiaire = typeBeneficiaire;
    }

    public TypeBeneficiaireDTO getTypeBenef() {
        return typeBenef;
    }

    public void setTypeBenef(TypeBeneficiaireDTO typeBenef) {
        this.typeBenef = typeBenef;
    }

    public LocalDate getDateFinCotisation() {
        return dateFinCotisation;
    }

    public void setDateFinCotisation(LocalDate dateFinCotisation) {
        this.dateFinCotisation = dateFinCotisation;
    }

    public Long getStructureAffiliationId() {
        return structureAffiliationId;
    }

    public void setStructureAffiliationId(Long structureAffiliationId) {
        this.structureAffiliationId = structureAffiliationId;
    }

    public String getStructureAffiliation() {
        return structureAffiliation;
    }

    public void setStructureAffiliation(String structureAffiliation) {
        this.structureAffiliation = structureAffiliation;
    }

    public Long getConventionId() {
        return conventionId;
    }

    public void setConventionId(Long conventionId) {
        this.conventionId = conventionId;
    }

    public String getConvention() {
        return convention;
    }

    public void setConvention(String convention) {
        this.convention = convention;
    }

    public LocalDate getDateFinConvention() {
        return dateFinConvention;
    }

    public void setDateFinConvention(LocalDate dateFinConvention) {
        this.dateFinConvention = dateFinConvention;
    }

    public FactureIndividuelDTO getFactureIndividuel() {
        return factureIndividuel;
    }

    public void setFactureIndividuel(FactureIndividuelDTO factureIndividuel) {
        this.factureIndividuel = factureIndividuel;
    }

    public List<DetailFactureIndivPrestaAvecLibelleDto> getPrestationChoisies() {
        return prestationChoisies;
    }

    public void setPrestationChoisies(List<DetailFactureIndivPrestaAvecLibelleDto> prestationChoisies) {
        this.prestationChoisies = prestationChoisies;
    }

    public List<ServiceoffertPrestationDTO> getSops() {
        return sops;
    }

    public void setSops(List<ServiceoffertPrestationDTO> sops) {
        this.sops = sops;
    }

    public List<ServicesByTypeBeneficiaireDto> getPstbsDTO() {
        return pstbsDTO;
    }

    public void setPstbsDTO(List<ServicesByTypeBeneficiaireDto> pstbsDTO) {
        this.pstbsDTO = pstbsDTO;
    }

    public String getModeIdentification() {
        return modeIdentification;
    }

    public void setModeIdentification(String modeIdentification) {
        this.modeIdentification = modeIdentification;
    }

    public Long getIdEnrollement() {
        return idEnrollement;
    }

    public void setIdEnrollement(Long idEnrollement) {
        this.idEnrollement = idEnrollement;
    }

    public String getCodeAssure() {
        return codeAssure;
    }

    public void setCodeAssure(String codeAssure) {
        this.codeAssure = codeAssure;
    }

    public String getRegime() {
        return regime;
    }

    public void setRegime(String regime) {
        this.regime = regime;
    }

    public LocalDate getDateDebutCotisation() {
        return dateDebutCotisation;
    }

    public void setDateDebutCotisation(LocalDate dateDebutCotisation) {
        this.dateDebutCotisation = dateDebutCotisation;
    }

    public String getPeriodeCouverture() {
        return periodeCouverture;
    }

    public void setPeriodeCouverture(String periodeCouverture) {
        this.periodeCouverture = periodeCouverture;
    }

    public Long getTypeStructureId() {
        return typeStructureId;
    }

    public void setTypeStructureId(Long typeStructureId) {
        this.typeStructureId = typeStructureId;
    }

    public String getMsgErreur() {
        return msgErreur;
    }

    public void setMsgErreur(String msgErreur) {
        this.msgErreur = msgErreur;
    }

    public ClientDTO getClient() {
        return client;
    }

    public void setClient(ClientDTO client) {
        this.client = client;
    }

    

    public int getNbreRegime() {
        return nbreRegime;
    }

    public void setNbreRegime(int nbreRegime) {
        this.nbreRegime = nbreRegime;
    }

    public String getChoixRegime() {
        return choixRegime;
    }

    public void setChoixRegime(String choixRegime) {
        this.choixRegime = choixRegime;
    }

    public List<String> getRegimes() {
        return regimes;
    }

    public void setRegimes(List<String> regimes) {
        this.regimes = regimes;
    }

    public List<InfosRegimeAdhesionDto> getInfosRegimes() {
        return infosRegimes;
    }

    public void setInfosRegimes(List<InfosRegimeAdhesionDto> infosRegimes) {
        this.infosRegimes = infosRegimes;
    }

    @Override
    public String toString() {
        return "InfosFactureIndividuelleDto [adresse=" + adresse + ", choixRegime=" + choixRegime + ", client=" + client
                + ", codeAssure=" + codeAssure + ", convention=" + convention + ", conventionId=" + conventionId
                + ", dateDebutCotisation=" + dateDebutCotisation + ", dateFinConvention=" + dateFinConvention
                + ", dateFinCotisation=" + dateFinCotisation + ", dateNaissance=" + dateNaissance + ", email=" + email
                + ", genre=" + genre + ", idAssure=" + idAssure + ", idEnrollement=" + idEnrollement
                + ", immatriculation=" + immatriculation + ", infosRegimes=" + infosRegimes + ", lieuNaissance="
                + lieuNaissance + ", modeIdentification=" + modeIdentification + ", msgErreur=" + msgErreur
                + ", nbreRegime=" + nbreRegime + ", nom=" + nom + ", periodeCouverture=" + periodeCouverture
                + ", piece=" + piece + ", prenom=" + prenom + ", pstbsDTO=" + pstbsDTO + ", regime=" + regime
                + ", regimes=" + regimes + ", sops=" + sops + ", structureAffiliation=" + structureAffiliation
                + ", structureAffiliationId=" + structureAffiliationId + ", telephone=" + telephone
                + ", typeBeneficiaire=" + typeBeneficiaire + ", typeBeneficiaireId=" + typeBeneficiaireId
                + ", typePiece=" + typePiece + ", typeStructureId=" + typeStructureId + "]";
    }

    

    

    
}
