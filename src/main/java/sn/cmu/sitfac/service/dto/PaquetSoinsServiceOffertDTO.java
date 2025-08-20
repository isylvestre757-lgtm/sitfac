package sn.cmu.sitfac.service.dto;
import javax.validation.constraints.*;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the PaquetSoinsServiceOffert entity.
 */
public class PaquetSoinsServiceOffertDTO implements Serializable {

    /**
     *
     */
    private static final long serialVersionUID = 1L;

    private Long id;

    @NotNull
    private Long serviceId;

    private Double plafondActe;

    private Double plafondParPeriode;

    private Integer dureePlafond;
    
    private Long tauxCouverture;

    private PaquetSoinsDTO paquetSoins;

    private ServiceOffertDTO serviceOffert;
    
    private boolean selectedInConvention;

    public Long getId() {
        return id;
    }

 

	public boolean isSelectedInConvention() {
		return selectedInConvention;
	}
   
	public void setSelectedInConvention(boolean selectedInConvention) {
		this.selectedInConvention = selectedInConvention;
	}


	public void setId(Long id) {
        this.id = id;
    }

    public Long getServiceId() {
        return serviceId;
    }

    public void setServiceId(Long serviceId) {
        this.serviceId = serviceId;
    }

    public Double getPlafondActe() {
        return plafondActe;
    }

    public void setPlafondActe(Double plafondActe) {
        this.plafondActe = plafondActe;
    }

    public Double getPlafondParPeriode() {
        return plafondParPeriode;
    }

    public void setPlafondParPeriode(Double plafondParPeriode) {
        this.plafondParPeriode = plafondParPeriode;
    }

    public Integer getDureePlafond() {
        return dureePlafond;
    }
    /**
     * @return the serviceOffert
     */
    public ServiceOffertDTO getServiceOffert() {
        return serviceOffert;
    }

    /**
     * @param serviceOffert the serviceOffert to set
     */
    public void setServiceOffert(ServiceOffertDTO serviceOffert) {
        this.serviceOffert = serviceOffert;
    }
    

    public void setDureePlafond(Integer dureePlafond) {
        this.dureePlafond = dureePlafond;
    }
 
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        PaquetSoinsServiceOffertDTO paquetSoinsServiceOffertDTO = (PaquetSoinsServiceOffertDTO) o;
        if (paquetSoinsServiceOffertDTO.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), paquetSoinsServiceOffertDTO.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return "PaquetSoinsServiceOffertDTO{" +
            "id=" + getId() +
            ", serviceId=" + getServiceId() +
            ", plafondActe=" + getPlafondActe() +
            ", plafondParPeriode=" + getPlafondParPeriode() +
            ", dureePlafond=" + getDureePlafond() +
            ", paquetSoins=" + getPaquetSoins() +
            ", paquetSoins=" + getTauxCouverture() +
            ", serviceOffert=" + getServiceOffert()+
            "}";
    }

    /**
     * @return the paquetSoins
     */
    public PaquetSoinsDTO getPaquetSoins() {
        return paquetSoins;
    }

    /**
     * @param paquetSoins the paquetSoins to set
     */
    public void setPaquetSoins(PaquetSoinsDTO paquetSoins) {
        this.paquetSoins = paquetSoins;
    }

    /**
     * @return the tauxCouverture
     */
    public Long getTauxCouverture() {
        return tauxCouverture;
    }

    /**
     * @param tauxCouverture the tauxCouverture to set
     */
    public void setTauxCouverture(Long tauxCouverture) {
        this.tauxCouverture = tauxCouverture;
    }
}
