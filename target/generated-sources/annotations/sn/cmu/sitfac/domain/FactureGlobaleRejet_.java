package sn.cmu.sitfac.domain;

import java.time.Instant;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(FactureGlobaleRejet.class)
public abstract class FactureGlobaleRejet_ {

	public static volatile SingularAttribute<FactureGlobaleRejet, Instant> dateRejet;
	public static volatile SingularAttribute<FactureGlobaleRejet, MotifRejetFacture> motifRejetFacture;
	public static volatile SingularAttribute<FactureGlobaleRejet, Long> id;
	public static volatile SingularAttribute<FactureGlobaleRejet, String> commentaire;
	public static volatile SingularAttribute<FactureGlobaleRejet, FactureGlobale> factureGlobale;

}

