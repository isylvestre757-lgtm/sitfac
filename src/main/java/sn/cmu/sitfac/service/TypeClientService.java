package sn.cmu.sitfac.service;

import sn.cmu.sitfac.domain.TypeClient;
import sn.cmu.sitfac.repository.TypeClientRepository;
import sn.cmu.sitfac.service.dto.TypeClientDTO;
import sn.cmu.sitfac.service.mapper.TypeClientMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Service Implementation for managing TypeClient.
 */
@Service
@Transactional
public class TypeClientService {

    private final Logger log = LoggerFactory.getLogger(TypeClientService.class);

    private final TypeClientRepository typeClientRepository;

    private final TypeClientMapper typeClientMapper;

    public TypeClientService(TypeClientRepository typeClientRepository, TypeClientMapper typeClientMapper) {
        this.typeClientRepository = typeClientRepository;
        this.typeClientMapper = typeClientMapper;
    }

    /**
     * Save a typeClient.
     *
     * @param typeClientDTO the entity to save
     * @return the persisted entity
     */
    public TypeClientDTO save(TypeClientDTO typeClientDTO) {
        log.debug("Request to save TypeClient : {}", typeClientDTO);
        TypeClient typeClient = typeClientMapper.toEntity(typeClientDTO);
        typeClient = typeClientRepository.save(typeClient);
        return typeClientMapper.toDto(typeClient);
    }

    /**
     * Get all the typeClients.
     *
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public List<TypeClientDTO> findAll() {
        log.debug("Request to get all TypeClients");
        return typeClientRepository.findAll().stream()
            .map(typeClientMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }


    /**
     * Get one typeClient by id.
     *
     * @param id the id of the entity
     * @return the entity
     */
    @Transactional(readOnly = true)
    public Optional<TypeClientDTO> findOne(Long id) {
        log.debug("Request to get TypeClient : {}", id);
        return typeClientRepository.findById(id)
            .map(typeClientMapper::toDto);
    }

    /**
     * Delete the typeClient by id.
     *
     * @param id the id of the entity
     */
    public void delete(Long id) {
        log.debug("Request to delete TypeClient : {}", id);        typeClientRepository.deleteById(id);
    }
}
