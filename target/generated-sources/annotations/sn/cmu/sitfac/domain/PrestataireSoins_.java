package sn.cmu.sitfac.domain;

import java.time.Instant;
import java.time.LocalDate;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;
import sn.cmu.sitfac.domain.enumeration.EtatPrestataireSoins;
import sn.cmu.sitfac.domain.enumeration.Sexe;
import sn.cmu.sitfac.domain.enumeration.TypePiece;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(PrestataireSoins.class)
public abstract class PrestataireSoins_ {

	public static volatile SingularAttribute<PrestataireSoins, Instant> dateCreation;
	public static volatile SingularAttribute<PrestataireSoins, LocalDate> dateNaissance;
	public static volatile SingularAttribute<PrestataireSoins, String> specialite;
	public static volatile SingularAttribute<PrestataireSoins, TypePiece> typePiece;
	public static volatile SingularAttribute<PrestataireSoins, Long> structureId;
	public static volatile SingularAttribute<PrestataireSoins, Sexe> sexe;
	public static volatile SingularAttribute<PrestataireSoins, String> telephone;
	public static volatile SingularAttribute<PrestataireSoins, String> nom;
	public static volatile SingularAttribute<PrestataireSoins, EtatPrestataireSoins> etat;
	public static volatile SingularAttribute<PrestataireSoins, Instant> dateLastUpdate;
	public static volatile SingularAttribute<PrestataireSoins, Long> specialiteId;
	public static volatile SingularAttribute<PrestataireSoins, Long> idLastUserUpdate;
	public static volatile SingularAttribute<PrestataireSoins, String> piece;
	public static volatile SingularAttribute<PrestataireSoins, String> adresse;
	public static volatile SingularAttribute<PrestataireSoins, Long> idUserInsert;
	public static volatile SingularAttribute<PrestataireSoins, Long> id;
	public static volatile SingularAttribute<PrestataireSoins, String> prenom;
	public static volatile SingularAttribute<PrestataireSoins, String> email;

}

