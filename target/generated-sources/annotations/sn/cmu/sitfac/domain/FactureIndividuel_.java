package sn.cmu.sitfac.domain;

import java.time.Instant;
import java.time.LocalDate;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;
import sn.cmu.sitfac.domain.enumeration.EtatFactureIndiv;
import sn.cmu.sitfac.domain.enumeration.NatureFacture;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(FactureIndividuel.class)
public abstract class FactureIndividuel_ {

	public static volatile SingularAttribute<FactureIndividuel, String> dataObject;
	public static volatile SingularAttribute<FactureIndividuel, Instant> updateDate;
	public static volatile SingularAttribute<FactureIndividuel, String> serviceTraitant;
	public static volatile SingularAttribute<FactureIndividuel, String> numero;
	public static volatile SingularAttribute<FactureIndividuel, String> numeroOrdrePatient;
	public static volatile SingularAttribute<FactureIndividuel, String> accompagnantNom;
	public static volatile SingularAttribute<FactureIndividuel, String> typePiece;
	public static volatile SingularAttribute<FactureIndividuel, Long> catTypeBeneficiaireId;
	public static volatile SingularAttribute<FactureIndividuel, Instant> insertDate;
	public static volatile SingularAttribute<FactureIndividuel, Double> montant;
	public static volatile SingularAttribute<FactureIndividuel, EtatFactureIndiv> etat;
	public static volatile SingularAttribute<FactureIndividuel, LocalDate> datePrestation;
	public static volatile SingularAttribute<FactureIndividuel, String> accompagnantRelation;
	public static volatile SingularAttribute<FactureIndividuel, Long> idTypeStructure;
	public static volatile SingularAttribute<FactureIndividuel, String> provenance;
	public static volatile SingularAttribute<FactureIndividuel, Long> insertUserId;
	public static volatile SingularAttribute<FactureIndividuel, NatureFacture> natureFacture;
	public static volatile SingularAttribute<FactureIndividuel, Instant> dateEmission;
	public static volatile SingularAttribute<FactureIndividuel, Long> idRegion;
	public static volatile SingularAttribute<FactureIndividuel, String> nimeroPiece;
	public static volatile SingularAttribute<FactureIndividuel, String> accompagnantPrenom;
	public static volatile SingularAttribute<FactureIndividuel, Long> id;
	public static volatile SingularAttribute<FactureIndividuel, Long> prestataireId;
	public static volatile SingularAttribute<FactureIndividuel, Long> serviceId;
	public static volatile SingularAttribute<FactureIndividuel, Long> typeBeneficiaireId;
	public static volatile SingularAttribute<FactureIndividuel, Boolean> isCorrected;
	public static volatile SingularAttribute<FactureIndividuel, String> medecinTraitant;
	public static volatile SingularAttribute<FactureIndividuel, Long> assureurId;
	public static volatile SingularAttribute<FactureIndividuel, Instant> dateReception;
	public static volatile SingularAttribute<FactureIndividuel, PrestataireSoins> prestataireSoins;
	public static volatile SingularAttribute<FactureIndividuel, Long> pointPrestationId;
	public static volatile SingularAttribute<FactureIndividuel, Long> updateUserId;
	public static volatile SingularAttribute<FactureIndividuel, String> modeIdentification;
	public static volatile SingularAttribute<FactureIndividuel, Long> personnePhysiqueId;
	public static volatile SingularAttribute<FactureIndividuel, Services> services;
	public static volatile SingularAttribute<FactureIndividuel, Boolean> estGratuit;
	public static volatile SingularAttribute<FactureIndividuel, Long> version;
	public static volatile SingularAttribute<FactureIndividuel, String> accompagnantTel;
	public static volatile SingularAttribute<FactureIndividuel, String> accompagnantCni;
	public static volatile SingularAttribute<FactureIndividuel, Double> tiersPayant;
	public static volatile SingularAttribute<FactureIndividuel, Double> ticketModerateur;
	public static volatile SingularAttribute<FactureIndividuel, Boolean> isAccepted;
	public static volatile SingularAttribute<FactureIndividuel, Long> pointFacturationId;

}

