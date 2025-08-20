package sn.cmu.sitfac.repository;

import sn.cmu.sitfac.domain.DetailOrdonnanceMedic;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;
import java.util.List;


/**
 * Spring Data  repository for the DetailOrdonnanceMedic entity.
 */
@SuppressWarnings("unused")
@Repository
public interface DetailOrdonnanceMedicRepository extends JpaRepository<DetailOrdonnanceMedic, Long> {

    @Query("SELECT dom FROM DetailOrdonnanceMedic dom WHERE dom.ordonnance.numero= ?1")
    public List<DetailOrdonnanceMedic> findByNumeroOrdonnance(String numeroOrdonnance);

    @Query("SELECT dom FROM DetailOrdonnanceMedic dom WHERE dom.ordonnance.id= ?1")
    public List<DetailOrdonnanceMedic> findByOrdonnanceId(Long ordonnanceId);
}
