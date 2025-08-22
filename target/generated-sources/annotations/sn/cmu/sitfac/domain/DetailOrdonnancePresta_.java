package sn.cmu.sitfac.domain;

import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(DetailOrdonnancePresta.class)
public abstract class DetailOrdonnancePresta_ {

	public static volatile SingularAttribute<DetailOrdonnancePresta, Integer> quantiteFournie;
	public static volatile SingularAttribute<DetailOrdonnancePresta, Long> prestationId;
	public static volatile SingularAttribute<DetailOrdonnancePresta, Ordonnance> ordonnance;
	public static volatile SingularAttribute<DetailOrdonnancePresta, Double> montant;
	public static volatile SingularAttribute<DetailOrdonnancePresta, Long> id;
	public static volatile SingularAttribute<DetailOrdonnancePresta, Integer> quantitePrescrite;

}

