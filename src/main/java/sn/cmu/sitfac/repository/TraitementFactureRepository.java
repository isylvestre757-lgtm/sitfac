package sn.cmu.sitfac.repository;

import sn.cmu.sitfac.domain.FactureGlobale;
import sn.cmu.sitfac.domain.TraitementFacture;
import sn.cmu.sitfac.domain.enumeration.EtatFactureGlobale;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;


/**
 * Spring Data  repository for the TraitementFacture entity.
 */
@SuppressWarnings("unused")
@Repository
public interface TraitementFactureRepository extends JpaRepository<TraitementFacture, Long> {
 
    @Query(value = "SELECT tf FROM TraitementFacture tf WHERE tf.factureIndividuel.id=:factureIndividuelId")
    Page<TraitementFacture> findTraitementsByFactureIndivId(Pageable pageable ,@Param("factureIndividuelId") Long factureIndividuelId);

}
