package sn.cmu.sitfac.service.dto;
import java.io.Serializable;
import java.util.Objects;

import javax.validation.constraints.NotNull;
import sn.cmu.sitfac.domain.enumeration.NatureFacture;

/**
 * A DTO for the FactureIndividuel entity.
 */
public class FactureIndividuelChampReduitDto implements Serializable {

    private Long id;

    @NotNull
    private String numero;

    private Double montant;

    private Long personnePhysiqueId;
    
    private Long prestataireId;

    private Long assureurId;

    private Double ticketModerateur;

    private Double tiersPayant;

    private NatureFacture natureFacture;

    public FactureIndividuelChampReduitDto(
        Long id,
        String numero,

        Double montant,

        Long personnePhysiqueId,
        
        Long prestataireId,

        Long assureurId,

        Double ticketModerateur,

        Double tiersPayant,

        NatureFacture natureFacture
    )
    {
        this.id = id;
        this.numero = numero;

        this.numero = numero;

        this.personnePhysiqueId = personnePhysiqueId;
        
        this.prestataireId = prestataireId;

        this.assureurId = assureurId;

        this.ticketModerateur = ticketModerateur;

        this.tiersPayant = tiersPayant;

        this.natureFacture = natureFacture;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    

    public Double getMontant() {
        return montant;
    }

    public void setMontant(Double montant) {
        this.montant = montant;
    }

    public Long getPersonnePhysiqueId() {
        return personnePhysiqueId;
    }

    public void setPersonnePhysiqueId(Long personnePhysiqueId) {
        this.personnePhysiqueId = personnePhysiqueId;
    }
    public Long getAssureurId() {
        return assureurId;
    }

    public void setAssureurId(Long assureurId) {
        this.assureurId = assureurId;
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

    public NatureFacture getNatureFacture() {
        return natureFacture;
    }

    public void setNatureFacture(NatureFacture natureFacture) {
        this.natureFacture = natureFacture;
    }
	
	public Long getPrestataireId() {
		return prestataireId;
	}

	public void setPrestataireId(Long prestataireId) {
		this.prestataireId = prestataireId;
	}

	@Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        FactureIndividuelDTO factureIndividuelDTO = (FactureIndividuelDTO) o;
        if (factureIndividuelDTO.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), factureIndividuelDTO.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }
    
}
