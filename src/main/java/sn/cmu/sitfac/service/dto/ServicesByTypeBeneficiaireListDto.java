package sn.cmu.sitfac.service.dto;
import java.util.List;

/**
 * A DTO for the ServicesByTypeBeneficiaire entity.
 */
public class ServicesByTypeBeneficiaireListDto {

    private List<ServicesByTypeBeneficiaireDto> servicesByTypeBeneficiaire;

    public List<ServicesByTypeBeneficiaireDto> getServicesByTypeBeneficiaire() {
        return servicesByTypeBeneficiaire;
    }

    public void setServicesByTypeBeneficiaire(List<ServicesByTypeBeneficiaireDto> servicesByTypeBeneficiaire) {
        this.servicesByTypeBeneficiaire = servicesByTypeBeneficiaire;
    }

    
}
