package sn.cmu.sitfac.repository;

import sn.cmu.sitfac.domain.PrestataireSoins;

import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.Optional;

/**
 * Spring Data  repository for the PrestataireSoins entity.
 */
@SuppressWarnings("unused")
@Repository
public interface PrestataireSoinsRepository extends JpaRepository<PrestataireSoins, Long> {
    @Query("SELECT ps FROM PrestataireSoins ps WHERE ps.etat <> 'SUPPRIME'  and ps.structureId = ?1 and  (?2 is null or ps.nom like %?2% or ps.prenom like %?2% or ps.adresse like %?2% or ps.telephone like %?2% or ps.piece like %?2%) ORDER BY ps.nom ASC")
    public Page<PrestataireSoins> findByStructureAndMotcles(Long structureId, String motCles, Pageable pageable);

    @Query("SELECT ps FROM PrestataireSoins ps WHERE ps.etat = 'ACTIF'  and ps.structureId = ?1 ORDER BY ps.nom ASC")
    public List<PrestataireSoins> findByStructure(Long structureId);

    @Query("SELECT ps FROM PrestataireSoins ps WHERE ps.etat <> 'SUPPRIME'  and ps.structureId = ?1 and ?2 in ps.typePiece and ps.piece = ?3")
    public Optional<PrestataireSoins> findByTypePieceAndPiece(Long structureId, String typePiece, String piece);

    @Query("SELECT ps FROM PrestataireSoins ps WHERE ps.etat <> 'SUPPRIME'  and ps.structureId = ?1 and ps.id <> ?2 and ?3 in ps.typePiece and ps.piece = ?4")
    public Optional<PrestataireSoins> findByTypePieceAndPieceBeforeUpdate(Long structureId, Long prestataireSoinsId, String typePiece, String piece);
}
