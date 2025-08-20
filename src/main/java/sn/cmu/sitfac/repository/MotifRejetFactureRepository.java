package sn.cmu.sitfac.repository;

import sn.cmu.sitfac.domain.MotifRejetFacture;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;


/**
 * Spring Data  repository for the MotifRejetFacture entity.
 */
@SuppressWarnings("unused")
@Repository
public interface MotifRejetFactureRepository extends JpaRepository<MotifRejetFacture, Long> {

}
