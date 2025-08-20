package sn.cmu.sitfac.service.dto;

import java.io.Serializable;
import java.time.LocalDate;

import sn.cmu.sitfac.domain.enumeration.EtatFactureIndiv;

/**
 * A DTO for the PersonnePhysique entity.
 */
public class InfosFactureIndividuelleFiltreDto implements Serializable {

    private Long id;
    private LocalDate datePrestation;
    private Long personnePhysiqueId;
    private Long assureurId;
    private String numero;
    private String dataObject;
    private String prenom;
    private String nom;
    private String assureur;
    private Double montant;
    private Double ticketModerateur;
    private Double tiersPayant;
    private EtatFactureIndiv etat;
    public InfosFactureIndividuelleFiltreDto() {
        
    }

    public InfosFactureIndividuelleFiltreDto(
        Long id,
        LocalDate datePrestation,
        Long personnePhysiqueId,
        Long assureurId,
        String numero,
        Double montant,
        Double ticketModerateur,
        Double tiersPayant,
        EtatFactureIndiv etat,
        String dataObject

    ){
        this.id = id;
        this.datePrestation = datePrestation;
        this.personnePhysiqueId = personnePhysiqueId;
        this.assureurId = assureurId;
        this.numero = numero;
        this.montant = montant;
        this.ticketModerateur = ticketModerateur;
        this.tiersPayant = tiersPayant;
        this.etat = etat;
        this.dataObject=dataObject;
    }

 



    public Long getId() {
        return this.id;
    }


    public LocalDate getDatePrestation() {
        return this.datePrestation;
    }

    public void setDatePrestation(LocalDate datePrestation) {
        this.datePrestation = datePrestation;
    }


    public void setId(Long id) {
        this.id = id;
    }


    public Long getPersonnePhysiqueId() {
        return this.personnePhysiqueId;
    }

    public void setPersonnePhysiqueId(Long personnePhysiqueId) {
        this.personnePhysiqueId = personnePhysiqueId;
    }


    public String getNumero() {
        return this.numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getPrenom() {
        return this.prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getNom() {
        return this.nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getAssureur() {
        return this.assureur;
    }

    public void setAssureur(String assureur) {
        this.assureur = assureur;
    }

    public Double getMontant() {
        return this.montant;
    }

    public void setMontant(Double montant) {
        this.montant = montant;
    }

    public Double getTicketModerateur() {
        return this.ticketModerateur;
    }

    public void setTicketModerateur(Double ticketModerateur) {
        this.ticketModerateur = ticketModerateur;
    }

    public Double getTiersPayant() {
        return this.tiersPayant;
    }

    public void setTiersPayant(Double tiersPayant) {
        this.tiersPayant = tiersPayant;
    }


    public Long getAssureurId() {
        return this.assureurId;
    }

    public void setAssureurId(Long assureurId) {
        this.assureurId = assureurId;
    }

    public EtatFactureIndiv getEtat() {
        return this.etat;
    }

    public void setEtat(EtatFactureIndiv etat) {
        this.etat = etat;
    }

    
    public String getDataObject() {
        return dataObject;
    }

    public void setDataObject(String dataObject) {
        this.dataObject = dataObject;
    }

    


    @Override
    public String toString() {
        return "{" +
            " id='" + getId() + "'" +
            ", personnePhysiqueId='" + getPersonnePhysiqueId() + "'" +
            ", assureurId='" + getAssureurId() + "'" +
            ", numero='" + getNumero() + "'" +
            ", prenom='" + getPrenom() + "'" +
            ", nom='" + getNom() + "'" +
            ", assureur='" + getAssureur() + "'" +
            ", montant='" + getMontant() + "'" +
            ", ticketModerateur='" + getTicketModerateur() + "'" +
            ", tiersPayant='" + getTiersPayant() + "'" +
            ", etat='" + getEtat() + "'" +
            "}";
    }


    

    

    
}
