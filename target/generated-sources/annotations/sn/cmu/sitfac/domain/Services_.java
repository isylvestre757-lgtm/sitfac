package sn.cmu.sitfac.domain;

import java.time.Instant;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;
import sn.cmu.sitfac.domain.enumeration.EtatServices;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(Services.class)
public abstract class Services_ {

	public static volatile SingularAttribute<Services, Instant> date_last_update;
	public static volatile SingularAttribute<Services, String> code;
	public static volatile SingularAttribute<Services, Long> id_last_user_update;
	public static volatile SingularAttribute<Services, Long> id_user_insert;
	public static volatile SingularAttribute<Services, String> libelle;
	public static volatile SingularAttribute<Services, Long> structure_id;
	public static volatile SingularAttribute<Services, Long> id;
	public static volatile SingularAttribute<Services, EtatServices> etat;
	public static volatile SingularAttribute<Services, Instant> date_creation;

}

