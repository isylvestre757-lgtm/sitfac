package sn.cmu.sitfac.service;

import sn.cmu.sitfac.domain.TraitementFacture;
import sn.cmu.sitfac.repository.TraitementFactureRepository;
import sn.cmu.sitfac.service.dto.TraitementFactureDTO;
import sn.cmu.sitfac.service.mapper.TraitementFactureMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

/**
 * Service Implementation for managing TraitementFacture.
 */
@Service
@Transactional
public class TraitementFactureService {

    private final Logger log = LoggerFactory.getLogger(TraitementFactureService.class);

    private final TraitementFactureRepository traitementFactureRepository;

    private final TraitementFactureMapper traitementFactureMapper;

    public TraitementFactureService(TraitementFactureRepository traitementFactureRepository, TraitementFactureMapper traitementFactureMapper) {
        this.traitementFactureRepository = traitementFactureRepository;
        this.traitementFactureMapper = traitementFactureMapper;
    }

    /**
     * Save a traitementFacture.
     *
     * @param traitementFactureDTO the entity to save
     * @return the persisted entity
     */
    public TraitementFactureDTO save(TraitementFactureDTO traitementFactureDTO) {
        log.debug("Request to save TraitementFacture : {}", traitementFactureDTO);
        TraitementFacture traitementFacture = traitementFactureMapper.toEntity(traitementFactureDTO);
        traitementFacture = traitementFactureRepository.save(traitementFacture);
        return traitementFactureMapper.toDto(traitementFacture);
    }

    /**
     * Get all the traitementFactures.
     *
     * @param pageable the pagination information
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<TraitementFactureDTO> findAll(Pageable pageable) {
        log.debug("Request to get all TraitementFactures");
        return traitementFactureRepository.findAll(pageable)
            .map(traitementFactureMapper::toDto);
    }


    /**
     * Get one traitementFacture by id.
     *
     * @param id the id of the entity
     * @return the entity
     */
    @Transactional(readOnly = true)
    public Optional<TraitementFactureDTO> findOne(Long id) {
        log.debug("Request to get TraitementFacture : {}", id);
        return traitementFactureRepository.findById(id)
            .map(traitementFactureMapper::toDto);
    }

    /**
     * Delete the traitementFacture by id.
     *
     * @param id the id of the entity
     */
    public void delete(Long id) {
        log.debug("Request to delete TraitementFacture : {}", id);        traitementFactureRepository.deleteById(id);
    }
    
     
    

    /**
     * Get all the traitementFactures.
     *
     * @param pageable the pagination information
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<TraitementFactureDTO> findTraitementsByFactureIndivId(Pageable pageable,Long factureIndividuelId) {
        log.debug("Request to get all TraitementFactures");
        return traitementFactureRepository.findTraitementsByFactureIndivId(pageable,factureIndividuelId)
            .map(traitementFactureMapper::toDto);
    }

}
