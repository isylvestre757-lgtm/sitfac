package sn.cmu.sitfac.domain;

import java.time.Instant;
import java.time.LocalDate;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;
import sn.cmu.sitfac.domain.enumeration.Genre;
import sn.cmu.sitfac.domain.enumeration.TypePiece;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(Client.class)
public abstract class Client_ {

	public static volatile SingularAttribute<Client, String> numero;
	public static volatile SingularAttribute<Client, Long> userIdInsert;
	public static volatile SingularAttribute<Client, Long> userIdUpdate;
	public static volatile SingularAttribute<Client, LocalDate> dateNaissance;
	public static volatile SingularAttribute<Client, TypePiece> typePiece;
	public static volatile SingularAttribute<Client, String> nomMere;
	public static volatile SingularAttribute<Client, String> nom;
	public static volatile SingularAttribute<Client, String> cniPere;
	public static volatile SingularAttribute<Client, TypeClient> typeClient;
	public static volatile SingularAttribute<Client, Instant> dateInsert;
	public static volatile SingularAttribute<Client, Genre> genre;
	public static volatile SingularAttribute<Client, String> prenomMere;
	public static volatile SingularAttribute<Client, Instant> lastDateUpdate;
	public static volatile SingularAttribute<Client, Long> id;
	public static volatile SingularAttribute<Client, Long> prestataireId;
	public static volatile SingularAttribute<Client, Long> typeBeneficiaireId;
	public static volatile SingularAttribute<Client, String> prenom;
	public static volatile SingularAttribute<Client, String> email;
	public static volatile SingularAttribute<Client, String> profession;
	public static volatile SingularAttribute<Client, String> cniMere;
	public static volatile SingularAttribute<Client, String> telephone;
	public static volatile SingularAttribute<Client, Long> personnePhysiqueId;
	public static volatile SingularAttribute<Client, String> piece;
	public static volatile SingularAttribute<Client, String> regionId;
	public static volatile SingularAttribute<Client, String> adresse;
	public static volatile SingularAttribute<Client, String> prenomPere;

}

