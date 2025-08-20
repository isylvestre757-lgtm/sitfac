package sn.cmu.sitfac.repository;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.lang.Nullable;
import org.springframework.stereotype.Repository;

import com.fasterxml.jackson.core.JsonParser;
import com.google.common.base.Optional;

import sn.cmu.sitfac.domain.Client;
import sn.cmu.sitfac.domain.DetailFactureIndivPresta;
import sn.cmu.sitfac.domain.FactureGlobale;
import sn.cmu.sitfac.domain.FactureIndividuel;
import sn.cmu.sitfac.domain.enumeration.EtatFactureIndiv;
import sn.cmu.sitfac.service.dto.*;

/**
 * Spring Data repository for the FactureIndividuel entity.
 */
@SuppressWarnings("unused")
@Repository

public interface FactureIndividuelRepository extends JpaRepository<FactureIndividuel, Long> {

    @Query(value = "SELECT fi FROM FactureIndividuel fi WHERE fi.prestataireId =:prestataireId AND (fi.datePrestation BETWEEN :fromDate AND :toDate)")
    List<FactureIndividuel> getFactureIndividuelsByPrestataireAndPeriode(@Param("prestataireId") Long prestataireId,
            @Param("fromDate") LocalDate fromDate, @Param("toDate") LocalDate toDate);

    @Query("SELECT fact FROM FactureIndividuel fact WHERE fact.pointPrestationId= ?1 and (fact.insertDate >= ?2 and fact.insertDate <= ?3)  and  (?4 is null or fact.personnePhysiqueId IN ?4)  and (?5 is null or fact.accompagnantTel = ?5) and (?6 is null or ?6 IN fact.typePiece) and (?7 is null or fact.nimeroPiece like ?7) and (?8 is null or fact.assureurId = ?8) and (?9 is null or ?9 IN fact.natureFacture) and (?10 is null or ?10 IN fact.etat ) and (?11 is null or fact.serviceTraitant = ?11) ORDER BY fact.insertDate DESC")
    public Page<FactureIndividuel> findByStructureAndMotcles(Long structureId, Instant dateDebut, Instant dateFin,
            List<Long> idsPersonnePhysique, String telAccompagnant, String typePiece, String piece,
            Long assureur,
            String natureFacture, String etat, String serviceTraitant, Pageable pageable);

    @Query("SELECT fact FROM FactureIndividuel fact WHERE fact.numero= ?1 and fact.etat= ?2")
    public List<FactureIndividuel> findByNumero(String numero, EtatFactureIndiv etat);

    /*
     * @Query("SELECT new sn.cmu.sitfac.service.dto.MontantsTotauxFactureIndivDto(SUM(fact.montant), SUM(fact.ticketModerateur), SUM(fact.tiersPayant)) FROM FactureIndividuel fact WHERE fact.pointPrestationId= ?1 and (fact.insertDate >= ?2 and fact.insertDate <= ?3)  and  (?4 is null or fact.personnePhysiqueId IN ?4)  and (?5 is null or fact.accompagnantTel = ?5) and (?6 is null or ?6 IN fact.typePiece) and (?7 is null or fact.nimeroPiece like ?7) and (?8 is null or fact.assureurId = ?8) and (?9 is null or ?9 IN fact.natureFacture) and (?10 is null or fact.etat = ?10) and (?11 is null or fact.serviceTraitant = ?11) "
     * )
     * public MontantsTotauxFactureIndivDto getMntByStructureAndMotcles(Long
     * structureId, LocalDate dateDebut, LocalDate dateFin, List<Long>
     * idsPersonnePhysique, String telAccompagnant, String typePiece, String piece,
     * String assureur, String natureFacture, String etat, String serviceTraitant);
     */
    Page<FactureIndividuel> findAll(@Param("spec") @Nullable Specification<FactureIndividuel> spec,
            Pageable pageable);

    @Query("SELECT new sn.cmu.sitfac.service.dto.MontantsTotauxFactureIndivDto(SUM(fact.montant), SUM(fact.ticketModerateur), SUM(fact.tiersPayant)) FROM FactureIndividuel fact WHERE fact.pointPrestationId= ?1 and (fact.insertDate >= ?2 and fact.insertDate <= ?3)  and  (?4 is null or fact.personnePhysiqueId IN ?4) and (?5 is null or fact.accompagnantTel = ?5) and (?6 is null or ?6 IN fact.typePiece) and (?7 is null or fact.nimeroPiece like ?7) and (?8 is null or fact.assureurId = ?8) and (?9 is null or ?9 IN fact.natureFacture) and (?10 is null or ?10 IN fact.etat) and (?11 is null or fact.serviceTraitant = ?11)")
    public MontantsTotauxFactureIndivDto getMntByStructureAndMotcles(Long structureId, Instant dateDebut,
            Instant dateFin, List<Long> idsPersonnePhysique, String telAccompagnant, String typePiece,
            String piece,
            Long assureur, String natureFacture, String etat, String serviceTraitant);

    @Query(value = "SELECT fi FROM FactureIndividuel fi WHERE fi.prestataireId =:prestataireId AND fi.assureurId =:assureurId AND (fi.datePrestation BETWEEN :fromDate AND :toDate) AND fi.etat=:etat ")
    List<FactureIndividuel> getFactureIndividuelsNotTraited(@Param("prestataireId") Long prestataireId,
            @Param("assureurId") Long assureurId, @Param("fromDate") LocalDate fromDate,
            @Param("toDate") LocalDate toDate, @Param("etat") EtatFactureIndiv etat);

    @Query("SELECT fact FROM FactureIndividuel fact INNER JOIN DetailFactureGlobal dfg ON (fact.id = dfg.factureIndividuel.id) WHERE dfg.factureGlobale.id=:factureGlobaleId ")
    public Page<FactureIndividuel> findAllByFactureGlobale(@Param("pageable") Pageable pageable,
            @Param("factureGlobaleId") Long factureGlobaleId);

    // pour udam///////////////////

    @Query("SELECT fact FROM FactureIndividuel fact INNER JOIN DetailFactureGlobal dfg ON (fact.id = dfg.factureIndividuel.id) WHERE dfg.factureGlobale.id=:factureGlobaleId ")
    public Page<FactureIndividuel> findAllByFactureGlobaleUdam(@Param("pageable") Pageable pageable,
            @Param("factureGlobaleId") Long factureGlobaleId);
    ////////////////

    @Query("SELECT fact FROM FactureIndividuel fact INNER JOIN DetailFactureGlobal dfg ON " +
            "(fact.id = dfg.factureIndividuel.id) WHERE dfg.factureGlobale.id=:factureGlobaleId ")
    public Page<FactureIndividuel> findAllByFactureGlobaleudam(@Param("pageable") Pageable pageable,
            @Param("factureGlobaleId") Long factureGlobaleId);

    /////////////////////////////////// fact générée by
    /////////////////////////////////// nd///////////////////////////////////////
    @Query("SELECT fact FROM FactureIndividuel fact WHERE fact.etat='GENERE' AND fact.assureurId =:assureurId ")
    public Page<FactureIndividuel> getAllFactureIndividuelgeneres(@Param("pageable") Pageable pageable,
            @Param("assureurId") Long assureurId);

    @Query("SELECT fact FROM FactureIndividuel fact WHERE fact.etat='GENERE' AND fact.estGratuit= true")
    public Page<FactureIndividuel> getAllFactureIndividuelgeneresGratuit(@Param("pageable") Pageable pageable);

    // @Query("SELECT fact FROM FactureIndividuel fact INNER JOIN
    // DetailFactureIndivPresta dfp ON dfp.factureIndividuel.id = fi.id WHERE
    // fact.etat='GENERE' AND fact.assureurId =:assureurId ")
    @Query("SELECT fact FROM DetailFactureIndivPresta fact WHERE fact.factureIndividuel.id =:idFactIndiv")
    public Page<DetailFactureIndivPresta> getDetailFactureIndivPrestaByID(@Param("pageable") Pageable pageable,
            @Param("idFactIndiv") Long idFactIndiv);

    /////////////////////////////////// fact générée by
    /////////////////////////////////// nd///////////////////////////////////////
    @Query(value = "SELECT fi.assureurId,SUM(fi.montant) ,SUM(fi.tiersPayant),SUM(fi.ticketModerateur) FROM  DetailFactureGlobal dfg RIGHT JOIN FactureIndividuel fi ON fi.id= dfg.factureIndividuel.id WHERE fi.prestataireId=:prestataireId AND (fi.datePrestation BETWEEN :fromDate AND :toDate) AND dfg.factureIndividuel IS NULL AND fi.etat='GENERE' GROUP BY fi.assureurId")
    List<Object> prepareFactureGlobalesByPrestataire(@Param("prestataireId") Long prestataireId,
            @Param("fromDate") LocalDate fromDate, @Param("toDate") LocalDate toDate);

    @Query(value = "SELECT fi.assureurId,SUM(fi.montant) ,SUM(fi.tiersPayant),SUM(fi.ticketModerateur) FROM  DetailFactureGlobal dfg RIGHT JOIN FactureIndividuel fi ON fi.id= dfg.factureIndividuel.id WHERE fi.etat <> 'ANNULE' AND  fi.prestataireId=:prestataireId AND (fi.datePrestation BETWEEN :fromDate AND :toDate) AND dfg.factureIndividuel IS NULL AND fi.etat='GENERE' GROUP BY fi.assureurId")
    // @Query(value = "SELECT fi.assureurId,SUM(fi.montant)
    // ,SUM(fi.tiersPayant),SUM(fi.ticketModerateur) FROM FactureIndividuel fi WHERE
    // fi.etat <> 'ANNULE' AND fi.prestataireId=:prestataireId AND
    // (fi.datePrestation BETWEEN :fromDate AND :toDate) AND fi.etat='GENERE' GROUP
    // BY fi.assureurId")
    List<Object> prepareValidFactureGlobalesByPrestataire(@Param("prestataireId") Long prestataireId,
            @Param("fromDate") LocalDate fromDate, @Param("toDate") LocalDate toDate);

    @Query(value = "SELECT fi.personnePhysiqueId FROM  DetailFactureGlobal dfg RIGHT JOIN FactureIndividuel fi ON fi.id=dfg.factureIndividuel.id WHERE fi.assureurId=:assureurId AND fi.prestataireId=:prestataireId AND (fi.datePrestation BETWEEN :fromDate AND :toDate) AND dfg.factureIndividuel IS NULL  GROUP BY fi.personnePhysiqueId")
    List<Long> findPatientsByPrestataireAndAssureur(@Param("assureurId") Long assureurId,
            @Param("prestataireId") Long prestataireId, @Param("fromDate") LocalDate fromDate,
            @Param("toDate") LocalDate toDate);

    @Query(value = "SELECT fi.personnePhysiqueId FROM  DetailFactureGlobal dfg RIGHT JOIN FactureIndividuel fi ON fi.id=dfg.factureIndividuel.id WHERE fi.etat <> 'ANNULE' AND fi.assureurId=:assureurId AND fi.prestataireId=:prestataireId AND (fi.datePrestation BETWEEN :fromDate AND :toDate) AND dfg.factureIndividuel IS NULL  GROUP BY fi.personnePhysiqueId")
    List<Long> findValidPatientsByPrestataireAndAssureur(@Param("assureurId") Long assureurId,
            @Param("prestataireId") Long prestataireId, @Param("fromDate") LocalDate fromDate,
            @Param("toDate") LocalDate toDate);

    @Query(value = "SELECT fi.dataObject FROM  DetailFactureGlobal dfg RIGHT JOIN FactureIndividuel fi ON fi.id=dfg.factureIndividuel.id WHERE fi.etat <> 'ANNULE' AND fi.assureurId=:assureurId AND fi.prestataireId=:prestataireId AND (fi.datePrestation BETWEEN :fromDate AND :toDate) AND dfg.factureIndividuel IS NULL  GROUP BY fi.personnePhysiqueId")
    List<JsonParser> findValidPatientsGratuit(@Param("assureurId") Long assureurId,
            @Param("prestataireId") Long prestataireId, @Param("fromDate") LocalDate fromDate,
            @Param("toDate") LocalDate toDate);

    @Query(value = "SELECT fi FROM  DetailFactureGlobal dfg RIGHT JOIN FactureIndividuel fi ON fi.id=dfg.factureIndividuel.id WHERE fi.assureurId=:assureurId AND fi.prestataireId=:prestataireId AND (fi.datePrestation BETWEEN :fromDate AND :toDate) AND dfg.factureIndividuel IS NULL  GROUP BY fi.id")
    List<FactureIndividuel> findFacturesNotTraitedByPrestataireAndAssureur(@Param("assureurId") Long assureurId,
            @Param("prestataireId") Long prestataireId, @Param("fromDate") LocalDate fromDate,
            @Param("toDate") LocalDate toDate);

    @Query(value = "SELECT fi FROM  DetailFactureGlobal dfg RIGHT JOIN FactureIndividuel fi ON fi.id=dfg.factureIndividuel.id WHERE fi.etat <> 'ANNULE' AND fi.assureurId=:assureurId AND fi.prestataireId=:prestataireId AND (fi.datePrestation BETWEEN :fromDate AND :toDate) AND dfg.factureIndividuel IS NULL  GROUP BY fi.id")
    List<FactureIndividuel> findValidFacturesNotTraitedByPrestataireAndAssureur(
            @Param("assureurId") Long assureurId,
            @Param("prestataireId") Long prestataireId, @Param("fromDate") LocalDate fromDate,
            @Param("toDate") LocalDate toDate);

    @Query(value = "SELECT fi FROM  DetailFactureGlobal dfg RIGHT JOIN FactureIndividuel fi ON fi.id=dfg.factureIndividuel.id WHERE fi.etat <> 'ANNULE' AND fi.prestataireId=:prestataireId AND fi.typeBeneficiaireId=:typeBeneficiaireId  AND (fi.datePrestation BETWEEN :fromDate AND :toDate) AND dfg.factureIndividuel IS NULL ")
    List<FactureIndividuel> findValidFacturesNotTraitedByTypeBenef(@Param("typeBeneficiaireId") Long typeBeneficiaireId,
            @Param("prestataireId") Long prestataireId, @Param("fromDate") LocalDate fromDate,
            @Param("toDate") LocalDate toDate);

    /////////////////////// pour udam/////////////////////

    @Query(value = "SELECT fi FROM  DetailFactureGlobal dfg RIGHT JOIN FactureIndividuel fi ON fi.id=dfg.factureIndividuel.id WHERE fi.etat <> 'ANNULE' AND fi.assureurId=:assureurId AND fi.prestataireId=:prestataireId AND (fi.datePrestation BETWEEN :fromDate AND :toDate) AND dfg.factureIndividuel IS NULL  GROUP BY fi.id")
    List<FactureIndividuel> findValidFacturesNotTraitedByPrestataireAndAssureurUdam(
            @Param("assureurId") Long assureurId,
            @Param("prestataireId") Long prestataireId, @Param("fromDate") LocalDate fromDate,
            @Param("toDate") LocalDate toDate);

    @Query(value = "SELECT fi FROM  DetailFactureGlobal dfg RIGHT JOIN FactureIndividuel fi ON fi.id=dfg.factureIndividuel.id WHERE fi.etat <> 'ANNULE' AND fi.typeBeneficiaireId=:typeBeneficiaireId AND fi.prestataireId=:prestataireId AND fi.assureurId=:assureurId AND (fi.datePrestation BETWEEN :fromDate AND :toDate) AND dfg.factureIndividuel IS NULL  GROUP BY fi.id")
    List<FactureIndividuel> findValidFacturesNotTraitedByTypeBeneficiaireUdam(
            @Param("typeBeneficiaireId") Long typeBeneficiaireId,
            @Param("prestataireId") Long prestataireId,
            @Param("assureurId") Long assureurId, @Param("fromDate") LocalDate fromDate,
            @Param("toDate") LocalDate toDate);

    ///////////////////// fin////////////////////

    @Query(value = "SELECT fi.assureurId,fi.typeBeneficiaireId ,SUM(fi.montant) ,SUM(fi.tiersPayant),SUM(fi.ticketModerateur) FROM  DetailFactureGlobal dfg RIGHT JOIN FactureIndividuel fi ON fi.id= dfg.factureIndividuel.id WHERE fi.prestataireId=:prestataireId AND (fi.datePrestation BETWEEN :fromDate AND :toDate) AND dfg.factureIndividuel IS NULL AND fi.etat='GENERE'  GROUP BY fi.assureurId ,fi.typeBeneficiaireId")
    List<Object> prepareFactureGlobalesGroupByTypeBeneficiaire(@Param("prestataireId") Long prestataireId,
            @Param("fromDate") LocalDate fromDate, @Param("toDate") LocalDate toDate);

    @Query(value = "SELECT fi.assureurId,fi.typeBeneficiaireId ,SUM(fi.montant) ,SUM(fi.tiersPayant),SUM(fi.ticketModerateur) FROM  DetailFactureGlobal dfg RIGHT JOIN FactureIndividuel fi ON fi.id= dfg.factureIndividuel.id WHERE fi.etat <> 'ANNULE' AND fi.prestataireId=:prestataireId AND (fi.datePrestation BETWEEN :fromDate AND :toDate) AND dfg.factureIndividuel IS NULL AND fi.etat='GENERE'  GROUP BY fi.typeBeneficiaireId")
    List<Object> prepareValidFactureGlobalesGroupByTypeBeneficiaire(@Param("prestataireId") Long prestataireId,
            @Param("fromDate") LocalDate fromDate, @Param("toDate") LocalDate toDate);

    @Query(value = "SELECT fi.personnePhysiqueId FROM  DetailFactureGlobal dfg RIGHT JOIN FactureIndividuel fi ON fi.id=dfg.factureIndividuel.id WHERE fi.typeBeneficiaireId=:typeBeneficiaireId AND fi.prestataireId=:prestataireId AND fi.assureurId=:assureurId AND (fi.datePrestation BETWEEN :fromDate AND :toDate) AND dfg.factureIndividuel IS NULL  GROUP BY fi.personnePhysiqueId")
    List<Long> findPatientsByTypeBeneficiaire(@Param("typeBeneficiaireId") Long typeBeneficiaireId,
            @Param("prestataireId") Long prestataireId, @Param("assureurId") Long assureurId,
            @Param("fromDate") LocalDate fromDate, @Param("toDate") LocalDate toDate);

    @Query(value = "SELECT fi.personnePhysiqueId FROM  DetailFactureGlobal dfg RIGHT JOIN FactureIndividuel fi ON fi.id=dfg.factureIndividuel.id WHERE fi.etat <> 'ANNULE' and fi.typeBeneficiaireId=:typeBeneficiaireId AND fi.prestataireId=:prestataireId AND fi.assureurId=:assureurId AND (fi.datePrestation BETWEEN :fromDate AND :toDate) AND dfg.factureIndividuel IS NULL  GROUP BY fi.personnePhysiqueId")
    List<Long> findValidPatientsByTypeBeneficiaire(@Param("typeBeneficiaireId") Long typeBeneficiaireId,
            @Param("prestataireId") Long prestataireId, @Param("assureurId") Long assureurId,
            @Param("fromDate") LocalDate fromDate, @Param("toDate") LocalDate toDate);

    @Query(value = "SELECT fi FROM  DetailFactureGlobal dfg RIGHT JOIN FactureIndividuel fi ON fi.id=dfg.factureIndividuel.id WHERE fi.typeBeneficiaireId=:typeBeneficiaireId AND fi.prestataireId=:prestataireId AND fi.assureurId=:assureurId AND (fi.datePrestation BETWEEN :fromDate AND :toDate) AND dfg.factureIndividuel IS NULL  GROUP BY fi.id")
    List<FactureIndividuel> findFacturesNotTraitedByTypeBeneficiaire(
            @Param("typeBeneficiaireId") Long typeBeneficiaireId,
            @Param("prestataireId") Long prestataireId,
            @Param("assureurId") Long assureurId, @Param("fromDate") LocalDate fromDate,
            @Param("toDate") LocalDate toDate);

    @Query(value = "SELECT fi FROM  DetailFactureGlobal dfg RIGHT JOIN FactureIndividuel fi ON fi.id=dfg.factureIndividuel.id WHERE fi.etat <> 'ANNULE' AND fi.typeBeneficiaireId=:typeBeneficiaireId AND fi.prestataireId=:prestataireId AND fi.assureurId=:assureurId AND (fi.datePrestation BETWEEN :fromDate AND :toDate) AND dfg.factureIndividuel IS NULL  GROUP BY fi.id")
    List<FactureIndividuel> findValidFacturesNotTraitedByTypeBeneficiaire(
            @Param("typeBeneficiaireId") Long typeBeneficiaireId,
            @Param("prestataireId") Long prestataireId,
            @Param("assureurId") Long assureurId, @Param("fromDate") LocalDate fromDate,
            @Param("toDate") LocalDate toDate);

    // Total de patient
    @Query(value = "SELECT COUNT(DISTINCT fi.personnePhysiqueId) From FactureIndividuel fi WHERE fi.prestataireId=?1")
    Long findTotalPatientByPrestataire(Long prestataireId);

    @Query(value = "SELECT COUNT(DISTINCT fi.personnePhysiqueId) From FactureIndividuel fi WHERE fi.prestataireId=?1 and (?2 is null or fi.datePrestation >= ?2) and (?3 is null or fi.datePrestation <= ?3) and (?4 is null or fi.assureurId = ?4) and (?5 is null or fi.typeBeneficiaireId = ?5) ")
    Long findTotalPatientByPrestataireAndFiltre(Long prestataireId, LocalDate dateDebutMois, LocalDate dateFinMois,
            Long assureurId, Long typeBeneficiaireId);

    @Query(value = "SELECT fi.personnePhysiqueId From FactureIndividuel fi WHERE fi.prestataireId=?1 and (?2 is null or fi.datePrestation >= ?2) and (?3 is null or fi.datePrestation <= ?3) and (?4 is null or fi.assureurId = ?4) and (?5 is null or fi.typeBeneficiaireId = ?5) ORDER BY fi.datePrestation DESC")
    List<Long> findListPatientByPrestataireAndFiltre(Long prestataireId, LocalDate dateDebutMois,
            LocalDate dateFinMois,
            Long assureurId, Long typeBeneficiaireId);

    // Total patient par jour
    @Query(value = "SELECT COUNT(DISTINCT fi.personnePhysiqueId) From FactureIndividuel fi WHERE fi.prestataireId=?1 AND fi.datePrestation=?2")
    Long findTotalPatientByDayByPrestataire(Long prestataireId, Instant currentDate);

    @Query(value = "SELECT fi FROM FactureIndividuel fi WHERE fi.prestataireId=?1 ORDER BY fi.datePrestation DESC")
    Page<FactureIndividuel> findLastFactureIndivByPrestataire(Long prestataireId, Pageable pageable);

    // nbre facture par presta
    @Query(value = "SELECT fi From FactureIndividuel fi WHERE fi.prestataireId=?1")
    List<FactureIndividuel> findAllFacturesByPrestataire(Long prestataireId);

    @Query(value = "SELECT new sn.cmu.sitfac.service.dto.InfosFactureIndividuelleFiltreDto(fi.id, fi.datePrestation, fi.personnePhysiqueId, fi.assureurId, fi.numero,fi.montant, fi.ticketModerateur, fi.tiersPayant, fi.etat,fi.dataObject) From FactureIndividuel fi WHERE fi.prestataireId=?1 and (?2 is null or fi.datePrestation >= ?2) and (?3 is null or fi.datePrestation <= ?3) and (?4 is null or fi.assureurId = ?4) and (?5 is null or fi.typeBeneficiaireId = ?5  or fi.catTypeBeneficiaireId = ?5) and fi.etat <> 'ANNULE' ORDER BY fi.datePrestation DESC")
    List<InfosFactureIndividuelleFiltreDto> findAllFacturesByPrestataireFiltre(Long prestataireId,
            LocalDate dateDebutMois, LocalDate dateFinMois, Long assureurId, Long typeBeneficiaireId);

    @Query(value = "SELECT COUNT(DISTINCT fi.datePrestation) From FactureIndividuel fi WHERE fi.prestataireId=?1 and (?2 is null or fi.datePrestation >= ?2) and (?3 is null or fi.datePrestation <= ?3) and (?4 is null or fi.assureurId = ?4) and (?5 is null or fi.typeBeneficiaireId = ?5 or fi.catTypeBeneficiaireId = ?5) ")
    Long findNbreJour(Long prestataireId, LocalDate dateDebutMois, LocalDate dateFinMois, Long assureurId,
            Long typeBeneficiaireId);

    // gestion Dashboard ND
    @Query(value = "SELECT count(*) From FactureIndividuel fi WHERE fi.prestataireId=?1")
    Long countAllFacturesByPrestataire(Long prestataireId);

    @Query(value = "SELECT count(*) From FactureIndividuel fi where fi.insertDate  LIKE CONCAT('%', :anneeEncours, '%')")
    Long countAllFacturesIndiv(@Param("anneeEncours") int anneeEncours);

    @Query(value = "SELECT count(*) From FactureIndividuel fi where fi.idRegion = :regionId and fi.datePrestation like concat('%',:year,'%')")
    Long countAllFacturesIndivByRegion(@Param("regionId") Long regionId, @Param("year") int year);

    @Query(value = "SELECT sum(fi.montant) From FactureIndividuel fi where fi.idRegion = :regionId and fi.datePrestation like concat('%',:year,'%')")
    Double sumMontantTotalFIByRegion(@Param("regionId") Long regionId, @Param("year") int year);

    @Query(value = "SELECT count(*) From Client cli where cli.dateInsert  LIKE CONCAT('%', ?2, '%') and cli.regionId = ?1")
    Long countpatientFIGratuitByRegion(Long regionId, int year);

    /*
     * @Query(value =
     * "SELECT count(*) From FactureIndividuel fi WHERE fi.estGratuit= true and fi.insertDate LIKE '%2024%'"
     * )
     * Long countFIGratuit(int anneeEncours);
     */
    @Query(value = "SELECT count(*) FROM FactureIndividuel fi WHERE fi.estGratuit = true AND fi.insertDate LIKE CONCAT('%', :anneeEncours, '%')")
    Long countFIGratuit(@Param("anneeEncours") int anneeEncours);

    @Query(value = "SELECT count(*) From Client cli where cli.dateInsert  LIKE CONCAT('%', :anneeEncours, '%') ")
    Long countpatientFIGratuit(@Param("anneeEncours") int anneeEncours);

    @Query(value = "SELECT SUM(montant) From FactureIndividuel fi where fi.insertDate  LIKE CONCAT('%', :anneeEncours, '%')")
    Double sumMontantTotalFI(@Param("anneeEncours") int anneeEncours);

    @Query(value = "SELECT SUM(montant) From FactureIndividuel fi WHERE fi.estGratuit= true and fi.insertDate  LIKE CONCAT('%', :anneeEncours, '%')")
    Double sumMontantFIGratuit(@Param("anneeEncours") int anneeEncours);

    @Query(value = "SELECT SUM(montant) From FactureIndividuel fi")
    Double sumMontantTotalFI();

    @Query(value = "SELECT new sn.cmu.sitfac.service.dto.PalmaresBenefDto(COUNT(fi.personnePhysiqueId),fi.personnePhysiqueId,COALESCE(SUM(fi.montant),0)) FROM FactureIndividuel fi WHERE fi.assureurId=?1 AND fi.datePrestation>=?2 AND fi.datePrestation<=?3  GROUP BY fi.personnePhysiqueId HAVING COUNT(fi.personnePhysiqueId)>1")
    List<PalmaresBenefDto> findPlusGrandConsomateur(Long assureurId, Instant dateDebut, Instant dateFin);

    @Query(value = "SELECT new sn.cmu.sitfac.service.dto.PalmaresBenefDto(fi.personnePhysiqueId, COUNT(DISTINCT dfp.prestationId)) FROM FactureIndividuel fi INNER JOIN DetailFactureIndivPresta dfp ON dfp.factureIndividuel.id = fi.id WHERE fi.assureurId=?1 AND fi.datePrestation>=?2 AND fi.datePrestation<=?3  GROUP BY fi.personnePhysiqueId")
    List<PalmaresBenefDto> findPlusGrandConsomateurPrestation(Long assureurId, Instant dateDebut, Instant dateFin);

    @Query(value = "SELECT new sn.cmu.sitfac.service.dto.PalmaresPrestataireDto(COUNT(fi.prestataireId),fi.prestataireId,SUM(fi.montant)) FROM FactureIndividuel fi WHERE fi.assureurId=?1 AND fi.datePrestation>=?2 AND fi.datePrestation<=?3 AND ?4 IN fi.natureFacture  GROUP BY fi.prestataireId HAVING COUNT(fi.prestataireId)>1")
    List<PalmaresPrestataireDto> findPalmaresPrestataire(Long assureurId, Instant dateDebut, Instant dateFin,
            String natureFacture);

    @Query(value = "SELECT new sn.cmu.sitfac.service.dto.PalmaresPrestataireDto(fi.prestataireId, COUNT(DISTINCT dfp.prestationId)) FROM FactureIndividuel fi INNER JOIN DetailFactureIndivPresta dfp ON dfp.factureIndividuel.id = fi.id WHERE fi.assureurId=?1 AND fi.datePrestation>=?2 AND fi.datePrestation<=?3  GROUP BY fi.prestataireId")
    List<PalmaresPrestataireDto> findPalmaresPrestatairePrestation(Long assureurId, Instant dateDebut,
            Instant dateFin);

    @Query(value = "SELECT new sn.cmu.sitfac.service.dto.PalmaresPrestataireDto(fi.prestataireId,dfp.prestationId, COUNT(dfp.prestationId), dfp.montant) FROM FactureIndividuel fi INNER JOIN DetailFactureIndivPresta dfp ON dfp.factureIndividuel.id = fi.id WHERE fi.assureurId=?1 AND fi.datePrestation>=?2 AND fi.datePrestation<=?3  GROUP BY fi.prestataireId,dfp.prestationId")
    List<PalmaresPrestataireDto> findPalmaredPrestataireActes(Long assureurId, Instant dateDebut, Instant dateFin);

    @Query(value = "SELECT new sn.cmu.sitfac.service.dto.PalmaresPrestaPharmaDto(fi.prestataireId, COUNT(DISTINCT deo.ordonnance.id)) FROM FactureIndividuel fi INNER JOIN DetailOrdonnance deo ON deo.factureIndividuel.id = fi.id WHERE fi.assureurId=?1 AND fi.datePrestation>=?2 AND fi.datePrestation<=?3  GROUP BY fi.prestataireId")
    List<PalmaresPrestaPharmaDto> findPalmaresPrestatairePharmacie(Long assureurId, Instant dateDebut,
            Instant dateFin);

    @Query(value = "SELECT new sn.cmu.sitfac.service.dto.PalmaresPrestaPharmaDto(fi.prestataireId,dom.medicamentId,COUNT(dom.medicamentId),dom.montant) FROM FactureIndividuel fi INNER JOIN DetailOrdonnance deo ON deo.factureIndividuel.id = fi.id  INNER JOIN Ordonnance od ON od.id=deo.ordonnance.id INNER JOIN DetailOrdonnanceMedic dom ON dom.ordonnance.id = od.id WHERE fi.assureurId=?1 AND fi.datePrestation>=?2 AND fi.datePrestation<=?3  GROUP BY fi.prestataireId,dom.medicamentId ")
    List<PalmaresPrestaPharmaDto> findPalmaresPrestataireOrdonnanceMedic(Long assureurId, Instant dateDebut,
            Instant dateFin);

    ////////////////////////////////// pour udam
    ////////////////////////////////// //////////////////////////////////////////////////////////////////////////////////////////////////
    @Query(value = "SELECT new sn.cmu.sitfac.service.dto.PalmaresBenefUdamDto(COUNT(fi.personnePhysiqueId),fi.personnePhysiqueId,COALESCE(SUM(fi.montant),0)) FROM FactureIndividuel fi WHERE fi.assureurId=?1 AND fi.datePrestation>=?2 AND fi.datePrestation<=?3  GROUP BY fi.personnePhysiqueId HAVING COUNT(fi.personnePhysiqueId)>1")
    List<PalmaresBenefUdamDto> findPlusGrandConsomateurUdam(Long assureurId, LocalDate dateDebut,
            LocalDate dateFin);

    @Query(value = "SELECT new sn.cmu.sitfac.service.dto.PalmaresBenefUdamDto(fi.personnePhysiqueId, COUNT(DISTINCT dfp.prestationId)) FROM FactureIndividuel fi INNER JOIN DetailFactureIndivPresta dfp ON dfp.factureIndividuel.id = fi.id WHERE fi.assureurId=?1 AND fi.datePrestation>=?2 AND fi.datePrestation<=?3  GROUP BY fi.personnePhysiqueId")
    List<PalmaresBenefUdamDto> findPlusGrandConsomateurPrestationUdam(Long assureurId, LocalDate dateDebut,
            LocalDate dateFin);

    @Query(value = "SELECT new sn.cmu.sitfac.service.dto.PalmaresPrestataireDto(COUNT(fi.prestataireId),fi.prestataireId,SUM(fi.montant)) FROM FactureIndividuel fi WHERE fi.assureurId=?1 AND fi.datePrestation>=?2 AND fi.datePrestation<=?3 AND ?4 IN fi.natureFacture  GROUP BY fi.prestataireId HAVING COUNT(fi.prestataireId)>1")
    List<PalmaresPrestataireDto> findPalmaresPrestataireUdam(Long assureurId, LocalDate dateDebut,
            LocalDate dateFin,
            String natureFacture);

    @Query(value = "SELECT new sn.cmu.sitfac.service.dto.PalmaresPrestataireDto(fi.prestataireId, COUNT(DISTINCT dfp.prestationId)) FROM FactureIndividuel fi INNER JOIN DetailFactureIndivPresta dfp ON dfp.factureIndividuel.id = fi.id WHERE fi.assureurId=?1 AND fi.datePrestation>=?2 AND fi.datePrestation<=?3  GROUP BY fi.prestataireId")
    List<PalmaresPrestataireDto> findPalmaresPrestatairePrestationUdam(Long assureurId, LocalDate dateDebut,
            LocalDate dateFin);

    @Query(value = "SELECT new sn.cmu.sitfac.service.dto.PalmaresPrestataireDto(fi.prestataireId,dfp.prestationId, COUNT(dfp.prestationId), dfp.montant) FROM FactureIndividuel fi INNER JOIN DetailFactureIndivPresta dfp ON dfp.factureIndividuel.id = fi.id WHERE fi.assureurId=?1 AND fi.datePrestation>=?2 AND fi.datePrestation<=?3  GROUP BY fi.prestataireId,dfp.prestationId")
    List<PalmaresPrestataireDto> findPalmaredPrestataireActesUdam(Long assureurId, LocalDate dateDebut,
            LocalDate dateFin);

    @Query(value = "SELECT COUNT(dfp.prestationId) FROM FactureIndividuel fi INNER JOIN DetailFactureIndivPresta dfp ON dfp.factureIndividuel.id = fi.id  WHERE fi.typeBeneficiaireId=?1 and fi.assureurId=?2 AND fi.datePrestation>=?3 AND fi.datePrestation<=?4")
    Long findNombreActeByTypeBenef(Long typeBeneficiaireId, Long assureurId, LocalDate dateDebut,
            LocalDate dateFin);

    /////////////////////////////////////////////////////////////// fin udam
    /////////////////////////////////////////////////////////////// ////////////////////////////////////////////////////////////////////////////////////

    @Query(value = "SELECT COUNT(fi) FROM FactureIndividuel fi WHERE fi.assureurId =?1")
    Long findTotalFactureIndivAssureur(Long assureurId);

    @Query(value = "SELECT COALESCE(SUM(fi.montant),0) FROM FactureIndividuel fi WHERE fi.assureurId=?1")
    double findMontantTotalFacturesAssureur(Long assureurId);

    // ------------ Méthodes pour la Facturation de l'UDAM -----------
    // @Query("SELECT new
    // sn.cmu.sitfac.service.dto.MontantsTotauxFactureIndivUdamDTO(SUM(fact.montant),
    // SUM(fact.ticketModerateur), SUM(fact.tiersPayant)) FROM FactureIndividuel
    // fact WHERE fact.pointPrestationId= ?1 and (fact.insertDate >= ?2 and
    // fact.insertDate <= ?3) and (?4 is null or fact.personnePhysiqueId IN ?4) and
    // (?5 is null or fact.accompagnantTel = ?5) and (?6 is null or ?6 IN
    // fact.typePiece) and (?7 is null or fact.nimeroPiece like ?7) and (?8 is null
    // or fact.assureurId = ?8) and (?9 is null or ?9 IN fact.natureFacture) and
    // (?10 is null or ?10 IN fact.etat) and (?11 is null or fact.serviceTraitant =
    // ?11) and fact.provenance = 'UDAM' " )
    // public MontantsTotauxFactureIndivUdamDTO getMontantByStructureAndMotcles(Long
    // structureId, Instant dateDebut, Instant dateFin, List<Long>
    // idsPersonnePhysique, String telAccompagnant, String typePiece, String piece,
    // Long assureur, String natureFacture, String etat, String serviceTraitant);

    @Query("SELECT new sn.cmu.sitfac.service.dto.MontantsTotauxFactureIndivUdamDTO(SUM(fact.montant), SUM(fact.ticketModerateur), SUM(fact.tiersPayant)) FROM FactureIndividuel fact WHERE fact.pointPrestationId= :structureId and (fact.insertDate >= :dateDebut and fact.insertDate <= :dateFin)  and  ( coalesce(:idsPersonnePhysique) is null or fact.personnePhysiqueId IN (:idsPersonnePhysique)) and (:telAccompagnant is null or fact.accompagnantTel = :telAccompagnant) and (:typePiece is null or :typePiece IN fact.typePiece) and (:piece is null or fact.nimeroPiece like :piece) and (:assureur is null or fact.assureurId = :assureur) and (:natureFacture is null or :natureFacture IN fact.natureFacture) and (:etat is null or :etat IN fact.etat) and (:serviceTraitant is null or fact.serviceTraitant = :serviceTraitant) and fact.provenance = 'UDAM' ")
    public MontantsTotauxFactureIndivUdamDTO getMontantByStructureAndMotcles(@Param("structureId") Long structureId,
            @Param("dateDebut") Instant dateDebut, @Param("dateFin") Instant dateFin,
            @Param("idsPersonnePhysique") List<Long> idsPersonnePhysique,
            @Param("telAccompagnant") String telAccompagnant, @Param("typePiece") String typePiece,
            @Param("piece") String piece, @Param("assureur") Long assureur,
            @Param("natureFacture") String natureFacture, @Param("etat") String etat,
            @Param("serviceTraitant") String serviceTraitant);

    // @Query("SELECT fact FROM FactureIndividuel fact WHERE fact.pointPrestationId=
    // ?1 and (fact.insertDate >= ?2 and fact.insertDate <= ?3) and (?4 is null or
    // fact.personnePhysiqueId IN ?4) and (?5 is null or fact.accompagnantTel = ?5)
    // and (?6 is null or ?6 IN fact.typePiece) and (?7 is null or fact.nimeroPiece
    // like ?7) and (?8 is null or fact.assureurId = ?8) and (?9 is null or ?9 IN
    // fact.natureFacture) and (?10 is null or ?10 IN fact.etat) and (?11 is null or
    // fact.serviceTraitant = ?11) and fact.provenance = 'UDAM' ORDER BY
    // fact.insertDate DESC")
    // public Page<FactureIndividuel> findByStructureEtMotcles(Long structureId,
    // Instant dateDebut, Instant dateFin, List<Long> idsPersonnePhysique, String
    // telAccompagnant, String typePiece, String piece, Long assureur, String
    // natureFacture, String etat, String serviceTraitant, Pageable pageable);

    @Query("SELECT fact FROM FactureIndividuel fact WHERE fact.pointPrestationId= :structureId and (fact.insertDate >= :dateDebut and fact.insertDate <= :dateFin)  and  ( (coalesce(:idsPersonnePhysique) is null or (coalesce(:idsPersonnePhysique) ='') ) or fact.personnePhysiqueId IN (:idsPersonnePhysique)) and (:telAccompagnant is null or fact.accompagnantTel = :telAccompagnant) and (:typePiece is null or :typePiece IN fact.typePiece) and (:piece is null or fact.nimeroPiece like :piece) and (:assureur is null or fact.assureurId = :assureur) and (:natureFacture is null or :natureFacture IN fact.natureFacture) and (:etat is null or :etat IN fact.etat) and (:serviceTraitant is null or fact.serviceTraitant = :serviceTraitant) and fact.provenance = 'UDAM' ORDER BY fact.insertDate DESC")
    public Page<FactureIndividuel> findByStructureEtMotcles(@Param("structureId") Long structureId,
            @Param("dateDebut") Instant dateDebut, @Param("dateFin") Instant dateFin,
            @Param("idsPersonnePhysique") List<Long> idsPersonnePhysique,
            @Param("telAccompagnant") String telAccompagnant, @Param("typePiece") String typePiece,
            @Param("piece") String piece, @Param("assureur") Long assureur,
            @Param("natureFacture") String natureFacture, @Param("etat") String etat,
            @Param("serviceTraitant") String serviceTraitant, Pageable pageable);

    // Recuperer la facture en fonction du beneficiaireId
    @Query(value = "SELECT fi From FactureIndividuel fi WHERE fi.personnePhysiqueId=?1")
    List<FactureIndividuel> findAllFacturesByPersonnePhysique(Long benficiaireId);

    // Recuperer la facture en fonction du beneficiaireId avec pagination
    @Query(value = "SELECT fi From FactureIndividuel fi WHERE fi.personnePhysiqueId=?1")
    Page<FactureIndividuel> findAllFacturesByPersonnePhysiquePag(Pageable pageable, Long benficiaireId);

    @Query(value = "SELECT count(*) From FactureIndividuel fi where fi.idRegion = :regionId and YEAR(fi.datePrestation) = :year and month(fi.datePrestation) = :mois ")
    Long countAllFacturesIndivByRegionFilterAll(@Param("regionId") Long regionId,
            @Param("year") int year,
            @Param("mois") int mois

    );

    @Query(value = "SELECT sum(fi.montant) From FactureIndividuel fi where fi.idRegion = :regionId and YEAR(fi.datePrestation) = :year and month(fi.datePrestation) = :mois ")
    Long countMontantFacturesIndivByRegionFilterAll(@Param("regionId") Long regionId,
            @Param("year") int year,
            @Param("mois") int mois

    );

    @Query(value = "SELECT cli From Client cli where year(cli.dateInsert) = ?2  and cli.regionId = ?1 and month(cli.dateInsert) = ?3 ")
    List<Client> listpatientFIGratuitByRegionFilter(String regionId, int year, int mois);

    @Query(value = "SELECT fi From FactureIndividuel fi where fi.idRegion = :regionId and YEAR(fi.datePrestation) = :year and month(fi.datePrestation) = :mois ")
    List<FactureIndividuel> listAllFacturesIndivByRegionFilterAll(@Param("regionId") Long regionId,
            @Param("year") int year,
            @Param("mois") int mois

    );

    @Query(value = "SELECT fi From FactureIndividuel fi where fi.idRegion = :regionId and YEAR(fi.datePrestation) = :year and month(fi.datePrestation) = :mois ")
    List<FactureIndividuel> listMontantFacturesIndivByRegionFilterAll(@Param("regionId") Long regionId,
            @Param("year") int year,
            @Param("mois") int mois

    );

    @Query(value = "SELECT count(*) From Client cli where year(cli.dateInsert) = ?2  and cli.regionId = ?1 and month(cli.dateInsert) = ?3 ")
    Long countpatientFIGratuitByRegionFilter(String regionId, int year, int mois);

    /*
     * @Query(value =
     * "SELECT new sn.cmu.sitfac.service.dto.InfosFactureIndividuelleFiltreDto(fi.id, fi.datePrestation, fi.personnePhysiqueId, fi.assureurId, fi.numero,fi.montant, fi.ticketModerateur, fi.tiersPayant, fi.etat) From FactureIndividuel fi WHERE  (?2 is null or fi.datePrestation >= ?2) and (?3 is null or fi.datePrestation <= ?3) and (?4 is null or fi.assureurId = ?4) and (?5 is null or fi.typeBeneficiaireId = ?5) and fi.etat <> 'ANNULE' ORDER BY fi.datePrestation DESC"
     * )
     * List<InfosFactureIndividuelleFiltreDto> findAllFacturesByRegionFiltre(Long
     * region, int year,
     * int mois, Long typeBeneficiaireId);
     */

}
