package sn.cmu.sitfac.service.dto;

import java.io.Serializable;
import java.util.List;

/**
 * A DTO for the FactureGlobalFactureIndvsDTO entity.
 */
public class FactureGlobalFactureIndivsDTO implements Serializable {

    private FactureGlobaleDTO factureGlobale;
    private List<FactureIndividuelDTO> listFactureIndividuels;

  

    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    @Override
    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override
    protected void finalize() throws Throwable {
        super.finalize();
    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }

    @Override
    public String toString() {
        return super.toString();
    }

    public FactureGlobaleDTO getFactureGlobale() {
        return factureGlobale;
    }

    public void setFactureGlobale(FactureGlobaleDTO factureGlobale) {
        this.factureGlobale = factureGlobale;
    }

    public List<FactureIndividuelDTO> getListFactureIndividuels() {
        return listFactureIndividuels;
    }

    public void setListFactureIndividuels(List<FactureIndividuelDTO> listFactureIndividuels) {
        this.listFactureIndividuels = listFactureIndividuels;
    }

}