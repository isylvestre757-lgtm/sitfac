package sn.cmu.sitfac.service.dto;

import java.time.LocalDate;

import org.springframework.cloud.cloudfoundry.com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.List;

/**
 * A DTO for the InfosBeneficiairesCotisationDTO entity.
 */
public class InfosBeneficiairesCotisationDTO implements Serializable {

    public InfosBeneficiairesCotisationDTO()
    {
    }
    public InfosBeneficiairesCotisationDTO(
        Long idAssure,
        String codeAssure,
        Long typeBeneficiaireId,
        String typeBeneficiaire,
        Long structureId,
        LocalDate dateDebutCotisation,
        LocalDate dateFinCotisation,
        Long structureAffiliationId,
        Long conventionId,
        String convention,
        LocalDate dateFinConvention
    ){
        this.idAssure = idAssure;
        this.codeAssure = codeAssure;
        this.typeBeneficiaireId = typeBeneficiaireId;
        this.typeBeneficiaire = typeBeneficiaire;
        this.dateDebutCotisation = dateDebutCotisation;
        this.dateFinCotisation = dateFinCotisation;
        this.structureId = structureId;
        this.structureAffiliationId = structureAffiliationId;
        this.conventionId = conventionId;
        this.convention = convention;
        this.dateFinConvention = dateFinConvention;
    }

    private Long idAssure;

    private String codeAssure;

    private Long typeBeneficiaireId;

    private String typeBeneficiaire;

    private Long structureId;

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

    @DateTimeFormat(iso = DateTimeFormat.ISO.TIME)
    @JsonFormat(pattern = "YYYY-MM-dd HH:mm")
    private LocalDate dateFinConvention;

    List<ServiceoffertPrestationDTO> sops;

    List<ServiceoffertMedicamentDTO> soms;

    List<ServicesByTypeBeneficiaireDto>  pstbsDTO;

    private String regime;



    public Long getIdAssure() {
        return idAssure;
    }

    public void setIdAssure(Long idAssure) {
        this.idAssure = idAssure;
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

    public Long getStructureId() {
        return structureId;
    }

    public void setStructureId(Long structureId) {
        this.structureId = structureId;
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

    public List<ServiceoffertPrestationDTO> getSops() {
        return sops;
    }

    public void setSops(List<ServiceoffertPrestationDTO> sops) {
        this.sops = sops;
    }

    public List<ServiceoffertMedicamentDTO> getSoms() {
        return soms;
    }

    public void setSoms(List<ServiceoffertMedicamentDTO> soms) {
        this.soms = soms;
    }
    
    public List<ServicesByTypeBeneficiaireDto> getPstbsDTO() {
        return pstbsDTO;
    }

    public void setPstbsDTO(List<ServicesByTypeBeneficiaireDto> pstbsDTO) {
        this.pstbsDTO = pstbsDTO;
    }

    public String getCodeAssure() {
        return codeAssure;
    }

    public void setCodeAssure(String codeAssure) {
        this.codeAssure = codeAssure;
    }

    public LocalDate getDateDebutCotisation() {
        return dateDebutCotisation;
    }

    public void setDateDebutCotisation(LocalDate dateDebutCotisation) {
        this.dateDebutCotisation = dateDebutCotisation;
    }

    public String getRegime() {
        return regime;
    }

    public void setRegime(String regime) {
        this.regime = regime;
    }

    @Override
    public String toString() {
        return "InfosBeneficiairesCotisationDTO [codeAssure=" + codeAssure + ", convention=" + convention
                + ", conventionId=" + conventionId + ", dateDebutCotisation=" + dateDebutCotisation
                + ", dateFinConvention=" + dateFinConvention + ", dateFinCotisation=" + dateFinCotisation
                + ", idAssure=" + idAssure + ", pstbsDTO=" + pstbsDTO + ", regime=" + regime + ", soms=" + soms
                + ", sops=" + sops + ", structureAffiliation=" + structureAffiliation + ", structureAffiliationId="
                + structureAffiliationId + ", structureId=" + structureId + ", typeBeneficiaire=" + typeBeneficiaire
                + ", typeBeneficiaireId=" + typeBeneficiaireId + "]";
    }

    

    

    

    

    

}
