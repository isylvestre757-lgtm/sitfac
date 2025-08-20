package sn.cmu.sitfac.service.dto;
import java.io.Serializable;

/**
 * A DTO for the UpdateRendezVousDto.
 */
public class UpdateRendezVousDto implements Serializable {

    private int status;

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    
}
