package sn.cmu.sitfac.service;

import sn.cmu.sitfac.domain.DetailFactureIndivForfait;
import sn.cmu.sitfac.domain.DetailFactureIndivPresta;
import sn.cmu.sitfac.repository.DetailFactureIndivForfaitRepository;
import sn.cmu.sitfac.repository.DetailFactureIndivPrestaRepository;
import sn.cmu.sitfac.service.dto.DetailFactureIndivForfaitDTO;
import sn.cmu.sitfac.service.dto.DetailFactureIndivPrestaDTO;
import sn.cmu.sitfac.service.dto.MontantsTotauxFactureIndivDto;
import sn.cmu.sitfac.service.dto.SuiviActesFactureIndivDto;
import sn.cmu.sitfac.service.mapper.DetailFactureIndivForfaitMapper;
import sn.cmu.sitfac.service.mapper.DetailFactureIndivPrestaMapper;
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
 * Service Implementation for managing DetailFactureIndivPresta.
 */
@Service
@Transactional
public class DetailFactureIndivPrestaService {

    private final Logger log = LoggerFactory.getLogger(DetailFactureIndivPrestaService.class);

    private final DetailFactureIndivPrestaRepository detailFactureIndivPrestaRepository;

    private final DetailFactureIndivPrestaMapper detailFactureIndivPrestaMapper;

    private final DetailFactureIndivForfaitMapper detailFactureIndivForfaitMapper;

    private final DetailFactureIndivForfaitRepository detailFactureIndivForfaitRepository;

    

    public DetailFactureIndivPrestaService(DetailFactureIndivPrestaRepository detailFactureIndivPrestaRepository, DetailFactureIndivPrestaMapper detailFactureIndivPrestaMapper, DetailFactureIndivForfaitMapper detailFactureIndivForfaitMapper,DetailFactureIndivForfaitRepository detailFactureIndivForfaitRepository) {
        this.detailFactureIndivPrestaRepository = detailFactureIndivPrestaRepository;
        this.detailFactureIndivPrestaMapper = detailFactureIndivPrestaMapper;
        this.detailFactureIndivForfaitMapper = detailFactureIndivForfaitMapper;
        this.detailFactureIndivForfaitRepository = detailFactureIndivForfaitRepository;
    }

    /**
     * Save a detailFactureIndivPresta.
     *
     * @param detailFactureIndivPrestaDTO the entity to save
     * @return the persisted entity
     */
    public DetailFactureIndivPrestaDTO save(DetailFactureIndivPrestaDTO detailFactureIndivPrestaDTO) {
        log.debug("Request to save DetailFactureIndivPresta : {}", detailFactureIndivPrestaDTO);
        DetailFactureIndivPresta detailFactureIndivPresta = detailFactureIndivPrestaMapper.toEntity(detailFactureIndivPrestaDTO);
        detailFactureIndivPresta = detailFactureIndivPrestaRepository.save(detailFactureIndivPresta);
        return detailFactureIndivPrestaMapper.toDto(detailFactureIndivPresta);
    }

    /**
     * Get all the detailFactureIndivPrestas.
     *
     * @param pageable the pagination information
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<DetailFactureIndivPrestaDTO> findAll(Pageable pageable) {
        log.debug("Request to get all DetailFactureIndivPrestas");
        return detailFactureIndivPrestaRepository.findAll(pageable)
            .map(detailFactureIndivPrestaMapper::toDto);
    }


    /**
     * Get one detailFactureIndivPresta by id.
     *
     * @param id the id of the entity
     * @return the entity
     */
    @Transactional(readOnly = true)
    public Optional<DetailFactureIndivPrestaDTO> findOne(Long id) {
        log.debug("Request to get DetailFactureIndivPresta : {}", id);
        return detailFactureIndivPrestaRepository.findById(id)
            .map(detailFactureIndivPrestaMapper::toDto);
    }

    /**
     * Delete the detailFactureIndivPresta by id.
     *
     * @param id the id of the entity
     */
    public void delete(Long id) {
        log.debug("Request to delete DetailFactureIndivPresta : {}", id);        detailFactureIndivPrestaRepository.deleteById(id);
    }

    /**
     * Get all the factureIndividuels By Structure and motCles.
     *
     * @param structureId,motCles,dateDebut,dateFin,pageable
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<SuiviActesFactureIndivDto> suiviActes(Long structureId, Instant dateDebut, Instant dateFin, List<Long> idsPersonnePhysique, String telAccompagnant, String typePiece, String piece, Long prestataire, String natureFacture, String etat, String serviceTraitant, Pageable pageable) {
        log.debug("Request to get All of DetailFactureIndivPresta By structure and mot-cles");
        return detailFactureIndivPrestaRepository.suiviActes(structureId, dateDebut, dateFin, idsPersonnePhysique, telAccompagnant, typePiece, piece, prestataire, natureFacture, etat, serviceTraitant, pageable);
    }

    /**
     * Get all the factureIndividuels By Structure and motCles.
     *
     * @param structureId,motCles,dateDebut,dateFin
     * @return MntTotal
     */
    public MontantsTotauxFactureIndivDto suiviActes(Long structureId, Instant dateDebut, Instant dateFin, List<Long> idsPersonnePhysique, String telAccompagnant, String typePiece, String piece, Long prestataire, String natureFacture, String etat, String serviceTraitant) {
        log.debug("Request to get MntTotal of DetailFactureIndivPresta By structure and mot-cles : {}", structureId);        
        return detailFactureIndivPrestaRepository.suiviActes(structureId, dateDebut, dateFin, idsPersonnePhysique, telAccompagnant, typePiece, piece, prestataire, natureFacture, etat, serviceTraitant);
    }

    /**
     * Get all the detailFactureIndivPrestas by PrestataireId and Periode.
     *
     * @param prestataireId,dateDebut,dateFin,pageable the pagination information
     * @return the list of entities
     */
    public Page<DetailFactureIndivPrestaDTO> situationActivité(Long prestataireId , Instant dateDebut, Instant dateFin, Pageable pageable){

        log.debug("Request to get all DetailFactureIndivPrestas");
        return detailFactureIndivPrestaRepository.situationActivité(prestataireId, dateDebut, dateFin, pageable)
            .map(detailFactureIndivPrestaMapper::toDto);
    }

    /**
     * Save a detailFactureIndivForfaitDTO.
     *
     * @param detailFactureIndivForfaitDTO the entity to save
     * @return the persisted entity
     */
    public DetailFactureIndivForfaitDTO save(DetailFactureIndivForfaitDTO detailFactureIndivForfaitDTO) {
        log.debug("Request to save DetailFactureIndivForfait : {}", detailFactureIndivForfaitDTO);
        DetailFactureIndivForfait detailFactureIndivForfait = detailFactureIndivForfaitMapper.toEntity(detailFactureIndivForfaitDTO);
        detailFactureIndivForfait = detailFactureIndivForfaitRepository.save(detailFactureIndivForfait);
        return detailFactureIndivForfaitMapper.toDto(detailFactureIndivForfait);
    }

    
}
