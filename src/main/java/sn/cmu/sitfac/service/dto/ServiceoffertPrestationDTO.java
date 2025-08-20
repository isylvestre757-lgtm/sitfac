package sn.cmu.sitfac.service.dto;

/**
 * A DTO for the ServiceoffertPrestation entity.
 */
public class ServiceoffertPrestationDTO {

    private Long id;

    private ServiceOffertDTO serviceOffert;

    private PrestationDTO prestation;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public ServiceOffertDTO getServiceOffert() {
        return serviceOffert;
    }

    public void setServiceOffert(ServiceOffertDTO serviceOffert) {
        this.serviceOffert = serviceOffert;
    }

    public PrestationDTO getPrestation() {
        return prestation;
    }

    public void setPrestation(PrestationDTO prestation) {
        this.prestation = prestation;
    }

}
