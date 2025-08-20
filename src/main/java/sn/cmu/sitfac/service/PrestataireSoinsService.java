package sn.cmu.sitfac.service;

import sn.cmu.sitfac.domain.PrestataireSoins;
import sn.cmu.sitfac.repository.PrestataireSoinsRepository;
import sn.cmu.sitfac.service.dto.PrestataireSoinsDTO;
import sn.cmu.sitfac.service.mapper.PrestataireSoinsMapper;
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
import java.util.stream.Collectors;

/**
 * Service Implementation for managing {@link PrestataireSoins}.
 */
@Service
@Transactional
public class PrestataireSoinsService {

    private final Logger log = LoggerFactory.getLogger(PrestataireSoinsService.class);

    private final PrestataireSoinsRepository prestataireSoinsRepository;

    private final PrestataireSoinsMapper prestataireSoinsMapper;

    public PrestataireSoinsService(PrestataireSoinsRepository prestataireSoinsRepository, PrestataireSoinsMapper prestataireSoinsMapper) {
        this.prestataireSoinsRepository = prestataireSoinsRepository;
        this.prestataireSoinsMapper = prestataireSoinsMapper;
    }

    /**
     * Save a prestataireSoins.
     *
     * @param prestataireSoinsDTO the entity to save.
     * @return the persisted entity.
     */
    public PrestataireSoinsDTO save(PrestataireSoinsDTO prestataireSoinsDTO) {
        log.debug("Request to save PrestataireSoins : {}", prestataireSoinsDTO);
        PrestataireSoins prestataireSoins = prestataireSoinsMapper.toEntity(prestataireSoinsDTO);
        prestataireSoins = prestataireSoinsRepository.save(prestataireSoins);
        return prestataireSoinsMapper.toDto(prestataireSoins);
    }

    /**
     * Get all the prestataireSoins.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<PrestataireSoinsDTO> findAll(Pageable pageable) {
        log.debug("Request to get all PrestataireSoins");
        return prestataireSoinsRepository.findAll(pageable)
            .map(prestataireSoinsMapper::toDto);
    }


    /**
     * Get one prestataireSoins by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<PrestataireSoinsDTO> findOne(Long id) {
        log.debug("Request to get PrestataireSoins : {}", id);
        return prestataireSoinsRepository.findById(id)
            .map(prestataireSoinsMapper::toDto);
    }

    /**
     * Delete the prestataireSoins by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        log.debug("Request to delete PrestataireSoins : {}", id);
        prestataireSoinsRepository.deleteById(id);
    }

    /**
     * Get all the prestataireSoins By Structure and motCles.
     *
     * @param structureId
     * @param motCles
     * @param pageable
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<PrestataireSoinsDTO> findByStructureAndMotcles(Long structureId, String motCles, Pageable pageable) {
        log.debug("Request to get All of PrestataireSoins By structure and mot-cles");
        return prestataireSoinsRepository
                .findByStructureAndMotcles(structureId, motCles, pageable)
                .map(prestataireSoinsMapper::toDto);
    }

    /**
     * Get one prestataireSoins by structure and type, piece.
     *
     * @param structureId the id of the structure.
     * @param typePiece the code of the prestataireSoins.
     * @param piece the piece of the prestataireSoins.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<PrestataireSoinsDTO> findByTypePieceAndPiece(Long structureId, String typePiece, String piece) {
        log.debug("Request to get PrestataireSoins : {}-{}-{}", structureId, typePiece, piece);
        return prestataireSoinsRepository.findByTypePieceAndPiece(structureId, typePiece, piece)
            .map(prestataireSoinsMapper::toDto);
    }

    /**
     * Get one prestataireSoins by structure and code.
     *
     * @param structureId the id of the structure.
     * @param prestataireSoinsId the id of the prestataireSoins.
     * @param typePiece the code of the prestataireSoins.
     * @param piece the piece of the prestataireSoins.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<PrestataireSoinsDTO> findByTypePieceAndPieceBeforeUpdate(Long structureId, Long serviceId, String typePiece, String piece) {
        log.debug("Request to get PrestataireSoins Before Update : {}-{}-{}-{}", structureId, serviceId, typePiece, piece);
        return prestataireSoinsRepository.findByTypePieceAndPieceBeforeUpdate(structureId, serviceId, typePiece, piece)
            .map(prestataireSoinsMapper::toDto);
    }

    /**
     * Get all the prestataireSoins By Structure.
     *
     * @param structureId
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public List<PrestataireSoinsDTO> findByStructure(Long structureId) {
        log.debug("Request to get All of PrestataireSoins By structure");
        return prestataireSoinsRepository
                .findByStructure(structureId).stream()
                .map(prestataireSoinsMapper::toDto).collect(Collectors.toCollection(LinkedList::new));
    }

    
}
