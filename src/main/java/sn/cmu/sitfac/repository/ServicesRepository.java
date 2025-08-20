package sn.cmu.sitfac.repository;

import sn.cmu.sitfac.domain.Services;

import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.Optional;

/**
 * Spring Data  repository for the Services entity.
 */
@SuppressWarnings("unused")
@Repository
public interface ServicesRepository extends JpaRepository<Services, Long> {
    @Query("SELECT services FROM Services services WHERE services.etat <> 'SUPPRIME'  and services.structure_id = ?1 and  (?2 is null or services.libelle like %?2% or services.code like %?2%) ORDER BY services.libelle ASC")
    public Page<Services> findByStructureAndMotcles(Long structureId, String motCles, Pageable pageable);

    @Query("SELECT services FROM Services services WHERE services.etat = 'ACTIF'  and services.structure_id = ?1  ORDER BY services.libelle ASC")
    public List<Services> findByStructure(Long structureId);

    @Query("SELECT services FROM Services services WHERE services.etat <> 'SUPPRIME'  and services.structure_id = ?1 and services.code= ?2")
    public Optional<Services> findByCode(Long structureId, String code);

    @Query("SELECT services FROM Services services WHERE services.etat <> 'SUPPRIME'  and services.structure_id = ?1 and services.libelle= ?2")
    public Optional<Services> findByLibelle(Long structureId, String libelle);

    @Query("SELECT services FROM Services services WHERE services.etat <> 'SUPPRIME'  and services.structure_id = ?1 and services.id <> ?2 and services.code= ?3")
    public Optional<Services> findByCodeBeforeUpdate(Long structureId, Long serviceId, String code);

    @Query("SELECT services FROM Services services WHERE services.etat <> 'SUPPRIME'  and services.structure_id = ?1 and services.id <> ?2 and services.libelle= ?3")
    public Optional<Services> findByLibelleBeforeUpdate(Long structureId, Long serviceId, String libelle);
}
