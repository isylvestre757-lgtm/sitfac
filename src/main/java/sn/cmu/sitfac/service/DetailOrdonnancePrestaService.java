package sn.cmu.sitfac.service;

import sn.cmu.sitfac.domain.DetailOrdonnancePresta;
import sn.cmu.sitfac.repository.DetailOrdonnancePrestaRepository;
import sn.cmu.sitfac.service.dto.DetailOrdonnancePrestaDTO;
import sn.cmu.sitfac.service.mapper.DetailOrdonnancePrestaMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.LinkedList;
import java.util.stream.Collectors;

/**
 * Service Implementation for managing DetailOrdonnancePresta.
 */
@Service
@Transactional
public class DetailOrdonnancePrestaService {

    private final Logger log = LoggerFactory.getLogger(DetailOrdonnancePrestaService.class);

    private final DetailOrdonnancePrestaRepository detailOrdonnancePrestaRepository;

    private final DetailOrdonnancePrestaMapper detailOrdonnancePrestaMapper;

    public DetailOrdonnancePrestaService(DetailOrdonnancePrestaRepository detailOrdonnancePrestaRepository, DetailOrdonnancePrestaMapper detailOrdonnancePrestaMapper) {
        this.detailOrdonnancePrestaRepository = detailOrdonnancePrestaRepository;
        this.detailOrdonnancePrestaMapper = detailOrdonnancePrestaMapper;
    }

    /**
     * Save a detailOrdonnancePresta.
     *
     * @param detailOrdonnancePrestaDTO the entity to save
     * @return the persisted entity
     */
    public DetailOrdonnancePrestaDTO save(DetailOrdonnancePrestaDTO detailOrdonnancePrestaDTO) {
        log.debug("Request to save DetailOrdonnancePresta : {}", detailOrdonnancePrestaDTO);
        DetailOrdonnancePresta detailOrdonnancePresta = detailOrdonnancePrestaMapper.toEntity(detailOrdonnancePrestaDTO);
        detailOrdonnancePresta = detailOrdonnancePrestaRepository.save(detailOrdonnancePresta);
        return detailOrdonnancePrestaMapper.toDto(detailOrdonnancePresta);
    }

    /**
     * Get all the detailOrdonnancePrestas.
     *
     * @param pageable the pagination information
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<DetailOrdonnancePrestaDTO> findAll(Pageable pageable) {
        log.debug("Request to get all DetailOrdonnancePrestas");
        return detailOrdonnancePrestaRepository.findAll(pageable)
            .map(detailOrdonnancePrestaMapper::toDto);
    }


    /**
     * Get all the detailOrdonnanceMedics  By Numero
     *
     * @param pageable the pagination information
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public List<DetailOrdonnancePrestaDTO> findByNumeroOrdonnance(String numeroOrdonnance) {
        log.debug("Request to get all DetailOrdonnancePrestas");
        return detailOrdonnancePrestaRepository.findByNumeroOrdonnance(numeroOrdonnance).stream()
            .map(detailOrdonnancePrestaMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

    /**
     * Get all the detailOrdonnanceMedics  By ordonnanceId
     *
     * @param ordonnanceId
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public List<DetailOrdonnancePrestaDTO> findByOrdonnanceId(Long ordonnanceId) {
        log.debug("Request to get all DetailOrdonnancePrestas By ordonnanceId");
        return detailOrdonnancePrestaRepository.findByOrdonnanceId(ordonnanceId).stream()
            .map(detailOrdonnancePrestaMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }


    /**
     * Get one detailOrdonnancePresta by id.
     *
     * @param id the id of the entity
     * @return the entity
     */
    @Transactional(readOnly = true)
    public Optional<DetailOrdonnancePrestaDTO> findOne(Long id) {
        log.debug("Request to get DetailOrdonnancePresta : {}", id);
        return detailOrdonnancePrestaRepository.findById(id)
            .map(detailOrdonnancePrestaMapper::toDto);
    }

    /**
     * Delete the detailOrdonnancePresta by id.
     *
     * @param id the id of the entity
     */
    public void delete(Long id) {
        log.debug("Request to delete DetailOrdonnancePresta : {}", id);        detailOrdonnancePrestaRepository.deleteById(id);
    }
}
