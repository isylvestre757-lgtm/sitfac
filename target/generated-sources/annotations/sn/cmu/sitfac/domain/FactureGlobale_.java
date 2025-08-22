package sn.cmu.sitfac.domain;

import java.time.Instant;
import java.time.LocalDate;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;
import sn.cmu.sitfac.domain.enumeration.EtatFactureGlobale;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(FactureGlobale.class)
public abstract class FactureGlobale_ {

	public static volatile SingularAttribute<FactureGlobale, Instant> updateDate;
	public static volatile SingularAttribute<FactureGlobale, String> code;
	public static volatile SingularAttribute<FactureGlobale, String> numero;
	public static volatile SingularAttribute<FactureGlobale, Long> idUserInterventionDistrict;
	public static volatile SingularAttribute<FactureGlobale, Instant> insertDate;
	public static volatile SingularAttribute<FactureGlobale, String> description;
	public static volatile SingularAttribute<FactureGlobale, Double> montant;
	public static volatile SingularAttribute<FactureGlobale, Long> departementId;
	public static volatile SingularAttribute<FactureGlobale, Instant> dateInterventionDistrict;
	public static volatile SingularAttribute<FactureGlobale, EtatFactureGlobale> etat;
	public static volatile SingularAttribute<FactureGlobale, Long> typeStructureId;
	public static volatile SingularAttribute<FactureGlobale, Integer> nbrFacturesIndiv;
	public static volatile SingularAttribute<FactureGlobale, Long> insertUserId;
	public static volatile SingularAttribute<FactureGlobale, Instant> dateEmission;
	public static volatile SingularAttribute<FactureGlobale, Long> id;
	public static volatile SingularAttribute<FactureGlobale, Long> prestataireId;
	public static volatile SingularAttribute<FactureGlobale, Long> typeBeneficiaireId;
	public static volatile SingularAttribute<FactureGlobale, Long> communeId;
	public static volatile SingularAttribute<FactureGlobale, String> codeTypeStructure;
	public static volatile SingularAttribute<FactureGlobale, Long> assureurId;
	public static volatile SingularAttribute<FactureGlobale, Instant> dateReception;
	public static volatile SingularAttribute<FactureGlobale, Long> idUserEnvoiDistrict;
	public static volatile SingularAttribute<FactureGlobale, Long> updateUserId;
	public static volatile SingularAttribute<FactureGlobale, Boolean> estGratuit;
	public static volatile SingularAttribute<FactureGlobale, Long> version;
	public static volatile SingularAttribute<FactureGlobale, Integer> nbrPatient;
	public static volatile SingularAttribute<FactureGlobale, LocalDate> dateDebut;
	public static volatile SingularAttribute<FactureGlobale, Double> tiersPayant;
	public static volatile SingularAttribute<FactureGlobale, Long> regionId;
	public static volatile SingularAttribute<FactureGlobale, Double> ticketModerateur;
	public static volatile SingularAttribute<FactureGlobale, LocalDate> dateFin;
	public static volatile SingularAttribute<FactureGlobale, String> codeDistrict;
	public static volatile SingularAttribute<FactureGlobale, Instant> dateEnvoiDistrict;

}

