package sn.cmu.sitfac.service.dto;

import java.util.List;

/**
 * A DTO for the StructureIDServices entity.
 */
public class PrestationsIDDto  {

    private  Long conventionId;

    private  List<Long> prestationsIds;

    public List<Long> getPrestationsIds() {
        return prestationsIds;
    }

    public void setPrestationsIds(List<Long> prestationsIds) {
        this.prestationsIds = prestationsIds;
    }

    public Long getConventionId() {
        return conventionId;
    }

    public void setConventionId(Long conventionId) {
        this.conventionId = conventionId;
    }

   
}
