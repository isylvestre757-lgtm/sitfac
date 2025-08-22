package sn.cmu.sitfac.domain;

import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(DetailOrdonnanceMedic.class)
public abstract class DetailOrdonnanceMedic_ {

	public static volatile SingularAttribute<DetailOrdonnanceMedic, Integer> quantiteFournie;
	public static volatile SingularAttribute<DetailOrdonnanceMedic, Ordonnance> ordonnance;
	public static volatile SingularAttribute<DetailOrdonnanceMedic, Long> medicamentId;
	public static volatile SingularAttribute<DetailOrdonnanceMedic, Double> montant;
	public static volatile SingularAttribute<DetailOrdonnanceMedic, String> posologie;
	public static volatile SingularAttribute<DetailOrdonnanceMedic, Long> id;
	public static volatile SingularAttribute<DetailOrdonnanceMedic, Integer> quantitePrescrite;

}

