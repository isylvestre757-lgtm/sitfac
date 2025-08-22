package sn.cmu.sitfac.domain;

import java.time.LocalDate;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(RendezVous.class)
public abstract class RendezVous_ {

	public static volatile SingularAttribute<RendezVous, String> beneficiaireCode;
	public static volatile SingularAttribute<RendezVous, String> finishTime;
	public static volatile SingularAttribute<RendezVous, String> code;
	public static volatile SingularAttribute<RendezVous, String> specialityCode;
	public static volatile SingularAttribute<RendezVous, String> insuredCode;
	public static volatile SingularAttribute<RendezVous, String> serviceCode;
	public static volatile SingularAttribute<RendezVous, LocalDate> preferredDay;
	public static volatile SingularAttribute<RendezVous, String> startTime;
	public static volatile SingularAttribute<RendezVous, Long> id;
	public static volatile SingularAttribute<RendezVous, String> recipientCode;
	public static volatile SingularAttribute<RendezVous, String> preferredMoment;
	public static volatile SingularAttribute<RendezVous, Integer> status;

}

