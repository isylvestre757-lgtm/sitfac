package sn.cmu.sitfac.service;

import sn.cmu.sitfac.domain.EnrolUser;
import sn.cmu.sitfac.repository.EnrolUserRepository;
import sn.cmu.sitfac.service.dto.EnrolUserDTO;
import sn.cmu.sitfac.service.mapper.EnrolUserMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

/**
 * Service Implementation for managing EnrolUser.
 */
@Service
@Transactional
public class EnrolUserService {

    private final Logger log = LoggerFactory.getLogger(EnrolUserService.class);

    private final EnrolUserRepository enrolUserRepository;

    private final EnrolUserMapper enrolUserMapper;

    public EnrolUserService(EnrolUserRepository enrolUserRepository, EnrolUserMapper enrolUserMapper) {
        this.enrolUserRepository = enrolUserRepository;
        this.enrolUserMapper = enrolUserMapper;
    }

    /**
     * Save a enrolUser.
     *
     * @param enrolUserDTO the entity to save
     * @return the persisted entity
     */
    public EnrolUserDTO save(EnrolUserDTO enrolUserDTO) {
        log.debug("Request to save EnrolUser : {}", enrolUserDTO);
        EnrolUser enrolUser = enrolUserMapper.toEntity(enrolUserDTO);
        enrolUser = enrolUserRepository.save(enrolUser);
        return enrolUserMapper.toDto(enrolUser);
    }

    /**
     * Get all the enrolUsers.
     *
     * @param pageable the pagination information
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<EnrolUserDTO> findAll(Pageable pageable) {
        log.debug("Request to get all EnrolUsers");
        return enrolUserRepository.findAll(pageable)
            .map(enrolUserMapper::toDto);
    }


    /**
     * Get one enrolUser by id.
     *
     * @param id the id of the entity
     * @return the entity
     */
    @Transactional(readOnly = true)
    public Optional<EnrolUserDTO> findOne(Long id) {
        log.debug("Request to get EnrolUser : {}", id);
        return enrolUserRepository.findById(id)
            .map(enrolUserMapper::toDto);
    }

    /**
     * Delete the enrolUser by id.
     *
     * @param id the id of the entity
     */
    public void delete(Long id) {
        log.debug("Request to delete EnrolUser : {}", id);        enrolUserRepository.deleteById(id);
    }
}
