package sn.cmu.sitfac.repository;

import sn.cmu.sitfac.domain.FactureGlobaleRejet;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import org.springframework.data.repository.query.Param;

/**
 * Spring Data  repository for the FactureGlobaleRejet entity.
 */
@SuppressWarnings("unused")
@Repository
public interface FactureGlobaleRejetRepository extends JpaRepository<FactureGlobaleRejet, Long> {

    @Query(value = "SELECT fgr FROM FactureGlobaleRejet fgr WHERE fgr.factureGlobale.id=:id" )
    Optional<FactureGlobaleRejet> findByfactureGlobaleId(@Param("id") Long id);
}
