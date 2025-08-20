package sn.cmu.sitfac.repository;

import sn.cmu.sitfac.domain.DetailOrdonnance;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;


/**
 * Spring Data  repository for the DetailOrdonnance entity.
 */
@SuppressWarnings("unused")
@Repository
public interface DetailOrdonnanceRepository extends JpaRepository<DetailOrdonnance, Long> {

}
