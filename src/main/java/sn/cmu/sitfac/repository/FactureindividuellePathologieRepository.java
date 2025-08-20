package sn.cmu.sitfac.repository;

import sn.cmu.sitfac.domain.FactureindividuellePathologie;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;


/**
 * Spring Data  repository for the FactureindividuellePathologie entity.
 */
@SuppressWarnings("unused")
@Repository
public interface FactureindividuellePathologieRepository extends JpaRepository<FactureindividuellePathologie, Long> {

}
