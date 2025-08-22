package sn.cmu.sitfac.domain;

import java.time.LocalDate;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(FactureIndividuelRejet.class)
public abstract class FactureIndividuelRejet_ {

	public static volatile SingularAttribute<FactureIndividuelRejet, LocalDate> dateRejet;
	public static volatile SingularAttribute<FactureIndividuelRejet, MotifRejetFacture> motifRejetFacture;
	public static volatile SingularAttribute<FactureIndividuelRejet, FactureIndividuel> factureIndividuel;
	public static volatile SingularAttribute<FactureIndividuelRejet, Long> id;
	public static volatile SingularAttribute<FactureIndividuelRejet, String> commentaire;

}

