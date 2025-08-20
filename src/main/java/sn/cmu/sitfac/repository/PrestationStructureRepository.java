package sn.cmu.sitfac.repository;

import sn.cmu.sitfac.domain. PrestationStructure;

import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.Optional;

/**
 * Spring Data  repository for the  PrestationStructure entity.
 */
@SuppressWarnings("unused")
@Repository
public interface  PrestationStructureRepository extends JpaRepository< PrestationStructure, Long> {
    @Query("SELECT cs FROM PrestationStructure cs WHERE cs.structureId=?1 AND cs.prestationId=?2")
	Optional<PrestationStructure> findByStructureIdAndPrestation(@Param("structureId") Long structureId, @Param("prestationId") Long prestationId);

   /* @Query("SELECT ps FROM  PrestationStructure ps WHERE ps.etat <> 'SUPPRIME'  and ps.structureId = ?1 and  (?2 is null or ps.nom like %?2% or ps.prenom like %?2% or ps.adresse like %?2% or ps.telephone like %?2% or ps.piece like %?2%) ORDER BY ps.nom ASC")
    public Page< PrestationStructure> findByStructureAndMotcles(Long structureId, String motCles, Pageable pageable);
*/
    @Query("SELECT ps FROM  PrestationStructure ps WHERE ps.structureId = ?1")
    public List< PrestationStructure> findByStructure(Long structureId);

  /*  @Query("SELECT ps FROM  PrestationStructure ps WHERE ps.etat <> 'SUPPRIME'  and ps.structureId = ?1 and ?2 in ps.typePiece and ps.piece = ?3")
    public Optional< PrestationStructure> findByTypePieceAndPiece(Long structureId, String typePiece, String piece);

    @Query("SELECT ps FROM  PrestationStructure ps WHERE ps.etat <> 'SUPPRIME'  and ps.structureId = ?1 and ps.id <> ?2 and ?3 in ps.typePiece and ps.piece = ?4")
    public Optional< PrestationStructure> findByTypePieceAndPieceBeforeUpdate(Long structureId, Long prestataireSoinsId, String typePiece, String piece);*/
}
