package sn.cmu.sitfac.service;

import sn.cmu.sitfac.domain.Pathologie;
import sn.cmu.sitfac.repository.PathologieRepository;
import sn.cmu.sitfac.service.dto.PathologieDTO;
import sn.cmu.sitfac.service.mapper.PathologieMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Service Implementation for managing Pathologie.
 */
@Service
@Transactional
public class PathologieService {

    private final Logger log = LoggerFactory.getLogger(PathologieService.class);

    private final PathologieRepository pathologieRepository;

    private final PathologieMapper pathologieMapper;

    public PathologieService(PathologieRepository pathologieRepository, PathologieMapper pathologieMapper) {
        this.pathologieRepository = pathologieRepository;
        this.pathologieMapper = pathologieMapper;
    }

    /**
     * Save a pathologie.
     *
     * @param pathologieDTO the entity to save
     * @return the persisted entity
     */
    public PathologieDTO save(PathologieDTO pathologieDTO) {
        log.debug("Request to save Pathologie : {}", pathologieDTO);
        Pathologie pathologie = pathologieMapper.toEntity(pathologieDTO);
        pathologie = pathologieRepository.save(pathologie);
        return pathologieMapper.toDto(pathologie);
    }

    /**
     * Get all the pathologies.
     *
     * @param pageable the pagination information
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<PathologieDTO> findAll(Pageable pageable) {
        log.debug("Request to get all Pathologies");
        return pathologieRepository.findAll(pageable)
            .map(pathologieMapper::toDto);
    }


    /**
     * Get one pathologie by id.
     *
     * @param id the id of the entity
     * @return the entity
     */
    @Transactional(readOnly = true)
    public Optional<PathologieDTO> findOne(Long id) {
        log.debug("Request to get Pathologie : {}", id);
        return pathologieRepository.findById(id)
            .map(pathologieMapper::toDto);
    }

    /**
     * Delete the pathologie by id.
     *
     * @param id the id of the entity
     */
    public void delete(Long id) {
        log.debug("Request to delete Pathologie : {}", id);        pathologieRepository.deleteById(id);
    }

    /**
     * Get all pathologies by libelle.
     *
     * @param libelle  the libelle of the Pathologie
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public List<PathologieDTO> getPathologiesByLibelle(String libelle) {
        log.debug("Request to get List of Pathologies by Libelle");
        return  pathologieRepository.getPathologiesByLibelle(libelle+"%").stream()
            .map(pathologieMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }
}
