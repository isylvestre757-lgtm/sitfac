package sn.cmu.sitfac.service;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import sn.cmu.sitfac.domain.PrestationStructure;
import sn.cmu.sitfac.repository.PrestationStructureRepository;
import sn.cmu.sitfac.service.dto.PrestationStructureDTO;
import sn.cmu.sitfac.service.mapper.PrestationStructureMapper;

import java.util.Optional;

import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Service Implementation for managing {@link  PrestationStructure}.
 */
@Service
@Transactional
public class PrestationStructureService {

    private final Logger log = LoggerFactory.getLogger( PrestationStructureService.class);

    private final PrestationStructureRepository prestationStructureRepository;

    private final PrestationStructureMapper prestationStructureMapper;

    public PrestationStructureService(
        PrestationStructureRepository prestationStructureRepository,
      PrestationStructureMapper prestationStructureMapper) {
        this.prestationStructureRepository = prestationStructureRepository;
        this.prestationStructureMapper = prestationStructureMapper;
    }

    /**
     * Save a prestationStructure.
     *
     * @param prestationStructureDTO the entity to save.
     * @return the persisted entity.
     */
    public PrestationStructureDTO save( PrestationStructureDTO prestationStructureDTO) {
        log.debug("Request to save  PrestationStructure : {}", prestationStructureDTO);
         PrestationStructure prestationStructure = prestationStructureMapper.toEntity( prestationStructureDTO);
         log.debug("Request to save  prestationStructure11 : {}", prestationStructure);
        prestationStructure = prestationStructureRepository.save( prestationStructure);
        return  prestationStructureMapper.toDto( prestationStructure);
    }


        /**
     * Get one PrestationStructure by id.
     *
     * @param structureId the id of the entity
     * @return the entity
     */
    @Transactional(readOnly = true)
    public Optional<PrestationStructureDTO> findByStructureAndPrestation(Long structureId ,Long prestationId) {
        log.debug("Request to get PrestationStructure : {},{}", structureId,prestationId);
        return prestationStructureRepository.findByStructureIdAndPrestation(structureId ,prestationId)
            .map(prestationStructureMapper::toDto);

    }

    /**
     * Get all the prestationStructure.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
  /*   @Transactional(readOnly = true)
    public Page< PrestationStructureDTO> findAll(Pageable pageable) {
        log.debug("Request to get all  PrestationStructure");
        return  prestationStructureRepository.findAll(pageable)
            .map( prestationStructureMapper::toDto);
    }


    /**
     * Get one prestationStructure by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    /*@Transactional(readOnly = true)
    public Optional< PrestationStructureDTO> findOne(Long id) {
        log.debug("Request to get  PrestationStructure : {}", id);
        return  prestationStructureRepository.findById(id)
            .map( prestationStructureMapper::toDto);
    }

    /**
     * Delete the prestationStructure by id.
     *
     * @param id the id of the entity.
     */
    /*public void delete(Long id) {
        log.debug("Request to delete  PrestationStructure : {}", id);
         prestationStructureRepository.deleteById(id);
    }

    /**
     * Get all the prestationStructure By Structure and motCles.
     *
     * @param structureId
     * @param motCles
     * @param pageable
     * @return the list of entities
     */
    /*@Transactional(readOnly = true)
    public Page< PrestationStructureDTO> findByStructureAndMotcles(Long structureId, String motCles, Pageable pageable) {
        log.debug("Request to get All of  PrestationStructure By structure and mot-cles");
        return  prestationStructureRepository
                .findByStructureAndMotcles(structureId, motCles, pageable)
                .map( prestationStructureMapper::toDto);
    }

    /**
     * Get one prestationStructure by structure and type, piece.
     *
     * @param structureId the id of the structure.
     * @param typePiece the code of the prestationStructure.
     * @param piece the piece of the prestationStructure.
     * @return the entity.
     */
    /*@Transactional(readOnly = true)
    public Optional< PrestationStructureDTO> findByTypePieceAndPiece(Long structureId, String typePiece, String piece) {
        log.debug("Request to get  PrestationStructure : {}-{}-{}", structureId, typePiece, piece);
        return  prestationStructureRepository.findByTypePieceAndPiece(structureId, typePiece, piece)
            .map( prestationStructureMapper::toDto);
    }

    /**
     * Get one prestationStructure by structure and code.
     *
     * @param structureId the id of the structure.
     * @param prestationStructureId the id of the prestationStructure.
     * @param typePiece the code of the prestationStructure.
     * @param piece the piece of the prestationStructure.
     * @return the entity.
     */
    /*@Transactional(readOnly = true)
    public Optional< PrestationStructureDTO> findByTypePieceAndPieceBeforeUpdate(Long structureId, Long serviceId, String typePiece, String piece) {
        log.debug("Request to get  PrestationStructure Before Update : {}-{}-{}-{}", structureId, serviceId, typePiece, piece);
        return  prestationStructureRepository.findByTypePieceAndPieceBeforeUpdate(structureId, serviceId, typePiece, piece)
            .map( prestationStructureMapper::toDto);
    }

    /**
     * Get all the prestationStructure By Structure.
     *
     * @param structureId
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public List< PrestationStructureDTO> findByStructure(Long structureId) {
        log.debug("Request to get All of  PrestationStructure By structure");
        return  prestationStructureRepository
                .findByStructure(structureId).stream()
                .map( prestationStructureMapper::toDto).collect(Collectors.toCollection(LinkedList::new));
    }

    
}
