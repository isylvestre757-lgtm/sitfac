package sn.cmu.sitfac.service.dto;

import java.util.List;

/**
 * A DTO for the StructureIDServices entity.
 */
public class MedicamentsIDDto  {

    private  List<Long> medicamentsIds;

    public List<Long> getMedicamentsIds() {
        return medicamentsIds;
    }

    public void setMedicamentsIds(List<Long> medicamentsIds) {
        this.medicamentsIds = medicamentsIds;
    }
   
}
