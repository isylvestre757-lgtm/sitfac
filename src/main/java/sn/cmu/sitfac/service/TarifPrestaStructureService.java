package sn.cmu.sitfac.service;

import sn.cmu.sitfac.domain.TarifPrestaStructure;
import sn.cmu.sitfac.repository.TarifPrestaStructureRepository;
import sn.cmu.sitfac.service.dto.InfosTarifPrestaStructureDTO;
import sn.cmu.sitfac.service.dto.TarifPrestaStructureDTO;
import sn.cmu.sitfac.service.mapper.TarifPrestaStructureMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Service Implementation for managing {@link TarifPrestaStructure}.
 */
@Service
@Transactional
public class TarifPrestaStructureService {

    private final Logger log = LoggerFactory.getLogger(TarifPrestaStructureService.class);

    private final TarifPrestaStructureRepository tarifPrestaStructureRepository;

    private final TarifPrestaStructureMapper tarifPrestaStructureMapper;

    public TarifPrestaStructureService(TarifPrestaStructureRepository tarifPrestaStructureRepository, TarifPrestaStructureMapper tarifPrestaStructureMapper) {
        this.tarifPrestaStructureRepository = tarifPrestaStructureRepository;
        this.tarifPrestaStructureMapper = tarifPrestaStructureMapper;
    }

    /**
     * Save a tarifPrestaStructure.
     *
     * @param tarifPrestaStructureDTO the entity to save.
     * @return the persisted entity.
     */

       public TarifPrestaStructureDTO save(TarifPrestaStructureDTO tarifPrestaStructureDTO) {
        log.debug("Request to save tarifPrestaStructureDTO : {}", tarifPrestaStructureDTO);
        TarifPrestaStructure tarifPrestaStructure = tarifPrestaStructureMapper.toEntity(tarifPrestaStructureDTO);
        tarifPrestaStructure = tarifPrestaStructureRepository.save(tarifPrestaStructure);
        return tarifPrestaStructureMapper.toDto(tarifPrestaStructure);
    }

  /*  public TarifPrestaStructureDTO save(InfosTarifPrestaStructureDTO tarifPrestaStructureDTO) {
        log.debug("Request to save TarifPrestaStructure : {}", tarifPrestaStructureDTO);
        TarifPrestaStructure tarifPrestaStructure = tarifPrestaStructureMapper.toEntity(tarifPrestaStructureDTO);
        tarifPrestaStructure = tarifPrestaStructureRepository.save(tarifPrestaStructure);
        return tarifPrestaStructureMapper.toDto(tarifPrestaStructure);
    }*/

    /**
     * Get all the tarifPrestaStructure.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<TarifPrestaStructureDTO> findAll(Pageable pageable) {
        log.debug("Request to get all TarifPrestaStructure");
        return tarifPrestaStructureRepository.findAll(pageable)
            .map(tarifPrestaStructureMapper::toDto);
    }


    /**
     * Get one tarifPrestaStructure by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<TarifPrestaStructureDTO> findOne(Long id) {
        log.debug("Request to get TarifPrestaStructure : {}", id);
        return tarifPrestaStructureRepository.findById(id)
            .map(tarifPrestaStructureMapper::toDto);
    }

    /**
     * Delete the tarifPrestaStructure by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        log.debug("Request to delete TarifPrestaStructure : {}", id);
        tarifPrestaStructureRepository.deleteById(id);
    }

    /**
     * Get all the tarifPrestaStructure By Structure and motCles.
     *
     * @param structureId
     * @param motCles
     * @param pageable
     * @return the list of entities
     */
  /*  @Transactional(readOnly = true)
    public Page<TarifPrestaStructureDTO> findByStructureAndMotcles(Long structureId, String motCles, Pageable pageable) {
        log.debug("Request to get All of tarifPrestaStructure By structure and mot-cles");
        return tarifPrestaStructureRepository
                .findByStructureAndMotcles(structureId, motCles, pageable)
                .map(tarifPrestaStructureMapper::toDto);
    }  */

    /**
     * Get all the tarifPrestaStructure By Structur
     *
     * @param structureId
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public List<TarifPrestaStructureDTO> findByStructure(Long structureId) {
        log.debug("Request to get All of tarifPrestaStructure By structure");
        return tarifPrestaStructureRepository
                .findByStructure(structureId).stream()
                .map(tarifPrestaStructureMapper::toDto).collect(Collectors.toCollection(LinkedList::new));
    }

     /**
     * Get all the tarifPrestaStructure By Structur
     *
     * @param structureId
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public List<TarifPrestaStructureDTO> findByStructureAndPresta(Long structureId,Long prestationId) {
        log.debug("Request to get All of tarifPrestaStructure By structure");
        return tarifPrestaStructureRepository
                .findByStructureAndPresta(structureId,prestationId).stream()
                .map(tarifPrestaStructureMapper::toDto).collect(Collectors.toCollection(LinkedList::new));
    }


    
}
