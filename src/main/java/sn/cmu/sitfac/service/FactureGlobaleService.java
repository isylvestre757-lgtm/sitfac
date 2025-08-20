package sn.cmu.sitfac.service;

import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;
import javax.servlet.http.HttpServletRequest;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import org.springframework.web.client.RestTemplate;
import sn.cmu.sitfac.domain.Client;
import sn.cmu.sitfac.domain.FactureGlobale;
import sn.cmu.sitfac.domain.FactureIndividuel;
import sn.cmu.sitfac.domain.enumeration.EtatFactureGlobale;
import sn.cmu.sitfac.repository.FactureGlobaleRepository;
import sn.cmu.sitfac.service.mapper.FactureGlobaleMapper;
import sn.cmu.sitfac.service.mapper.FactureIndividuelMapper;
import sn.cmu.sitfac.repository.FactureIndividuelRepository;
import sn.cmu.sitfac.service.dto.*;

/**
 * Service Implementation for managing FactureGlobale.
 */
@Service
@Transactional
public class FactureGlobaleService {

    private final Logger log = LoggerFactory.getLogger(FactureGlobaleService.class);

    private final FactureGlobaleRepository factureGlobaleRepository;
    private final FactureIndividuelRepository factureIndividuelRepository;

    private final FactureGlobaleMapper factureGlobaleMapper;
    private final FactureIndividuelMapper factureIndividuelMapper;

    public FactureGlobaleService(FactureGlobaleRepository factureGlobaleRepository,
            FactureIndividuelRepository factureIndividuelRepository, FactureGlobaleMapper factureGlobaleMapper,
            FactureIndividuelMapper factureIndividuelMapper) {
        this.factureGlobaleRepository = factureGlobaleRepository;
        this.factureIndividuelRepository = factureIndividuelRepository;
        this.factureGlobaleMapper = factureGlobaleMapper;
        this.factureIndividuelMapper = factureIndividuelMapper;
    }

    /**
     * Save a factureGlobale.
     *
     * @param factureGlobaleDTO the entity to save
     * @return the persisted entity
     */
    public FactureGlobaleDTO save(FactureGlobaleDTO factureGlobaleDTO) {
        log.debug("Request to save FactureGlobale : {}", factureGlobaleDTO);
        FactureGlobale factureGlobale = factureGlobaleMapper.toEntity(factureGlobaleDTO);
        factureGlobale = factureGlobaleRepository.save(factureGlobale);
        return factureGlobaleMapper.toDto(factureGlobale);
    }

    /**
     * Get all the factureGlobales. PAGE
     *
     * @param pageable the pagination information
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<FactureGlobaleDTO> findAll(Pageable pageable) {
        log.debug("Request to get all FactureGlobales");
        return factureGlobaleRepository.findAll(pageable)
                .map(factureGlobaleMapper::toDto);
    }

    @Transactional(readOnly = true)
    public Long findNbreJour(String codeDistrict, Instant dateDebutMois, Instant dateFinMois, Long assureurId,
            Long typeBeneficiaireId) {
        return factureGlobaleRepository.findNbreJour(codeDistrict, dateDebutMois, dateFinMois, assureurId,
                typeBeneficiaireId);
    }

    @Transactional(readOnly = true)
    public Long findNbreJourByRegion(Long regionId,int anneeEncours, Long departementId,
            Long typeBeneficiaireId,Instant dateDebut,Instant dateFin,Instant dateDebutMoisInstant, Instant dateFinMoisInstant,String codeDistrict) {
                log.debug("====== idRegion============= : {},{},{},{}",
                regionId,anneeEncours,departementId,typeBeneficiaireId);
        return factureGlobaleRepository.findNbreJourByRegion(regionId, anneeEncours, departementId,
                typeBeneficiaireId,dateDebut,dateFin,dateDebutMoisInstant,dateFinMoisInstant,codeDistrict);
    }

    
    /*@Transactional(readOnly = true)
    public Long findNbreJourByCentral(int anneeEncours, Long assureurId,
            Long typeBeneficiaireId) {
        return factureGlobaleRepository.findNbreJourByCentral( anneeEncours, assureurId,
                typeBeneficiaireId);
    }*/

    @Transactional(readOnly = true)
    public Long findNbreJourByCentral(int anneeEncours,Long regionId, Long departementId,
            Long typeBeneficiaireId,Instant dateDebut,Instant dateFin,Instant dateDebutMoisInstant, Instant dateFinMoisInstant,String codeDistrict) {
                log.debug("====== idRegion============= : {},{},{},{}",
                regionId,anneeEncours,departementId,typeBeneficiaireId);
        return factureGlobaleRepository.findNbreJourByCentral( anneeEncours,regionId, departementId,
                typeBeneficiaireId,dateDebut,dateFin,dateDebutMoisInstant,dateFinMoisInstant,codeDistrict);
    }

    

    /**
     * Get all the factureGlobales By Structure. PAGE
     *
     * @param pageable the pagination information
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<FactureGlobaleDTO> findAllFacturesByAssureur(Pageable pageable, Long assureurId,
            EtatFactureGlobale etat) {
        log.debug("Request to get all FactureGlobales");
        return factureGlobaleRepository.findAllFacturesByAssureur(pageable, assureurId, etat)
                .map(factureGlobaleMapper::toDto);
    }

     /**
     * Get all the factureGlobales By Structure. PAGE
     *
     * @param pageable the pagination information
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Double findMontantTotalFGByAssureur(Long assureurId) {
        log.debug("Request to get all FactureGlobales");
        return factureGlobaleRepository.findMontantTotalFGByAssureur( assureurId);
    }

    /**
     * Get all the factureGlobales By Structure. PAGE
     *
     * @param pageable the pagination information
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<FactureGlobaleDTO> findFacturesEnCoursByAssureur(Pageable pageable, Long assureurId) {
        log.debug("Request to get all FactureGlobales");
        return factureGlobaleRepository.findFacturesEnCoursByAssureur(pageable, assureurId)
                .map(factureGlobaleMapper::toDto);
    }

    /**
     * Get one factureGlobale by id.
     *
     * @param id the id of the entity
     * @return the entity
     */
    @Transactional(readOnly = true)
    public Optional<FactureGlobaleDTO> findOne(Long id) {
        log.debug("Request to get FactureGlobale : {}", id);
        return factureGlobaleRepository.findById(id)
                .map(factureGlobaleMapper::toDto);
    }

    /**
     * Delete the factureGlobale by id.
     *
     * @param id the id of the entity
     */
    public void delete(Long id) {
        log.debug("Request to delete FactureGlobale : {}", id);
        factureGlobaleRepository.deleteById(id);
    }

    /**
     * Get all the factureGlobales By Structure. PAGE
     *
     * @param pageable the pagination information
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<FactureGlobaleDTO> findAllFacturesBySearch(Pageable pageable, Long prestataireId, Instant dateDebut,
            Instant dateFin) {
        log.debug("Request to get all FactureGlobales");
        return factureGlobaleRepository.findAllFacturesBySearch(pageable, prestataireId, dateDebut, dateFin)
                .map(factureGlobaleMapper::toDto);
    }

    /**
     * Search the factureGlobale By Structure.
     *
     * @param prestataireId,numero the pagination information
     * @return the entitiy
     */
    @Transactional(readOnly = true)
    public Optional<FactureGlobaleDTO> searchFactureGlobal(Long prestataireId, String numero) {
        log.debug("Request to get all FactureGlobales");
        return factureGlobaleRepository.searchFactureGlobal(prestataireId, numero)
                .map(factureGlobaleMapper::toDto);
    }

    /*
     * Get one factureGlobale by numero.
     *
     * @param numero the id of the entity
     * 
     * @return the entity
     */
    @Transactional(readOnly = true)
    public Optional<FactureGlobaleDTO> findByNumero(String numero, EtatFactureGlobale etat, Long assureurId) {
        log.debug("Request to get FactureGlobale : {}", numero);
        return factureGlobaleRepository.findByNumero(numero, etat, assureurId)
                .map(factureGlobaleMapper::toDto);
    }

    /**
     * Get all the factureGlobales By Structure. PAGE
     *
     * @param pageable the pagination information
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<FactureGlobaleDTO> findAllFacturesByAssureurTraited(Pageable pageable, Long assureurId) {
        log.debug("Request to get all FactureGlobales");
        return factureGlobaleRepository.findAllFacturesByAssureurTraied(pageable, assureurId)
                .map(factureGlobaleMapper::toDto);
    }

    /**
     * Get all the factureGlobales By Structure. PAGE
     *
     * @param pageable the pagination information
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<FactureGlobaleDTO> findAllFacturesByPrestataire(Pageable pageable, Long prestataireId) {
        log.debug("Request to get all FactureGlobales");
        return factureGlobaleRepository.findAllFacturesByPrestataire(pageable, prestataireId)
                .map(factureGlobaleMapper::toDto);
    }

     /**
     * Get all the factureGlobales By Structure. PAGE
     *
     * @param pageable the pagination information
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public List<FactureGlobale> findAllFacturesByCodeDistricFiltre( String codeDistrict,
    Instant dateDebutMois, Instant dateFinMois, Long assureurId, Long typeBeneficiaireId) {
        return factureGlobaleRepository.findAllFacturesByCodeDistricFiltre(codeDistrict, dateDebutMois, dateFinMois,
                assureurId, typeBeneficiaireId);
    }

    
     /**
     * Get all the factureGlobales By Structure. PAGE
     *
     * @param pageable the pagination information
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public List<FactureGlobale> findAllFacturesByRegionFiltre( Long regionId,int anneeEncours, Long departementId, Long typeBeneficiaireId,Instant dateDebut,Instant dateFin,Instant dateDebutMois,Instant dateFinMois,String codeDistrict) {
        return factureGlobaleRepository.findAllFacturesByRegionFiltre(regionId, anneeEncours, departementId, typeBeneficiaireId,dateDebut,dateFin,dateDebutMois,dateFinMois,codeDistrict);
    }

     /**
     * Get all the factureGlobales By Structure. PAGE
     *
     * @param pageable the pagination information
     * @return the list of entities
     */
    /*@Transactional(readOnly = true)
    public List<FactureGlobale> findAllFacturesByCentralFiltre( int anneeEncours, Long assureurId, Long typeBeneficiaireId) {
        return factureGlobaleRepository.findAllFacturesByCentralFiltre( anneeEncours, assureurId, typeBeneficiaireId);
    }*/

    
     /**
     * Get all the factureGlobales By Structure. PAGE
     *
     * @param pageable the pagination information
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public List<FactureGlobale> findAllFacturesByCentralFiltre( int anneeEncours, Long regionId, Long departementId, Long typeBeneficiaireId,Instant dateDebut,Instant dateFin,Instant dateDebutMois,Instant dateFinMois,String codeDistrict) {
        return factureGlobaleRepository.findAllFacturesByCentralFiltre( anneeEncours,regionId, departementId, typeBeneficiaireId,dateDebut,dateFin,dateDebutMois,dateFinMois,codeDistrict);
    }




    


    


    @Transactional(readOnly = true)
    public List<FactureGlobaleDTO> findListAllFacturesByPrestataire(Long prestaraireId) {
        return factureGlobaleRepository.findListAllFacturesByPrestataire(prestaraireId).stream()
                .map(factureGlobaleMapper::toDto)
                .collect(Collectors.toCollection(LinkedList::new));
    }

    ////////////////////// liste des factures globales avec paginarion by nd
    ////////////////////// //////////////////////////////

    /**
     * Get all the factureGlobales.
     *
     * @param pageable the pagination information
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<FactureGlobaleDTO> getAllFactureGlobaleReceptionnes(Pageable pageable, Long assureurId) {
        log.debug("Request to get all FactureGlobales");
        return factureGlobaleRepository.getAllFactureGlobaleReceptionnes(pageable, assureurId)
                .map(factureGlobaleMapper::toDto);
    }

    @Transactional(readOnly = true)
    public Page<FactureGlobaleDTO> getAllFactureGlobaleReceptionnesNiveauCentral(Pageable pageable) {
        log.debug("Request to get all FactureGlobales");
        return factureGlobaleRepository.getAllFactureGlobaleReceptionnesNiveauCentral(pageable)
                .map(factureGlobaleMapper::toDto);
    }

    @Transactional(readOnly = true)
    public Page<FactureGlobaleDTO> getAllFactureGlobaleReceptionnesByRegionId(Pageable pageable, Long regionId) {
        log.debug("Request to get all FactureGlobales");
        return factureGlobaleRepository.getAllFactureGlobaleReceptionnesByRegionId(pageable, regionId)
                .map(factureGlobaleMapper::toDto);
    }

    /**
     * Get all the factureGlobales.
     *
     * @param pageable the pagination information
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<FactureGlobaleDTO> getAllFactureGlobaleTraites(Pageable pageable, Long assureurId) {
        log.debug("Request to get all FactureGlobales");
        return factureGlobaleRepository.findAllFacturesByAssureurTraied(pageable, assureurId)
                .map(factureGlobaleMapper::toDto);
    }

      /**
     * Get all the factureGlobales.
     *
     * @param pageable the pagination information
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<FactureGlobaleDTO> getAllFactureGlobaleNonTraites(Pageable pageable, Long assureurId) {
        log.debug("Request to get all FactureGlobales");
        return factureGlobaleRepository.findAllFacturesByAssureurNonTraied(pageable, assureurId)
                .map(factureGlobaleMapper::toDto);
    }

    

    @Transactional(readOnly = true)
    public Page<FactureGlobaleDTO> getAllFactureGlobaleTraitesByRegionId(Pageable pageable, Long regionId) {
        log.debug("Request to get all FactureGlobales");
        return factureGlobaleRepository.findAllFacturesByAssureurTraiteByRegionId(pageable, regionId)
                .map(factureGlobaleMapper::toDto);
    }

    /**
     *
     *
     * @param assureurId
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Long countFGEnvoye(Long assureurId, int anneeEncours) {
        log.debug("assureurId:{}", assureurId);
        return factureGlobaleRepository.countFGEnvoye(assureurId, anneeEncours);
    }

    /**
     *
     *
     * @param assureurId
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Long countFGEnTraitement(Long assureurId, int anneeEncours) {
        log.debug("assureurId:{}", assureurId);
        return factureGlobaleRepository.countFGEnTraitement(assureurId, anneeEncours);
    }

    /**
     *
     *
     * @param assureurId
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Long countFGRegle(Long assureurId, int anneeEncours) {
        log.debug("assureurId:{}", assureurId);
        return factureGlobaleRepository.countFGRegle(assureurId, anneeEncours);
    }

    @Transactional(readOnly = true)
    public Page<FactureGlobaleDTO> getAllFactureGlobaleTraitesNC(Pageable pageable) {
        log.debug("Request to get all FactureGlobales");
        return factureGlobaleRepository.findAllFacturesByAssureurTraiteNC(pageable)
                .map(factureGlobaleMapper::toDto);
    }

    /**
     * Get all the factureGlobales.
     *
     * @param pageable the pagination information
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<FactureGlobaleDTO> getAllFactureGlobaleEnvoyes(Pageable pageable, Long assureurId) {
        log.debug("Request to get all FactureGlobales");
        return factureGlobaleRepository.getAllFactureGlobaleEnvoyes(pageable, assureurId)
                .map(factureGlobaleMapper::toDto);
    }

    @Transactional(readOnly = true)
    public Page<FactureGlobaleDTO> getAllFactureGlobaleEnvoyesNC(Pageable pageable) {
        log.debug("Request to get all FactureGlobales");
        return factureGlobaleRepository.getAllFactureGlobaleEnvoyesNC(pageable)
                .map(factureGlobaleMapper::toDto);
    }

    @Transactional(readOnly = true)
    public Page<FactureGlobaleDTO> getAllFactureGlobaleByRegionId(Pageable pageable, Long regionId) {
        log.debug("Request to get all FactureGlobales envoye");
        return factureGlobaleRepository.getAllFactureGlobaleByRegionId(pageable, regionId)
                .map(factureGlobaleMapper::toDto);
    }

    @Transactional(readOnly = true)
    public Long countAllFactureGlobaleByRegionId(Long regionId) {
        log.debug("Request to get all FactureGlobales envoye");
        LocalDate date = LocalDate.now();
        return factureGlobaleRepository.countAllFactureGlobaleByRegionId(regionId, date.getYear());
    }

    @Transactional(readOnly = true)
    public Long countAllFactureGlobaleEnTraitementByRegionId(Long regionId) {
        log.debug("Request to get all FactureGlobales envoye");
        LocalDate date = LocalDate.now();
        return factureGlobaleRepository.countAllFactureGlobaleEnTraitementByRegionId(regionId, date.getYear());
    }

    @Transactional(readOnly = true)
    public Long countAllFactureGlobaleEnRegleByRegionId(Long regionId) {
        log.debug("Request to get all FactureGlobales envoye");
        LocalDate date = LocalDate.now();
        return factureGlobaleRepository.contAllFacturesByAssureurTraiteByRegionId(regionId, date.getYear());
    }

    @Transactional(readOnly = true)
    public Page<FactureGlobaleDTO> getMontantAllFactureGlobaleByRegionId(Pageable pageable, Long regionId) {
        log.debug("Request to get all FactureGlobales envoye");
        return factureGlobaleRepository.getAllFactureGlobaleByRegionId(pageable, regionId)
                .map(factureGlobaleMapper::toDto);
    }

    //////////////////////////////////////// fin///////////////////////////////////////////////

    /**
     * Get all the FactureIndividuels By Structure. PAGE
     *
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Object montantsFactureGlobale(Long assureurId, Long prestataireId, Long factureGlobaleId) {
        log.debug("Request to get all FactureIndividuels by prestataireId");
        Object obj = factureGlobaleRepository.montantsFactureGlobale(assureurId, prestataireId, factureGlobaleId);

        return obj;
    }

    @Transactional(readOnly = true)
    public Optional<FactureGlobaleDTO> findByNumero(String numero) {
        log.debug("Request to get FactureGlobale : {}", numero);
        return factureGlobaleRepository.findByNumero(numero)
                .map(factureGlobaleMapper::toDto);
    }

    public Page<FactureGlobaleDTO> findFactureGlobalesByParams(Pageable pageable, Long prestataireId, Instant dateDebut,
            Instant dateFin) {
        return null;
    }

    @Transactional(readOnly = true)
    public Optional<FactureGlobaleDTO> findFgByNumeroByStructure(String numero, Long assureurId) {
        log.debug("Request to get FactureGlobale numero & assureurId: {} , {}", numero, assureurId);
        return factureGlobaleRepository.findFgByNumeroByStructure(numero, assureurId)
                .map(factureGlobaleMapper::toDto);
    }

    @Transactional(readOnly = true)
    public Optional<FactureGlobaleDTO> findFgByNumeroByStructureByIdFg(String numero, Long assureurId, Long idFg) {
        log.debug("Request to get FactureGlobale numero & assureurId: {} , {}", numero, assureurId);
        return factureGlobaleRepository.findFgByNumeroByStructureByIdFg(numero, assureurId, idFg)
                .map(factureGlobaleMapper::toDto);
    }

    @Transactional(readOnly = true)
    public Page<FactureGlobaleDTO> findByPagingCriteria(Pageable pageable, Long regionId, Long typeStructureId,
            Long assureurId, Long prestataireId, LocalDate dateDebut, LocalDate dateFin, Double montantInferieur,
            Double montantSuperieur, EtatFactureGlobale etat, String numeroFactureGlobale) {

        Specification spec = new Specification<FactureGlobale>() {
            @Override
            public Predicate toPredicate(Root<FactureGlobale> root, CriteriaQuery<?> query,
                    CriteriaBuilder criteriaBuilder) {
                List<Predicate> predicates = new ArrayList<>();

                if (!numeroFactureGlobale.equals("")) {
                    log.debug("numeroFactureGlobale: {}", numeroFactureGlobale);
                    predicates
                            .add(criteriaBuilder.and(criteriaBuilder.equal(root.get("numero"), numeroFactureGlobale)));
                }

                if (regionId != 0) {
                    log.debug("regionId: {}", regionId);
                    predicates.add(criteriaBuilder.and(criteriaBuilder.equal(root.get("regionId"), regionId)));
                }

                if (typeStructureId != 0) {
                    log.debug("typeStructureId: {}", typeStructureId);
                    predicates.add(
                            criteriaBuilder.and(criteriaBuilder.equal(root.get("typeStructureId"), typeStructureId)));
                }

                if (prestataireId != 0) {
                    log.debug("prestataireId: {}", prestataireId);
                    predicates
                            .add(criteriaBuilder.and(criteriaBuilder.equal(root.get("prestataireId"), prestataireId)));
                }

                if (assureurId != 0) {
                    log.debug("assureurId: {}", assureurId);
                    predicates.add(criteriaBuilder.and(criteriaBuilder.equal(root.get("assureurId"), assureurId)));
                }

                if (etat != null) {
                    log.debug("etat: {}", etat);
                    predicates.add(criteriaBuilder.and(criteriaBuilder.equal(root.get("etat"), etat)));
                }

                if (dateDebut != null) {
                    log.debug("dateDebut: {}", dateDebut);
                    predicates.add(criteriaBuilder
                            .and(criteriaBuilder.greaterThanOrEqualTo(root.get("dateDebut"), dateDebut)));
                }

                if (dateFin != null) {
                    log.debug("dateFin: {}", dateFin);
                    predicates
                            .add(criteriaBuilder.and(criteriaBuilder.lessThanOrEqualTo(root.get("dateFin"), dateFin)));
                }

                if (montantInferieur != 0) {
                    log.debug("montantInferieur: {}", montantInferieur);
                    predicates.add(criteriaBuilder
                            .and(criteriaBuilder.lessThanOrEqualTo(root.get("montant"), montantInferieur)));
                }

                if (montantSuperieur != 0) {
                    log.debug("montantSuperieur: {}", montantSuperieur);
                    predicates.add(criteriaBuilder
                            .and(criteriaBuilder.greaterThanOrEqualTo(root.get("montant"), montantSuperieur)));
                }

                // predicates.add(criteriaBuilder.and(criteriaBuilder.desc(root.get("dateEmission"))));

                return criteriaBuilder.and(predicates.toArray(new Predicate[predicates.size()]));
            }
        };

        Page<FactureGlobale> page = factureGlobaleRepository.findAll(spec, pageable);

        page.getTotalElements(); // get total elements
        page.getTotalPages(); // get total pages

        return page.map(factureGlobaleMapper::toDto); // get List of Employee
    }

    public Page<FactureGlobaleDTO> findByPagingCriteriaSR(Pageable pageable, Long departementId, Long typeStructureId,
            Long assureurId, Long prestataireId, LocalDate dateDebut, LocalDate dateFin, Double montantInferieur,
            Double montantSuperieur, EtatFactureGlobale etat, String numeroFactureGlobale) {

        Specification spec = new Specification<FactureGlobale>() {
            @Override
            public Predicate toPredicate(Root<FactureGlobale> root, CriteriaQuery<?> query,
                    CriteriaBuilder criteriaBuilder) {
                List<Predicate> predicates = new ArrayList<>();

                if (!numeroFactureGlobale.equals("")) {
                    log.debug("numeroFactureGlobale: {}", numeroFactureGlobale);
                    predicates
                            .add(criteriaBuilder.and(criteriaBuilder.equal(root.get("numero"), numeroFactureGlobale)));
                }

                if (departementId != 0) {
                    log.debug("regionId: {}", departementId);
                    predicates
                            .add(criteriaBuilder.and(criteriaBuilder.equal(root.get("departementId"), departementId)));
                }

                if (typeStructureId != 0) {
                    log.debug("typeStructureId: {}", typeStructureId);
                    predicates.add(
                            criteriaBuilder.and(criteriaBuilder.equal(root.get("typeStructureId"), typeStructureId)));
                }

                if (prestataireId != 0) {
                    log.debug("prestataireId: {}", prestataireId);
                    predicates
                            .add(criteriaBuilder.and(criteriaBuilder.equal(root.get("prestataireId"), prestataireId)));
                }

                if (etat != null) {
                    log.debug("etat: {}", etat);
                    predicates.add(criteriaBuilder.and(criteriaBuilder.equal(root.get("etat"), etat)));
                }

                if (dateDebut != null) {
                    log.debug("dateDebut: {}", dateDebut);
                    predicates.add(criteriaBuilder
                            .and(criteriaBuilder.greaterThanOrEqualTo(root.get("dateDebut"), dateDebut)));
                }

                if (dateFin != null) {
                    log.debug("dateFin: {}", dateFin);
                    predicates
                            .add(criteriaBuilder.and(criteriaBuilder.lessThanOrEqualTo(root.get("dateFin"), dateFin)));
                }

                if (montantInferieur != 0) {
                    log.debug("montantInferieur: {}", montantInferieur);
                    predicates.add(criteriaBuilder
                            .and(criteriaBuilder.lessThanOrEqualTo(root.get("montant"), montantInferieur)));
                }

                if (montantSuperieur != 0) {
                    log.debug("montantSuperieur: {}", montantSuperieur);
                    predicates.add(criteriaBuilder
                            .and(criteriaBuilder.greaterThanOrEqualTo(root.get("montant"), montantSuperieur)));
                }

                return criteriaBuilder.and(predicates.toArray(new Predicate[predicates.size()]));
            }
        };

        Page<FactureGlobale> page = factureGlobaleRepository.findAll(spec, pageable);

        page.getTotalElements(); // get total elements
        page.getTotalPages(); // get total pages

        return page.map(factureGlobaleMapper::toDto); // get List of Employee
    }

    public Page<FactureGlobaleDTO> findByPagingCriteriaNC(Pageable pageable, Long regionId, Long typeStructureId,
            Long assureurId, Long prestataireId, LocalDate dateDebut, LocalDate dateFin, Double montantInferieur,
            Double montantSuperieur, EtatFactureGlobale etat, String numeroFactureGlobale) {

        Specification spec = new Specification<FactureGlobale>() {
            @Override
            public Predicate toPredicate(Root<FactureGlobale> root, CriteriaQuery<?> query,
                    CriteriaBuilder criteriaBuilder) {
                List<Predicate> predicates = new ArrayList<>();

                if (!numeroFactureGlobale.equals("")) {
                    log.debug("numeroFactureGlobale: {}", numeroFactureGlobale);
                    predicates
                            .add(criteriaBuilder.and(criteriaBuilder.equal(root.get("numero"), numeroFactureGlobale)));
                }

                if (regionId != 0) {
                    log.debug("regionIdzzzz: {}", regionId);
                    predicates.add(criteriaBuilder.and(criteriaBuilder.equal(root.get("regionId"), regionId)));
                }

                if (typeStructureId != 0) {
                    log.debug("typeStructureId: {}", typeStructureId);
                    predicates.add(
                            criteriaBuilder.and(criteriaBuilder.equal(root.get("typeStructureId"), typeStructureId)));
                }

                if (prestataireId != 0) {
                    log.debug("prestataireId: {}", prestataireId);
                    predicates
                            .add(criteriaBuilder.and(criteriaBuilder.equal(root.get("prestataireId"), prestataireId)));
                }

                if (etat != null) {
                    log.debug("etat: {}", etat);

                    predicates.add(criteriaBuilder.and(criteriaBuilder.equal(root.get("etat"), etat)));
                }

                Boolean estGratuit = true;

                predicates.add(criteriaBuilder.and(criteriaBuilder.equal(root.get("estGratuit"), estGratuit)));

                if (dateDebut != null) {
                    log.debug("dateDebut: {}", dateDebut);
                    predicates.add(criteriaBuilder
                            .and(criteriaBuilder.greaterThanOrEqualTo(root.get("dateDebut"), dateDebut)));
                }

                if (dateFin != null) {
                    log.debug("dateFin: {}", dateFin);
                    predicates
                            .add(criteriaBuilder.and(criteriaBuilder.lessThanOrEqualTo(root.get("dateFin"), dateFin)));
                }

                if (montantInferieur != 0) {
                    log.debug("montantInferieur: {}", montantInferieur);
                    predicates.add(criteriaBuilder
                            .and(criteriaBuilder.lessThanOrEqualTo(root.get("montant"), montantInferieur)));
                }

                if (montantSuperieur != 0) {
                    log.debug("montantSuperieur: {}", montantSuperieur);
                    predicates.add(criteriaBuilder
                            .and(criteriaBuilder.greaterThanOrEqualTo(root.get("montant"), montantSuperieur)));
                }

                return criteriaBuilder.and(predicates.toArray(new Predicate[predicates.size()]));
            }
        };

        Page<FactureGlobale> page = factureGlobaleRepository.findAll(spec, pageable);

        page.getTotalElements(); // get total elements
        page.getTotalPages(); // get total pages

        return page.map(factureGlobaleMapper::toDto); // get List of Employee
    }

    @Transactional(readOnly = true)
    public Page<FactureGlobaleDTO> findFactureGlobaleTraitedByPagingCriteria(Pageable pageable, Long regionId,
            Long typeStructureId, Long assureurId, Long prestataireId, LocalDate dateDebut, LocalDate dateFin,
            Double montantInferieur, Double montantSuperieur, String numeroFactureGlobale) {

        Specification spec = new Specification<FactureGlobale>() {
            @Override
            public Predicate toPredicate(Root<FactureGlobale> root, CriteriaQuery<?> query,
                    CriteriaBuilder criteriaBuilder) {
                List<Predicate> predicates = new ArrayList<>();

                EtatFactureGlobale etats[] = new EtatFactureGlobale[] { EtatFactureGlobale.REGLE,
                        EtatFactureGlobale.ACCEPTE, EtatFactureGlobale.REJETE };

                if (!numeroFactureGlobale.equals("")) {
                    log.debug("numeroFactureGlobale: {}", numeroFactureGlobale);
                    predicates
                            .add(criteriaBuilder.and(criteriaBuilder.equal(root.get("numero"), numeroFactureGlobale)));
                }

                if (regionId != 0) {
                    log.debug("regionId: {}", regionId);
                    predicates.add(criteriaBuilder.and(criteriaBuilder.equal(root.get("regionId"), regionId)));
                }

                if (typeStructureId != 0) {
                    log.debug("typeStructureId: {}", typeStructureId);
                    predicates.add(
                            criteriaBuilder.and(criteriaBuilder.equal(root.get("typeStructureId"), typeStructureId)));
                }

                if (prestataireId != 0) {
                    log.debug("prestataireId: {}", prestataireId);
                    predicates
                            .add(criteriaBuilder.and(criteriaBuilder.equal(root.get("prestataireId"), prestataireId)));
                }

                if (assureurId != 0) {
                    log.debug("assureurId: {}", assureurId);
                    predicates.add(criteriaBuilder.and(criteriaBuilder.equal(root.get("assureurId"), assureurId)));
                }

                // criteriaBuilder.in(root.get("etat")).value(etats)
                // root.get("title").in(titles)
                if (etats != null) {
                    log.debug("etat: {}", etats[0]);
                    /*
                     * predicates.add(criteriaBuilder.and(criteriaBuilder.in(root.get("etat")).value
                     * (etats)));
                     */
                    predicates.add(criteriaBuilder.and(root.get("etat").in(etats)));
                }

                if (dateDebut != null) {
                    log.debug("dateDebut: {}", dateDebut);
                    predicates.add(criteriaBuilder
                            .and(criteriaBuilder.greaterThanOrEqualTo(root.get("dateDebut"), dateDebut)));
                }

                if (dateFin != null) {
                    log.debug("dateFin: {}", dateFin);
                    predicates
                            .add(criteriaBuilder.and(criteriaBuilder.lessThanOrEqualTo(root.get("dateFin"), dateFin)));
                }

                if (montantInferieur != 0) {
                    log.debug("montantInferieur: {}", montantInferieur);
                    predicates.add(criteriaBuilder
                            .and(criteriaBuilder.lessThanOrEqualTo(root.get("montant"), montantInferieur)));
                }

                if (montantSuperieur != 0) {
                    log.debug("montantSuperieur: {}", montantSuperieur);
                    predicates.add(criteriaBuilder
                            .and(criteriaBuilder.greaterThanOrEqualTo(root.get("montant"), montantSuperieur)));
                }

                return criteriaBuilder.and(predicates.toArray(new Predicate[predicates.size()]));
            }
        };

        Page<FactureGlobale> page = factureGlobaleRepository.findAll(spec, pageable);

        page.getTotalElements(); // get total elements
        page.getTotalPages(); // get total pages
        return page.map(factureGlobaleMapper::toDto); // get List of Employee
    }

    public Long findTotalFactureGlobalAssureur(Long assureurId) {
        return factureGlobaleRepository.findTotalFactureGlobalAssureur(assureurId);
    }

    public double findMontantTotalFacturesAssureurAregle(Long assureurId) {
        return factureGlobaleRepository.findMontantTotalFacturesAssureurAregle(assureurId);
    }

    // public double findMontantTotalFacturesAssureur(Long assureurId){
    // return factureGlobaleRepository.findMontantTotalFacturesAssureur(assureurId);

    // }

    /**
     * Get all the factureGlobales By critéres
     *
     * @param prestataireId
     * @param dateDebut
     * @param dateFin
     * @param numero
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public List<FactureGlobaleDTO> findAllFactureGlobalesByCriteres(Long prestataireId, Instant dateDebut,
            Instant dateFin, String numero) {
        log.debug("Request to get all FactureGlobales By Criteres");
        return factureGlobaleRepository.findAllFactureGlobalesByCriteres(prestataireId, dateDebut, dateFin, numero)
                .stream()
                .map(factureGlobaleMapper::toDto)
                .collect(Collectors.toCollection(LinkedList::new));
    }

    /**
     * Get all the factureGlobales By District. PAGE
     *
     * @param pageable the pagination information
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<FactureGlobaleDTO> findAllFacturesByDistrict(String codeDistrict, Long idPrestataire, String numero,
            Instant dateDebutFG, Instant dateFinFG, Pageable pageable) {
        log.debug("Request to get all FactureGlobales");
        return factureGlobaleRepository
                .findAllFacturesByDistrict(codeDistrict, idPrestataire, numero, dateDebutFG, dateFinFG, pageable)
                .map(factureGlobaleMapper::toDto);
    }

    /**
     * Get all the factureGlobales By District. PAGE
     *
     * @param pageable the pagination information
     * @return the list of entities
     */
    /*
     * @Transactional(readOnly = true)
     * public Page<FactureGlobaleDTO> findAllFacturesByDistrict( Long idPrestataire,
     * Instant dateDebutFG, Instant dateFinFG, Pageable pageable) {
     * log.debug("Request to get all FactureGlobales");
     * return factureGlobaleRepository.findAllFacturesByDistrict( idPrestataire,
     * dateDebutFG, dateFinFG, pageable)
     * .map(factureGlobaleMapper::toDto);
     * }
     */
    @Transactional(readOnly = true)
    public List<FactureGlobaleDTO> findListAllFacturesForUpdate() {
        return factureGlobaleRepository.findListAllFacturesForUpdate().stream()
                .map(factureGlobaleMapper::toDto)
                .collect(Collectors.toCollection(LinkedList::new));
    }

    public static final String AUTHORIZATION_HEADER = "Authorization";
    @Autowired
    private HttpServletRequest request;

    @Transactional(readOnly = true)
    public IndicateurDTO getAllIndicateurBySearch(Long regionId, Long moisSearch, Long typeBeneficiareSearch,
            Long regimeSearch, Long trancheAgeDebut, Long trancheAgeFin) {
        IndicateurDTO indic = new IndicateurDTO();
        LocalDate date = LocalDate.now();
        ObjectMapper mapper = new ObjectMapper();

        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add(AUTHORIZATION_HEADER, bearerToken);
        HttpEntity<Long[]> requestEntityPersonnePhysique = new HttpEntity<>(headers);

        // Filtre mois
        if (moisSearch != 0 && typeBeneficiareSearch == 0 && regimeSearch == 0 && trancheAgeFin == 0) {
            indic.setNbFactIndiv(factureIndividuelRepository.countAllFacturesIndivByRegionFilterAll(regionId,
                    date.getYear(), Math.toIntExact(moisSearch)));
            indic.setMtnFactTotal(factureIndividuelRepository.countMontantFacturesIndivByRegionFilterAll(regionId,
                    date.getYear(), Math.toIntExact(moisSearch)));
            indic.setNbFactPatient(factureIndividuelRepository.countpatientFIGratuitByRegionFilter(regionId.toString(),
                    date.getYear(), Math.toIntExact(moisSearch)));

            indic.setNbFactEnvoye(factureGlobaleRepository.countAllFactureGlobaleEnvoyeByRegionIdFilter(regionId,
                    date.getYear(), Math.toIntExact(moisSearch)));
            indic.setNbFactRegle(factureGlobaleRepository.contAllFacturesByAssureurTraiteByRegionIdFilter(regionId,
                    date.getYear(), Math.toIntExact(moisSearch)));
            indic.setNbfactTraitement(factureGlobaleRepository.countAllFactureGlobaleEnTraitementByRegionIdFilter(
                    regionId, date.getYear(), Math.toIntExact(moisSearch)));
        }
        // Filtre mois et type benef
        if (moisSearch != 0 && typeBeneficiareSearch != 0 && regimeSearch == 0 && trancheAgeFin == 0) {
            List<FactureIndividuel> l1 = factureIndividuelRepository.listMontantFacturesIndivByRegionFilterAll(regionId,
                    date.getYear(), Math.toIntExact(moisSearch));
            List<FactureIndividuel> l2 = factureIndividuelRepository.listAllFacturesIndivByRegionFilterAll(regionId,
                    date.getYear(), Math.toIntExact(moisSearch));
            List<Client> l3 = factureIndividuelRepository.listpatientFIGratuitByRegionFilter(regionId.toString(),
                    date.getYear(), Math.toIntExact(moisSearch));

        }
        /*
         * // Filtre mois et regime
         * 
         * if (moisSearch != 0 && typeBeneficiareSearch == 0 && regimeSearch != 0 &&
         * trancheAgeFin == 0){}
         * 
         * // Filtre mois et tranche age
         * 
         * if (moisSearch != 0 && typeBeneficiareSearch == 0 && regimeSearch == 0 &&
         * trancheAgeFin != 0){}
         * 
         * // Filtre type benef
         * 
         * if (moisSearch == 0 && typeBeneficiareSearch != 0 && regimeSearch == 0 &&
         * trancheAgeFin == 0){}
         * 
         * // Filtre type benef et regime
         * 
         * if (moisSearch == 0 && typeBeneficiareSearch != 0 && regimeSearch != 0 &&
         * trancheAgeFin == 0){}
         * 
         * // Filtre type benef tranche age
         * 
         * if (moisSearch == 0 && typeBeneficiareSearch != 0 && regimeSearch == 0 &&
         * trancheAgeFin != 0){}
         * if (moisSearch == 0 && typeBeneficiareSearch == 0 && regimeSearch != 0 &&
         * trancheAgeFin == 0){}
         * if (moisSearch == 0 && typeBeneficiareSearch == 0 && regimeSearch != 0 &&
         * trancheAgeFin != 0){}
         * if (moisSearch == 0 && typeBeneficiareSearch == 0 && regimeSearch == 0 &&
         * trancheAgeFin != 0){}
         * if (moisSearch != 0 && typeBeneficiareSearch != 0 && regimeSearch != 0 &&
         * trancheAgeFin == 0){}
         * if (moisSearch != 0 && typeBeneficiareSearch != 0 && regimeSearch == 0 &&
         * trancheAgeFin != 0){}
         * if (moisSearch == 0 && typeBeneficiareSearch != 0 && regimeSearch != 0 &&
         * trancheAgeFin != 0){}
         * if (moisSearch != 0 && typeBeneficiareSearch == 0 && regimeSearch != 0 &&
         * trancheAgeFin != 0){}
         * if (moisSearch != 0 && typeBeneficiareSearch != 0 && regimeSearch != 0 &&
         * trancheAgeFin != 0){}
         */

        return indic;
    }

}
