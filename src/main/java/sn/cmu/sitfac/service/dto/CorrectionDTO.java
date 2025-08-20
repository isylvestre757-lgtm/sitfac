package sn.cmu.sitfac.service.dto;

import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;

/**
 * A DTO for the {@link sn.cmu.sitfac.domain.Correction} entity.
 */
public class CorrectionDTO implements Serializable {

    private Long id;

    private Long factureGlobaleId;

    private Long factureIndividuelId;

    private Long nouvelleFactureIndivId;

    private Long userInsert;

    private Instant dateInsert;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getFactureGlobaleId() {
        return factureGlobaleId;
    }

    public void setFactureGlobaleId(Long factureGlobaleId) {
        this.factureGlobaleId = factureGlobaleId;
    }

    public Long getFactureIndividuelId() {
        return factureIndividuelId;
    }

    public void setFactureIndividuelId(Long factureIndividuelId) {
        this.factureIndividuelId = factureIndividuelId;
    }

    public Long getNouvelleFactureIndivId() {
        return nouvelleFactureIndivId;
    }

    public void setNouvelleFactureIndivId(Long nouvelleFactureIndivId) {
        this.nouvelleFactureIndivId = nouvelleFactureIndivId;
    }

    public Long getUserInsert() {
        return userInsert;
    }

    public void setUserInsert(Long userInsert) {
        this.userInsert = userInsert;
    }

    public Instant getDateInsert() {
        return dateInsert;
    }

    public void setDateInsert(Instant dateInsert) {
        this.dateInsert = dateInsert;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof CorrectionDTO)) {
            return false;
        }

        CorrectionDTO correctionDTO = (CorrectionDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, correctionDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "CorrectionDTO{" +
            "id=" + getId() +
            ", factureGlobaleId=" + getFactureGlobaleId() +
            ", factureIndividuelId=" + getFactureIndividuelId() +
            ", nouvelleFactureIndivId=" + getNouvelleFactureIndivId() +
            ", userInsert=" + getUserInsert() +
            ", dateInsert='" + getDateInsert() + "'" +
            "}";
    }
}
