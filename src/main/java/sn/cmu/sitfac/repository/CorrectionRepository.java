package sn.cmu.sitfac.repository;

import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;
import sn.cmu.sitfac.domain.Correction;

/**
 * Spring Data JPA repository for the Correction entity.
 */
@SuppressWarnings("unused")
@Repository
public interface CorrectionRepository extends JpaRepository<Correction, Long> {}
