package sn.cmu.sitfac.domain;

import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(DetailFactureIndivPresta.class)
public abstract class DetailFactureIndivPresta_ {

	public static volatile SingularAttribute<DetailFactureIndivPresta, Long> tauxCouverture;
	public static volatile SingularAttribute<DetailFactureIndivPresta, FactureIndividuel> factureIndividuel;
	public static volatile SingularAttribute<DetailFactureIndivPresta, Long> prestationId;
	public static volatile SingularAttribute<DetailFactureIndivPresta, String> mesure;
	public static volatile SingularAttribute<DetailFactureIndivPresta, Double> montant;
	public static volatile SingularAttribute<DetailFactureIndivPresta, Long> id;
	public static volatile SingularAttribute<DetailFactureIndivPresta, Integer> quantite;

}

