package sn.cmu.sitfac.service;

import sn.cmu.sitfac.domain.Ordonnance;
import sn.cmu.sitfac.repository.OrdonnanceRepository;
import sn.cmu.sitfac.service.dto.InfosOrdonnanceWithBeneficiaireDTO;
import sn.cmu.sitfac.service.dto.OrdonnanceDTO;
import sn.cmu.sitfac.service.mapper.OrdonnanceMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * Service Implementation for managing Ordonnance.
 */
@Service
@Transactional
public class OrdonnanceService {

    private final Logger log = LoggerFactory.getLogger(OrdonnanceService.class);

    private final OrdonnanceRepository ordonnanceRepository;

    private final OrdonnanceMapper ordonnanceMapper;

    public OrdonnanceService(OrdonnanceRepository ordonnanceRepository, OrdonnanceMapper ordonnanceMapper) {
        this.ordonnanceRepository = ordonnanceRepository;
        this.ordonnanceMapper = ordonnanceMapper;
    }

    /**
     * Save a ordonnance.
     *
     * @param ordonnanceDTO the entity to save
     * @return the persisted entity
     */
    public OrdonnanceDTO save(OrdonnanceDTO ordonnanceDTO) {
        log.debug("Request to save Ordonnance : {}", ordonnanceDTO);
        Ordonnance ordonnance = ordonnanceMapper.toEntity(ordonnanceDTO);
        ordonnance = ordonnanceRepository.save(ordonnance);
        return ordonnanceMapper.toDto(ordonnance);
    }

    /**
     * Get all the ordonnances.
     *
     * @param pageable the pagination information
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<OrdonnanceDTO> findAll(Pageable pageable) {
        log.debug("Request to get all Ordonnances");
        return ordonnanceRepository.findAll(pageable)
            .map(ordonnanceMapper::toDto);
    }


    /**
     * Get one ordonnance by id.
     *
     * @param id the id of the entity
     * @return the entity
     */
    @Transactional(readOnly = true)
    public Optional<OrdonnanceDTO> findOne(Long id) {
        log.debug("Request to get Ordonnance : {}", id);
        return ordonnanceRepository.findById(id)
            .map(ordonnanceMapper::toDto);
    }

    /**
     * Delete the ordonnance by id.
     *
     * @param id the id of the entity
     */
    public void delete(Long id) {
        log.debug("Request to delete Ordonnance : {}", id);        ordonnanceRepository.deleteById(id);
    }

    
    /**
     * Get one ordonnance by findByNumero.
     *
     * @param findByNumero the findByNumero of the entity
     * @return the entity
     */
    @Transactional(readOnly = true)
    public Optional<OrdonnanceDTO> findByNumero(String findByNumero) {
        log.debug("Request to get Ordonnance : {}", findByNumero);
        return ordonnanceRepository.findByNumero(findByNumero)
            .map(ordonnanceMapper::toDto);
    }

    /**       
     * Get all the Ordonnances - cotisation By Personne Physique and numero.
     *
     * @param structureId,dateDebut,dateFin,personneId,numOrdonnance 
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<OrdonnanceDTO> findByAssureAndNumeroAndPrestataire(Long structureId, Instant dateDebut, Instant dateFin, Long personneId, String numOrdonnance, Pageable pageable) {
        log.debug("Request to get all Ordonnances By Assure And Numero");
        return ordonnanceRepository.findByAssureAndNumeroAndPrestataire(structureId, dateDebut, dateFin, personneId, numOrdonnance+"%", pageable)
        .map(ordonnanceMapper::toDto);
    }

    
    /**       
     * Get all the Ordonnances By numero.
     *
     * @param structureId,dateDebut,dateFin,numOrdonnance 
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<OrdonnanceDTO> findByNumeroAndPrestataire(Long structureId, Instant dateDebut, Instant dateFin, String numOrdonnance, Pageable pageable) {
        log.debug("Request to get all Ordonnances By Numero");
        return ordonnanceRepository.findByNumeroAndPrestataire(structureId, dateDebut, dateFin, numOrdonnance+"%", pageable)
        .map(ordonnanceMapper::toDto);
    }


    /**       
 * Get all the Ordonnances By numero.
 *
 * @param structureId,dateDebut,dateFin,numOrdonnance 
 * @return the list of entities
 */
@Transactional(readOnly = true)
public List<OrdonnanceDTO> findOrdonnanceByNumeroAndPrestataire(Long structureId, Instant dateDebut, Instant dateFin, String numOrdonnance) {
    log.debug("Request to get all Ordonnances By Numero and Prestataire");
    return ordonnanceRepository.findOrdonnanceByNumeroAndPrestataire(structureId, dateDebut, dateFin, numOrdonnance);
}

}
