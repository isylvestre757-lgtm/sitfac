package sn.cmu.sitfac.service;

import sn.cmu.sitfac.domain.DetailFactureGlobal;
import sn.cmu.sitfac.repository.DetailFactureGlobalRepository;
import sn.cmu.sitfac.service.dto.DetailFactureGlobalDTO;
import sn.cmu.sitfac.service.mapper.DetailFactureGlobalMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

import java.util.Collections;
import java.util.LinkedList;
import java.util.stream.Collectors;

/**
 * Service Implementation for managing DetailFactureGlobal.
 */
@Service
@Transactional
public class DetailFactureGlobalService {

    private final Logger log = LoggerFactory.getLogger(DetailFactureGlobalService.class);

    private final DetailFactureGlobalRepository detailFactureGlobalRepository;

    private final DetailFactureGlobalMapper detailFactureGlobalMapper;

    public DetailFactureGlobalService(DetailFactureGlobalRepository detailFactureGlobalRepository,
            DetailFactureGlobalMapper detailFactureGlobalMapper) {
        this.detailFactureGlobalRepository = detailFactureGlobalRepository;
        this.detailFactureGlobalMapper = detailFactureGlobalMapper;
    }

    /**
     * Save a detailFactureGlobal.
     *
     * @param detailFactureGlobalDTO the entity to save
     * @return the persisted entity
     */
    public DetailFactureGlobalDTO save(DetailFactureGlobalDTO detailFactureGlobalDTO) {
        log.debug("Request to save DetailFactureGlobal : {}", detailFactureGlobalDTO);
        DetailFactureGlobal detailFactureGlobal = detailFactureGlobalMapper.toEntity(detailFactureGlobalDTO);
        detailFactureGlobal = detailFactureGlobalRepository.save(detailFactureGlobal);
        return detailFactureGlobalMapper.toDto(detailFactureGlobal);
    }

    /**
     * Get all the detailFactureGlobals.
     *
     * @param pageable the pagination information
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<DetailFactureGlobalDTO> findAll(Pageable pageable) {
        log.debug("Request to get all DetailFactureGlobals");
        return detailFactureGlobalRepository.findAll(pageable)
                .map(detailFactureGlobalMapper::toDto);
    }

    /**
     * Get one detailFactureGlobal by id.
     *
     * @param id the id of the entity
     * @return the entity
     */
    @Transactional(readOnly = true)
    public Optional<DetailFactureGlobalDTO> findOne(Long id) {
        log.debug("Request to get DetailFactureGlobal : {}", id);
        return detailFactureGlobalRepository.findById(id)
                .map(detailFactureGlobalMapper::toDto);
    }

    /**
     * Delete the detailFactureGlobal by id.
     *
     * @param id the id of the entity
     */
    public void delete(Long id) {
        log.debug("Request to delete DetailFactureGlobal : {}", id);
        detailFactureGlobalRepository.deleteById(id);
    }

    /**
     * Get one detailFactureGlobal by id.
     *
     * @param id the id of the entity
     * @return the entity
     */
    @Transactional(readOnly = true)
    public Optional<DetailFactureGlobalDTO> findOneByParams(Long factureGlobaleId, Long factureIndividuelId) {
        log.debug("Request to get DetailFactureGlobal : {}", factureGlobaleId);
        return detailFactureGlobalRepository.findOneByParams(factureGlobaleId, factureIndividuelId)
                .map(detailFactureGlobalMapper::toDto);
    }

    /**
     * Get one detailFactureGlobal by factureIndividuelId.
     *
     * @param factureIndividuelId the id of the factureIndividuel
     * @return the entity
     */
    @Transactional(readOnly = true)
    public List<DetailFactureGlobalDTO> findByFactureIndividuel(Long factureIndividuelId) {
        log.debug("Request to get DetailFactureGlobal : {}", factureIndividuelId);
        return detailFactureGlobalRepository.findByFactureIndividuel(factureIndividuelId).stream()
                .map(detailFactureGlobalMapper::toDto).collect(Collectors.toCollection(LinkedList::new));
    }

    ///// pour udam////////////////////

    /**
     * Get one detailFactureGlobal by factureIndividuelId.
     *
     * @param factureIndividuelId the id of the factureIndividuel
     * @return the entity
     */
    @Transactional(readOnly = true)
    public List<DetailFactureGlobalDTO> findByFactureIndividuelUdam(Long factureIndividuelId) {
        log.debug("Request to get DetailFactureGlobal : {}", factureIndividuelId);
        return detailFactureGlobalRepository.findByFactureIndividuelUdam(factureIndividuelId).stream()
                .map(detailFactureGlobalMapper::toDto).collect(Collectors.toCollection(LinkedList::new));
    }

    /////////////////////////////////////////////////////////
    public Long findTotalFactureIndivRejetee(Long factureGlobaleId) {
        return detailFactureGlobalRepository.findTotalFactureIndivRejetee(factureGlobaleId);
    }

    /**
     * Get all the detailFactureGlobal By FactureIndivs
     *
     * @param factureIndivIds
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public List<DetailFactureGlobalDTO> findAllFactureGlobalesByFactureIndivs(List<Long> factureIndivIds) {
        log.debug("Request to get all FactureGlobales By Criteres:{}",factureIndivIds);
        return detailFactureGlobalRepository.findAllFactureGlobalesByFactureIndivs(factureIndivIds).stream()
                .map(detailFactureGlobalMapper::toDto)
                .collect(Collectors.toCollection(LinkedList::new));
    }
}
