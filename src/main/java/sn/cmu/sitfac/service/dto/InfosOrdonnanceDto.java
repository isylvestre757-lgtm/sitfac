package sn.cmu.sitfac.service.dto;

import java.time.Instant;
import java.time.LocalDate;
import org.springframework.cloud.cloudfoundry.com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;
import java.io.Serializable;
import java.util.List;
import sn.cmu.sitfac.domain.enumeration.TypePiece;
import sn.cmu.sitfac.domain.enumeration.EtatOrdonnance;
import sn.cmu.sitfac.domain.enumeration.Genre;
import sn.cmu.sitfac.domain.enumeration.NatureOrdonnance;

/**
 * A DTO for the PersonnePhysique entity.
 */
public class InfosOrdonnanceDto implements Serializable {

    public InfosOrdonnanceDto() {
        
    }

    

    private String numeroOrdonnance;

    private EtatOrdonnance etatOrdonnance;

    private Instant dateDelivrance;

    private StructureDTO prestataire;

    private NatureOrdonnance natureOrdonnance;

    private String prenom;

    private String nom;

    @DateTimeFormat(iso = DateTimeFormat.ISO.TIME)
    @JsonFormat(pattern = "YYYY-MM-dd HH:mm")
    private LocalDate dateNaissance;

    private String lieuNaissance;

    private String adresse;

    private String telephone;

    private String piece;

    private TypePiece typePiece;

    private String immatriculation;

    private String codeAssure;

    private String email;

    private Genre genre;

    List<InfosAdhesionsCotisationDto> adhesions;

    List<DetailOrdonnancePrestaDTO> dops;

    List<DetailOrdonnanceMedicamentDto> doms;

    private UserInfosDTO userInfos;

    private Double montantTotal;

    private FactureIndividuelDTO factureIndividuel;

    InfosAdhesionsCotisationDto adhesion;

    

    
    public String getNumeroOrdonnance() {
        return numeroOrdonnance;
    }

    public void setNumeroOrdonnance(String numeroOrdonnance) {
        this.numeroOrdonnance = numeroOrdonnance;
    }
    
    public Instant getDateDelivrance() {
        return dateDelivrance;
    }

    public void setDateDelivrance(Instant dateDelivrance) {
        this.dateDelivrance = dateDelivrance;
    }

    public StructureDTO getPrestataire() {
        return prestataire;
    }

    public void setPrestataire(StructureDTO prestataire) {
        this.prestataire = prestataire;
    }

    public NatureOrdonnance getNatureOrdonnance() {
        return natureOrdonnance;
    }

    public void setNatureOrdonnance(NatureOrdonnance natureOrdonnance) {
        this.natureOrdonnance = natureOrdonnance;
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

    public TypePiece getTypePiece() {
        return typePiece;
    }

    public void setTypePiece(TypePiece typePiece) {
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

    public Genre getGenre() {
        return genre;
    }

    public void setGenre(Genre genre) {
        this.genre = genre;
    }

    public List<InfosAdhesionsCotisationDto> getAdhesions() {
        return adhesions;
    }

    public void setAdhesions(List<InfosAdhesionsCotisationDto> adhesions) {
        this.adhesions = adhesions;
    }

    public List<DetailOrdonnancePrestaDTO> getDops() {
        return dops;
    }

    public void setDops(List<DetailOrdonnancePrestaDTO> dops) {
        this.dops = dops;
    }

    public List<DetailOrdonnanceMedicamentDto> getDoms() {
        return doms;
    }

    public void setDoms(List<DetailOrdonnanceMedicamentDto> doms) {
        this.doms = doms;
    }

    public EtatOrdonnance getEtatOrdonnance() {
        return etatOrdonnance;
    }

    public void setEtatOrdonnance(EtatOrdonnance etatOrdonnance) {
        this.etatOrdonnance = etatOrdonnance;
    }

    public UserInfosDTO getUserInfos() {
        return userInfos;
    }

    public void setUserInfos(UserInfosDTO userInfos) {
        this.userInfos = userInfos;
    }

    public Double getMontantTotal() {
        return montantTotal;
    }

    public void setMontantTotal(Double montantTotal) {
        this.montantTotal = montantTotal;
    }

    public String getCodeAssure() {
        return codeAssure;
    }

    public void setCodeAssure(String codeAssure) {
        this.codeAssure = codeAssure;
    }

    public FactureIndividuelDTO getFactureIndividuel() {
        return factureIndividuel;
    }

    public void setFactureIndividuel(FactureIndividuelDTO factureIndividuel) {
        this.factureIndividuel = factureIndividuel;
    }

    public InfosAdhesionsCotisationDto getAdhesion() {
        return adhesion;
    }

    public void setAdhesion(InfosAdhesionsCotisationDto adhesion) {
        this.adhesion = adhesion;
    }

    @Override
    public String toString() {
        return "InfosOrdonnanceDto [adhesion=" + adhesion + ", adhesions=" + adhesions + ", adresse=" + adresse
                + ", codeAssure=" + codeAssure + ", dateDelivrance=" + dateDelivrance + ", dateNaissance="
                + dateNaissance + ", doms=" + doms + ", dops=" + dops + ", email=" + email + ", etatOrdonnance="
                + etatOrdonnance + ", factureIndividuel=" + factureIndividuel + ", genre=" + genre
                + ", immatriculation=" + immatriculation + ", lieuNaissance=" + lieuNaissance + ", montantTotal="
                + montantTotal + ", natureOrdonnance=" + natureOrdonnance + ", nom=" + nom + ", numeroOrdonnance="
                + numeroOrdonnance + ", piece=" + piece + ", prenom=" + prenom + ", prestataire=" + prestataire
                + ", telephone=" + telephone + ", typePiece=" + typePiece + ", userInfos=" + userInfos + "]";
    }

    

    

    
    

    

    

    

   


    
    
    

    

    

}
