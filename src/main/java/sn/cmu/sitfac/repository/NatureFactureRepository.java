package sn.cmu.sitfac.repository;

import sn.cmu.sitfac.domain.NatureFacture;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;


/**
 * Spring Data  repository for the NatureFacture entity.
 */
@SuppressWarnings("unused")
@Repository
public interface NatureFactureRepository extends JpaRepository<NatureFacture, Long> {

}
