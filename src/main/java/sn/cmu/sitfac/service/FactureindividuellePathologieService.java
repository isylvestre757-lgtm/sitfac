package sn.cmu.sitfac.service;

import sn.cmu.sitfac.domain.FactureindividuellePathologie;
import sn.cmu.sitfac.repository.FactureindividuellePathologieRepository;
import sn.cmu.sitfac.service.dto.FactureindividuellePathologieDTO;
import sn.cmu.sitfac.service.mapper.FactureindividuellePathologieMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

/**
 * Service Implementation for managing FactureindividuellePathologie.
 */
@Service
@Transactional
public class FactureindividuellePathologieService {

    private final Logger log = LoggerFactory.getLogger(FactureindividuellePathologieService.class);

    private final FactureindividuellePathologieRepository factureindividuellePathologieRepository;

    private final FactureindividuellePathologieMapper factureindividuellePathologieMapper;

    public FactureindividuellePathologieService(FactureindividuellePathologieRepository factureindividuellePathologieRepository, FactureindividuellePathologieMapper factureindividuellePathologieMapper) {
        this.factureindividuellePathologieRepository = factureindividuellePathologieRepository;
        this.factureindividuellePathologieMapper = factureindividuellePathologieMapper;
    }

    /**
     * Save a factureindividuellePathologie.
     *
     * @param factureindividuellePathologieDTO the entity to save
     * @return the persisted entity
     */
    public FactureindividuellePathologieDTO save(FactureindividuellePathologieDTO factureindividuellePathologieDTO) {
        log.debug("Request to save FactureindividuellePathologie : {}", factureindividuellePathologieDTO);
        FactureindividuellePathologie factureindividuellePathologie = factureindividuellePathologieMapper.toEntity(factureindividuellePathologieDTO);
        factureindividuellePathologie = factureindividuellePathologieRepository.save(factureindividuellePathologie);
        return factureindividuellePathologieMapper.toDto(factureindividuellePathologie);
    }

    /**
     * Get all the factureindividuellePathologies.
     *
     * @param pageable the pagination information
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<FactureindividuellePathologieDTO> findAll(Pageable pageable) {
        log.debug("Request to get all FactureindividuellePathologies");
        return factureindividuellePathologieRepository.findAll(pageable)
            .map(factureindividuellePathologieMapper::toDto);
    }


    /**
     * Get one factureindividuellePathologie by id.
     *
     * @param id the id of the entity
     * @return the entity
     */
    @Transactional(readOnly = true)
    public Optional<FactureindividuellePathologieDTO> findOne(Long id) {
        log.debug("Request to get FactureindividuellePathologie : {}", id);
        return factureindividuellePathologieRepository.findById(id)
            .map(factureindividuellePathologieMapper::toDto);
    }

    /**
     * Delete the factureindividuellePathologie by id.
     *
     * @param id the id of the entity
     */
    public void delete(Long id) {
        log.debug("Request to delete FactureindividuellePathologie : {}", id);        factureindividuellePathologieRepository.deleteById(id);
    }
}
