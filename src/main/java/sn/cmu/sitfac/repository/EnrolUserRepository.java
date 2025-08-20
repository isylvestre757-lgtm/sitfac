package sn.cmu.sitfac.repository;

import sn.cmu.sitfac.domain.EnrolUser;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;


/**
 * Spring Data  repository for the EnrolUser entity.
 */
@SuppressWarnings("unused")
@Repository
public interface EnrolUserRepository extends JpaRepository<EnrolUser, Long> {

}
