package sn.cmu.sitfac.service;

import sn.cmu.sitfac.domain.FactureGlobaleRejet;
import sn.cmu.sitfac.repository.FactureGlobaleRejetRepository;
import sn.cmu.sitfac.service.dto.FactureGlobaleRejetDTO;
import sn.cmu.sitfac.service.mapper.FactureGlobaleRejetMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

/**
 * Service Implementation for managing FactureGlobaleRejet.
 */
@Service
@Transactional
public class FactureGlobaleRejetService {

    private final Logger log = LoggerFactory.getLogger(FactureGlobaleRejetService.class);

    private final FactureGlobaleRejetRepository factureGlobaleRejetRepository;

    private final FactureGlobaleRejetMapper factureGlobaleRejetMapper;

    public FactureGlobaleRejetService(FactureGlobaleRejetRepository factureGlobaleRejetRepository, FactureGlobaleRejetMapper factureGlobaleRejetMapper) {
        this.factureGlobaleRejetRepository = factureGlobaleRejetRepository;
        this.factureGlobaleRejetMapper = factureGlobaleRejetMapper;
    }

    /**
     * Save a factureGlobaleRejet.
     *
     * @param factureGlobaleRejetDTO the entity to save
     * @return the persisted entity
     */
    public FactureGlobaleRejetDTO save(FactureGlobaleRejetDTO factureGlobaleRejetDTO) {
        log.debug("Request to save FactureGlobaleRejet : {}", factureGlobaleRejetDTO);
        FactureGlobaleRejet factureGlobaleRejet = factureGlobaleRejetMapper.toEntity(factureGlobaleRejetDTO);
        factureGlobaleRejet = factureGlobaleRejetRepository.save(factureGlobaleRejet);
        return factureGlobaleRejetMapper.toDto(factureGlobaleRejet);
    }

    /**
     * Get all the factureGlobaleRejets.
     *
     * @param pageable the pagination information
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<FactureGlobaleRejetDTO> findAll(Pageable pageable) {
        log.debug("Request to get all FactureGlobaleRejets");
        return factureGlobaleRejetRepository.findAll(pageable)
            .map(factureGlobaleRejetMapper::toDto);
    }


    /**
     * Get one factureGlobaleRejet by id.
     *
     * @param id the id of the entity
     * @return the entity
     */
    @Transactional(readOnly = true)
    public Optional<FactureGlobaleRejetDTO> findOne(Long id) {
        log.debug("Request to get FactureGlobaleRejet : {}", id);
        return factureGlobaleRejetRepository.findById(id)
            .map(factureGlobaleRejetMapper::toDto);
    }

    
    /**
     * Get one factureGlobale by id.
     *
     * @param id the id of the entity
     * @return the entity
     */
    @Transactional(readOnly = true)
    public Optional<FactureGlobaleRejetDTO> findByfactureGlobaleId(Long id) {
        log.debug("Request to get FactureGlobaleRejet : {}", id);
        return factureGlobaleRejetRepository.findByfactureGlobaleId(id)
            .map(factureGlobaleRejetMapper::toDto);
    }

    /**
     * Delete the factureGlobaleRejet by id.
     *
     * @param id the id of the entity
     */
    public void delete(Long id) {
        log.debug("Request to delete FactureGlobaleRejet : {}", id);        factureGlobaleRejetRepository.deleteById(id);
    }
}
