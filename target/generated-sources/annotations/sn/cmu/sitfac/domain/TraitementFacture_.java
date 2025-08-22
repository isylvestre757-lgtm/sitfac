package sn.cmu.sitfac.domain;

import java.time.Instant;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(TraitementFacture.class)
public abstract class TraitementFacture_ {

	public static volatile SingularAttribute<TraitementFacture, String> etatTraitement;
	public static volatile SingularAttribute<TraitementFacture, Long> assureId;
	public static volatile SingularAttribute<TraitementFacture, String> serviceTraitant;
	public static volatile SingularAttribute<TraitementFacture, FactureIndividuel> factureIndividuel;
	public static volatile SingularAttribute<TraitementFacture, Instant> dateTraitement;
	public static volatile SingularAttribute<TraitementFacture, Double> montant;
	public static volatile SingularAttribute<TraitementFacture, Long> userId;
	public static volatile SingularAttribute<TraitementFacture, FactureGlobale> factureGlobale;
	public static volatile SingularAttribute<TraitementFacture, Double> tiersPayant;
	public static volatile SingularAttribute<TraitementFacture, Double> ticketModerateur;
	public static volatile SingularAttribute<TraitementFacture, Long> id;
	public static volatile SingularAttribute<TraitementFacture, String> motif;
	public static volatile SingularAttribute<TraitementFacture, Long> prestataireId;
	public static volatile SingularAttribute<TraitementFacture, String> commentaire;
	public static volatile SingularAttribute<TraitementFacture, String> ina;
	public static volatile SingularAttribute<TraitementFacture, Long> assureurId;

}

