package sn.cmu.sitfac.service;

import sn.cmu.sitfac.domain.DetailOrdonnanceMedic;
import sn.cmu.sitfac.repository.DetailOrdonnanceMedicRepository;
import sn.cmu.sitfac.service.dto.DetailOrdonnanceMedicDTO;
import sn.cmu.sitfac.service.mapper.DetailOrdonnanceMedicMapper;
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
 * Service Implementation for managing DetailOrdonnanceMedic.
 */
@Service
@Transactional
public class DetailOrdonnanceMedicService {

    private final Logger log = LoggerFactory.getLogger(DetailOrdonnanceMedicService.class);

    private final DetailOrdonnanceMedicRepository detailOrdonnanceMedicRepository;

    private final DetailOrdonnanceMedicMapper detailOrdonnanceMedicMapper;

    public DetailOrdonnanceMedicService(DetailOrdonnanceMedicRepository detailOrdonnanceMedicRepository, DetailOrdonnanceMedicMapper detailOrdonnanceMedicMapper) {
        this.detailOrdonnanceMedicRepository = detailOrdonnanceMedicRepository;
        this.detailOrdonnanceMedicMapper = detailOrdonnanceMedicMapper;
    }

    /**
     * Save a detailOrdonnanceMedic.
     *
     * @param detailOrdonnanceMedicDTO the entity to save
     * @return the persisted entity
     */
    public DetailOrdonnanceMedicDTO save(DetailOrdonnanceMedicDTO detailOrdonnanceMedicDTO) {
        log.debug("Request to save DetailOrdonnanceMedic : {}", detailOrdonnanceMedicDTO);
        DetailOrdonnanceMedic detailOrdonnanceMedic = detailOrdonnanceMedicMapper.toEntity(detailOrdonnanceMedicDTO);
        detailOrdonnanceMedic = detailOrdonnanceMedicRepository.save(detailOrdonnanceMedic);
        return detailOrdonnanceMedicMapper.toDto(detailOrdonnanceMedic);
    }

    /**
     * Get all the detailOrdonnanceMedics.
     *
     * @param pageable the pagination information
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<DetailOrdonnanceMedicDTO> findAll(Pageable pageable) {
        log.debug("Request to get all DetailOrdonnanceMedics");
        return detailOrdonnanceMedicRepository.findAll(pageable)
            .map(detailOrdonnanceMedicMapper::toDto);
    }

    /**
     * Get all the detailOrdonnanceMedics  By Numero
     *
     * @param pageable the pagination information
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public List<DetailOrdonnanceMedicDTO> findByNumeroOrdonnance(String numeroOrdonnance) {
        log.debug("Request to get all DetailOrdonnanceMedics");
        return detailOrdonnanceMedicRepository.findByNumeroOrdonnance(numeroOrdonnance).stream()
            .map(detailOrdonnanceMedicMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

    /**
     * Get all the detailOrdonnanceMedics  By ordonnanceId
     *
     * @param ordonnanceId
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public List<DetailOrdonnanceMedicDTO> findByOrdonnanceId(Long ordonnanceId) {
        log.debug("Request to get all DetailOrdonnanceMedics By ordonnanceId");
        return detailOrdonnanceMedicRepository.findByOrdonnanceId(ordonnanceId).stream()
            .map(detailOrdonnanceMedicMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }


    /**
     * Get one detailOrdonnanceMedic by id.
     *
     * @param id the id of the entity
     * @return the entity
     */
    @Transactional(readOnly = true)
    public Optional<DetailOrdonnanceMedicDTO> findOne(Long id) {
        log.debug("Request to get DetailOrdonnanceMedic : {}", id);
        return detailOrdonnanceMedicRepository.findById(id)
            .map(detailOrdonnanceMedicMapper::toDto);
    }

    /**
     * Delete the detailOrdonnanceMedic by id.
     *
     * @param id the id of the entity
     */
    public void delete(Long id) {
        log.debug("Request to delete DetailOrdonnanceMedic : {}", id);        detailOrdonnanceMedicRepository.deleteById(id);
    }
}
