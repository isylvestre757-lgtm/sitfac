package sn.cmu.sitfac.service.dto;
import java.io.Serializable;

/**
 * A DTO for the InfoApiSamaDto.
 */
public class InfoApiSamaDto implements Serializable {

    private CredentielDto credentiel;

    private String url;

    public CredentielDto getCredentiel() {
        return credentiel;
    }

    public void setCredentiel(CredentielDto credentiel) {
        this.credentiel = credentiel;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }
}
