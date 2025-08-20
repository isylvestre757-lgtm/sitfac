package sn.cmu.sitfac.service.dto;
import java.time.LocalDate;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the RendezVous entity.
 */
public class RendezVousDTO implements Serializable {

    private Long id;

    private String code;

    private String specialityCode;

    private String serviceCode;

    private String recipientCode;

    private String insuredCode;

    private String beneficiaireCode;

    private LocalDate preferredDay;

    private String preferredMoment;

    private String startTime;

    private String finishTime;

    private Integer status;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getSpecialityCode() {
        return specialityCode;
    }

    public void setSpecialityCode(String specialityCode) {
        this.specialityCode = specialityCode;
    }

    public String getServiceCode() {
        return serviceCode;
    }

    public void setServiceCode(String serviceCode) {
        this.serviceCode = serviceCode;
    }

    public String getRecipientCode() {
        return recipientCode;
    }

    public void setRecipientCode(String recipientCode) {
        this.recipientCode = recipientCode;
    }

    public String getInsuredCode() {
        return insuredCode;
    }

    public void setInsuredCode(String insuredCode) {
        this.insuredCode = insuredCode;
    }

    public String getBeneficiaireCode() {
        return beneficiaireCode;
    }

    public void setBeneficiaireCode(String beneficiaireCode) {
        this.beneficiaireCode = beneficiaireCode;
    }

    public LocalDate getPreferredDay() {
        return preferredDay;
    }

    public void setPreferredDay(LocalDate preferredDay) {
        this.preferredDay = preferredDay;
    }

    public String getPreferredMoment() {
        return preferredMoment;
    }

    public void setPreferredMoment(String preferredMoment) {
        this.preferredMoment = preferredMoment;
    }

    public String getStartTime() {
        return startTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public String getFinishTime() {
        return finishTime;
    }

    public void setFinishTime(String finishTime) {
        this.finishTime = finishTime;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        RendezVousDTO rendezVousDTO = (RendezVousDTO) o;
        if (rendezVousDTO.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), rendezVousDTO.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return "RendezVousDTO{" +
            "id=" + getId() +
            ", code='" + getCode() + "'" +
            ", specialityCode='" + getSpecialityCode() + "'" +
            ", serviceCode='" + getServiceCode() + "'" +
            ", recipientCode='" + getRecipientCode() + "'" +
            ", insuredCode='" + getInsuredCode() + "'" +
            ", beneficiaireCode='" + getBeneficiaireCode() + "'" +
            ", preferredDay='" + getPreferredDay() + "'" +
            ", preferredMoment='" + getPreferredMoment() + "'" +
            ", startTime='" + getStartTime() + "'" +
            ", finishTime='" + getFinishTime() + "'" +
            ", status=" + getStatus() +
            "}";
    }
}
