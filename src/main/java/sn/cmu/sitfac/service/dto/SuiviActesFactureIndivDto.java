package sn.cmu.sitfac.service.dto;
import java.io.Serializable;

/**
 * A DTO for the SuiviActesFactureIndivDto.
 */
public class SuiviActesFactureIndivDto implements Serializable {

    public SuiviActesFactureIndivDto() {
        
    }

    private Long idPrestation;

    private String libellePrestation;

    private Long nombre;

    private Double montant;

    private Double ticketModerateur;

    private Double tiersPayant;

    public SuiviActesFactureIndivDto(Long idPrestation, Long nombre, double montant, Double ticketModerateur, Double tiersPayant) {
        this.idPrestation = idPrestation;
        this.nombre = nombre;
        this.montant = montant;
        this.ticketModerateur = ticketModerateur;
        this.tiersPayant = tiersPayant;
    }

    public Long getIdPrestation() {
        return idPrestation;
    }

    public void setIdPrestation(Long idPrestation) {
        this.idPrestation = idPrestation;
    }

    public String getLibellePrestation() {
        return libellePrestation;
    }

    public void setLibellePrestation(String libellePrestation) {
        this.libellePrestation = libellePrestation;
    }

    public Long getNombre() {
        return nombre;
    }

    public void setNombre(Long nombre) {
        this.nombre = nombre;
    }

    public Double getMontant() {
        return montant;
    }

    public void setMontant(Double montant) {
        this.montant = montant;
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
}
