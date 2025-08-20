package sn.cmu.sitfac.service.dto;

import javax.validation.constraints.*;

/**
 * A DTO for the ServiceOffert entity.
 */
public class ServiceOffertDTO {

    private Long id;

    @NotNull
    private String code;

    @NotNull
    private String libelle;

    private TypeServiceDTO typeService;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public TypeServiceDTO getTypeService() {
        return typeService;
    }

    public void setTypeService(TypeServiceDTO typeService) {
        this.typeService = typeService;
    }
}
