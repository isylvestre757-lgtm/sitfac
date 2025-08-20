package sn.cmu.sitfac.domain;



import javax.persistence.*;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

/**
 * A RendezVous.
 */
@Entity
@Table(name = "rendez_vous")
public class RendezVous implements Serializable {

    private static final long serialVersionUID = 1L;
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "code")
    private String code;

    @Column(name = "speciality_code")
    private String specialityCode;

    @Column(name = "service_code")
    private String serviceCode;

    @Column(name = "recipient_code")
    private String recipientCode;

    @Column(name = "insured_code")
    private String insuredCode;

    @Column(name = "beneficiaire_code")
    private String beneficiaireCode;

    @Column(name = "preferred_day")
    private LocalDate preferredDay;

    @Column(name = "preferred_moment")
    private String preferredMoment;

    @Column(name = "start_time")
    private String startTime;

    @Column(name = "finish_time")
    private String finishTime;

    @Column(name = "status")
    private Integer status;

    // jhipster-needle-entity-add-field - JHipster will add fields here, do not remove
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public RendezVous code(String code) {
        this.code = code;
        return this;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getSpecialityCode() {
        return specialityCode;
    }

    public RendezVous specialityCode(String specialityCode) {
        this.specialityCode = specialityCode;
        return this;
    }

    public void setSpecialityCode(String specialityCode) {
        this.specialityCode = specialityCode;
    }

    public String getServiceCode() {
        return serviceCode;
    }

    public RendezVous serviceCode(String serviceCode) {
        this.serviceCode = serviceCode;
        return this;
    }

    public void setServiceCode(String serviceCode) {
        this.serviceCode = serviceCode;
    }

    public String getRecipientCode() {
        return recipientCode;
    }

    public RendezVous recipientCode(String recipientCode) {
        this.recipientCode = recipientCode;
        return this;
    }

    public void setRecipientCode(String recipientCode) {
        this.recipientCode = recipientCode;
    }

    public String getInsuredCode() {
        return insuredCode;
    }

    public RendezVous insuredCode(String insuredCode) {
        this.insuredCode = insuredCode;
        return this;
    }

    public void setInsuredCode(String insuredCode) {
        this.insuredCode = insuredCode;
    }

    public String getBeneficiaireCode() {
        return beneficiaireCode;
    }

    public RendezVous beneficiaireCode(String beneficiaireCode) {
        this.beneficiaireCode = beneficiaireCode;
        return this;
    }

    public void setBeneficiaireCode(String beneficiaireCode) {
        this.beneficiaireCode = beneficiaireCode;
    }

    public LocalDate getPreferredDay() {
        return preferredDay;
    }

    public RendezVous preferredDay(LocalDate preferredDay) {
        this.preferredDay = preferredDay;
        return this;
    }

    public void setPreferredDay(LocalDate preferredDay) {
        this.preferredDay = preferredDay;
    }

    public String getPreferredMoment() {
        return preferredMoment;
    }

    public RendezVous preferredMoment(String preferredMoment) {
        this.preferredMoment = preferredMoment;
        return this;
    }

    public void setPreferredMoment(String preferredMoment) {
        this.preferredMoment = preferredMoment;
    }

    public String getStartTime() {
        return startTime;
    }

    public RendezVous startTime(String startTime) {
        this.startTime = startTime;
        return this;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public String getFinishTime() {
        return finishTime;
    }

    public RendezVous finishTime(String finishTime) {
        this.finishTime = finishTime;
        return this;
    }

    public void setFinishTime(String finishTime) {
        this.finishTime = finishTime;
    }

    public Integer getStatus() {
        return status;
    }

    public RendezVous status(Integer status) {
        this.status = status;
        return this;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }
    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here, do not remove

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        RendezVous rendezVous = (RendezVous) o;
        if (rendezVous.getId() == null || getId() == null) {
            return false;
        }
        return Objects.equals(getId(), rendezVous.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return "RendezVous{" +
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
