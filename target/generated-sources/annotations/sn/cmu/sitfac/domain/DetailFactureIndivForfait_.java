package sn.cmu.sitfac.domain;

import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(DetailFactureIndivForfait.class)
public abstract class DetailFactureIndivForfait_ {

	public static volatile SingularAttribute<DetailFactureIndivForfait, Long> tauxCouverture;
	public static volatile SingularAttribute<DetailFactureIndivForfait, FactureIndividuel> factureIndividuel;
	public static volatile SingularAttribute<DetailFactureIndivForfait, Long> forfaitId;
	public static volatile SingularAttribute<DetailFactureIndivForfait, Double> montant;
	public static volatile SingularAttribute<DetailFactureIndivForfait, Long> id;

}

