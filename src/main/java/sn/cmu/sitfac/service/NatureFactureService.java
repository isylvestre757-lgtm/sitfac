package sn.cmu.sitfac.service;

import sn.cmu.sitfac.domain.NatureFacture;
import sn.cmu.sitfac.repository.NatureFactureRepository;
import sn.cmu.sitfac.service.dto.NatureFactureDTO;
import sn.cmu.sitfac.service.mapper.NatureFactureMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

/**
 * Service Implementation for managing NatureFacture.
 */
@Service
@Transactional
public class NatureFactureService {

    private final Logger log = LoggerFactory.getLogger(NatureFactureService.class);

    private final NatureFactureRepository natureFactureRepository;

    private final NatureFactureMapper natureFactureMapper;

    public NatureFactureService(NatureFactureRepository natureFactureRepository, NatureFactureMapper natureFactureMapper) {
        this.natureFactureRepository = natureFactureRepository;
        this.natureFactureMapper = natureFactureMapper;
    }

    /**
     * Save a natureFacture.
     *
     * @param natureFactureDTO the entity to save
     * @return the persisted entity
     */
    public NatureFactureDTO save(NatureFactureDTO natureFactureDTO) {
        log.debug("Request to save NatureFacture : {}", natureFactureDTO);
        NatureFacture natureFacture = natureFactureMapper.toEntity(natureFactureDTO);
        natureFacture = natureFactureRepository.save(natureFacture);
        return natureFactureMapper.toDto(natureFacture);
    }

    /**
     * Get all the natureFactures.
     *
     * @param pageable the pagination information
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<NatureFactureDTO> findAll(Pageable pageable) {
        log.debug("Request to get all NatureFactures");
        return natureFactureRepository.findAll(pageable)
            .map(natureFactureMapper::toDto);
    }


    /**
     * Get one natureFacture by id.
     *
     * @param id the id of the entity
     * @return the entity
     */
    @Transactional(readOnly = true)
    public Optional<NatureFactureDTO> findOne(Long id) {
        log.debug("Request to get NatureFacture : {}", id);
        return natureFactureRepository.findById(id)
            .map(natureFactureMapper::toDto);
    }

    /**
     * Delete the natureFacture by id.
     *
     * @param id the id of the entity
     */
    public void delete(Long id) {
        log.debug("Request to delete NatureFacture : {}", id);        natureFactureRepository.deleteById(id);
    }
}
