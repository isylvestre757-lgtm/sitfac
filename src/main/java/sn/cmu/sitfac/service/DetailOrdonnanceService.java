package sn.cmu.sitfac.service;

import sn.cmu.sitfac.domain.DetailOrdonnance;
import sn.cmu.sitfac.repository.DetailOrdonnanceRepository;
import sn.cmu.sitfac.service.dto.DetailOrdonnanceDTO;
import sn.cmu.sitfac.service.mapper.DetailOrdonnanceMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

/**
 * Service Implementation for managing DetailOrdonnance.
 */
@Service
@Transactional
public class DetailOrdonnanceService {

    private final Logger log = LoggerFactory.getLogger(DetailOrdonnanceService.class);

    private final DetailOrdonnanceRepository detailOrdonnanceRepository;

    private final DetailOrdonnanceMapper detailOrdonnanceMapper;

    public DetailOrdonnanceService(DetailOrdonnanceRepository detailOrdonnanceRepository, DetailOrdonnanceMapper detailOrdonnanceMapper) {
        this.detailOrdonnanceRepository = detailOrdonnanceRepository;
        this.detailOrdonnanceMapper = detailOrdonnanceMapper;
    }

    /**
     * Save a detailOrdonnance.
     *
     * @param detailOrdonnanceDTO the entity to save
     * @return the persisted entity
     */
    public DetailOrdonnanceDTO save(DetailOrdonnanceDTO detailOrdonnanceDTO) {
        log.debug("Request to save DetailOrdonnance : {}", detailOrdonnanceDTO);
        DetailOrdonnance detailOrdonnance = detailOrdonnanceMapper.toEntity(detailOrdonnanceDTO);
        detailOrdonnance = detailOrdonnanceRepository.save(detailOrdonnance);
        return detailOrdonnanceMapper.toDto(detailOrdonnance);
    }

    /**
     * Get all the detailOrdonnances.
     *
     * @param pageable the pagination information
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<DetailOrdonnanceDTO> findAll(Pageable pageable) {
        log.debug("Request to get all DetailOrdonnances");
        return detailOrdonnanceRepository.findAll(pageable)
            .map(detailOrdonnanceMapper::toDto);
    }


    /**
     * Get one detailOrdonnance by id.
     *
     * @param id the id of the entity
     * @return the entity
     */
    @Transactional(readOnly = true)
    public Optional<DetailOrdonnanceDTO> findOne(Long id) {
        log.debug("Request to get DetailOrdonnance : {}", id);
        return detailOrdonnanceRepository.findById(id)
            .map(detailOrdonnanceMapper::toDto);
    }

    /**
     * Delete the detailOrdonnance by id.
     *
     * @param id the id of the entity
     */
    public void delete(Long id) {
        log.debug("Request to delete DetailOrdonnance : {}", id);        detailOrdonnanceRepository.deleteById(id);
    }
}
