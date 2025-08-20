package sn.cmu.sitfac.service.dto;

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
public class InfosBeneficiaireRechercheOrdonnanceDTO implements Serializable {

    public InfosBeneficiaireRechercheOrdonnanceDTO() {
        
    }

    private Long id;

    private String codeAssure;
    
    private String prenom;

    private String nom;

    public InfosBeneficiaireRechercheOrdonnanceDTO(Long id, String codeAssure, String prenom, String nom) {
        this.id = id;
        this.codeAssure = codeAssure;
        this.prenom = prenom;
        this.nom = nom;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCodeAssure() {
        return codeAssure;
    }

    public void setCodeAssure(String codeAssure) {
        this.codeAssure = codeAssure;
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

    
}
