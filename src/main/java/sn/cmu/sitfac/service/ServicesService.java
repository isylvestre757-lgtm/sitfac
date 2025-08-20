package sn.cmu.sitfac.service;

import sn.cmu.sitfac.domain.Services;
import sn.cmu.sitfac.repository.ServicesRepository;
import sn.cmu.sitfac.service.dto.ServicesDTO;
import sn.cmu.sitfac.service.mapper.ServicesMapper;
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
 * Service Implementation for managing {@link Services}.
 */
@Service
@Transactional
public class ServicesService {

    private final Logger log = LoggerFactory.getLogger(ServicesService.class);

    private final ServicesRepository servicesRepository;

    private final ServicesMapper servicesMapper;

    public ServicesService(ServicesRepository servicesRepository, ServicesMapper servicesMapper) {
        this.servicesRepository = servicesRepository;
        this.servicesMapper = servicesMapper;
    }

    /**
     * Save a services.
     *
     * @param servicesDTO the entity to save.
     * @return the persisted entity.
     */
    public ServicesDTO save(ServicesDTO servicesDTO) {
        log.debug("Request to save Services : {}", servicesDTO);
        Services services = servicesMapper.toEntity(servicesDTO);
        services = servicesRepository.save(services);
        return servicesMapper.toDto(services);
    }

    /**
     * Get all the services.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<ServicesDTO> findAll(Pageable pageable) {
        log.debug("Request to get all Services");
        return servicesRepository.findAll(pageable)
            .map(servicesMapper::toDto);
    }


    /**
     * Get one services by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<ServicesDTO> findOne(Long id) {
        log.debug("Request to get Services : {}", id);
        return servicesRepository.findById(id)
            .map(servicesMapper::toDto);
    }

    /**
     * Delete the services by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        log.debug("Request to delete Services : {}", id);
        servicesRepository.deleteById(id);
    }

    /**
     * Get all the services By Structure and motCles.
     *
     * @param structureId
     * @param motCles
     * @param pageable
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<ServicesDTO> findByStructureAndMotcles(Long structureId, String motCles, Pageable pageable) {
        log.debug("Request to get All of services By structure and mot-cles");
        return servicesRepository
                .findByStructureAndMotcles(structureId, motCles, pageable)
                .map(servicesMapper::toDto);
    }

    /**
     * Get one services by structure and code.
     *
     * @param structureId the id of the structure.
     * @param code the code of the services.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<ServicesDTO> findByCode(Long structureId, String code) {
        log.debug("Request to get Services : {}-{}", structureId, code);
        return servicesRepository.findByCode(structureId, code)
            .map(servicesMapper::toDto);
    }

    /**
     * Get one services by structure and libelle.
     *
     * @param structureId the id of the structure.
     * @param libelle the libelle of the services.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<ServicesDTO> findByLibelle(Long structureId, String libelle) {
        log.debug("Request to get Services : {}-{}", structureId, libelle);
        return servicesRepository.findByLibelle(structureId, libelle)
            .map(servicesMapper::toDto);
    }

    /**
     * Get one services by structure and code.
     *
     * @param structureId the id of the structure.
     * @param serviceId the id of the service.
     * @param code the code of the services.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<ServicesDTO> findByCodeBeforeUpdate(Long structureId, Long serviceId,  String code) {
        log.debug("Request to get Services Before Update : {}-{}-{}", structureId, serviceId, code);
        return servicesRepository.findByCodeBeforeUpdate(structureId, serviceId, code)
            .map(servicesMapper::toDto);
    }

    /**
     * Get one services by structure and libelle.
     *
     * @param structureId the id of the structure.
     * @param serviceId the id of the service.
     * @param libelle the libelle of the services.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<ServicesDTO> findByLibelleBeforeUpdate(Long structureId, Long serviceId, String libelle) {
        log.debug("Request to get Services Before Update : {}-{}-{}", structureId, serviceId, libelle);
        return servicesRepository.findByLibelleBeforeUpdate(structureId, serviceId, libelle)
            .map(servicesMapper::toDto);
    }

    /**
     * Get all the services By Structur
     *
     * @param structureId
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public List<ServicesDTO> findByStructure(Long structureId) {
        log.debug("Request to get All of services By structure");
        return servicesRepository
                .findByStructure(structureId).stream()
                .map(servicesMapper::toDto).collect(Collectors.toCollection(LinkedList::new));
    }
}
