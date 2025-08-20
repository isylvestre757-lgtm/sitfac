package sn.cmu.sitfac.repository;

import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;
import sn.cmu.sitfac.domain.DetailFactureIndiv;

/**
 * Spring Data JPA repository for the DetailFactureIndiv entity.
 */
@SuppressWarnings("unused")
@Repository
public interface DetailFactureIndivRepository extends JpaRepository<DetailFactureIndiv, Long> {}
