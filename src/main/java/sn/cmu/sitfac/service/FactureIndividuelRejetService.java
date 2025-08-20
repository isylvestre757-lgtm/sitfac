package sn.cmu.sitfac.service;

import sn.cmu.sitfac.domain.FactureIndividuelRejet;
import sn.cmu.sitfac.repository.FactureIndividuelRejetRepository;
import sn.cmu.sitfac.service.dto.FactureIndividuelRejetDTO;
import sn.cmu.sitfac.service.mapper.FactureIndividuelRejetMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

/**
 * Service Implementation for managing FactureIndividuelRejet.
 */
@Service
@Transactional
public class FactureIndividuelRejetService {

    private final Logger log = LoggerFactory.getLogger(FactureIndividuelRejetService.class);

    private final FactureIndividuelRejetRepository factureIndividuelRejetRepository;

    private final FactureIndividuelRejetMapper factureIndividuelRejetMapper;

    public FactureIndividuelRejetService(FactureIndividuelRejetRepository factureIndividuelRejetRepository, FactureIndividuelRejetMapper factureIndividuelRejetMapper) {
        this.factureIndividuelRejetRepository = factureIndividuelRejetRepository;
        this.factureIndividuelRejetMapper = factureIndividuelRejetMapper;
    }

    /**
     * Save a factureIndividuelRejet.
     *
     * @param factureIndividuelRejetDTO the entity to save
     * @return the persisted entity
     */
    public FactureIndividuelRejetDTO save(FactureIndividuelRejetDTO factureIndividuelRejetDTO) {
        log.debug("Request to save FactureIndividuelRejet : {}", factureIndividuelRejetDTO);
        FactureIndividuelRejet factureIndividuelRejet = factureIndividuelRejetMapper.toEntity(factureIndividuelRejetDTO);
        factureIndividuelRejet = factureIndividuelRejetRepository.save(factureIndividuelRejet);
        return factureIndividuelRejetMapper.toDto(factureIndividuelRejet);
    }

    /**
     * Get all the factureIndividuelRejets.
     *
     * @param pageable the pagination information
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<FactureIndividuelRejetDTO> findAll(Pageable pageable) {
        log.debug("Request to get all FactureIndividuelRejets");
        return factureIndividuelRejetRepository.findAll(pageable)
            .map(factureIndividuelRejetMapper::toDto);
    }


    /**
     * Get one factureIndividuelRejet by id.
     *
     * @param id the id of the entity
     * @return the entity
     */
    @Transactional(readOnly = true)
    public Optional<FactureIndividuelRejetDTO> findOne(Long id) {
        log.debug("Request to get FactureIndividuelRejet : {}", id);
        return factureIndividuelRejetRepository.findById(id)
            .map(factureIndividuelRejetMapper::toDto);
    }

    /**
     * Delete the factureIndividuelRejet by id.
     *
     * @param id the id of the entity
     */
    public void delete(Long id) {
        log.debug("Request to delete FactureIndividuelRejet : {}", id);        factureIndividuelRejetRepository.deleteById(id);
    }
}
