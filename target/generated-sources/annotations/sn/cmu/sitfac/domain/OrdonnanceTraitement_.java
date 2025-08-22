package sn.cmu.sitfac.domain;

import java.time.Instant;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(OrdonnanceTraitement.class)
public abstract class OrdonnanceTraitement_ {

	public static volatile SingularAttribute<OrdonnanceTraitement, Double> quantiteFournie;
	public static volatile SingularAttribute<OrdonnanceTraitement, Long> prestationMedicamentId;
	public static volatile SingularAttribute<OrdonnanceTraitement, Double> prix;
	public static volatile SingularAttribute<OrdonnanceTraitement, Double> tiersPayant;
	public static volatile SingularAttribute<OrdonnanceTraitement, Double> taux;
	public static volatile SingularAttribute<OrdonnanceTraitement, Double> ticketModerateur;
	public static volatile SingularAttribute<OrdonnanceTraitement, Ordonnance> ordonnance;
	public static volatile SingularAttribute<OrdonnanceTraitement, Long> userInsertId;
	public static volatile SingularAttribute<OrdonnanceTraitement, Instant> dateTraitement;
	public static volatile SingularAttribute<OrdonnanceTraitement, Long> id;
	public static volatile SingularAttribute<OrdonnanceTraitement, Long> prestataireId;
	public static volatile SingularAttribute<OrdonnanceTraitement, Long> assureurId;

}

