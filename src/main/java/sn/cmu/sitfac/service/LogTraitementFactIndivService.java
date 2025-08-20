package sn.cmu.sitfac.service;

import sn.cmu.sitfac.domain.LogTraitementFactIndiv;
import sn.cmu.sitfac.repository.LogTraitementFactIndivRepository;
import sn.cmu.sitfac.service.dto.LogTraitementFactIndivDTO;
import sn.cmu.sitfac.service.mapper.LogTraitementFactIndivMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

/**
 * Service Implementation for managing LogTraitementFactIndiv.
 */
@Service
@Transactional
public class LogTraitementFactIndivService {

    private final Logger log = LoggerFactory.getLogger(LogTraitementFactIndivService.class);

    private final LogTraitementFactIndivRepository logTraitementFactIndivRepository;

    private final LogTraitementFactIndivMapper logTraitementFactIndivMapper;

    public LogTraitementFactIndivService(LogTraitementFactIndivRepository logTraitementFactIndivRepository, LogTraitementFactIndivMapper logTraitementFactIndivMapper) {
        this.logTraitementFactIndivRepository = logTraitementFactIndivRepository;
        this.logTraitementFactIndivMapper = logTraitementFactIndivMapper;
    }

    /**
     * Save a logTraitementFactIndiv.
     *
     * @param logTraitementFactIndivDTO the entity to save
     * @return the persisted entity
     */
    public LogTraitementFactIndivDTO save(LogTraitementFactIndivDTO logTraitementFactIndivDTO) {
        log.debug("Request to save LogTraitementFactIndiv : {}", logTraitementFactIndivDTO);
        LogTraitementFactIndiv logTraitementFactIndiv = logTraitementFactIndivMapper.toEntity(logTraitementFactIndivDTO);
        logTraitementFactIndiv = logTraitementFactIndivRepository.save(logTraitementFactIndiv);
        return logTraitementFactIndivMapper.toDto(logTraitementFactIndiv);
    }

    /**
     * Get all the logTraitementFactIndivs.
     *
     * @param pageable the pagination information
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<LogTraitementFactIndivDTO> findAll(Pageable pageable) {
        log.debug("Request to get all LogTraitementFactIndivs");
        return logTraitementFactIndivRepository.findAll(pageable)
            .map(logTraitementFactIndivMapper::toDto);
    }


    /**
     * Get one logTraitementFactIndiv by id.
     *
     * @param id the id of the entity
     * @return the entity
     */
    @Transactional(readOnly = true)
    public Optional<LogTraitementFactIndivDTO> findOne(Long id) {
        log.debug("Request to get LogTraitementFactIndiv : {}", id);
        return logTraitementFactIndivRepository.findById(id)
            .map(logTraitementFactIndivMapper::toDto);
    }

    /**
     * Delete the logTraitementFactIndiv by id.
     *
     * @param id the id of the entity
     */
    public void delete(Long id) {
        log.debug("Request to delete LogTraitementFactIndiv : {}", id);        logTraitementFactIndivRepository.deleteById(id);
    }
}
