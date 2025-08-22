package sn.cmu.sitfac.domain;

import java.time.LocalDate;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(EnrolUser.class)
public abstract class EnrolUser_ {

	public static volatile SingularAttribute<EnrolUser, String> numeroLecteurCarte;
	public static volatile SingularAttribute<EnrolUser, String> dataObject;
	public static volatile SingularAttribute<EnrolUser, String> modeIdentification;
	public static volatile SingularAttribute<EnrolUser, LocalDate> dateNaissance;
	public static volatile SingularAttribute<EnrolUser, String> typePiece;
	public static volatile SingularAttribute<EnrolUser, Long> structureId;
	public static volatile SingularAttribute<EnrolUser, String> numeroPiece;
	public static volatile SingularAttribute<EnrolUser, String> numeroEnrolement;
	public static volatile SingularAttribute<EnrolUser, String> login;
	public static volatile SingularAttribute<EnrolUser, String> etat;
	public static volatile SingularAttribute<EnrolUser, String> nom;
	public static volatile SingularAttribute<EnrolUser, Long> userEnrolementId;
	public static volatile SingularAttribute<EnrolUser, String> numeroLecteurEmpreinte;
	public static volatile SingularAttribute<EnrolUser, LocalDate> dateExpiration;
	public static volatile SingularAttribute<EnrolUser, LocalDate> dateEnrolement;
	public static volatile SingularAttribute<EnrolUser, LocalDate> dateDelivrance;
	public static volatile SingularAttribute<EnrolUser, String> adresse;
	public static volatile SingularAttribute<EnrolUser, String> genre;
	public static volatile SingularAttribute<EnrolUser, Long> id;
	public static volatile SingularAttribute<EnrolUser, String> modeLecture;
	public static volatile SingularAttribute<EnrolUser, String> prenom;

}

