package sn.cmu.sitfac.service;

import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sn.cmu.sitfac.domain.DetailFactureIndiv;
import sn.cmu.sitfac.repository.DetailFactureIndivRepository;
import sn.cmu.sitfac.service.dto.DetailFactureIndivDTO;
import sn.cmu.sitfac.service.mapper.DetailFactureIndivMapper;

/**
 * Service Implementation for managing {@link DetailFactureIndiv}.
 */
@Service
@Transactional
public class DetailFactureIndivService {

    private final Logger log = LoggerFactory.getLogger(DetailFactureIndivService.class);

    private final DetailFactureIndivRepository detailFactureIndivRepository;

    private final DetailFactureIndivMapper detailFactureIndivMapper;

    public DetailFactureIndivService(
        DetailFactureIndivRepository detailFactureIndivRepository,
        DetailFactureIndivMapper detailFactureIndivMapper
    ) {
        this.detailFactureIndivRepository = detailFactureIndivRepository;
        this.detailFactureIndivMapper = detailFactureIndivMapper;
    }

    /**
     * Save a detailFactureIndiv.
     *
     * @param detailFactureIndivDTO the entity to save.
     * @return the persisted entity.
     */
    public DetailFactureIndivDTO save(DetailFactureIndivDTO detailFactureIndivDTO) {
        log.debug("Request to save DetailFactureIndiv : {}", detailFactureIndivDTO);
        DetailFactureIndiv detailFactureIndiv = detailFactureIndivMapper.toEntity(detailFactureIndivDTO);
        detailFactureIndiv = detailFactureIndivRepository.save(detailFactureIndiv);
        return detailFactureIndivMapper.toDto(detailFactureIndiv);
    }

    /**
     * Update a detailFactureIndiv.
     *
     * @param detailFactureIndivDTO the entity to save.
     * @return the persisted entity.
     */
    public DetailFactureIndivDTO update(DetailFactureIndivDTO detailFactureIndivDTO) {
        log.debug("Request to save DetailFactureIndiv : {}", detailFactureIndivDTO);
        DetailFactureIndiv detailFactureIndiv = detailFactureIndivMapper.toEntity(detailFactureIndivDTO);
        detailFactureIndiv = detailFactureIndivRepository.save(detailFactureIndiv);
        return detailFactureIndivMapper.toDto(detailFactureIndiv);
    }

    /**
     * Partially update a detailFactureIndiv.
     *
     * @param detailFactureIndivDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<DetailFactureIndivDTO> partialUpdate(DetailFactureIndivDTO detailFactureIndivDTO) {
        log.debug("Request to partially update DetailFactureIndiv : {}", detailFactureIndivDTO);

        return detailFactureIndivRepository
            .findById(detailFactureIndivDTO.getId())
            /* .map(existingDetailFactureIndiv -> {
                detailFactureIndivMapper.partialUpdate(existingDetailFactureIndiv, detailFactureIndivDTO);

                return existingDetailFactureIndiv;
            }) */
            .map(detailFactureIndivRepository::save)
            .map(detailFactureIndivMapper::toDto);
    }

    /**
     * Get all the detailFactureIndivs.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<DetailFactureIndivDTO> findAll(Pageable pageable) {
        log.debug("Request to get all DetailFactureIndivs");
        return detailFactureIndivRepository.findAll(pageable).map(detailFactureIndivMapper::toDto);
    }

    /**
     * Get one detailFactureIndiv by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<DetailFactureIndivDTO> findOne(Long id) {
        log.debug("Request to get DetailFactureIndiv : {}", id);
        return detailFactureIndivRepository.findById(id).map(detailFactureIndivMapper::toDto);
    }

    /**
     * Delete the detailFactureIndiv by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        log.debug("Request to delete DetailFactureIndiv : {}", id);
        detailFactureIndivRepository.deleteById(id);
    }

}
