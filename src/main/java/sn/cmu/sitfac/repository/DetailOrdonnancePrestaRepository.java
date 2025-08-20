package sn.cmu.sitfac.repository;

import sn.cmu.sitfac.domain.DetailOrdonnancePresta;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;
import java.util.List;

/**
 * Spring Data  repository for the DetailOrdonnancePresta entity.
 */
@SuppressWarnings("unused")
@Repository
public interface DetailOrdonnancePrestaRepository extends JpaRepository<DetailOrdonnancePresta, Long> {

    @Query("SELECT dom FROM DetailOrdonnancePresta dom WHERE dom.ordonnance.numero= ?1")
    public List<DetailOrdonnancePresta> findByNumeroOrdonnance(String numeroOrdonnance);

    @Query("SELECT dom FROM DetailOrdonnancePresta dom WHERE dom.ordonnance.id = ?1")
    public List<DetailOrdonnancePresta> findByOrdonnanceId(Long ordonnanceId);
}
