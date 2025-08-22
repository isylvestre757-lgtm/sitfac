package sn.cmu.sitfac.domain;

import java.time.Instant;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(TarifPrestaStructure.class)
public abstract class TarifPrestaStructure_ {

	public static volatile SingularAttribute<TarifPrestaStructure, Instant> date_last_update;
	public static volatile SingularAttribute<TarifPrestaStructure, Long> id_last_user_update;
	public static volatile SingularAttribute<TarifPrestaStructure, Long> prestation_id;
	public static volatile SingularAttribute<TarifPrestaStructure, Long> id_user_insert;
	public static volatile SingularAttribute<TarifPrestaStructure, Double> montant;
	public static volatile SingularAttribute<TarifPrestaStructure, Long> structure_id;
	public static volatile SingularAttribute<TarifPrestaStructure, Long> id;
	public static volatile SingularAttribute<TarifPrestaStructure, Instant> date_creation;

}

