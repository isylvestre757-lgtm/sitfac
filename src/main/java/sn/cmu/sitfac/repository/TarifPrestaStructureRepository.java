package sn.cmu.sitfac.repository;

import sn.cmu.sitfac.domain.TarifPrestaStructure;

import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.Optional;

/**
 * Spring Data  repository for the TarifPrestaStructure entity.
 */
@SuppressWarnings("unused")
@Repository
public interface TarifPrestaStructureRepository extends JpaRepository<TarifPrestaStructure, Long> {
    //@Query("SELECT tarifPrestaStructure FROM TarifPrestaStructure tarifPrestaStructure WHERE  and tarifPrestaStructure.structure_id = ?1 and  (?2 is null or tarifPrestaStructure.libelle like %?2% or tarifPrestaStructure.code like %?2%) ORDER BY tarifPrestaStructure.libelle ASC")
    //public Page<TarifPrestaStructure> findByStructureAndMotcles(Long structureId, String motCles, Pageable pageable);

    @Query("SELECT tarifPrestaStructure FROM TarifPrestaStructure tarifPrestaStructure WHERE tarifPrestaStructure.structure_id = ?1")
    public List<TarifPrestaStructure> findByStructure(Long structureId);

    @Query("SELECT tarifPrestaStructure FROM TarifPrestaStructure tarifPrestaStructure WHERE tarifPrestaStructure.structure_id = ?1 and tarifPrestaStructure.prestation_id = ?2")
    public List<TarifPrestaStructure> findByStructureAndPresta(Long structureId,Long prestationId);

    


   }
