package sn.cmu.sitfac.service.dto;

import java.util.List;

/**
 * A DTO for the DataResponseFactureIndiv.
 */
public class DataResponseTarifPrestaStructureDto  {

    private TarifPrestaStructureDTO[] tarifPrestaStructureDTOs;

    private Boolean status;

    private String msg;

   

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

    public TarifPrestaStructureDTO[] getTarifPrestaStructureDTOs() {
        return tarifPrestaStructureDTOs;
    }

    public void setTarifPrestaStructureDTOs(TarifPrestaStructureDTO[] tarifPrestaStructureDTOs) {
        this.tarifPrestaStructureDTOs = tarifPrestaStructureDTOs;
    }
}
