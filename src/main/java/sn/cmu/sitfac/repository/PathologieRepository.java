package sn.cmu.sitfac.repository;

import sn.cmu.sitfac.domain.Pathologie;

import java.util.List;

import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;


/**
 * Spring Data  repository for the Pathologie entity.
 */
@SuppressWarnings("unused")
@Repository
public interface PathologieRepository extends JpaRepository<Pathologie, Long> {
    @Query("SELECT p FROM Pathologie p WHERE p.libelle like ?1")
    public List<Pathologie> getPathologiesByLibelle(String libelle);
}
