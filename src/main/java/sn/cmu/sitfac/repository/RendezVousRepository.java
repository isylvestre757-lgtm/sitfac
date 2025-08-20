package sn.cmu.sitfac.repository;

import sn.cmu.sitfac.domain.RendezVous;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;


/**
 * Spring Data  repository for the RendezVous entity.
 */
@SuppressWarnings("unused")
@Repository
public interface RendezVousRepository extends JpaRepository<RendezVous, Long> {
    @Query("SELECT rv FROM RendezVous rv  WHERE rv.recipientCode=:codeStructure and rv.preferredDay>=:dateDebutRv and rv.preferredDay<=:dateFinRv and (:motCles is null or rv.beneficiaireCode=:motCles)")
    public Page<RendezVous> findByCodeStructure(@Param("codeStructure") String codeStructure, @Param("motCles") String motCles, @Param("dateDebutRv") LocalDate dateDebutRv, @Param("dateFinRv") LocalDate dateFinRv, @Param("pageable") Pageable pageable);
    //
    @Query("SELECT rv FROM RendezVous rv  WHERE rv.beneficiaireCode=:codeBeneficiaire")
    public List<RendezVous> findByCodeBeneficiaire(@Param("codeBeneficiaire") String codeBeneficiaire);
}
