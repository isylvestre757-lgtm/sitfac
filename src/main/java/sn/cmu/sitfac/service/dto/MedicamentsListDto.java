package sn.cmu.sitfac.service.dto;

import java.util.List;

/**
 * A DTO for the PrestationsListDto entity.
 */
public class MedicamentsListDto  {

    private  List<MedicamentDTO> medicaments;

    public List<MedicamentDTO> getMedicaments() {
        return medicaments;
    }

    public void setMedicaments(List<MedicamentDTO> medicaments) {
        this.medicaments = medicaments;
    }
   
}
