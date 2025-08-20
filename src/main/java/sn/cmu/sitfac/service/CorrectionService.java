package sn.cmu.sitfac.service;

import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sn.cmu.sitfac.domain.Correction;
import sn.cmu.sitfac.repository.CorrectionRepository;
import sn.cmu.sitfac.service.dto.CorrectionDTO;
import sn.cmu.sitfac.service.mapper.CorrectionMapper;

/**
 * Service Implementation for managing {@link Correction}.
 */
@Service
@Transactional
public class CorrectionService {

    private final Logger log = LoggerFactory.getLogger(CorrectionService.class);

    private final CorrectionRepository correctionRepository;

    private final CorrectionMapper correctionMapper;

    public CorrectionService(CorrectionRepository correctionRepository, CorrectionMapper correctionMapper) {
        this.correctionRepository = correctionRepository;
        this.correctionMapper = correctionMapper;
    }

    /**
     * Save a correction.
     *
     * @param correctionDTO the entity to save.
     * @return the persisted entity.
     */
    public CorrectionDTO save(CorrectionDTO correctionDTO) {
        log.debug("Request to save Correction : {}", correctionDTO);
        Correction correction = correctionMapper.toEntity(correctionDTO);
        correction = correctionRepository.save(correction);
        return correctionMapper.toDto(correction);
    }

    /**
     * Update a correction.
     *
     * @param correctionDTO the entity to save.
     * @return the persisted entity.
     */
    public CorrectionDTO update(CorrectionDTO correctionDTO) {
        log.debug("Request to save Correction : {}", correctionDTO);
        Correction correction = correctionMapper.toEntity(correctionDTO);
        correction = correctionRepository.save(correction);
        return correctionMapper.toDto(correction);
    }

    /**
     * Partially update a correction.
     *
     * @param correctionDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<CorrectionDTO> partialUpdate(CorrectionDTO correctionDTO) {
        log.debug("Request to partially update Correction : {}", correctionDTO);

        return correctionRepository
            .findById(correctionDTO.getId())
            /* .map(existingCorrection -> {
                correctionMapper.partialUpdate(existingCorrection, correctionDTO);

                return existingCorrection;
            }) */
            .map(correctionRepository::save)
            .map(correctionMapper::toDto);
    }

    /**
     * Get all the corrections.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<CorrectionDTO> findAll(Pageable pageable) {
        log.debug("Request to get all Corrections");
        return correctionRepository.findAll(pageable).map(correctionMapper::toDto);
    }

    /**
     * Get one correction by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<CorrectionDTO> findOne(Long id) {
        log.debug("Request to get Correction : {}", id);
        return correctionRepository.findById(id).map(correctionMapper::toDto);
    }

    /**
     * Delete the correction by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        log.debug("Request to delete Correction : {}", id);
        correctionRepository.deleteById(id);
    }
}
