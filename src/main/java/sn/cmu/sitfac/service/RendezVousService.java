package sn.cmu.sitfac.service;

import sn.cmu.sitfac.domain.RendezVous;
import sn.cmu.sitfac.repository.RendezVousRepository;
import sn.cmu.sitfac.service.dto.RendezVousDTO;
import sn.cmu.sitfac.service.mapper.RendezVousMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Service Implementation for managing RendezVous.
 */
@Service
@Transactional
public class RendezVousService {

    private final Logger log = LoggerFactory.getLogger(RendezVousService.class);

    private final RendezVousRepository rendezVousRepository;

    private final RendezVousMapper rendezVousMapper;

    public RendezVousService(RendezVousRepository rendezVousRepository, RendezVousMapper rendezVousMapper) {
        this.rendezVousRepository = rendezVousRepository;
        this.rendezVousMapper = rendezVousMapper;
    }

    /**
     * Save a rendezVous.
     *
     * @param rendezVousDTO the entity to save
     * @return the persisted entity
     */
    public RendezVousDTO save(RendezVousDTO rendezVousDTO) {
        log.debug("Request to save RendezVous : {}", rendezVousDTO);
        RendezVous rendezVous = rendezVousMapper.toEntity(rendezVousDTO);
        rendezVous = rendezVousRepository.save(rendezVous);
        return rendezVousMapper.toDto(rendezVous);
    }

    /**
     * Get all the rendezVous.
     *
     * @param pageable the pagination information
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<RendezVousDTO> findAll(Pageable pageable) {
        log.debug("Request to get all RendezVous");
        return rendezVousRepository.findAll(pageable)
            .map(rendezVousMapper::toDto);
    }


    /**
     * Get one rendezVous by id.
     *
     * @param id the id of the entity
     * @return the entity
     */
    @Transactional(readOnly = true)
    public Optional<RendezVousDTO> findOne(Long id) {
        log.debug("Request to get RendezVous : {}", id);
        return rendezVousRepository.findById(id)
            .map(rendezVousMapper::toDto);
    }

    /**
     * Delete the rendezVous by id.
     *
     * @param id the id of the entity
     */
    public void delete(Long id) {
        log.debug("Request to delete RendezVous : {}", id);
        rendezVousRepository.deleteById(id);
    }

    /**
     * Get the rendezVous By COde Structure.
     *
     * @param pageable the pagination information
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<RendezVousDTO> findByCOdeStructure(String codeStructure, String motCles, LocalDate dateDebutRv, LocalDate dateFinRv, Pageable pageable) {
        log.debug("Request to get RendezVous By COde Structure");
        return rendezVousRepository.findByCodeStructure(codeStructure, motCles, dateDebutRv, dateFinRv, pageable)
            .map(rendezVousMapper::toDto);
    }

    /**
     * Get the rendezVous By CodeBeneficiaire.
     *
     * @param CodeBeneficiaire
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public List<RendezVousDTO> findByCodeBeneficiaire(String codeBeneficiaire) {
        log.debug("Request to get RendezVous By Code Beneficiaire");
        return rendezVousRepository.findByCodeBeneficiaire(codeBeneficiaire).stream()
            .map(rendezVousMapper::toDto).collect(Collectors.toCollection(LinkedList::new));
    }
}
