package sn.cmu.sitfac.domain;

import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;
import sn.cmu.sitfac.domain.enumeration.EtatFactureIndiv;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(LogTraitementFactIndiv.class)
public abstract class LogTraitementFactIndiv_ {

	public static volatile SingularAttribute<LogTraitementFactIndiv, FactureIndividuel> factureIndividuel;
	public static volatile SingularAttribute<LogTraitementFactIndiv, Long> id;
	public static volatile SingularAttribute<LogTraitementFactIndiv, Long> prestataireId;
	public static volatile SingularAttribute<LogTraitementFactIndiv, String> commentaire;
	public static volatile SingularAttribute<LogTraitementFactIndiv, EtatFactureIndiv> etat;
	public static volatile SingularAttribute<LogTraitementFactIndiv, FactureGlobale> factureGlobale;
	public static volatile SingularAttribute<LogTraitementFactIndiv, Long> assureurId;

}

