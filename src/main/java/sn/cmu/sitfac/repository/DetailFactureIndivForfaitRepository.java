package sn.cmu.sitfac.repository;

import sn.cmu.sitfac.domain.DetailFactureIndivForfait;
import sn.cmu.sitfac.service.dto.MontantsTotauxFactureIndivDto;
import sn.cmu.sitfac.service.dto.SuiviActesFactureIndivDto;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;


/**
 * Spring Data  repository for the DetailFactureIndivForfait entity.
 */
@SuppressWarnings("unused")
@Repository
public interface DetailFactureIndivForfaitRepository extends JpaRepository<DetailFactureIndivForfait, Long> {
    // // Suivi des actes
    // @Query("SELECT new sn.cmu.sitfac.service.dto.SuiviActesFactureIndivDto(dfip.prestationId,COUNT(*),SUM(dfip.montant*dfip.quantite), SUM((dfip.montant*dfip.quantite)-((dfip.montant*dfip.quantite)*dfip.tauxCouverture/100)), SUM((dfip.montant*dfip.quantite)*dfip.tauxCouverture/100)) FROM DetailFactureIndivForfait dfip WHERE dfip.factureIndividuel.assureurId= ?1 and (dfip.factureIndividuel.insertDate >= ?2 and dfip.factureIndividuel.insertDate <= ?3)  and  (?4 is null or dfip.factureIndividuel.personnePhysiqueId IN ?4) and (?5 is null or dfip.factureIndividuel.accompagnantTel = ?5) and (?6 is null or ?6 IN dfip.factureIndividuel.typePiece) and (?7 is null or dfip.factureIndividuel.nimeroPiece like ?7) and (?8 is null or dfip.factureIndividuel.prestataireId = ?8) and (?9 is null or ?9 IN dfip.factureIndividuel.natureFacture) and (?10 is null or ?10 IN dfip.factureIndividuel.etat) and (?11 is null or dfip.factureIndividuel.serviceTraitant = ?11) Group By dfip.prestationId")
    // public  Page<SuiviActesFactureIndivDto> suiviActes(Long structureId, Instant dateDebut, Instant dateFin, List<Long> idsPersonnePhysique, String telAccompagnant, String typePiece, String piece, Long prestataire, String natureFacture, String etat, String serviceTraitant, Pageable pageable);

    // @Query("SELECT new sn.cmu.sitfac.service.dto.MontantsTotauxFactureIndivDto(SUM(dfip.montant*dfip.quantite), SUM((dfip.montant*dfip.quantite)-((dfip.montant*dfip.quantite)*dfip.tauxCouverture/100)), SUM((dfip.montant*dfip.quantite)*dfip.tauxCouverture/100)) FROM DetailFactureIndivForfait dfip WHERE dfip.factureIndividuel.assureurId= ?1 and (dfip.factureIndividuel.insertDate >= ?2 and dfip.factureIndividuel.insertDate <= ?3)  and  (?4 is null or dfip.factureIndividuel.personnePhysiqueId IN ?4) and (?5 is null or dfip.factureIndividuel.accompagnantTel = ?5) and (?6 is null or ?6 IN dfip.factureIndividuel.typePiece) and (?7 is null or dfip.factureIndividuel.nimeroPiece like ?7) and (?8 is null or dfip.factureIndividuel.prestataireId = ?8) and (?9 is null or ?9 IN dfip.factureIndividuel.natureFacture) and (?10 is null or ?10 IN dfip.factureIndividuel.etat) and (?11 is null or dfip.factureIndividuel.serviceTraitant = ?11)")
    // public MontantsTotauxFactureIndivDto suiviActes(Long structureId, Instant dateDebut, Instant dateFin, List<Long> idsPersonnePhysique, String telAccompagnant, String typePiece, String piece, Long prestataire, String natureFacture, String etat, String serviceTraitant);

    // //situation activité
    // @Query("SELECT dfip From DetailFactureIndivForfait dfip  WHERE dfip.factureIndividuel.prestataireId =?1 AND dfip.factureIndividuel.insertDate >= ?2 AND dfip.factureIndividuel.insertDate <= ?3 ")
    // public Page<DetailFactureIndivForfait> situationActivité( Long prestataireId , Instant dateDebut, Instant dateFin, Pageable pageable);
}
