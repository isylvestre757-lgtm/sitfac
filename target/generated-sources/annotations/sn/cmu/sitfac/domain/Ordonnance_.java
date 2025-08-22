package sn.cmu.sitfac.domain;

import java.time.Instant;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;
import sn.cmu.sitfac.domain.enumeration.EtatOrdonnance;
import sn.cmu.sitfac.domain.enumeration.NatureOrdonnance;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(Ordonnance.class)
public abstract class Ordonnance_ {

	public static volatile SingularAttribute<Ordonnance, Long> userUpdateId;
	public static volatile SingularAttribute<Ordonnance, NatureOrdonnance> natureOrdonnance;
	public static volatile SingularAttribute<Ordonnance, Instant> dateLastUpdate;
	public static volatile SingularAttribute<Ordonnance, String> numero;
	public static volatile SingularAttribute<Ordonnance, Instant> dateDelivrance;
	public static volatile SingularAttribute<Ordonnance, Long> personnePhysiqueId;
	public static volatile SingularAttribute<Ordonnance, Long> userInsertId;
	public static volatile SingularAttribute<Ordonnance, Long> id;
	public static volatile SingularAttribute<Ordonnance, Long> prestataireId;
	public static volatile SingularAttribute<Ordonnance, EtatOrdonnance> etat;

}

