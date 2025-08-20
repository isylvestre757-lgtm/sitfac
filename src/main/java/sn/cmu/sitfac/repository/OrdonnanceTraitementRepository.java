package sn.cmu.sitfac.repository;

import sn.cmu.sitfac.domain.OrdonnanceTraitement;
import sn.cmu.sitfac.service.dto.MontantsTotauxFactureIndivDto;
import sn.cmu.sitfac.service.dto.SuiviActesFactureIndivDto;

import java.time.Instant;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;


/**
 * Spring Data  repository for the OrdonnanceTraitement entity.
 */
@SuppressWarnings("unused")
@Repository
public interface OrdonnanceTraitementRepository extends JpaRepository<OrdonnanceTraitement, Long> {
    // Suivi des medicaments
    @Query("SELECT ordTraitement.id FROM OrdonnanceTraitement ordTraitement INNER JOIN DetailOrdonnance detOrd ON (ordTraitement.ordonnance.id = detOrd.ordonnance.id) where (ordTraitement.dateTraitement >= ?2 and ordTraitement.dateTraitement <= ?3) and detOrd.factureIndividuel.assureurId= ?1 and (detOrd.factureIndividuel.insertDate >= ?2 and detOrd.factureIndividuel.insertDate <= ?3)  and  (?4 is null or detOrd.factureIndividuel.personnePhysiqueId IN ?4) and (?5 is null or detOrd.factureIndividuel.accompagnantTel = ?5) and (?6 is null or ?6 IN detOrd.factureIndividuel.typePiece) and (?7 is null or detOrd.factureIndividuel.nimeroPiece like ?7) and (?8 is null or detOrd.factureIndividuel.prestataireId = ?8) and (?9 is null or ?9 IN detOrd.factureIndividuel.natureFacture) and (?10 is null or ?10 IN detOrd.factureIndividuel.etat) and (?11 is null or detOrd.factureIndividuel.serviceTraitant = ?11) Group By ordTraitement.id")
    public  List<Long> getListeOrdonnanceTraitrement(Long structureId, Instant dateDebut, Instant dateFin, List<Long> idsPersonnePhysique, String telAccompagnant, String typePiece, String piece, Long prestataire, String natureFacture, String etat, String serviceTraitant, Pageable pageable);

    @Query("SELECT new sn.cmu.sitfac.service.dto.SuiviActesFactureIndivDto(ordTraitement.prestationMedicamentId, COUNT(*), SUM(ordTraitement.prix), SUM(ordTraitement.ticketModerateur), SUM(ordTraitement.tiersPayant)) FROM OrdonnanceTraitement ordTraitement  where ordTraitement.id IN ?1  Group By ordTraitement.prestationMedicamentId")
    public  Page<SuiviActesFactureIndivDto> suiviActes( List<Long> ids, Pageable pageable);


    //@Query("SELECT new sn.cmu.sitfac.service.dto.SuiviActesFactureIndivDto(ordTraitement.prestationMedicamentId, SUM(ordTraitement.quantiteFournie) as nombre, SUM(ordTraitement.prix), SUM(ordTraitement.ticketModerateur), SUM(ordTraitement.tiersPayant)) FROM OrdonnanceTraitement ordTraitement LEFT JOIN DetailOrdonnance detOrd ON (ordTraitement.ordonnance.id = detOrd.ordonnance.id) where (ordTraitement.dateTraitement >= ?2 and ordTraitement.dateTraitement <= ?3) and detOrd.factureIndividuel.assureurId= ?1 and (detOrd.factureIndividuel.insertDate >= ?2 and detOrd.factureIndividuel.insertDate <= ?3)  and  (?4 is null or detOrd.factureIndividuel.personnePhysiqueId IN ?4) and (?5 is null or detOrd.factureIndividuel.accompagnantTel = ?5) and (?6 is null or ?6 IN detOrd.factureIndividuel.typePiece) and (?7 is null or detOrd.factureIndividuel.nimeroPiece like ?7) and (?8 is null or detOrd.factureIndividuel.prestataireId = ?8) and (?9 is null or ?9 IN detOrd.factureIndividuel.natureFacture) and (?10 is null or ?10 IN detOrd.factureIndividuel.etat) and (?11 is null or detOrd.factureIndividuel.serviceTraitant = ?11) Group By ordTraitement.prestationMedicamentId")
    //public  Page<SuiviActesFactureIndivDto> suiviActes(Long structureId, Instant dateDebut, Instant dateFin, List<Long> idsPersonnePhysique, String telAccompagnant, String typePiece, String piece, Long prestataire, String natureFacture, String etat, String serviceTraitant, Pageable pageable);
    //@Query("SELECT new sn.cmu.sitfac.service.dto.SuiviActesFactureIndivDto(ordTraitement.prestationMedicamentId, SUM(ordTraitement.quantiteFournie) as nombre, SUM(ordTraitement.prix), SUM(ordTraitement.ticketModerateur), SUM(ordTraitement.tiersPayant)) FROM OrdonnanceTraitement ordTraitement  where ordTraitement.dateTraitement >= ?2 and ordTraitement.dateTraitement <= ?3  Group By ordTraitement.prestationMedicamentId")
    //public  Page<SuiviActesFactureIndivDto> suiviActes(Long structureId, Instant dateDebut, Instant dateFin, List<Long> idsPersonnePhysique, String telAccompagnant, String typePiece, String piece, Long prestataire, String natureFacture, String etat, String serviceTraitant, Pageable pageable);

    //@Query("SELECT new sn.cmu.sitfac.service.dto.MontantsTotauxFactureIndivDto(SUM(ordTraitement.prix), SUM(ordTraitement.ticketModerateur), SUM(ordTraitement.tiersPayant)) FROM OrdonnanceTraitement ordTraitement INNER JOIN DetailOrdonnance detOrd ON (ordTraitement.ordonnance.id = detOrd.ordonnance.id) where detOrd.factureIndividuel.assureurId= ?1 and (detOrd.factureIndividuel.insertDate >= ?2 and detOrd.factureIndividuel.insertDate <= ?3)  and  (?4 is null or detOrd.factureIndividuel.personnePhysiqueId IN ?4) and (?5 is null or detOrd.factureIndividuel.accompagnantTel = ?5) and (?6 is null or ?6 IN detOrd.factureIndividuel.typePiece) and (?7 is null or detOrd.factureIndividuel.nimeroPiece like ?7) and (?8 is null or detOrd.factureIndividuel.prestataireId = ?8) and (?9 is null or ?9 IN detOrd.factureIndividuel.natureFacture) and (?10 is null or ?10 IN detOrd.factureIndividuel.etat) and (?11 is null or detOrd.factureIndividuel.serviceTraitant = ?11) ")
    //public MontantsTotauxFactureIndivDto suiviActes(Long structureId, Instant dateDebut, Instant dateFin, List<Long> idsPersonnePhysique, String telAccompagnant, String typePiece, String piece, Long prestataire, String natureFacture, String etat, String serviceTraitant);

    @Query("SELECT ordTraitement.id FROM OrdonnanceTraitement ordTraitement INNER JOIN DetailOrdonnance detOrd ON (ordTraitement.ordonnance.id = detOrd.ordonnance.id) where (ordTraitement.dateTraitement >= ?2 and ordTraitement.dateTraitement <= ?3) and detOrd.factureIndividuel.assureurId= ?1 and (detOrd.factureIndividuel.insertDate >= ?2 and detOrd.factureIndividuel.insertDate <= ?3)  and  (?4 is null or detOrd.factureIndividuel.personnePhysiqueId IN ?4) and (?5 is null or detOrd.factureIndividuel.accompagnantTel = ?5) and (?6 is null or ?6 IN detOrd.factureIndividuel.typePiece) and (?7 is null or detOrd.factureIndividuel.nimeroPiece like ?7) and (?8 is null or detOrd.factureIndividuel.prestataireId = ?8) and (?9 is null or ?9 IN detOrd.factureIndividuel.natureFacture) and (?10 is null or ?10 IN detOrd.factureIndividuel.etat) and (?11 is null or detOrd.factureIndividuel.serviceTraitant = ?11) Group By ordTraitement.id")
    public List<Long> getListeOrdonnanceTraitrement(Long structureId, Instant dateDebut, Instant dateFin, List<Long> idsPersonnePhysique, String telAccompagnant, String typePiece, String piece, Long prestataire, String natureFacture, String etat, String serviceTraitant);

    @Query("SELECT new sn.cmu.sitfac.service.dto.MontantsTotauxFactureIndivDto(SUM(ordTraitement.prix), SUM(ordTraitement.ticketModerateur), SUM(ordTraitement.tiersPayant)) FROM OrdonnanceTraitement ordTraitement where ordTraitement.id IN ?1")
    public MontantsTotauxFactureIndivDto suiviActes(List<Long> ids);

    
    @Query(value= "SELECT ordTraitement FROM OrdonnanceTraitement ordTraitement WHERE ordTraitement.ordonnance.id=?1 ORDER BY ordTraitement.dateTraitement DESC")
    Page<OrdonnanceTraitement> findAllByOrdonnanceId(Long ordonnanceId,Pageable pageable);
}
