package sn.cmu.sitfac.domain;

import java.time.Instant;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(Correction.class)
public abstract class Correction_ {

	public static volatile SingularAttribute<Correction, Long> factureIndividuelId;
	public static volatile SingularAttribute<Correction, Long> nouvelleFactureIndivId;
	public static volatile SingularAttribute<Correction, Long> userInsert;
	public static volatile SingularAttribute<Correction, Instant> dateInsert;
	public static volatile SingularAttribute<Correction, Long> factureGlobaleId;
	public static volatile SingularAttribute<Correction, Long> id;

}

