package sn.cmu.sitfac.service.dto;

import java.io.Serializable;
import java.util.List;

/**
 * A DTO for the FactureIndivAvecDetail entity.
 */
public class DataOjectDto  implements Serializable {

    public DataOjectDto() {
        
    }

    public DataOjectDto(FactureIndivPdfDTO fiPDF, String url) {
        this.fiPDF = fiPDF;
        this.url = url;
    }

    private FactureIndivPdfDTO fiPDF;

    private String url;

    public FactureIndivPdfDTO getFiPDF() {
        return fiPDF;
    }

    public void setFiPDF(FactureIndivPdfDTO fiPDF) {
        this.fiPDF = fiPDF;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    @Override
    public String toString() {
        return "DataOjectDto [fiPDF=" + fiPDF + ", url=" + url + "]";
    }

    
    
}
