package sn.cmu.sitfac.repository;

import sn.cmu.sitfac.domain.FactureIndividuelRejet;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;


/**
 * Spring Data  repository for the FactureIndividuelRejet entity.
 */
@SuppressWarnings("unused")
@Repository
public interface FactureIndividuelRejetRepository extends JpaRepository<FactureIndividuelRejet, Long> {

}
