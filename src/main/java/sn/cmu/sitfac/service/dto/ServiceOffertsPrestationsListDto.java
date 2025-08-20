package sn.cmu.sitfac.service.dto;
import java.util.List;

/**
 * A DTO for the ServiceoffertPrestation entity.
 */
public class ServiceOffertsPrestationsListDto {

    private List<ServiceoffertPrestationDTO> serviceoffertPrestation;

    public List<ServiceoffertPrestationDTO> getServiceoffertPrestation() {
        return serviceoffertPrestation;
    }

    public void setServiceoffertPrestation(List<ServiceoffertPrestationDTO> serviceoffertPrestation) {
        this.serviceoffertPrestation = serviceoffertPrestation;
    }

    
}
