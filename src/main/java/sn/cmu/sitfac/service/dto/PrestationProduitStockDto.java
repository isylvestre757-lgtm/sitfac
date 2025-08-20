package sn.cmu.sitfac.service.dto;

import java.io.Serializable;
import java.util.List;

/**
 * A DTO for the PrestationProduit entity.
 */
public class PrestationProduitStockDto implements Serializable {

    private Long idPrestationProduit;

    private Integer quantite;

    private Long prestationId;

    private Long idProduit;

    private Boolean estIdentifiable;

    private String libelleProduit;

    private String codeProduit;

    private Long idCategorie;

    private String codeCategorie;

    private String libelleCategorie;

    private Long idStock;

    private Integer quantiteStock;

    private List<Long> quantiteStockArray;

    private List<String> references;

    public PrestationProduitStockDto() {
        
    }

    public PrestationProduitStockDto(Long idPrestationProduit, Integer quantite, Long prestationId, Long idProduit,
            Boolean estIdentifiable, String libelleProduit, String codeProduit, Long idCategorie, String codeCategorie,
            String libelleCategorie, Long idStock, Integer quantiteStock) {
        this.idPrestationProduit = idPrestationProduit;
        this.quantite = quantite;
        this.prestationId = prestationId;
        this.idProduit = idProduit;
        this.estIdentifiable = estIdentifiable;
        this.libelleProduit = libelleProduit;
        this.codeProduit = codeProduit;
        this.idCategorie = idCategorie;
        this.codeCategorie = codeCategorie;
        this.libelleCategorie = libelleCategorie;
        this.idStock = idStock;
        this.quantiteStock = quantiteStock;
    }

    public Long getIdPrestationProduit() {
        return idPrestationProduit;
    }

    public void setIdPrestationProduit(Long idPrestationProduit) {
        this.idPrestationProduit = idPrestationProduit;
    }

    public Integer getQuantite() {
        return quantite;
    }

    public void setQuantite(Integer quantite) {
        this.quantite = quantite;
    }

    public Long getPrestationId() {
        return prestationId;
    }

    public void setPrestationId(Long prestationId) {
        this.prestationId = prestationId;
    }

    public Long getIdProduit() {
        return idProduit;
    }

    public void setIdProduit(Long idProduit) {
        this.idProduit = idProduit;
    }

    public Boolean getEstIdentifiable() {
        return estIdentifiable;
    }

    public void setEstIdentifiable(Boolean estIdentifiable) {
        this.estIdentifiable = estIdentifiable;
    }

    public String getLibelleProduit() {
        return libelleProduit;
    }

    public void setLibelleProduit(String libelleProduit) {
        this.libelleProduit = libelleProduit;
    }

    public String getCodeProduit() {
        return codeProduit;
    }

    public void setCodeProduit(String codeProduit) {
        this.codeProduit = codeProduit;
    }

    public Long getIdCategorie() {
        return idCategorie;
    }

    public void setIdCategorie(Long idCategorie) {
        this.idCategorie = idCategorie;
    }

    public String getCodeCategorie() {
        return codeCategorie;
    }

    public void setCodeCategorie(String codeCategorie) {
        this.codeCategorie = codeCategorie;
    }

    public String getLibelleCategorie() {
        return libelleCategorie;
    }

    public void setLibelleCategorie(String libelleCategorie) {
        this.libelleCategorie = libelleCategorie;
    }

    public Long getIdStock() {
        return idStock;
    }

    public void setIdStock(Long idStock) {
        this.idStock = idStock;
    }

    public Integer getQuantiteStock() {
        return quantiteStock;
    }

    public void setQuantiteStock(Integer quantiteStock) {
        this.quantiteStock = quantiteStock;
    }

    public List<String> getReferences() {
        return references;
    }

    public void setReferences(List<String> references) {
        this.references = references;
    }

    public List<Long> getQuantiteStockArray() {
        return quantiteStockArray;
    }

    public void setQuantiteStockArray(List<Long> quantiteStockArray) {
        this.quantiteStockArray = quantiteStockArray;
    }

    
    
}
