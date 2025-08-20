package sn.cmu.sitfac.service.dto;

import java.io.Serializable;

public class TypeBenefDTO  implements Serializable{
    
    private Long id;
    private String code;
    private String libelle;


    public TypeBenefDTO() {
    }


    public TypeBenefDTO(Long id, String code, String libelle) {
        this.id = id;
        this.code = code;
        this.libelle = libelle;
    }


    public Long getId() {
        return this.id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCode() {
        return this.code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLibelle() {
        return this.libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

}
