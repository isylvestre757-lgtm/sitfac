package sn.cmu.sitfac.repository;

import sn.cmu.sitfac.domain.TypeClient;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;


/**
 * Spring Data  repository for the TypeClient entity.
 */
@SuppressWarnings("unused")
@Repository
public interface TypeClientRepository extends JpaRepository<TypeClient, Long> {

}
