package sn.cmu.sitfac.service.dto;

import java.util.List;

/**
 * A DTO for the DataResponseFactureIndiv.
 */
public class DataResponseFactureIndivDto  {

    private FactureIndividuelDTO facture;

    private Boolean status;

    private String msg;

    public FactureIndividuelDTO getFacture() {
        return facture;
    }

    public void setFacture(FactureIndividuelDTO facture) {
        this.facture = facture;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public Boolean getStatus() {
        return status;
    }

    public void setStatus(Boolean status) {
        this.status = status;
    }
}
