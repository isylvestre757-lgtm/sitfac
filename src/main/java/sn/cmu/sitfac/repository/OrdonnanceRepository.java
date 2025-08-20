package sn.cmu.sitfac.repository;

import sn.cmu.sitfac.domain.Ordonnance;
import sn.cmu.sitfac.service.dto.InfosOrdonnanceWithBeneficiaireDTO;
import sn.cmu.sitfac.service.dto.OrdonnanceDTO;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;


/**
 * Spring Data  repository for the Ordonnance entity.
 */
@SuppressWarnings("unused")
@Repository
public interface OrdonnanceRepository extends JpaRepository<Ordonnance, Long> {

    @Query(value = "SELECT ord FROM Ordonnance ord WHERE ord.numero=:findByNumero")
    Optional<Ordonnance> findByNumero(@Param("findByNumero") String findByNumero);

    @Query(value = "SELECT ord FROM Ordonnance ord WHERE ord.prestataireId = ?1 and (ord.dateDelivrance >= ?2 and ord.dateDelivrance <= ?3) and (ord.personnePhysiqueId = ?4 or ord.numero like ?5)  ")
    Page<Ordonnance> findByAssureAndNumeroAndPrestataire(Long structureId, Instant dateDebut, Instant dateFin, Long personneId, String numOrdonnance, Pageable pageable);

    @Query(value = "SELECT ord FROM Ordonnance ord WHERE ord.prestataireId = ?1 and (ord.dateDelivrance >= ?2 and ord.dateDelivrance <= ?3) and ord.numero like ?4 ")
    Page<Ordonnance> findByNumeroAndPrestataire(Long structureId, Instant dateDebut, Instant dateFin, String numOrdonnance, Pageable pageable);

    @Query(value = "SELECT ord FROM Ordonnance ord WHERE ord.prestataireId = ?1 and (ord.dateDelivrance >= ?2 and ord.dateDelivrance <= ?3)")
    Page<Ordonnance> findByDate(Long structureId, Instant dateDebut, Instant dateFin, Pageable pageable);

    @Query(value = "SELECT new sn.cmu.sitfac.service.dto.OrdonnanceDTO(ord.id,ord.personnePhysiqueId,ord.prestataireId, ord.numero, ord.natureOrdonnance,ord.etat, ord.dateDelivrance) FROM Ordonnance ord WHERE ord.prestataireId = ?1 AND "
    + "(?2 IS NULL OR ord.dateDelivrance >= ?2) "
    + "AND (?3 IS NULL OR ord.dateDelivrance <= ?3) "
    + "AND (?4 IS NULL OR ord.numero LIKE %?4%)")
List<OrdonnanceDTO> findOrdonnanceByNumeroAndPrestataire(Long structureId, Instant dateDebut, Instant dateFin, String numOrdonnance);
}
