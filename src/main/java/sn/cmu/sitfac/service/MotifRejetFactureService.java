package sn.cmu.sitfac.service;

import sn.cmu.sitfac.domain.MotifRejetFacture;
import sn.cmu.sitfac.repository.MotifRejetFactureRepository;
import sn.cmu.sitfac.service.dto.MotifRejetFactureDTO;
import sn.cmu.sitfac.service.mapper.MotifRejetFactureMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

/**
 * Service Implementation for managing MotifRejetFacture.
 */
@Service
@Transactional
public class MotifRejetFactureService {

    private final Logger log = LoggerFactory.getLogger(MotifRejetFactureService.class);

    private final MotifRejetFactureRepository motifRejetFactureRepository;

    private final MotifRejetFactureMapper motifRejetFactureMapper;

    public MotifRejetFactureService(MotifRejetFactureRepository motifRejetFactureRepository, MotifRejetFactureMapper motifRejetFactureMapper) {
        this.motifRejetFactureRepository = motifRejetFactureRepository;
        this.motifRejetFactureMapper = motifRejetFactureMapper;
    }

    /**
     * Save a motifRejetFacture.
     *
     * @param motifRejetFactureDTO the entity to save
     * @return the persisted entity
     */
    public MotifRejetFactureDTO save(MotifRejetFactureDTO motifRejetFactureDTO) {
        log.debug("Request to save MotifRejetFacture : {}", motifRejetFactureDTO);
        MotifRejetFacture motifRejetFacture = motifRejetFactureMapper.toEntity(motifRejetFactureDTO);
        motifRejetFacture = motifRejetFactureRepository.save(motifRejetFacture);
        return motifRejetFactureMapper.toDto(motifRejetFacture);
    }

    /**
     * Get all the motifRejetFactures.
     *
     * @param pageable the pagination information
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<MotifRejetFactureDTO> findAll(Pageable pageable) {
        log.debug("Request to get all MotifRejetFactures");
        return motifRejetFactureRepository.findAll(pageable)
            .map(motifRejetFactureMapper::toDto);
    }


    /**
     * Get one motifRejetFacture by id.
     *
     * @param id the id of the entity
     * @return the entity
     */
    @Transactional(readOnly = true)
    public Optional<MotifRejetFactureDTO> findOne(Long id) {
        log.debug("Request to get MotifRejetFacture : {}", id);
        return motifRejetFactureRepository.findById(id)
            .map(motifRejetFactureMapper::toDto);
    }

    /**
     * Delete the motifRejetFacture by id.
     *
     * @param id the id of the entity
     */
    public void delete(Long id) {
        log.debug("Request to delete MotifRejetFacture : {}", id);        motifRejetFactureRepository.deleteById(id);
    }
}
