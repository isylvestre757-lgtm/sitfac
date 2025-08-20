package sn.cmu.sitfac.repository;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import clojure.lang.IFn;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.lang.Nullable;
import org.springframework.stereotype.Repository;

import sn.cmu.sitfac.domain.FactureGlobale;
import sn.cmu.sitfac.domain.enumeration.EtatFactureGlobale;
import sn.cmu.sitfac.service.dto.FactureGlobaleDTO;
import sn.cmu.sitfac.service.dto.InfosFactureIndividuelleFiltreDto;
import sn.cmu.sitfac.service.dto.RapportRegionalDTO;
import sn.cmu.sitfac.service.dto.RapportTypeBeneficiaireDTO;



/**
 * Spring Data  repository for the FactureGlobale entity.
 */
@SuppressWarnings("unused")
@Repository
public interface FactureGlobaleRepository extends JpaRepository<FactureGlobale, Long> ,JpaSpecificationExecutor<FactureGlobale>{

    @Query(value = "SELECT fg FROM FactureGlobale fg WHERE fg.assureurId=:assureurId AND (fg.etat='RECEPTIONNE' OR fg.etat='ACCEPTE') ")
    Page<FactureGlobale> findFacturesEnCoursByAssureur(Pageable pageable, @Param("assureurId") Long assureurId);

    @Query(value = "SELECT fg FROM FactureGlobale fg WHERE fg.assureurId=:assureurId AND fg.etat=:etat")
    Page<FactureGlobale> findAllFacturesByAssureur(Pageable pageable, @Param("assureurId") Long assureurId,@Param("etat") EtatFactureGlobale etat);

    @Query(value = "SELECT SUM(fg.montant) FROM FactureGlobale fg WHERE fg.assureurId=:assureurId")
    Double findMontantTotalFGByAssureur( @Param("assureurId") Long assureurId);

    

    @Query(value = "SELECT fg FROM FactureGlobale fg WHERE fg.prestataireId=:prestataireId AND (fg.dateEmission BETWEEN :dateDebut AND :dateFin) ORDER BY fg.dateEmission DESC")
    Page<FactureGlobale> findAllFacturesBySearch(Pageable pageable, @Param("prestataireId") Long prestataireId,@Param("dateDebut") Instant dateDebut, @Param("dateFin") Instant dateFin);

    @Query(value = "SELECT fg FROM FactureGlobale fg WHERE fg.prestataireId=:prestataireId AND  fg.numero=:numero  ")
    Optional<FactureGlobale> searchFactureGlobal(@Param("prestataireId") Long prestataireId, @Param("numero") String numero);

    @Query(value = "SELECT fg FROM FactureGlobale fg WHERE fg.numero=:numero AND fg.etat=:etat AND fg.assureurId=:assureurId"  )
    Optional<FactureGlobale> findByNumero(@Param("numero") String numero,@Param("etat") EtatFactureGlobale etat, @Param("assureurId") Long assureurId);

    
    @Query(value = "SELECT COUNT(DISTINCT fg.dateEmission) From FactureGlobale fg WHERE fg.codeDistrict=?1 and (?2 is null or fg.dateEmission >= ?2) and (?3 is null or fg.dateEmission <= ?3) and (?4 is null or fg.assureurId = ?4) and (?5 is null or fg.typeBeneficiaireId = ?5) and fg.estGratuit=true and fg.etat <>'SAISI'")
    Long findNbreJour(String codeDistrict, Instant dateDebutMois, Instant dateFinMois, Long assureurId,
                    Long typeBeneficiaireId);

   /*  @Query(value = "SELECT COUNT(DISTINCT fg.dateEmission) From FactureGlobale fg WHERE fg.regionId=?1  AND fg.dateEmission LIKE CONCAT('%', ?2, '%') and (?3='' or fg.departementId = ?3) and (?4 is NULL or ?4 ='' or fg.typeBeneficiaireId = ?4) and (( (?5 is NULL or ?5='' or fg.dateEmission >= ?5) and (?6 is NULL or ?6='' or fg.dateEmission <= ?6)) or ( (?7 is NULL or ?7='' or fg.dateEmission >= ?7) and (?8 is NULL or ?8='' or fg.dateEmission <= ?8) ) ) and (?9 is NULL or ?9='' or fg.codeDistrict =?9)  and fg.estGratuit=true")
    Long findNbreJourByRegion(Long regionId, int anneeEncours, Long departementId,Long typeBeneficiaireId, Instant dateDebut,Instant dateFin,Instant dateFinMoisInstant,Instant dateDebuMoisInstant,String codeDistrict);
    */ 
  
       @Query(value = " SELECT COUNT(DISTINCT  fg.dateEmission) FROM FactureGlobale fg WHERE fg.regionId=?1 AND fg.dateEmission LIKE CONCAT('%', ?2, '%') AND (?3 IS NULL OR fg.departementId = ?3) AND (?4 IS NULL OR fg.typeBeneficiaireId = ?4)  AND  (((?5 IS NULL OR fg.dateEmission >= ?5) AND (?6 IS NULL OR fg.dateEmission <= ?6)) OR ((?7 IS NULL OR fg.dateEmission >= ?7) AND (?8 IS NULL OR fg.dateEmission <= ?8))) AND (?9 IS NULL OR ?9='' OR fg.codeDistrict LIKE CONCAT('%', ?9, '%'))  AND fg.estGratuit = 1 and fg.etat <>'SAISI'")
Long findNbreJourByRegion(Long regionId, int anneeEncours, Long departementId, Long typeBeneficiaireId,
                          Instant dateDebut, Instant dateFin, Instant dateDebutMoisInstant, Instant dateFinMoisInstant,
                          String codeDistrict);

    @Query(value = " SELECT COUNT(DISTINCT  fg.dateEmission) FROM FactureGlobale fg WHERE fg.dateEmission LIKE CONCAT('%', ?1, '%') AND (?2 IS NULL OR fg.regionId = ?2) AND (?3 IS NULL OR fg.departementId = ?3) AND (?4 IS NULL OR fg.typeBeneficiaireId = ?4)  AND  (((?5 IS NULL OR fg.dateEmission >= ?5) AND (?6 IS NULL OR fg.dateEmission <= ?6)) OR ((?7 IS NULL OR fg.dateEmission >= ?7) AND (?8 IS NULL OR fg.dateEmission <= ?8))) AND (?9 IS NULL OR ?9='' OR fg.codeDistrict LIKE CONCAT('%', ?9, '%'))  AND fg.estGratuit = 1 and fg.etat <>'SAISI'")
     Long findNbreJourByCentral( int anneeEncours,Long regionId, Long departementId, Long typeBeneficiaireId,
                                                    Instant dateDebut, Instant dateFin, Instant dateDebutMoisInstant, Instant dateFinMoisInstant,
                                                    String codeDistrict);
     
        // @Query(value = "SELECT COUNT(DISTINCT fg.dateEmission) From FactureGlobale fg WHERE fg.dateEmission LIKE CONCAT('%', ?1, '%') and (?2 is null or fg.assureurId = ?2) and (?3 is null or fg.typeBeneficiaireId = ?3) and fg.estGratuit=true")
        // Long findNbreJourByCentral( int anneeEncours, Long assureurId, Long typeBeneficiaireId);
                    

    @Query(value = "SELECT fg FROM FactureGlobale fg WHERE fg.assureurId=:assureurId AND fg.etat IN ('REGLE','ACCEPTE','REJETE', 'SAISIE') ORDER BY fg.dateEmission DESC")
    Page<FactureGlobale> findAllFacturesByAssureurTraied(Pageable pageable, @Param("assureurId") Long assureurId);

    @Query(value = "SELECT fg FROM FactureGlobale fg WHERE fg.assureurId=:assureurId AND fg.etat IN ('RECEPTIONNE') ORDER BY fg.dateEmission DESC")
    Page<FactureGlobale> findAllFacturesByAssureurNonTraied(Pageable pageable, @Param("assureurId") Long assureurId);

    @Query(value = "SELECT fg FROM FactureGlobale fg WHERE fg.regionId=:regionId AND fg.etat IN ('REGLE','ACCEPTE','REJETE', 'SAISIE') ORDER BY fg.dateEmission DESC")
    Page<FactureGlobale> findAllFacturesByAssureurTraiteByRegionId(Pageable pageable, @Param("regionId") Long regionId);

    @Query(value = "SELECT fg FROM FactureGlobale fg WHERE fg.etat IN ('REGLE','ACCEPTE','REJETE', 'SAISIE') and fg.estGratuit = true ORDER BY fg.dateEmission DESC")
    Page<FactureGlobale> findAllFacturesByAssureurTraiteNC(Pageable pageable);

    @Query(value = "SELECT fg FROM FactureGlobale fg WHERE fg.prestataireId=:prestataireId ORDER BY fg.dateEmission DESC")
    Page<FactureGlobale> findAllFacturesByPrestataire(Pageable pageable, @Param("prestataireId") Long prestataireId);
    

        @Query(value = "SELECT fg From FactureGlobale fg WHERE fg.codeDistrict=?1 and (?2 is null or fg.dateEmission >= ?2) and (?3 is null or fg.dateEmission <= ?3) and (?4 is null or fg.assureurId = ?4) and (?5 is null or fg.typeBeneficiaireId = ?5) and fg.etat <> 'ANNULE' and fg.etat <>'SAISI' ORDER BY fg.dateEmission DESC")
        List<FactureGlobale> findAllFacturesByCodeDistricFiltre(String codeDistrict,
        Instant dateDebutMois, Instant dateFinMois, Long assureurId, Long typeBeneficiaireId);

       // @Query(value = "SELECT fg From FactureGlobale fg WHERE fg.regionId=?1 AND fg.dateEmission LIKE CONCAT('%', ?2, '%') AND (?3 is NULL or fg.departementId = ?3) AND (?4 is NULL  OR fg.typeBeneficiaireId = ?4) AND (((?5 IS NULL OR fg.dateEmission >= ?5) AND (?6 IS NULL OR fg.dateEmission <= ?6)) OR ((?7 IS NULL OR fg.dateEmission >= ?7) AND (?8 IS NULL OR fg.dateEmission <= ?8))) AND (?9 is NULL OR fg.codeDistrict =?9) AND fg.estGratuit=true AND fg.etat <> 'ANNULE' ORDER BY fg.dateEmission DESC")
       @Query(value = "SELECT fg From FactureGlobale fg WHERE fg.regionId=?1 AND fg.dateEmission LIKE CONCAT('%', ?2, '%') AND (?3 is NULL or fg.departementId = ?3) AND (?4 is NULL  OR fg.typeBeneficiaireId = ?4) AND (((?5 IS NULL OR fg.dateEmission >= ?5) AND (?6 IS NULL OR fg.dateEmission <= ?6)) OR ((?7 IS NULL OR fg.dateEmission >= ?7) AND (?8 IS NULL OR fg.dateEmission <= ?8))) AND (?9 IS NULL OR ?9='' OR fg.codeDistrict LIKE CONCAT('%', ?9, '%')) AND fg.estGratuit=true AND fg.etat <> 'ANNULE' and fg.etat <>'SAISI' ORDER BY fg.dateEmission DESC")
       
       List<FactureGlobale> findAllFacturesByRegionFiltre(Long regionId,int anneeEncours, Long departementId, Long typeBeneficiaireId,Instant dateDebut,Instant dateFin,Instant dateDebutMois,Instant dateFinMois,String codeDistrict);
   

        //@Query(value = "SELECT fg From FactureGlobale fg WHERE fg.dateEmission LIKE CONCAT('%', ?1, '%')  and (?2 is null or fg.assureurId = ?2) and (?3 is null or fg.typeBeneficiaireId = ?3) and fg.estGratuit=true and fg.etat <> 'ANNULE' ORDER BY fg.dateEmission DESC")
       // List<FactureGlobale> findAllFacturesByCentralFiltre(int anneeEncours, Long assureurId, Long typeBeneficiaireId);

       @Query(value = "SELECT fg From FactureGlobale fg WHERE fg.dateEmission LIKE CONCAT('%', ?1, '%') AND (?2 is NULL or fg.regionId = ?2) AND (?3 is NULL or fg.departementId = ?3)  AND (?4 is NULL  OR fg.typeBeneficiaireId = ?4) AND (((?5 IS NULL OR fg.dateEmission >= ?5) AND (?6 IS NULL OR fg.dateEmission <= ?6)) OR ((?7 IS NULL OR fg.dateEmission >= ?7) AND (?8 IS NULL OR fg.dateEmission <= ?8))) AND (?9 IS NULL OR ?9='' OR fg.codeDistrict LIKE CONCAT('%', ?9, '%')) AND fg.estGratuit=true AND fg.etat <> 'ANNULE' and fg.etat <>'SAISI' ORDER BY fg.dateEmission DESC")
       
       List<FactureGlobale> findAllFacturesByCentralFiltre(int anneeEncours,Long regionId, Long departementId, Long typeBeneficiaireId,Instant dateDebut,Instant dateFin,Instant dateDebutMois,Instant dateFinMois,String codeDistrict);
   
        

    @Query(value = "SELECT SUM(fg.montant) ,SUM(fg.tiersPayant),SUM(fg.ticketModerateur) FROM  DetailFactureGlobal dfg INNER JOIN dfg.factureIndividuel fg  ON fg.id= dfg.factureIndividuel.id WHERE fg.prestataireId=:prestataireId AND fg.assureurId=:assureurId AND dfg.factureGlobale.id=:factureGlobaleId")
    Object montantsFactureGlobale(@Param("assureurId") Long assureurId ,@Param("prestataireId") Long prestataireId,@Param("factureGlobaleId") Long factureGlobaleId);

    @Query(value = "SELECT fg FROM FactureGlobale fg WHERE fg.prestataireId=:prestataireId")
    List<FactureGlobale> findListAllFacturesByPrestataire( @Param("prestataireId") Long prestataireId);


    @Query(value = "SELECT fg FROM FactureGlobale fg WHERE fg.numero like %?1%" )
    Optional<FactureGlobale> findByNumero(@Param("numero") String numero);


    @Query(value = "SELECT fg FROM FactureGlobale fg WHERE fg.numero=:numero AND fg.assureurId=:assureurId" )
    Optional<FactureGlobale> findFgByNumeroByStructure(@Param("numero") String numero, @Param("assureurId") Long assureurId);


    @Query(value = "SELECT fg FROM FactureGlobale fg WHERE fg.numero=:numero AND fg.assureurId=:assureurId AND fg.id<>:idFg ")
    Optional<FactureGlobale> findFgByNumeroByStructureByIdFg(@Param("numero") String numero, @Param("assureurId") Long assureurId, @Param("idFg") Long idFg);

    @Query(value="SELECT new sn.cmu.sitfac.service.dto.RapportRegionalDTO(prestataireId) FROM FactureGlobale fg WHERE fg.assureurId=:assureurId AND fg.etat IN ('SAISIE','ENVOYE','RECEPTIONNE','TRAITE','ACCEPTE','REGLE') GROUP BY fg.prestataireId")
    List<RapportRegionalDTO> getRapportPrestataire(@Param("assureurId") Long assureurId);


    @Query(value="SELECT new sn.cmu.sitfac.service.dto.RapportRegionalDTO(prestataireId,typeBeneficiaireId) FROM FactureGlobale fg WHERE fg.assureurId=:assureurId AND fg.etat IN ('SAISIE','ENVOYE','RECEPTIONNE','TRAITE','ACCEPTE','REGLE') AND fg.prestataireId=:prestataireId GROUP BY fg.prestataireId , fg.typeBeneficiaireId ")
    List<RapportRegionalDTO> getRapportDetailByPrestataire(@Param("assureurId") Long assureurId,@Param("prestataireId") Long prestataireId);

    @Query(value="SELECT new sn.cmu.sitfac.service.dto.RapportTypeBeneficiaireDTO(prestataireId,COUNT(*),SUM(montant)) FROM FactureGlobale fg WHERE fg.assureurId=:assureurId AND fg.prestataireId=:prestataireId AND fg.typeBeneficiaireId=:typeBeneficiaireId AND fg.etat IN ('SAISIE','ENVOYE','RECEPTIONNE','TRAITE','ACCEPTE','REGLE') ")
    RapportTypeBeneficiaireDTO getRapportByTypeBeneficiaire(@Param("assureurId") Long assureurId,@Param("prestataireId") Long prestataireId, @Param("typeBeneficiaireId") Long typeBeneficiaireId);

    Page<FactureGlobale> findAll(@Param("spec") @Nullable Specification<FactureGlobale> spec, Pageable pageable);

    @Query(value = "SELECT fg FROM FactureGlobale fg WHERE  fg.assureurId=:assureurId AND fg.prestataireId=:prestataireId AND (fg.dateEmission BETWEEN :dateDebut AND :dateFin) AND fg.montant >= :montantSuperieur AND fg.etat=:etat ")
    Page<FactureGlobale> findFactureGlobalesByParameters(Pageable pageable,@Param("assureurId") Long assureurId, @Param("prestataireId") Long prestataireId, @Param("dateDebut") Instant dateDebut, @Param("dateFin") Instant dateFin, @Param("montantSuperieur") Double montantSuperieur, @Param("etat") EtatFactureGlobale etat);

    // @Query (value = "SELECT SUM(fg.montant) FROM FactureGlobale fg WHERE fg.assureurId=?1")
    // double findMontantTotalFacturesAssureur(Long assureurId);


     /////////////////////////////////// fact avec pagination by nd///////////////////////////////////////
     @Query("SELECT fact FROM FactureGlobale fact WHERE fact.etat='ENVOYE' AND fact.assureurId =:assureurId  ORDER BY fact.dateEmission DESC")
     public Page<FactureGlobale> getAllFactureGlobaleEnvoyes(@Param("pageable") Pageable pageable,@Param("assureurId") Long assureurId);

    @Query("SELECT fact FROM FactureGlobale fact WHERE fact.etat='ENVOYEAUSR' and fact.estGratuit = true  ORDER BY fact.dateEmission DESC")
    public Page<FactureGlobale> getAllFactureGlobaleEnvoyesNC(@Param("pageable") Pageable pageable);

    @Query("SELECT fact FROM FactureGlobale fact WHERE (fact.etat='ENVOYEAUSR' or fact.etat='ENVOYE'  ) AND fact.regionId =:regionId  ORDER BY fact.dateEmission DESC")
    public Page<FactureGlobale> getAllFactureGlobaleByRegionId(@Param("pageable") Pageable pageable,@Param("regionId") Long regionId);


    @Query("SELECT count(*) FROM FactureGlobale fact WHERE (fact.etat='ENVOYEAUSR' or fact.etat='ENVOYE') AND fact.regionId =:regionId and fact.insertDate like concat('%',:year,'%') ")
    public Long countAllFactureGlobaleByRegionId(@Param("regionId") Long regionId,@Param("year") int year);


    @Query("SELECT count(*) FROM FactureGlobale fact WHERE (fact.etat='RECEPTIONNE' ) AND fact.regionId =:regionId and fact.insertDate like concat('%',:year,'%') ")
    public Long countAllFactureGlobaleEnTraitementByRegionId(@Param("regionId") Long regionId ,@Param("year") int year );

    @Query(value = "SELECT count(*) FROM FactureGlobale fg WHERE fg.regionId=:regionId AND fg.etat IN ('REGLE') and fg.insertDate like concat('%',:year,'%')")
    Long contAllFacturesByAssureurTraiteByRegionId(@Param("regionId") Long regionId, @Param("year") int year);

    /*@Query("SELECT sum(fact.montant) FROM FactureGlobale fact WHERE fact.etat='ENVOYE' AND fact.regionId =:regionId ")
    public Double getMontantAllFactureGlobaleByRegionId(@Param("pageable") Pageable pageable,@Param("regionId") Long regionId);
*/
    @Query("SELECT fact FROM FactureGlobale fact WHERE fact.etat='RECEPTIONNE' AND fact.assureurId =:assureurId  ORDER BY fact.dateEmission DESC")
     public Page<FactureGlobale> getAllFactureGlobaleReceptionnes(@Param("pageable") Pageable pageable,@Param("assureurId") Long assureurId);

    @Query("SELECT fact FROM FactureGlobale fact WHERE (fact.etat='RECEPTIONNE' or  fact.etat='SAISIE') and (fact.estGratuit = true)  ORDER BY fact.dateEmission DESC")
    public Page<FactureGlobale> getAllFactureGlobaleReceptionnesNiveauCentral(@Param("pageable") Pageable pageable);


    @Query("SELECT fact FROM FactureGlobale fact WHERE fact.etat='RECEPTIONNE' AND fact.regionId =:regionId  ORDER BY fact.dateEmission DESC")
    public Page<FactureGlobale> getAllFactureGlobaleReceptionnesByRegionId(@Param("pageable") Pageable pageable,@Param("regionId") Long regionId);

   /*   @Query("SELECT fact FROM FactureGlobale fact WHERE (fact.etat='TRAITE' OR fact.etat='ACCEPTE' OR fact.etat='REGLE' OR fact.etat='REJETE') AND fact.assureurId =:assureurId ")
     public Page<FactureGlobale> getAllFactureGlobaleTraites(@Param("pageable") Pageable pageable,@Param("assureurId") Long assureurId);
  */

 //////////////////////////////////////////////// fin ///////////////////////////


    @Query (value = "SELECT COALESCE(SUM(fg.montant),0) FROM FactureGlobale fg WHERE fg.assureurId=?1 AND fg.etat IN ('ACCEPTE')")
    double findMontantTotalFacturesAssureurAregle(Long assureurId);

    @Query (value = "SELECT COUNT(fg) FROM FactureGlobale fg WHERE fg.assureurId=?1")
    Long findTotalFactureGlobalAssureur(Long assureurId);


    @Query(value = "SELECT fg FROM FactureGlobale fg WHERE fg.prestataireId=:prestataireId AND (:dateDebut is null or :dateFin is null or fg.dateEmission BETWEEN :dateDebut AND :dateFin) and (:numero = '' or fg.numero=:numero) ORDER BY fg.dateEmission DESC")
    List<FactureGlobale> findAllFactureGlobalesByCriteres(@Param("prestataireId") Long prestataireId,@Param("dateDebut") Instant dateDebut, @Param("dateFin") Instant dateFin, @Param("numero") String numero);


    @Query(value = "SELECT fg FROM FactureGlobale fg WHERE fg.codeDistrict = ?1 AND (?2 is null or fg.prestataireId = ?2) AND (?3 = '' or fg.numero=?3) AND (?4 is null or ?5 is null or fg.dateEmission BETWEEN ?4 AND ?5)   ORDER BY fg.dateEmission DESC")
    Page<FactureGlobale> findAllFacturesByDistrict(String codeDistrict, Long idPrestataire,  String numero,  Instant dateDebutFG, Instant dateFinFG, Pageable pageable);



    /*@Query(value = "SELECT fg FROM FactureGlobale fg WHERE  (?1 is null or fg.prestataireId = ?1) AND (?2 is null or ?3 is null or fg.dateEmission BETWEEN ?2 AND ?3)   ORDER BY fg.dateEmission DESC")
    Page<FactureGlobale> findAllFacturesByDistrict( Long idPrestataire,  Instant dateDebutFG, Instant dateFinFG, Pageable pageable);
*/

    @Query(value = "SELECT fg FROM FactureGlobale fg ")
    List<FactureGlobale> findListAllFacturesForUpdate();


    @Query(value = "SELECT count(*) FROM FactureGlobale fg WHERE fg.etat IN ('ENVOYEAUSR') AND fg.assureurId = ?1 AND fg.insertDate  LIKE CONCAT('%', ?2, '%')")
    Long countFGEnvoye( Long assureurId, int anneeEncours);

    @Query(value = "SELECT count(*) FROM FactureGlobale fg WHERE fg.etat IN ('RECEPTIONNE') AND fg.assureurId = ?1 AND fg.insertDate  LIKE CONCAT('%', ?2, '%')")
    Long countFGEnTraitement( Long assureurId, int anneeEncours);

    @Query(value = "SELECT count(*) FROM FactureGlobale fg WHERE fg.etat IN ('REGLE') AND fg.assureurId = ?1 AND fg.insertDate  LIKE CONCAT('%', ?2, '%')")
    Long countFGRegle( Long assureurId, int anneeEncours);



    @Query("SELECT count(*) FROM FactureGlobale fact WHERE (fact.etat='RECEPTIONNE' ) AND fact.regionId =:regionId and year(fact.insertDate) = :year and month(fact.insertDate) = :mois  ")
    public Long countAllFactureGlobaleEnTraitementByRegionIdFilter(@Param("regionId") Long regionId ,@Param("year") int year, @Param("mois") int mois );

    @Query(value = "SELECT count(*) FROM FactureGlobale fg WHERE fg.regionId=:regionId AND fg.etat IN ('REGLE') and year(fg.insertDate) = :year and month(fg.insertDate) = :mois")
    Long contAllFacturesByAssureurTraiteByRegionIdFilter(@Param("regionId") Long regionId, @Param("year") int year, @Param("mois") int mois);

    @Query("SELECT count(*) FROM FactureGlobale fact WHERE (fact.etat='ENVOYEAUSR' or fact.etat='ENVOYE') AND fact.regionId =:regionId and year(fact.insertDate) = :year and month(fact.insertDate) = :mois ")
    public Long countAllFactureGlobaleEnvoyeByRegionIdFilter(@Param("regionId") Long regionId,@Param("year") int year,@Param("mois") int mois);


}
