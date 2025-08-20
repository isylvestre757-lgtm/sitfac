package sn.cmu.sitfac.service;

import sn.cmu.sitfac.domain.OrdonnanceTraitement;
import sn.cmu.sitfac.repository.OrdonnanceTraitementRepository;
import sn.cmu.sitfac.service.dto.MontantsTotauxFactureIndivDto;
import sn.cmu.sitfac.service.dto.OrdonnanceTraitementDTO;
import sn.cmu.sitfac.service.dto.SuiviActesFactureIndivDto;
import sn.cmu.sitfac.service.mapper.OrdonnanceTraitementMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

/**
 * Service Implementation for managing OrdonnanceTraitement.
 */
@Service
@Transactional
public class OrdonnanceTraitementService {

    private final Logger log = LoggerFactory.getLogger(OrdonnanceTraitementService.class);

    private final OrdonnanceTraitementRepository ordonnanceTraitementRepository;

    private final OrdonnanceTraitementMapper ordonnanceTraitementMapper;

    public OrdonnanceTraitementService(OrdonnanceTraitementRepository ordonnanceTraitementRepository, OrdonnanceTraitementMapper ordonnanceTraitementMapper) {
        this.ordonnanceTraitementRepository = ordonnanceTraitementRepository;
        this.ordonnanceTraitementMapper = ordonnanceTraitementMapper;
    }

    /**
     * Save a ordonnanceTraitement.
     *
     * @param ordonnanceTraitementDTO the entity to save
     * @return the persisted entity
     */
    public OrdonnanceTraitementDTO save(OrdonnanceTraitementDTO ordonnanceTraitementDTO) {
        log.debug("Request to save OrdonnanceTraitement : {}", ordonnanceTraitementDTO);
        OrdonnanceTraitement ordonnanceTraitement = ordonnanceTraitementMapper.toEntity(ordonnanceTraitementDTO);
        ordonnanceTraitement = ordonnanceTraitementRepository.save(ordonnanceTraitement);
        return ordonnanceTraitementMapper.toDto(ordonnanceTraitement);
    }

    /**
     * Get all the ordonnanceTraitements.
     *
     * @param pageable the pagination information
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<OrdonnanceTraitementDTO> findAll(Pageable pageable) {
        log.debug("Request to get all OrdonnanceTraitements");
        return ordonnanceTraitementRepository.findAll(pageable)
            .map(ordonnanceTraitementMapper::toDto);
    }
    
    /**
     * Get all the ordonnanceTraitements.
     *
     * @param pageable the pagination information
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<OrdonnanceTraitementDTO> findAllByOrdonnanceId(Long ordonnanceId,Pageable pageable) {
        log.debug("Request to get all OrdonnanceTraitements");
        return ordonnanceTraitementRepository.findAllByOrdonnanceId(ordonnanceId,pageable)
            .map(ordonnanceTraitementMapper::toDto);
    }


    /**
     * Get one ordonnanceTraitement by id.
     *
     * @param id the id of the entity
     * @return the entity
     */
    @Transactional(readOnly = true)
    public Optional<OrdonnanceTraitementDTO> findOne(Long id) {
        log.debug("Request to get OrdonnanceTraitement : {}", id);
        return ordonnanceTraitementRepository.findById(id)
            .map(ordonnanceTraitementMapper::toDto);
    }

    /**
     * Delete the ordonnanceTraitement by id.
     *
     * @param id the id of the entity
     */
    public void delete(Long id) {
        log.debug("Request to delete OrdonnanceTraitement : {}", id);        ordonnanceTraitementRepository.deleteById(id);
    }

    /**
     * Get all the SuiviActesFactureIndivDto By structureId,dateDebut,dateFin,idsPersonnePhysique,telAccompagnant,typePiece,piece,prestataire,natureFacture,etat,serviceTraitant,pageable.
     *
     * @param structureId,dateDebut,dateFin,idsPersonnePhysique,telAccompagnant,typePiece,piece,prestataire,natureFacture,etat,serviceTraitant,pageable
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public List<Long> getListeOrdonnanceTraitrement(Long structureId, Instant dateDebut, Instant dateFin, List<Long> idsPersonnePhysique, String telAccompagnant, String typePiece, String piece, Long prestataire, String natureFacture, String etat, String serviceTraitant, Pageable pageable) {
        log.debug("Request to get Ids of OrdonnanceTraitement By criteres ");
        return ordonnanceTraitementRepository.getListeOrdonnanceTraitrement(structureId, dateDebut, dateFin, idsPersonnePhysique, telAccompagnant, typePiece, piece, prestataire, natureFacture, etat, serviceTraitant, pageable);
    }

    /**
     * Get all the SuiviActesFactureIndivDto By structureId,dateDebut,dateFin,idsPersonnePhysique,telAccompagnant,typePiece,piece,prestataire,natureFacture,etat,serviceTraitant,pageable.
     *
     * @param structureId,dateDebut,dateFin,idsPersonnePhysique,telAccompagnant,typePiece,piece,prestataire,natureFacture,etat,serviceTraitant,pageable
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public List<Long> getListeOrdonnanceTraitrement(Long structureId, Instant dateDebut, Instant dateFin, List<Long> idsPersonnePhysique, String telAccompagnant, String typePiece, String piece, Long prestataire, String natureFacture, String etat, String serviceTraitant) {
        log.debug("Request to get All Ids of OrdonnanceTraitement By criteres ");
        return ordonnanceTraitementRepository.getListeOrdonnanceTraitrement(structureId, dateDebut, dateFin, idsPersonnePhysique, telAccompagnant, typePiece, piece, prestataire, natureFacture, etat, serviceTraitant);
    }


    /**
     * Get all the SuiviActesFactureIndivDto By structureId,dateDebut,dateFin,idsPersonnePhysique,telAccompagnant,typePiece,piece,prestataire,natureFacture,etat,serviceTraitant,pageable.
     *
     * @param structureId,dateDebut,dateFin,idsPersonnePhysique,telAccompagnant,typePiece,piece,prestataire,natureFacture,etat,serviceTraitant,pageable
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<SuiviActesFactureIndivDto> suiviActes(List<Long> ids, Pageable pageable) {
        log.debug("Request to get All of OrdonnanceTraitement By structure and mot-cles");
        return ordonnanceTraitementRepository.suiviActes(ids, pageable);
    }

    /**
     * Get the MntTotal By structureId,dateDebut,dateFin,idsPersonnePhysique,telAccompagnant,typePiece,piece,prestataire,natureFacture,etat,serviceTraitant,pageable.
     *
     * @param structureId,dateDebut,dateFin,idsPersonnePhysique,telAccompagnant,typePiece,piece,prestataire,natureFacture,etat,serviceTraitant,pageable
     * @return MntTotal
     */
    public MontantsTotauxFactureIndivDto suiviActes(List<Long> ids) {
        log.debug("Request to get MntTotal of OrdonnanceTraitement By CRITERES");        
        return ordonnanceTraitementRepository.suiviActes(ids);
    }
}
