package sn.cmu.sitfac.service.dto;

/**
 * A DTO for the Adhesion entity.
 */
public class ServicesByTypeBeneficiaireDto  {

    public ServicesByTypeBeneficiaireDto(
        Long paquetSoinsId,
        String paquetSoinsLibelle,
        Long serviceId,
        Double plafondActe,
        Long tauxCouverture
    ) {
        this.paquetSoinsId = paquetSoinsId;
        this.paquetSoinsLibelle = paquetSoinsLibelle;
        this.serviceId = serviceId;
        this.plafondActe = plafondActe;
        this.tauxCouverture = tauxCouverture;
    }

    public ServicesByTypeBeneficiaireDto() {
        
    }
    private Long paquetSoinsId;
    private String paquetSoinsLibelle;
    private Long serviceId;
    private Double plafondActe;
    private Long tauxCouverture;

    public Long getPaquetSoinsId() {
        return paquetSoinsId;
    }

    public void setPaquetSoinsId(Long paquetSoinsId) {
        this.paquetSoinsId = paquetSoinsId;
    }

    public String getPaquetSoinsLibelle() {
        return paquetSoinsLibelle;
    }

    public void setPaquetSoinsLibelle(String paquetSoinsLibelle) {
        this.paquetSoinsLibelle = paquetSoinsLibelle;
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

    public Long getTauxCouverture() {
        return tauxCouverture;
    }

    public void setTauxCouverture(Long tauxCouverture) {
        this.tauxCouverture = tauxCouverture;
    }

    
    
}
