package sn.cmu.sitfac.service.dto;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the DetailFactureIndiv entity.
 */
public class DetailFactureIndivDTO implements Serializable {

    private Long id;

    private String accompagnantNom;

    private String accompagnantPrenom;

    private String accompagnantCni;

    private String accompagnantRelation;

    private String accompagnantTel;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getAccompagnantNom() {
        return accompagnantNom;
    }

    public void setAccompagnantNom(String accompagnantNom) {
        this.accompagnantNom = accompagnantNom;
    }

    public String getAccompagnantPrenom() {
        return accompagnantPrenom;
    }

    public void setAccompagnantPrenom(String accompagnantPrenom) {
        this.accompagnantPrenom = accompagnantPrenom;
    }

    public String getAccompagnantCni() {
        return accompagnantCni;
    }

    public void setAccompagnantCni(String accompagnantCni) {
        this.accompagnantCni = accompagnantCni;
    }

    public String getAccompagnantRelation() {
        return accompagnantRelation;
    }

    public void setAccompagnantRelation(String accompagnantRelation) {
        this.accompagnantRelation = accompagnantRelation;
    }

    public String getAccompagnantTel() {
        return accompagnantTel;
    }

    public void setAccompagnantTel(String accompagnantTel) {
        this.accompagnantTel = accompagnantTel;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        DetailFactureIndivDTO detailFactureIndivDTO = (DetailFactureIndivDTO) o;
        if (detailFactureIndivDTO.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), detailFactureIndivDTO.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return "DetailFactureIndivDTO{" +
            "id=" + getId() +
            ", accompagnantNom='" + getAccompagnantNom() + "'" +
            ", accompagnantPrenom='" + getAccompagnantPrenom() + "'" +
            ", accompagnantCni='" + getAccompagnantCni() + "'" +
            ", accompagnantRelation='" + getAccompagnantRelation() + "'" +
            ", accompagnantTel='" + getAccompagnantTel() + "'" +
            "}";
    }
}
