package sn.cmu.sitfac.service.dto;
/**
 * A DTO for the ServiceoffertMedicament entity.
 */
public class ServiceoffertMedicamentDTO{

    private Long id;

    private MedicamentDTO medicament;

    private ServiceOffertDTO serviceOffert;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public MedicamentDTO getMedicament() {
        return medicament;
    }

    public void setMedicament(MedicamentDTO medicament) {
        this.medicament = medicament;
    }

    public ServiceOffertDTO getServiceOffert() {
        return serviceOffert;
    }

    public void setServiceOffert(ServiceOffertDTO serviceOffert) {
        this.serviceOffert = serviceOffert;
    }
}
