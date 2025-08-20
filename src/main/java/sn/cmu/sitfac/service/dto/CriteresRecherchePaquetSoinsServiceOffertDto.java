package sn.cmu.sitfac.service.dto;
import java.util.List;

/**
 * A DTO for the EnrolUser entity.
 */
public class CriteresRecherchePaquetSoinsServiceOffertDto {

    private Long conventionId;

    private List<Long> servicesID;

    public Long getConventionId() {
        return conventionId;
    }

    public void setConventionId(Long conventionId) {
        this.conventionId = conventionId;
    }

    public List<Long> getServicesID() {
        return servicesID;
    }

    public void setServicesID(List<Long> servicesID) {
        this.servicesID = servicesID;
    }

    
}
