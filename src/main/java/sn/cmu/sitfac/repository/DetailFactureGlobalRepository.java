package sn.cmu.sitfac.repository;

import sn.cmu.sitfac.domain.DetailFactureGlobal;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data repository for the DetailFactureGlobal entity.
 */
@SuppressWarnings("unused")
@Repository
public interface DetailFactureGlobalRepository extends JpaRepository<DetailFactureGlobal, Long> {

	@Query(value = "SELECT df FROM DetailFactureGlobal df WHERE df.factureGlobale.id=:factureGlobaleId AND df.factureIndividuel.id=:factureIndividuelId")
	Optional<DetailFactureGlobal> findOneByParams(@Param("factureGlobaleId") Long factureGlobaleId,
			@Param("factureIndividuelId") Long factureIndividuelId);

	@Query(value = "SELECT df FROM DetailFactureGlobal df WHERE df.factureGlobale.etat<>'REJETE' AND df.factureIndividuel.id=:factureIndividuelId")
	List<DetailFactureGlobal> findByFactureIndividuel(@Param("factureIndividuelId") Long factureIndividuelId);

	// pour udam
	@Query(value = "SELECT df FROM DetailFactureGlobal df WHERE df.factureGlobale.etat<>'REJETE' AND df.factureIndividuel.id=:factureIndividuelId")
	List<DetailFactureGlobal> findByFactureIndividuelUdam(@Param("factureIndividuelId") Long factureIndividuelId);

	/////////////////////////////

	@Query(value = "SELECT COUNT(*) FROM DetailFactureGlobal dfg WHERE dfg.factureIndividuel.etat='REJETE' and dfg.factureGlobale.id=:factureGlobaleId")
	Long findTotalFactureIndivRejetee(@Param("factureGlobaleId") Long factureGlobaleId);

	@Query(value = "SELECT df FROM DetailFactureGlobal df WHERE df.factureIndividuel.id IN :factureIndivIds GROUP BY df.factureGlobale.id")
	List<DetailFactureGlobal> findAllFactureGlobalesByFactureIndivs(
			@Param("factureIndivIds") List<Long> factureIndivIds);
}
