package sn.cmu.sitfac.web.rest;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.json.GsonJsonParser;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import io.github.jhipster.web.util.ResponseUtil;
import sn.cmu.sitfac.config.ApplicationProperties;
import sn.cmu.sitfac.domain.FactureGlobale;
import sn.cmu.sitfac.domain.enumeration.EtatFactureGlobale;
import sn.cmu.sitfac.domain.enumeration.EtatFactureIndiv;
import sn.cmu.sitfac.domain.enumeration.EtatRegistreAchat;
import sn.cmu.sitfac.service.DetailFactureGlobalService;
import sn.cmu.sitfac.service.FactureGlobaleRejetService;
import sn.cmu.sitfac.service.FactureGlobaleService;
import sn.cmu.sitfac.service.FactureIndividuelService;
import sn.cmu.sitfac.service.dto.*;
import sn.cmu.sitfac.web.rest.errors.BadRequestAlertException;
import sn.cmu.sitfac.web.rest.util.HeaderUtil;
import sn.cmu.sitfac.web.rest.util.PaginationUtil;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * REST controller for managing FactureGlobale.
 */
@RestController
@RequestMapping("/api")
public class FactureGlobaleResource {

        private final Logger log = LoggerFactory.getLogger(FactureGlobaleResource.class);

        private final FactureGlobaleService factureGlobaleService;

        private final DetailFactureGlobalService detailFactureGlobalService;

        private final FactureIndividuelService factureIndividuelService;

        private final FactureGlobaleRejetService factureGlobaleRejetService;

        public static final String ENTITY_NAME = "sitfacFactureGlobale";

        private Instant v_today;

        @Autowired
        private HttpServletRequest request;

        @Autowired
        ApplicationProperties applicationProperties;

        public static final String AUTHORIZATION_HEADER = "Authorization";

        public FactureGlobaleResource(FactureGlobaleService factureGlobaleService,
                        DetailFactureGlobalService detailFactureGlobalService,
                        FactureIndividuelService factureIndividuelService,
                        FactureGlobaleRejetService factureGlobaleRejetService) {
                this.factureGlobaleService = factureGlobaleService;
                this.detailFactureGlobalService = detailFactureGlobalService;
                this.factureGlobaleRejetService = factureGlobaleRejetService;
                this.factureIndividuelService = factureIndividuelService;
                this.v_today = Instant.now();
        }

        // gestion des factures pour les interfaçages

        /**
         * POST /facture-globalesinterfacage : Create a new factureGlobale.
         *
         * @param factureGlobaleDTO the factureGlobaleDTO to create
         * @return the ResponseEntity with status 201 (Created) and with body the new
         *         factureGlobaleDTO, or with status 400 (Bad Request) if the
         *         factureGlobale has already an ID
         * @throws URISyntaxException if the Location URI syntax is incorrect
         */
        @PostMapping("/facture-globalesinterfacage")
        @Transactional
        public ResponseEntity<FactureGlobaleDTO> createFactureGlobaleInterfacage(
                        @Valid @RequestBody FactureGlobaleDTO factureGlobaleDTO) throws URISyntaxException {
                log.debug("REST request to save FactureGlobale : {}", factureGlobaleDTO);

                if (factureGlobaleDTO.getId() != null) {
                        throw new BadRequestAlertException("A new factureGlobale cannot already have an ID",
                                        ENTITY_NAME, "idexists");
                } else {
                }

                factureGlobaleDTO.setCode(this.generateCodeFactureGlocaleNew(factureGlobaleDTO)); // FG-xxxx
                //log.debug("Maisssssssssssssssss",generateCodeFactureGlocaleNew(factureGlobaleDTO));

                factureGlobaleDTO.setNumero(factureGlobaleDTO.getCode());
                RestTemplate restTemplate = new RestTemplate();
                HttpHeaders headers = new HttpHeaders();
                String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
                headers.setContentType(MediaType.APPLICATION_JSON);
                headers.add(AUTHORIZATION_HEADER, bearerToken);
                HttpEntity<PrestataireDTO> requestEntityPrestataire = new HttpEntity<>(headers);
                HttpEntity<MutuelleDTO> requestEntityMutuelle = new HttpEntity<>(headers);
                PrestataireDTO prestataire = new PrestataireDTO();
                MutuelleDTO mutuelle = new MutuelleDTO();
                ResponseEntity<PrestataireDTO> responseEntityPrestataire = restTemplate.exchange(
                        applicationProperties.getRestUrlAdmin() + "/api/prestataires/" + factureGlobaleDTO.getPrestataireId(), HttpMethod.GET,
                        requestEntityPrestataire, PrestataireDTO.class);
                prestataire = responseEntityPrestataire.getBody();
                log.debug("REST factureGlobaleDTO.getAssureurId() : {}", factureGlobaleDTO.getAssureurId());
                ResponseEntity<MutuelleDTO> responseEntityMutuelle = restTemplate.exchange(
                    applicationProperties.getRestUrlAdmin() + "/api/mutuelles/structure/" + factureGlobaleDTO.getAssureurId(), HttpMethod.GET,
                    requestEntityMutuelle, MutuelleDTO.class);
            mutuelle = responseEntityMutuelle.getBody();
            factureGlobaleDTO.setAssureurId(mutuelle.getId());
            factureGlobaleDTO.setAssureur(mutuelle);

                log.debug("REST mutuelle : {}", mutuelle);
                
                log.debug("REST prestataire : {}", prestataire);

                log.debug("REST typeprestataire : {}", prestataire.getTypePrestataire().getCode());

                factureGlobaleDTO.setCodeDistrict(prestataire.getPyramideSanitaire().getCode());
                factureGlobaleDTO.setCodeTypeStructure(prestataire.getTypePrestataire().getCode());
                factureGlobaleDTO.setTypeStructureId(prestataire.getTypePrestataire().getId());

                factureGlobaleDTO.setInsertDate(Instant.now());
                factureGlobaleDTO.setDateEmission(Instant.now());
            FactureGlobaleDTO resultFactureGlobaleDTO = null ;
                if (factureGlobaleDTO.getCode() != null){
                    resultFactureGlobaleDTO =  factureGlobaleService.save(factureGlobaleDTO);

                    if (factureGlobaleDTO.getListFacturesIndivs() != null) {
                        for (FactureIndividuelDTO facturIndividuel : factureGlobaleDTO.getListFacturesIndivs()) {

                            DetailFactureGlobalDTO detailFactureGlobalDTO = new DetailFactureGlobalDTO();
                            Optional<FactureIndividuelDTO> optionalFIDTO = this.factureIndividuelService
                                .findOne(facturIndividuel.getId());

                            detailFactureGlobalDTO.setFactureGlobaleId(resultFactureGlobaleDTO.getId());
                            detailFactureGlobalDTO.setFactureIndividuelId(optionalFIDTO.get().getId());

                            DetailFactureGlobalDTO resultDetailFactureGlobal = detailFactureGlobalService
                                .save(detailFactureGlobalDTO);
                            // log.debug("REST request to save DetailFactureGlobal :
                            // {}",resultFactureGlobaleDTO);
                            if (resultDetailFactureGlobal.getId() != null) {
                                FactureIndividuelDTO individuelDTO = optionalFIDTO.get();
                                individuelDTO.setEtat(EtatFactureIndiv.GENERE);
                                this.factureIndividuelService.save(individuelDTO);
                            }

                        }

                    }
                }else {
                    throw new BadRequestAlertException("Code facture générée erronée , code structure ou code type structure est null",
                        ENTITY_NAME, "code null");
                }


                return ResponseEntity.created(new URI("/api/facture-globalesinterfacage/" + resultFactureGlobaleDTO.getId()))
                                .headers(HeaderUtil.createEntityCreationAlert(ENTITY_NAME,
                                                resultFactureGlobaleDTO.getId().toString()))
                                .body(resultFactureGlobaleDTO);
        }


        
           /**
         * POST /facture-globales : Create a new factureGlobale.
         *
         * @param factureGlobaleDTO the factureGlobaleDTO to create
         * @return the ResponseEntity with status 201 (Created) and with body the new
         *         factureGlobaleDTO, or with status 400 (Bad Request) if the
         *         factureGlobale has already an ID
         * @throws URISyntaxException if the Location URI syntax is incorrect
         */
        @PostMapping("/facture-globales")
        @Transactional
        public ResponseEntity<FactureGlobaleDTO> createFactureGlobale(
                        @Valid @RequestBody FactureGlobaleDTO factureGlobaleDTO) throws URISyntaxException {
                log.debug("REST request to save FactureGlobale : {}", factureGlobaleDTO);

                if (factureGlobaleDTO.getId() != null) {
                        throw new BadRequestAlertException("A new factureGlobale cannot already have an ID",
                                        ENTITY_NAME, "idexists");
                } else {
                }

                factureGlobaleDTO.setCode(this.generateCodeFactureGlocaleNew(factureGlobaleDTO)); // FG-xxxx
                //log.debug("Maisssssssssssssssss",generateCodeFactureGlocaleNew(factureGlobaleDTO));

                factureGlobaleDTO.setNumero(factureGlobaleDTO.getCode());
                RestTemplate restTemplate = new RestTemplate();
                HttpHeaders headers = new HttpHeaders();
                String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
                headers.setContentType(MediaType.APPLICATION_JSON);
                headers.add(AUTHORIZATION_HEADER, bearerToken);
                HttpEntity<PrestataireDTO> requestEntityPrestataire = new HttpEntity<>(headers);
                PrestataireDTO prestataire = new PrestataireDTO();
                ResponseEntity<PrestataireDTO> responseEntityPrestataire = restTemplate.exchange(
                        applicationProperties.getRestUrlAdmin() + "/api/prestataires/" + factureGlobaleDTO.getPrestataireId(), HttpMethod.GET,
                        requestEntityPrestataire, PrestataireDTO.class);
                prestataire = responseEntityPrestataire.getBody();
                log.debug("REST prestataire : {}", prestataire);

                log.debug("REST typeprestataire : {}", prestataire.getTypePrestataire().getCode());

                factureGlobaleDTO.setCodeDistrict(prestataire.getPyramideSanitaire().getCode());
                factureGlobaleDTO.setCodeTypeStructure(prestataire.getTypePrestataire().getCode());
                factureGlobaleDTO.setTypeStructureId(prestataire.getTypePrestataire().getId());

                factureGlobaleDTO.setInsertDate(Instant.now());
                factureGlobaleDTO.setDateEmission(Instant.now());
            FactureGlobaleDTO resultFactureGlobaleDTO = null ;
                if (factureGlobaleDTO.getCode() != null){
                    resultFactureGlobaleDTO =  factureGlobaleService.save(factureGlobaleDTO);

                    if (factureGlobaleDTO.getListFacturesIndivs() != null) {
                        for (FactureIndividuelDTO facturIndividuel : factureGlobaleDTO.getListFacturesIndivs()) {

                            DetailFactureGlobalDTO detailFactureGlobalDTO = new DetailFactureGlobalDTO();
                            Optional<FactureIndividuelDTO> optionalFIDTO = this.factureIndividuelService
                                .findOne(facturIndividuel.getId());

                            detailFactureGlobalDTO.setFactureGlobaleId(resultFactureGlobaleDTO.getId());
                            detailFactureGlobalDTO.setFactureIndividuelId(optionalFIDTO.get().getId());

                            DetailFactureGlobalDTO resultDetailFactureGlobal = detailFactureGlobalService
                                .save(detailFactureGlobalDTO);
                            // log.debug("REST request to save DetailFactureGlobal :
                            // {}",resultFactureGlobaleDTO);
                            if (resultDetailFactureGlobal.getId() != null) {
                                FactureIndividuelDTO individuelDTO = optionalFIDTO.get();
                                individuelDTO.setEtat(EtatFactureIndiv.GENERE);
                                this.factureIndividuelService.save(individuelDTO);
                            }

                        }

                    }
                }else {
                    throw new BadRequestAlertException("Code facture générée erronée , code structure ou code type structure est null",
                        ENTITY_NAME, "code null");
                }


                return ResponseEntity.created(new URI("/api/facture-globales/" + resultFactureGlobaleDTO.getId()))
                                .headers(HeaderUtil.createEntityCreationAlert(ENTITY_NAME,
                                                resultFactureGlobaleDTO.getId().toString()))
                                .body(resultFactureGlobaleDTO);
        }

        /**
         * POST /facture-globales/generer : Create a new factureGlobale.
         *
         * @param factureGlobaleDTO the factureGlobaleDTO to create
         * @return the ResponseEntity with status 201 (Created) and with body the new
         *         factureGlobaleDTO, or with status 400 (Bad Request) if the
         *         factureGlobale has already an ID
         * @throws URISyntaxException if the Location URI syntax is incorrect
         */
        @PostMapping("/facture-globales/generer")
        @Transactional
        public ResponseEntity<FactureGlobaleDTO> genererFactureGlobale(
                        @Valid @RequestBody FactureGlobaleDTO factureGlobaleDTO) throws URISyntaxException {
                log.debug("REST request to save FactureGlobale : {}", factureGlobaleDTO);
                if (factureGlobaleDTO.getId() != null) {
                        throw new BadRequestAlertException("A new factureGlobale cannot already have an ID",
                                        ENTITY_NAME, "idexists");
                }
                factureGlobaleDTO.setCode(this.generateCodeFactureGlocale()); // FG-xxxx
                factureGlobaleDTO.setNumero(factureGlobaleDTO.getCode());
                RestTemplate restTemplate = new RestTemplate();
                HttpHeaders headers = new HttpHeaders();
                String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
                headers.setContentType(MediaType.APPLICATION_JSON);
                headers.add(AUTHORIZATION_HEADER, bearerToken);
                HttpEntity<PrestataireDTO> requestEntityPrestataire = new HttpEntity<>(headers);
                PrestataireDTO prestataire = new PrestataireDTO();
                ResponseEntity<PrestataireDTO> responseEntityPrestataire = restTemplate.exchange(
                        applicationProperties.getRestUrlAdmin() + "/api/prestataires/" + factureGlobaleDTO.getPrestataireId(), HttpMethod.GET,
                        requestEntityPrestataire, PrestataireDTO.class);
                prestataire = responseEntityPrestataire.getBody();
                log.debug("REST prestataire : {}", prestataire);

                factureGlobaleDTO.setCodeDistrict(prestataire.getPyramideSanitaire().getCode());

                factureGlobaleDTO.setInsertDate(Instant.now());
                factureGlobaleDTO.setDateEmission(Instant.now());
                FactureGlobaleDTO resultFactureGlobaleDTO = factureGlobaleService.save(factureGlobaleDTO);

                if (factureGlobaleDTO.getListFacturesIndivs() != null) {
                        for (FactureIndividuelDTO facturIndividuel : factureGlobaleDTO.getListFacturesIndivs()) {

                                DetailFactureGlobalDTO detailFactureGlobalDTO = new DetailFactureGlobalDTO();
                                Optional<FactureIndividuelDTO> optionalFIDTO = this.factureIndividuelService
                                                .findOne(facturIndividuel.getId());

                                detailFactureGlobalDTO.setFactureGlobaleId(resultFactureGlobaleDTO.getId());
                                detailFactureGlobalDTO.setFactureIndividuelId(optionalFIDTO.get().getId());

                                DetailFactureGlobalDTO resultDetailFactureGlobal = detailFactureGlobalService
                                                .save(detailFactureGlobalDTO);
                                log.debug("REST request to save DetailFactureGlobal : {}", resultFactureGlobaleDTO);
                                if (resultDetailFactureGlobal.getId() != null) {
                                        FactureIndividuelDTO individuelDTO = optionalFIDTO.get();
                                        individuelDTO.setEtat(EtatFactureIndiv.GENERE);
                                        this.factureIndividuelService.save(individuelDTO);
                                }

                        }

                }

                return ResponseEntity.created(new URI("/api/facture-globales/" + resultFactureGlobaleDTO.getId()))
                                .headers(HeaderUtil.createEntityCreationAlert(ENTITY_NAME,
                                                resultFactureGlobaleDTO.getId().toString()))
                                .body(resultFactureGlobaleDTO);
        }

        /**
         * PUT /facture-globales : Updates an existing factureGlobale.
         *
         * @param factureGlobaleDTO the factureGlobaleDTO to update
         * @return the ResponseEntity with status 200 (OK) and with body the updated
         *         factureGlobaleDTO, or with status 400 (Bad Request) if the
         *         factureGlobaleDTO is not valid, or with status 500 (Internal Server
         *         Error) if the factureGlobaleDTO couldn't be updated
         * @throws URISyntaxException if the Location URI syntax is incorrect
         */
        @PutMapping("/facture-globales")
        public ResponseEntity<FactureGlobaleDTO> updateFactureGlobale(
                        @Valid @RequestBody FactureGlobaleDTO factureGlobaleDTO) throws URISyntaxException {
                // log.debug("REST request to update FactureGlobale : {}", factureGlobaleDTO);
                if (factureGlobaleDTO.getId() == null) {
                        throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
                }
                factureGlobaleDTO.setUpdateDate(Instant.now());
                FactureGlobaleDTO result = factureGlobaleService.save(factureGlobaleDTO);
                return ResponseEntity.ok().headers(
                                HeaderUtil.createEntityUpdateAlert(ENTITY_NAME, factureGlobaleDTO.getId().toString()))
                                .body(result);
        }

        /**
         * POST /facture-globales : Create a new factureGlobale pour udam.
         *
         * @param factureGlobaleDTO the factureGlobaleDTO to create
         * @return the ResponseEntity with status 201 (Created) and with body the new
         *         factureGlobaleDTO, or with status 400 (Bad Request) if the
         *         factureGlobale has already an ID
         * @throws URISyntaxException if the Location URI syntax is incorrect
         */
        @PostMapping("/facture-globales/saisie-manuel")
        @Transactional
        public ResponseEntity<FactureGlobaleDTO> createFactureGlobaleSaisieManuel(
                        @Valid @RequestBody FactureGlobaleDTO factureGlobaleDTO) throws URISyntaxException {
                // log.debug("REST request to save FactureGlobale : {}", factureGlobaleDTO);
                if (factureGlobaleDTO.getId() != null) {
                        throw new BadRequestAlertException("A new factureGlobale cannot already have an ID",
                                        ENTITY_NAME, "idexists");
                }
                Optional<FactureGlobaleDTO> fOptional = factureGlobaleService
                                .findFgByNumeroByStructure(factureGlobaleDTO.getNumero(),
                                                factureGlobaleDTO.getAssureurId());
                if (fOptional.isPresent()) {
                        throw new BadRequestAlertException("Ce numéro de facture existe déja",
                                        ENTITY_NAME, "Ce numéro de facture existe déja");
                }

                if (factureGlobaleDTO.getMontant() < 0d) {
                        log.info("factureGlobaleDTO.getMontant()----------------------- : {}",
                                        factureGlobaleDTO.getMontant());
                        throw new BadRequestAlertException("le montant ne doit pas etre négatif", ENTITY_NAME,
                                        " le montant ne doit pas etre négatif");
                }

                if (factureGlobaleDTO.getNbrFacturesIndiv() < 0) {
                        log.info("factureGlobaleDTO.getMontant()----------------------- : {}",
                                        factureGlobaleDTO.getNbrFacturesIndiv());
                        throw new BadRequestAlertException("le nombre de factures individuels ne doit pas etre négatif",
                                        ENTITY_NAME, " le nombre de factures individuels ne doit pas etre négatif");
                }

                RestTemplate restTemplate = new RestTemplate();
                HttpHeaders headers = new HttpHeaders();
                String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
                headers.setContentType(MediaType.APPLICATION_JSON);
                headers.add(AUTHORIZATION_HEADER, bearerToken);
                HttpEntity<PrestataireDTO> requestEntityPrestataire = new HttpEntity<>(headers);
                PrestataireDTO prestataire = new PrestataireDTO();
                ResponseEntity<PrestataireDTO> responseEntityPrestataire = restTemplate.exchange(
                        applicationProperties.getRestUrlAdmin() + "/api/prestataires/" + factureGlobaleDTO.getPrestataireId(), HttpMethod.GET,
                        requestEntityPrestataire, PrestataireDTO.class);
                prestataire = responseEntityPrestataire.getBody();
                log.debug("REST prestataire : {}", prestataire);
                factureGlobaleDTO.setCode(this.generateCodeFactureGlocaleNew(factureGlobaleDTO)); // FG-xxxx
                factureGlobaleDTO.setInsertDate(Instant.now());
                factureGlobaleDTO.setCodeDistrict(prestataire.getPyramideSanitaire().getCode());

                FactureGlobaleDTO resultFactureGlobaleDTO = null ;
                if (factureGlobaleDTO.getCode() != null) {
                    resultFactureGlobaleDTO  = factureGlobaleService.save(factureGlobaleDTO);



                    headers.setContentType(MediaType.APPLICATION_JSON);
                    headers.add(AUTHORIZATION_HEADER, bearerToken);
                    HttpEntity<CategorieDepenseDTO> requestEntityCategorieDepense = new HttpEntity<>(headers);
                    HttpEntity<MutuelleDTO> requestEntityMutuelle = new HttpEntity<>(headers);



                    ResponseEntity<CategorieDepenseDTO> responseEntityCategorieDepense =  restTemplate.exchange(
                        applicationProperties.getRestUrlFinance()
                            + "/api/categorie-depenses/code?code=PRESTATION",
                        HttpMethod.GET, requestEntityCategorieDepense, CategorieDepenseDTO.class);



                    MutuelleDTO assureur = new MutuelleDTO();
                    ResponseEntity<MutuelleDTO> responseEntityAssureur = restTemplate.exchange(
                        applicationProperties.getRestUrlAdmin() + "/api/mutuelles/"
                            + factureGlobaleDTO.getAssureurId(),
                        HttpMethod.GET, requestEntityMutuelle, MutuelleDTO.class);
                    assureur = responseEntityAssureur.getBody();


                    RegistreAchatDTO registreAchatDTO = new RegistreAchatDTO();
                    registreAchatDTO.setCategorieDepense(responseEntityCategorieDepense.getBody());
                    Instant instantDateTime = Instant.now();
                    registreAchatDTO.setDateEnregistrement(resultFactureGlobaleDTO.getInsertDate());
                    registreAchatDTO.setDateReception(resultFactureGlobaleDTO.getDateReception());
                    registreAchatDTO.setDateInsert(instantDateTime);
                    registreAchatDTO.setDescription(resultFactureGlobaleDTO.getDescription());
                    registreAchatDTO.setEtat(EtatRegistreAchat.IMPAYE);
                    registreAchatDTO.setFournisseur(prestataire.getStructure().getLibelle());
                    registreAchatDTO.setLibelle(resultFactureGlobaleDTO.getDescription());
                    registreAchatDTO.setMontant(resultFactureGlobaleDTO.getMontant());
                    registreAchatDTO.setMontantRestant(resultFactureGlobaleDTO.getMontant());
                    registreAchatDTO.setPrestataireId(resultFactureGlobaleDTO.getPrestataireId());
                    registreAchatDTO.setReferenceFacture(resultFactureGlobaleDTO.getNumero());
                    registreAchatDTO.setStructureAssureurId(assureur.getStructure().getId());
                    // registreAchatDTO.setUserIdInsert(userIdInsert);

                    HttpEntity<RegistreAchatDTO> requestEntityRegistreAchat = new HttpEntity<>(registreAchatDTO,
                        headers);

                    registreAchatDTO = restTemplate.postForObject(
                        applicationProperties.getRestUrlFinance() + "/api/registre-achats",
                        requestEntityRegistreAchat,
                        RegistreAchatDTO.class);








                }else {
                    throw new BadRequestAlertException("Le code type structure ou code structure est null",
                        ENTITY_NAME, "Le code type structure ou code structure est null ");
                }

                return ResponseEntity.created(new URI("/api/facture-globales/" + resultFactureGlobaleDTO.getId()))
                                .headers(HeaderUtil.createEntityCreationAlert(ENTITY_NAME,
                                                resultFactureGlobaleDTO.getId().toString()))
                                .body(resultFactureGlobaleDTO);
        }

    @PostMapping("/facture-globales/saisie-manuel/Import")
    @Transactional
    public ResponseEntity<FactureGlobaleDTO> createFactureGlobaleSaisieManuelImport(
        @Valid @RequestBody ModelFactureSaisieDTO facture) throws URISyntaxException {
        // log.debug("REST request to save FactureGlobale : {}", factureGlobaleDTO);
        FactureGlobaleDTO factureGlobaleDTO= new FactureGlobaleDTO();

        Optional<FactureGlobaleDTO> fOptional = factureGlobaleService
            .findFgByNumeroByStructure(factureGlobaleDTO.getNumero(),
                factureGlobaleDTO.getAssureurId());
        RestTemplate restTemplate = new RestTemplate();

        if (fOptional.isPresent()) {
            throw new BadRequestAlertException("Ce numéro de facture existe déja",
                ENTITY_NAME, "Ce numéro de facture existe déja");
        }

        if (factureGlobaleDTO.getMontant() < 0d) {
            log.info("factureGlobaleDTO.getMontant()----------------------- : {}",
                factureGlobaleDTO.getMontant());
            throw new BadRequestAlertException("le montant ne doit pas etre négatif", ENTITY_NAME,
                " le montant ne doit pas etre négatif");
        }

        if (factureGlobaleDTO.getNbrFacturesIndiv() < 0) {
            log.info("factureGlobaleDTO.getMontant()----------------------- : {}",
                factureGlobaleDTO.getNbrFacturesIndiv());
            throw new BadRequestAlertException("le nombre de factures individuels ne doit pas etre négatif",
                ENTITY_NAME, " le nombre de factures individuels ne doit pas etre négatif");
        }

        HttpHeaders headers = new HttpHeaders();
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add(AUTHORIZATION_HEADER, bearerToken);
        HttpEntity<TypeBeneficiaireDTO> requestEntityTypeBeneficiaire = new HttpEntity<>(headers);
        HttpEntity<StructureDTO> requestEntityStructure= new HttpEntity<>(headers);


        ResponseEntity<TypeBeneficiaireDTO> responseEntityTypeBeneficiaire = restTemplate
            .exchange(
                applicationProperties.getRestUrlGestUdam()
                    + "/api/type-beneficiaires/byLibelleOne?structureId="
                    + facture.getTypeBeneficiaire()
                    + "&motCles="+ facture,
                HttpMethod.GET, requestEntityTypeBeneficiaire,
                TypeBeneficiaireDTO.class);

        ResponseEntity<StructureDTO> responseEntityStructure= restTemplate
            .exchange(
                applicationProperties.getRestUrlAdmin()
                    + "/api/structures/byLibelle?libelleStructure="
                    + facture.getStructure(),
                HttpMethod.GET, requestEntityStructure,
                StructureDTO.class);


                HttpEntity<PrestataireDTO> requestEntityPrestataire = new HttpEntity<>(headers);
                PrestataireDTO prestataire = new PrestataireDTO();
                ResponseEntity<PrestataireDTO> responseEntityPrestataire = restTemplate.exchange(
                        applicationProperties.getRestUrlAdmin() + "/api/prestataires/" + factureGlobaleDTO.getPrestataireId(), HttpMethod.GET,
                        requestEntityPrestataire, PrestataireDTO.class);
                prestataire = responseEntityPrestataire.getBody();
                log.debug("REST prestataire : {}", prestataire);
        factureGlobaleDTO.setCode(this.generateCodeFactureGlocaleNew(factureGlobaleDTO)); // FG-xxxx
        factureGlobaleDTO.setInsertDate(Instant.now());
        factureGlobaleDTO.setCodeDistrict(prestataire.getPyramideSanitaire().getCode());

        FactureGlobaleDTO resultFactureGlobaleDTO = null ;
        if (factureGlobaleDTO.getCode() != null) {
            resultFactureGlobaleDTO  = factureGlobaleService.save(factureGlobaleDTO);

        }else {
            throw new BadRequestAlertException("Le code type structure ou code structure est null",
                ENTITY_NAME, "Le code type structure ou code structure est null ");
        }

        return ResponseEntity.created(new URI("/api/facture-globales/" + resultFactureGlobaleDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(ENTITY_NAME,
                resultFactureGlobaleDTO.getId().toString()))
            .body(resultFactureGlobaleDTO);
    }



    /**
     * PUT /facture-globales : Updates an existing factureGlobale.
     *
     * @param factureGlobaleDTO the factureGlobaleDTO to update
     * @return the ResponseEntity with status 200 (OK) and with body the updated
     *         factureGlobaleDTO, or with status 400 (Bad Request) if the
     *         factureGlobaleDTO is not valid, or with status 500 (Internal Server
     *         Error) if the factureGlobaleDTO couldn't be updated
     * @throws URISyntaxException if the Location URI syntax is incorrect
     */
        @PutMapping("/facture-globales/saisie-manuel")
        public ResponseEntity<FactureGlobaleDTO> updateFactureGlobaleSaisieManuel(
                        @Valid @RequestBody FactureGlobaleDTO factureGlobaleDTO) throws URISyntaxException {
                log.debug("REST request to update FactureGlobale : {}", factureGlobaleDTO);
                if (factureGlobaleDTO.getId() == null) {
                        throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
                }

                Optional<FactureGlobaleDTO> fOptional = factureGlobaleService.findFgByNumeroByStructureByIdFg(
                                factureGlobaleDTO.getNumero(), factureGlobaleDTO.getAssureurId(),
                                factureGlobaleDTO.getId());
                if (fOptional.isPresent()) {
                        throw new BadRequestAlertException("Ce numéro de facture existe déja",
                                        ENTITY_NAME, "Ce numéro de facture existe déja");
                }

                if (factureGlobaleDTO.getMontant() < 0d) {
                        log.info("factureGlobaleDTO.getMontant()----------------------- : {}",
                                        factureGlobaleDTO.getMontant());
                        throw new BadRequestAlertException("le montant ne doit pas etre négatif", ENTITY_NAME,
                                        " le montant ne doit pas etre négatif");
                }

                if (factureGlobaleDTO.getNbrFacturesIndiv() < 0) {
                        log.info("factureGlobaleDTO.getMontant()----------------------- : {}",
                                        factureGlobaleDTO.getNbrFacturesIndiv());
                        throw new BadRequestAlertException("le nombre de factures individuels ne doit pas etre négatif",
                                        ENTITY_NAME, " le nombre de factures individuels ne doit pas etre négatif");
                }

                factureGlobaleDTO.setUpdateDate(Instant.now());
                RestTemplate restTemplate = new RestTemplate();
                HttpHeaders headers = new HttpHeaders();
                String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
                headers.setContentType(MediaType.APPLICATION_JSON);
                headers.add(AUTHORIZATION_HEADER, bearerToken);
                HttpEntity<PrestataireDTO> requestEntityPrestataire = new HttpEntity<>(headers);
                PrestataireDTO prestataire = new PrestataireDTO();
                ResponseEntity<PrestataireDTO> responseEntityPrestataire = restTemplate.exchange(
                        applicationProperties.getRestUrlAdmin() + "/api/prestataires/" + factureGlobaleDTO.getPrestataireId(), HttpMethod.GET,
                        requestEntityPrestataire, PrestataireDTO.class);
                prestataire = responseEntityPrestataire.getBody();

                factureGlobaleDTO.setCodeDistrict(prestataire.getPyramideSanitaire().getCode());

                FactureGlobaleDTO result = factureGlobaleService.save(factureGlobaleDTO);
                return ResponseEntity.ok().headers(
                                HeaderUtil.createEntityUpdateAlert(ENTITY_NAME, factureGlobaleDTO.getId().toString()))
                                .body(result);
        }

        /**
         * PUT /facture-globales : Updates an existing factureGlobale.
         *
         * @param factureGlobaleDTO the factureGlobaleDTO to update
         * @return the ResponseEntity with status 200 (OK) and with body the updated
         *         factureGlobaleDTO, or with status 400 (Bad Request) if the
         *         factureGlobaleDTO is not valid, or with status 500 (Internal Server
         *         Error) if the factureGlobaleDTO couldn't be updated
         * @throws URISyntaxException if the Location URI syntax is incorrect
         */
        @PutMapping("/facture-globales/validation")
        public ResponseEntity<FactureGlobaleDTO> validationFactureGlobale(
                        @Valid @RequestBody FactureGlobaleDTO factureGlobaleDTO) throws URISyntaxException {
                // log.debug("REST request to update FactureGlobale : {}", factureGlobaleDTO);
                if (factureGlobaleDTO.getId() == null) {
                        throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
                }
                factureGlobaleDTO.setUpdateDate(Instant.now());
                FactureGlobaleDTO result = factureGlobaleService.save(factureGlobaleDTO);

                return ResponseEntity.ok().headers(
                                HeaderUtil.createEntityUpdateAlert(ENTITY_NAME, factureGlobaleDTO.getId().toString()))
                                .body(result);
        }

        /**
         * PUT /facture-globales : Updates an existing factureGlobale.
         *
         * @param factureGlobaleDTO the factureGlobaleDTO to update
         * @return the ResponseEntity with status 200 (OK) and with body the updated
         *         factureGlobaleDTO, or with status 400 (Bad Request) if the
         *         factureGlobaleDTO is not valid, or with status 500 (Internal Server
         *         Error) if the factureGlobaleDTO couldn't be updated
         * @throws URISyntaxException if the Location URI syntax is incorrect
         */

        @PutMapping("/facture-globales/traitement")
        @Transactional
        public ResponseEntity<FactureGlobaleDTO> taritementFactureGlobale(
                        @Valid @RequestBody FactureGlobaleDTO factureGlobaleDTO) throws URISyntaxException {
                // log.debug("REST request to update FactureGlobale : {}", factureGlobaleDTO);
                if (factureGlobaleDTO.getId() == null) {
                        throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
                }
                Optional<FactureGlobaleDTO> optFactureGlobale = factureGlobaleService
                                .findOne(factureGlobaleDTO.getId());
                if (optFactureGlobale.isPresent()) {
                        if (optFactureGlobale.get().getEtat() == EtatFactureGlobale.REJETE
                                        || optFactureGlobale.get().getEtat() == EtatFactureGlobale.ACCEPTE) {
                                throw new BadRequestAlertException("Facture Globale Dèjà Traitée", ENTITY_NAME,
                                                "isTraited");
                        }
                } else {
                        throw new BadRequestAlertException("Facture Globale Introuvable", ENTITY_NAME, "isNotFound");
                }

                factureGlobaleDTO.setUpdateDate(Instant.now());
                FactureGlobaleDTO resultFactureGlobaleDTO = factureGlobaleService.save(factureGlobaleDTO);

                if (factureGlobaleDTO.getListFacturesIndivs() != null) {
                        for (FactureIndividuelDTO facturIndividuel : factureGlobaleDTO.getListFacturesIndivs()) {
                                if (factureGlobaleDTO.getEtat() == EtatFactureGlobale.REJETE) {
                                        facturIndividuel.setEtat(EtatFactureIndiv.REJETE);
                                } else {
                                        if (facturIndividuel.getEtat() != EtatFactureIndiv.REJETE) {
                                                facturIndividuel.setEtat(EtatFactureIndiv.ACCEPTE);
                                        }
                                }
                                /*
                                 * if(facturIndividuel.isIsAccepted()) {
                                 * if (factureGlobaleDTO.getEtat() == EtatFactureGlobale.REJETE) {
                                 * facturIndividuel.setEtat(EtatFactureIndiv.GENERE);
                                 * } else {
                                 * facturIndividuel.setEtat(EtatFactureIndiv.ACCEPTE);
                                 * }
                                 * } else {
                                 * facturIndividuel.setEtat(EtatFactureIndiv.REJETE);
                                 * }
                                 */

                                this.factureIndividuelService.save(facturIndividuel);
                        }

                }

                // ENREGISTRER AU NIVEAU DU REGISTRE DACHAT
                if (factureGlobaleDTO.getEtat() != EtatFactureGlobale.REJETE) {

                        RestTemplate restTemplate = new RestTemplate();
                        HttpHeaders headers = new HttpHeaders();
                        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add(AUTHORIZATION_HEADER, bearerToken);
                        HttpEntity<CategorieDepenseDTO> requestEntityCategorieDepense = new HttpEntity<>(headers);
                        HttpEntity<MutuelleDTO> requestEntityMutuelle = new HttpEntity<>(headers);
                        System.out.println(" §§§§§§§§§§§§" + applicationProperties.getRestUrlFinance()
                                        + "api/categorie-depenses/code?code=PRESTATION");
                        ResponseEntity<CategorieDepenseDTO> responseEntityCategorieDepense = restTemplate.exchange(
                                        applicationProperties.getRestUrlFinance()
                                                        + "/api/categorie-depenses/code?code=PRESTATION",
                                        HttpMethod.GET, requestEntityCategorieDepense, CategorieDepenseDTO.class);

                        HttpEntity<PrestataireDTO> requestEntityPrestataire = new HttpEntity<>(headers);
                        PrestataireDTO prestataire = new PrestataireDTO();
                        ResponseEntity<PrestataireDTO> responseEntityPrestataire = restTemplate.exchange(
                                        applicationProperties.getRestUrlAdmin() + "/api/prestataires/"
                                                        + factureGlobaleDTO.getPrestataireId(),
                                        HttpMethod.GET, requestEntityPrestataire, PrestataireDTO.class);
                        prestataire = responseEntityPrestataire.getBody();

                        MutuelleDTO assureur = new MutuelleDTO();
                        ResponseEntity<MutuelleDTO> responseEntityAssureur = restTemplate.exchange(
                                        applicationProperties.getRestUrlAdmin() + "/api/mutuelles/"
                                                        + factureGlobaleDTO.getAssureurId(),
                                        HttpMethod.GET, requestEntityMutuelle, MutuelleDTO.class);
                        assureur = responseEntityAssureur.getBody();

                        RegistreAchatDTO registreAchatDTO = new RegistreAchatDTO();
                        registreAchatDTO.setCategorieDepense(responseEntityCategorieDepense.getBody());
                        Instant instantDateTime = Instant.now();
                        registreAchatDTO.setDateEnregistrement(resultFactureGlobaleDTO.getInsertDate());
                        registreAchatDTO.setDateReception(resultFactureGlobaleDTO.getDateReception());
                        registreAchatDTO.setDateInsert(instantDateTime);
                        registreAchatDTO.setDescription(resultFactureGlobaleDTO.getDescription());
                        registreAchatDTO.setEtat(EtatRegistreAchat.IMPAYE);
                        registreAchatDTO.setFournisseur(prestataire.getStructure().getLibelle());
                        registreAchatDTO.setLibelle(resultFactureGlobaleDTO.getDescription());
                        registreAchatDTO.setMontant(resultFactureGlobaleDTO.getTiersPayant());
                        registreAchatDTO.setMontantRestant(resultFactureGlobaleDTO.getTiersPayant());
                        registreAchatDTO.setPrestataireId(resultFactureGlobaleDTO.getPrestataireId());
                        registreAchatDTO.setReferenceFacture(resultFactureGlobaleDTO.getNumero());
                        registreAchatDTO.setStructureAssureurId(assureur.getStructure().getId());
                        // registreAchatDTO.setUserIdInsert(userIdInsert);

                        HttpEntity<RegistreAchatDTO> requestEntityRegistreAchat = new HttpEntity<>(registreAchatDTO,
                                        headers);

                        registreAchatDTO = restTemplate.postForObject(
                                        applicationProperties.getRestUrlFinance() + "/api/registre-achats",
                                        requestEntityRegistreAchat,
                                        RegistreAchatDTO.class);
                        /// Fin INSERTION REGISTRE ACHAT
                }

                return ResponseEntity.ok().headers(
                                HeaderUtil.createEntityUpdateAlert(ENTITY_NAME, factureGlobaleDTO.getId().toString()))
                                .body(resultFactureGlobaleDTO);
        }

        /**
         * GET /facture-globales : get all the factureGlobales.
         *
         * @param pageable the pagination information
         * @return the ResponseEntity with status 200 (OK) and the list of
         *         factureGlobales in body
         */
        @GetMapping("/facture-globales")
        public ResponseEntity<List<FactureGlobaleDTO>> getAllFactureGlobales(Pageable pageable) {
                log.debug("REST request to get a page of FactureGlobales ", pageable.getPageSize());
                log.debug(
                                "REST request to get a ADMIN -------------------applicationProperties.getRestUrlAdmin() ------------------------ ",
                                applicationProperties.getRestUrlAdmin());

                Page<FactureGlobaleDTO> page = factureGlobaleService.findAll(pageable);

                // RECUPERER LES STRUCTURES CORRESPONDANTES
                RestTemplate restTemplate = new RestTemplate();
                HttpHeaders headers = new HttpHeaders();
                String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
                headers.setContentType(MediaType.APPLICATION_JSON);
                headers.add(AUTHORIZATION_HEADER, bearerToken);
                HttpEntity<MutuelleDTO> requestEntityMutuelle = new HttpEntity<>(headers);
                HttpEntity<PrestataireDTO> requestEntityPrestataire = new HttpEntity<>(headers);

                for (FactureGlobaleDTO factureGlobaleDTO : page.getContent()) {
                        MutuelleDTO assureur = new MutuelleDTO();
                        ResponseEntity<MutuelleDTO> responseEntityAssureur = restTemplate.exchange(
                                        applicationProperties.getRestUrlAdmin() + "/api/mutuelles/"
                                                        + factureGlobaleDTO.getAssureurId(),
                                        HttpMethod.GET, requestEntityMutuelle, MutuelleDTO.class);
                        assureur = responseEntityAssureur.getBody();
                        factureGlobaleDTO.setAssureur(assureur);

                        PrestataireDTO prestataire = new PrestataireDTO();
                        ResponseEntity<PrestataireDTO> responseEntityPrestataire = restTemplate.exchange(
                                        applicationProperties.getRestUrlAdmin() + "/api/prestataires/"
                                                        + factureGlobaleDTO.getPrestataireId(),
                                        HttpMethod.GET, requestEntityPrestataire, PrestataireDTO.class);
                        prestataire = responseEntityPrestataire.getBody();
                        factureGlobaleDTO.setPrestataire(prestataire);
                }

                headers = PaginationUtil.generatePaginationHttpHeaders(page, "/api/facture-globales");
                return ResponseEntity.ok().headers(headers).body(page.getContent());

        }

        /**
         * GET /facture-globales : get all the factureGlobales by structure_id.
         *
         * @param pageable the pagination information
         * @return the ResponseEntity with status 200 (OK) and the list of
         *         factureGlobales in body
         */
        @GetMapping("/facture-globales/assureur")
        public ResponseEntity<List<FactureGlobaleDTO>> getAllFactureGlobalesByStructure(
                        Pageable pageable,
                        @RequestParam(value = "structureId") Long structureId,
                        @RequestParam(value = "etat") EtatFactureGlobale etat) {

                // RECUPERER LES STRUCTURES CORRESPONDANTES
                RestTemplate restTemplate = new RestTemplate();
                HttpHeaders headers = new HttpHeaders();
                String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
                headers.setContentType(MediaType.APPLICATION_JSON);
                headers.add(AUTHORIZATION_HEADER, bearerToken);

                HttpEntity<MutuelleDTO> requestEntityMutuelle = new HttpEntity<>(headers);
                HttpEntity<PrestataireDTO> requestEntityPrestataire = new HttpEntity<>(headers);
                HttpEntity<TypeBeneficiaireDTO> requestEntityTypeBeneficiaire = new HttpEntity<>(headers);

                MutuelleDTO assureur = new MutuelleDTO();
                ResponseEntity<MutuelleDTO> responseEntityAssureur = restTemplate.exchange(
                                applicationProperties.getRestUrlAdmin() + "/api/mutuelles/structure/"
                                                + structureId,
                                HttpMethod.GET, requestEntityMutuelle, MutuelleDTO.class);
                assureur = responseEntityAssureur.getBody();
                Page<FactureGlobaleDTO> page = factureGlobaleService.findAllFacturesByAssureur(pageable,
                                assureur.getId(),
                                etat);

                try {

                        for (FactureGlobaleDTO factureGlobaleDTO : page.getContent()) {

                                factureGlobaleDTO.setAssureur(assureur);

                                PrestataireDTO prestataire = new PrestataireDTO();
                                ResponseEntity<PrestataireDTO> responseEntityPrestataire = restTemplate.exchange(
                                                applicationProperties.getRestUrlAdmin() + "/api/prestataires/"
                                                                + factureGlobaleDTO.getPrestataireId(),
                                                HttpMethod.GET, requestEntityPrestataire, PrestataireDTO.class);
                                prestataire = responseEntityPrestataire.getBody();
                                factureGlobaleDTO.setPrestataire(prestataire);

                                if (factureGlobaleDTO.getTypeBeneficiaireId() != null) {
                                        TypeBeneficiaireDTO typeBeneficiaire = new TypeBeneficiaireDTO();
                                        ResponseEntity<TypeBeneficiaireDTO> responseEntityTypeBeneficiaire = restTemplate
                                                        .exchange(
                                                                        applicationProperties.getRestUrlGestUdam()
                                                                                        + "/api/type-beneficiaires/"
                                                                                        + factureGlobaleDTO
                                                                                                        .getTypeBeneficiaireId(),
                                                                        HttpMethod.GET, requestEntityTypeBeneficiaire,
                                                                        TypeBeneficiaireDTO.class);
                                        typeBeneficiaire = responseEntityTypeBeneficiaire.getBody();
                                        factureGlobaleDTO.setTypeBeneficiaire(typeBeneficiaire);

                                }

                        }
                } catch (Exception e) {
                        // TODO: handle exception
                }

                headers = PaginationUtil.generatePaginationHttpHeaders(page, "/api/facture-globales/assureur");
                return ResponseEntity.ok().headers(headers).body(page.getContent());

        }

        /**
         * GET /facture-globales : get all the factureGlobales by structure_id.
         *
         * @param pageable the pagination information
         * @return the ResponseEntity with status 200 (OK) and the list of
         *         factureGlobales in body
         */
        @GetMapping("/facture-globales/assureur/en-cours-traitement")
        public ResponseEntity<List<FactureGlobaleDTO>> getFactureGlobalesEnCoursByStructure(
                        Pageable pageable,
                        @RequestParam(value = "structureId") Long structureId) {

                // RECUPERER LES STRUCTURES CORRESPONDANTES
                RestTemplate restTemplate = new RestTemplate();
                HttpHeaders headers = new HttpHeaders();
                String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
                headers.setContentType(MediaType.APPLICATION_JSON);
                headers.add(AUTHORIZATION_HEADER, bearerToken);

                HttpEntity<MutuelleDTO> requestEntityMutuelle = new HttpEntity<>(headers);
                HttpEntity<PrestataireDTO> requestEntityPrestataire = new HttpEntity<>(headers);
                HttpEntity<TypeBeneficiaireDTO> requestEntityTypeBeneficiaire = new HttpEntity<>(headers);

                MutuelleDTO assureur = new MutuelleDTO();
                ResponseEntity<MutuelleDTO> responseEntityAssureur = restTemplate.exchange(
                                applicationProperties.getRestUrlAdmin() + "/api/mutuelles/structure/"
                                                + structureId,
                                HttpMethod.GET, requestEntityMutuelle, MutuelleDTO.class);
                assureur = responseEntityAssureur.getBody();
                Page<FactureGlobaleDTO> page = factureGlobaleService.findFacturesEnCoursByAssureur(pageable,
                                assureur.getId());

                try {

                        for (FactureGlobaleDTO factureGlobaleDTO : page.getContent()) {

                                factureGlobaleDTO.setAssureur(assureur);

                                PrestataireDTO prestataire = new PrestataireDTO();
                                ResponseEntity<PrestataireDTO> responseEntityPrestataire = restTemplate.exchange(
                                                applicationProperties.getRestUrlAdmin() + "/api/prestataires/"
                                                                + factureGlobaleDTO.getPrestataireId(),
                                                HttpMethod.GET, requestEntityPrestataire, PrestataireDTO.class);
                                prestataire = responseEntityPrestataire.getBody();
                                factureGlobaleDTO.setPrestataire(prestataire);

                                if (factureGlobaleDTO.getTypeBeneficiaireId() != null) {
                                        TypeBeneficiaireDTO typeBeneficiaire = new TypeBeneficiaireDTO();
                                        ResponseEntity<TypeBeneficiaireDTO> responseEntityTypeBeneficiaire = restTemplate
                                                        .exchange(
                                                                        applicationProperties.getRestUrlGestUdam()
                                                                                        + "/api/type-beneficiaires/"
                                                                                        + factureGlobaleDTO
                                                                                                        .getTypeBeneficiaireId(),
                                                                        HttpMethod.GET, requestEntityTypeBeneficiaire,
                                                                        TypeBeneficiaireDTO.class);
                                        typeBeneficiaire = responseEntityTypeBeneficiaire.getBody();
                                        factureGlobaleDTO.setTypeBeneficiaire(typeBeneficiaire);

                                }

                        }
                } catch (Exception e) {
                        // TODO: handle exception
                }

                headers = PaginationUtil.generatePaginationHttpHeaders(page, "/api/facture-globales/assureur");
                return ResponseEntity.ok().headers(headers).body(page.getContent());

        }

        /**
         * GET /facture-globales/:id : get the "id" factureGlobale.
         *
         * @param id the id of the factureGlobaleDTO to retrieve
         * @return the ResponseEntity with status 200 (OK) and with body the
         *         factureGlobaleDTO, or with status 404 (Not Found)
         */
        @GetMapping("/facture-globales/{id}")
        public ResponseEntity<FactureGlobaleDTO> getFactureGlobale(@PathVariable Long id) {
                // log.debug("REST request to get FactureGlobale : {}", id);
                Optional<FactureGlobaleDTO> optFactureGlobale = factureGlobaleService.findOne(id);

                // RECUPERER LA STRUCTURE CORRESPONDANTE
                RestTemplate restTemplate = new RestTemplate();
                HttpHeaders headers = new HttpHeaders();
                String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
                headers.setContentType(MediaType.APPLICATION_JSON);
                headers.add(AUTHORIZATION_HEADER, bearerToken);
                HttpEntity<MutuelleDTO> requestEntityMutuelle = new HttpEntity<>(headers);
                HttpEntity<TypeBeneficiaireDTO> requestEntityTypeBeneficiaire = new HttpEntity<>(headers);
                HttpEntity<PrestataireDTO> requestEntityPrestataire = new HttpEntity<>(headers);

                if (optFactureGlobale.isPresent()) {

                        MutuelleDTO assureur = new MutuelleDTO();
                        ResponseEntity<MutuelleDTO> responseEntityAssureur = restTemplate.exchange(
                                        applicationProperties.getRestUrlAdmin() + "/api/mutuelles/"
                                                        + optFactureGlobale.get().getAssureurId(),
                                        HttpMethod.GET, requestEntityMutuelle, MutuelleDTO.class);
                        assureur = responseEntityAssureur.getBody();
                        optFactureGlobale.get().setAssureur(assureur);

                        if (optFactureGlobale.get().getTypeBeneficiaireId() != null) {
                                TypeBeneficiaireDTO typeBeneficiaire = new TypeBeneficiaireDTO();
                                ResponseEntity<TypeBeneficiaireDTO> responseEntityTypeBeneficiaire = restTemplate
                                                .exchange(
                                                                applicationProperties.getRestUrlGestUdam()
                                                                                + "/api/type-beneficiaires/" +
                                                                                optFactureGlobale.get()
                                                                                                .getTypeBeneficiaireId(),
                                                                HttpMethod.GET, requestEntityTypeBeneficiaire,
                                                                TypeBeneficiaireDTO.class);
                                typeBeneficiaire = responseEntityTypeBeneficiaire.getBody();
                                optFactureGlobale.get().setTypeBeneficiaire(typeBeneficiaire);

                        }

                        if (optFactureGlobale.get().getPrestataireId() != null) {
                                PrestataireDTO prestataireDTO = new PrestataireDTO();
                                ResponseEntity<PrestataireDTO> responseEntityPresataire = restTemplate.exchange(
                                                applicationProperties.getRestUrlAdmin() + "/api/prestataires/"
                                                                + optFactureGlobale.get().getPrestataireId(),
                                                HttpMethod.GET, requestEntityPrestataire, PrestataireDTO.class);
                                prestataireDTO = responseEntityPresataire.getBody();
                                optFactureGlobale.get().setPrestataire(prestataireDTO);
                        }
                }

                return ResponseUtil.wrapOrNotFound(optFactureGlobale);
        }

        /**
         * DELETE /facture-globales/:id : delete the "id" factureGlobale.
         *
         * @param id the id of the factureGlobaleDTO to delete
         * @return the ResponseEntity with status 200 (OK)
         */
        @DeleteMapping("/facture-globales/{id}")
        public ResponseEntity<Void> deleteFactureGlobale(@PathVariable Long id) {
                // log.debug("REST request to delete FactureGlobale : {}", id);
                factureGlobaleService.delete(id);
                return ResponseEntity.ok().headers(HeaderUtil.createEntityDeletionAlert(ENTITY_NAME, id.toString()))
                                .build();
        }

        private String generateCodeFactureGlocale() {
                // Enregistrement facture globale ex: FG2018-2SD13F106137
                Calendar today = Calendar.getInstance();
                String code = "FG" + Integer.toString(today.get(Calendar.YEAR)) + "-"
                                + Integer.toString(today.get(Calendar.MONTH)) + "SD"
                                + Integer.toString(today.get(Calendar.DAY_OF_MONTH)) + "F"
                                + Integer.toString(today.get(Calendar.HOUR))
                                + Integer.toString(today.get(Calendar.MINUTE))
                                + Integer.toString(today.get(Calendar.SECOND));
                return code;
        }

        private String generateCodeFactureGlocaleNew(FactureGlobaleDTO factureGlobaleDTO) {
                // Enregistrement facture globale ex: FG- année-mois- Type de structure-code
                // structure sanitaire
                Calendar today = Calendar.getInstance();
            String code = null;

            if (factureGlobaleDTO.getCodeStructure() != null && factureGlobaleDTO.getTypeStructure() != null) {
               code=  "FG-" + Integer.toString(today.get(Calendar.YEAR)) + "-"
                    + Integer.toString(today.get(Calendar.MONTH))+ "-"
                    +factureGlobaleDTO.getTypeStructure()+ "-"
                    +factureGlobaleDTO.getCodeStructure()

                    ;
            }



                return code;
        }

        @GetMapping("/facture-globales/search")
        public ResponseEntity<List<FactureGlobaleDTO>> getAllFactureGlobalesBySearch(Pageable pageable,
                        @RequestParam(value = "structureId") Long structureId,
                        @RequestParam(value = "dateDebut") String dateDebut,
                        @RequestParam(value = "dateFin") String dateFin) {

                dateDebut = dateDebut.trim();
                dateFin = dateFin.trim();

                Date aujourdhui = new Date();
                SimpleDateFormat formater = null;

                if (dateDebut.equals("")) {
                        formater = new SimpleDateFormat("yyyy-MM-dd");
                        dateDebut = formater.format(aujourdhui);
                }

                if (dateFin.equals("")) {
                        formater = new SimpleDateFormat("yyyy-MM-dd");
                        dateFin = formater.format(aujourdhui);
                }

                Instant dateDebutFG = formatDate(dateDebut + " 00:00:00", "yyyy-MM-dd HH:mm:ss");
                Instant dateFinFG = formatDate(dateFin + " 23:59:59", "yyyy-MM-dd HH:mm:ss");

                log.debug("REST request to get FactureGlobale dateDebut: {}", dateDebut);
                log.debug("REST request to get FactureGlobale dateFin: {}", dateFin);

                // RECUPERER LES STRUCTURES CORRESPONDANTES
                RestTemplate restTemplate = new RestTemplate();
                HttpHeaders headers = new HttpHeaders();
                String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
                headers.setContentType(MediaType.APPLICATION_JSON);
                headers.add(AUTHORIZATION_HEADER, bearerToken);
                HttpEntity<PrestataireDTO> requestEntityPrestataire = new HttpEntity<>(headers);
                PrestataireDTO prestataire = new PrestataireDTO();
                ResponseEntity<PrestataireDTO> responseEntityPrestataire = restTemplate.exchange(
                                applicationProperties.getRestUrlAdmin() + "/api/prestataires/structure/" + structureId,
                                HttpMethod.GET,
                                requestEntityPrestataire, PrestataireDTO.class);
                prestataire = responseEntityPrestataire.getBody();

                Page<FactureGlobaleDTO> page = factureGlobaleService.findAllFacturesBySearch(pageable,
                                prestataire.getId(),
                                dateDebutFG, dateFinFG);

                HttpEntity<MutuelleDTO> requestEntityMutuelle = new HttpEntity<>(headers);
                HttpEntity<TypeBeneficiaireDTO> requestEntityTypeBeneficiaire = new HttpEntity<>(headers);

                for (FactureGlobaleDTO factureGlobaleDTO : page.getContent()) {
                        MutuelleDTO assureur = new MutuelleDTO();
                        ResponseEntity<MutuelleDTO> responseEntityAssureur = restTemplate.exchange(
                                        applicationProperties.getRestUrlAdmin() + "/api/mutuelles/"
                                                        + factureGlobaleDTO.getAssureurId(),
                                        HttpMethod.GET, requestEntityMutuelle, MutuelleDTO.class);
                        assureur = responseEntityAssureur.getBody();
                        factureGlobaleDTO.setAssureur(assureur);

                        if (factureGlobaleDTO.getTypeBeneficiaireId() != null) {
                                TypeBeneficiaireDTO typeBeneficiaire = new TypeBeneficiaireDTO();
                                ResponseEntity<TypeBeneficiaireDTO> responseEntityTypeBeneficiaire = restTemplate
                                                .exchange(
                                                                applicationProperties.getRestUrlGestUdam()
                                                                                + "/api/type-beneficiaires/"
                                                                                + factureGlobaleDTO
                                                                                                .getTypeBeneficiaireId(),
                                                                HttpMethod.GET, requestEntityTypeBeneficiaire,
                                                                TypeBeneficiaireDTO.class);
                                typeBeneficiaire = responseEntityTypeBeneficiaire.getBody();
                                factureGlobaleDTO.setTypeBeneficiaire(typeBeneficiaire);

                        }

                }

                headers = PaginationUtil.generatePaginationHttpHeaders(page, "/api/facture-globales/search");
                return ResponseEntity.ok().headers(headers).body(page.getContent());

        }

        private LocalDate formatLocalDate(String date, String format) {
                ZoneId zoneId = ZoneId.systemDefault();
                try {
                        return new SimpleDateFormat(format).parse(date).toInstant().atZone(zoneId).toLocalDate();
                } catch (ParseException e) {
                        return null;
                }
        }

        private Instant formatDate(String date, String format) {
                try {
                        return new SimpleDateFormat(format).parse(date).toInstant();
                } catch (ParseException e) {
                        return null;
                }
        }

        /**
         * GET /facture-globales/search-facture-global : get the entity factureGlobale.
         *
         * @param structureId,numero the structureId and numero of the factureGlobaleDTO
         *                           to retrieve
         * @return the ResponseEntity with status 200 (OK) and with body the
         *         factureGlobaleDTO, or with status 404 (Not Found)
         */
        @GetMapping("/facture-globales/search-facture-global")
        public ResponseEntity<FactureGlobaleDTO> searchFactureGlobal(
                        @RequestParam(value = "structureId") Long structureId,
                        @RequestParam(value = "numero") String numero) {
                // log.debug("REST request to get FactureGlobale : {}", id);

                // RECUPERER LA STRUCTURE CORRESPONDANTE
                RestTemplate restTemplate = new RestTemplate();
                HttpHeaders headers = new HttpHeaders();
                String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
                headers.setContentType(MediaType.APPLICATION_JSON);
                headers.add(AUTHORIZATION_HEADER, bearerToken);
                HttpEntity<MutuelleDTO> requestEntityMutuelle = new HttpEntity<>(headers);
                HttpEntity<PrestataireDTO> requestEntityPrestataire = new HttpEntity<>(headers);
                HttpEntity<TypeBeneficiaireDTO> requestEntityTypeBeneficiaire = new HttpEntity<>(headers);

                PrestataireDTO prestataire = new PrestataireDTO();
                ResponseEntity<PrestataireDTO> responseEntityPrestataire = restTemplate.exchange(
                                applicationProperties.getRestUrlAdmin() + "/api/prestataires/structure/" + structureId,
                                HttpMethod.GET,
                                requestEntityPrestataire, PrestataireDTO.class);
                prestataire = responseEntityPrestataire.getBody();
                Optional<FactureGlobaleDTO> factureGlobaleDTO = factureGlobaleService.searchFactureGlobal(
                                prestataire.getId(),
                                numero);

                if (factureGlobaleDTO.isPresent()) {
                        MutuelleDTO assureur = new MutuelleDTO();
                        ResponseEntity<MutuelleDTO> responseEntityAssureur = restTemplate.exchange(
                                        applicationProperties.getRestUrlAdmin() + "/api/mutuelles/"
                                                        + factureGlobaleDTO.get().getAssureurId(),
                                        HttpMethod.GET, requestEntityMutuelle, MutuelleDTO.class);
                        assureur = responseEntityAssureur.getBody();
                        factureGlobaleDTO.get().setAssureur(assureur);

                        if (factureGlobaleDTO.get().getTypeBeneficiaireId() != null) {
                                TypeBeneficiaireDTO typeBeneficiaire = new TypeBeneficiaireDTO();
                                ResponseEntity<TypeBeneficiaireDTO> responseEntityTypeBeneficiaire = restTemplate
                                                .exchange(
                                                                applicationProperties.getRestUrlGestUdam()
                                                                                + "/api/type-beneficiaires/"
                                                                                + factureGlobaleDTO.get()
                                                                                                .getTypeBeneficiaireId(),
                                                                HttpMethod.GET, requestEntityTypeBeneficiaire,
                                                                TypeBeneficiaireDTO.class);
                                typeBeneficiaire = responseEntityTypeBeneficiaire.getBody();
                                factureGlobaleDTO.get().setTypeBeneficiaire(typeBeneficiaire);
                        }
                        Page<FactureIndividuelDTO> listFacturesIndivs = factureIndividuelService
                                        .findAllByFactureGlobale(null,
                                                        factureGlobaleDTO.get().getId());
                        PersonnePhysiqueDTO personnePhysiqueDTO;
                        FactureIndivPdfDTO factureIndivPdf = new FactureIndivPdfDTO();
                        ObjectMapper mapper = new ObjectMapper();
                        for (FactureIndividuelDTO factureIndividuelDTO : listFacturesIndivs.getContent()) {
                                try {
                                        personnePhysiqueDTO = new PersonnePhysiqueDTO();
                                        factureIndivPdf = new FactureIndivPdfDTO();
                                        JsonNode rootNode = mapper.readTree(factureIndividuelDTO.getDataObject());
                                        JsonNode fiPDFNode = rootNode.path("fiPDF");
                                        factureIndivPdf = mapper.treeToValue(fiPDFNode, FactureIndivPdfDTO.class);
                                        personnePhysiqueDTO
                                                        .setNom(new String(factureIndivPdf.getNomAssure()
                                                                        .getBytes("ISO-8859-15"), "UTF-8"));
                                        personnePhysiqueDTO
                                                        .setPrenom(new String(factureIndivPdf.getPrenomAssure()
                                                                        .getBytes("ISO-8859-15"), "UTF-8"));
                                        personnePhysiqueDTO.setImmatriculation(
                                                        new String(factureIndivPdf.getInaAssure()
                                                                        .getBytes("ISO-8859-15"), "UTF-8"));
                                        factureIndividuelDTO.setPersonnePhysique(personnePhysiqueDTO);
                                } catch (Exception e) {
                                        // TODO: handle exception
                                }
                        }
                        factureGlobaleDTO.get().setListFacturesIndivs(listFacturesIndivs.getContent());

                }

                return ResponseUtil.wrapOrNotFound(factureGlobaleDTO);
        }

        /**
         * GET /facture-globales : get all the factureGlobales by structure_id.
         *
         * @param pageable the pagination information
         * @return the ResponseEntity with status 200 (OK) and the list of
         *         factureGlobales in body
         */
        @GetMapping("/facture-globales/assureur/traited")
        public ResponseEntity<List<FactureGlobaleDTO>> getAllFactureGlobalesByStructureTraited(Pageable pageable,
                        @RequestParam(value = "structureId") Long structureId) {

                RestTemplate restTemplate = new RestTemplate();
                HttpHeaders headers = new HttpHeaders();
                String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
                headers.setContentType(MediaType.APPLICATION_JSON);
                headers.add(AUTHORIZATION_HEADER, bearerToken);

                HttpEntity<MutuelleDTO> requestEntityMutuelle = new HttpEntity<>(headers);
                HttpEntity<PrestataireDTO> requestEntityPrestataire = new HttpEntity<>(headers);
                HttpEntity<TypeBeneficiaireDTO> requestEntityTypeBeneficiaire = new HttpEntity<>(headers);

                MutuelleDTO assureur = new MutuelleDTO();
                ResponseEntity<MutuelleDTO> responseEntityAssureur = restTemplate.exchange(
                                applicationProperties.getRestUrlAdmin() + "/api/mutuelles/structure/"
                                                + structureId,
                                HttpMethod.GET, requestEntityMutuelle, MutuelleDTO.class);
                assureur = responseEntityAssureur.getBody();

                Page<FactureGlobaleDTO> page = factureGlobaleService.findAllFacturesByAssureurTraited(pageable,
                                assureur.getId());

                for (FactureGlobaleDTO factureGlobaleDTO : page.getContent()) {

                        factureGlobaleDTO.setAssureur(assureur);

                        PrestataireDTO prestataire = new PrestataireDTO();
                        ResponseEntity<PrestataireDTO> responseEntityPrestataire = restTemplate.exchange(
                                        applicationProperties.getRestUrlAdmin() + "/api/prestataires/"
                                                        + factureGlobaleDTO.getPrestataireId(),
                                        HttpMethod.GET, requestEntityPrestataire, PrestataireDTO.class);
                        prestataire = responseEntityPrestataire.getBody();
                        factureGlobaleDTO.setPrestataire(prestataire);

                        if (factureGlobaleDTO.getTypeBeneficiaireId() != null) {
                                TypeBeneficiaireDTO typeBeneficiaire = new TypeBeneficiaireDTO();
                                ResponseEntity<TypeBeneficiaireDTO> responseEntityTypeBeneficiaire = restTemplate
                                                .exchange(
                                                                applicationProperties.getRestUrlGestUdam()
                                                                                + "/api/type-beneficiaires/"
                                                                                + factureGlobaleDTO
                                                                                                .getTypeBeneficiaireId(),
                                                                HttpMethod.GET, requestEntityTypeBeneficiaire,
                                                                TypeBeneficiaireDTO.class);
                                typeBeneficiaire = responseEntityTypeBeneficiaire.getBody();
                                factureGlobaleDTO.setTypeBeneficiaire(typeBeneficiaire);

                        }
                }

                headers = PaginationUtil.generatePaginationHttpHeaders(page, "/api/facture-globales");
                return ResponseEntity.ok().headers(headers).body(page.getContent());

        }


    @GetMapping("/facture-globales/indicateur/search")
    public ResponseEntity<IndicateurDTO> searchByIndicateur(
                                                            @RequestParam(value = "mois") Long moisSearch,
                                                            @RequestParam(value = "typeBeneficiaire") Long typeBeneficiareSearch,
                                                            @RequestParam(value = "regime") Long regimeSearch ,
                                                            @RequestParam(value = "trancheAgeDebutx") Long trancheAgeDebut,
                                                            @RequestParam(value = "trancheAgeFinx") Long trancheAgeFin,
                                                            @RequestParam(value = "regionId") Long regionId ) {


        IndicateurDTO indicateurDTO = new IndicateurDTO();
        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add(AUTHORIZATION_HEADER, bearerToken);

        indicateurDTO = factureGlobaleService.getAllIndicateurBySearch(regionId,moisSearch,typeBeneficiareSearch,regimeSearch,trancheAgeDebut,trancheAgeFin);



        //headers = PaginationUtil.generatePaginationHttpHeaders(page, "/api/facture-globales");
        return ResponseEntity.ok().headers(headers).body(indicateurDTO);

    }

        /**
         * GET /facture-globales/assureur/traited/filter : get all the factureGlobales
         * by structure_id.
         *
         * @param pageable the pagination information
         * @return the ResponseEntity with status 200 (OK) and the list of
         *         factureGlobales in body
         */
        @GetMapping("/facture-globales/assureur/traited/filter")
        public ResponseEntity<List<FactureGlobaleDTO>> getAllFactureGlobalesByStructureTraited(
                        Pageable pageable,
                        @RequestParam(value = "structureId") Long structureId,
                        @RequestParam(value = "prestataireId") Long prestataireId,
                        @RequestParam(value = "regionId") Long regionId,
                        @RequestParam(value = "typeStructureId") Long typeStructureId,
                        @RequestParam(value = "dateDebut") String dateDebut,
                        @RequestParam(value = "dateFin") String dateFin,
                        @RequestParam(value = "montantInferieur") Double montantInferieur,
                        @RequestParam(value = "montantSuperieur") Double montantSuperieur,
                        @RequestParam(value = "numeroFactureGlobale") String numeroFactureGlobale

        ) {

                dateDebut = dateDebut.trim();
                dateFin = dateFin.trim();
                numeroFactureGlobale = numeroFactureGlobale.trim();

                LocalDate dateDebutFG = formatLocalDate(dateDebut, "yyyy-MM-dd");
                LocalDate dateFinFG = formatLocalDate(dateFin, "yyyy-MM-dd");

                RestTemplate restTemplate = new RestTemplate();
                HttpHeaders headers = new HttpHeaders();
                String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
                headers.setContentType(MediaType.APPLICATION_JSON);
                headers.add(AUTHORIZATION_HEADER, bearerToken);

                HttpEntity<MutuelleDTO> requestEntityMutuelle = new HttpEntity<>(headers);
                HttpEntity<PrestataireDTO> requestEntityPrestataire = new HttpEntity<>(headers);
                HttpEntity<TypeBeneficiaireDTO> requestEntityTypeBeneficiaire = new HttpEntity<>(headers);

                MutuelleDTO assureur = new MutuelleDTO();
                ResponseEntity<MutuelleDTO> responseEntityAssureur = restTemplate.exchange(
                                applicationProperties.getRestUrlAdmin() + "/api/mutuelles/structure/"
                                                + structureId,
                                HttpMethod.GET, requestEntityMutuelle, MutuelleDTO.class);
                assureur = responseEntityAssureur.getBody();

                Page<FactureGlobaleDTO> page = factureGlobaleService.findFactureGlobaleTraitedByPagingCriteria(pageable,
                                regionId, typeStructureId, assureur.getId(), prestataireId, dateDebutFG, dateFinFG,
                                montantInferieur,
                                montantSuperieur, numeroFactureGlobale);

                for (FactureGlobaleDTO factureGlobaleDTO : page.getContent()) {

                        factureGlobaleDTO.setAssureur(assureur);

                        PrestataireDTO prestataire = new PrestataireDTO();
                        ResponseEntity<PrestataireDTO> responseEntityPrestataire = restTemplate.exchange(
                                        applicationProperties.getRestUrlAdmin() + "/api/prestataires/"
                                                        + factureGlobaleDTO.getPrestataireId(),
                                        HttpMethod.GET, requestEntityPrestataire, PrestataireDTO.class);
                        prestataire = responseEntityPrestataire.getBody();
                        factureGlobaleDTO.setPrestataire(prestataire);

                        if (factureGlobaleDTO.getTypeBeneficiaireId() != null) {
                                TypeBeneficiaireDTO typeBeneficiaire = new TypeBeneficiaireDTO();
                                ResponseEntity<TypeBeneficiaireDTO> responseEntityTypeBeneficiaire = restTemplate
                                                .exchange(
                                                                applicationProperties.getRestUrlGestUdam()
                                                                                + "/api/type-beneficiaires/"
                                                                                + factureGlobaleDTO
                                                                                                .getTypeBeneficiaireId(),
                                                                HttpMethod.GET, requestEntityTypeBeneficiaire,
                                                                TypeBeneficiaireDTO.class);
                                typeBeneficiaire = responseEntityTypeBeneficiaire.getBody();
                                factureGlobaleDTO.setTypeBeneficiaire(typeBeneficiaire);

                        }
                }

                headers = PaginationUtil.generatePaginationHttpHeaders(page, "/api/facture-globales");
                return ResponseEntity.ok().headers(headers).body(page.getContent());

        }

        /**
         * GET /facture-globales : get all the factureGlobales.
         *
         * @param pageable the pagination information
         * @return the ResponseEntity with status 200 (OK) and the list of
         *         factureGlobales in body
         */
        @GetMapping("/facture-globales/prestataire")
        public ResponseEntity<List<FactureGlobaleDTO>> getAllFactureGlobalesByPrestataire(Pageable pageable,
                        @RequestParam(value = "structureId") Long structureId) {
                log.debug("REST request to get a page of FactureGlobales {}", pageable.getPageSize());
                log.debug(
                                "REST request to get a ADMIN -------------------applicationProperties.getRestUrlAdmin() ------------------------ {}",
                                applicationProperties.getRestUrlAdmin());
                log.debug("## {},{}" + applicationProperties.getRestUrlAdmin(),structureId);

                // RECUPERER LES STRUCTURES CORRESPONDANTES
                RestTemplate restTemplate = new RestTemplate();
                HttpHeaders headers = new HttpHeaders();
                String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
                headers.setContentType(MediaType.APPLICATION_JSON);
                headers.add(AUTHORIZATION_HEADER, bearerToken);
                HttpEntity<PrestataireDTO> requestEntityPrestataire = new HttpEntity<>(headers);
                PrestataireDTO prestataire = new PrestataireDTO();
                ResponseEntity<PrestataireDTO> responseEntityPrestataire = restTemplate.exchange(
                                applicationProperties.getRestUrlAdmin() + "/api/prestataires/structure/" + structureId,
                                HttpMethod.GET,
                                requestEntityPrestataire, PrestataireDTO.class);
                prestataire = responseEntityPrestataire.getBody();
                Page<FactureGlobaleDTO> page = factureGlobaleService.findAllFacturesByPrestataire(pageable,
                                prestataire.getId());

                HttpEntity<MutuelleDTO> requestEntityMutuelle = new HttpEntity<>(headers);
                HttpEntity<TypeBeneficiaireDTO> requestEntityTypeBeneficiaire = new HttpEntity<>(headers);

                for (FactureGlobaleDTO factureGlobaleDTO : page.getContent()) {

                        log.debug("factureGlobaleDTO.getAssureurId() {}", factureGlobaleDTO.getAssureurId());

                        MutuelleDTO assureur = new MutuelleDTO();
                        ResponseEntity<MutuelleDTO> responseEntityAssureur = restTemplate.exchange(
                                        applicationProperties.getRestUrlAdmin() + "/api/mutuelles/"
                                                        + factureGlobaleDTO.getAssureurId(),
                                        HttpMethod.GET, requestEntityMutuelle, MutuelleDTO.class);
                        assureur = responseEntityAssureur.getBody();
                        factureGlobaleDTO.setAssureur(assureur);

                        factureGlobaleDTO.setPrestataire(prestataire);
                        
                        log.debug("factureGlobaleDTO.getTypeBeneficiaireId() {},{}",factureGlobaleDTO.getTypeBeneficiaireId(),factureGlobaleDTO);

                        if (factureGlobaleDTO.getTypeBeneficiaireId() != null) {
                                TypeBeneficiaireDTO typeBeneficiaire = new TypeBeneficiaireDTO();
                                ResponseEntity<TypeBeneficiaireDTO> responseEntityTypeBeneficiaire = restTemplate
                                                .exchange(
                                                                applicationProperties.getRestUrlGestUdam()
                                                                                + "/api/type-beneficiaires/"
                                                                                + factureGlobaleDTO
                                                                                                .getTypeBeneficiaireId(),
                                                                HttpMethod.GET, requestEntityTypeBeneficiaire,
                                                                TypeBeneficiaireDTO.class);
                                typeBeneficiaire = responseEntityTypeBeneficiaire.getBody();
                                factureGlobaleDTO.setTypeBeneficiaire(typeBeneficiaire);

                        }

                }

                headers = PaginationUtil.generatePaginationHttpHeaders(page, "api/facture-globales/prestataire");
                return ResponseEntity.ok().headers(headers).body(page.getContent());

        }

        @GetMapping("/facture-globales/listfacture-prestataire")
        List<FactureGlobaleDTO> getListAllFacturesByPrestataire(Long prestaraireId) {
                log.debug("Get list factureGlobale by prestataire ", prestaraireId);
                return factureGlobaleService.findListAllFacturesByPrestataire(prestaraireId);
        }

        /**
         * GET /facture-globales/numero/:numero : get the "id" factureGlobale.
         *
         * @param numero the id of the factureGlobaleDTO to retrieve
         * @return the ResponseEntity with status 200 (OK) and with body the
         *         factureGlobaleDTO, or with status 404 (Not Found)
         */
        @GetMapping("/facture-globales/numero/{numero}")
        public ResponseEntity<FactureGlobaleDTO> getFactureGlobaleByNumero(@PathVariable String numero) {
                log.debug("REST request to get FactureGlobale : {}", numero);
                Optional<FactureGlobaleDTO> optFactureGlobale = factureGlobaleService.findByNumero(numero);

                return ResponseUtil.wrapOrNotFound(optFactureGlobale);
        }

        /**
         * GET /facture-globales/district : get all the factureGlobales.
         *
         * @param pageable      the pagination information
         * @param prestataireId the prestataireId of the factureGlobaleDTO to retrieve
         * @param numero        the numero of the factureGlobaleDTO to retrieve
         * @param dateDebut     the dateDebut of the factureGlobaleDTO to retrieve
         * @param dateFIn       the dateFIn of the factureGlobaleDTO to retrieve
         * @return the ResponseEntity with status 200 (OK) and the list of
         *         factureGlobales in body
         */
        @GetMapping("/facture-globales/districtUdam")
        public ResponseEntity<List<FactureGlobaleDTO>> getAllFactureGlobalesByDistrictUdam(Pageable pageable,
                        @RequestParam(value = "codeDistrict") String codeDistrict,
                        @RequestParam(value = "prestataireId") String prestataireId,
                        @RequestParam(value = "numero") String numero,
                        @RequestParam(value = "dateDebut") String dateDebut,
                        @RequestParam(value = "dateFin") String dateFin) {
                log.debug("REST request to get a page of FactureGlobales ", pageable.getPageSize());

                dateDebut = dateDebut.trim();
                dateFin = dateFin.trim();
                numero = numero.trim();

                prestataireId = prestataireId.trim();
                Long idPrestataire = null;
                if (!prestataireId.equals("")) {
                        idPrestataire = Long.parseLong(prestataireId);
                }

                Date aujourdhui = new Date();
                SimpleDateFormat formater = null;

                Instant dateDebutFG = null;
                Instant dateFinFG = null;

                if (!dateDebut.equals("")) {
                        /*
                         * formater = new SimpleDateFormat("yyyy-MM-dd");
                         * dateDebut = formater.format(aujourdhui);
                         */
                       dateDebutFG = formatDate(dateDebut + " 00:00:00", "yyyy-MM-dd HH:mm:ss");
                }

                if (!dateFin.equals("")) {
                        /*
                         * formater = new SimpleDateFormat("yyyy-MM-dd");
                         * dateFin = formater.format(aujourdhui);
                         */
                       dateFinFG = formatDate(dateFin + " 23:59:59", "yyyy-MM-dd HH:mm:ss");
                }

                log.debug("REST request to get FactureGlobale dateDebut: {}", dateDebut);
                log.debug("REST request to get FactureGlobale dateFin: {}", dateFin);

                // RECUPERER LES STRUCTURES CORRESPONDANTES
                RestTemplate restTemplate = new RestTemplate();
                HttpHeaders headers = new HttpHeaders();
                String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
                headers.setContentType(MediaType.APPLICATION_JSON);
                headers.add(AUTHORIZATION_HEADER, bearerToken);
                HttpEntity<PrestataireDTO> requestEntityPrestataire = new HttpEntity<>(headers);
                PrestataireDTO prestataire = new PrestataireDTO();
                /*
                 * ResponseEntity<PrestataireDTO> responseEntityPrestataire =
                 * restTemplate.exchange(applicationProperties.getRestUrlAdmin() +
                 * "/api/prestataires/structure/" + structureId, HttpMethod.GET,
                 * requestEntityPrestataire, PrestataireDTO.class);
                 * prestataire = responseEntityPrestataire.getBody();
                 */

                Page<FactureGlobaleDTO> page = factureGlobaleService.findAllFacturesByDistrict(codeDistrict,
                                idPrestataire,
                                numero, dateDebutFG, dateFinFG, pageable);

                HttpEntity<MutuelleDTO> requestEntityMutuelle = new HttpEntity<>(headers);
                HttpEntity<TypeBeneficiaireDTO> requestEntityTypeBeneficiaire = new HttpEntity<>(headers);

                for (FactureGlobaleDTO factureGlobaleDTO : page.getContent()) {
                        prestataire = new PrestataireDTO();
                        ResponseEntity<PrestataireDTO> responseEntityPrestataire = restTemplate.exchange(
                                        applicationProperties.getRestUrlAdmin() + "/api/prestataires/"
                                                        + factureGlobaleDTO.getPrestataireId(),
                                        HttpMethod.GET, requestEntityPrestataire, PrestataireDTO.class);
                        prestataire = responseEntityPrestataire.getBody();
                        factureGlobaleDTO.setPrestataire(prestataire);

                        MutuelleDTO assureur = new MutuelleDTO();
                        ResponseEntity<MutuelleDTO> responseEntityAssureur = restTemplate.exchange(
                                        applicationProperties.getRestUrlAdmin() + "/api/mutuelles/"
                                                        + factureGlobaleDTO.getAssureurId(),
                                        HttpMethod.GET, requestEntityMutuelle, MutuelleDTO.class);
                        assureur = responseEntityAssureur.getBody();
                        factureGlobaleDTO.setAssureur(assureur);

                        // factureGlobaleDTO.setPrestataire(prestataire);
                        if (factureGlobaleDTO.getTypeBeneficiaireId() != null) {
                                TypeBeneficiaireDTO typeBeneficiaire = new TypeBeneficiaireDTO();
                                ResponseEntity<TypeBeneficiaireDTO> responseEntityTypeBeneficiaire = restTemplate
                                                .exchange(
                                                                applicationProperties.getRestUrlGestUdam()
                                                                                + "/api/type-beneficiaires/"
                                                                                + factureGlobaleDTO
                                                                                                .getTypeBeneficiaireId(),
                                                                HttpMethod.GET, requestEntityTypeBeneficiaire,
                                                                TypeBeneficiaireDTO.class);
                                typeBeneficiaire = responseEntityTypeBeneficiaire.getBody();
                                factureGlobaleDTO.setTypeBeneficiaire(typeBeneficiaire);

                        }

                }

                headers = PaginationUtil.generatePaginationHttpHeaders(page, "api/facture-globales/district");
                return ResponseEntity.ok().headers(headers).body(page.getContent());

        }


           /**
         * GET /facture-globales/district : get all the factureGlobales.
         *
         * @param pageable      the pagination information
         * @param prestataireId the prestataireId of the factureGlobaleDTO to retrieve
         * @param numero        the numero of the factureGlobaleDTO to retrieve
         * @param dateDebut     the dateDebut of the factureGlobaleDTO to retrieve
         * @param dateFIn       the dateFIn of the factureGlobaleDTO to retrieve
         * @return the ResponseEntity with status 200 (OK) and the list of
         *         factureGlobales in body
         */
        @GetMapping("/facture-globales/district")
        public ResponseEntity<List<FactureGlobaleDTO>> getAllFactureGlobalesByDistrict(Pageable pageable,
                        @RequestParam(value = "codeDistrict") String codeDistrict,
                        @RequestParam(value = "prestataireId") String prestataireId,
                        @RequestParam(value = "numero") String numero,
                        @RequestParam(value = "dateDebut") String dateDebut,
                        @RequestParam(value = "dateFin") String dateFin) {
                log.debug("REST request to get a page of FactureGlobales ", pageable.getPageSize());

                dateDebut = dateDebut.trim();
                dateFin = dateFin.trim();
                numero = numero.trim();

                prestataireId = prestataireId.trim();
                Long idPrestataire = null;
                if (!prestataireId.equals("")) {
                        idPrestataire = Long.parseLong(prestataireId);
                }

                Date aujourdhui = new Date();
                SimpleDateFormat formater = null;

                Instant dateDebutFG = null;
                Instant dateFinFG = null;

                if (!dateDebut.equals("")) {
                        /*
                         * formater = new SimpleDateFormat("yyyy-MM-dd");
                         * dateDebut = formater.format(aujourdhui);
                         */
                       dateDebutFG = formatDate(dateDebut + " 00:00:00", "yyyy-MM-dd HH:mm:ss");
                }

                if (!dateFin.equals("")) {
                        /*
                         * formater = new SimpleDateFormat("yyyy-MM-dd");
                         * dateFin = formater.format(aujourdhui);
                         */
                       dateFinFG = formatDate(dateFin + " 23:59:59", "yyyy-MM-dd HH:mm:ss");
                }

                log.debug("REST request to get FactureGlobale dateDebut: {}", dateDebut);
                log.debug("REST request to get FactureGlobale dateFin: {}", dateFin);

                // RECUPERER LES STRUCTURES CORRESPONDANTES
                RestTemplate restTemplate = new RestTemplate();
                HttpHeaders headers = new HttpHeaders();
                String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
                headers.setContentType(MediaType.APPLICATION_JSON);
                headers.add(AUTHORIZATION_HEADER, bearerToken);
                HttpEntity<PrestataireDTO> requestEntityPrestataire = new HttpEntity<>(headers);
                PrestataireDTO prestataire = new PrestataireDTO();
                /*
                 * ResponseEntity<PrestataireDTO> responseEntityPrestataire =
                 * restTemplate.exchange(applicationProperties.getRestUrlAdmin() +
                 * "/api/prestataires/structure/" + structureId, HttpMethod.GET,
                 * requestEntityPrestataire, PrestataireDTO.class);
                 * prestataire = responseEntityPrestataire.getBody();
                 */

                Page<FactureGlobaleDTO> page = factureGlobaleService.findAllFacturesByDistrict(codeDistrict,
                                idPrestataire,
                                numero, dateDebutFG, dateFinFG, pageable);

                HttpEntity<MutuelleDTO> requestEntityMutuelle = new HttpEntity<>(headers);
                HttpEntity<TypeBeneficiaireDTO> requestEntityTypeBeneficiaire = new HttpEntity<>(headers);

                for (FactureGlobaleDTO factureGlobaleDTO : page.getContent()) {
                        prestataire = new PrestataireDTO();
                        ResponseEntity<PrestataireDTO> responseEntityPrestataire = restTemplate.exchange(
                                        applicationProperties.getRestUrlAdmin() + "/api/prestataires/"
                                                        + factureGlobaleDTO.getPrestataireId(),
                                        HttpMethod.GET, requestEntityPrestataire, PrestataireDTO.class);
                        prestataire = responseEntityPrestataire.getBody();
                        factureGlobaleDTO.setPrestataire(prestataire);

                        MutuelleDTO assureur = new MutuelleDTO();
                        ResponseEntity<MutuelleDTO> responseEntityAssureur = restTemplate.exchange(
                                        applicationProperties.getRestUrlAdmin() + "/api/mutuelles/"
                                                        + factureGlobaleDTO.getAssureurId(),
                                        HttpMethod.GET, requestEntityMutuelle, MutuelleDTO.class);
                        assureur = responseEntityAssureur.getBody();
                        factureGlobaleDTO.setAssureur(assureur);

                        // factureGlobaleDTO.setPrestataire(prestataire);
                        if (factureGlobaleDTO.getTypeBeneficiaireId() != null) {
                                TypeBeneficiaireDTO typeBeneficiaire = new TypeBeneficiaireDTO();
                                ResponseEntity<TypeBeneficiaireDTO> responseEntityTypeBeneficiaire = restTemplate
                                                .exchange(
                                                                applicationProperties.getRestUrlGestUdam()
                                                                                + "/api/type-beneficiaires/"
                                                                                + factureGlobaleDTO
                                                                                                .getTypeBeneficiaireId(),
                                                                HttpMethod.GET, requestEntityTypeBeneficiaire,
                                                                TypeBeneficiaireDTO.class);
                                typeBeneficiaire = responseEntityTypeBeneficiaire.getBody();
                                factureGlobaleDTO.setTypeBeneficiaire(typeBeneficiaire);

                        }

                }

                headers = PaginationUtil.generatePaginationHttpHeaders(page, "api/facture-globales/district");
                return ResponseEntity.ok().headers(headers).body(page.getContent());

        }




        /**
         * GET /facture-globales/district : get all the factureGlobales.
         *
         * @param pageable      the pagination information
         * @param prestataireId the prestataireId of the factureGlobaleDTO to retrieve
         * @param numero        the numero of the factureGlobaleDTO to retrieve
         * @param dateDebut     the dateDebut of the factureGlobaleDTO to retrieve
         * @param dateFIn       the dateFIn of the factureGlobaleDTO to retrieve
         * @return the ResponseEntity with status 200 (OK) and the list of
         *         factureGlobales in body
         */
       /* @GetMapping("/facture-globales/district")
        public ResponseEntity<List<FactureGlobaleDTO>> getAllFactureGlobalesByDistrict(Pageable pageable,

                        @RequestParam(value = "prestataireId") String prestataireId,

                        @RequestParam(value = "dateDebut") String dateDebut,
                        @RequestParam(value = "dateFin") String dateFin) {
                log.debug("REST request to get a page of FactureGlobales ", pageable.getPageSize());

                dateDebut = dateDebut.trim();
                dateFin = dateFin.trim();


                prestataireId = prestataireId.trim();
                Long idPrestataire = null;
                if (!prestataireId.equals("")) {
                        idPrestataire = Long.parseLong(prestataireId);
                }

                Date aujourdhui = new Date();
                SimpleDateFormat formater = null;

                Instant dateDebutFG = null;
                Instant dateFinFG = null;

                if (!dateDebut.equals("")) {
                        /*
                         * formater = new SimpleDateFormat("yyyy-MM-dd");
                         * dateDebut = formater.format(aujourdhui);
                         */
                      /*  dateDebutFG = formatDate(dateDebut + " 00:00:00", "yyyy-MM-dd HH:mm:ss");
                }

                if (!dateFin.equals("")) {
                        /*
                         * formater = new SimpleDateFormat("yyyy-MM-dd");
                         * dateFin = formater.format(aujourdhui);
                         */
                       /* dateFinFG = formatDate(dateFin + " 23:59:59", "yyyy-MM-dd HH:mm:ss");
                }

                log.debug("REST request to get FactureGlobale dateDebut: {}", dateDebut);
                log.debug("REST request to get FactureGlobale dateFin: {}", dateFin);

                // RECUPERER LES STRUCTURES CORRESPONDANTES
                RestTemplate restTemplate = new RestTemplate();
                HttpHeaders headers = new HttpHeaders();
                String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
                headers.setContentType(MediaType.APPLICATION_JSON);
                headers.add(AUTHORIZATION_HEADER, bearerToken);
                HttpEntity<PrestataireDTO> requestEntityPrestataire = new HttpEntity<>(headers);
                PrestataireDTO prestataire = new PrestataireDTO();
                /*
                 * ResponseEntity<PrestataireDTO> responseEntityPrestataire =
                 * restTemplate.exchange(applicationProperties.getRestUrlAdmin() +
                 * "/api/prestataires/structure/" + structureId, HttpMethod.GET,
                 * requestEntityPrestataire, PrestataireDTO.class);
                 * prestataire = responseEntityPrestataire.getBody();
                 */

                /*Page<FactureGlobaleDTO> page = factureGlobaleService.findAllFacturesByDistrict(
                                idPrestataire,
                                 dateDebutFG, dateFinFG, pageable);

                HttpEntity<MutuelleDTO> requestEntityMutuelle = new HttpEntity<>(headers);
                HttpEntity<TypeBeneficiaireDTO> requestEntityTypeBeneficiaire = new HttpEntity<>(headers);

                for (FactureGlobaleDTO factureGlobaleDTO : page.getContent()) {
                        prestataire = new PrestataireDTO();
                        ResponseEntity<PrestataireDTO> responseEntityPrestataire = restTemplate.exchange(
                                        applicationProperties.getRestUrlAdmin() + "/api/prestataires/"
                                                        + factureGlobaleDTO.getPrestataireId(),
                                        HttpMethod.GET, requestEntityPrestataire, PrestataireDTO.class);
                        prestataire = responseEntityPrestataire.getBody();
                        factureGlobaleDTO.setPrestataire(prestataire);

                        MutuelleDTO assureur = new MutuelleDTO();
                        ResponseEntity<MutuelleDTO> responseEntityAssureur = restTemplate.exchange(
                                        applicationProperties.getRestUrlAdmin() + "/api/mutuelles/"
                                                        + factureGlobaleDTO.getAssureurId(),
                                        HttpMethod.GET, requestEntityMutuelle, MutuelleDTO.class);
                        assureur = responseEntityAssureur.getBody();
                        factureGlobaleDTO.setAssureur(assureur);

                        // factureGlobaleDTO.setPrestataire(prestataire);
                        if (factureGlobaleDTO.getTypeBeneficiaireId() != null) {
                                TypeBeneficiaireDTO typeBeneficiaire = new TypeBeneficiaireDTO();
                                ResponseEntity<TypeBeneficiaireDTO> responseEntityTypeBeneficiaire = restTemplate
                                                .exchange(
                                                                applicationProperties.getRestUrlGestam()
                                                                                + "/api/type-beneficiaires/"
                                                                                + factureGlobaleDTO
                                                                                                .getTypeBeneficiaireId(),
                                                                HttpMethod.GET, requestEntityTypeBeneficiaire,
                                                                TypeBeneficiaireDTO.class);
                                typeBeneficiaire = responseEntityTypeBeneficiaire.getBody();
                                factureGlobaleDTO.setTypeBeneficiaire(typeBeneficiaire);

                        }

                }

                headers = PaginationUtil.generatePaginationHttpHeaders(page, "api/facture-globales/district");
                return ResponseEntity.ok().headers(headers).body(page.getContent());

        }*/



        ////////////////////////////////////////// UDAM
        // liste des factures globales receptionnée sur UDAM avec pagination By ND
        /**
         * GET /facture-globales : get all the factureglobales receptionnée.
         *
         * @param pageable the pagination information
         * @return the ResponseEntity with status 200 (OK) and the list of
         *         factureglobales in body
         */
        @GetMapping("/facture-globales/receptionne")
        public ResponseEntity<List<FactureGlobaleDTO>> getAllFactureGlobaleReceptionnes(
                        Pageable pageable,
                        @RequestParam(value = "structureId") Long structureId) {

                // RECUPERER LES STRUCTURES CORRESPONDANTES
                RestTemplate restTemplate = new RestTemplate();
                HttpHeaders headers = new HttpHeaders();
                String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
                headers.setContentType(MediaType.APPLICATION_JSON);
                headers.add(AUTHORIZATION_HEADER, bearerToken);

                HttpEntity<MutuelleDTO> requestEntityMutuelle = new HttpEntity<>(headers);
                HttpEntity<PrestataireDTO> requestEntityPrestataire = new HttpEntity<>(headers);
                HttpEntity<TypeBeneficiaireDTO> requestEntityTypeBeneficiaire = new HttpEntity<>(headers);

                MutuelleDTO assureur = new MutuelleDTO();
                ResponseEntity<MutuelleDTO> responseEntityAssureur = restTemplate.exchange(
                                applicationProperties.getRestUrlAdmin() + "/api/mutuelles/structure/"
                                                + structureId,
                                HttpMethod.GET, requestEntityMutuelle, MutuelleDTO.class);
                assureur = responseEntityAssureur.getBody();
                if (assureur == null) {
                        throw new BadRequestAlertException("ASSUREUR_INTROUVABLE", ENTITY_NAME, "1");
                }

                Page<FactureGlobaleDTO> page = factureGlobaleService.getAllFactureGlobaleReceptionnes(pageable,
                                assureur.getId());

                try {

                        for (FactureGlobaleDTO factureGlobaleDTO : page.getContent()) {
                                try {

                                        factureGlobaleDTO.setAssureur(assureur);

                                        PrestataireDTO prestataire = new PrestataireDTO();
                                        log.debug("URL ############ : {} \n",
                                                        applicationProperties.getRestUrlAdmin() + "/api/prestataires/"
                                                                        + factureGlobaleDTO.getPrestataireId());
                                        ResponseEntity<PrestataireDTO> responseEntityPrestataire = restTemplate
                                                        .exchange(
                                                                        applicationProperties.getRestUrlAdmin()
                                                                                        + "/api/prestataires/"
                                                                                        + factureGlobaleDTO
                                                                                                        .getPrestataireId(),
                                                                        HttpMethod.GET, requestEntityPrestataire,
                                                                        PrestataireDTO.class);
                                        prestataire = responseEntityPrestataire.getBody();

                                        log.debug("REST  prestataire ID: {} {} \n",
                                                        factureGlobaleDTO.getPrestataireId(), prestataire);

                                        factureGlobaleDTO.setPrestataire(prestataire);

                                        if (factureGlobaleDTO.getTypeBeneficiaireId() != null) {
                                                TypeBeneficiaireDTO typeBeneficiaire = new TypeBeneficiaireDTO();
                                                ResponseEntity<TypeBeneficiaireDTO> responseEntityTypeBeneficiaire = restTemplate
                                                                .exchange(
                                                                                applicationProperties
                                                                                                .getRestUrlGestUdam()
                                                                                                + "/api/type-beneficiaires/"
                                                                                                + factureGlobaleDTO
                                                                                                                .getTypeBeneficiaireId(),
                                                                                HttpMethod.GET,
                                                                                requestEntityTypeBeneficiaire,
                                                                                TypeBeneficiaireDTO.class);
                                                typeBeneficiaire = responseEntityTypeBeneficiaire.getBody();
                                                factureGlobaleDTO.setTypeBeneficiaire(typeBeneficiaire);

                                        }

                                } catch (Exception e) {
                                        // TODO: handle exception
                                }

                        }
                } catch (Exception e) {
                        // TODO: handle exception
                }

                // page = new PageImpl<FactureGlobaleDTO>(listFactureGlobales, pageable,
                // listFactureGlobales.size());

                headers = PaginationUtil.generatePaginationHttpHeaders(page, "/api/facture-globales/assureur");
                return ResponseEntity.ok().headers(headers).body(page.getContent());

        }


    @GetMapping("/facture-globales/receptionne/niveauCentral")
    public ResponseEntity<List<FactureGlobaleDTO>> getAllFactureGlobaleReceptionnesNiveauCentral(
        Pageable pageable,
        @RequestParam(value = "structureId") Long structureId) {

        // RECUPERER LES STRUCTURES CORRESPONDANTES
        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add(AUTHORIZATION_HEADER, bearerToken);

        HttpEntity<MutuelleDTO> requestEntityMutuelle = new HttpEntity<>(headers);
        HttpEntity<PrestataireDTO> requestEntityPrestataire = new HttpEntity<>(headers);
        HttpEntity<TypeBeneficiaireDTO> requestEntityTypeBeneficiaire = new HttpEntity<>(headers);

        MutuelleDTO assureur = new MutuelleDTO();
        ResponseEntity<MutuelleDTO> responseEntityAssureur = restTemplate.exchange(
            applicationProperties.getRestUrlAdmin() + "/api/mutuelles/structure/"
                + structureId,
            HttpMethod.GET, requestEntityMutuelle, MutuelleDTO.class);
        assureur = responseEntityAssureur.getBody();
        if (assureur == null) {
            throw new BadRequestAlertException("ASSUREUR_INTROUVABLE", ENTITY_NAME, "1");
        }

        Page<FactureGlobaleDTO> page = factureGlobaleService.getAllFactureGlobaleReceptionnesNiveauCentral(pageable);

        try {

            for (FactureGlobaleDTO factureGlobaleDTO : page.getContent()) {
                try {

                    factureGlobaleDTO.setAssureur(assureur);

                    PrestataireDTO prestataire = new PrestataireDTO();
                    log.debug("URL ############ : {} \n",
                        applicationProperties.getRestUrlAdmin() + "/api/prestataires/"
                            + factureGlobaleDTO.getPrestataireId());
                    ResponseEntity<PrestataireDTO> responseEntityPrestataire = restTemplate
                        .exchange(
                            applicationProperties.getRestUrlAdmin()
                                + "/api/prestataires/"
                                + factureGlobaleDTO
                                .getPrestataireId(),
                            HttpMethod.GET, requestEntityPrestataire,
                            PrestataireDTO.class);
                    prestataire = responseEntityPrestataire.getBody();

                    log.debug("REST  prestataire ID: {} {} \n",
                        factureGlobaleDTO.getPrestataireId(), prestataire);

                    factureGlobaleDTO.setPrestataire(prestataire);

                    if (factureGlobaleDTO.getTypeBeneficiaireId() != null) {
                        TypeBeneficiaireDTO typeBeneficiaire = new TypeBeneficiaireDTO();
                        ResponseEntity<TypeBeneficiaireDTO> responseEntityTypeBeneficiaire = restTemplate
                            .exchange(
                                applicationProperties
                                    .getRestUrlGestUdam()
                                    + "/api/type-beneficiaires/"
                                    + factureGlobaleDTO
                                    .getTypeBeneficiaireId(),
                                HttpMethod.GET,
                                requestEntityTypeBeneficiaire,
                                TypeBeneficiaireDTO.class);
                        typeBeneficiaire = responseEntityTypeBeneficiaire.getBody();
                        factureGlobaleDTO.setTypeBeneficiaire(typeBeneficiaire);

                    }

                } catch (Exception e) {
                    // TODO: handle exception
                }

            }
        } catch (Exception e) {
            // TODO: handle exception
        }

        // page = new PageImpl<FactureGlobaleDTO>(listFactureGlobales, pageable,
        // listFactureGlobales.size());

        headers = PaginationUtil.generatePaginationHttpHeaders(page, "/api/facture-globales/assureur");
        return ResponseEntity.ok().headers(headers).body(page.getContent());

    }


    @GetMapping("/facture-globales/receptionne/byRegionId")
    public ResponseEntity<List<FactureGlobaleDTO>> getAllFactureGlobaleReceptionnesByRegionId(
        Pageable pageable,
        @RequestParam(value = "structureId") Long structureId,
        @RequestParam(value = "regionId") Long regionId
        ) {

        // RECUPERER LES STRUCTURES CORRESPONDANTES
        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add(AUTHORIZATION_HEADER, bearerToken);

        HttpEntity<MutuelleDTO> requestEntityMutuelle = new HttpEntity<>(headers);
        HttpEntity<PrestataireDTO> requestEntityPrestataire = new HttpEntity<>(headers);
        HttpEntity<TypeBeneficiaireDTO> requestEntityTypeBeneficiaire = new HttpEntity<>(headers);

        MutuelleDTO assureur = new MutuelleDTO();
        ResponseEntity<MutuelleDTO> responseEntityAssureur = restTemplate.exchange(
            applicationProperties.getRestUrlAdmin() + "/api/mutuelles/structure/"
                + structureId,
            HttpMethod.GET, requestEntityMutuelle, MutuelleDTO.class);
        assureur = responseEntityAssureur.getBody();
        if (assureur == null) {
            throw new BadRequestAlertException("ASSUREUR_INTROUVABLE", ENTITY_NAME, "1");
        }

        Page<FactureGlobaleDTO> page = factureGlobaleService.getAllFactureGlobaleReceptionnesByRegionId(pageable,
            regionId);

        try {

            for (FactureGlobaleDTO factureGlobaleDTO : page.getContent()) {
                try {

                    factureGlobaleDTO.setAssureur(assureur);

                    PrestataireDTO prestataire = new PrestataireDTO();
                    log.debug("URL ############ : {} \n",
                        applicationProperties.getRestUrlAdmin() + "/api/prestataires/"
                            + factureGlobaleDTO.getPrestataireId());
                    ResponseEntity<PrestataireDTO> responseEntityPrestataire = restTemplate
                        .exchange(
                            applicationProperties.getRestUrlAdmin()
                                + "/api/prestataires/"
                                + factureGlobaleDTO
                                .getPrestataireId(),
                            HttpMethod.GET, requestEntityPrestataire,
                            PrestataireDTO.class);
                    prestataire = responseEntityPrestataire.getBody();

                    log.debug("REST  prestataire ID: {} {} \n",
                        factureGlobaleDTO.getPrestataireId(), prestataire);

                    factureGlobaleDTO.setPrestataire(prestataire);

                    if (factureGlobaleDTO.getTypeBeneficiaireId() != null) {
                        TypeBeneficiaireDTO typeBeneficiaire = new TypeBeneficiaireDTO();
                        ResponseEntity<TypeBeneficiaireDTO> responseEntityTypeBeneficiaire = restTemplate
                            .exchange(
                                applicationProperties
                                    .getRestUrlGestUdam()
                                    + "/api/type-beneficiaires/"
                                    + factureGlobaleDTO
                                    .getTypeBeneficiaireId(),
                                HttpMethod.GET,
                                requestEntityTypeBeneficiaire,
                                TypeBeneficiaireDTO.class);
                        typeBeneficiaire = responseEntityTypeBeneficiaire.getBody();
                        factureGlobaleDTO.setTypeBeneficiaire(typeBeneficiaire);

                    }

                } catch (Exception e) {
                    // TODO: handle exception
                }

            }
        } catch (Exception e) {
            // TODO: handle exception
        }


        headers = PaginationUtil.generatePaginationHttpHeaders(page, "/api/facture-globales/assureur");
        return ResponseEntity.ok().headers(headers).body(page.getContent());

    }

        @GetMapping("/facture-globales/countFGEnvoye")
        public Long countFGEnvoye(@RequestParam(value = "structureId") Long structureId) {
                log.debug("REST request to get structureId : {}", structureId);
                LocalDate aujourdhui =LocalDate.now();
                log.info("aujourdhui ------------------------ : {}", aujourdhui);
                int anneeEncours=aujourdhui.getYear();
                log.info("anneeEncours ------------------------ : {}", anneeEncours);
                   // RECUPERER LES STRUCTURES CORRESPONDANTES
        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();

         String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
            log.info("TOKEN TOKEN ------------------------ : {}", bearerToken);
            headers.set("Accept", "application/json");
            headers.add(AUTHORIZATION_HEADER, bearerToken);


        HttpEntity<MutuelleDTO> requestEntityMutuelle = new HttpEntity<>(headers);

                MutuelleDTO assureur = new MutuelleDTO();
                 log.info("URL ::::::  "+applicationProperties.getRestUrlAdmin() + "/api/mutuelles/structure/"+ structureId);

                ResponseEntity<MutuelleDTO> responseEntityAssureur = restTemplate.exchange(
                    applicationProperties.getRestUrlAdmin() + "/api/mutuelles/structure/"
                        + structureId,
                    HttpMethod.GET, requestEntityMutuelle, MutuelleDTO.class);

                assureur = responseEntityAssureur.getBody();
                log.debug("REST  assureur ID: {}",
                assureur.getId());

        Long page = factureGlobaleService.countFGEnvoye(assureur.getId(),anneeEncours);
        return page;
        }


        @GetMapping("/facture-globales/countFGEnTraitement")
        public Long countFGEnTraitement(@RequestParam(value = "structureId") Long structureId) {
                log.debug("REST request to get structureId : {}", structureId);
                LocalDate aujourdhui =LocalDate.now();
                log.info("aujourdhui ------------------------ : {}", aujourdhui);
                int anneeEncours=aujourdhui.getYear();
                log.info("anneeEncours ------------------------ : {}", anneeEncours);
                   // RECUPERER LES STRUCTURES CORRESPONDANTES
        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();

         String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
            log.info("TOKEN TOKEN ------------------------ : {}", bearerToken);
            headers.set("Accept", "application/json");
            headers.add(AUTHORIZATION_HEADER, bearerToken);


        HttpEntity<MutuelleDTO> requestEntityMutuelle = new HttpEntity<>(headers);

                MutuelleDTO assureur = new MutuelleDTO();
                 log.info("URL ::::::  "+applicationProperties.getRestUrlAdmin() + "/api/mutuelles/structure/"+ structureId);

                ResponseEntity<MutuelleDTO> responseEntityAssureur = restTemplate.exchange(
                    applicationProperties.getRestUrlAdmin() + "/api/mutuelles/structure/"
                        + structureId,
                    HttpMethod.GET, requestEntityMutuelle, MutuelleDTO.class);

                assureur = responseEntityAssureur.getBody();
                log.debug("REST  assureur ID: {}",
                assureur.getId());

        Long page = factureGlobaleService.countFGEnTraitement(assureur.getId(),anneeEncours);
        return page;
        }



        @GetMapping("/facture-globales/countFGRegle")
        public Long countFGRegle(@RequestParam(value = "structureId") Long structureId) {
                log.debug("REST request to get structureId : {}", structureId);
                LocalDate aujourdhui =LocalDate.now();
                log.info("aujourdhui ------------------------ : {}", aujourdhui);
                int anneeEncours=aujourdhui.getYear();
                log.info("anneeEncours ------------------------ : {}", anneeEncours);
                   // RECUPERER LES STRUCTURES CORRESPONDANTES
        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();

         String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
            log.info("TOKEN TOKEN ------------------------ : {}", bearerToken);
            headers.set("Accept", "application/json");
            headers.add(AUTHORIZATION_HEADER, bearerToken);


        HttpEntity<MutuelleDTO> requestEntityMutuelle = new HttpEntity<>(headers);

                MutuelleDTO assureur = new MutuelleDTO();
                 log.info("URL ::::::  "+applicationProperties.getRestUrlAdmin() + "/api/mutuelles/structure/"+ structureId);

                ResponseEntity<MutuelleDTO> responseEntityAssureur = restTemplate.exchange(
                    applicationProperties.getRestUrlAdmin() + "/api/mutuelles/structure/"
                        + structureId,
                    HttpMethod.GET, requestEntityMutuelle, MutuelleDTO.class);

                assureur = responseEntityAssureur.getBody();
                log.debug("REST  assureur ID: {}",
                assureur.getId());

        Long page = factureGlobaleService.countFGRegle(assureur.getId(),anneeEncours);
        return page;
        }

    // liste des factures globales traite sur UDAM avec pagination By ND
        /**
         * GET /facture-globales : get all the factureglobales receptionnée.
         *
         * @param pageable the pagination information
         * @return the ResponseEntity with status 200 (OK) and the list of
         *         factureglobales in body
         */
        /*
         * @GetMapping("/facture-globales/traite")
         * public ResponseEntity<List<FactureGlobaleDTO>>
         * getAllFactureGlobaleTraites(Pageable pageable,
         * Long assureurId) {
         * log.debug("REST request to get a page of FactureGlobales");
         * Page<FactureGlobaleDTO> page =
         * factureGlobaleService.getAllFactureGlobaleTraites(pageable, assureurId);
         * HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(page,
         * "/api/facture-globales");
         * return ResponseEntity.ok().headers(headers).body(page.getContent());
         * }
         */

        @GetMapping("/facture-globales/traite")
        public ResponseEntity<List<FactureGlobaleDTO>> getAllFactureGlobaleTraites(
                        Pageable pageable,
                        @RequestParam(value = "structureId") Long structureId) {

                // RECUPERER LES STRUCTURES CORRESPONDANTES
                RestTemplate restTemplate = new RestTemplate();
                HttpHeaders headers = new HttpHeaders();
                String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
                headers.setContentType(MediaType.APPLICATION_JSON);
                headers.add(AUTHORIZATION_HEADER, bearerToken);

                HttpEntity<MutuelleDTO> requestEntityMutuelle = new HttpEntity<>(headers);
                HttpEntity<PrestataireDTO> requestEntityPrestataire = new HttpEntity<>(headers);
                HttpEntity<TypeBeneficiaireDTO> requestEntityTypeBeneficiaire = new HttpEntity<>(headers);

                MutuelleDTO assureur = new MutuelleDTO();
                ResponseEntity<MutuelleDTO> responseEntityAssureur = restTemplate.exchange(
                                applicationProperties.getRestUrlAdmin() + "/api/mutuelles/structure/"
                                                + structureId,
                                HttpMethod.GET, requestEntityMutuelle, MutuelleDTO.class);
                assureur = responseEntityAssureur.getBody();
                if (assureur == null) {
                        throw new BadRequestAlertException("ASSUREUR_INTROUVABLE", ENTITY_NAME, "1");
                }

                Page<FactureGlobaleDTO> page = factureGlobaleService.getAllFactureGlobaleTraites(pageable,
                                assureur.getId());

                try {

                        for (FactureGlobaleDTO factureGlobaleDTO : page.getContent()) {
                                try {

                                        factureGlobaleDTO.setAssureur(assureur);

                                        PrestataireDTO prestataire = new PrestataireDTO();
                                        log.debug("URL ############ : {} \n",
                                                        applicationProperties.getRestUrlAdmin() + "/api/prestataires/"
                                                                        + factureGlobaleDTO.getPrestataireId());
                                        ResponseEntity<PrestataireDTO> responseEntityPrestataire = restTemplate
                                                        .exchange(
                                                                        applicationProperties.getRestUrlAdmin()
                                                                                        + "/api/prestataires/"
                                                                                        + factureGlobaleDTO
                                                                                                        .getPrestataireId(),
                                                                        HttpMethod.GET, requestEntityPrestataire,
                                                                        PrestataireDTO.class);
                                        prestataire = responseEntityPrestataire.getBody();

                                        log.debug("REST  prestataire ID: {} {} \n",
                                                        factureGlobaleDTO.getPrestataireId(), prestataire);

                                        factureGlobaleDTO.setPrestataire(prestataire);

                                        if (factureGlobaleDTO.getTypeBeneficiaireId() != null) {
                                                TypeBeneficiaireDTO typeBeneficiaire = new TypeBeneficiaireDTO();
                                                ResponseEntity<TypeBeneficiaireDTO> responseEntityTypeBeneficiaire = restTemplate
                                                                .exchange(
                                                                                applicationProperties
                                                                                                .getRestUrlGestUdam()
                                                                                                + "/api/type-beneficiaires/"
                                                                                                + factureGlobaleDTO
                                                                                                                .getTypeBeneficiaireId(),
                                                                                HttpMethod.GET,
                                                                                requestEntityTypeBeneficiaire,
                                                                                TypeBeneficiaireDTO.class);
                                                typeBeneficiaire = responseEntityTypeBeneficiaire.getBody();
                                                factureGlobaleDTO.setTypeBeneficiaire(typeBeneficiaire);

                                        }

                                } catch (Exception e) {
                                        // TODO: handle exception
                                }

                        }
                } catch (Exception e) {
                        // TODO: handle exception
                }

                // page = new PageImpl<FactureGlobaleDTO>(listFactureGlobales, pageable,
                // listFactureGlobales.size());

                headers = PaginationUtil.generatePaginationHttpHeaders(page, "/api/facture-globales/assureur");
                return ResponseEntity.ok().headers(headers).body(page.getContent());

        }

        
        @GetMapping("/facture-globales/nonTraite")
        public ResponseEntity<List<FactureGlobaleDTO>> getAllFactureGlobaleNonTraites(
                        Pageable pageable,
                        @RequestParam(value = "structureId") Long structureId) {

                // RECUPERER LES STRUCTURES CORRESPONDANTES
                RestTemplate restTemplate = new RestTemplate();
                HttpHeaders headers = new HttpHeaders();
                String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
                headers.setContentType(MediaType.APPLICATION_JSON);
                headers.add(AUTHORIZATION_HEADER, bearerToken);

                HttpEntity<MutuelleDTO> requestEntityMutuelle = new HttpEntity<>(headers);
                HttpEntity<PrestataireDTO> requestEntityPrestataire = new HttpEntity<>(headers);
                HttpEntity<TypeBeneficiaireDTO> requestEntityTypeBeneficiaire = new HttpEntity<>(headers);

                MutuelleDTO assureur = new MutuelleDTO();
                ResponseEntity<MutuelleDTO> responseEntityAssureur = restTemplate.exchange(
                                applicationProperties.getRestUrlAdmin() + "/api/mutuelles/structure/"
                                                + structureId,
                                HttpMethod.GET, requestEntityMutuelle, MutuelleDTO.class);
                assureur = responseEntityAssureur.getBody();
                if (assureur == null) {
                        throw new BadRequestAlertException("ASSUREUR_INTROUVABLE", ENTITY_NAME, "1");
                }

                Page<FactureGlobaleDTO> page = factureGlobaleService.getAllFactureGlobaleNonTraites(pageable,
                                assureur.getId());

                try {

                        for (FactureGlobaleDTO factureGlobaleDTO : page.getContent()) {
                                try {

                                        factureGlobaleDTO.setAssureur(assureur);

                                        PrestataireDTO prestataire = new PrestataireDTO();
                                        log.debug("URL ############ : {} \n",
                                                        applicationProperties.getRestUrlAdmin() + "/api/prestataires/"
                                                                        + factureGlobaleDTO.getPrestataireId());
                                        ResponseEntity<PrestataireDTO> responseEntityPrestataire = restTemplate
                                                        .exchange(
                                                                        applicationProperties.getRestUrlAdmin()
                                                                                        + "/api/prestataires/"
                                                                                        + factureGlobaleDTO
                                                                                                        .getPrestataireId(),
                                                                        HttpMethod.GET, requestEntityPrestataire,
                                                                        PrestataireDTO.class);
                                        prestataire = responseEntityPrestataire.getBody();

                                        log.debug("REST  prestataire ID: {} {} \n",
                                                        factureGlobaleDTO.getPrestataireId(), prestataire);

                                        factureGlobaleDTO.setPrestataire(prestataire);

                                        if (factureGlobaleDTO.getTypeBeneficiaireId() != null) {
                                                TypeBeneficiaireDTO typeBeneficiaire = new TypeBeneficiaireDTO();
                                                ResponseEntity<TypeBeneficiaireDTO> responseEntityTypeBeneficiaire = restTemplate
                                                                .exchange(
                                                                                applicationProperties
                                                                                                .getRestUrlGestUdam()
                                                                                                + "/api/type-beneficiaires/"
                                                                                                + factureGlobaleDTO
                                                                                                                .getTypeBeneficiaireId(),
                                                                                HttpMethod.GET,
                                                                                requestEntityTypeBeneficiaire,
                                                                                TypeBeneficiaireDTO.class);
                                                typeBeneficiaire = responseEntityTypeBeneficiaire.getBody();
                                                factureGlobaleDTO.setTypeBeneficiaire(typeBeneficiaire);

                                        }

                                } catch (Exception e) {
                                        // TODO: handle exception
                                }

                        }
                } catch (Exception e) {
                        // TODO: handle exception
                }

                // page = new PageImpl<FactureGlobaleDTO>(listFactureGlobales, pageable,
                // listFactureGlobales.size());

                headers = PaginationUtil.generatePaginationHttpHeaders(page, "/api/facture-globales/assureur");
                return ResponseEntity.ok().headers(headers).body(page.getContent());

        }


    @GetMapping("/facture-globales/traite/byRegionId")
    public ResponseEntity<List<FactureGlobaleDTO>> getAllFactureGlobaleTraitesByRegionId(
        Pageable pageable,
        @RequestParam(value = "structureId") Long structureId,
        @RequestParam(value = "regionId") Long regionId
        ) {

        // RECUPERER LES STRUCTURES CORRESPONDANTES
        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add(AUTHORIZATION_HEADER, bearerToken);

        HttpEntity<MutuelleDTO> requestEntityMutuelle = new HttpEntity<>(headers);
        HttpEntity<PrestataireDTO> requestEntityPrestataire = new HttpEntity<>(headers);
        HttpEntity<TypeBeneficiaireDTO> requestEntityTypeBeneficiaire = new HttpEntity<>(headers);

        MutuelleDTO assureur = new MutuelleDTO();
        ResponseEntity<MutuelleDTO> responseEntityAssureur = restTemplate.exchange(
            applicationProperties.getRestUrlAdmin() + "/api/mutuelles/structure/"
                + structureId,
            HttpMethod.GET, requestEntityMutuelle, MutuelleDTO.class);
        assureur = responseEntityAssureur.getBody();
        if (assureur == null) {
            throw new BadRequestAlertException("ASSUREUR_INTROUVABLE", ENTITY_NAME, "1");
        }

        Page<FactureGlobaleDTO> page = factureGlobaleService.getAllFactureGlobaleTraitesByRegionId(pageable,
            regionId);

        try {

            for (FactureGlobaleDTO factureGlobaleDTO : page.getContent()) {
                try {

                    factureGlobaleDTO.setAssureur(assureur);

                    PrestataireDTO prestataire = new PrestataireDTO();
                    log.debug("URL ############ : {} \n",
                        applicationProperties.getRestUrlAdmin() + "/api/prestataires/"
                            + factureGlobaleDTO.getPrestataireId());
                    ResponseEntity<PrestataireDTO> responseEntityPrestataire = restTemplate
                        .exchange(
                            applicationProperties.getRestUrlAdmin()
                                + "/api/prestataires/"
                                + factureGlobaleDTO
                                .getPrestataireId(),
                            HttpMethod.GET, requestEntityPrestataire,
                            PrestataireDTO.class);
                    prestataire = responseEntityPrestataire.getBody();

                    log.debug("REST  prestataire ID: {} {} \n",
                        factureGlobaleDTO.getPrestataireId(), prestataire);

                    factureGlobaleDTO.setPrestataire(prestataire);

                    if (factureGlobaleDTO.getTypeBeneficiaireId() != null) {
                        TypeBeneficiaireDTO typeBeneficiaire = new TypeBeneficiaireDTO();
                        ResponseEntity<TypeBeneficiaireDTO> responseEntityTypeBeneficiaire = restTemplate
                            .exchange(
                                applicationProperties
                                    .getRestUrlGestUdam()
                                    + "/api/type-beneficiaires/"
                                    + factureGlobaleDTO
                                    .getTypeBeneficiaireId(),
                                HttpMethod.GET,
                                requestEntityTypeBeneficiaire,
                                TypeBeneficiaireDTO.class);
                        typeBeneficiaire = responseEntityTypeBeneficiaire.getBody();
                        factureGlobaleDTO.setTypeBeneficiaire(typeBeneficiaire);

                    }

                } catch (Exception e) {
                    // TODO: handle exception
                }

            }
        } catch (Exception e) {
            // TODO: handle exception
        }

        // page = new PageImpl<FactureGlobaleDTO>(listFactureGlobales, pageable,
        // listFactureGlobales.size());

        headers = PaginationUtil.generatePaginationHttpHeaders(page, "/api/facture-globales/assureur");
        return ResponseEntity.ok().headers(headers).body(page.getContent());

    }

    @GetMapping("/facture-globales/traite/NC")
    public ResponseEntity<List<FactureGlobaleDTO>> getAllFactureGlobaleTraitesByNC(
        Pageable pageable,
        @RequestParam(value = "structureId") Long structureId
    ) {

        // RECUPERER LES STRUCTURES CORRESPONDANTES
        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add(AUTHORIZATION_HEADER, bearerToken);

        HttpEntity<MutuelleDTO> requestEntityMutuelle = new HttpEntity<>(headers);
        HttpEntity<PrestataireDTO> requestEntityPrestataire = new HttpEntity<>(headers);
        HttpEntity<TypeBeneficiaireDTO> requestEntityTypeBeneficiaire = new HttpEntity<>(headers);

        MutuelleDTO assureur = new MutuelleDTO();
        ResponseEntity<MutuelleDTO> responseEntityAssureur = restTemplate.exchange(
            applicationProperties.getRestUrlAdmin() + "/api/mutuelles/structure/"
                + structureId,
            HttpMethod.GET, requestEntityMutuelle, MutuelleDTO.class);
        assureur = responseEntityAssureur.getBody();
        if (assureur == null) {
            throw new BadRequestAlertException("ASSUREUR_INTROUVABLE", ENTITY_NAME, "1");
        }

        Page<FactureGlobaleDTO> page = factureGlobaleService.getAllFactureGlobaleTraitesNC(pageable);

        try {

            for (FactureGlobaleDTO factureGlobaleDTO : page.getContent()) {
                try {

                    factureGlobaleDTO.setAssureur(assureur);

                    PrestataireDTO prestataire = new PrestataireDTO();
                    log.debug("URL ############ : {} \n",
                        applicationProperties.getRestUrlAdmin() + "/api/prestataires/"
                            + factureGlobaleDTO.getPrestataireId());
                    ResponseEntity<PrestataireDTO> responseEntityPrestataire = restTemplate
                        .exchange(
                            applicationProperties.getRestUrlAdmin()
                                + "/api/prestataires/"
                                + factureGlobaleDTO
                                .getPrestataireId(),
                            HttpMethod.GET, requestEntityPrestataire,
                            PrestataireDTO.class);
                    prestataire = responseEntityPrestataire.getBody();

                    log.debug("REST  prestataire ID: {} {} \n",
                        factureGlobaleDTO.getPrestataireId(), prestataire);

                    factureGlobaleDTO.setPrestataire(prestataire);

                    if (factureGlobaleDTO.getTypeBeneficiaireId() != null) {
                        TypeBeneficiaireDTO typeBeneficiaire = new TypeBeneficiaireDTO();
                        ResponseEntity<TypeBeneficiaireDTO> responseEntityTypeBeneficiaire = restTemplate
                            .exchange(
                                applicationProperties
                                    .getRestUrlGestUdam()
                                    + "/api/type-beneficiaires/"
                                    + factureGlobaleDTO
                                    .getTypeBeneficiaireId(),
                                HttpMethod.GET,
                                requestEntityTypeBeneficiaire,
                                TypeBeneficiaireDTO.class);
                        typeBeneficiaire = responseEntityTypeBeneficiaire.getBody();
                        factureGlobaleDTO.setTypeBeneficiaire(typeBeneficiaire);

                    }

                } catch (Exception e) {
                    // TODO: handle exception
                }

            }
        } catch (Exception e) {
            // TODO: handle exception
        }

        // page = new PageImpl<FactureGlobaleDTO>(listFactureGlobales, pageable,
        // listFactureGlobales.size());

        headers = PaginationUtil.generatePaginationHttpHeaders(page, "/api/facture-globales/assureur");
        return ResponseEntity.ok().headers(headers).body(page.getContent());

    }

        // liste des factures globales envoyé sur UDAM avec pagination By ND
        /**
         * GET /facture-globales : get all the factureglobales envoyee.
         *
         * @param pageable the pagination information
         * @return the ResponseEntity with status 200 (OK) and the list of
         *         factureglobales in body
         */
        /*
         * @GetMapping("/facture-globales/envoye")
         * public ResponseEntity<List<FactureGlobaleDTO>>
         * getAllFactureGlobaleEnvoyes(Pageable pageable,
         * Long assureurId) {
         * log.debug("REST request to get a page of FactureGlobales");
         * Page<FactureGlobaleDTO> page =
         * factureGlobaleService.getAllFactureGlobaleEnvoyes(pageable, assureurId);
         * HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(page,
         * "/api/facture-globales");
         * return ResponseEntity.ok().headers(headers).body(page.getContent());
         * }
         */

        /////////////////////////////////// facture g envoye //////////////////////////
        // liste des factures globales envoyé sur UDAM avec pagination By ND
        /**
         * GET /facture-globales : get all the factureglobales envoyee.
         *
         * @param pageable the pagination information
         * @return the ResponseEntity with status 200 (OK) and the list of
         *         factureglobales in body
         */
        @GetMapping("/facture-globales/envoye")
        public ResponseEntity<List<FactureGlobaleDTO>> getAllFactureGlobaleEnvoyes(
                        Pageable pageable,
                        @RequestParam(value = "structureId") Long structureId) {

                // RECUPERER LES STRUCTURES CORRESPONDANTES
                RestTemplate restTemplate = new RestTemplate();
                HttpHeaders headers = new HttpHeaders();
                String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
                headers.setContentType(MediaType.APPLICATION_JSON);
                headers.add(AUTHORIZATION_HEADER, bearerToken);

                HttpEntity<MutuelleDTO> requestEntityMutuelle = new HttpEntity<>(headers);
                HttpEntity<PrestataireDTO> requestEntityPrestataire = new HttpEntity<>(headers);
                HttpEntity<TypeBeneficiaireDTO> requestEntityTypeBeneficiaire = new HttpEntity<>(headers);

                MutuelleDTO assureur = new MutuelleDTO();
                ResponseEntity<MutuelleDTO> responseEntityAssureur = restTemplate.exchange(
                                applicationProperties.getRestUrlAdmin() + "/api/mutuelles/structure/"
                                                + structureId,
                                HttpMethod.GET, requestEntityMutuelle, MutuelleDTO.class);
                assureur = responseEntityAssureur.getBody();
                if (assureur == null) {
                        throw new BadRequestAlertException("ASSUREUR_INTROUVABLE", ENTITY_NAME, "1");
                }

                Page<FactureGlobaleDTO> page = factureGlobaleService.getAllFactureGlobaleEnvoyes(pageable,
                                assureur.getId());

                try {

                        for (FactureGlobaleDTO factureGlobaleDTO : page.getContent()) {
                                try {

                                        factureGlobaleDTO.setAssureur(assureur);

                                        PrestataireDTO prestataire = new PrestataireDTO();
                                        log.debug("URL ############ : {} \n",
                                                        applicationProperties.getRestUrlAdmin() + "/api/prestataires/"
                                                                        + factureGlobaleDTO.getPrestataireId());
                                        ResponseEntity<PrestataireDTO> responseEntityPrestataire = restTemplate
                                                        .exchange(
                                                                        applicationProperties.getRestUrlAdmin()
                                                                                        + "/api/prestataires/"
                                                                                        + factureGlobaleDTO
                                                                                                        .getPrestataireId(),
                                                                        HttpMethod.GET, requestEntityPrestataire,
                                                                        PrestataireDTO.class);
                                        prestataire = responseEntityPrestataire.getBody();

                                        log.debug("REST  prestataire ID: {} {} \n",
                                                        factureGlobaleDTO.getPrestataireId(), prestataire);

                                        factureGlobaleDTO.setPrestataire(prestataire);

                                        if (factureGlobaleDTO.getTypeBeneficiaireId() != null) {
                                                TypeBeneficiaireDTO typeBeneficiaire = new TypeBeneficiaireDTO();
                                                ResponseEntity<TypeBeneficiaireDTO> responseEntityTypeBeneficiaire = restTemplate
                                                                .exchange(
                                                                                applicationProperties
                                                                                                .getRestUrlGestUdam()
                                                                                                + "/api/type-beneficiaires/"
                                                                                                + factureGlobaleDTO
                                                                                                                .getTypeBeneficiaireId(),
                                                                                HttpMethod.GET,
                                                                                requestEntityTypeBeneficiaire,
                                                                                TypeBeneficiaireDTO.class);
                                                typeBeneficiaire = responseEntityTypeBeneficiaire.getBody();
                                                factureGlobaleDTO.setTypeBeneficiaire(typeBeneficiaire);

                                        }

                                } catch (Exception e) {
                                        // TODO: handle exception
                                }

                        }
                } catch (Exception e) {
                        // TODO: handle exception
                }

                // page = new PageImpl<FactureGlobaleDTO>(listFactureGlobales, pageable,
                // listFactureGlobales.size());

                headers = PaginationUtil.generatePaginationHttpHeaders(page, "/api/facture-globales/assureur");
                return ResponseEntity.ok().headers(headers).body(page.getContent());

        }





    @GetMapping("/facture-globales/byRegionID")
    public ResponseEntity<List<FactureGlobaleDTO>> getAllFactureGlobaleByRegionId(
        Pageable pageable,
        @RequestParam(value = "regionId") Long regionId,
        @RequestParam(value = "structureId") Long structureId) {


        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add(AUTHORIZATION_HEADER, bearerToken);

        HttpEntity<MutuelleDTO> requestEntityMutuelle = new HttpEntity<>(headers);
        HttpEntity<PrestataireDTO> requestEntityPrestataire = new HttpEntity<>(headers);
        HttpEntity<TypeBeneficiaireDTO> requestEntityTypeBeneficiaire = new HttpEntity<>(headers);

        MutuelleDTO assureur = new MutuelleDTO();
        ResponseEntity<MutuelleDTO> responseEntityAssureur = restTemplate.exchange(
            applicationProperties.getRestUrlAdmin() + "/api/mutuelles/structure/"
                + structureId,
            HttpMethod.GET, requestEntityMutuelle, MutuelleDTO.class);
        assureur = responseEntityAssureur.getBody();
        if (assureur == null) {
            throw new BadRequestAlertException("ASSUREUR_INTROUVABLE", ENTITY_NAME, "1");
        }



        Page<FactureGlobaleDTO> page = factureGlobaleService.getAllFactureGlobaleByRegionId(pageable,
            regionId);


        try {

            for (FactureGlobaleDTO factureGlobaleDTO : page.getContent()) {
                try {

                    factureGlobaleDTO.setAssureur(assureur);

                    PrestataireDTO prestataire = new PrestataireDTO();
                    log.debug("URL ############ : {} \n",
                        applicationProperties.getRestUrlAdmin() + "/api/prestataires/"
                            + factureGlobaleDTO.getPrestataireId());
                    ResponseEntity<PrestataireDTO> responseEntityPrestataire = restTemplate
                        .exchange(
                            applicationProperties.getRestUrlAdmin()
                                + "/api/prestataires/"
                                + factureGlobaleDTO
                                .getPrestataireId(),
                            HttpMethod.GET, requestEntityPrestataire,
                            PrestataireDTO.class);
                    prestataire = responseEntityPrestataire.getBody();

                    log.debug("REST  prestataire ID: {} {} \n",
                        factureGlobaleDTO.getPrestataireId(), prestataire);

                    factureGlobaleDTO.setPrestataire(prestataire);

                    if (factureGlobaleDTO.getTypeBeneficiaireId() != null) {
                        TypeBeneficiaireDTO typeBeneficiaire = new TypeBeneficiaireDTO();
                        ResponseEntity<TypeBeneficiaireDTO> responseEntityTypeBeneficiaire = restTemplate
                            .exchange(
                                applicationProperties
                                    .getRestUrlGestUdam()
                                    + "/api/type-beneficiaires/"
                                    + factureGlobaleDTO
                                    .getTypeBeneficiaireId(),
                                HttpMethod.GET,
                                requestEntityTypeBeneficiaire,
                                TypeBeneficiaireDTO.class);
                        typeBeneficiaire = responseEntityTypeBeneficiaire.getBody();
                        factureGlobaleDTO.setTypeBeneficiaire(typeBeneficiaire);

                    }

                } catch (Exception e) {
                    // TODO: handle exception
                }

            }
        } catch (Exception e) {
            // TODO: handle exception
        }



        headers = PaginationUtil.generatePaginationHttpHeaders(page, "/api/facture-globales/byRegionID");
        return ResponseEntity.ok().headers(headers).body(page.getContent());

    }


    @GetMapping("/facture-globales/countByRegionID")
    public Long countAllFactureGlobaleByRegionId(

        @RequestParam(value = "regionId") Long regionId) {

       Long page = factureGlobaleService.countAllFactureGlobaleByRegionId(
            regionId);
    return page;

    }

    @GetMapping("/facture-globales/traitement/countByRegionID")
    public Long countAllFactureGlobaleTraitementByRegionId(

        @RequestParam(value = "regionId") Long regionId) {

        Long page = factureGlobaleService.countAllFactureGlobaleEnTraitementByRegionId(
            regionId);
        return page;

    }

    @GetMapping("/facture-globales/regle/countByRegionID")
    public Long countAllFactureGlobaleRegleByRegionId(

        @RequestParam(value = "regionId") Long regionId) {

        Long page = factureGlobaleService.countAllFactureGlobaleEnTraitementByRegionId(
            regionId);
        return page;

    }

    @GetMapping("/facture-globales/envoye/niveauCentral")
    public ResponseEntity<List<FactureGlobaleDTO>> getAllFactureGlobaleNiveauCentral(
        Pageable pageable,
        @RequestParam(value = "structureId") Long structureId) {


        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add(AUTHORIZATION_HEADER, bearerToken);

        HttpEntity<MutuelleDTO> requestEntityMutuelle = new HttpEntity<>(headers);
        HttpEntity<PrestataireDTO> requestEntityPrestataire = new HttpEntity<>(headers);
        HttpEntity<TypeBeneficiaireDTO> requestEntityTypeBeneficiaire = new HttpEntity<>(headers);

        MutuelleDTO assureur = new MutuelleDTO();
        ResponseEntity<MutuelleDTO> responseEntityAssureur = restTemplate.exchange(
            applicationProperties.getRestUrlAdmin() + "/api/mutuelles/structure/"
                + structureId,
            HttpMethod.GET, requestEntityMutuelle, MutuelleDTO.class);
        assureur = responseEntityAssureur.getBody();
        if (assureur == null) {
            throw new BadRequestAlertException("ASSUREUR_INTROUVABLE", ENTITY_NAME, "1");
        }



        Page<FactureGlobaleDTO> page = factureGlobaleService.getAllFactureGlobaleEnvoyesNC(pageable
            );


        try {

            for (FactureGlobaleDTO factureGlobaleDTO : page.getContent()) {
                try {

                    factureGlobaleDTO.setAssureur(assureur);

                    PrestataireDTO prestataire = new PrestataireDTO();
                    log.debug("URL ############ : {} \n",
                        applicationProperties.getRestUrlAdmin() + "/api/prestataires/"
                            + factureGlobaleDTO.getPrestataireId());
                    ResponseEntity<PrestataireDTO> responseEntityPrestataire = restTemplate
                        .exchange(
                            applicationProperties.getRestUrlAdmin()
                                + "/api/prestataires/"
                                + factureGlobaleDTO
                                .getPrestataireId(),
                            HttpMethod.GET, requestEntityPrestataire,
                            PrestataireDTO.class);
                    prestataire = responseEntityPrestataire.getBody();

                    log.debug("REST  prestataire ID: {} {} \n",
                        factureGlobaleDTO.getPrestataireId(), prestataire);

                    factureGlobaleDTO.setPrestataire(prestataire);

                    if (factureGlobaleDTO.getTypeBeneficiaireId() != null) {
                        TypeBeneficiaireDTO typeBeneficiaire = new TypeBeneficiaireDTO();
                        ResponseEntity<TypeBeneficiaireDTO> responseEntityTypeBeneficiaire = restTemplate
                            .exchange(
                                applicationProperties
                                    .getRestUrlGestUdam()
                                    + "/api/type-beneficiaires/"
                                    + factureGlobaleDTO
                                    .getTypeBeneficiaireId(),
                                HttpMethod.GET,
                                requestEntityTypeBeneficiaire,
                                TypeBeneficiaireDTO.class);
                        typeBeneficiaire = responseEntityTypeBeneficiaire.getBody();
                        factureGlobaleDTO.setTypeBeneficiaire(typeBeneficiaire);

                    }

                } catch (Exception e) {
                    // TODO: handle exception
                }

            }
        } catch (Exception e) {
            // TODO: handle exception
        }



        headers = PaginationUtil.generatePaginationHttpHeaders(page, "/api/facture-globales/byRegionID");
        return ResponseEntity.ok().headers(headers).body(page.getContent());

    }


    @GetMapping("/facture-globales/montantTotalFacture/byRegionID")
    public ResponseEntity<List<FactureGlobaleDTO>> getMontantTotalFactureGlobaleByRegionId(
        Pageable pageable,
        @RequestParam(value = "regionId") Long regionId,
        @RequestParam(value = "structureId") Long structureId) {






        Page<FactureGlobaleDTO> page = factureGlobaleService.getAllFactureGlobaleByRegionId(pageable,
            regionId);






       HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(page, "/api/facture-globales/byRegionID");
        return ResponseEntity.ok().headers(headers).body(page.getContent());

    }
        ///////////////////////////////////// fin fact globale envotye ///////////////

        /**
         * GET /facture-globales/search-facture-global : get the entity factureGlobale.
         *
         * @param structureId,prestataireId,typeStructureId, dateDebut, dateFin,
         *                                                   montantInferieur,
         *                                                   montantSuperieur of the
         *                                                   factureGlobaleDTO to
         *                                                   retrieve
         * @return the ResponseEntity with status 200 (OK) and with body the
         *         factureGlobaleDTO, or with status 404 (Not Found)
         */
        @GetMapping("/facture-globales/filter")
        public ResponseEntity<List<FactureGlobaleDTO>> filterFactureGlobales(
                        Pageable pageable,
                        @RequestParam(value = "structureId") Long structureId,
                        @RequestParam(value = "prestataireId") Long prestataireId,
                        @RequestParam(value = "regionId") Long regionId,
                        @RequestParam(value = "typeStructureId") Long typeStructureId,
                        @RequestParam(value = "dateDebut") String dateDebut,
                        @RequestParam(value = "dateFin") String dateFin,
                        @RequestParam(value = "montantInferieur") Double montantInferieur,
                        @RequestParam(value = "montantSuperieur") Double montantSuperieur,
                        @RequestParam(value = "etat") EtatFactureGlobale etat,
                        @RequestParam(value = "numeroFactureGlobale") String numeroFactureGlobale

        ) {

                // RECUPERER LES STRUCTURES CORRESPONDANTES
                RestTemplate restTemplate = new RestTemplate();
                HttpHeaders headers = new HttpHeaders();
                String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
                headers.setContentType(MediaType.APPLICATION_JSON);
                headers.add(AUTHORIZATION_HEADER, bearerToken);

                HttpEntity<MutuelleDTO> requestEntityMutuelle = new HttpEntity<>(headers);
                HttpEntity<PrestataireDTO> requestEntityPrestataire = new HttpEntity<>(headers);
                HttpEntity<TypeBeneficiaireDTO> requestEntityTypeBeneficiaire = new HttpEntity<>(headers);

                MutuelleDTO assureur = new MutuelleDTO();
                ResponseEntity<MutuelleDTO> responseEntityAssureur = restTemplate.exchange(
                                applicationProperties.getRestUrlAdmin() + "/api/mutuelles/structure/"
                                                + structureId,
                                HttpMethod.GET, requestEntityMutuelle, MutuelleDTO.class);
                assureur = responseEntityAssureur.getBody();

                dateDebut = dateDebut.trim();
                dateFin = dateFin.trim();
                numeroFactureGlobale = numeroFactureGlobale.trim();

                // log.debug("REST request to get FactureGlobale dateDebut: {}", dateDebut);
                // log.debug("REST request to get FactureGlobale dateFin: {}", dateFin);

                LocalDate dateDebutFG = formatLocalDate(dateDebut, "yyyy-MM-dd");
                LocalDate dateFinFG = formatLocalDate(dateFin, "yyyy-MM-dd");

                // log.debug("REST request to get FactureGlobale dateDebutFG: {}", dateDebutFG);
                // log.debug("REST request to get FactureGlobale dateFinFG: {}", dateFinFG);

                Page<FactureGlobaleDTO> page = factureGlobaleService.findByPagingCriteria(pageable, regionId,
                                typeStructureId,
                                assureur.getId(), prestataireId, dateDebutFG, dateFinFG, montantInferieur,
                                montantSuperieur, etat,
                                numeroFactureGlobale);

                try {

                        for (FactureGlobaleDTO factureGlobaleDTO : page.getContent()) {

                                factureGlobaleDTO.setAssureur(assureur);

                                PrestataireDTO prestataire = new PrestataireDTO();
                                // log.debug("URL ############ : {} \n", applicationProperties.getRestUrlAdmin()
                                // + "/api/prestataires/"+ factureGlobaleDTO.getPrestataireId());
                                ResponseEntity<PrestataireDTO> responseEntityPrestataire = restTemplate.exchange(
                                                applicationProperties.getRestUrlAdmin() + "/api/prestataires/"
                                                                + factureGlobaleDTO.getPrestataireId(),
                                                HttpMethod.GET, requestEntityPrestataire, PrestataireDTO.class);
                                prestataire = responseEntityPrestataire.getBody();

                                // log.debug("REST prestataire ID: {} {} \n",
                                // factureGlobaleDTO.getPrestataireId(), prestataire);

                                factureGlobaleDTO.setPrestataire(prestataire);

                                if (factureGlobaleDTO.getTypeBeneficiaireId() != null) {
                                        TypeBeneficiaireDTO typeBeneficiaire = new TypeBeneficiaireDTO();
                                        ResponseEntity<TypeBeneficiaireDTO> responseEntityTypeBeneficiaire = restTemplate
                                                        .exchange(
                                                                        applicationProperties.getRestUrlGestUdam()
                                                                                        + "/api/type-beneficiaires/"
                                                                                        + factureGlobaleDTO
                                                                                                        .getTypeBeneficiaireId(),
                                                                        HttpMethod.GET, requestEntityTypeBeneficiaire,
                                                                        TypeBeneficiaireDTO.class);
                                        typeBeneficiaire = responseEntityTypeBeneficiaire.getBody();
                                        factureGlobaleDTO.setTypeBeneficiaire(typeBeneficiaire);

                                }

                        }
                } catch (Exception e) {
                        // TODO: handle exception
                }

                // page = new PageImpl<FactureGlobaleDTO>(listFactureGlobales, pageable,
                // listFactureGlobales.size());

                headers = PaginationUtil.generatePaginationHttpHeaders(page, "/api/facture-globales/filter");
                return ResponseEntity.ok().headers(headers).body(page.getContent());

        }

 @GetMapping("/facture-globales/factures-globale-udam-mcd/filtre")
public InfosDashboardDto getFactureGlobaleByDistrictUdamFiltre(String codeDistrict, String mois,
        int trancheAgeDebut, int trancheAgeFin, String assureurId,
        String typeBeneficiaireId) {
    mois = mois.trim();
    assureurId = assureurId.trim();
    typeBeneficiaireId = typeBeneficiaireId.trim();

    LocalDate dateMois = null;
    Instant dateDebutMoisInstant = null;
    Instant dateFinMoisInstant = null;
    ZoneId zoneId = ZoneId.systemDefault();

    if (!mois.isEmpty()) {
        dateMois = LocalDate.parse(mois);
        dateDebutMoisInstant = dateMois.withDayOfMonth(1).atStartOfDay(zoneId).toInstant();
        dateFinMoisInstant = dateMois.withDayOfMonth(dateMois.lengthOfMonth()).atStartOfDay(zoneId).toInstant();
    }

    log.debug("====== dateDebutMoisInstant ============= : {}", dateDebutMoisInstant);
    log.debug("====== dateFinMoisInstant   ============= : {}", dateFinMoisInstant);

    Long assureurIdRecherche = assureurId.isEmpty() ? null : Long.parseLong(assureurId);
    Long typeBeneficiaireIdRecherche = typeBeneficiaireId.isEmpty() ? null : Long.parseLong(typeBeneficiaireId);

    Long nbreJour = factureGlobaleService.findNbreJour(codeDistrict, dateDebutMoisInstant, dateFinMoisInstant,
            assureurIdRecherche, typeBeneficiaireIdRecherche);
    log.debug("====== nbreJour ============= : {}", nbreJour);

    List<FactureGlobale> infosFactureGlobaleFiltreDtos = factureGlobaleService
            .findAllFacturesByCodeDistricFiltre(codeDistrict, dateDebutMoisInstant, dateFinMoisInstant, assureurIdRecherche,
                    typeBeneficiaireIdRecherche);

    InfosDashboardDto infosDashboardDto = new InfosDashboardDto();

    if (!infosFactureGlobaleFiltreDtos.isEmpty()&& nbreJour!=0) {
        log.debug("====== infosFactureGlobaleFiltreDtos.size() ============= : {}", infosFactureGlobaleFiltreDtos.size());

        long nbreFactureEnvoyee = 0;
        long nbreFactureEnTraitement = 0;
        long nbreFactureReglee = 0;
        long nbrePatient = 0;
        double montantTotal = 0;

        for (FactureGlobale facture : infosFactureGlobaleFiltreDtos) {
            montantTotal += facture.getMontant();
            nbrePatient += facture.getNbrPatient();

            switch (facture.getEtat()) {
                case ENVOYEAUSR:
                nbreFactureEnvoyee++;
                    break;
                case ENVOYEAUMCD:
                    nbreFactureEnvoyee++;
                    break;
                case ACCEPTE:
                case RECEPTIONNE:
                    nbreFactureEnTraitement++;
                    break;
                case TRAITE:
                case REJETE:
                case REGLE:
                    nbreFactureReglee++;
                    break;
                default:
                    break;
            }
        }
      

        long nbreFacture = infosFactureGlobaleFiltreDtos.size();
        double montantMoyen = montantTotal / nbreFacture;
        long nbreMoyenPatient = nbrePatient / nbreJour;
        long moyenneFactureParPatient = nbreFacture / infosFactureGlobaleFiltreDtos.size();

        infosDashboardDto.setMontantTotal(montantTotal);
        infosDashboardDto.setMontantMoyen(montantMoyen);
        infosDashboardDto.setNbreFactureEnvoyee(nbreFactureEnvoyee);
        infosDashboardDto.setNbreFactureEnTraitement(nbreFactureEnTraitement);
        infosDashboardDto.setNbreFactureReglee(nbreFactureReglee);
        infosDashboardDto.setNbrePatient(nbrePatient);
        infosDashboardDto.setNbreMoyenPatient(nbreMoyenPatient);
        infosDashboardDto.setNbreFacture(nbreFacture);
        infosDashboardDto.setMoyenneFactureParPatient(moyenneFactureParPatient);

    }  else{
        long nbreFactureEnvoyee = 0;
        long nbreFactureEnTraitement = 0;
        long nbreFactureReglee = 0;
        long nbreFacture = 0;
        long moyenneFactureParPatient = 0;
        long nbrePatient = 0;
        long nbreMoyenPatient = 0;
    
        double montantTotal = 0;
        double montantMoyen = 0;
        nbreFacture = 0;
        montantMoyen = 0;
        //nbrePatient = Long.valueOf(infosPersonnePhysiques.length);
        nbrePatient = 0;
        nbreMoyenPatient = 0;
        moyenneFactureParPatient =0;
        infosDashboardDto.setMontantTotal(montantTotal);
        infosDashboardDto.setMontantMoyen(montantMoyen);
        infosDashboardDto.setNbreFactureEnvoyee(nbreFactureEnvoyee);
        infosDashboardDto.setNbreFactureEnTraitement(nbreFactureEnTraitement);
        infosDashboardDto.setNbreFactureReglee(nbreFactureReglee);

        infosDashboardDto.setNbrePatient(nbrePatient);
        infosDashboardDto.setNbreMoyenPatient(nbreMoyenPatient);

        infosDashboardDto.setNbreFacture(nbreFacture);
        infosDashboardDto.setMoyenneFactureParPatient(moyenneFactureParPatient);

    }

    return infosDashboardDto;
}



    
    @GetMapping("/facture-globales/factures-globale-udam-sr/filtre")
public InfosDashboardDto getFactureGlobaleByRegionFiltre(
        @RequestParam("idRegion") Long idRegion,
        @RequestParam(value = "mois", defaultValue = "") String mois,
        @RequestParam(value = "trancheAgeDebut", defaultValue = "0") int trancheAgeDebut,
        @RequestParam(value = "trancheAgeFin", defaultValue = "0") int trancheAgeFin,
        @RequestParam(value = "departementId",defaultValue = "", required = false) String departementId,
        @RequestParam(value = "typeBeneficiaireId",defaultValue = "", required = false) String typeBeneficiaireId,
        @RequestParam(value = "fromDate", defaultValue = "") String fromDate,
        @RequestParam(value = "toDate", defaultValue = "") String toDate,
        @RequestParam(value = "codeDistrict", defaultValue = "") String codeDistrict) {

    log.debug("====== departementId ============= : {},{}", departementId, typeBeneficiaireId);
    mois = mois.trim();
    codeDistrict = codeDistrict.trim();
    departementId = departementId != null ? departementId.trim() : "";
    typeBeneficiaireId = typeBeneficiaireId != null ? typeBeneficiaireId.trim() : "";
    
    LocalDate dateMois = null;
    LocalDate dateDebut = null;
    LocalDate dateFin = null;
    Instant dateDebutMoisInstant = null;
    Instant dateFinMoisInstant = null;
    Instant dateDebutInstant = null;
    Instant dateFinInstant = null;
    ZoneId zoneId = ZoneId.systemDefault();
    
    if (!mois.isEmpty()) {
        dateMois = LocalDate.parse(mois);
        dateDebutMoisInstant = dateMois.withDayOfMonth(1).atStartOfDay(zoneId).toInstant();
        dateFinMoisInstant = dateMois.withDayOfMonth(dateMois.lengthOfMonth()).atStartOfDay(zoneId).toInstant();
    }
    
    if (!fromDate.isEmpty()) {
        dateDebut = LocalDate.parse(fromDate);
        dateDebutInstant = dateDebut.atStartOfDay(zoneId).toInstant();
    }
    
    if (!toDate.isEmpty()) {
        dateFin = LocalDate.parse(toDate);
        dateFinInstant = dateFin.atStartOfDay(zoneId).toInstant();
    }
    
    log.debug("====== dateDebutMoisInstant ============= : {}", dateDebutMoisInstant);
    log.debug("====== dateFinMoisInstant   ============= : {}", dateFinMoisInstant);

    Long departementIdRecherche = null;
    Long typeBeneficiaireIdRecherche = null;
    String codeDistrictCherch="";
    
    if (!departementId.isEmpty()) {
        try {
            departementIdRecherche = Long.parseLong(departementId);
        } catch (NumberFormatException e) {
            log.error("Invalid departementId format: {}", departementId);
        }
    }

    log.debug("====== codeDistrict ============= : {},{}", codeDistrict,codeDistrict.length());
   
    if (codeDistrict.length()!=0) {
        try { 
            codeDistrictCherch = codeDistrict;
            log.debug("====== codeDistrict ============= : {}", codeDistrictCherch);
   
        } catch (NumberFormatException e) {
            log.error("Invalid departementId format: {}", departementId);
        }
    }
    
    
    if (!typeBeneficiaireId.isEmpty()) {
        try {
            typeBeneficiaireIdRecherche = Long.parseLong(typeBeneficiaireId);
        } catch (NumberFormatException e) {
            log.error("Invalid typeBeneficiaireId format: {}", typeBeneficiaireId);
        }
    }
    
    LocalDate aujourdhui = LocalDate.now();
    int anneeEncours = aujourdhui.getYear();
    log.debug("====== idRegion============= : {},{},{},{}", idRegion, anneeEncours, departementIdRecherche, typeBeneficiaireIdRecherche);

    Long nbreJour = factureGlobaleService.findNbreJourByRegion(
            idRegion, anneeEncours, departementIdRecherche, typeBeneficiaireIdRecherche,
            dateDebutInstant, dateFinInstant, dateDebutMoisInstant, dateFinMoisInstant, codeDistrictCherch);
    log.debug("====== nbreJourSR============= : {}", nbreJour);

   // InfosDashboardDto infosDashboardDto = new InfosDashboardDto();
    List<FactureGlobale> infosFactureGlobaleFiltreDtos = factureGlobaleService
            .findAllFacturesByRegionFiltre(idRegion, anneeEncours, departementIdRecherche,
                    typeBeneficiaireIdRecherche,dateDebutInstant,dateFinInstant,dateDebutMoisInstant,dateFinMoisInstant,codeDistrict);
                    InfosDashboardDto infosDashboardDto = new InfosDashboardDto();
    if( infosFactureGlobaleFiltreDtos.size()!=0 && nbreJour!=0){
        log.debug("====== infosFactureGlobaleFiltreDtos.size() 111  ============= : {}",
        infosFactureGlobaleFiltreDtos.size());

       // log.debug("====== infosFactureGlobaleFiltreDtos222  ============= : {}",infosFactureGlobaleFiltreDtos);

long nbreFactureEnvoyee = 0;
long nbreFactureEnTraitement = 0;
long nbreFactureReglee = 0;
long nbreFacture = 0;
long moyenneFactureParPatient = 0;
long nbrePatient = 0;
long nbreMoyenPatient = 0;

double montantTotal = 0;
double montantMoyen = 0;
/*for(int i=0;i<infosFactureGlobaleFiltreDtos.size();i++){
montantTotal=montantTotal+infosFactureGlobaleFiltreDtos.get(i).getMontant();
nbrePatient=nbrePatient+infosFactureGlobaleFiltreDtos.get(i).getNbrPatient();
if (infosFactureGlobaleFiltreDtos.get(i).getEtat() == EtatFactureGlobale.ENVOYEAUSR|| infosFactureGlobaleFiltreDtos.get(i).getEtat() == EtatFactureGlobale.ENVOYEAUMCD) {
    nbreFactureEnvoyee++;
}
if (infosFactureGlobaleFiltreDtos.get(i).getEtat() == EtatFactureGlobale.ACCEPTE
        || infosFactureGlobaleFiltreDtos.get(i)
                .getEtat() == EtatFactureGlobale.RECEPTIONNE) {
    nbreFactureEnTraitement++;
}

if (infosFactureGlobaleFiltreDtos.get(i).getEtat() == EtatFactureGlobale.TRAITE
        || infosFactureGlobaleFiltreDtos.get(i).getEtat() == EtatFactureGlobale.REJETE
        || infosFactureGlobaleFiltreDtos.get(i).getEtat() == EtatFactureGlobale.REGLE) {
    nbreFactureReglee++;
}
log.debug("result with i:{},{},{}", i,infosFactureGlobaleFiltreDtos.get(i).getNbrPatient(),nbrePatient);
}
   
*/

for (FactureGlobale facture : infosFactureGlobaleFiltreDtos) {
    try {
        montantTotal += facture.getMontant();
        log.debug("====== montantTotal ============= : {}", montantTotal);

        nbrePatient += facture.getNbrPatient();
        log.debug("====== nbrePatient ============= : {}", nbrePatient);

            switch (facture.getEtat()) {
                case ENVOYEAUSR:
                nbreFactureEnvoyee++;
                    break;
                case ENVOYEAUMCD:
                    nbreFactureEnvoyee++;
                    break;
                case ACCEPTE:
                case RECEPTIONNE:
                    nbreFactureEnTraitement++;
                    break;
                case TRAITE:
                case REJETE:
                case REGLE:
                    nbreFactureReglee++;
                    break;
                default:
                    break;
            }
          


    } catch (Exception e) {
        log.error("Une exception s'est produite lors du traitement de la facture : {}", facture, e);
        throw e; // ou continuez à capturer l'exception et continuez si approprié.
    }
}

    nbreFacture = Long.valueOf(infosFactureGlobaleFiltreDtos.size());
    montantMoyen = Math.round(montantTotal / nbreFacture);
    //nbrePatient = Long.valueOf(infosPersonnePhysiques.length);
   
    nbreMoyenPatient = nbrePatient / nbreJour;
    moyenneFactureParPatient = nbreFacture / infosFactureGlobaleFiltreDtos.size();
    infosDashboardDto.setMontantTotal(montantTotal);
    infosDashboardDto.setMontantMoyen(montantMoyen);
    infosDashboardDto.setNbreFactureEnvoyee(nbreFactureEnvoyee);
    infosDashboardDto.setNbreFactureEnTraitement(nbreFactureEnTraitement);
    infosDashboardDto.setNbreFactureReglee(nbreFactureReglee);

    infosDashboardDto.setNbrePatient(nbrePatient);
    infosDashboardDto.setNbreMoyenPatient(nbreMoyenPatient);

    infosDashboardDto.setNbreFacture(nbreFacture);
    infosDashboardDto.setMoyenneFactureParPatient(moyenneFactureParPatient);
    }
    else{
        long nbreFactureEnvoyee = 0;
        long nbreFactureEnTraitement = 0;
        long nbreFactureReglee = 0;
        long nbreFacture = 0;
        long moyenneFactureParPatient = 0;
        long nbrePatient = 0;
        long nbreMoyenPatient = 0;
    
        double montantTotal = 0;
        double montantMoyen = 0;
        nbreFacture = 0;
        montantMoyen = 0;
        //nbrePatient = Long.valueOf(infosPersonnePhysiques.length);
        nbrePatient = 0;
        nbreMoyenPatient = 0;
        moyenneFactureParPatient =0;
        infosDashboardDto.setMontantTotal(montantTotal);
        infosDashboardDto.setMontantMoyen(montantMoyen);
        infosDashboardDto.setNbreFactureEnvoyee(nbreFactureEnvoyee);
        infosDashboardDto.setNbreFactureEnTraitement(nbreFactureEnTraitement);
        infosDashboardDto.setNbreFactureReglee(nbreFactureReglee);

        infosDashboardDto.setNbrePatient(nbrePatient);
        infosDashboardDto.setNbreMoyenPatient(nbreMoyenPatient);

        infosDashboardDto.setNbreFacture(nbreFacture);
        infosDashboardDto.setMoyenneFactureParPatient(moyenneFactureParPatient);

    }


    return infosDashboardDto;
}

@GetMapping("/facture-globales/factures-globale-udam-central/filtre")
public InfosDashboardDto getFactureGlobaleByCentralFiltre(
        @RequestParam(value = "mois", defaultValue = "") String mois,
      //  @RequestParam(value = "trancheAgeDebut", defaultValue = "0") int trancheAgeDebut,
      //  @RequestParam(value = "trancheAgeFin", defaultValue = "0") int trancheAgeFin,
        @RequestParam(value = "idRegion",defaultValue = "", required = false) String idRegion,
        @RequestParam(value = "departementId",defaultValue = "", required = false) String departementId,
        @RequestParam(value = "typeBeneficiaireId",defaultValue = "", required = false) String typeBeneficiaireId,
        @RequestParam(value = "fromDate", defaultValue = "") String fromDate,
        @RequestParam(value = "toDate", defaultValue = "") String toDate,
        @RequestParam(value = "codeDistrict", defaultValue = "") String codeDistrict) {

    log.debug("====== departementId ============= : {},{}", departementId, typeBeneficiaireId);
    mois = mois.trim();
    codeDistrict = codeDistrict.trim();
    departementId = departementId != null ? departementId.trim() : "";
    typeBeneficiaireId = typeBeneficiaireId != null ? typeBeneficiaireId.trim() : "";
    
    LocalDate dateMois = null;
    LocalDate dateDebut = null;
    LocalDate dateFin = null;
    Instant dateDebutMoisInstant = null;
    Instant dateFinMoisInstant = null;
    Instant dateDebutInstant = null;
    Instant dateFinInstant = null;
    ZoneId zoneId = ZoneId.systemDefault();
    
    if (!mois.isEmpty()) {
        dateMois = LocalDate.parse(mois);
        dateDebutMoisInstant = dateMois.withDayOfMonth(1).atStartOfDay(zoneId).toInstant();
        dateFinMoisInstant = dateMois.withDayOfMonth(dateMois.lengthOfMonth()).atStartOfDay(zoneId).toInstant();
    }
    
    if (!fromDate.isEmpty()) {
        dateDebut = LocalDate.parse(fromDate);
        dateDebutInstant = dateDebut.atStartOfDay(zoneId).toInstant();
    }
    
    if (!toDate.isEmpty()) {
        dateFin = LocalDate.parse(toDate);
        dateFinInstant = dateFin.atStartOfDay(zoneId).toInstant();
    }
    
    log.debug("====== dateDebutMoisInstant ============= : {}", dateDebutMoisInstant);
    log.debug("====== dateFinMoisInstant   ============= : {}", dateFinMoisInstant);

    Long departementIdRecherche = null;
    Long regionIdRecherche=null;
    Long typeBeneficiaireIdRecherche = null;
    String codeDistrictCherch="";
    
    if (!departementId.isEmpty()) {
        try {
            departementIdRecherche = Long.parseLong(departementId);
        } catch (NumberFormatException e) {
            log.error("Invalid departementId format: {}", departementId);
        }
    }

    if (!idRegion.isEmpty()) {
        try {
            regionIdRecherche = Long.parseLong(idRegion);
        } catch (NumberFormatException e) {
            log.error("Invalid regionId format: {}", idRegion);
        }
    }

    

    log.debug("====== codeDistrict ============= : {},{}", codeDistrict,codeDistrict.length());
   
    if (codeDistrict.length()!=0) {
        try { 
            codeDistrictCherch = codeDistrict;
            log.debug("====== codeDistrict ============= : {}", codeDistrictCherch);
   
        } catch (NumberFormatException e) {
            log.error("Invalid codeDistrict format: {}", codeDistrict);
        }
    }
    
    
    if (!typeBeneficiaireId.isEmpty()) {
        try {
            typeBeneficiaireIdRecherche = Long.parseLong(typeBeneficiaireId);
        } catch (NumberFormatException e) {
            log.error("Invalid typeBeneficiaireId format: {}", typeBeneficiaireId);
        }
    }
    
    LocalDate aujourdhui = LocalDate.now();
    int anneeEncours = aujourdhui.getYear();
    log.debug("====== idRegion============= : {},{},{},{}", idRegion, anneeEncours, departementIdRecherche, typeBeneficiaireIdRecherche);

    Long nbreJour = factureGlobaleService.findNbreJourByCentral(
             anneeEncours, regionIdRecherche, departementIdRecherche, typeBeneficiaireIdRecherche,
            dateDebutInstant, dateFinInstant, dateDebutMoisInstant, dateFinMoisInstant, codeDistrictCherch);
    log.debug("====== nbreJourSR============= : {}", nbreJour);

   // InfosDashboardDto infosDashboardDto = new InfosDashboardDto();
    List<FactureGlobale> infosFactureGlobaleFiltreDtos = factureGlobaleService
            .findAllFacturesByCentralFiltre(anneeEncours,regionIdRecherche, departementIdRecherche,
                    typeBeneficiaireIdRecherche,dateDebutInstant,dateFinInstant,dateDebutMoisInstant,dateFinMoisInstant,codeDistrict);
                    InfosDashboardDto infosDashboardDto = new InfosDashboardDto();
    if( infosFactureGlobaleFiltreDtos.size()!=0 && nbreJour!=0){
        log.debug("====== infosFactureGlobaleFiltreDtos.size() 111  ============= : {}",
        infosFactureGlobaleFiltreDtos.size());

        log.debug("====== infosFactureGlobaleFiltreDtos222  ============= : {}",
        infosFactureGlobaleFiltreDtos);

long nbreFactureEnvoyee = 0;
long nbreFactureEnTraitement = 0;
long nbreFactureReglee = 0;
long nbreFacture = 0;
long moyenneFactureParPatient = 0;
long nbrePatient = 0;
long nbreMoyenPatient = 0;

double montantTotal = 0;
double montantMoyen = 0;
for(int i=0;i<infosFactureGlobaleFiltreDtos.size();i++){
montantTotal=montantTotal+infosFactureGlobaleFiltreDtos.get(i).getMontant();
nbrePatient=nbrePatient+infosFactureGlobaleFiltreDtos.get(i).getNbrPatient();
if (infosFactureGlobaleFiltreDtos.get(i).getEtat() == EtatFactureGlobale.ENVOYEAUSR|| infosFactureGlobaleFiltreDtos.get(i).getEtat() == EtatFactureGlobale.ENVOYEAUMCD) {
    nbreFactureEnvoyee++;
}
if (infosFactureGlobaleFiltreDtos.get(i).getEtat() == EtatFactureGlobale.ACCEPTE
        || infosFactureGlobaleFiltreDtos.get(i)
                .getEtat() == EtatFactureGlobale.RECEPTIONNE) {
    nbreFactureEnTraitement++;
}

if (infosFactureGlobaleFiltreDtos.get(i).getEtat() == EtatFactureGlobale.TRAITE
        || infosFactureGlobaleFiltreDtos.get(i).getEtat() == EtatFactureGlobale.REJETE
        || infosFactureGlobaleFiltreDtos.get(i).getEtat() == EtatFactureGlobale.REGLE) {
    nbreFactureReglee++;
}
log.debug("result with i:{},{},{}", i,infosFactureGlobaleFiltreDtos.get(i).getNbrPatient(),nbrePatient);
}
   

    nbreFacture = Long.valueOf(infosFactureGlobaleFiltreDtos.size());
    montantMoyen = Math.round(montantTotal / nbreFacture);
    //nbrePatient = Long.valueOf(infosPersonnePhysiques.length);
   
    nbreMoyenPatient = nbrePatient / nbreJour;
    moyenneFactureParPatient = nbreFacture / infosFactureGlobaleFiltreDtos.size();
    infosDashboardDto.setMontantTotal(montantTotal);
    infosDashboardDto.setMontantMoyen(montantMoyen);
    infosDashboardDto.setNbreFactureEnvoyee(nbreFactureEnvoyee);
    infosDashboardDto.setNbreFactureEnTraitement(nbreFactureEnTraitement);
    infosDashboardDto.setNbreFactureReglee(nbreFactureReglee);

    infosDashboardDto.setNbrePatient(nbrePatient);
    infosDashboardDto.setNbreMoyenPatient(nbreMoyenPatient);

    infosDashboardDto.setNbreFacture(nbreFacture);
    infosDashboardDto.setMoyenneFactureParPatient(moyenneFactureParPatient);
    }
    else{
        long nbreFactureEnvoyee = 0;
        long nbreFactureEnTraitement = 0;
        long nbreFactureReglee = 0;
        long nbreFacture = 0;
        long moyenneFactureParPatient = 0;
        long nbrePatient = 0;
        long nbreMoyenPatient = 0;
    
        double montantTotal = 0;
        double montantMoyen = 0;
        nbreFacture = 0;
        montantMoyen = 0;
        //nbrePatient = Long.valueOf(infosPersonnePhysiques.length);
        nbrePatient = 0;
        nbreMoyenPatient = 0;
        moyenneFactureParPatient =0;
        infosDashboardDto.setMontantTotal(montantTotal);
        infosDashboardDto.setMontantMoyen(montantMoyen);
        infosDashboardDto.setNbreFactureEnvoyee(nbreFactureEnvoyee);
        infosDashboardDto.setNbreFactureEnTraitement(nbreFactureEnTraitement);
        infosDashboardDto.setNbreFactureReglee(nbreFactureReglee);

        infosDashboardDto.setNbrePatient(nbrePatient);
        infosDashboardDto.setNbreMoyenPatient(nbreMoyenPatient);

        infosDashboardDto.setNbreFacture(nbreFacture);
        infosDashboardDto.setMoyenneFactureParPatient(moyenneFactureParPatient);

    }


    return infosDashboardDto;
}
  

   /*  @GetMapping("/facture-globales/factures-globale-udam-central/filtre")
    public InfosDashboardDto getFactureGlobaleByCentralFiltre(String mois,
            int trancheAgeDebut, int trancheAgeFin, String assureurId,
            String typeBeneficiaireId) {
        mois = mois.trim();
        assureurId = assureurId.trim();
        typeBeneficiaireId = typeBeneficiaireId.trim();
        LocalDate dateMois = null;
        Instant dateDebutMoisInstant = null;
        Instant dateFinMoisInstant = null;
        ZoneId zoneId = ZoneId.systemDefault();
        if (!mois.equals("")) {
            dateMois = LocalDate.parse(mois);
            dateDebutMoisInstant = dateMois.withDayOfMonth(1).atStartOfDay(zoneId).toInstant();
            dateFinMoisInstant = dateMois.withDayOfMonth(dateMois.lengthOfMonth()).atStartOfDay(zoneId).toInstant();
        }
        log.debug("====== dateDebutMoisInstant ============= : {}", dateDebutMoisInstant);
        log.debug("====== dateFinMoisInstant   ============= : {}", dateFinMoisInstant);
        Long assureurIdRecherche = null;
        Long typeBeneficiaireIdRecherche = null;
        if (!assureurId.equals("")) {
            assureurIdRecherche = Long.parseLong(assureurId);
        }
        if (!typeBeneficiaireId.equals("")) {
            typeBeneficiaireIdRecherche = Long.parseLong(typeBeneficiaireId);
        }

        LocalDate aujourdhui = LocalDate.now();
        int anneeEncours = aujourdhui.getYear();
        
        Long nbreJour = factureGlobaleService.findNbreJourByCentral(anneeEncours ,
        assureurIdRecherche, typeBeneficiaireIdRecherche);
        log.debug("====== nbreJour============= : {}",
        nbreJour);

        List<FactureGlobale> infosFactureGlobaleFiltreDtos = factureGlobaleService
                .findAllFacturesByCentralFiltre( anneeEncours, assureurIdRecherche,
                        typeBeneficiaireIdRecherche);
                        InfosDashboardDto infosDashboardDto = new InfosDashboardDto();
        if( infosFactureGlobaleFiltreDtos.size()!=0){
            log.debug("====== infosFactureGlobaleFiltreDtos.size() 111  ============= : {}",
            infosFactureGlobaleFiltreDtos.size());

            log.debug("====== infosFactureGlobaleFiltreDtos222  ============= : {}",
            infosFactureGlobaleFiltreDtos);
   
    long nbreFactureEnvoyee = 0;
    long nbreFactureEnTraitement = 0;
    long nbreFactureReglee = 0;
    long nbreFacture = 0;
    long moyenneFactureParPatient = 0;
    long nbrePatient = 0;
    long nbreMoyenPatient = 0;

    double montantTotal = 0;
    double montantMoyen = 0;
   for(int i=0;i<infosFactureGlobaleFiltreDtos.size();i++){
    montantTotal=montantTotal+infosFactureGlobaleFiltreDtos.get(i).getMontant();
    nbrePatient=nbrePatient+infosFactureGlobaleFiltreDtos.get(i).getNbrPatient();
    if (infosFactureGlobaleFiltreDtos.get(i).getEtat() == EtatFactureGlobale.ENVOYEAUSR|| infosFactureGlobaleFiltreDtos.get(i).getEtat() == EtatFactureGlobale.ENVOYEAUMCD) {
        nbreFactureEnvoyee++;
    }
    if (infosFactureGlobaleFiltreDtos.get(i).getEtat() == EtatFactureGlobale.ACCEPTE
            || infosFactureGlobaleFiltreDtos.get(i)
                    .getEtat() == EtatFactureGlobale.RECEPTIONNE) {
        nbreFactureEnTraitement++;
    }

    if (infosFactureGlobaleFiltreDtos.get(i).getEtat() == EtatFactureGlobale.TRAITE
            || infosFactureGlobaleFiltreDtos.get(i).getEtat() == EtatFactureGlobale.REJETE
            || infosFactureGlobaleFiltreDtos.get(i).getEtat() == EtatFactureGlobale.REGLE) {
        nbreFactureReglee++;
    }
    log.debug("result with i:{},{},{}", i,infosFactureGlobaleFiltreDtos.get(i).getNbrPatient(),nbrePatient);
   }
       

        nbreFacture = Long.valueOf(infosFactureGlobaleFiltreDtos.size());
        montantMoyen = Math.round(montantTotal / nbreFacture);
        //nbrePatient = Long.valueOf(infosPersonnePhysiques.length);
       
        nbreMoyenPatient = nbrePatient / nbreJour;
        moyenneFactureParPatient = nbreFacture / infosFactureGlobaleFiltreDtos.size();
        infosDashboardDto.setMontantTotal(montantTotal);
        infosDashboardDto.setMontantMoyen(montantMoyen);
        infosDashboardDto.setNbreFactureEnvoyee(nbreFactureEnvoyee);
        infosDashboardDto.setNbreFactureEnTraitement(nbreFactureEnTraitement);
        infosDashboardDto.setNbreFactureReglee(nbreFactureReglee);

        infosDashboardDto.setNbrePatient(nbrePatient);
        infosDashboardDto.setNbreMoyenPatient(nbreMoyenPatient);

        infosDashboardDto.setNbreFacture(nbreFacture);
        infosDashboardDto.setMoyenneFactureParPatient(moyenneFactureParPatient);
        }else{
            long nbreFactureEnvoyee = 0;
            long nbreFactureEnTraitement = 0;
            long nbreFactureReglee = 0;
            long nbreFacture = 0;
            long moyenneFactureParPatient = 0;
            long nbrePatient = 0;
            long nbreMoyenPatient = 0;
        
            double montantTotal = 0;
            double montantMoyen = 0;
            nbreFacture = 0;
            montantMoyen = 0;
            //nbrePatient = Long.valueOf(infosPersonnePhysiques.length);
            nbrePatient = 0;
            nbreMoyenPatient = 0;
            moyenneFactureParPatient =0;
            infosDashboardDto.setMontantTotal(montantTotal);
            infosDashboardDto.setMontantMoyen(montantMoyen);
            infosDashboardDto.setNbreFactureEnvoyee(nbreFactureEnvoyee);
            infosDashboardDto.setNbreFactureEnTraitement(nbreFactureEnTraitement);
            infosDashboardDto.setNbreFactureReglee(nbreFactureReglee);

            infosDashboardDto.setNbrePatient(nbrePatient);
            infosDashboardDto.setNbreMoyenPatient(nbreMoyenPatient);

            infosDashboardDto.setNbreFacture(nbreFacture);
            infosDashboardDto.setMoyenneFactureParPatient(moyenneFactureParPatient);

        }

      


        return infosDashboardDto;
    }
 */


        @GetMapping("/facture-globales/totalFactureGlobalAssureur")
        public Long getTotalFactureGlobalAssureur(@RequestParam(value = "assureurId") Long assureurId) {
                log.debug("Total Facture globale par assureur = {}", assureurId);
                return factureGlobaleService.findTotalFactureGlobalAssureur(assureurId);
        }

        @GetMapping("/facture-globales/assureur/montant-aregle")
        public double getTotalMontantFactureGlobalAssureurAregle(@RequestParam(value = "assureurId") Long assureurId) {
                log.debug("Total Facture globale par assureur = {}", assureurId);
                return factureGlobaleService.findMontantTotalFacturesAssureurAregle(assureurId);
        }

        ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

        // méthode get facture globale pour udam
        /**
         * GET /facture-globales/udam/:id : get the "id" factureGlobale.
         *
         * @param id the id of the factureGlobaleDTO to retrieve
         * @return the ResponseEntity with status 200 (OK) and with body the
         *         factureGlobaleDTO, or with status 404 (Not Found)
         */
        @GetMapping("/facture-globales/udam/{id}")
        public ResponseEntity<FactureGlobaleDTO> getFactureGlobaleUdam(@PathVariable Long id) {
                // log.debug("REST request to get FactureGlobale : {}", id);
                Optional<FactureGlobaleDTO> optFactureGlobale = factureGlobaleService.findOne(id);
                // log.debug("REST request to get optFactureGlobale : {}", optFactureGlobale);
                // RECUPERER LA STRUCTURE CORRESPONDANTE
                RestTemplate restTemplate = new RestTemplate();
                HttpHeaders headers = new HttpHeaders();
                String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
                headers.setContentType(MediaType.APPLICATION_JSON);
                headers.add(AUTHORIZATION_HEADER, bearerToken);
                HttpEntity<MutuelleDTO> requestEntityMutuelle = new HttpEntity<>(headers);
                HttpEntity<TypeBeneficiaireDTO> requestEntityTypeBeneficiaire = new HttpEntity<>(headers);
                HttpEntity<PrestataireDTO> requestEntityPrestataire = new HttpEntity<>(headers);

                // log.debug("REST request to optFactureGlobale.isPresent() : {}",
                // optFactureGlobale.isPresent());

                if (optFactureGlobale.isPresent()) {

                        MutuelleDTO assureur = new MutuelleDTO();
                        ResponseEntity<MutuelleDTO> responseEntityAssureur = restTemplate.exchange(
                                        applicationProperties.getRestUrlAdmin() + "/api/mutuelles/"
                                                        + optFactureGlobale.get().getAssureurId(),
                                        HttpMethod.GET, requestEntityMutuelle, MutuelleDTO.class);
                        assureur = responseEntityAssureur.getBody();
                        // log.debug("REST request toassureur : {}",assureur);
                        optFactureGlobale.get().setAssureur(assureur);
                        log.debug("REST request optFactureGlobale.get().getTypeBeneficiaireId() : {}",
                                        optFactureGlobale.get().getTypeBeneficiaireId());

                        if (optFactureGlobale.get().getTypeBeneficiaireId() != null) {
                                TypeBeneficiaireDTO typeBeneficiaire = new TypeBeneficiaireDTO();
                                ResponseEntity<TypeBeneficiaireDTO> responseEntityTypeBeneficiaire = restTemplate
                                                .exchange(
                                                                applicationProperties.getRestUrlGestUdam()
                                                                                + "/api/type-beneficiaires/"
                                                                                + optFactureGlobale.get()
                                                                                                .getTypeBeneficiaireId(),
                                                                HttpMethod.GET, requestEntityTypeBeneficiaire,
                                                                TypeBeneficiaireDTO.class);

                                typeBeneficiaire = responseEntityTypeBeneficiaire.getBody();
                                log.debug("REST request typeBeneficiaire : {}", typeBeneficiaire);
                                optFactureGlobale.get().setTypeBeneficiaire(typeBeneficiaire);

                        }

                        if (optFactureGlobale.get().getPrestataireId() != null) {
                                PrestataireDTO prestataireDTO = new PrestataireDTO();
                                ResponseEntity<PrestataireDTO> responseEntityPresataire = restTemplate.exchange(
                                                applicationProperties.getRestUrlAdmin() + "/api/prestataires/"
                                                                + optFactureGlobale.get().getPrestataireId(),
                                                HttpMethod.GET, requestEntityPrestataire, PrestataireDTO.class);
                                prestataireDTO = responseEntityPresataire.getBody();
                                optFactureGlobale.get().setPrestataire(prestataireDTO);
                        }
                }

                return ResponseUtil.wrapOrNotFound(optFactureGlobale);
        }

        // méthode search facture globale pour udam
        /**
         * GET /facture-globales/udam/search-facture-global : get the entity
         * factureGlobale.
         *
         * @param structureId,prestataireId,typeStructureId, dateDebut, dateFin,
         *                                                   montantInferieur,
         *                                                   montantSuperieur of the
         *                                                   factureGlobaleDTO to
         *                                                   retrieve
         * @return the ResponseEntity with status 200 (OK) and with body the
         *         factureGlobaleDTO, or with status 404 (Not Found)
         */
        /*
         * @GetMapping("/facture-globales/udam/filter")
         * public ResponseEntity<List<FactureGlobaleDTO>> filterUdamFactureGlobales(
         * Pageable pageable,
         *
         * @RequestParam(value = "structureId")
         * Long structureId,
         *
         * @RequestParam(value = "prestataireId") Long prestataireId ,
         *
         * @RequestParam(value = "regionId") Long regionId,
         *
         * @RequestParam(value = "typeStructureId") Long typeStructureId,
         *
         * @RequestParam(value = "dateDebut") String dateDebut,
         *
         * @RequestParam(value = "dateFin") String dateFin,
         *
         * @RequestParam(value = "montantInferieur") Double montantInferieur,
         *
         * @RequestParam(value = "montantSuperieur") Double montantSuperieur,
         *
         * @RequestParam(value = "etat") EtatFactureGlobale etat) {
         *
         * // RECUPERER LES STRUCTURES CORRESPONDANTES
         * RestTemplate restTemplate = new RestTemplate();
         * HttpHeaders headers = new HttpHeaders();
         * String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
         * headers.setContentType(MediaType.APPLICATION_JSON);
         * headers.add(AUTHORIZATION_HEADER, bearerToken);
         *
         * HttpEntity<MutuelleDTO> requestEntityMutuelle = new HttpEntity<>(headers);
         * HttpEntity<PrestataireDTO> requestEntityPrestataire = new
         * HttpEntity<>(headers);
         * HttpEntity<TypeBeneficiaireDTO> requestEntityTypeBeneficiaire = new
         * HttpEntity<>(headers);
         *
         * MutuelleDTO assureur = new MutuelleDTO();
         * ResponseEntity<MutuelleDTO> responseEntityAssureur = restTemplate.exchange(
         * applicationProperties.getRestUrlAdmin() + "/api/mutuelles/structure/"
         * + structureId,
         * HttpMethod.GET, requestEntityMutuelle, MutuelleDTO.class);
         * assureur = responseEntityAssureur.getBody();
         *
         * dateDebut = dateDebut.trim();
         * dateFin = dateFin.trim();
         *
         *
         * // log.debug("REST request to get FactureGlobale dateDebut: {}", dateDebut);
         * // log.debug("REST request to get FactureGlobale dateFin: {}", dateFin);
         *
         * LocalDate dateDebutFG = formatLocalDate(dateDebut,"yyyy-MM-dd");
         * LocalDate dateFinFG = formatLocalDate(dateFin,"yyyy-MM-dd");
         *
         * // log.debug("REST request to get FactureGlobale dateDebut: {}",
         * dateDebutFG);
         * // log.debug("REST request to get FactureGlobale dateFin: {}", dateFinFG);
         *
         * Page<FactureGlobaleDTO> page =
         * factureGlobaleService.findByPagingCriteria(pageable,regionId,typeStructureId,
         * assureur.getId(),
         * prestataireId,dateDebutFG,dateFinFG,montantInferieur,montantSuperieur,etat);
         *
         * try {
         *
         * for (FactureGlobaleDTO factureGlobaleDTO : page.getContent()) {
         *
         * factureGlobaleDTO.setAssureur(assureur);
         *
         * PrestataireDTO prestataire = new PrestataireDTO();
         * ResponseEntity<PrestataireDTO> responseEntityPrestataire =
         * restTemplate.exchange(
         * applicationProperties.getRestUrlAdmin() + "/api/prestataires/"
         * + factureGlobaleDTO.getPrestataireId(),
         * HttpMethod.GET, requestEntityPrestataire, PrestataireDTO.class);
         * prestataire = responseEntityPrestataire.getBody();
         *
         * log.debug("REST  prestataire ID: {} {} \n",
         * factureGlobaleDTO.getPrestataireId(), prestataire);
         *
         * factureGlobaleDTO.setPrestataire(prestataire);
         *
         * if(factureGlobaleDTO.getTypeBeneficiaireId()!=null)
         * {
         * TypeBeneficiaireDTO typeBeneficiaire=new TypeBeneficiaireDTO();
         * ResponseEntity<TypeBeneficiaireDTO> responseEntityTypeBeneficiaire =
         * restTemplate.exchange(applicationProperties.getRestUrlGestUdam() +
         * "/api/type-beneficiaires/"+factureGlobaleDTO.getTypeBeneficiaireId(),
         * HttpMethod.GET, requestEntityTypeBeneficiaire, TypeBeneficiaireDTO.class);
         * typeBeneficiaire = responseEntityTypeBeneficiaire.getBody();
         * factureGlobaleDTO.setTypeBeneficiaire(typeBeneficiaire);
         *
         * }
         *
         *
         *
         * }
         * } catch (Exception e) {
         * // TODO: handle exception
         * }
         *
         *
         *
         * //page = new PageImpl<FactureGlobaleDTO>(listFactureGlobales, pageable,
         * listFactureGlobales.size());
         *
         * headers = PaginationUtil.generatePaginationHttpHeaders(page,
         * "/api/facture-globales/assureur");
         * return ResponseEntity.ok().headers(headers).body(page.getContent());
         *
         * }
         */

        // méthode search facture globale pour udam avec vérification de la structure
        // (recommandation de issa)
        /**
         * GET /facture-globales/udam/search-facture-global : get the entity
         * factureGlobale.
         *
         * @param structureId,prestataireId,typeStructureId, dateDebut, dateFin,
         *                                                   montantInferieur,
         *                                                   montantSuperieur of the
         *                                                   factureGlobaleDTO to
         *                                                   retrieve
         * @return the ResponseEntity with status 200 (OK) and with body the
         *         factureGlobaleDTO, or with status 404 (Not Found)
         */
        @GetMapping("/facture-globales/udam/filter")
        public ResponseEntity<List<FactureGlobaleDTO>> filterUdamFactureGlobales(
                        Pageable pageable,
                        @RequestParam(value = "structureId") Long structureId,
                        @RequestParam(value = "prestataireId") Long prestataireId,
                        @RequestParam(value = "regionId") Long regionId,
                        @RequestParam(value = "typeStructureId") Long typeStructureId,
                        @RequestParam(value = "dateDebut") String dateDebut,
                        @RequestParam(value = "dateFin") String dateFin,
                        @RequestParam(value = "montantInferieur") Double montantInferieur,
                        @RequestParam(value = "montantSuperieur") Double montantSuperieur,
                        @RequestParam(value = "etat") EtatFactureGlobale etat) {

                // RECUPERER LES STRUCTURES CORRESPONDANTES
                RestTemplate restTemplate = new RestTemplate();
                HttpHeaders headers = new HttpHeaders();
                String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
                headers.setContentType(MediaType.APPLICATION_JSON);
                headers.add(AUTHORIZATION_HEADER, bearerToken);

                HttpEntity<MutuelleDTO> requestEntityMutuelle = new HttpEntity<>(headers);
                HttpEntity<PrestataireDTO> requestEntityPrestataire = new HttpEntity<>(headers);
                HttpEntity<TypeBeneficiaireDTO> requestEntityTypeBeneficiaire = new HttpEntity<>(headers);

                MutuelleDTO assureur = new MutuelleDTO();
                ResponseEntity<MutuelleDTO> responseEntityAssureur = restTemplate.exchange(
                                applicationProperties.getRestUrlAdmin() + "/api/mutuelles/structure/"
                                                + structureId,
                                HttpMethod.GET, requestEntityMutuelle, MutuelleDTO.class);
                assureur = responseEntityAssureur.getBody();
                if (assureur == null) {
                        throw new BadRequestAlertException("ASSUREUR_INTROUVABLE", ENTITY_NAME, "1");
                }
                dateDebut = dateDebut.trim();
                dateFin = dateFin.trim();

                // log.debug("REST request to get FactureGlobale dateDebut: {}", dateDebut);
                // log.debug("REST request to get FactureGlobale dateFin: {}", dateFin);

                LocalDate dateDebutFG = formatLocalDate(dateDebut, "yyyy-MM-dd");
                LocalDate dateFinFG = formatLocalDate(dateFin, "yyyy-MM-dd");

                // log.debug("REST request to get FactureGlobale dateDebut: {}", dateDebutFG);
                // log.debug("REST request to get FactureGlobale dateFin: {}", dateFinFG);

                Page<FactureGlobaleDTO> page = factureGlobaleService.findByPagingCriteria(pageable, regionId,
                                typeStructureId,
                                assureur.getId(), prestataireId, dateDebutFG, dateFinFG, montantInferieur,
                                montantSuperieur, etat, "");

                try {

                        for (FactureGlobaleDTO factureGlobaleDTO : page.getContent()) {
                                try {

                                        factureGlobaleDTO.setAssureur(assureur);

                                        PrestataireDTO prestataire = new PrestataireDTO();
                                        log.debug("URL ############ : {} \n",
                                                        applicationProperties.getRestUrlAdmin() + "/api/prestataires/"
                                                                        + factureGlobaleDTO.getPrestataireId());
                                        ResponseEntity<PrestataireDTO> responseEntityPrestataire = restTemplate
                                                        .exchange(
                                                                        applicationProperties.getRestUrlAdmin()
                                                                                        + "/api/prestataires/"
                                                                                        + factureGlobaleDTO
                                                                                                        .getPrestataireId(),
                                                                        HttpMethod.GET, requestEntityPrestataire,
                                                                        PrestataireDTO.class);
                                        prestataire = responseEntityPrestataire.getBody();

                                        log.debug("REST  prestataire ID: {} {} \n",
                                                        factureGlobaleDTO.getPrestataireId(), prestataire);

                                        factureGlobaleDTO.setPrestataire(prestataire);

                                        if (factureGlobaleDTO.getTypeBeneficiaireId() != null) {
                                                TypeBeneficiaireDTO typeBeneficiaire = new TypeBeneficiaireDTO();
                                                ResponseEntity<TypeBeneficiaireDTO> responseEntityTypeBeneficiaire = restTemplate
                                                                .exchange(
                                                                                applicationProperties
                                                                                                .getRestUrlGestUdam()
                                                                                                + "/api/type-beneficiaires/"
                                                                                                + factureGlobaleDTO
                                                                                                                .getTypeBeneficiaireId(),
                                                                                HttpMethod.GET,
                                                                                requestEntityTypeBeneficiaire,
                                                                                TypeBeneficiaireDTO.class);
                                                typeBeneficiaire = responseEntityTypeBeneficiaire.getBody();
                                                factureGlobaleDTO.setTypeBeneficiaire(typeBeneficiaire);

                                        }

                                } catch (Exception e) {
                                        // TODO: handle exception
                                }

                        }
                } catch (Exception e) {
                        // TODO: handle exception
                }

                // page = new PageImpl<FactureGlobaleDTO>(listFactureGlobales, pageable,
                // listFactureGlobales.size());

                headers = PaginationUtil.generatePaginationHttpHeaders(page, "/api/facture-globales/assureur");
                return ResponseEntity.ok().headers(headers).body(page.getContent());

        }

    @GetMapping("/facture-globales/udam/filter/SR")
    public ResponseEntity<List<FactureGlobaleDTO>> filterUdamFactureGlobalesSR(
        Pageable pageable,
        @RequestParam(value = "structureId") Long structureId,
        @RequestParam(value = "prestataireId") Long prestataireId,
        @RequestParam(value = "departementId") Long departementId,
        @RequestParam(value = "typeStructureId") Long typeStructureId,
        @RequestParam(value = "dateDebut") String dateDebut,
        @RequestParam(value = "dateFin") String dateFin,
        @RequestParam(value = "montantInferieur") Double montantInferieur,
        @RequestParam(value = "montantSuperieur") Double montantSuperieur,
        @RequestParam(value = "etat") EtatFactureGlobale etat) {

        // RECUPERER LES STRUCTURES CORRESPONDANTES
        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add(AUTHORIZATION_HEADER, bearerToken);

        HttpEntity<MutuelleDTO> requestEntityMutuelle = new HttpEntity<>(headers);
        HttpEntity<PrestataireDTO> requestEntityPrestataire = new HttpEntity<>(headers);
        HttpEntity<TypeBeneficiaireDTO> requestEntityTypeBeneficiaire = new HttpEntity<>(headers);

        MutuelleDTO assureur = new MutuelleDTO();
        ResponseEntity<MutuelleDTO> responseEntityAssureur = restTemplate.exchange(
            applicationProperties.getRestUrlAdmin() + "/api/mutuelles/structure/"
                + structureId,
            HttpMethod.GET, requestEntityMutuelle, MutuelleDTO.class);
        assureur = responseEntityAssureur.getBody();
        if (assureur == null) {
            throw new BadRequestAlertException("ASSUREUR_INTROUVABLE", ENTITY_NAME, "1");
        }
        dateDebut = dateDebut.trim();
        dateFin = dateFin.trim();

        // log.debug("REST request to get FactureGlobale dateDebut: {}", dateDebut);
        // log.debug("REST request to get FactureGlobale dateFin: {}", dateFin);

        LocalDate dateDebutFG = formatLocalDate(dateDebut, "yyyy-MM-dd");
        LocalDate dateFinFG = formatLocalDate(dateFin, "yyyy-MM-dd");

        // log.debug("REST request to get FactureGlobale dateDebut: {}", dateDebutFG);
        // log.debug("REST request to get FactureGlobale dateFin: {}", dateFinFG);

        Page<FactureGlobaleDTO> page = factureGlobaleService.findByPagingCriteriaSR(pageable, departementId,
            typeStructureId,
            assureur.getId(), prestataireId, dateDebutFG, dateFinFG, montantInferieur,
            montantSuperieur, etat, "");

        try {

            for (FactureGlobaleDTO factureGlobaleDTO : page.getContent()) {
                try {

                    factureGlobaleDTO.setAssureur(assureur);

                    PrestataireDTO prestataire = new PrestataireDTO();
                    log.debug("URL ############ : {} \n",
                        applicationProperties.getRestUrlAdmin() + "/api/prestataires/"
                            + factureGlobaleDTO.getPrestataireId());
                    ResponseEntity<PrestataireDTO> responseEntityPrestataire = restTemplate
                        .exchange(
                            applicationProperties.getRestUrlAdmin()
                                + "/api/prestataires/"
                                + factureGlobaleDTO
                                .getPrestataireId(),
                            HttpMethod.GET, requestEntityPrestataire,
                            PrestataireDTO.class);
                    prestataire = responseEntityPrestataire.getBody();

                    log.debug("REST  prestataire ID: {} {} \n",
                        factureGlobaleDTO.getPrestataireId(), prestataire);

                    factureGlobaleDTO.setPrestataire(prestataire);

                    if (factureGlobaleDTO.getTypeBeneficiaireId() != null) {
                        TypeBeneficiaireDTO typeBeneficiaire = new TypeBeneficiaireDTO();
                        ResponseEntity<TypeBeneficiaireDTO> responseEntityTypeBeneficiaire = restTemplate
                            .exchange(
                                applicationProperties
                                    .getRestUrlGestUdam()
                                    + "/api/type-beneficiaires/"
                                    + factureGlobaleDTO
                                    .getTypeBeneficiaireId(),
                                HttpMethod.GET,
                                requestEntityTypeBeneficiaire,
                                TypeBeneficiaireDTO.class);
                        typeBeneficiaire = responseEntityTypeBeneficiaire.getBody();
                        factureGlobaleDTO.setTypeBeneficiaire(typeBeneficiaire);

                    }

                } catch (Exception e) {
                    // TODO: handle exception
                }

            }
        } catch (Exception e) {
            // TODO: handle exception
        }

        // page = new PageImpl<FactureGlobaleDTO>(listFactureGlobales, pageable,
        // listFactureGlobales.size());

        headers = PaginationUtil.generatePaginationHttpHeaders(page, "/api/facture-globales/assureur");
        return ResponseEntity.ok().headers(headers).body(page.getContent());

    }

    @GetMapping("/facture-globales/udam/filter/NC")
    public ResponseEntity<List<FactureGlobaleDTO>> filterUdamFactureGlobalesNC(
        Pageable pageable,
        @RequestParam(value = "structureId") Long structureId,
        @RequestParam(value = "prestataireId") Long prestataireId,
        @RequestParam(value = "regionId") Long regionId,
        @RequestParam(value = "typeStructureId") Long typeStructureId,
        @RequestParam(value = "dateDebut") String dateDebut,
        @RequestParam(value = "dateFin") String dateFin,
        @RequestParam(value = "montantInferieur") Double montantInferieur,
        @RequestParam(value = "montantSuperieur") Double montantSuperieur,
        @RequestParam(value = "etat") EtatFactureGlobale etat) {

        // RECUPERER LES STRUCTURES CORRESPONDANTES
        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add(AUTHORIZATION_HEADER, bearerToken);

        HttpEntity<MutuelleDTO> requestEntityMutuelle = new HttpEntity<>(headers);
        HttpEntity<PrestataireDTO> requestEntityPrestataire = new HttpEntity<>(headers);
        HttpEntity<TypeBeneficiaireDTO> requestEntityTypeBeneficiaire = new HttpEntity<>(headers);

        MutuelleDTO assureur = new MutuelleDTO();
        ResponseEntity<MutuelleDTO> responseEntityAssureur = restTemplate.exchange(
            applicationProperties.getRestUrlAdmin() + "/api/mutuelles/structure/"
                + structureId,
            HttpMethod.GET, requestEntityMutuelle, MutuelleDTO.class);
        assureur = responseEntityAssureur.getBody();
        if (assureur == null) {
            throw new BadRequestAlertException("ASSUREUR_INTROUVABLE", ENTITY_NAME, "1");
        }
        dateDebut = dateDebut.trim();
        dateFin = dateFin.trim();

        // log.debug("REST request to get FactureGlobale dateDebut: {}", dateDebut);
        // log.debug("REST request to get FactureGlobale dateFin: {}", dateFin);

        LocalDate dateDebutFG = formatLocalDate(dateDebut, "yyyy-MM-dd");
        LocalDate dateFinFG = formatLocalDate(dateFin, "yyyy-MM-dd");

        // log.debug("REST request to get FactureGlobale dateDebut: {}", dateDebutFG);
        // log.debug("REST request to get FactureGlobale dateFin: {}", dateFinFG);

        Page<FactureGlobaleDTO> page = factureGlobaleService.findByPagingCriteriaNC(pageable, regionId,
            typeStructureId,
            assureur.getId(), prestataireId, dateDebutFG, dateFinFG, montantInferieur,
            montantSuperieur, etat, "");

        try {

            for (FactureGlobaleDTO factureGlobaleDTO : page.getContent()) {
                try {

                    factureGlobaleDTO.setAssureur(assureur);

                    PrestataireDTO prestataire = new PrestataireDTO();
                    log.debug("URL ############ : {} \n",
                        applicationProperties.getRestUrlAdmin() + "/api/prestataires/"
                            + factureGlobaleDTO.getPrestataireId());
                    ResponseEntity<PrestataireDTO> responseEntityPrestataire = restTemplate
                        .exchange(
                            applicationProperties.getRestUrlAdmin()
                                + "/api/prestataires/"
                                + factureGlobaleDTO
                                .getPrestataireId(),
                            HttpMethod.GET, requestEntityPrestataire,
                            PrestataireDTO.class);
                    prestataire = responseEntityPrestataire.getBody();

                    log.debug("REST  prestataire ID: {} {} \n",
                        factureGlobaleDTO.getPrestataireId(), prestataire);

                    factureGlobaleDTO.setPrestataire(prestataire);

                    if (factureGlobaleDTO.getTypeBeneficiaireId() != null) {
                        TypeBeneficiaireDTO typeBeneficiaire = new TypeBeneficiaireDTO();
                        ResponseEntity<TypeBeneficiaireDTO> responseEntityTypeBeneficiaire = restTemplate
                            .exchange(
                                applicationProperties
                                    .getRestUrlGestUdam()
                                    + "/api/type-beneficiaires/"
                                    + factureGlobaleDTO
                                    .getTypeBeneficiaireId(),
                                HttpMethod.GET,
                                requestEntityTypeBeneficiaire,
                                TypeBeneficiaireDTO.class);
                        typeBeneficiaire = responseEntityTypeBeneficiaire.getBody();
                        factureGlobaleDTO.setTypeBeneficiaire(typeBeneficiaire);

                    }

                } catch (Exception e) {
                    // TODO: handle exception
                }

            }
        } catch (Exception e) {
            // TODO: handle exception
        }

        // page = new PageImpl<FactureGlobaleDTO>(listFactureGlobales, pageable,
        // listFactureGlobales.size());

        headers = PaginationUtil.generatePaginationHttpHeaders(page, "/api/facture-globales/assureur");
        return ResponseEntity.ok().headers(headers).body(page.getContent());

    }

    // méthode get reception facture globale pour udam

        /**
         * GET /facture-globales : get all the factureGlobales by structure_id.
         *
         * @param pageable the pagination information
         * @return the ResponseEntity with status 200 (OK) and the list of
         *         factureGlobales in body
         */
        @GetMapping("/facture-globales/assureur/udam")
        public ResponseEntity<List<FactureGlobaleDTO>> getAllFactureGlobalesByStructureUdam(Pageable pageable,
                        @RequestParam(value = "structureId") Long structureId,
                        @RequestParam(value = "etat") EtatFactureGlobale etat) {

                // RECUPERER LES STRUCTURES CORRESPONDANTES
                RestTemplate restTemplate = new RestTemplate();
                HttpHeaders headers = new HttpHeaders();
                String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
                headers.setContentType(MediaType.APPLICATION_JSON);
                headers.add(AUTHORIZATION_HEADER, bearerToken);

                HttpEntity<MutuelleDTO> requestEntityMutuelle = new HttpEntity<>(headers);
                HttpEntity<PrestataireDTO> requestEntityPrestataire = new HttpEntity<>(headers);
                HttpEntity<TypeBeneficiaireDTO> requestEntityTypeBeneficiaire = new HttpEntity<>(headers);

                MutuelleDTO assureur = new MutuelleDTO();
                ResponseEntity<MutuelleDTO> responseEntityAssureur = restTemplate.exchange(
                                applicationProperties.getRestUrlAdmin() + "/api/mutuelles/structure/"
                                                + structureId,
                                HttpMethod.GET, requestEntityMutuelle, MutuelleDTO.class);
                assureur = responseEntityAssureur.getBody();
                Page<FactureGlobaleDTO> page = factureGlobaleService.findAllFacturesByAssureur(pageable,
                                assureur.getId(),
                                etat);

                try {

                        for (FactureGlobaleDTO factureGlobaleDTO : page.getContent()) {

                                factureGlobaleDTO.setAssureur(assureur);

                                PrestataireDTO prestataire = new PrestataireDTO();
                                ResponseEntity<PrestataireDTO> responseEntityPrestataire = restTemplate.exchange(
                                                applicationProperties.getRestUrlAdmin() + "/api/prestataires/"
                                                                + factureGlobaleDTO.getPrestataireId(),
                                                HttpMethod.GET, requestEntityPrestataire, PrestataireDTO.class);
                                prestataire = responseEntityPrestataire.getBody();
                                factureGlobaleDTO.setPrestataire(prestataire);

                                if (factureGlobaleDTO.getTypeBeneficiaireId() != null) {
                                        TypeBeneficiaireDTO typeBeneficiaire = new TypeBeneficiaireDTO();
                                        ResponseEntity<TypeBeneficiaireDTO> responseEntityTypeBeneficiaire = restTemplate
                                                        .exchange(
                                                                        applicationProperties.getRestUrlGestUdam()
                                                                                        + "/api/type-beneficiaires/"
                                                                                        + factureGlobaleDTO
                                                                                                        .getTypeBeneficiaireId(),
                                                                        HttpMethod.GET,
                                                                        requestEntityTypeBeneficiaire,
                                                                        TypeBeneficiaireDTO.class);
                                        typeBeneficiaire = responseEntityTypeBeneficiaire.getBody();
                                        factureGlobaleDTO.setTypeBeneficiaire(typeBeneficiaire);

                                }

                        }
                } catch (Exception e) {
                        // TODO: handle exception
                }
                headers = PaginationUtil.generatePaginationHttpHeaders(page, "/api/facture-globales/assureur");
                return ResponseEntity.ok().headers(headers).body(page.getContent());

        }

        /**
         * GET /facture-globales : get all the factureGlobales by structure_id.
         *
         * @param pageable the pagination information
         * @return the ResponseEntity with status 200 (OK) and the list of
         *         factureGlobales in body
         */
        @GetMapping("/facture-globales/assureur/traitedUdam")
        public ResponseEntity<List<FactureGlobaleDTO>> getAllFactureGlobalesByStructureTraitedUdam(Pageable pageable,
                        @RequestParam(value = "structureId") Long structureId) {

                RestTemplate restTemplate = new RestTemplate();
                HttpHeaders headers = new HttpHeaders();
                String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
                headers.setContentType(MediaType.APPLICATION_JSON);
                headers.add(AUTHORIZATION_HEADER, bearerToken);

                HttpEntity<MutuelleDTO> requestEntityMutuelle = new HttpEntity<>(headers);
                HttpEntity<PrestataireDTO> requestEntityPrestataire = new HttpEntity<>(headers);
                HttpEntity<TypeBeneficiaireDTO> requestEntityTypeBeneficiaire = new HttpEntity<>(headers);

                MutuelleDTO assureur = new MutuelleDTO();
                ResponseEntity<MutuelleDTO> responseEntityAssureur = restTemplate.exchange(
                                applicationProperties.getRestUrlAdmin() + "/api/mutuelles/structure/"
                                                + structureId,
                                HttpMethod.GET, requestEntityMutuelle, MutuelleDTO.class);
                assureur = responseEntityAssureur.getBody();

                Page<FactureGlobaleDTO> page = factureGlobaleService.findAllFacturesByAssureurTraited(pageable,
                                assureur.getId());

                for (FactureGlobaleDTO factureGlobaleDTO : page.getContent()) {

                        factureGlobaleDTO.setAssureur(assureur);

                        PrestataireDTO prestataire = new PrestataireDTO();
                        ResponseEntity<PrestataireDTO> responseEntityPrestataire = restTemplate.exchange(
                                        applicationProperties.getRestUrlAdmin() + "/api/prestataires/"
                                                        + factureGlobaleDTO.getPrestataireId(),
                                        HttpMethod.GET, requestEntityPrestataire, PrestataireDTO.class);
                        prestataire = responseEntityPrestataire.getBody();
                        factureGlobaleDTO.setPrestataire(prestataire);

                        if (factureGlobaleDTO.getTypeBeneficiaireId() != null) {
                                TypeBeneficiaireDTO typeBeneficiaire = new TypeBeneficiaireDTO();
                                ResponseEntity<TypeBeneficiaireDTO> responseEntityTypeBeneficiaire = restTemplate
                                                .exchange(
                                                                applicationProperties.getRestUrlGestUdam()
                                                                                + "/api/type-beneficiaires/"
                                                                                + factureGlobaleDTO
                                                                                                .getTypeBeneficiaireId(),
                                                                HttpMethod.GET, requestEntityTypeBeneficiaire,
                                                                TypeBeneficiaireDTO.class);
                                typeBeneficiaire = responseEntityTypeBeneficiaire.getBody();
                                factureGlobaleDTO.setTypeBeneficiaire(typeBeneficiaire);

                        }
                }

                headers = PaginationUtil.generatePaginationHttpHeaders(page, "/api/facture-globales");
                return ResponseEntity.ok().headers(headers).body(page.getContent());

        }

        /**
         * GET /facture-globales/mise-jour : update FactureGlobale.
         *
         * @return nbre
         */
        @GetMapping("/facture-globales/mise-jour")
        public ResponseEntity<Integer> miseAjour() {

                // RECUPERER LES STRUCTURES CORRESPONDANTES
                RestTemplate restTemplate = new RestTemplate();
                HttpHeaders headers = new HttpHeaders();
                String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
                headers.setContentType(MediaType.APPLICATION_JSON);
                headers.add(AUTHORIZATION_HEADER, bearerToken);
                HttpEntity<PrestataireDTO> requestEntityPrestataire = new HttpEntity<>(headers);

                List<FactureGlobaleDTO> factureGlobaleDTOs = factureGlobaleService.findListAllFacturesForUpdate();

                // try {
                for (FactureGlobaleDTO factureGlobaleDTO : factureGlobaleDTOs) {
                        // if (factureGlobaleDTO.getRegionId() == null) {

                        PrestataireDTO prestataire = new PrestataireDTO();
                        try {
                                ResponseEntity<PrestataireDTO> responseEntityPrestataire = restTemplate.exchange(
                                                applicationProperties.getRestUrlAdmin() + "/api/prestataires/"
                                                                + factureGlobaleDTO.getPrestataireId(),
                                                HttpMethod.GET, requestEntityPrestataire, PrestataireDTO.class);
                                prestataire = responseEntityPrestataire.getBody();
                        } catch (Exception e) {
                                log.debug("Erreur Mise à jour\n");
                        }
                        if (prestataire.getId() != null) {
                                log.debug("prestataire.getRegion().getId() ====== {} \n\n\n",
                                                prestataire.getRegion().getId());
                                factureGlobaleDTO.setRegionId(prestataire.getRegion().getId());
                                log.debug("prestataire.getStructure().getType().getId() ====== {} \n\n\n",
                                                prestataire.getStructure().getType().getId());
                                factureGlobaleDTO.setTypeStructureId(prestataire.getStructure().getType().getId());


                factureGlobaleDTO.setCodeDistrict(prestataire.getPyramideSanitaire().getCode());

                                factureGlobaleService.save(factureGlobaleDTO);
                        }

                        // }
                }
                /*
                 * } catch (Exception e) {
                 * log.debug("Erreur Mise à jour\n");
                 * }
                 */

                return ResponseEntity.ok().body(factureGlobaleDTOs.size());

        }

        //////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

        /*
         * ---------------------------------------------- Méthode Pour la Facturation de
         * l'UDAM abalde ----------------------------------------
         */

        /**
         * GET /facture-globalesUdam : get all the factureGlobales.
         *
         * @param pageable the pagination information
         * @return the ResponseEntity with status 200 (OK) and the list of
         *         factureGlobales in body
         */
        @GetMapping("/facture-globales/udam/prestataire")
        public ResponseEntity<List<FactureGlobaleDTO>> getAllFactureGlobalesUdamByPrestataire(Pageable pageable,
                        @RequestParam(value = "structureId") Long structureId) {
                log.debug("REST request to get a page of FactureGlobales ", pageable.getPageSize());
                log.debug(
                                "REST request to get a ADMIN -------------------applicationProperties.getRestUrlAdmin() ------------------------ ",
                                applicationProperties.getRestUrlAdmin());
                System.out.println("##" + applicationProperties.getRestUrlAdmin());

                // RECUPERER LES STRUCTURES CORRESPONDANTES
                RestTemplate restTemplate = new RestTemplate();
                HttpHeaders headers = new HttpHeaders();
                String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
                headers.setContentType(MediaType.APPLICATION_JSON);
                headers.add(AUTHORIZATION_HEADER, bearerToken);
                HttpEntity<PrestataireDTO> requestEntityPrestataire = new HttpEntity<>(headers);
                PrestataireDTO prestataire = new PrestataireDTO();
                ResponseEntity<PrestataireDTO> responseEntityPrestataire = restTemplate.exchange(
                                applicationProperties.getRestUrlAdmin() + "/api/prestataires/structure/" + structureId,
                                HttpMethod.GET,
                                requestEntityPrestataire, PrestataireDTO.class);
                prestataire = responseEntityPrestataire.getBody();
                Page<FactureGlobaleDTO> page = factureGlobaleService.findAllFacturesByPrestataire(pageable,
                                prestataire.getId());

                HttpEntity<MutuelleDTO> requestEntityMutuelle = new HttpEntity<>(headers);
                HttpEntity<TypeBeneficiaireDTO> requestEntityTypeBeneficiaire = new HttpEntity<>(headers);

                for (FactureGlobaleDTO factureGlobaleDTO : page.getContent()) {
                        log.debug("factureGlobaleDTO.getAssureurId() {}", factureGlobaleDTO.getAssureurId());

                        MutuelleDTO assureur = new MutuelleDTO();
                        ResponseEntity<MutuelleDTO> responseEntityAssureur = restTemplate.exchange(
                                        applicationProperties.getRestUrlAdmin() + "/api/mutuelles/"
                                                        + factureGlobaleDTO.getAssureurId(),
                                        HttpMethod.GET, requestEntityMutuelle, MutuelleDTO.class);
                        assureur = responseEntityAssureur.getBody();
                        factureGlobaleDTO.setAssureur(assureur);

                        factureGlobaleDTO.setPrestataire(prestataire);
                        if (factureGlobaleDTO.getTypeBeneficiaireId() != null) {
                                TypeBeneficiaireDTO typeBeneficiaire = new TypeBeneficiaireDTO();
                                ResponseEntity<TypeBeneficiaireDTO> responseEntityTypeBeneficiaire = restTemplate
                                                .exchange(
                                                                applicationProperties.getRestUrlGestUdam()
                                                                                + "/api/type-beneficiaires/"
                                                                                + factureGlobaleDTO
                                                                                                .getTypeBeneficiaireId(),
                                                                HttpMethod.GET, requestEntityTypeBeneficiaire,
                                                                TypeBeneficiaireDTO.class);
                                typeBeneficiaire = responseEntityTypeBeneficiaire.getBody();
                                factureGlobaleDTO.setTypeBeneficiaire(typeBeneficiaire);

                        }

                }

                headers = PaginationUtil.generatePaginationHttpHeaders(page, "api/facture-globales/udam/prestataire");
                return ResponseEntity.ok().headers(headers).body(page.getContent());

        }

        @GetMapping("/facture-globales/udam/search")
        public ResponseEntity<List<FactureGlobaleDTO>> getAllFactureGlobalesUdamBySearch(Pageable pageable,
                        @RequestParam(value = "structureId") Long structureId,
                        @RequestParam(value = "dateDebut") String dateDebut,
                        @RequestParam(value = "dateFin") String dateFin) {

                dateDebut = dateDebut.trim();
                dateFin = dateFin.trim();

                Date aujourdhui = new Date();
                SimpleDateFormat formater = null;

                if (dateDebut.equals("")) {
                        formater = new SimpleDateFormat("yyyy-MM-dd");
                        dateDebut = formater.format(aujourdhui);
                }

                if (dateFin.equals("")) {
                        formater = new SimpleDateFormat("yyyy-MM-dd");
                        dateFin = formater.format(aujourdhui);
                }

                Instant dateDebutFG = formatDate(dateDebut + " 00:00:00", "yyyy-MM-dd HH:mm:ss");
                Instant dateFinFG = formatDate(dateFin + " 23:59:59", "yyyy-MM-dd HH:mm:ss");

                log.debug("REST request to get FactureGlobale dateDebut: {}", dateDebut);
                log.debug("REST request to get FactureGlobale dateFin: {}", dateFin);

                // RECUPERER LES STRUCTURES CORRESPONDANTES
                RestTemplate restTemplate = new RestTemplate();
                HttpHeaders headers = new HttpHeaders();
                String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
                headers.setContentType(MediaType.APPLICATION_JSON);
                headers.add(AUTHORIZATION_HEADER, bearerToken);
                HttpEntity<PrestataireDTO> requestEntityPrestataire = new HttpEntity<>(headers);
                PrestataireDTO prestataire = new PrestataireDTO();
                ResponseEntity<PrestataireDTO> responseEntityPrestataire = restTemplate.exchange(
                                applicationProperties.getRestUrlAdmin() + "/api/prestataires/structure/" + structureId,
                                HttpMethod.GET,
                                requestEntityPrestataire, PrestataireDTO.class);
                prestataire = responseEntityPrestataire.getBody();

                Page<FactureGlobaleDTO> page = factureGlobaleService.findAllFacturesBySearch(pageable,
                                prestataire.getId(),
                                dateDebutFG, dateFinFG);

                HttpEntity<MutuelleDTO> requestEntityMutuelle = new HttpEntity<>(headers);
                HttpEntity<TypeBeneficiaireDTO> requestEntityTypeBeneficiaire = new HttpEntity<>(headers);

                for (FactureGlobaleDTO factureGlobaleDTO : page.getContent()) {
                        MutuelleDTO assureur = new MutuelleDTO();
                        ResponseEntity<MutuelleDTO> responseEntityAssureur = restTemplate.exchange(
                                        applicationProperties.getRestUrlAdmin() + "/api/mutuelles/"
                                                        + factureGlobaleDTO.getAssureurId(),
                                        HttpMethod.GET, requestEntityMutuelle, MutuelleDTO.class);
                        assureur = responseEntityAssureur.getBody();
                        factureGlobaleDTO.setAssureur(assureur);

                        if (factureGlobaleDTO.getTypeBeneficiaireId() != null) {
                                TypeBeneficiaireDTO typeBeneficiaire = new TypeBeneficiaireDTO();
                                ResponseEntity<TypeBeneficiaireDTO> responseEntityTypeBeneficiaire = restTemplate
                                                .exchange(
                                                                applicationProperties.getRestUrlGestUdam()
                                                                                + "/api/type-beneficiaires/"
                                                                                + factureGlobaleDTO
                                                                                                .getTypeBeneficiaireId(),
                                                                HttpMethod.GET, requestEntityTypeBeneficiaire,
                                                                TypeBeneficiaireDTO.class);
                                typeBeneficiaire = responseEntityTypeBeneficiaire.getBody();
                                factureGlobaleDTO.setTypeBeneficiaire(typeBeneficiaire);

                        }

                }

                headers = PaginationUtil.generatePaginationHttpHeaders(page, "/api/facture-globales/search");
                return ResponseEntity.ok().headers(headers).body(page.getContent());

        }

        /**
         * GET /facture-globales/udam/search-facture-global : get the entity
         * factureGlobale.
         *
         * @param structureId,numero the structureId and numero of the factureGlobaleDTO
         *                           to retrieve
         * @return the ResponseEntity with status 200 (OK) and with body the
         *         factureGlobaleDTO, or with status 404 (Not Found)
         */
        @GetMapping("/facture-globales/udam/search-facture-global")
        public ResponseEntity<FactureGlobaleDTO> searchFactureGlobalUdam(
                        @RequestParam(value = "structureId") Long structureId,
                        @RequestParam(value = "numero") String numero) {
                // log.debug("REST request to get FactureGlobale : {}", id);

                // RECUPERER LA STRUCTURE CORRESPONDANTE
                RestTemplate restTemplate = new RestTemplate();
                HttpHeaders headers = new HttpHeaders();
                String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
                headers.setContentType(MediaType.APPLICATION_JSON);
                headers.add(AUTHORIZATION_HEADER, bearerToken);
                HttpEntity<MutuelleDTO> requestEntityMutuelle = new HttpEntity<>(headers);
                HttpEntity<PrestataireDTO> requestEntityPrestataire = new HttpEntity<>(headers);
                HttpEntity<TypeBeneficiaireDTO> requestEntityTypeBeneficiaire = new HttpEntity<>(headers);

                PrestataireDTO prestataire = new PrestataireDTO();
                ResponseEntity<PrestataireDTO> responseEntityPrestataire = restTemplate.exchange(
                                applicationProperties.getRestUrlAdmin() + "/api/prestataires/structure/" + structureId,
                                HttpMethod.GET,
                                requestEntityPrestataire, PrestataireDTO.class);
                prestataire = responseEntityPrestataire.getBody();
                Optional<FactureGlobaleDTO> factureGlobaleDTO = factureGlobaleService.searchFactureGlobal(
                                prestataire.getId(),
                                numero);

                if (factureGlobaleDTO.isPresent()) {
                        MutuelleDTO assureur = new MutuelleDTO();
                        ResponseEntity<MutuelleDTO> responseEntityAssureur = restTemplate.exchange(
                                        applicationProperties.getRestUrlAdmin() + "/api/mutuelles/"
                                                        + factureGlobaleDTO.get().getAssureurId(),
                                        HttpMethod.GET, requestEntityMutuelle, MutuelleDTO.class);
                        assureur = responseEntityAssureur.getBody();
                        factureGlobaleDTO.get().setAssureur(assureur);

                        if (factureGlobaleDTO.get().getTypeBeneficiaireId() != null) {
                                TypeBeneficiaireDTO typeBeneficiaire = new TypeBeneficiaireDTO();
                                ResponseEntity<TypeBeneficiaireDTO> responseEntityTypeBeneficiaire = restTemplate
                                                .exchange(
                                                                applicationProperties.getRestUrlGestUdam()
                                                                                + "/api/type-beneficiaires/"
                                                                                + factureGlobaleDTO.get()
                                                                                                .getTypeBeneficiaireId(),
                                                                HttpMethod.GET, requestEntityTypeBeneficiaire,
                                                                TypeBeneficiaireDTO.class);
                                typeBeneficiaire = responseEntityTypeBeneficiaire.getBody();
                                factureGlobaleDTO.get().setTypeBeneficiaire(typeBeneficiaire);
                        }
                        Page<FactureIndividuelDTO> listFacturesIndivs = factureIndividuelService
                                        .findAllByFactureGlobale(null,
                                                        factureGlobaleDTO.get().getId());
                        PersonnePhysiqueDTO personnePhysiqueDTO;
                        FactureIndivPdfDTO factureIndivPdf = new FactureIndivPdfDTO();
                        ObjectMapper mapper = new ObjectMapper();
                        for (FactureIndividuelDTO factureIndividuelDTO : listFacturesIndivs.getContent()) {
                                try {
                                        personnePhysiqueDTO = new PersonnePhysiqueDTO();
                                        factureIndivPdf = new FactureIndivPdfDTO();
                                        JsonNode rootNode = mapper.readTree(factureIndividuelDTO.getDataObject());
                                        JsonNode fiPDFNode = rootNode.path("fiPDF");
                                        factureIndivPdf = mapper.treeToValue(fiPDFNode, FactureIndivPdfDTO.class);
                                        personnePhysiqueDTO
                                                        .setNom(new String(factureIndivPdf.getNomAssure()
                                                                        .getBytes("ISO-8859-15"), "UTF-8"));
                                        personnePhysiqueDTO
                                                        .setPrenom(new String(factureIndivPdf.getPrenomAssure()
                                                                        .getBytes("ISO-8859-15"), "UTF-8"));
                                        personnePhysiqueDTO.setImmatriculation(
                                                        new String(factureIndivPdf.getInaAssure()
                                                                        .getBytes("ISO-8859-15"), "UTF-8"));
                                        factureIndividuelDTO.setPersonnePhysique(personnePhysiqueDTO);
                                } catch (Exception e) {
                                        // TODO: handle exception
                                }
                        }
                        factureGlobaleDTO.get().setListFacturesIndivs(listFacturesIndivs.getContent());

                }

                return ResponseUtil.wrapOrNotFound(factureGlobaleDTO);
        }

        /*
         * ---------------------------------------------- Méthode Pour la Facturation de
         * l'UDAM FIN ----------------------------------------
         */
//gestion taux sinistralite 

        /**
         * GET /facture-globales : get all the factureGlobales by structure_id.
         *
         * @param pageable the pagination information
         * @return the ResponseEntity with status 200 (OK) and the list of
         *         factureGlobales in body
         */
        @GetMapping("/facture-globales/SumMontant/assureur")
        public Double getSUMAllFactureGlobalesByStructure(
                        @RequestParam(value = "structureId") Long structureId) {

                // RECUPERER LES STRUCTURES CORRESPONDANTES
                RestTemplate restTemplate = new RestTemplate();
                HttpHeaders headers = new HttpHeaders();
                String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
                headers.setContentType(MediaType.APPLICATION_JSON);
                headers.add(AUTHORIZATION_HEADER, bearerToken);

                HttpEntity<MutuelleDTO> requestEntityMutuelle = new HttpEntity<>(headers);
                HttpEntity<PrestataireDTO> requestEntityPrestataire = new HttpEntity<>(headers);
                HttpEntity<TypeBeneficiaireDTO> requestEntityTypeBeneficiaire = new HttpEntity<>(headers);

                MutuelleDTO assureur = new MutuelleDTO();
                ResponseEntity<MutuelleDTO> responseEntityAssureur = restTemplate.exchange(
                                applicationProperties.getRestUrlAdmin() + "/api/mutuelles/structure/"
                                                + structureId,
                                HttpMethod.GET, requestEntityMutuelle, MutuelleDTO.class);
                assureur = responseEntityAssureur.getBody();
                Double montantTotalFG = factureGlobaleService.findMontantTotalFGByAssureur(assureur.getId());
                
                return montantTotalFG;
            

        }

}
