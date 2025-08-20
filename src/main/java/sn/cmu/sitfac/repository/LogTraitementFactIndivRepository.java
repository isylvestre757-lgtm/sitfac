package sn.cmu.sitfac.repository;

import sn.cmu.sitfac.domain.LogTraitementFactIndiv;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;


/**
 * Spring Data  repository for the LogTraitementFactIndiv entity.
 */
@SuppressWarnings("unused")
@Repository
public interface LogTraitementFactIndivRepository extends JpaRepository<LogTraitementFactIndiv, Long> {

}
