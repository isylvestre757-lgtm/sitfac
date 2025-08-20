package sn.cmu.sitfac.web.rest;

import sn.cmu.sitfac.config.ApplicationProperties;
import sn.cmu.sitfac.service.FactureGlobaleService;
import sn.cmu.sitfac.service.FactureIndividuelService;
import sn.cmu.sitfac.service.TraitementFactureService;
import sn.cmu.sitfac.web.rest.errors.BadRequestAlertException;
import sn.cmu.sitfac.web.rest.util.HeaderUtil;
import sn.cmu.sitfac.web.rest.util.PaginationUtil;
import sn.cmu.sitfac.service.dto.AdhesionDTO;
import sn.cmu.sitfac.service.dto.FactureGlobaleDTO;
import sn.cmu.sitfac.service.dto.FactureIndividuelDTO;
import sn.cmu.sitfac.service.dto.MutuelleDTO;
import sn.cmu.sitfac.service.dto.TraitementFactureDTO;
import io.github.jhipster.web.util.ResponseUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.net.URI;
import java.net.URISyntaxException;
import java.time.Instant;
import java.util.List;
import java.util.Optional;

import javax.servlet.http.HttpServletRequest;

import sn.cmu.sitfac.domain.enumeration.EtatFactureIndiv;
import sn.cmu.sitfac.domain.enumeration.EtatFactureGlobale;

/**
 * REST controller for managing TraitementFacture.
 */
@RestController
@RequestMapping("/api")
public class TraitementFactureResource {

    private final Logger log = LoggerFactory.getLogger(TraitementFactureResource.class);

    private static final String ENTITY_NAME = "sitfacTraitementFacture";

    private final TraitementFactureService traitementFactureService;

    private final FactureIndividuelService factureIndividuelService;

    private final FactureGlobaleService factureGlobaleService;

    public static final String AUTHORIZATION_HEADER = "Authorization";

    @Autowired
    private HttpServletRequest request;

    @Autowired
    ApplicationProperties applicationProperties;

    public TraitementFactureResource(TraitementFactureService traitementFactureService,
            FactureIndividuelService factureIndividuelService, FactureGlobaleService factureGlobaleService) {
        this.traitementFactureService = traitementFactureService;
        this.factureIndividuelService = factureIndividuelService;
        this.factureGlobaleService = factureGlobaleService;
    }

    /**
     * POST /traitement-factures : Create a new traitementFacture.
     *
     * @param traitementFactureDTO the traitementFactureDTO to create
     * @return the ResponseEntity with status 201 (Created) and with body the new
     *         traitementFactureDTO, or with status 400 (Bad Request) if the
     *         traitementFacture has already an ID
     * @throws URISyntaxException if the Location URI syntax is incorrect
     */
    @PostMapping("/traitement-factures")
    public ResponseEntity<TraitementFactureDTO> createTraitementFacture(
            @RequestBody TraitementFactureDTO traitementFactureDTO) throws URISyntaxException {
        log.debug("REST request to save TraitementFacture : {}", traitementFactureDTO);
        if (traitementFactureDTO.getId() != null) {
            throw new BadRequestAlertException("A new traitementFacture cannot already have an ID", ENTITY_NAME,
                    "idexists");
        }
        traitementFactureDTO.setDateTraitement(Instant.now());

        // TraitementFactureDTO result =
        // traitementFactureIndividuel(traitementFactureDTO);
        TraitementFactureDTO resultTraitementFactureDTO = new TraitementFactureDTO();
        Optional<FactureGlobaleDTO> factGlobaleDTO = factureGlobaleService
                .findOne(traitementFactureDTO.getFactureGlobale().getId());
        if (factGlobaleDTO.isPresent()) {
            FactureGlobaleDTO factureGlobaleDTO = factGlobaleDTO.get();
            if (factureGlobaleDTO.getEtat() == EtatFactureGlobale.RECEPTIONNE
                    || factureGlobaleDTO.getEtat() == EtatFactureGlobale.ACCEPTE) {
                Optional<FactureIndividuelDTO> factIndividuelDTO = factureIndividuelService
                        .findOne(traitementFactureDTO.getFactureIndividuel().getId());

                if (factIndividuelDTO.isPresent()) {
                    FactureIndividuelDTO factureIndividuelDTO = factIndividuelDTO.get();

                    double mntTotal = factureGlobaleDTO.getMontant();
                    double mntTiersPayant = factureGlobaleDTO.getTiersPayant();
                    double mntTicketModerateur = factureGlobaleDTO.getTicketModerateur();
                    if (factureIndividuelDTO.getEtat() == EtatFactureIndiv.REJETE) { // ANNULATION REJET FACTURE
                                                                                     // INDIVIDUELLE
                        mntTotal = mntTotal + factureIndividuelDTO.getMontant();
                        mntTiersPayant = mntTiersPayant + factureIndividuelDTO.getTiersPayant();
                        mntTicketModerateur = mntTicketModerateur + factureIndividuelDTO.getTicketModerateur();
                        factureIndividuelDTO.setEtat(EtatFactureIndiv.ENVOYE);
                        traitementFactureDTO.setEtatTraitement("ANNULATION REJET FACTURE INDIVIDUELLE");
                    } else { // REJET FACTURE INDIVIDUELLE
                        mntTotal = mntTotal - factureIndividuelDTO.getMontant();
                        mntTiersPayant = mntTiersPayant - factureIndividuelDTO.getTiersPayant();
                        mntTicketModerateur = mntTicketModerateur - factureIndividuelDTO.getTicketModerateur();
                        factureIndividuelDTO.setEtat(EtatFactureIndiv.REJETE);
                        traitementFactureDTO.setEtatTraitement("REJET FACTURE INDIVIDUELLE");
                    }

                    resultTraitementFactureDTO = traitementFactureService.save(traitementFactureDTO);

                    FactureIndividuelDTO resultFactureIndividuelDTO = factureIndividuelService
                            .save(factureIndividuelDTO);
                    factureGlobaleDTO.setMontant(mntTotal);
                    factureGlobaleDTO.setTiersPayant(mntTiersPayant);
                    factureGlobaleDTO.setTicketModerateur(mntTicketModerateur);

                    factureGlobaleDTO = factureGlobaleService.save(factureGlobaleDTO);

                    resultTraitementFactureDTO.setFactureGlobale(factureGlobaleDTO);
                    resultTraitementFactureDTO.setFactureIndividuel(resultFactureIndividuelDTO);
                } else {
                    // Facture Individuelle Introuvable
                }
            } else {
                // Etat Facture Globale Ne Permet De Modification
            }
        } else {
            // Facture Globale Introuvable

        }

        return ResponseEntity.created(new URI("/api/traitement-factures/" + resultTraitementFactureDTO.getId()))
                .headers(HeaderUtil.createEntityCreationAlert(ENTITY_NAME,
                        resultTraitementFactureDTO.getId().toString()))
                .body(resultTraitementFactureDTO);
    }

    @Transactional
    private TraitementFactureDTO traitementFactureIndividuel(TraitementFactureDTO traitementFactureDTO) {

        FactureIndividuelDTO factureIndividuelDTO = (factureIndividuelService
                .findOne(traitementFactureDTO.getFactureIndividuel().getId())).get();
        factureIndividuelDTO.setMontant(traitementFactureDTO.getMontant());
        factureIndividuelDTO.setTicketModerateur(traitementFactureDTO.getTicketModerateur());
        factureIndividuelDTO.setTiersPayant(traitementFactureDTO.getTiersPayant());
        TraitementFactureDTO resultTraitementFactureDTO = traitementFactureService.save(traitementFactureDTO);
        FactureIndividuelDTO resultFactureIndividuelDTO = factureIndividuelService.save(factureIndividuelDTO);
        FactureGlobaleDTO factureGlobaleDTO = (factureGlobaleService
                .findOne(traitementFactureDTO.getFactureGlobale().getId())).get();
        Object obj = factureGlobaleService.montantsFactureGlobale(traitementFactureDTO.getAssureurId(),
                traitementFactureDTO.getPrestataireId(), traitementFactureDTO.getFactureGlobale().getId());
        Object[] row = (Object[]) obj;

        System.out.println("Montant = " + row[0]);
        System.out.println("Tiers Payant = " + row[1]);
        System.out.println("Ticket Moderateur = " + row[2]);

        factureGlobaleDTO.setMontant(Double.parseDouble(String.valueOf(row[0])));
        factureGlobaleDTO.setTiersPayant(Double.parseDouble(String.valueOf(row[1])));
        factureGlobaleDTO.setTicketModerateur(Double.parseDouble(String.valueOf(row[2])));

        factureGlobaleDTO = factureGlobaleService.save(factureGlobaleDTO);

        resultTraitementFactureDTO.setFactureGlobale(factureGlobaleDTO);

        return resultTraitementFactureDTO;
    }

    /**
     * PUT /traitement-factures : Updates an existing traitementFacture.
     *
     * @param traitementFactureDTO the traitementFactureDTO to update
     * @return the ResponseEntity with status 200 (OK) and with body the updated
     *         traitementFactureDTO,
     *         or with status 400 (Bad Request) if the traitementFactureDTO is not
     *         valid,
     *         or with status 500 (Internal Server Error) if the
     *         traitementFactureDTO couldn't be updated
     * @throws URISyntaxException if the Location URI syntax is incorrect
     */
    @PutMapping("/traitement-factures")
    public ResponseEntity<TraitementFactureDTO> updateTraitementFacture(
            @RequestBody TraitementFactureDTO traitementFactureDTO) throws URISyntaxException {
        log.debug("REST request to update TraitementFacture : {}", traitementFactureDTO);
        if (traitementFactureDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        TraitementFactureDTO result = traitementFactureService.save(traitementFactureDTO);
        return ResponseEntity.ok()
                .headers(HeaderUtil.createEntityUpdateAlert(ENTITY_NAME, traitementFactureDTO.getId().toString()))
                .body(result);
    }

    /**
     * GET /traitement-factures : get all the traitementFactures.
     *
     * @param pageable the pagination information
     * @return the ResponseEntity with status 200 (OK) and the list of
     *         traitementFactures in body
     */
    @GetMapping("/traitement-factures")
    public ResponseEntity<List<TraitementFactureDTO>> getAllTraitementFactures(Pageable pageable) {
        log.debug("REST request to get a page of TraitementFactures");
        Page<TraitementFactureDTO> page = traitementFactureService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(page, "/api/traitement-factures");
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * GET /traitement-factures/:id : get the "id" traitementFacture.
     *
     * @param id the id of the traitementFactureDTO to retrieve
     * @return the ResponseEntity with status 200 (OK) and with body the
     *         traitementFactureDTO, or with status 404 (Not Found)
     */
    @GetMapping("/traitement-factures/{id}")
    public ResponseEntity<TraitementFactureDTO> getTraitementFacture(@PathVariable Long id) {
        log.debug("REST request to get TraitementFacture : {}", id);
        Optional<TraitementFactureDTO> traitementFactureDTO = traitementFactureService.findOne(id);
        return ResponseUtil.wrapOrNotFound(traitementFactureDTO);
    }

    /**
     * DELETE /traitement-factures/:id : delete the "id" traitementFacture.
     *
     * @param id the id of the traitementFactureDTO to delete
     * @return the ResponseEntity with status 200 (OK)
     */
    @DeleteMapping("/traitement-factures/{id}")
    public ResponseEntity<Void> deleteTraitementFacture(@PathVariable Long id) {
        log.debug("REST request to delete TraitementFacture : {}", id);
        traitementFactureService.delete(id);
        return ResponseEntity.ok().headers(HeaderUtil.createEntityDeletionAlert(ENTITY_NAME, id.toString())).build();
    }

    /**
     * GET /traitement-factures/facture-individuel : get all the traitementFactures.
     *
     * @param pageable the pagination information
     * @return the ResponseEntity with status 200 (OK) and the list of
     *         traitementFactures in body
     */
    @GetMapping("/traitement-factures/facture-individuel")
    public ResponseEntity<List<TraitementFactureDTO>> getAllTraitementFacturesByFactureIndividuel(Pageable pageable,
            @RequestParam(value = "factureIndividuelId") Long factureIndividuelId) {
        log.debug("REST request to get a page of TraitementFactures");
        Page<TraitementFactureDTO> page = traitementFactureService.findTraitementsByFactureIndivId(pageable,
                factureIndividuelId);

        // RECUPERER LA STRUCTURE CORRESPONDANTE
        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add(AUTHORIZATION_HEADER, bearerToken);
        HttpEntity<TraitementFactureDTO> requestEntityAdhesion = new HttpEntity<>(headers);
        HttpEntity<MutuelleDTO> requestEntityMutuelle = new HttpEntity<>(headers);
        try {

            for (TraitementFactureDTO traitementFactureDTO : page.getContent()) {
                MutuelleDTO assureur = new MutuelleDTO();
                ResponseEntity<MutuelleDTO> responseEntityAssureur = restTemplate.exchange(
                        applicationProperties.getRestUrlAdmin() + "/api/mutuelles/"
                                + traitementFactureDTO.getAssureurId(),
                        HttpMethod.GET, requestEntityMutuelle, MutuelleDTO.class);
                assureur = responseEntityAssureur.getBody();

                AdhesionDTO adhesion = new AdhesionDTO();
                log.debug(" URL API :::::::::::::" + applicationProperties.getRestUrlGestam()
                        + "/api/adhesions/personne-physique/" + traitementFactureDTO.getAssureId() + "/structure/"
                        + assureur.getStructure().getId());
                ResponseEntity<AdhesionDTO> responseEntityAdhesion = restTemplate.exchange(
                        applicationProperties.getRestUrlGestam() + "/api/adhesions/personne-physique/"
                                + traitementFactureDTO.getAssureId() + "/structure/" + assureur.getStructure().getId(),
                        HttpMethod.GET, requestEntityAdhesion, AdhesionDTO.class);
                adhesion = responseEntityAdhesion.getBody();
                traitementFactureDTO.setAdhesion(adhesion);

            }
        } catch (Exception e) {
            // TODO: handle exception
        }

        headers = PaginationUtil.generatePaginationHttpHeaders(page, "/api/traitement-factures/facture-individuel");
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * GET /traitement-factures/facture-individuel : get all the traitementFactures.
     *
     * @param pageable the pagination information
     * @return the ResponseEntity with status 200 (OK) and the list of
     *         traitementFactures in body
     */
    @GetMapping("/traitement-factures/facture-individuelUdam")
    public ResponseEntity<List<TraitementFactureDTO>> getAllTraitementFacturesByFactureIndividuelUdam(Pageable pageable,
            @RequestParam(value = "factureIndividuelId") Long factureIndividuelId) {
        log.debug("REST request to get a page of TraitementFactures");
        Page<TraitementFactureDTO> page = traitementFactureService.findTraitementsByFactureIndivId(pageable,
                factureIndividuelId);

        // RECUPERER LA STRUCTURE CORRESPONDANTE
        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add(AUTHORIZATION_HEADER, bearerToken);
        HttpEntity<TraitementFactureDTO> requestEntityAdhesion = new HttpEntity<>(headers);
        HttpEntity<MutuelleDTO> requestEntityMutuelle = new HttpEntity<>(headers);
        try {

            for (TraitementFactureDTO traitementFactureDTO : page.getContent()) {
                MutuelleDTO assureur = new MutuelleDTO();
                ResponseEntity<MutuelleDTO> responseEntityAssureur = restTemplate.exchange(
                        applicationProperties.getRestUrlAdmin() + "/api/mutuelles/"
                                + traitementFactureDTO.getAssureurId(),
                        HttpMethod.GET, requestEntityMutuelle, MutuelleDTO.class);
                assureur = responseEntityAssureur.getBody();

                AdhesionDTO adhesion = new AdhesionDTO();
                /*
                 * log.debug(" URL API :::::::::::::" +
                 * applicationProperties.getRestUrlGestUdam()
                 * + "/api/adhesions/personne-physique/" + traitementFactureDTO.getAssureId() +
                 * "/structure/"
                 * + assureur.getStructure().getId());
                 */
                /*
                 * ResponseEntity<AdhesionDTO> responseEntityAdhesion = restTemplate.exchange(
                 * applicationProperties.getRestUrlGestam() +
                 * "/api/adhesions/personne-physique/"
                 * + traitementFactureDTO.getAssureId() + "/structure/" +
                 * assureur.getStructure().getId(),
                 * HttpMethod.GET, requestEntityAdhesion, AdhesionDTO.class);
                 * adhesion = responseEntityAdhesion.getBody();
                 * traitementFactureDTO.setAdhesion(adhesion);
                 */

            }
        } catch (Exception e) {
            // TODO: handle exception
        }

        headers = PaginationUtil.generatePaginationHttpHeaders(page, "/api/traitement-factures/facture-individuel");
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

}
