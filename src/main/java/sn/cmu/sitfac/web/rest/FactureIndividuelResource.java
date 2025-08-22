package sn.cmu.sitfac.web.rest;

import java.io.File;

import java.io.FileInputStream;

import java.io.FileNotFoundException;

import java.io.IOException;

import java.net.URI;

import java.net.URISyntaxException;

import java.nio.charset.Charset;

import java.nio.file.Files;

import java.nio.file.Paths;

import java.text.ParseException;

import java.text.SimpleDateFormat;

import java.time.Instant;

import java.time.LocalDate;

import java.time.ZoneId;

import java.time.ZoneOffset;

import java.time.format.DateTimeFormatter;

import java.util.ArrayList;

import java.util.Collections;

import java.util.Comparator;

import java.util.Date;

import java.util.HashMap;

import java.util.HashSet;

import java.util.List;

import java.util.Map;

import java.util.Optional;

import java.util.Set;

import javax.servlet.http.HttpServletRequest;

import javax.validation.Valid;

import org.apache.commons.io.IOUtils;

import org.slf4j.Logger;

import org.slf4j.LoggerFactory;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.data.domain.Page;

import org.springframework.data.domain.PageRequest;

import org.springframework.data.domain.Pageable;

import org.springframework.format.annotation.DateTimeFormat;

import org.springframework.http.HttpEntity;

import org.springframework.http.HttpHeaders;

import org.springframework.http.HttpMethod;

import org.springframework.http.HttpStatus;

import org.springframework.http.MediaType;

import org.springframework.http.ResponseEntity;

// import javax.transaction.Transactional;

import org.springframework.transaction.annotation.Transactional;

import org.springframework.web.bind.annotation.DeleteMapping;

import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.PathVariable;

import org.springframework.web.bind.annotation.PostMapping;

import org.springframework.web.bind.annotation.PutMapping;

import org.springframework.web.bind.annotation.RequestBody;

import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RequestMethod;

import org.springframework.web.bind.annotation.RequestParam;

import org.springframework.web.bind.annotation.RestController;

import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.core.JsonParser;

import com.fasterxml.jackson.databind.JsonNode;

import com.fasterxml.jackson.databind.ObjectMapper;

import sn.cmu.sitfac.domain.DetailFactureIndivPresta;

import sn.cmu.sitfac.domain.FactureIndividuel;

import sn.cmu.sitfac.domain.enumeration.Genre;

import sn.cmu.sitfac.domain.enumeration.TypePiece;

import sn.cmu.sitfac.domain.enumeration.TypeFacturation;

import io.github.jhipster.web.util.ResponseUtil;

import net.sf.jasperreports.engine.JREmptyDataSource;

import net.sf.jasperreports.engine.JasperCompileManager;

import net.sf.jasperreports.engine.JasperExportManager;

import net.sf.jasperreports.engine.JasperFillManager;

import net.sf.jasperreports.engine.JasperPrint;

import net.sf.jasperreports.engine.JasperReport;

import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;

import sn.cmu.sitfac.config.ApplicationProperties;

import sn.cmu.sitfac.domain.enumeration.EtatFactureGlobale;

import sn.cmu.sitfac.domain.enumeration.EtatFactureIndiv;

import sn.cmu.sitfac.domain.enumeration.NatureFacture;

import sn.cmu.sitfac.domain.enumeration.TypeFactureGB;

import sn.cmu.sitfac.service.ClientService;

import sn.cmu.sitfac.service.CorrectionService;

import sn.cmu.sitfac.service.DetailFactureGlobalService;

import sn.cmu.sitfac.service.DetailFactureIndivPrestaService;

import sn.cmu.sitfac.service.FactureGlobaleService;

import sn.cmu.sitfac.service.FactureIndividuelService;

import sn.cmu.sitfac.service.dto.*;

import sn.cmu.sitfac.web.rest.errors.BadRequestAlertException;
import sn.cmu.sitfac.web.rest.util.*;
import org.springframework.web.client.HttpStatusCodeException;

/**
 * REST controller for managing FactureIndividuel.
 */
@RestController
@RequestMapping("/api")
public class FactureIndividuelResource {

    private final Logger log = LoggerFactory.getLogger(FactureIndividuelResource.class);

    private static final String ENTITY_NAME = "sitfacFactureIndividuel";

    private final FactureIndividuelService factureIndividuelService;

    private final DetailFactureIndivPrestaService detailFactureIndivPrestaService;

    private final DetailFactureGlobalService detailFactureGlobalService;

    private final ClientService clientService;

    private final FactureGlobaleService factureGlobaleService;

    private final CorrectionService correctionService;

    public static final String AUTHORIZATION_HEADER = "Authorization";

    // private static final String REST_URI_GESTAM_INFOS_ASSURE_ALL =
    // "http://localhost:9091/api/adhesions/recherche-infos-assure/all";

    // private static final String REST_URI_GESTIONSTOCK_SORTIE =
    // "http://localhost:5051/api/sorties/facture-individuelle";

    @Autowired
    private HttpServletRequest request;

    @Autowired
    ApplicationProperties applicationProperties;

    public FactureIndividuelResource(
            FactureIndividuelService factureIndividuelService,
            DetailFactureIndivPrestaService detailFactureIndivPrestaService,
            DetailFactureGlobalService detailFactureGlobalService,
            ClientService clientService,
            FactureGlobaleService factureGlobaleService,
            CorrectionService correctionService) {
        this.factureIndividuelService = factureIndividuelService;
        this.detailFactureIndivPrestaService = detailFactureIndivPrestaService;
        this.detailFactureGlobalService = detailFactureGlobalService;
        this.clientService = clientService;
        this.factureGlobaleService = factureGlobaleService;
        this.correctionService = correctionService;
    }

    /**
     * POST /facture-individuels : Create a new factureIndividuel.
     *
     * @param factureIndividuelDTO the factureIndividuelDTO to create
     * @return the ResponseEntity with status 201 (Created) and with body the new
     *         factureIndividuelDTO, or with status 400 (Bad Request) if the
     *         factureIndividuel has already an ID
     * @throws URISyntaxException if the Location URI syntax is incorrect
     */
    @PostMapping("/facture-individuels")
    public ResponseEntity<FactureIndividuelDTO> createFactureIndividuel(
            @Valid @RequestBody FactureIndividuelDTO factureIndividuelDTO) throws URISyntaxException {
        log.debug("REST request to save FactureIndividuel : {}", factureIndividuelDTO);
        if (factureIndividuelDTO.getId() != null) {
            throw new BadRequestAlertException("A new factureIndividuel cannot already have an ID", ENTITY_NAME,
                    "idexists");
        }
        factureIndividuelDTO.setEtat(EtatFactureIndiv.GENERE);
        FactureIndividuelDTO result = factureIndividuelService.save(factureIndividuelDTO);
        return ResponseEntity.created(new URI("/api/facture-individuels/" + result.getId()))
                .headers(HeaderUtil.createEntityCreationAlert(ENTITY_NAME, result.getId().toString())).body(result);
    }

    /**
     * PUT /facture-individuels : Updates an existing factureIndividuel.
     *
     * @param factureIndividuelDTO the factureIndividuelDTO to update
     * @return the ResponseEntity with status 200 (OK) and with body the updated
     *         factureIndividuelDTO, or with status 400 (Bad Request) if the
     *         factureIndividuelDTO is not valid, or with status 500 (Internal
     *         Server Error) if the factureIndividuelDTO couldn't be updated
     * @throws URISyntaxException if the Location URI syntax is incorrect
     */
    @PutMapping("/facture-individuels")
    public ResponseEntity<FactureIndividuelDTO> updateFactureIndividuel(
            @Valid @RequestBody FactureIndividuelDTO factureIndividuelDTO) throws URISyntaxException {
        log.debug("REST request to update FactureIndividuel : {}", factureIndividuelDTO);
        if (factureIndividuelDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        FactureIndividuelDTO result = factureIndividuelService.save(factureIndividuelDTO);
        return ResponseEntity.ok()
                .headers(HeaderUtil.createEntityUpdateAlert(ENTITY_NAME, factureIndividuelDTO.getId().toString()))
                .body(result);
    }

    /**
     * GET /facture-individuels : get all the factureIndividuels.
     *
     * @param pageable the pagination information
     * @return the ResponseEntity with status 200 (OK) and the list of
     *         factureIndividuels in body
     */
    @GetMapping("/facture-individuels")
    public ResponseEntity<List<FactureIndividuelDTO>> getAllFactureIndividuels(Pageable pageable) {
        log.debug("REST request to get a page of FactureIndividuels");
        Page<FactureIndividuelDTO> page = factureIndividuelService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(page, "/api/facture-individuels");
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    @GetMapping("/facture-individuels/countGratuit")
    public Long countFIGratuit() {
        LocalDate aujourdhui = LocalDate.now();
        int anneeEncours = aujourdhui.getYear();
        Long page = factureIndividuelService.countFIGratuit(anneeEncours);
        return page;
    }

    @GetMapping("/facture-individuels/countpatientFIGratuit")
    public Long countpatientFIGratuit() {
        LocalDate aujourdhui = LocalDate.now();
        int anneeEncours = aujourdhui.getYear();
        Long page = factureIndividuelService.countpatientFIGratuit(anneeEncours);
        return page;
    }

    @GetMapping("/facture-individuels/countpatientFIGratuit/ByRegion")
    public Long countpatientFIGratuitByRegion(@RequestParam("regionId") Long regionId,
            @RequestParam("anneeEncours") int anneeEncours) {

        Long page = factureIndividuelService.countpatientFIGratuitByRegion(regionId, anneeEncours);
        return page;
    }

    @GetMapping("/facture-individuels/countAllFacturesIndiv")
    public Long countAllFacturesIndiv() {
        LocalDate aujourdhui = LocalDate.now();
        int anneeEncours = aujourdhui.getYear();
        Long page = factureIndividuelService.countAllFacturesIndiv(anneeEncours);
        return page;
    }

    @GetMapping("/facture-individuels/sumMontantTotalFI")
    public Double sumMontantTotalFI() {
        LocalDate aujourdhui = LocalDate.now();
        int anneeEncours = aujourdhui.getYear();

        Double page = factureIndividuelService.sumMontantTotalFI(anneeEncours);
        return page;
    }

    @GetMapping("/facture-individuels/sumMontantTotalFI/ByRegion")
    public Double sumMontantTotalFIByRegion(@RequestParam("regionId") Long regionId,
            @RequestParam("anneeEncours") int anneeEncours) {

        Double page = factureIndividuelService.sumMontantTotalFIByRegion(regionId, anneeEncours);
        return page;
    }

    @GetMapping("/facture-individuels/sumMontantFIGratuit")
    public Double sumMontantFIGratuit() {
        LocalDate aujourdhui = LocalDate.now();
        int anneeEncours = aujourdhui.getYear();

        Double page = factureIndividuelService.sumMontantFIGratuit(anneeEncours);
        return page;
    }

    @GetMapping("/facture-individuels/{id}")
    public ResponseEntity<FactureIndividuelDTO> getInfosFactureIndividuel(@PathVariable Long id) {
        log.debug("REST request to get FactureIndividuel : {}", id);
        Optional<FactureIndividuelDTO> factureIndividuelDTO = factureIndividuelService.findOne(id);
        return ResponseUtil.wrapOrNotFound(factureIndividuelDTO);
    }

    /**
     * GET /facture-individuels/:id : get the "id" factureIndividuel.
     *
     * @param id the id of the factureIndividuelDTO to retrieve
     * @return the ResponseEntity with status 200 (OK) and with body the
     *         factureIndividuelDTO, or with status 404 (Not Found)
     */

    @GetMapping("/facture-individuels/infos/{id}")
    public ResponseEntity<InfosFactureIndividuelleDto> getFactureIndividuel(@PathVariable Long id) {
        log.debug("REST request to get FactureIndividuelInfos : {}", id);
        InfosFactureIndividuelleDto infos = new InfosFactureIndividuelleDto();
        Optional<FactureIndividuelDTO> factureIndividuelDTO = factureIndividuelService.findOne(id);

        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        headers.set("Accept", "application/json");
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add(AUTHORIZATION_HEADER, bearerToken);

        if (factureIndividuelDTO.isPresent()) {
            // AJOUT BIG - 20210602 FACTURE INDIV + PERSONNE PHYSIQUE
            HttpEntity<PersonnePhysiqueDTO> requestEntityPersonnePhysiqueDTO = new HttpEntity<>(headers);
            PersonnePhysiqueDTO personnePhysiqueDTO = new PersonnePhysiqueDTO();
            ResponseEntity<PersonnePhysiqueDTO> responseEntityPersonnePhysique = restTemplate.exchange(
                    this.applicationProperties.getRestUrlGestam() + "/api/personne-physiques/"
                            + factureIndividuelDTO.get().getPersonnePhysiqueId(),
                    HttpMethod.GET, requestEntityPersonnePhysiqueDTO, PersonnePhysiqueDTO.class);
            personnePhysiqueDTO = responseEntityPersonnePhysique.getBody();
            factureIndividuelDTO.get().setPersonnePhysique(personnePhysiqueDTO);

            infos.setChoixRegime("");
            InfosFactureIndividuelleDto infosMutuelle = new InfosFactureIndividuelleDto();
            InfosRegimeAdhesionDto infosRegimeMutuelle = new InfosRegimeAdhesionDto();
            try {

                // AJOUT BIG - 20210602 ENROLUSER UTILISE POUR PASSER LES VALEURS
                EnrolUserDTO enrolUserDTO = new EnrolUserDTO();
                enrolUserDTO.setTypePiece(factureIndividuelDTO.get().getTypePiece());
                enrolUserDTO.setNumeroPiece(factureIndividuelDTO.get().getNimeroPiece());
                enrolUserDTO.setStructureId(factureIndividuelDTO.get().getPointPrestationId());
                HttpEntity<EnrolUserDTO> entityEnrolUserDTO = new HttpEntity<EnrolUserDTO>(enrolUserDTO, headers);
                infosMutuelle = restTemplate.postForObject(
                        this.applicationProperties.getRestUrlGestam() + "/api/adhesions/cotisation-convention",
                        entityEnrolUserDTO, InfosFactureIndividuelleDto.class);

                if (infosMutuelle != null) {
                    // AJOUT BIG - 20210602 INFOS MUTUELLE
                    infosRegimeMutuelle.setCodeAssure(infosMutuelle.getCodeAssure());
                    infosRegimeMutuelle.setIdAssure(infosMutuelle.getIdAssure());
                    infosRegimeMutuelle.setRegime(infosMutuelle.getRegime());
                    infosRegimeMutuelle.setStructureId(infosMutuelle.getStructureAffiliationId());
                    infosRegimeMutuelle.setTypeBeneficiaireId(infosMutuelle.getTypeBeneficiaireId());
                    infosRegimeMutuelle.setTypeBeneficiaire(infosMutuelle.getTypeBeneficiaire());
                    // infosRegimeMutuelle.setCodeRegime("MUTUELLE");
                    // infosMutuelle.setChoixRegime("MUTUELLE");
                    infosMutuelle.setPeriodeCouverture(infosMutuelle.getDateDebutCotisation()
                            .format(DateTimeFormatter.ofPattern("dd/MM/yyyy")) + " - "
                            + infosMutuelle.getDateFinCotisation().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));

                    // Remplissage des informations
                    infos = new InfosFactureIndividuelleDto();
                    List<InfosRegimeAdhesionDto> infosRegimeAdhesionDtos = new ArrayList<InfosRegimeAdhesionDto>();
                    infosRegimeAdhesionDtos.add(infosRegimeMutuelle);
                    infos.setInfosRegimes(infosRegimeAdhesionDtos);
                    infos.setRegime(infosMutuelle.getRegime());
                    infos.setStructureAffiliation(infosMutuelle.getStructureAffiliation());
                    infos.setCodeAssure(infosMutuelle.getCodeAssure());
                    infos.setIdAssure(infosMutuelle.getIdAssure());
                    infos.setTypeBeneficiaire(infosMutuelle.getTypeBeneficiaire());
                    infos.setPeriodeCouverture(infosMutuelle.getPeriodeCouverture());
                    infos.setClient(new ClientDTO());
                    ClientDTO client = new ClientDTO();
                    client.setNom(infos.getNom());
                    client.setPrenom(infos.getPrenom());
                    // Genre genre= Genre.valueOf(infos.getGenre());
                    client.setGenre(factureIndividuelDTO.get().getPersonnePhysique().getGenre());
                    // TypePiece typePiece = TypePiece.valueOf(infos.getTypePiece());
                    client.setTypePiece(factureIndividuelDTO.get().getPersonnePhysique().getTypePiece());
                    client.setPiece(infos.getPiece());
                    client.setDateNaissance(infos.getDateNaissance());
                    client.setAdresse(infos.getAdresse());
                    infos.setClient(client);
                } else {

                    // Rechercher des informations dans la table client pour les initiatives de
                    // gratuité
                    Optional<ClientDTO> clientDTO = clientService.getClientByPieceTypePiece(enrolUserDTO.getTypePiece(),
                            enrolUserDTO.getNumeroPiece());
                    if (clientDTO.isPresent()) {
                        // clientDTO.setAdresse(factureIndividuelDTO.get().getPersonnePhysique().getAdresse());
                        infos.setClient(clientDTO.get());
                        infos.setChoixRegime("INITIATIVE GRATUITE");
                        infos.setCodeAssure(factureIndividuelDTO.get().getPersonnePhysique().getImmatriculation());
                        infos.setIdAssure(factureIndividuelDTO.get().getPersonnePhysique().getId());
                        // AJOUT BIG - 20210604 INFOS TYPE BENEFICIAIRE
                        TypeBeneficiaireDTO typeBeneficiaire = new TypeBeneficiaireDTO();
                        HttpEntity<TypeBeneficiaireDTO> requestEntityTypeBeneficiaire = new HttpEntity<>(headers);
                        ResponseEntity<TypeBeneficiaireDTO> responseEntityTypeBeneficiaire = restTemplate.exchange(
                                applicationProperties.getRestUrlGestam() + "/api/type-beneficiaires/"
                                        + factureIndividuelDTO.get().getTypeBeneficiaireId(),
                                HttpMethod.GET, requestEntityTypeBeneficiaire, TypeBeneficiaireDTO.class);
                        typeBeneficiaire = responseEntityTypeBeneficiaire.getBody();
                        infos.setTypeBenef(typeBeneficiaire);

                    } else {
                        infos.setChoixRegime("");
                        infos.setMsgErreur("");
                        ClientDTO client = new ClientDTO();
                        throw new BadRequestAlertException(
                                "Impossible de retrouver les informations de cette facture individuelle !", ENTITY_NAME,
                                "factureClientNotFound");
                    }

                }

                // AJOUT BIG - 20210603 INFOS PERSONNE
                infos.setTypePiece(factureIndividuelDTO.get().getTypePiece());
                infos.setPiece(factureIndividuelDTO.get().getNimeroPiece());
                infos.setNom(factureIndividuelDTO.get().getPersonnePhysique().getNom());
                infos.setPrenom(factureIndividuelDTO.get().getPersonnePhysique().getPrenom());
                infos.setDateNaissance(factureIndividuelDTO.get().getPersonnePhysique().getDateNaissance());
                infos.setAdresse(factureIndividuelDTO.get().getPersonnePhysique().getAdresse());
                infos.setGenre(factureIndividuelDTO.get().getPersonnePhysique().getGenre().toString());
                infos.setTelephone(factureIndividuelDTO.get().getPersonnePhysique().getTelephone());
                // infos.setNumero(factureIndividuelDTO.get().getNumero());
                // infos.setNbreRegime(nbreRegime);
                // infos.setProfession(factureIndividuelDTO.get().getPersonnePhysique().getProfession());
                infos.setImmatriculation(factureIndividuelDTO.get().getPersonnePhysique().getImmatriculation());

                // AJOUT BIG - 20210604 INFOS FACTURE
                infos.setFactureIndividuel(factureIndividuelDTO.get());
                ObjectMapper mapper = new ObjectMapper();
                mapper.enable(JsonParser.Feature.ALLOW_UNQUOTED_FIELD_NAMES);
                try {
                    JsonNode rootNode = mapper.readTree(factureIndividuelDTO.get().getDataObject());
                    JsonNode fiPDFNode = rootNode.path("fiPDF");
                    FactureIndivPdfDTO factureIndivPdf = new FactureIndivPdfDTO();
                    factureIndivPdf = mapper.treeToValue(fiPDFNode, FactureIndivPdfDTO.class);
                    infos.setPrestationChoisies(factureIndivPdf.getPrestations());

                } catch (Exception e) {
                    e.printStackTrace();
                    throw new BadRequestAlertException("Impossible de charger les données JSON de la facture,",
                            ENTITY_NAME,
                            "dataobjectcorrompu");
                }

                // AJOUT BIG - 20210604 INFOS SERVICES OFFERTS BY TYPEBENEFICIAIRE
                HttpEntity<ServicesByTypeBeneficiaireDto[]> requestEntityServicesByTypeBeneficiaire = new HttpEntity<>(
                        headers);
                ResponseEntity<ServicesByTypeBeneficiaireDto[]> responseEntityServicesByTypeBeneficiaire = restTemplate
                        .exchange(
                                applicationProperties.getRestUrlGestam()
                                        + "/api/paquet-soins-type-beneficiaires/type-beneficiaire/services?typeBeneficiaireId="
                                        + factureIndividuelDTO.get().getTypeBeneficiaireId(),
                                HttpMethod.GET, requestEntityServicesByTypeBeneficiaire,
                                ServicesByTypeBeneficiaireDto[].class);
                List<ServicesByTypeBeneficiaireDto> pstbsDTO = new ArrayList<>();
                for (ServicesByTypeBeneficiaireDto s : responseEntityServicesByTypeBeneficiaire.getBody()) {
                    pstbsDTO.add(s);
                }
                infos.setPstbsDTO(pstbsDTO);

            } catch (HttpStatusCodeException e) {

            }
        }

        // return infos;
        return ResponseEntity.ok().headers(headers).body(infos);
    }

    /**
     * DELETE /facture-individuels/:id : delete the "id" factureIndividuel.
     *
     * @param id the id of the factureIndividuelDTO to delete
     * @return the ResponseEntity with status 200 (OK)
     */
    @DeleteMapping("/facture-individuels/{id}")
    public ResponseEntity<Void> deleteFactureIndividuel(@PathVariable Long id) {
        log.debug("REST request to delete FactureIndividuel : {}", id);
        factureIndividuelService.delete(id);
        return ResponseEntity.ok().headers(HeaderUtil.createEntityDeletionAlert(ENTITY_NAME, id.toString())).build();
    }

    @PutMapping("/facture-individuels/modify")
    public ResponseEntity<FactureIndividuelDTO> modifyFactureIndividuel(
            @Valid @RequestBody Long idfactureIndividuel) throws URISyntaxException {
        log.debug("REST request to update FactureIndividuel : {}", idfactureIndividuel);
        // FactureIndividuelDTO factureIndividuelDTO = new FactureIndividuelDTO();
        Optional<FactureIndividuelDTO> facture = factureIndividuelService.findOne(idfactureIndividuel);
        if (facture.isPresent()) {
            if (facture.get().getId() == null) {
                throw new BadRequestAlertException(" Invalid id", ENTITY_NAME, "idnull");
            }
            // Vérifier si la facture ne figure pas dans une facture globale
            List<DetailFactureGlobalDTO> detailFactureGlobalDTOs = detailFactureGlobalService
                    .findByFactureIndividuel(facture.get().getId());
            if (detailFactureGlobalDTOs.size() > 0) {
                throw new BadRequestAlertException(
                        "Cette facture est liée à la facture Globale n° ."
                                + detailFactureGlobalDTOs.get(0).getFactureGlobaleId(),
                        ENTITY_NAME,
                        "Cette facture est liée à la facture Globale n° ."
                                + detailFactureGlobalDTOs.get(0).getFactureGlobaleId());
            }
            facture.get().setEtat(EtatFactureIndiv.ANNULE);
            FactureIndividuelDTO result = factureIndividuelService.save(facture.get());
            return ResponseEntity.ok()
                    .headers(HeaderUtil.createEntityUpdateAlert(ENTITY_NAME, facture.get().getId().toString()))
                    .body(result);
        } else {
            throw new BadRequestAlertException("Aucune facture individuelle n'a été trouvé avec ce ID.", ENTITY_NAME,
                    "idnotexist");
        }

    }

    //////////////////////////////////// modif fact pour udam/////////////////////
    @PutMapping("/facture-individuels/modifyUdam")
    public ResponseEntity<FactureIndividuelDTO> modifyFactureIndividuelUdam(
            @Valid @RequestBody Long idfactureIndividuel) throws URISyntaxException {
        log.debug("REST request to update FactureIndividuel : {}", idfactureIndividuel);
        // FactureIndividuelDTO factureIndividuelDTO = new FactureIndividuelDTO();
        Optional<FactureIndividuelDTO> facture = factureIndividuelService.findOne(idfactureIndividuel);
        if (facture.isPresent()) {
            if (facture.get().getId() == null) {
                throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
            }
            // Vérifier si la facture ne figure pas dans une facture globale
            List<DetailFactureGlobalDTO> detailFactureGlobalDTOs = detailFactureGlobalService
                    .findByFactureIndividuelUdam(facture.get().getId());
            if (detailFactureGlobalDTOs.size() > 0) {
                throw new BadRequestAlertException(
                        "Cette facture est liée à la facture Globale n° ."
                                + detailFactureGlobalDTOs.get(0).getFactureGlobaleId(),
                        ENTITY_NAME,
                        "Cette facture est liée à la facture Globale n° ."
                                + detailFactureGlobalDTOs.get(0).getFactureGlobaleId());
            }
            facture.get().setEtat(EtatFactureIndiv.ANNULE);
            FactureIndividuelDTO result = factureIndividuelService.save(facture.get());
            return ResponseEntity.ok()
                    .headers(HeaderUtil.createEntityUpdateAlert(ENTITY_NAME, facture.get().getId().toString()))
                    .body(result);
        } else {
            throw new BadRequestAlertException("Aucune facture individuelle n'a été trouvé avec ce ID.", ENTITY_NAME,
                    "idnotexist");
        }

    }

    /////////////////////////////////////

    @GetMapping("/facture-individuels/list")
    public List<FactureIndividuelDTO> getFactureIndividuelsByPeriodeAndPrestataire(
            @RequestParam(value = "prestataireId") Long prestataireId,
            @RequestParam(value = "assureurId") Long assureurId,
            @RequestParam(value = "fromDate") @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate fromDate,
            @RequestParam(value = "toDate") @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate toDate,
            @RequestParam(value = "etat") EtatFactureIndiv etat) {
        return factureIndividuelService.findFactureIndividuelsByPestataireAndPeriode(prestataireId, assureurId,
                fromDate, toDate, etat);
    }

    @GetMapping("/facture-individuels/report")
    public FactureIndivPdfDTO genereFacture(@RequestBody FactureIndivPdfDTO factureIndiv) {
        log.debug("REST request to get info donnees pdf: {}", factureIndiv);
        Map<String, String> parameters = new HashMap<String, String>();
        parameters.put("FAC_REFERENCE", String.valueOf(factureIndiv.getNumFacture()));
        parameters.put("FAC_DATE", String.valueOf(factureIndiv.getDateFacture()));
        /*
         * parameters.put("ADHER_NIN",
         * String.valueOf("N.I.N : "+factureIndiv.getNinPersonne()));
         * parameters.put("ADHER_NOM",
         * String.valueOf("Nom : "+factureIndiv.getNomPersonne()+" / "+factureIndiv.
         * getPrenomPersonne())); parameters.put("ADHER_NAIS",
         * String.valueOf("Date de naissance : "+factureIndiv.getDateNaisPersonne()+
         * " à " + factureIndiv.getLieuNaisPersonne())); parameters.put("ADHER_ADR",
         * String.valueOf("Adresse : "+factureIndiv.getAdressePersonne()));
         * parameters.put("ADHER_REG",
         * String.valueOf("Régime d'affiliation : "+factureIndiv.getRegimePersonne()));
         * parameters.put("ADHER_MATR",
         * String.valueOf("Matricule : "+factureIndiv.getMatriculePersonne()));
         * parameters.put("ADHER_SEXE",
         * String.valueOf("Sexe : "+factureIndiv.getSexePersonne()));
         * parameters.put("ADHER_ADR",
         * String.valueOf("Adresse : "+factureIndiv.getAdressePersonne()));
         * parameters.put("FAC_DATEPRES",
         * String.valueOf("Date de la prestation : "+factureIndiv.
         * getDateFacturePrestation())); parameters.put("FAC_PATHOLOGIE",
         * String.valueOf("Pathologie: "+factureIndiv.getCodePathologie()));
         * parameters.put("FAC_PRESTATION",
         * String.valueOf(factureIndiv.getLibellePrestation()));
         * parameters.put("FAC_MONTANT",
         * String.valueOf(factureIndiv.getMontantFacture()));
         * parameters.put("TAUXASSUREUR",
         * String.valueOf(factureIndiv.getTauxAssureur())); parameters.put("TAUXCMU",
         * String.valueOf(factureIndiv.getTauxCmu())); parameters.put("TAUXPATIENT",
         * String.valueOf(factureIndiv.getTauxPatient()));
         */

        try {
            String fileName = String.valueOf(factureIndiv.getNumFacture());
            factureIndividuelService.generateReport(parameters, fileName);
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        return factureIndiv;
    }

    // @GetMapping("/facture-individuels/reportView")
    // public ResponseEntity<InputStreamResource> viewFacture() throws IOException {
    // String repo = System.getProperty("java.io.tmpdir");
    // log.info(repo);
    // String pdfFilepath = repo+"Facture_123451111191406383777654258760.pdf";
    // log.info("******** path: "+pdfFilepath);
    // ClassPathResource pdfFile = new ClassPathResource(pdfFilepath);
    // HttpHeaders headers = new HttpHeaders();
    // headers.setContentType(MediaType.parseMediaType("application/pdf"));
    // headers.add("Access-Control-Allow-Origin", "*");
    // headers.add("Access-Control-Allow-Methods", "GET, POST, PUT");
    // headers.add("Access-Control-Allow-Headers", "Content-Type");
    // headers.add("Content-Disposition", "filename=" + pdfFilepath);
    // headers.add("Cache-Control", "no-cache, no-store, must-revalidate");
    // headers.add("Pragma", "no-cache");
    // headers.add("Expires", "0");
    // headers.setContentLength(pdfFile.contentLength());
    // ResponseEntity<InputStreamResource> response = new
    // ResponseEntity<InputStreamResource>(
    // new InputStreamResource(pdfFile.getInputStream()), headers, HttpStatus.OK);
    // return response;
    // }

    @GetMapping("/facture-individuels/reportView")
    public ResponseEntity<byte[]> getPDF() throws IOException {
        String repo = System.getProperty("java.io.tmpdir");
        log.info(repo);
        String pdfName = "Facture_123451111191406383777654258760.pdf";
        String pdfFilepath = repo + pdfName;
        log.info("******** path: " + pdfFilepath);
        byte[] contents = Files.readAllBytes(Paths.get(pdfFilepath));

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
        // Here you have to set the actual filename of your pdf
        // String filename = "output.pdf";
        headers.setContentDispositionFormData(pdfName, pdfName);
        headers.setCacheControl("must-revalidate, post-check=0, pre-check=0");
        ResponseEntity<byte[]> response = new ResponseEntity<>(contents, headers, HttpStatus.OK);
        return response;
    }

    @GetMapping("/facture-individuels/print")
    public FactureIndivPdfDTO getDataObjectFacture(@RequestParam Long id) {
        log.debug("REST request to get info donnees pdf: {}", id);
        FactureIndivPdfDTO factureIndivPdf = new FactureIndivPdfDTO();

        Optional<FactureIndividuelDTO> facture = factureIndividuelService.findOne(id);
        if (facture.isPresent()) {
            ObjectMapper mapper = new ObjectMapper();
            mapper.enable(JsonParser.Feature.ALLOW_UNQUOTED_FIELD_NAMES);
            try {
                JsonNode rootNode = mapper.readTree(facture.get().getDataObject());
                JsonNode fiPDFNode = rootNode.path("fiPDF");
                factureIndivPdf = mapper.treeToValue(fiPDFNode, FactureIndivPdfDTO.class);
                factureIndivPdf.setTypeBeneficiaire(
                        new String(factureIndivPdf.getTypeBeneficiaire().getBytes("ISO-8859-15"), "UTF-8"));
                factureIndivPdf
                        .setNomAssure(new String(factureIndivPdf.getNomAssure().getBytes("ISO-8859-15"), "UTF-8"));
                factureIndivPdf.setPrenomAssure(
                        new String(factureIndivPdf.getPrenomAssure().getBytes("ISO-8859-15"), "UTF-8"));
                factureIndivPdf.setLibelleStructure(
                        new String(factureIndivPdf.getLibelleStructure().getBytes("ISO-8859-15"), "UTF-8"));
                factureIndivPdf.setAgentFacturation(
                        new String(factureIndivPdf.getAgentFacturation().getBytes("ISO-8859-15"), "UTF-8"));
                factureIndivPdf.setStructureAssurance(
                        new String(factureIndivPdf.getStructureAssurance().getBytes("ISO-8859-15"), "UTF-8"));
                factureIndivPdf.setRegimeAssure(
                        new String(factureIndivPdf.getRegimeAssure().getBytes("ISO-8859-15"), "UTF-8"));
                if (factureIndivPdf.getServiceTraitant() == null) {
                    factureIndivPdf.setServiceTraitant(" ");
                } else {
                    factureIndivPdf.setServiceTraitant(
                            new String(factureIndivPdf.getServiceTraitant().getBytes("ISO-8859-15"), "UTF-8"));
                }
                log.debug("factureIndivPdf.getMedecinTraitant() : {}", factureIndivPdf.getMedecinTraitant());
                if (factureIndivPdf.getMedecinTraitant() == null) {
                    factureIndivPdf.setMedecinTraitant(" ");
                } else {
                    factureIndivPdf.setMedecinTraitant(
                            new String(factureIndivPdf.getMedecinTraitant().getBytes("ISO-8859-15"), "UTF-8"));
                }
            } catch (Exception e) {
                e.printStackTrace();
                throw new BadRequestAlertException("Impossible de charger les données JSON de la facture,", ENTITY_NAME,
                        "dataobjectcorrompu");
            }
        } else {
            throw new BadRequestAlertException("Aucune facture individuelle n'a été trouvé avec ce ID.", ENTITY_NAME,
                    "idnotexist");
        }

        return factureIndivPdf;
    }

    /**
     * POST /facture-individuels/details : Create a new factureIndividuel.
     *
     * @param factureIndivAvecDetailDto the factureIndividuelDTO to create
     * @return the ResponseEntity with status 201 (Created) and with body the new
     *         factureIndividuelDTO, or with status 400 (Bad Request) if the
     *         factureIndividuel has already an ID
     * @throws URISyntaxException if the Location URI syntax is incorrect
     */
    @PostMapping("/facture-individuels/details")
    @Transactional
    public ResponseEntity<DataResponseFactureIndivDto> createFactureIndividuelle(
            @Valid @RequestBody FactureIndivAvecDetailDto factureIndivAvecDetailDto) throws URISyntaxException {
        log.debug("REST request to save FactureIndividuel with detail : {}", factureIndivAvecDetailDto);
        if (factureIndivAvecDetailDto.getFi().getId() != null) {
            throw new BadRequestAlertException("A new factureIndividuel cannot already have an ID", ENTITY_NAME,
                    "idexists");
        }

        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add(AUTHORIZATION_HEADER, bearerToken);

        List<DetailFactureIndivPrestaAvecLibelleDto> dfiplsDto = new ArrayList<DetailFactureIndivPrestaAvecLibelleDto>();
        DetailFactureIndivPrestaAvecLibelleDto dfiplDto = new DetailFactureIndivPrestaAvecLibelleDto();
        DataResponseFactureIndivDto response = new DataResponseFactureIndivDto();
        FactureIndividuelDTO result = new FactureIndividuelDTO();
        boolean validite = false;
        boolean temoin = false;

        List<PrestationChoisieDto> prestationsChoisies = factureIndivAvecDetailDto.getPrestationsChoisies();
        // List<PrestationChoisieDto> prestationsChoisiesAvecProduits =
        // factureIndivAvecDetailDto.getPrestationsChoisies();
        List<PrestationChoisieDto> prestationsChoisiesAvecProduits = new ArrayList<PrestationChoisieDto>();
        for (int i = 0; i < prestationsChoisies.size(); i++) {
            dfiplDto = new DetailFactureIndivPrestaAvecLibelleDto();
            dfiplDto.setMontant(prestationsChoisies.get(i).getMontant());
            dfiplDto.setMesure(prestationsChoisies.get(i).getMesure());
            dfiplDto.setPartAssureur(prestationsChoisies.get(i).getPartAssureur());
            dfiplDto.setPartClient(prestationsChoisies.get(i).getPartClient());
            dfiplDto.setPrestation(prestationsChoisies.get(i).getPrestation().getLibelle());
            dfiplDto.setQteNbreJour(prestationsChoisies.get(i).getQteNbreJour());
            dfiplDto.setTauxCouverture(prestationsChoisies.get(i).getTauxCouverture());
            dfiplsDto.add(dfiplDto);
            for (int j = 0; j < prestationsChoisies.get(i).getProduits().size(); j++) {
                temoin = true;
                if (prestationsChoisies.get(i).getProduits().get(j).getQuantiteStock() >= prestationsChoisies.get(i)
                        .getProduits().get(j).getQuantite()
                        && prestationsChoisies.get(i).getProduits().get(j).getEstIdentifiable()) {
                    for (int k = 0; k < prestationsChoisies.get(i).getProduits().get(j).getReferences().size(); k++) {
                        if (prestationsChoisies.get(i).getProduits().get(j).getReferences().get(k).equals("")
                                || prestationsChoisies.get(i).getProduits().get(j).getReferences().get(k) == null) {
                            throw new BadRequestAlertException("BAD_REFERENCE", ENTITY_NAME,
                                    "Vous devez renseigner les références du produit : "
                                            + prestationsChoisies.get(i).getProduits().get(j).getLibelleProduit());
                        } else {
                            // prestationsChoisiesAvecProduits.add(prestationsChoisies.get(i));
                        }
                    }
                } else if (prestationsChoisies.get(i).getProduits().get(j).getQuantiteStock() < prestationsChoisies
                        .get(i).getProduits().get(j).getQuantite()
                        && prestationsChoisies.get(i).getProduits().get(j).getEstIdentifiable()) {
                    throw new BadRequestAlertException("BAD_STOCK", ENTITY_NAME, "Le stock du produit : "
                            + prestationsChoisies.get(i).getProduits().get(j).getLibelleProduit() + " est épuisé.");
                } else if (!prestationsChoisies.get(i).getProduits().get(j).getEstIdentifiable()) {
                    // prestationsChoisiesAvecProduits.add(prestationsChoisies.get(i));
                }
                if (prestationsChoisies.get(i).getProduits() != null
                        && prestationsChoisies.get(i).getProduits().size() > 0) {
                    prestationsChoisiesAvecProduits.add(prestationsChoisies.get(i));
                }
            }
        }

        try {

            // Recherche du prestataire en fonction de l'id de la structure
            HttpEntity<StructureDTO> entityStructureDTO = new HttpEntity<StructureDTO>(headers);
            PrestataireDTO prestataire = new PrestataireDTO();
            ResponseEntity<PrestataireDTO> responseEntityPrestataire = restTemplate.exchange(
                    this.applicationProperties.getRestUrlAdmin() + "/api/prestataires/structure/"
                            + factureIndivAvecDetailDto.getFi().getPrestataireId(),
                    HttpMethod.GET, entityStructureDTO, PrestataireDTO.class);
            prestataire = responseEntityPrestataire.getBody();
            if (prestataire == null) {
                throw new BadRequestAlertException("PRESTATAIRE_INTROUVABLE", ENTITY_NAME, "Prestataire introuvable!");
            }
            factureIndivAvecDetailDto.getFi().setPrestataireId(prestataire.getId());

            // Recherche de l'assureur en fonction de l'id de la structure
            MutuelleDTO mutuelle = new MutuelleDTO();
            ResponseEntity<MutuelleDTO> responseEntityMutuelle = restTemplate.exchange(
                    this.applicationProperties.getRestUrlAdmin() + "/api/mutuelles/structure/"
                            + factureIndivAvecDetailDto.getFi().getAssureurId(),
                    HttpMethod.GET, entityStructureDTO, MutuelleDTO.class);
            mutuelle = responseEntityMutuelle.getBody();
            if (mutuelle == null) {
                throw new BadRequestAlertException("ASSUREUR_INTROUVABLE", ENTITY_NAME, "Assureur introuvable!");
            }
            factureIndivAvecDetailDto.getFi().setAssureurId(mutuelle.getId());

            log.debug("prestationsChoisiesAvecProduits.size() : {}", prestationsChoisiesAvecProduits.size());
            UserInfosDTO user = factureIndivAvecDetailDto.getUserInfos();
            SimpleDateFormat formater = null;
            Date aujourdhui = new Date();
            formater = new SimpleDateFormat("yyyy'-'MM'SD'dd'F'hhmmss");

            Instant currentDate = Instant.now();
            DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy - hh:mm")
                    .withZone(ZoneId.systemDefault());
            factureIndivAvecDetailDto.getFi().setNumero(formater.format(aujourdhui));
            factureIndivAvecDetailDto.getFi().setInsertDate(currentDate);
            factureIndivAvecDetailDto.getFi().setEtat(EtatFactureIndiv.IMPORTE);
            factureIndivAvecDetailDto.getFi().setNatureFacture(NatureFacture.PRESTATION);
            factureIndivAvecDetailDto.getFi().setInsertUserId(user.getId());
            factureIndivAvecDetailDto.getFi()
                    .setTypeBeneficiaireId(factureIndivAvecDetailDto.getInfosFacture().getTypeBeneficiaireId());
            // Mise à jour de la facture pour la génération du reçu
            try {
                String dateNaissance = "";
                if (factureIndivAvecDetailDto.getInfosFacture().getDateNaissance() != null
                        && !factureIndivAvecDetailDto.getInfosFacture().getDateNaissance().equals("")) {
                    dateNaissance = factureIndivAvecDetailDto.getInfosFacture().getDateNaissance()
                            .format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));
                }
                FactureIndivPdfDTO fipDTO = new FactureIndivPdfDTO(formater.format(aujourdhui),
                        DATE_TIME_FORMATTER.format(currentDate),
                        "" + factureIndivAvecDetailDto.getFi().getServiceTraitant(),
                        "" + factureIndivAvecDetailDto.getFi().getMedecinTraitant(),
                        // infos Etat CIvil Assure
                        "" + factureIndivAvecDetailDto.getFi().getTypePiece(),
                        "" + factureIndivAvecDetailDto.getFi().getNimeroPiece(),
                        "" + factureIndivAvecDetailDto.getInfosFacture().getNom(),
                        "" + factureIndivAvecDetailDto.getInfosFacture().getPrenom(), "" + dateNaissance,
                        "" + factureIndivAvecDetailDto.getInfosFacture().getLieuNaissance(),
                        "" + factureIndivAvecDetailDto.getInfosFacture().getGenre(),
                        "" + factureIndivAvecDetailDto.getInfosFacture().getAdresse(),
                        "" + factureIndivAvecDetailDto.getInfosFacture().getTelephone(),
                        // infos Assure
                        "" + factureIndivAvecDetailDto.getInfosFacture().getImmatriculation(),
                        "" + factureIndivAvecDetailDto.getInfosFacture().getCodeAssure(),
                        "" + factureIndivAvecDetailDto.getInfosFacture().getImmatriculation(),
                        "" + factureIndivAvecDetailDto.getInfosFacture().getRegime(),
                        "" + factureIndivAvecDetailDto.getInfosFacture().getStructureAffiliation(),
                        "" + factureIndivAvecDetailDto.getInfosFacture().getTypeBeneficiaire(),
                        "" + factureIndivAvecDetailDto.getInfosFacture().getDateDebutCotisation()
                                .format(DateTimeFormatter.ofPattern("dd/MM/yyyy")) + " - "
                                + factureIndivAvecDetailDto.getInfosFacture().getDateFinCotisation()
                                        .format(DateTimeFormatter.ofPattern("dd/MM/yyyy")),
                        // infos Accompagnant
                        "" + factureIndivAvecDetailDto.getFi().getAccompagnantNom(),
                        "" + factureIndivAvecDetailDto.getFi().getAccompagnantPrenom(),
                        "" + factureIndivAvecDetailDto.getFi().getAccompagnantTel(),
                        // Infos Point de prestatation
                        "" + factureIndivAvecDetailDto.getUserInfos().getCodeStructure(),
                        "" + factureIndivAvecDetailDto.getUserInfos().getLibelleStructure(),
                        // infos prestation
                        dfiplsDto,
                        // Infos Montant
                        factureIndivAvecDetailDto.getFi().getMontant(),
                        factureIndivAvecDetailDto.getFi().getTiersPayant(),
                        factureIndivAvecDetailDto.getFi().getTicketModerateur(),
                        user.getFirstName() + " " + user.getLastName());
                ObjectMapper mapper = new ObjectMapper();
                // mapper.disable(JsonParser.Feature.ALLOW_UNQUOTED_FIELD_NAMES);
                DataOjectDto doDTO = new DataOjectDto(fipDTO, "");
                factureIndivAvecDetailDto.getFi()
                        .setDataObject(mapper.writerWithDefaultPrettyPrinter().writeValueAsString(doDTO));
            } catch (Exception e) {
                // throw new BadRequestAlertException("ERREUR_PDF", ENTITY_NAME,
                // e.getMessage());
                throw new BadRequestAlertException("ERREUR_PDF", ENTITY_NAME,
                        "Erreur enregistrement les informations du pdf de la facture.");
                // throw new BadRequestAlertException("", ENTITY_NAME, "Echec, Mise à jour de la
                // facture pour la génération du reçu.");
            }
            result = factureIndividuelService.save(factureIndivAvecDetailDto.getFi());

            if (temoin) {
                // Request to return JSON format
                headers.setContentType(MediaType.APPLICATION_JSON);
                headers.add(AUTHORIZATION_HEADER, bearerToken);

                DataSortieStockFactureIndivDto dssfiDto = new DataSortieStockFactureIndivDto();
                dssfiDto.setPrestations(prestationsChoisiesAvecProduits);
                dssfiDto.setIdStructure(user.getIdStructure());
                dssfiDto.setIdUser(user.getId());
                dssfiDto.setIdFactureIndiv(result.getId());

                try {
                    HttpEntity<DataSortieStockFactureIndivDto> entityCriteres = new HttpEntity<DataSortieStockFactureIndivDto>(
                            dssfiDto, headers);
                    validite = restTemplate.postForObject(
                            this.applicationProperties.getRestUrlGestionStock() + "/api/sorties/facture-individuelle",
                            entityCriteres, Boolean.class);

                    if (!validite) {
                        factureIndividuelService.delete(result.getId());
                        response.setMsg("Echec, enregistrement de la facture.");
                        // throw new Exception("Echec, enregistrement de la facture.");
                    } else {
                        for (int i = 0; i < factureIndivAvecDetailDto.getDfi().size(); i++) {
                            factureIndivAvecDetailDto.getDfi().get(i).setFactureIndividuel(result);
                            detailFactureIndivPrestaService.save(factureIndivAvecDetailDto.getDfi().get(i));
                        }
                    }

                } catch (Exception e) {
                    factureIndividuelService.delete(result.getId());
                    response.setMsg("Echec, enregistrement de la facture.");
                    // throw new BadRequestAlertException("badgestionstock",ENTITY_NAME, "Echec mise
                    // à jour stock.");
                }
            } else {
                for (int i = 0; i < factureIndivAvecDetailDto.getDfi().size(); i++) {
                    factureIndivAvecDetailDto.getDfi().get(i).setFactureIndividuel(result);
                    detailFactureIndivPrestaService.save(factureIndivAvecDetailDto.getDfi().get(i));
                }
            }

        } catch (Exception e) {
            log.error("❌ Erreur lors de la création de la facture individuelle", e);
            throw new BadRequestAlertException("Echec, enregistrement de la facture.", ENTITY_NAME,
                    "Echec, enregistrement de la facture.");
        }

        response.setFacture(result);
        return ResponseEntity.created(new URI("/api/facture-individuels/details/" + response.getFacture().getId()))
                .headers(HeaderUtil.createEntityCreationAlert(ENTITY_NAME, response.getFacture().getId().toString()))
                .body(response);
    }

    /**
     * POST /facture-individuels/details/udms : Create a new factureIndividuel.
     *
     * @param factureIndivAvecDetailDto the factureIndividuelDTO to create
     * @return the ResponseEntity with status 201 (Created) and with body the new
     *         factureIndividuelDTO, or with status 400 (Bad Request) if the
     *         factureIndividuel has already an ID
     * @throws URISyntaxException if the Location URI syntax is incorrect
     */
    @PostMapping("/facture-individuels/details/udms")
    @Transactional
    public ResponseEntity<DataResponseFactureIndivDto> createFactureIndividuelleUDMS(
            @Valid @RequestBody FactureIndivAvecDetailDto factureIndivAvecDetailDto) throws URISyntaxException {
        log.debug("REST request to save FactureIndividuel UDMS with detail : {}", factureIndivAvecDetailDto);
        if (factureIndivAvecDetailDto.getFi().getId() != null) {
            throw new BadRequestAlertException("A new factureIndividuel cannot already have an ID", ENTITY_NAME,
                    "idexists");
        }

        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add(AUTHORIZATION_HEADER, bearerToken);

        List<DetailFactureIndivPrestaAvecLibelleDto> dfiplsDto = new ArrayList<DetailFactureIndivPrestaAvecLibelleDto>();
        DetailFactureIndivPrestaAvecLibelleDto dfiplDto = new DetailFactureIndivPrestaAvecLibelleDto();
        DataResponseFactureIndivDto response = new DataResponseFactureIndivDto();
        FactureIndividuelDTO result = new FactureIndividuelDTO();
        boolean validite = false;
        boolean temoin = false;

        List<PrestationChoisieDto> prestationsChoisies = factureIndivAvecDetailDto.getPrestationsChoisies();
        // List<PrestationChoisieDto> prestationsChoisiesAvecProduits =
        // factureIndivAvecDetailDto.getPrestationsChoisies();
        List<PrestationChoisieDto> prestationsChoisiesAvecProduits = new ArrayList<PrestationChoisieDto>();
        for (int i = 0; i < prestationsChoisies.size(); i++) {
            dfiplDto = new DetailFactureIndivPrestaAvecLibelleDto();
            dfiplDto.setMontant(prestationsChoisies.get(i).getMontant());
            dfiplDto.setMesure(prestationsChoisies.get(i).getMesure());
            dfiplDto.setPartAssureur(prestationsChoisies.get(i).getPartAssureur());
            dfiplDto.setPartClient(prestationsChoisies.get(i).getPartClient());
            dfiplDto.setPrestation(prestationsChoisies.get(i).getPrestation().getLibelle());
            dfiplDto.setQteNbreJour(prestationsChoisies.get(i).getQteNbreJour());
            dfiplDto.setTauxCouverture(prestationsChoisies.get(i).getTauxCouverture());
            dfiplsDto.add(dfiplDto);
            for (int j = 0; j < prestationsChoisies.get(i).getProduits().size(); j++) {
                temoin = true;
                if (prestationsChoisies.get(i).getProduits().get(j).getQuantiteStock() >= prestationsChoisies.get(i)
                        .getProduits().get(j).getQuantite()
                        && prestationsChoisies.get(i).getProduits().get(j).getEstIdentifiable()) {
                    for (int k = 0; k < prestationsChoisies.get(i).getProduits().get(j).getReferences().size(); k++) {
                        if (prestationsChoisies.get(i).getProduits().get(j).getReferences().get(k).equals("")
                                || prestationsChoisies.get(i).getProduits().get(j).getReferences().get(k) == null) {
                            throw new BadRequestAlertException("BAD_REFERENCE", ENTITY_NAME,
                                    "Vous devez renseigner les références du produit : "
                                            + prestationsChoisies.get(i).getProduits().get(j).getLibelleProduit());
                        } else {
                            // prestationsChoisiesAvecProduits.add(prestationsChoisies.get(i));
                        }
                    }
                } else if (prestationsChoisies.get(i).getProduits().get(j).getQuantiteStock() < prestationsChoisies
                        .get(i).getProduits().get(j).getQuantite()
                        && prestationsChoisies.get(i).getProduits().get(j).getEstIdentifiable()) {
                    throw new BadRequestAlertException("BAD_STOCK", ENTITY_NAME, "Le stock du produit : "
                            + prestationsChoisies.get(i).getProduits().get(j).getLibelleProduit() + " est épuisé.");
                } else if (!prestationsChoisies.get(i).getProduits().get(j).getEstIdentifiable()) {
                    // prestationsChoisiesAvecProduits.add(prestationsChoisies.get(i));
                }
                if (prestationsChoisies.get(i).getProduits() != null
                        && prestationsChoisies.get(i).getProduits().size() > 0) {
                    prestationsChoisiesAvecProduits.add(prestationsChoisies.get(i));
                }
            }
        }

        try {

            // Recherche du prestataire en fonction de l'id de la structure
            HttpEntity<StructureDTO> entityStructureDTO = new HttpEntity<StructureDTO>(headers);
            PrestataireDTO prestataire = new PrestataireDTO();
            ResponseEntity<PrestataireDTO> responseEntityPrestataire = restTemplate.exchange(
                    this.applicationProperties.getRestUrlAdmin() + "/api/prestataires/structure/"
                            + factureIndivAvecDetailDto.getFi().getPrestataireId(),
                    HttpMethod.GET, entityStructureDTO, PrestataireDTO.class);
            prestataire = responseEntityPrestataire.getBody();
            if (prestataire == null) {
                throw new BadRequestAlertException("PRESTATAIRE_INTROUVABLE", ENTITY_NAME, "Prestataire introuvable!");
            }
            factureIndivAvecDetailDto.getFi().setPrestataireId(prestataire.getId());

            // Recherche de l'assureur en fonction de l'id de la structure
            MutuelleDTO mutuelle = new MutuelleDTO();
            ResponseEntity<MutuelleDTO> responseEntityMutuelle = restTemplate.exchange(
                    this.applicationProperties.getRestUrlAdmin() + "/api/mutuelles/structure/"
                            + factureIndivAvecDetailDto.getFi().getAssureurId(),
                    HttpMethod.GET, entityStructureDTO, MutuelleDTO.class);
            mutuelle = responseEntityMutuelle.getBody();
            if (mutuelle == null) {
                throw new BadRequestAlertException("ASSUREUR_INTROUVABLE", ENTITY_NAME, "Assureur introuvable!");
            }
            factureIndivAvecDetailDto.getFi().setAssureurId(mutuelle.getId());

            log.debug("prestationsChoisiesAvecProduits.size() : {}", prestationsChoisiesAvecProduits.size());
            UserInfosDTO user = factureIndivAvecDetailDto.getUserInfos();
            SimpleDateFormat formater = null;
            Date aujourdhui = new Date();
            formater = new SimpleDateFormat("yyyy'-'MM'SD'dd'F'hhmmss");

            Instant currentDate = Instant.now();
            DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy - hh:mm")
                    .withZone(ZoneId.systemDefault());
            factureIndivAvecDetailDto.getFi().setNumero(formater.format(aujourdhui));
            factureIndivAvecDetailDto.getFi().setInsertDate(currentDate);
            factureIndivAvecDetailDto.getFi().setEtat(EtatFactureIndiv.GENERE);
            factureIndivAvecDetailDto.getFi().setNatureFacture(NatureFacture.PRESTATION);
            factureIndivAvecDetailDto.getFi().setInsertUserId(user.getId());
            factureIndivAvecDetailDto.getFi()
                    .setTypeBeneficiaireId(factureIndivAvecDetailDto.getInfosFacture().getTypeBeneficiaireId());
            // Mise à jour de la facture pour la génération du reçu
            try {
                String dateNaissance = "";
                if (factureIndivAvecDetailDto.getInfosFacture().getDateNaissance() != null
                        && !factureIndivAvecDetailDto.getInfosFacture().getDateNaissance().equals("")) {
                    dateNaissance = factureIndivAvecDetailDto.getInfosFacture().getDateNaissance()
                            .format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));
                }
                FactureIndivPdfDTO fipDTO = new FactureIndivPdfDTO(formater.format(aujourdhui),
                        DATE_TIME_FORMATTER.format(currentDate),
                        "" + factureIndivAvecDetailDto.getFi().getServiceTraitant(),
                        "" + factureIndivAvecDetailDto.getFi().getMedecinTraitant(),
                        // infos Etat CIvil Assure
                        "" + factureIndivAvecDetailDto.getFi().getTypePiece(),
                        "" + factureIndivAvecDetailDto.getFi().getNimeroPiece(),
                        "" + factureIndivAvecDetailDto.getInfosFacture().getNom(),
                        "" + factureIndivAvecDetailDto.getInfosFacture().getPrenom(), "" + dateNaissance,
                        "" + factureIndivAvecDetailDto.getInfosFacture().getLieuNaissance(),
                        "" + factureIndivAvecDetailDto.getInfosFacture().getGenre(),
                        "" + factureIndivAvecDetailDto.getInfosFacture().getAdresse(),
                        "" + factureIndivAvecDetailDto.getInfosFacture().getTelephone(),
                        // infos Assure
                        "" + factureIndivAvecDetailDto.getInfosFacture().getImmatriculation(),
                        "" + factureIndivAvecDetailDto.getInfosFacture().getCodeAssure(),
                        "" + factureIndivAvecDetailDto.getInfosFacture().getImmatriculation(),
                        "" + factureIndivAvecDetailDto.getInfosFacture().getRegime(),
                        "" + factureIndivAvecDetailDto.getInfosFacture().getStructureAffiliation(),
                        "" + factureIndivAvecDetailDto.getInfosFacture().getTypeBeneficiaire(),
                        "" + factureIndivAvecDetailDto.getInfosFacture().getDateDebutCotisation()
                                .format(DateTimeFormatter.ofPattern("dd/MM/yyyy")) + " - "
                                + factureIndivAvecDetailDto.getInfosFacture().getDateFinCotisation()
                                        .format(DateTimeFormatter.ofPattern("dd/MM/yyyy")),
                        // infos Accompagnant
                        "" + factureIndivAvecDetailDto.getFi().getAccompagnantNom(),
                        "" + factureIndivAvecDetailDto.getFi().getAccompagnantPrenom(),
                        "" + factureIndivAvecDetailDto.getFi().getAccompagnantTel(),
                        // Infos Point de prestatation
                        "" + factureIndivAvecDetailDto.getUserInfos().getCodeStructure(),
                        "" + factureIndivAvecDetailDto.getUserInfos().getLibelleStructure(),
                        // infos prestation
                        dfiplsDto,
                        // Infos Montant
                        factureIndivAvecDetailDto.getFi().getMontant(),
                        factureIndivAvecDetailDto.getFi().getTiersPayant(),
                        factureIndivAvecDetailDto.getFi().getTicketModerateur(),
                        user.getFirstName() + " " + user.getLastName());
                ObjectMapper mapper = new ObjectMapper();
                // mapper.disable(JsonParser.Feature.ALLOW_UNQUOTED_FIELD_NAMES);
                DataOjectDto doDTO = new DataOjectDto(fipDTO, "");
                factureIndivAvecDetailDto.getFi()
                        .setDataObject(mapper.writerWithDefaultPrettyPrinter().writeValueAsString(doDTO));
            } catch (Exception e) {
                // throw new BadRequestAlertException("ERREUR_PDF", ENTITY_NAME,
                // e.getMessage());
                throw new BadRequestAlertException("ERREUR_PDF", ENTITY_NAME,
                        "Erreur enregistrement les informations du pdf de la facture.");
                // throw new BadRequestAlertException("", ENTITY_NAME, "Echec, Mise à jour de la
                // facture pour la génération du reçu.");
            }
            result = factureIndividuelService.save(factureIndivAvecDetailDto.getFi());

            if (temoin) {
                // Request to return JSON format
                headers.setContentType(MediaType.APPLICATION_JSON);
                headers.add(AUTHORIZATION_HEADER, bearerToken);

                DataSortieStockFactureIndivDto dssfiDto = new DataSortieStockFactureIndivDto();
                dssfiDto.setPrestations(prestationsChoisiesAvecProduits);
                dssfiDto.setIdStructure(user.getIdStructure());
                dssfiDto.setIdUser(user.getId());
                dssfiDto.setIdFactureIndiv(result.getId());

                try {
                    HttpEntity<DataSortieStockFactureIndivDto> entityCriteres = new HttpEntity<DataSortieStockFactureIndivDto>(
                            dssfiDto, headers);
                    validite = restTemplate.postForObject(
                            this.applicationProperties.getRestUrlGestionStock() + "/api/sorties/facture-individuelle",
                            entityCriteres, Boolean.class);

                    if (!validite) {
                        factureIndividuelService.delete(result.getId());
                        response.setMsg("Echec, enregistrement de la facture.");
                        // throw new Exception("Echec, enregistrement de la facture.");
                    } else {
                        for (int i = 0; i < factureIndivAvecDetailDto.getDfi().size(); i++) {
                            factureIndivAvecDetailDto.getDfi().get(i).setFactureIndividuel(result);
                            detailFactureIndivPrestaService.save(factureIndivAvecDetailDto.getDfi().get(i));
                        }
                    }

                } catch (Exception e) {
                    factureIndividuelService.delete(result.getId());
                    response.setMsg("Echec, enregistrement de la facture.");
                    // throw new BadRequestAlertException("badgestionstock",ENTITY_NAME, "Echec mise
                    // à jour stock.");
                }
            } else {
                for (int i = 0; i < factureIndivAvecDetailDto.getDfi().size(); i++) {
                    factureIndivAvecDetailDto.getDfi().get(i).setFactureIndividuel(result);
                    detailFactureIndivPrestaService.save(factureIndivAvecDetailDto.getDfi().get(i));
                }
            }

        } catch (Exception e) {
            // throw new BadRequestAlertException("", ENTITY_NAME, e.toString());
            throw new BadRequestAlertException("Echec, enregistrement de la facture.", ENTITY_NAME,
                    "Echec, enregistrement de la facture.");
        }

        response.setFacture(result);
        return ResponseEntity.created(new URI("/api/facture-individuels/details/" + response.getFacture().getId()))
                .headers(HeaderUtil.createEntityCreationAlert(ENTITY_NAME, response.getFacture().getId().toString()))
                .body(response);
    }

    /**
     * GET /facture-individuels/recherche : get all the FactureIndivs By Structure
     * and typePiece.
     *
     * @param structureId,dateDebut,dateFin,pageable the pagination information
     * @return the ResponseEntity with status 200 (OK) and the list of FactureIndivs
     *         in body
     */
    @GetMapping("/facture-individuels/recherche")
    public ResponseEntity<FactureIndivMontantTotalDto> getFactureIndivssByStructureAndMotcles(
            Long structureId, String dateDebut, String dateFin,
            String codeAssure, String ina, String telAssure,
            String telAccompagnant, String typePiece, String piece,
            String assureur, String natureFacture, String etat,
            String serviceTraitant, Pageable pageable) {
        log.debug("REST request to get All of FactureIndivs By critères");
        // Enlever les espaces des critères de recherches
        dateDebut = dateDebut.trim();
        dateFin = dateFin.trim();
        codeAssure = codeAssure.trim();
        ina = ina.trim();
        telAssure = telAssure.trim();
        telAccompagnant = telAccompagnant.trim();
        typePiece = typePiece.trim();
        piece = piece.trim();
        assureur = assureur.trim();
        natureFacture = natureFacture.trim();
        etat = etat.trim();
        serviceTraitant = serviceTraitant.trim();

        List<InfosFactureIndivsWithAssureAndDetailsDto> factures = new ArrayList<InfosFactureIndivsWithAssureAndDetailsDto>();
        InfosFactureIndivsWithAssureAndDetailsDto facture = new InfosFactureIndivsWithAssureAndDetailsDto();

        Page<FactureIndividuelDTO> page = null;

        MontantsTotauxFactureIndivDto mntTotal = null;

        Instant dateDebutCotisation = Instant.now();
        Instant dateFinCotisation = Instant.now();

        if (!dateDebut.equals("")) {
            dateDebut = dateDebut + " 00:00:00";
            try {
                dateDebutCotisation = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateDebut).toInstant();
            } catch (ParseException e) {

            }
        } else {
            SimpleDateFormat formater = null;
            Date aujourdhui = new Date();
            formater = new SimpleDateFormat("yyyy-MM-dd 00:00:00");
            dateDebut = formater.format(aujourdhui);
            dateDebutCotisation = formatDate(dateDebut, "yyyy-MM-dd");
        }
        if (!dateFin.equals("")) {
            dateFin = dateFin + " 23:59:59";
            try {
                dateFinCotisation = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateFin).toInstant();
            } catch (ParseException e) {

            }
        } else {
            SimpleDateFormat formater = null;
            Date aujourdhui = new Date();
            formater = new SimpleDateFormat("yyyy-MM-dd 23:59:59");
            dateFin = formater.format(aujourdhui);
            dateFinCotisation = formatDate(dateFin, "yyyy-MM-dd HH:mm:ss");
        }

        // headers.setAccept(Arrays.asList(new MediaType[] { MediaType.APPLICATION_JSON
        // }));
        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        // Request to return JSON format
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add(AUTHORIZATION_HEADER, bearerToken);

        // Recherche de l'assureur en fonction de l'id de la structure
        if (!assureur.equals("")) {
            try {
                HttpEntity<StructureDTO> entityStructureDTO = new HttpEntity<StructureDTO>(headers);
                MutuelleDTO mutuelle = new MutuelleDTO();
                ResponseEntity<MutuelleDTO> responseEntityMutuelle = restTemplate.exchange(
                        this.applicationProperties.getRestUrlAdmin() + "/api/mutuelles/structure/" + assureur,
                        HttpMethod.GET, entityStructureDTO, MutuelleDTO.class);
                mutuelle = responseEntityMutuelle.getBody();
                assureur = "" + mutuelle.getId();
            } catch (Exception e) {
                throw new BadRequestAlertException("Facture introuvable.", ENTITY_NAME, "MUTUELLE_INTROUVABLE");
            }

        }

        InfosAssureRechercheFactureIndivDto[] infosassures = null;

        AssureurDto[] infosAssureurs = null;

        if (!typePiece.equals("") || !piece.equals("") || !ina.equals("") || !codeAssure.equals("")
                || !telAssure.equals("")) {
            CriteresRechercheFactureIndivDto criteres = new CriteresRechercheFactureIndivDto(typePiece, piece, ina,
                    codeAssure, telAssure);
            // Medicaments
            HttpEntity<CriteresRechercheFactureIndivDto> entityCriteres = new HttpEntity<CriteresRechercheFactureIndivDto>(
                    criteres, headers);
            infosassures = restTemplate.postForObject(
                    this.applicationProperties.getRestUrlGestam() + "/api/adhesions/recherche-infos-assure/criteres",
                    entityCriteres, InfosAssureRechercheFactureIndivDto[].class);
        }
        if (infosassures != null && infosassures.length > 0) {
            List<Long> idsPersonnePhysique = new ArrayList<Long>();
            for (int i = 0; i < infosassures.length; i++) {

                idsPersonnePhysique.add(infosassures[i].getId());
            }

            mntTotal = factureIndividuelService.getMntByStructureAndMotcles(structureId, dateDebutCotisation,
                    dateFinCotisation, null, !telAccompagnant.equals("") ? telAccompagnant : null,
                    !typePiece.equals("") ? typePiece : null, !piece.equals("") ? piece : null,
                    !assureur.equals("") ? Long.parseLong(assureur) : null,
                    !natureFacture.equals("") ? natureFacture : null, !etat.equals("") ? etat : null,
                    !serviceTraitant.equals("") ? serviceTraitant : null);

            page = factureIndividuelService.findByStructureAndMotcles(structureId, dateDebutCotisation,
                    dateFinCotisation, null, !telAccompagnant.equals("") ? telAccompagnant : null,
                    !typePiece.equals("") ? typePiece : null, !piece.equals("") ? piece : null,
                    !assureur.equals("") ? Long.parseLong(assureur) : null,
                    !natureFacture.equals("") ? natureFacture : null, !etat.equals("") ? etat : null,
                    !serviceTraitant.equals("") ? serviceTraitant : null, pageable);
            for (int i = 0; i < page.getContent().size(); i++) {
                for (int j = 0; j < infosassures.length; j++) {
                    facture = new InfosFactureIndivsWithAssureAndDetailsDto();
                    facture.setInfosAssure(infosassures[j]);
                    facture.setFacture(page.getContent().get(i));
                    factures.add(facture);
                    break;
                }
            }
        } else {
            mntTotal = factureIndividuelService.getMntByStructureAndMotcles(structureId, dateDebutCotisation,
                    dateFinCotisation, null, !telAccompagnant.equals("") ? telAccompagnant : null,
                    !typePiece.equals("") ? typePiece : null, !piece.equals("") ? piece : null,
                    !assureur.equals("") ? Long.parseLong(assureur) : null,
                    !natureFacture.equals("") ? natureFacture : null, !etat.equals("") ? etat : null,
                    !serviceTraitant.equals("") ? serviceTraitant : null);

            page = factureIndividuelService.findByStructureAndMotcles(structureId, dateDebutCotisation,
                    dateFinCotisation, null, !telAccompagnant.equals("") ? telAccompagnant : null,
                    !typePiece.equals("") ? typePiece : null, !piece.equals("") ? piece : null,
                    !assureur.equals("") ? Long.parseLong(assureur) : null,
                    !natureFacture.equals("") ? natureFacture : null, !etat.equals("") ? etat : null,
                    !serviceTraitant.equals("") ? serviceTraitant : null, pageable);

            log.debug("page.getContent().size()========>", "======" + page.getContent().size());
            if (page.getContent().size() > 0) {
                List<Long> idsAssureList = new ArrayList<Long>();
                String idsAssures = "";
                for (int i = 0; i < page.getContent().size(); i++) {
                    idsAssureList.add(page.getContent().get(i).getPersonnePhysiqueId());
                    if (idsAssures.equals("")) {
                        idsAssures = "" + page.getContent().get(i).getPersonnePhysiqueId();
                    } else {
                        idsAssures += "@" + page.getContent().get(i).getPersonnePhysiqueId();
                    }
                }
                Set<Long> setAssures = new HashSet<Long>();
                setAssures.addAll(idsAssureList);
                ArrayList<Long> distinctListAssures = new ArrayList<Long>(setAssures);
                for (int i = 0; i < distinctListAssures.size(); i++) {
                    if (idsAssures.equals("")) {
                        idsAssures = "" + distinctListAssures.get(i);
                    } else {
                        idsAssures += "@" + distinctListAssures.get(i);
                    }
                }

                List<Long> idsAssureur = new ArrayList<Long>();
                for (int i = 0; i < page.getContent().size(); i++) {
                    idsAssureur.add(page.getContent().get(i).getAssureurId());
                }
                Set<Long> setAssureurs = new HashSet<Long>();
                setAssureurs.addAll(idsAssureur);
                // ArrayList<Long> distinctListAssureurs = new ArrayList<Long>(setAssureurs);

                // Récupération des informations des bénéficiaires
                /*
                 * HttpEntity<InfosAssureRechercheFactureIndivDto[]> entityIdsAssure = new
                 * HttpEntity<InfosAssureRechercheFactureIndivDto[]>(
                 * headers);
                 * ResponseEntity<InfosAssureRechercheFactureIndivDto[]> response =
                 * restTemplate.exchange(
                 * this.applicationProperties.getRestUrlGestam() +
                 * "/api/adhesions/recherche-infos-assure/all/"
                 * + idsAssures, //
                 * HttpMethod.GET, entityIdsAssure,
                 * InfosAssureRechercheFactureIndivDto[].class);
                 * InfosAssureRechercheFactureIndivDto[] tabInfosAssures = response.getBody();
                 */

                // Récupération des informations de l'assureur
                /*
                 * HttpEntity<List<Long>> entityIdsAssureur = new
                 * HttpEntity<List<Long>>(distinctListAssureurs, headers);
                 * infosAssureurs = restTemplate.postForObject(
                 * this.applicationProperties.getRestUrlAdmin() + "/api/mutuelles/assureurs",
                 * entityIdsAssureur,
                 * AssureurDto[].class);
                 */

                // Compléter les informations
                InfosAssureRechercheFactureIndivDto infosAssureRechercheFactureIndivDto;
                FactureIndivPdfDTO factureIndivPdf = new FactureIndivPdfDTO();
                ObjectMapper mapper = new ObjectMapper();
                for (int i = 0; i < page.getContent().size(); i++) {
                    facture = new InfosFactureIndivsWithAssureAndDetailsDto();
                    facture.setFacture(page.getContent().get(i));
                    // Compléter les informations du bénéficiaire
                    try {
                        infosAssureRechercheFactureIndivDto = new InfosAssureRechercheFactureIndivDto();
                        factureIndivPdf = new FactureIndivPdfDTO();
                        JsonNode rootNode = mapper.readTree(facture.getFacture().getDataObject());
                        JsonNode fiPDFNode = rootNode.path("fiPDF");
                        factureIndivPdf = mapper.treeToValue(fiPDFNode, FactureIndivPdfDTO.class);
                        infosAssureRechercheFactureIndivDto
                                .setNom(new String(factureIndivPdf.getNomAssure().getBytes("ISO-8859-15"), "UTF-8"));
                        infosAssureRechercheFactureIndivDto.setPrenom(
                                new String(factureIndivPdf.getPrenomAssure().getBytes("ISO-8859-15"), "UTF-8"));
                        infosAssureRechercheFactureIndivDto
                                .setIna(new String(factureIndivPdf.getInaAssure().getBytes("ISO-8859-15"), "UTF-8"));
                        infosAssureRechercheFactureIndivDto.setCodeAssure(
                                new String(factureIndivPdf.getCodeAssure().getBytes("ISO-8859-15"), "UTF-8"));
                        facture.setInfosAssure(infosAssureRechercheFactureIndivDto);
                        facture.setAssureur(
                                new String(factureIndivPdf.getStructureAssurance().getBytes("ISO-8859-15"), "UTF-8"));
                    } catch (Exception e) {
                        // TODO: handle exception
                    }

                    /*
                     * for (int j = 0; j < tabInfosAssures.length; j++) {
                     * if (Long.compare(page.getContent().get(i).getPersonnePhysiqueId(),
                     * tabInfosAssures[j].getId()) == 0) {
                     * facture.setInfosAssure(tabInfosAssures[j]);
                     * break;
                     * }
                     * }
                     */
                    // Compléter les informations de l'assureur
                    /*
                     * for (int k = 0; k < infosAssureurs.length; k++) {
                     * if (Long.compare(page.getContent().get(i).getAssureurId(),
                     * infosAssureurs[k].getMutuelleId()) == 0) {
                     * facture.setAssureur(infosAssureurs[k].getLibelle());
                     * break;
                     * }
                     * }
                     */
                    factures.add(facture);
                }
            }
        }

        FactureIndivMontantTotalDto cmtDTO = new FactureIndivMontantTotalDto();
        cmtDTO.setMontantTotal(mntTotal);
        cmtDTO.setFactures(factures);
        headers = PaginationUtil.generatePaginationHttpHeaders(page, "/api/facture-individuels/recherche");
        headers.add("mntTotal", "" + mntTotal);
        return ResponseEntity.ok().headers(headers).body(cmtDTO);
    }

    /**
     * GET /facture-individuels : get all the factureIndividuels.
     *
     * @param pageable the pagination information
     * @return the ResponseEntity with status 200 (OK) and the list of
     *         factureIndividuels in body
     */
    @GetMapping("/facture-individuels/facture-globale")
    public ResponseEntity<List<FactureIndividuelDTO>> getAllFactureIndividuels(Pageable pageable,
            Long factureGlobaleId) {
        log.debug("REST request to get a page of FactureIndividuels");
        Page<FactureIndividuelDTO> page = factureIndividuelService.findAllByFactureGlobale(pageable, factureGlobaleId);

        // RECUPERER LES STRUCTURES CORRESPONDANTES
        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add(AUTHORIZATION_HEADER, bearerToken);

        HttpEntity<MutuelleDTO> requestEntityMutuelle = new HttpEntity<>(headers);
        HttpEntity<PrestataireDTO> requestEntityPrestataire = new HttpEntity<>(headers);
        HttpEntity<TypeBeneficiaireDTO> requestEntityTypeBeneficiaire = new HttpEntity<>(headers);
        HttpEntity<AdhesionDTO> requestEntityAdhesion = new HttpEntity<>(headers);
        PersonnePhysiqueDTO personnePhysiqueDTO;
        FactureIndivPdfDTO factureIndivPdf = new FactureIndivPdfDTO();
        ObjectMapper mapper = new ObjectMapper();
        for (FactureIndividuelDTO factureIndividuelDTO : page.getContent()) {
            try {
                personnePhysiqueDTO = new PersonnePhysiqueDTO();
                factureIndivPdf = new FactureIndivPdfDTO();
                JsonNode rootNode = mapper.readTree(factureIndividuelDTO.getDataObject());
                JsonNode fiPDFNode = rootNode.path("fiPDF");
                factureIndivPdf = mapper.treeToValue(fiPDFNode, FactureIndivPdfDTO.class);
                personnePhysiqueDTO.setNom(new String(factureIndivPdf.getNomAssure().getBytes("ISO-8859-15"), "UTF-8"));
                personnePhysiqueDTO
                        .setPrenom(new String(factureIndivPdf.getPrenomAssure().getBytes("ISO-8859-15"), "UTF-8"));
                personnePhysiqueDTO.setImmatriculation(
                        new String(factureIndivPdf.getInaAssure().getBytes("ISO-8859-15"), "UTF-8"));
                factureIndividuelDTO.setPersonnePhysique(personnePhysiqueDTO);
            } catch (Exception e) {
                // TODO: handle exception
            }
            MutuelleDTO assureur = new MutuelleDTO();
            try {
                ResponseEntity<MutuelleDTO> responseEntityAssureur = restTemplate.exchange(
                        applicationProperties.getRestUrlAdmin() + "/api/mutuelles/"
                                + factureIndividuelDTO.getAssureurId(),
                        HttpMethod.GET, requestEntityMutuelle, MutuelleDTO.class);
                assureur = responseEntityAssureur.getBody();
                factureIndividuelDTO.setAssureur(assureur);

                PrestataireDTO prestataire = new PrestataireDTO();
                ResponseEntity<PrestataireDTO> responseEntityPrestataire = restTemplate.exchange(
                        applicationProperties.getRestUrlAdmin() + "/api/prestataires/"
                                + factureIndividuelDTO.getPrestataireId(),
                        HttpMethod.GET, requestEntityPrestataire, PrestataireDTO.class);
                prestataire = responseEntityPrestataire.getBody();
                factureIndividuelDTO.setPrestataire(prestataire);

                if (factureIndividuelDTO.getEtat().equals(EtatFactureIndiv.ACCEPTE))
                    factureIndividuelDTO.setIsAccepted(true);
                else
                    factureIndividuelDTO.setIsAccepted(false);

            } catch (Exception e) {
                // TODO: handle exception
            }

            try {

                TypeBeneficiaireDTO typeBeneficiaire = new TypeBeneficiaireDTO();
                AdhesionDTO adhesion = new AdhesionDTO();

                if (factureIndividuelDTO.getTypeBeneficiaireId() != null) {
                    try {
                        ResponseEntity<TypeBeneficiaireDTO> responseEntityTypeBeneficiaire = restTemplate.exchange(
                                applicationProperties.getRestUrlGestUdam() + "/api/type-beneficiaires/"
                                        + factureIndividuelDTO.getTypeBeneficiaireId(),
                                HttpMethod.GET, requestEntityTypeBeneficiaire, TypeBeneficiaireDTO.class);
                        typeBeneficiaire = responseEntityTypeBeneficiaire.getBody();
                        factureIndividuelDTO.setTypeBeneficiaire(typeBeneficiaire);
                    } catch (Exception e) {
                        // TODO: handle exception
                    }

                }
                try {
                    ResponseEntity<AdhesionDTO> responseEntityAdhesion = restTemplate.exchange(
                            applicationProperties.getRestUrlGestUdam() + "/api/adhesions/personne-physique/"
                                    + factureIndividuelDTO.getPersonnePhysiqueId() + "/structure/"
                                    + assureur.getStructure().getId(),
                            HttpMethod.GET, requestEntityAdhesion, AdhesionDTO.class);
                    adhesion = responseEntityAdhesion.getBody();
                } catch (Exception e) {
                    // TODO: handle exception
                }

                factureIndividuelDTO.setAdhesion(adhesion);
            } catch (Exception e) {
                // TODO: handle exception
            }

        }

        headers = PaginationUtil.generatePaginationHttpHeaders(page, "/api/facture-individuels");
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * GET /facture-individuels : get all the factureIndividuels.
     *
     * @param pageable the pagination information
     * @return the ResponseEntity with status 200 (OK) and the list of
     *         factureIndividuels in body
     */
    @GetMapping("/facture-individuels/facture-globaleUdam")
    public ResponseEntity<List<FactureIndividuelDTO>> getAllFactureIndividuelsUdam(Pageable pageable,
            Long factureGlobaleId) {
        log.debug("REST request to get a page of FactureIndividuels");
        Page<FactureIndividuelDTO> page = factureIndividuelService.findAllByFactureGlobaleUdam(pageable,
                factureGlobaleId);

        // RECUPERER LES STRUCTURES CORRESPONDANTES
        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add(AUTHORIZATION_HEADER, bearerToken);

        HttpEntity<MutuelleDTO> requestEntityMutuelle = new HttpEntity<>(headers);
        HttpEntity<PrestataireDTO> requestEntityPrestataire = new HttpEntity<>(headers);
        HttpEntity<TypeBeneficiaireDTO> requestEntityTypeBeneficiaire = new HttpEntity<>(headers);
        HttpEntity<AdhesionDTO> requestEntityAdhesion = new HttpEntity<>(headers);
        PersonnePhysiqueDTO personnePhysiqueDTO;
        FactureIndivPdfDTO factureIndivPdf = new FactureIndivPdfDTO();
        ObjectMapper mapper = new ObjectMapper();
        for (FactureIndividuelDTO factureIndividuelDTO : page.getContent()) {
            try {
                personnePhysiqueDTO = new PersonnePhysiqueDTO();
                factureIndivPdf = new FactureIndivPdfDTO();
                JsonNode rootNode = mapper.readTree(factureIndividuelDTO.getDataObject());
                JsonNode fiPDFNode = rootNode.path("fiPDF");
                factureIndivPdf = mapper.treeToValue(fiPDFNode, FactureIndivPdfDTO.class);
                personnePhysiqueDTO.setNom(new String(factureIndivPdf.getNomAssure().getBytes("ISO-8859-15"), "UTF-8"));
                personnePhysiqueDTO
                        .setPrenom(new String(factureIndivPdf.getPrenomAssure().getBytes("ISO-8859-15"), "UTF-8"));
                personnePhysiqueDTO.setImmatriculation(
                        new String(factureIndivPdf.getInaAssure().getBytes("ISO-8859-15"), "UTF-8"));
                factureIndividuelDTO.setPersonnePhysique(personnePhysiqueDTO);
            } catch (Exception e) {
                // TODO: handle exception
            }
            MutuelleDTO assureur = new MutuelleDTO();
            try {
                ResponseEntity<MutuelleDTO> responseEntityAssureur = restTemplate.exchange(
                        applicationProperties.getRestUrlAdmin() + "/api/mutuelles/"
                                + factureIndividuelDTO.getAssureurId(),
                        HttpMethod.GET, requestEntityMutuelle, MutuelleDTO.class);
                assureur = responseEntityAssureur.getBody();
                factureIndividuelDTO.setAssureur(assureur);

                PrestataireDTO prestataire = new PrestataireDTO();
                ResponseEntity<PrestataireDTO> responseEntityPrestataire = restTemplate.exchange(
                        applicationProperties.getRestUrlAdmin() + "/api/prestataires/"
                                + factureIndividuelDTO.getPrestataireId(),
                        HttpMethod.GET, requestEntityPrestataire, PrestataireDTO.class);
                prestataire = responseEntityPrestataire.getBody();
                factureIndividuelDTO.setPrestataire(prestataire);

                if (factureIndividuelDTO.getEtat().equals(EtatFactureIndiv.ACCEPTE))
                    factureIndividuelDTO.setIsAccepted(true);
                else
                    factureIndividuelDTO.setIsAccepted(false);

            } catch (Exception e) {
                // TODO: handle exception
            }

            try {

                TypeBeneficiaireDTO typeBeneficiaire = new TypeBeneficiaireDTO();
                AdhesionDTO adhesion = new AdhesionDTO();

                if (factureIndividuelDTO.getTypeBeneficiaireId() != null) {
                    try {
                        ResponseEntity<TypeBeneficiaireDTO> responseEntityTypeBeneficiaire = restTemplate.exchange(
                                applicationProperties.getRestUrlGestUdam() + "/api/type-beneficiaires/"
                                        + factureIndividuelDTO.getTypeBeneficiaireId(),
                                HttpMethod.GET, requestEntityTypeBeneficiaire, TypeBeneficiaireDTO.class);
                        typeBeneficiaire = responseEntityTypeBeneficiaire.getBody();
                        factureIndividuelDTO.setTypeBeneficiaire(typeBeneficiaire);
                    } catch (Exception e) {
                        // TODO: handle exception
                    }

                }
                try {
                    ResponseEntity<AdhesionDTO> responseEntityAdhesion = restTemplate.exchange(
                            applicationProperties.getRestUrlGestam() + "/api/adhesions/personne-physique/"
                                    + factureIndividuelDTO.getPersonnePhysiqueId() + "/structure/"
                                    + assureur.getStructure().getId(),
                            HttpMethod.GET, requestEntityAdhesion, AdhesionDTO.class);
                    adhesion = responseEntityAdhesion.getBody();
                } catch (Exception e) {
                    // TODO: handle exception
                }

                factureIndividuelDTO.setAdhesion(adhesion);
            } catch (Exception e) {
                // TODO: handle exception
            }

        }

        headers = PaginationUtil.generatePaginationHttpHeaders(page, "/api/facture-individuels");
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    @RequestMapping(value = "/facture-individuels/rapport-facture-indiv", method = RequestMethod.GET, produces = "application/pdf")
    // @GetMapping("/facture-individuels/rapport-facture-indiv")
    public ResponseEntity<byte[]> genereFacture(Long id) {
        log.debug("REST request to genrate and display pdf: {}", id);
        String url = "";
        Optional<FactureIndividuelDTO> facture = factureIndividuelService.findOne(id);
        if (facture.isPresent()) {
            Instant dateEnregistrement = facture.get().getInsertDate();
            ObjectMapper mapper = new ObjectMapper();
            mapper.enable(JsonParser.Feature.ALLOW_UNQUOTED_FIELD_NAMES);
            try {

                JsonNode rootNode = mapper.readTree(facture.get().getDataObject());
                JsonNode fiPDFNode = rootNode.path("fiPDF");
                JsonNode urlNode = rootNode.path("url");
                FactureIndivPdfDTO obj = mapper.treeToValue(fiPDFNode, FactureIndivPdfDTO.class);
                url = mapper.treeToValue(urlNode, String.class);
                if (url == null || url.equals("")) {
                    String xmlFile = "src/main/resources/report/facture-indiv.xml";
                    JasperReport jreport = JasperCompileManager.compileReport(xmlFile);

                    JRBeanCollectionDataSource ds = new JRBeanCollectionDataSource(obj.getPrestations());
                    log.debug("datasource: {}", ds);

                    Map<String, Object> params = new HashMap<String, Object>();
                    params.put("datasource", ds);
                    params.put("FAC_PRESTATAIRE",
                            "Point de Facturation : " + String.valueOf(obj.getLibelleStructure()));
                    params.put("FAC_CAISSIER", "Agent Facturation : " + String.valueOf(obj.getAgentFacturation()));
                    params.put("FAC_MEDECIN_TRAITANT", "Médecin : " + String.valueOf(obj.getMedecinTraitant()));
                    params.put("FAC_SERVICE_TRAITANT", "Service : " + String.valueOf(obj.getServiceTraitant()));

                    params.put("FAC_REFERENCE", String.valueOf(obj.getNumFacture()));
                    params.put("FAC_DATE", String.valueOf(obj.getDateFacture()));

                    params.put("FAC_ASSUREUR", "Assureur : " + String.valueOf(obj.getStructureAssurance()));
                    params.put("FAC_REGIME",
                            "Régime : " + (String.valueOf(obj.getRegimeAssure()) != null
                                    ? String.valueOf(obj.getRegimeAssure())
                                    : "  "));
                    params.put("FAC_PERIODE_COUVERTURE",
                            "Période Couverture : " + String.valueOf(obj.getPeriodeCouverture()));

                    params.put("ADHER_CODE_ASSURE", "Code Assuré : " + String.valueOf(obj.getCodeAssure()));
                    params.put("ADHER_INA", "INA : " + String.valueOf(obj.getInaAssure()));
                    params.put("ADHER_TYPE_BENEFICIAIRE",
                            "Type bénéficiaire : " + String.valueOf(obj.getTypeBeneficiaire()));
                    params.put("ADHER_PIECE", String.valueOf(obj.getTypePieceAssure() + " : " + obj.getPieceAssure()));
                    params.put("ADHER_NOM", String.valueOf("Nom : " + obj.getNomAssure()));
                    params.put("ADHER_PRENOM", String.valueOf("Prénom : " + obj.getPrenomAssure()));
                    params.put("ADHER_TELEPHONE",
                            (String.valueOf(obj.getTelephoneAssure()) != null ? String.valueOf(obj.getTelephoneAssure())
                                    : "  "));
                    params.put("ADHER_ADR", String.valueOf("Adresse : " + obj.getAdresseAssure()));
                    params.put("ADHER_REG", String.valueOf("Régime d'affiliation : " + obj.getRegimeAssure()));
                    params.put("ADHER_MATR", String.valueOf("Matricule : " + obj.getMatriculeAssure()));
                    params.put("ADHER_SEXE", String.valueOf("Sexe : " + obj.getSexeAssure()));

                    // params.put("FAC_DATEPRES",String.valueOf("Date de la prestation :
                    // "+obj.getDateFacture()));
                    /*
                     * params.put("FAC_PATHOLOGIE",String.valueOf("Pathologie: "+obj.
                     * getCodePathologie()));
                     * params.put("FAC_PRESTATION",String.valueOf(obj.getLibellePrestation()));
                     */
                    params.put("FAC_MONTANT", String.valueOf(obj.getMontantFacture()));
                    params.put("FAC_TICKET_MODERATEUR", String.valueOf(obj.getTicketModerateur()));
                    params.put("FAC_TIERS_PAYANT", String.valueOf(obj.getTiersPayant()));
                    /*
                     * params.put("TAUXASSUREUR", String.valueOf(obj.getTauxAssureur()));
                     * params.put("TAUXCMU", String.valueOf(obj.getTauxCmu()));
                     * params.put("TAUXPATIENT", String.valueOf(obj.getTauxPatient()));
                     */

                    JasperPrint jprint = JasperFillManager.fillReport(jreport, params, new JREmptyDataSource());

                    // JasperExportManager.exportReportToPdfFile(jprint,
                    // "src/main/resources/report/table.pdf");
                    DateTimeFormatter DATE_TIME_FORMATTER_ANNEE = DateTimeFormatter.ofPattern("yyyy")
                            .withZone(ZoneId.systemDefault());
                    DateTimeFormatter DATE_TIME_FORMATTER_MOIS = DateTimeFormatter.ofPattern("MM")
                            .withZone(ZoneId.systemDefault());
                    File f = new File("/sitfac/" + obj.getCodeStructure() + "/facture-individuelles/"
                            + DATE_TIME_FORMATTER_ANNEE.format(dateEnregistrement) + "/"
                            + DATE_TIME_FORMATTER_MOIS.format(dateEnregistrement));
                    if (!f.exists()) {
                        f.mkdirs();
                    }
                    JasperExportManager.exportReportToPdfFile(jprint,
                            f.getPath() + "/" + facture.get().getId() + "-" + facture.get().getNumero() + ".pdf");
                    FileInputStream fileStream;
                    try {
                        fileStream = new FileInputStream(new File(
                                f.getPath() + "/" + facture.get().getId() + "-" + facture.get().getNumero() + ".pdf"));
                        byte[] contents = IOUtils.toByteArray(fileStream);
                        HttpHeaders headers = new HttpHeaders();
                        headers.setContentType(MediaType.parseMediaType("application/pdf"));
                        String filename = "facture.pdf";
                        headers.setContentDispositionFormData(filename, filename);
                        ResponseEntity<byte[]> response = new ResponseEntity<byte[]>(contents, headers, HttpStatus.OK);
                        // facture.get().setDataObject().
                        // ObjectMapper map = new ObjectMapper();
                        // mapper.disable(JsonParser.Feature.ALLOW_UNQUOTED_FIELD_NAMES);
                        DataOjectDto doDTO = new DataOjectDto(obj,
                                f.getPath() + "/" + facture.get().getId() + "-" + facture.get().getNumero() + ".pdf");
                        facture.get().setDataObject(mapper.writerWithDefaultPrettyPrinter().writeValueAsString(doDTO));
                        factureIndividuelService.save(facture.get());
                        return response;
                    } catch (FileNotFoundException e) {
                    } catch (IOException e) {

                    }
                } else {
                    // JasperExportManager.exportReportToPdfFile(jprint,
                    // f.getPath()+"/facture.pdf");
                    FileInputStream fileStream;
                    try {
                        log.debug("url: {}", url);
                        fileStream = new FileInputStream(new File(url));
                        byte[] contents = IOUtils.toByteArray(fileStream);
                        HttpHeaders headers = new HttpHeaders();
                        headers.setContentType(MediaType.parseMediaType("application/pdf"));
                        String filename = "facture.pdf";
                        headers.setContentDispositionFormData(filename, filename);
                        ResponseEntity<byte[]> response = new ResponseEntity<byte[]>(contents, headers, HttpStatus.OK);
                        return response;
                    } catch (FileNotFoundException e) {
                        // e.printStackTrace();
                    } catch (IOException e) {

                    }
                }
            } catch (Exception e) {
                // e.printStackTrace();
            }

        }
        return null;
    }

    /////////////////////////////////// recherche par numéro
    /////////////////////////////////// nd//////////////////////////////////////

    /**
     * GET /facture-individuels/numero/:numero : get the "id" factureGlobale.
     *
     * @param fromDate the id of the factureGlobaleDTO to retrieve
     * @return the ResponseEntity with status 200 (OK) and with body the
     *         factureGlobaleDTO, or with status 404 (Not Found)
     */
    @GetMapping("/facture-individuels/numero")
    public ResponseEntity<List<FactureIndividuel>> getFactureIndividuelByNumero(
            @RequestParam(value = "numero") String numero,
            @RequestParam(value = "etat") EtatFactureIndiv etat) {
        // log.debug("REST request to get FactureIndividuel : {}", id);

        log.debug("REST request to get FactureIndividuel by numero: {} and etat: {}", numero, etat);

        List<FactureIndividuel> optFactureIndividuel = factureIndividuelService.findByNumero(numero, etat);

        return ResponseEntity.ok().body(optFactureIndividuel);
    }

    private LocalDate formatLocalDate(String date, String format) {
        ZoneId zoneId = ZoneId.systemDefault();
        try {
            return new SimpleDateFormat(format).parse(date).toInstant().atZone(zoneId).toLocalDate();
        } catch (ParseException e) {
            return null;
        }
    }

    @GetMapping("/facture-individuels/multicritere")
    public ResponseEntity<List<FactureIndividuelDTO>> getFactureIndividuelByMulticritere(
            @RequestParam(value = "numero") String numero,
            @RequestParam(value = "localisation") Long localisation,
            @RequestParam(value = "typeStructure") Long typeStructure,
            @RequestParam(value = "datefacture") String datefacture,
            @RequestParam(value = "etat") EtatFactureIndiv etat,
            Pageable pageable) {
        log.debug("num : {}", numero);
        log.debug("date : {}", datefacture);

        Date aujourdhui = new Date();
        SimpleDateFormat formater = null;

        if (datefacture.equals("")) {
            formater = new SimpleDateFormat("yyyy-MM-dd");
            datefacture = formater.format(aujourdhui);
        }
        LocalDate dateDebutFG = formatLocalDate(datefacture, "yyyy-MM-dd");

        log.debug("date : {}", dateDebutFG);
        Page<FactureIndividuelDTO> page = factureIndividuelService.findByMulticritere(numero, localisation,
                typeStructure, dateDebutFG, etat, pageable);

        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(page,
                "/api/facture-individuels/multicritere");
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    ///////////////////////////////// fin///////////////////////////////////////////////////////////////

    @GetMapping("/facture-individuels/regenerees")
    public List<FactureIndividuelDTO> findFactureIndividuellesRegenerees(
            @RequestParam(value = "factureGlobaleId") Long factureGlobaleId,
            @RequestParam(value = "fromDate") @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate fromDate,
            @RequestParam(value = "toDate") @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate toDate) {
        log.debug("REST request to get a list of FactureIndividuels Regenerees : {}-{}-{}", factureGlobaleId, fromDate,
                toDate);

        Optional<FactureGlobaleDTO> factureGlobaleDTO = factureGlobaleService.findOne(factureGlobaleId);
        if (factureGlobaleDTO.isPresent()) {
            if (factureGlobaleDTO.get().getEtat() != EtatFactureGlobale.RECEPTIONNE) {
                throw new BadRequestAlertException("Facture Globale Dèjà Traitée", ENTITY_NAME, "notFound");
            }
        } else {
            throw new BadRequestAlertException("Facture Globale Introuvable", ENTITY_NAME, "notFound");
        }
        List<FactureIndividuelDTO> factureIndividuelDTOs = new ArrayList<FactureIndividuelDTO>();

        // Instant dateDebut = fromDate.atStartOfDay().toInstant(ZoneOffset.UTC);
        // Instant dateFin = toDate.atStartOfDay().toInstant(ZoneOffset.UTC);
        log.debug("factureGlobaleDTO.get().getTypeBeneficiaire()  : {}", factureGlobaleDTO.get().getTypeBeneficiaire());
        if (factureGlobaleDTO.get().getTypeBeneficiaire() == null) {
            log.debug("ByPrestataire : {}-{}-{}-{}", factureGlobaleDTO.get().getPrestataireId(),
                    factureGlobaleDTO.get().getAssureurId(), fromDate, toDate);
            factureIndividuelDTOs = factureIndividuelService.getFactureIndividuellesRegenereesByPrestataire(
                    factureGlobaleDTO.get().getPrestataireId(),
                    factureGlobaleDTO.get().getAssureurId(),
                    fromDate,
                    toDate);

        } else {
            log.debug("ByTypeBeneficiaire : {}-{}-{}-{}", factureGlobaleDTO.get().getPrestataireId(),
                    factureGlobaleDTO.get().getAssureurId(), fromDate, toDate);
            factureIndividuelDTOs = factureIndividuelService.findValidFacturesNotTraitedByTypeBeneficiaire(
                    factureGlobaleDTO.get().getTypeBeneficiaireId(),
                    factureGlobaleDTO.get().getPrestataireId(),
                    factureGlobaleDTO.get().getAssureurId(),
                    fromDate,
                    toDate);
        }

        return factureIndividuelDTOs;
    }

    /////////////////////// generation et correction de facture
    /////////////////////// UDAM////////////////////

    @GetMapping("/facture-individuels/regenereesUdam")
    public List<FactureIndividuelDTO> findFactureIndividuellesRegenereesUdam(
            @RequestParam(value = "factureGlobaleId") Long factureGlobaleId,
            @RequestParam(value = "fromDate") @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate fromDate,
            @RequestParam(value = "toDate") @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate toDate) {
        log.debug("REST request to get a list of FactureIndividuels Regenerees : {}-{}-{}", factureGlobaleId, fromDate,
                toDate);

        Optional<FactureGlobaleDTO> factureGlobaleDTO = factureGlobaleService.findOne(factureGlobaleId);
        if (factureGlobaleDTO.isPresent()) {
            if (factureGlobaleDTO.get().getEtat() != EtatFactureGlobale.RECEPTIONNE) {
                throw new BadRequestAlertException("Facture Globale Dèjà Traitée", ENTITY_NAME, "notFound");
            }
        } else {
            throw new BadRequestAlertException("Facture Globale Introuvable", ENTITY_NAME, "notFound");
        }
        List<FactureIndividuelDTO> factureIndividuelDTOs = new ArrayList<FactureIndividuelDTO>();

        // Instant dateDebut = fromDate.atStartOfDay().toInstant(ZoneOffset.UTC);
        // Instant dateFin = toDate.atStartOfDay().toInstant(ZoneOffset.UTC);
        log.debug("factureGlobaleDTO.get().getTypeBeneficiaire()  : {}", factureGlobaleDTO.get().getTypeBeneficiaire());
        if (factureGlobaleDTO.get().getTypeBeneficiaire() == null) {
            log.debug("ByPrestataire : {}-{}-{}-{}", factureGlobaleDTO.get().getPrestataireId(),
                    factureGlobaleDTO.get().getAssureurId(), fromDate, toDate);
            factureIndividuelDTOs = factureIndividuelService.getFactureIndividuellesRegenereesByPrestataireUdam(
                    factureGlobaleDTO.get().getPrestataireId(),
                    factureGlobaleDTO.get().getAssureurId(),
                    fromDate,
                    toDate);

        } else {
            log.debug("ByTypeBeneficiaire : {}-{}-{}-{}", factureGlobaleDTO.get().getPrestataireId(),
                    factureGlobaleDTO.get().getAssureurId(), fromDate, toDate);
            factureIndividuelDTOs = factureIndividuelService.findValidFacturesNotTraitedByTypeBeneficiaireUdam(
                    factureGlobaleDTO.get().getTypeBeneficiaireId(),
                    factureGlobaleDTO.get().getPrestataireId(),
                    factureGlobaleDTO.get().getAssureurId(),
                    fromDate,
                    toDate);
        }

        return factureIndividuelDTOs;
    }

    /**
     * POST
     * /facture-individuels/correctionUdam/:factureGlobaleId/:{factureIndivACorrigeId/:factureIndivCorrigeId
     *
     * @param factureGlobaleId
     * @return the ResponseEntity with status 200 (OK)
     */
    @PostMapping("/facture-individuels/correctionUdam/{factureGlobaleId}/{factureIndivACorrigeId}/{factureIndivCorrigeId}/{userInsert}")
    public ResponseEntity<FactureIndividuelDTO> correctionUdam(@PathVariable Long factureGlobaleId,
            @PathVariable Long factureIndivACorrigeId, @PathVariable Long factureIndivCorrigeId,
            @PathVariable Long userInsert) {
        log.debug("REST request to Corrige FactureIndividuel : {}-{}-{}", factureGlobaleId, factureIndivACorrigeId,
                factureIndivCorrigeId);

        // Vérification des informations de la facture Globale
        Optional<FactureGlobaleDTO> factureGlobaleDTO = factureGlobaleService.findOne(factureGlobaleId);
        if (factureGlobaleDTO.isPresent()) {
            if (factureGlobaleDTO.get().getEtat() != EtatFactureGlobale.RECEPTIONNE) {
                throw new BadRequestAlertException("Facture Globale Dèjà Traitée", ENTITY_NAME,
                        "Facture Globale Dèjà Traitée");
            }
        } else {
            throw new BadRequestAlertException("Facture Globale Introuvable", ENTITY_NAME,
                    "Facture Globale Introuvable");
        }
        // Vérification des informations de la facture individuelle à corriger
        Optional<FactureIndividuelDTO> factureIndividuelACorrigerDTO = factureIndividuelService
                .findOne(factureIndivACorrigeId);
        if (factureIndividuelACorrigerDTO.isPresent()) {
            if (factureIndividuelACorrigerDTO.get().getEtat() != EtatFactureIndiv.REJETE) {
                throw new BadRequestAlertException("Facture Individuelle A Corriger Doit Etre Rejetéé", ENTITY_NAME,
                        "Facture Individuelle A Corriger Doit Etre Rejetéé");
            }
        } else {
            throw new BadRequestAlertException("Facture Individuelle A Corriger Introuvable", ENTITY_NAME,
                    "Facture Individuelle A Corriger Introuvable");
        }

        // Vérification des informations de la facture individuelle corrigée
        Optional<FactureIndividuelDTO> factureIndividuelCorrigeDTO = factureIndividuelService
                .findOne(factureIndivCorrigeId);
        if (factureIndividuelCorrigeDTO.isPresent()) {
            if (factureIndividuelCorrigeDTO.get().getEtat() != EtatFactureIndiv.GENERE) {
                throw new BadRequestAlertException("Facture Individuelle Corrigée Doit Etre Rejetéé", ENTITY_NAME,
                        "Facture Individuelle Corrigée Doit Etre Rejetéé");
            }
        } else {
            throw new BadRequestAlertException("Facture Individuelle Corrigée Introuvable", ENTITY_NAME,
                    "Facture Individuelle Corrigée Introuvable");
        }
        // Mise à jour Facture Globale
        double montant = factureGlobaleDTO.get().getMontant() + factureIndividuelCorrigeDTO.get().getMontant();
        double tiersPayant = factureGlobaleDTO.get().getTiersPayant()
                + factureIndividuelCorrigeDTO.get().getTiersPayant();
        double ticketModerateur = factureGlobaleDTO.get().getTicketModerateur()
                + factureIndividuelCorrigeDTO.get().getTicketModerateur();
        factureGlobaleDTO.get().setMontant(montant);
        factureGlobaleDTO.get().setTiersPayant(tiersPayant);
        factureGlobaleDTO.get().setTicketModerateur(ticketModerateur);
        factureGlobaleService.save(factureGlobaleDTO.get());

        // Enregistrement au niveau de la table DetailFactureGlobal
        DetailFactureGlobalDTO detailFactureGlobalDTO = new DetailFactureGlobalDTO();
        detailFactureGlobalDTO.setFactureGlobaleId(factureGlobaleId);
        detailFactureGlobalDTO.setFactureIndividuelId(factureIndivCorrigeId);
        detailFactureGlobalService.save(detailFactureGlobalDTO);

        // Mise à jour de la facture à corriger
        factureIndividuelACorrigerDTO.get().setIsCorrected(true);
        factureIndividuelService.save(factureIndividuelACorrigerDTO.get());

        // Mise à jour de la facture corrigée
        // factureIndividuelCorrigeDTO.get().setIsCorrected(true);
        // factureIndividuelService.save(factureIndividuelCorrigeDTO.get());

        // Insertion dans la table correction
        CorrectionDTO correctionDTO = new CorrectionDTO();
        correctionDTO.setFactureGlobaleId(factureGlobaleId);
        correctionDTO.setFactureIndividuelId(factureIndivACorrigeId);
        correctionDTO.setNouvelleFactureIndivId(factureIndivCorrigeId);
        correctionDTO.setDateInsert(Instant.now());
        correctionDTO.setUserInsert(userInsert);
        correctionService.save(correctionDTO);

        return ResponseUtil.wrapOrNotFound(factureIndividuelCorrigeDTO);
    }

    ///////////////////////////////////// fin//////////////////////////////////

    /**
     * POST
     * /facture-individuels/correction/:factureGlobaleId/:{factureIndivACorrigeId/:factureIndivCorrigeId
     *
     * @param factureGlobaleId
     * @return the ResponseEntity with status 200 (OK)
     */
    @PostMapping("/facture-individuels/correction/{factureGlobaleId}/{factureIndivACorrigeId}/{factureIndivCorrigeId}/{userInsert}")
    public ResponseEntity<FactureIndividuelDTO> correction(@PathVariable Long factureGlobaleId,
            @PathVariable Long factureIndivACorrigeId, @PathVariable Long factureIndivCorrigeId,
            @PathVariable Long userInsert) {
        log.debug("REST request to Corrige FactureIndividuel : {}-{}-{}", factureGlobaleId, factureIndivACorrigeId,
                factureIndivCorrigeId);

        // Vérification des informations de la facture Globale
        Optional<FactureGlobaleDTO> factureGlobaleDTO = factureGlobaleService.findOne(factureGlobaleId);
        if (factureGlobaleDTO.isPresent()) {
            if (factureGlobaleDTO.get().getEtat() != EtatFactureGlobale.RECEPTIONNE) {
                throw new BadRequestAlertException("Facture Globale Dèjà Traitée", ENTITY_NAME,
                        "Facture Globale Dèjà Traitée");
            }
        } else {
            throw new BadRequestAlertException("Facture Globale Introuvable", ENTITY_NAME,
                    "Facture Globale Introuvable");
        }
        // Vérification des informations de la facture individuelle à corriger
        Optional<FactureIndividuelDTO> factureIndividuelACorrigerDTO = factureIndividuelService
                .findOne(factureIndivACorrigeId);
        if (factureIndividuelACorrigerDTO.isPresent()) {
            if (factureIndividuelACorrigerDTO.get().getEtat() != EtatFactureIndiv.REJETE) {
                throw new BadRequestAlertException("Facture Individuelle A Corriger Doit Etre Rejetéé", ENTITY_NAME,
                        "Facture Individuelle A Corriger Doit Etre Rejetéé");
            }
        } else {
            throw new BadRequestAlertException("Facture Individuelle A Corriger Introuvable", ENTITY_NAME,
                    "Facture Individuelle A Corriger Introuvable");
        }

        // Vérification des informations de la facture individuelle corrigée
        Optional<FactureIndividuelDTO> factureIndividuelCorrigeDTO = factureIndividuelService
                .findOne(factureIndivCorrigeId);
        if (factureIndividuelCorrigeDTO.isPresent()) {
            if (factureIndividuelCorrigeDTO.get().getEtat() != EtatFactureIndiv.GENERE) {
                throw new BadRequestAlertException("Facture Individuelle Corrigée Doit Etre Rejetéé", ENTITY_NAME,
                        "Facture Individuelle Corrigée Doit Etre Rejetéé");
            }
        } else {
            throw new BadRequestAlertException("Facture Individuelle Corrigée Introuvable", ENTITY_NAME,
                    "Facture Individuelle Corrigée Introuvable");
        }
        // Mise à jour Facture Globale
        double montant = factureGlobaleDTO.get().getMontant() + factureIndividuelCorrigeDTO.get().getMontant();
        double tiersPayant = factureGlobaleDTO.get().getTiersPayant()
                + factureIndividuelCorrigeDTO.get().getTiersPayant();
        double ticketModerateur = factureGlobaleDTO.get().getTicketModerateur()
                + factureIndividuelCorrigeDTO.get().getTicketModerateur();
        factureGlobaleDTO.get().setMontant(montant);
        factureGlobaleDTO.get().setTiersPayant(tiersPayant);
        factureGlobaleDTO.get().setTicketModerateur(ticketModerateur);
        factureGlobaleService.save(factureGlobaleDTO.get());

        // Enregistrement au niveau de la table DetailFactureGlobal
        DetailFactureGlobalDTO detailFactureGlobalDTO = new DetailFactureGlobalDTO();
        detailFactureGlobalDTO.setFactureGlobaleId(factureGlobaleId);
        detailFactureGlobalDTO.setFactureIndividuelId(factureIndivCorrigeId);
        detailFactureGlobalService.save(detailFactureGlobalDTO);

        // Mise à jour de la facture à corriger
        factureIndividuelACorrigerDTO.get().setIsCorrected(true);
        factureIndividuelService.save(factureIndividuelACorrigerDTO.get());

        // Mise à jour de la facture corrigée
        // factureIndividuelCorrigeDTO.get().setIsCorrected(true);
        // factureIndividuelService.save(factureIndividuelCorrigeDTO.get());

        // Insertion dans la table correction
        CorrectionDTO correctionDTO = new CorrectionDTO();
        correctionDTO.setFactureGlobaleId(factureGlobaleId);
        correctionDTO.setFactureIndividuelId(factureIndivACorrigeId);
        correctionDTO.setNouvelleFactureIndivId(factureIndivCorrigeId);
        correctionDTO.setDateInsert(Instant.now());
        correctionDTO.setUserInsert(userInsert);
        correctionService.save(correctionDTO);

        return ResponseUtil.wrapOrNotFound(factureIndividuelCorrigeDTO);
    }

    @GetMapping("/facture-individuels/prepare-facture-globales")
    public List<FactureGlobaleDTO> preprareFactureGlobalesByPrestataire(
            @RequestParam(value = "structureId") Long structureId,
            @RequestParam(value = "fromDate") @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate fromDate,
            @RequestParam(value = "toDate") @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate toDate,
            @RequestParam("typeFacture") TypeFactureGB typeFacture,
            @RequestParam("etat") EtatFactureIndiv etat) {
        log.debug("REST request to get a page of FactureIndividuels");

        // RECUPERER LA STRUCTURE CORRESPONDANTE
        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add(AUTHORIZATION_HEADER, bearerToken);
        HttpEntity<PrestataireDTO> requestEntityPrestataire = new HttpEntity<>(headers);
        PrestataireDTO prestataire = new PrestataireDTO();
        ResponseEntity<PrestataireDTO> responseEntityPrestataire = restTemplate.exchange(
                applicationProperties.getRestUrlAdmin() + "/api/prestataires/structure/" + structureId, HttpMethod.GET,
                requestEntityPrestataire, PrestataireDTO.class);
        prestataire = responseEntityPrestataire.getBody();

        log.debug(" prestataireID : " + prestataire.getId());

        List<FactureGlobaleDTO> listFactureGlobales = new ArrayList<FactureGlobaleDTO>();
        List<FactureGlobaleDTO> listFactureGlobalesWithObject = new ArrayList<FactureGlobaleDTO>();

        // Instant dateDebut = fromDate.atStartOfDay().toInstant(ZoneOffset.UTC);
        // Instant dateFin = toDate.atStartOfDay().toInstant(ZoneOffset.UTC);

        if (typeFacture == TypeFactureGB.GROUPE) {
            listFactureGlobales = factureIndividuelService.prepareValidFactureGlobalesByPrestataire(prestataire.getId(),
                    fromDate,
                    toDate);

        } else if (typeFacture == TypeFactureGB.ECLATE) {
            listFactureGlobales = factureIndividuelService
                    .prepareValidFactureGlobalesGroupByTypeBeneficiaire(prestataire.getId(), fromDate,
                            toDate);
        }
        HttpEntity<MutuelleDTO> requestEntityMutuelle = new HttpEntity<>(headers);
        HttpEntity<TypeBeneficiaireDTO> requestEntityTypeBeneficiaire = new HttpEntity<>(headers);

        for (FactureGlobaleDTO factureGlobaleDTO : listFactureGlobales) {

            log.debug(" ======ASSUREUR============= : " + factureGlobaleDTO.getAssureurId());
            log.debug(" ======PRESTATAIRE============= : " + factureGlobaleDTO.getPrestataireId());
            log.debug(" ======token============= : " + bearerToken);

            MutuelleDTO assureur = new MutuelleDTO();
            ResponseEntity<MutuelleDTO> responseEntityAssureur = restTemplate.exchange(
                    applicationProperties.getRestUrlAdmin() + "/api/mutuelles/" + factureGlobaleDTO.getAssureurId(),
                    HttpMethod.GET, requestEntityMutuelle, MutuelleDTO.class);
            assureur = responseEntityAssureur.getBody();
            factureGlobaleDTO.setAssureur(assureur);
            factureGlobaleDTO.setPrestataire(prestataire);
            factureGlobaleDTO.setDateDebut(fromDate);
            factureGlobaleDTO.setCodeDistrict(prestataire.getPyramideSanitaire().getCode());

            factureGlobaleDTO.setDateFin(toDate);
            log.debug(" ======factureGlobaleDTO.getTypeBeneficiaireId()============= : "
                    + factureGlobaleDTO.getTypeBeneficiaireId());

            if (factureGlobaleDTO.getTypeBeneficiaireId() != null) {
                TypeBeneficiaireDTO typeBeneficiaire = new TypeBeneficiaireDTO();
                try {
                    ResponseEntity<TypeBeneficiaireDTO> responseEntityTypeBeneficiaire = restTemplate.exchange(
                            applicationProperties.getRestUrlGestUdam() + "/api/type-beneficiaires/"
                                    + factureGlobaleDTO.getTypeBeneficiaireId(),
                            HttpMethod.GET, requestEntityTypeBeneficiaire, TypeBeneficiaireDTO.class);

                    typeBeneficiaire = responseEntityTypeBeneficiaire.getBody();
                    factureGlobaleDTO.setTypeBeneficiaire(typeBeneficiaire);
                    log.debug(" ======TBBBBBB============= : " + factureGlobaleDTO.getTypeBeneficiaire());
                    List<Long> listPatients = factureIndividuelService.findValidPatientsByTypeBeneficiaire(
                            typeBeneficiaire.getId(), factureGlobaleDTO.getPrestataireId(),
                            factureGlobaleDTO.getAssureurId(), fromDate,
                            toDate);
                    List<FactureIndividuelDTO> listFactureIndivs = factureIndividuelService
                            .findValidFacturesNotTraitedByTypeBeneficiaire(typeBeneficiaire.getId(),
                                    factureGlobaleDTO.getPrestataireId(), factureGlobaleDTO.getAssureurId(), fromDate,
                                    toDate);

                    factureGlobaleDTO.setNbrPatient(listPatients.size());
                    factureGlobaleDTO.setNbrFacturesIndiv(listFactureIndivs.size());
                    factureGlobaleDTO.setListFacturesIndivs(listFactureIndivs);
                } catch (Exception e) {
                    // TODO: handle exception
                }

            }

            listFactureGlobalesWithObject.add(factureGlobaleDTO);
        }

        return listFactureGlobalesWithObject;
    }

    @GetMapping("/facture-individuels/total-patient")
    public Long getTotalPatientByPrestaire(Long prestataireId, String dateDebut, String dateFin) {
        return factureIndividuelService.findTotalPatientByPrestataire(prestataireId);
    }

    @GetMapping("/facture-individuels/total-patient/filtre")
    public Long getTotalPatientByPrestaireAndFiltre(Long prestataireId, String mois, int trancheAgeDebut,
            int trancheAgeFin, Long typeStructureId, String assureurId, String typeBeneficiaireId) {
        mois = mois.trim();
        assureurId = assureurId.trim();
        typeBeneficiaireId = typeBeneficiaireId.trim();
        LocalDate dateMois = null;
        LocalDate dateDebutMois = null;
        LocalDate dateFinMois = null;
        if (!mois.equals("")) {
            dateMois = LocalDate.parse(mois);
            dateDebutMois = dateMois.withDayOfMonth(1);
            dateFinMois = dateMois.withDayOfMonth(dateMois.lengthOfMonth());
        }
        log.debug("====== DateDebutMois ============= : {}", dateDebutMois);
        log.debug("====== DateFinMois   ============= : {}", dateFinMois);
        Long assureurIdRecherche = null;
        Long typeBeneficiaireIdRecherche = null;
        if (!assureurId.equals("")) {
            assureurIdRecherche = Long.parseLong(assureurId);
        }
        if (!typeBeneficiaireId.equals("")) {
            typeBeneficiaireIdRecherche = Long.parseLong(typeBeneficiaireId);
        }
        List<Long> listPersonnePhysiqueId = factureIndividuelService.findListPatientByPrestataireAndFiltre(
                prestataireId, dateDebutMois, dateFinMois, assureurIdRecherche, typeBeneficiaireIdRecherche);
        String idsPersonnePhysique = "";
        for (int i = 0; i < listPersonnePhysiqueId.size(); i++) {
            if (idsPersonnePhysique.equals("")) {
                idsPersonnePhysique = "" + listPersonnePhysiqueId.get(i);
            } else {
                idsPersonnePhysique += "@" + listPersonnePhysiqueId.get(i);
            }
        }
        long nbreTotalPatient = 0;
        if (trancheAgeFin > 0) {
            try {
                RestTemplate restTemplate = new RestTemplate();
                HttpHeaders headers = new HttpHeaders();
                String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
                headers.setContentType(MediaType.APPLICATION_JSON);
                headers.add(AUTHORIZATION_HEADER, bearerToken);
                HttpEntity<Long> requestEntityPersonnePhysique = new HttpEntity<>(headers);
                ResponseEntity<Long> responseEntityFiltreAge = restTemplate.exchange(
                        applicationProperties.getRestUrlGestam() + "/api/personne-physiques/filtre/count"
                                + "?idsPersonnePhysique=" + idsPersonnePhysique + "&trancheDebut=" + trancheAgeDebut
                                + "&trancheFin=" + trancheAgeFin,
                        HttpMethod.GET, requestEntityPersonnePhysique, Long.class);
                nbreTotalPatient = responseEntityFiltreAge.getBody();

            } catch (Exception e) {

            }
        } else {
            nbreTotalPatient = listPersonnePhysiqueId.size();
        }

        return nbreTotalPatient;
        // return
        // factureIndividuelService.findTotalPatientByPrestataireAndFiltre(prestataireId,
        // dateDebutMois, dateFinMois, assureurIdRecherche,
        // typeBeneficiaireIdRecherche);
    }

    @GetMapping("/facture-individuels/total-patient-jour")
    public Long getTotalPatientByDayByPrestataire(Long prestataireId) {
        Instant currentDate = Instant.now();
        return factureIndividuelService.findTotalPatientByDayByPrestataire(prestataireId, currentDate);
    }

    @GetMapping("/facture-individuels/factures-prestataire")
    public List<FactureIndividuelDTO> getFactureIndividuelByPrestataire(Long prestataireId) {
        return factureIndividuelService.findAllFacturesByPrestataire(prestataireId);
    }

    @GetMapping("/facture-individuels/factures-prestataire/filtre")
    public InfosDashboardDto getFactureIndividuelByPrestataireFiltre(Long prestataireId, String mois,
            int trancheAgeDebut, int trancheAgeFin, Long typeStructureId, String assureurId,
            String typeBeneficiaireId) {
        mois = mois.trim();
        assureurId = assureurId.trim();
        typeBeneficiaireId = typeBeneficiaireId.trim();
        LocalDate dateMois = null;
        LocalDate dateDebutMois = null;
        LocalDate dateFinMois = null;
        if (!mois.equals("")) {
            dateMois = LocalDate.parse(mois);
            dateDebutMois = dateMois.withDayOfMonth(1);
            dateFinMois = dateMois.withDayOfMonth(dateMois.lengthOfMonth());
        }
        log.debug("====== DateDebutMois ============= : {}", dateDebutMois);
        log.debug("====== DateFinMois   ============= : {}", dateFinMois);
        Long assureurIdRecherche = null;
        Long typeBeneficiaireIdRecherche = null;
        if (!assureurId.equals("")) {
            assureurIdRecherche = Long.parseLong(assureurId);
        }
        if (!typeBeneficiaireId.equals("")) {
            typeBeneficiaireIdRecherche = Long.parseLong(typeBeneficiaireId);
        }
        List<InfosFactureIndividuelleFiltreDto> infosFactureIndividuelleFiltreDtos = factureIndividuelService
                .findAllFacturesByPrestataireFiltre(prestataireId, dateDebutMois, dateFinMois, assureurIdRecherche,
                        typeBeneficiaireIdRecherche);
        Long nbreJour = factureIndividuelService.findNbreJour(prestataireId, dateDebutMois, dateFinMois,
                assureurIdRecherche, typeBeneficiaireIdRecherche);
        log.debug("====== infosFactureIndividuelleFiltreDtos.size()   ============= : {}",
                infosFactureIndividuelleFiltreDtos.size());
        InfosDashboardDto infosDashboardDto = new InfosDashboardDto();
        String idsPersonnePhysique = "";
        List<Long> idAssureurs = new ArrayList<Long>();
        for (int i = 0; i < infosFactureIndividuelleFiltreDtos.size(); i++) {
            idAssureurs.add(infosFactureIndividuelleFiltreDtos.get(i).getAssureurId());
            if (idsPersonnePhysique.equals("")) {
                idsPersonnePhysique = "" + infosFactureIndividuelleFiltreDtos.get(i).getPersonnePhysiqueId();
            } else {
                idsPersonnePhysique += "@" + infosFactureIndividuelleFiltreDtos.get(i).getPersonnePhysiqueId();
            }
        }
        List<InfosFactureIndividuelleFiltreDto> filtreInfosFactureIndividuelleFiltreDtos = new ArrayList<InfosFactureIndividuelleFiltreDto>();
        List<InfosFactureIndividuelleFiltreDto> lastInfosFactureIndividuelleFiltreDtos = new ArrayList<InfosFactureIndividuelleFiltreDto>();
        InfosPersonnePhysiqueDto[] infosPersonnePhysiques = null;

        long nbreFactureEnvoyee = 0;
        long nbreFactureEnTraitement = 0;
        long nbreFactureReglee = 0;
        long nbreFacture = 0;
        long moyenneFactureParPatient = 0;
        long nbrePatient = 0;
        long nbreMoyenPatient = 0;

        double montantTotal = 0;
        double montantMoyen = 0;
        if (!idsPersonnePhysique.equals("")) {
            // try {
            RestTemplate restTemplate = new RestTemplate();
            HttpHeaders headers = new HttpHeaders();
            String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.add(AUTHORIZATION_HEADER, bearerToken);
            HttpEntity<Long[]> requestEntityPersonnePhysique = new HttpEntity<>(headers);
            ResponseEntity<InfosPersonnePhysiqueDto[]> responseEntityFiltreAge = restTemplate.exchange(
                    applicationProperties.getRestUrlGestam() + "/api/personne-physiques/filtre/infos"
                            + "?idsPersonnePhysique=" + idsPersonnePhysique + "&trancheDebut=" + trancheAgeDebut
                            + "&trancheFin=" + trancheAgeFin,
                    HttpMethod.GET, requestEntityPersonnePhysique, InfosPersonnePhysiqueDto[].class);

            infosPersonnePhysiques = responseEntityFiltreAge.getBody();

            List<Long> factureIndivIds = new ArrayList<Long>();

            for (int i = 0; i < infosFactureIndividuelleFiltreDtos.size(); i++) {
                for (int j = 0; j < infosPersonnePhysiques.length; j++) {
                    if (Long.compare(infosFactureIndividuelleFiltreDtos.get(i).getPersonnePhysiqueId(),
                            infosPersonnePhysiques[j].getId()) == 0) {
                        infosFactureIndividuelleFiltreDtos.get(i).setNom(infosPersonnePhysiques[j].getNom());
                        infosFactureIndividuelleFiltreDtos.get(i).setPrenom(infosPersonnePhysiques[j].getPrenom());
                        filtreInfosFactureIndividuelleFiltreDtos.add(infosFactureIndividuelleFiltreDtos.get(i));
                        factureIndivIds.add(infosFactureIndividuelleFiltreDtos.get(i).getId());
                        if (infosFactureIndividuelleFiltreDtos.get(i).getMontant() != null) {
                            montantTotal += infosFactureIndividuelleFiltreDtos.get(i).getMontant();
                        }

                        /*
                         * if (infosFactureIndividuelleFiltreDtos.get(i).getEtat() ==
                         * EtatFactureIndiv.ENVOYE) {
                         * nbreFactureEnvoyee++;
                         * }
                         * if (infosFactureIndividuelleFiltreDtos.get(i).getEtat() ==
                         * EtatFactureIndiv.ACCEPTE) {
                         * nbreFactureEnTraitement++;
                         * }
                         *
                         * if (infosFactureIndividuelleFiltreDtos.get(i).getEtat() ==
                         * EtatFactureIndiv.TRAITE ||
                         * infosFactureIndividuelleFiltreDtos.get(i).getEtat() ==
                         * EtatFactureIndiv.REJETE ||
                         * infosFactureIndividuelleFiltreDtos.get(i).getEtat() ==
                         * EtatFactureIndiv.ANNULE ) {
                         * nbreFactureReglee++;
                         * }
                         */
                    }
                }
            }

            // Récupération de la liste des facture globales
            List<DetailFactureGlobalDTO> detailFactureGlobalDTOs = detailFactureGlobalService
                    .findAllFactureGlobalesByFactureIndivs(factureIndivIds);
            for (int i = 0; i < detailFactureGlobalDTOs.size(); i++) {
                if (detailFactureGlobalDTOs.get(i).getFactureGlobale().getEtat() == EtatFactureGlobale.ENVOYE) {
                    nbreFactureEnvoyee++;
                }
                if (detailFactureGlobalDTOs.get(i).getFactureGlobale().getEtat() == EtatFactureGlobale.ACCEPTE
                        || detailFactureGlobalDTOs.get(i).getFactureGlobale()
                                .getEtat() == EtatFactureGlobale.RECEPTIONNE) {
                    nbreFactureEnTraitement++;
                }

                if (detailFactureGlobalDTOs.get(i).getFactureGlobale().getEtat() == EtatFactureGlobale.TRAITE
                        || detailFactureGlobalDTOs.get(i).getFactureGlobale().getEtat() == EtatFactureGlobale.REJETE
                        || detailFactureGlobalDTOs.get(i).getFactureGlobale().getEtat() == EtatFactureGlobale.REGLE) {
                    nbreFactureReglee++;
                }
            }
            // log.debug("====== filtreInfosFactureIndividuelleFiltreDtos.size()
            // ============= : {}", filtreInfosFactureIndividuelleFiltreDtos.size());
            nbreFacture = Long.valueOf(filtreInfosFactureIndividuelleFiltreDtos.size());
            montantMoyen = Math.round(montantTotal / nbreFacture);
            nbrePatient = Long.valueOf(infosPersonnePhysiques.length);
            nbreMoyenPatient = nbrePatient / nbreJour;
            moyenneFactureParPatient = nbreFacture / filtreInfosFactureIndividuelleFiltreDtos.size();
            infosDashboardDto.setMontantTotal(montantTotal);
            infosDashboardDto.setMontantMoyen(montantMoyen);
            infosDashboardDto.setNbreFactureEnvoyee(nbreFactureEnvoyee);
            infosDashboardDto.setNbreFactureEnTraitement(nbreFactureEnTraitement);
            infosDashboardDto.setNbreFactureReglee(nbreFactureReglee);

            infosDashboardDto.setNbrePatient(nbrePatient);
            infosDashboardDto.setNbreMoyenPatient(nbreMoyenPatient);

            infosDashboardDto.setNbreFacture(nbreFacture);
            infosDashboardDto.setMoyenneFactureParPatient(moyenneFactureParPatient);

            // Récupération des informations de l'assureur
            AssureurDto[] infosAssureurs = null;
            Set<Long> setAssureurs = new HashSet<Long>();
            setAssureurs.addAll(idAssureurs);
            ArrayList<Long> distinctListAssureurs = new ArrayList<Long>(setAssureurs);
            HttpEntity<List<Long>> entityIdsAssureur = new HttpEntity<List<Long>>(distinctListAssureurs, headers);
            infosAssureurs = restTemplate.postForObject(
                    this.applicationProperties.getRestUrlAdmin() + "/api/mutuelles/assureurs", entityIdsAssureur,
                    AssureurDto[].class);

            // Récupérer les 20 dernières factures
            int nbre = 20;
            if (filtreInfosFactureIndividuelleFiltreDtos.size() < 20) {
                nbre = filtreInfosFactureIndividuelleFiltreDtos.size();
            }

            log.debug("====== infosAssureurs.size()   ============= : {}", infosAssureurs.length);

            for (int i = 0; i < nbre; i++) {
                for (int j = 0; j < infosAssureurs.length; j++) {
                    if (Long.compare(filtreInfosFactureIndividuelleFiltreDtos.get(i).getAssureurId(),
                            infosAssureurs[j].getMutuelleId()) == 0) {
                        // log.debug("====== AssureurId() ============= : {}",
                        // filtreInfosFactureIndividuelleFiltreDtos.get(i).getAssureurId());
                        // log.debug("====== MutuelleId() ============= : {}",
                        // infosAssureurs[j].getMutuelleId());
                        filtreInfosFactureIndividuelleFiltreDtos.get(i).setAssureur(infosAssureurs[j].getLibelle());
                        lastInfosFactureIndividuelleFiltreDtos.add(filtreInfosFactureIndividuelleFiltreDtos.get(i));

                    }
                }

            }
            infosDashboardDto.setLastFactures(lastInfosFactureIndividuelleFiltreDtos);

            /*
             * } catch(Exception e) {
             *
             * }
             */
        } else {

        }

        return infosDashboardDto;
    }

    @GetMapping("/facture-individuels/factures-prestataire-udam/filtre")
    public InfosDashboardDto getFactureIndividuelByPrestataireUdamFiltre(Long prestataireId, String mois,
            int trancheAgeDebut, int trancheAgeFin, Long typeStructureId, String assureurId,
            String typeBeneficiaireId) {
        mois = mois.trim();
        assureurId = assureurId.trim();
        typeBeneficiaireId = typeBeneficiaireId.trim();
        LocalDate dateMois = null;
        LocalDate dateDebutMois = null;
        List<PersonnePhysiqueDTO> personnePhysiqueDTOs = new ArrayList<>();
        ObjectMapper mapper = new ObjectMapper();
        int listPatients = 0;
        PersonnePhysiqueDTO personnePhysiqueDTO;
        FactureIndivPdfDTO factureIndivPdf = new FactureIndivPdfDTO();
        LocalDate dateFinMois = null;
        if (!mois.equals("")) {
            dateMois = LocalDate.parse(mois);
            dateDebutMois = dateMois.withDayOfMonth(1);
            dateFinMois = dateMois.withDayOfMonth(dateMois.lengthOfMonth());
        }
        log.debug("====== DateDebutMois111 ============= : {}", dateDebutMois);
        log.debug("====== DateFinMois111   ============= : {}", dateFinMois);
        Long assureurIdRecherche = null;
        Long typeBeneficiaireIdRecherche = null;
        if (!assureurId.equals("")) {
            assureurIdRecherche = Long.parseLong(assureurId);
        }
        if (!typeBeneficiaireId.equals("")) {
            typeBeneficiaireIdRecherche = Long.parseLong(typeBeneficiaireId);
        }

        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add(AUTHORIZATION_HEADER, bearerToken);
        HttpEntity<Long[]> requestEntityPersonnePhysique = new HttpEntity<>(headers);

        List<InfosFactureIndividuelleFiltreDto> infosFactureIndividuelleFiltreDtos = factureIndividuelService
                .findAllFacturesByPrestataireFiltre(prestataireId, dateDebutMois, dateFinMois, assureurIdRecherche,
                        typeBeneficiaireIdRecherche);
        Long nbreJour = factureIndividuelService.findNbreJour(prestataireId, dateDebutMois, dateFinMois,
                assureurIdRecherche, typeBeneficiaireIdRecherche);
        log.debug("====== nbreJour111============= : {}",
                nbreJour);
        log.debug("====== infosFactureIndividuelleFiltreDtos.size()111 ============= : {}",
                infosFactureIndividuelleFiltreDtos.size());
        InfosDashboardDto infosDashboardDto = new InfosDashboardDto();
        // String idsPersonnePhysique = "";
        List<Long> idAssureurs = new ArrayList<Long>();

        if (infosFactureIndividuelleFiltreDtos.size() != 0) {
            for (int i = 0; i < infosFactureIndividuelleFiltreDtos.size(); i++) {
                idAssureurs.add(infosFactureIndividuelleFiltreDtos.get(i).getAssureurId());
                try {
                    personnePhysiqueDTO = new PersonnePhysiqueDTO();
                    factureIndivPdf = new FactureIndivPdfDTO();
                    JsonNode rootNode = mapper.readTree(infosFactureIndividuelleFiltreDtos.get(i).getDataObject());
                    JsonNode fiPDFNode = rootNode.path("fiPDF");
                    factureIndivPdf = mapper.treeToValue(fiPDFNode, FactureIndivPdfDTO.class);
                    personnePhysiqueDTO
                            .setNom(new String(factureIndivPdf.getNomAssure().getBytes("ISO-8859-15"), "UTF-8"));
                    personnePhysiqueDTO
                            .setPrenom(new String(factureIndivPdf.getPrenomAssure().getBytes("ISO-8859-15"), "UTF-8"));
                    personnePhysiqueDTO.setImmatriculation(
                            new String(factureIndivPdf.getInaAssure().getBytes("ISO-8859-15"), "UTF-8"));
                    infosFactureIndividuelleFiltreDtos.get(i).setPersonnePhysiqueId(personnePhysiqueDTO.getId());
                    personnePhysiqueDTOs.add(personnePhysiqueDTO);
                } catch (Exception e) {
                    // TODO: handle exception
                }
            }
            Set<String> uniqueNames = new HashSet<>();

            for (PersonnePhysiqueDTO personne : personnePhysiqueDTOs) {
                String fullName = personne.getNom() + " " + personne.getPrenom() + " " + personne.getImmatriculation();
                if (uniqueNames.contains(fullName)) {

                    System.out.println("Nom et prénom répétés: " + fullName);
                } else {

                    uniqueNames.add(fullName);
                    listPatients++;
                    System.out.println("uniqueNames: " + uniqueNames);
                }
            }

            List<InfosFactureIndividuelleFiltreDto> filtreInfosFactureIndividuelleFiltreDtos = new ArrayList<InfosFactureIndividuelleFiltreDto>();
            List<InfosFactureIndividuelleFiltreDto> lastInfosFactureIndividuelleFiltreDtos = new ArrayList<InfosFactureIndividuelleFiltreDto>();
            // InfosPersonnePhysiqueDto[] infosPersonnePhysiques = null;

            long nbreFactureEnvoyee = 0;
            long nbreFactureEnTraitement = 0;
            long nbreFactureReglee = 0;
            long nbreFacture = 0;
            long moyenneFactureParPatient = 0;
            long nbrePatient = 0;
            long nbreMoyenPatient = 0;

            double montantTotal = 0;
            double montantMoyen = 0;
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.add(AUTHORIZATION_HEADER, bearerToken);

            List<Long> factureIndivIds = new ArrayList<Long>();

            for (int i = 0; i < infosFactureIndividuelleFiltreDtos.size(); i++) {
                filtreInfosFactureIndividuelleFiltreDtos.add(infosFactureIndividuelleFiltreDtos.get(i));
                factureIndivIds.add(infosFactureIndividuelleFiltreDtos.get(i).getId());
                if (infosFactureIndividuelleFiltreDtos.get(i).getMontant() != null) {
                    montantTotal += infosFactureIndividuelleFiltreDtos.get(i).getMontant();
                }

            }

            // Récupération de la liste des facture globales
            List<DetailFactureGlobalDTO> detailFactureGlobalDTOs = detailFactureGlobalService
                    .findAllFactureGlobalesByFactureIndivs(factureIndivIds);
            for (int i = 0; i < detailFactureGlobalDTOs.size(); i++) {
                if (detailFactureGlobalDTOs.get(i).getFactureGlobale().getEtat() == EtatFactureGlobale.ENVOYE) {
                    nbreFactureEnvoyee++;
                }
                if (detailFactureGlobalDTOs.get(i).getFactureGlobale().getEtat() == EtatFactureGlobale.ACCEPTE
                        || detailFactureGlobalDTOs.get(i).getFactureGlobale()
                                .getEtat() == EtatFactureGlobale.RECEPTIONNE) {
                    nbreFactureEnTraitement++;
                }

                if (detailFactureGlobalDTOs.get(i).getFactureGlobale().getEtat() == EtatFactureGlobale.TRAITE
                        || detailFactureGlobalDTOs.get(i).getFactureGlobale().getEtat() == EtatFactureGlobale.REJETE
                        || detailFactureGlobalDTOs.get(i).getFactureGlobale().getEtat() == EtatFactureGlobale.REGLE) {
                    nbreFactureReglee++;
                }
            }

            nbreFacture = Long.valueOf(filtreInfosFactureIndividuelleFiltreDtos.size());
            montantMoyen = Math.round(montantTotal / nbreFacture);
            // nbrePatient = Long.valueOf(infosPersonnePhysiques.length);
            nbrePatient = listPatients;
            nbreMoyenPatient = nbrePatient / nbreJour;
            moyenneFactureParPatient = nbreFacture / filtreInfosFactureIndividuelleFiltreDtos.size();
            infosDashboardDto.setMontantTotal(montantTotal);
            infosDashboardDto.setMontantMoyen(montantMoyen);
            infosDashboardDto.setNbreFactureEnvoyee(nbreFactureEnvoyee);
            infosDashboardDto.setNbreFactureEnTraitement(nbreFactureEnTraitement);
            infosDashboardDto.setNbreFactureReglee(nbreFactureReglee);

            infosDashboardDto.setNbrePatient(nbrePatient);
            infosDashboardDto.setNbreMoyenPatient(nbreMoyenPatient);

            infosDashboardDto.setNbreFacture(nbreFacture);
            infosDashboardDto.setMoyenneFactureParPatient(moyenneFactureParPatient);

            // Récupération des informations de l'assureur
            AssureurDto[] infosAssureurs = null;
            Set<Long> setAssureurs = new HashSet<Long>();
            setAssureurs.addAll(idAssureurs);
            ArrayList<Long> distinctListAssureurs = new ArrayList<Long>(setAssureurs);
            HttpEntity<List<Long>> entityIdsAssureur = new HttpEntity<List<Long>>(distinctListAssureurs, headers);
            infosAssureurs = restTemplate.postForObject(
                    this.applicationProperties.getRestUrlAdmin() + "/api/mutuelles/assureurs", entityIdsAssureur,
                    AssureurDto[].class);

            // Récupérer les 20 dernières factures
            int nbre = 20;
            if (filtreInfosFactureIndividuelleFiltreDtos.size() < 20) {
                nbre = filtreInfosFactureIndividuelleFiltreDtos.size();
            }

            log.debug("====== infosAssureurs.size()1111  ============= : {}", infosAssureurs.length);

            for (int i = 0; i < nbre; i++) {
                for (int j = 0; j < infosAssureurs.length; j++) {
                    if (Long.compare(filtreInfosFactureIndividuelleFiltreDtos.get(i).getAssureurId(),
                            infosAssureurs[j].getMutuelleId()) == 0) {

                        filtreInfosFactureIndividuelleFiltreDtos.get(i).setAssureur(infosAssureurs[j].getLibelle());
                        lastInfosFactureIndividuelleFiltreDtos.add(filtreInfosFactureIndividuelleFiltreDtos.get(i));

                    }
                }

            }
            infosDashboardDto.setLastFactures(lastInfosFactureIndividuelleFiltreDtos);
        } else {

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
            // nbrePatient = Long.valueOf(infosPersonnePhysiques.length);
            nbrePatient = 0;
            nbreMoyenPatient = 0;
            moyenneFactureParPatient = 0;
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

    /*
     * @GetMapping("/facture-individuels/factures-prestataire-udam/filtre")
     * public InfosDashboardDto getFactureIndividuelByPrestataireUdamFiltre(Long
     * prestataireId, String mois,
     * int trancheAgeDebut, int trancheAgeFin, Long typeStructureId, String
     * assureurId,
     * String typeBeneficiaireId) {
     * mois = mois.trim();
     * assureurId = assureurId.trim();
     * typeBeneficiaireId = typeBeneficiaireId.trim();
     * LocalDate dateMois = null;
     * LocalDate dateDebutMois = null;
     * LocalDate dateFinMois = null;
     * if (!mois.equals("")) {
     * dateMois = LocalDate.parse(mois);
     * dateDebutMois = dateMois.withDayOfMonth(1);
     * dateFinMois = dateMois.withDayOfMonth(dateMois.lengthOfMonth());
     * }
     * log.debug("====== DateDebutMois ============= : {}", dateDebutMois);
     * log.debug("====== DateFinMois   ============= : {}", dateFinMois);
     * Long assureurIdRecherche = null;
     * Long typeBeneficiaireIdRecherche = null;
     * if (!assureurId.equals("")) {
     * assureurIdRecherche = Long.parseLong(assureurId);
     * }
     * if (!typeBeneficiaireId.equals("")) {
     * typeBeneficiaireIdRecherche = Long.parseLong(typeBeneficiaireId);
     * }
     * List<InfosFactureIndividuelleFiltreDto> infosFactureIndividuelleFiltreDtos =
     * factureIndividuelService
     * .findAllFacturesByPrestataireFiltre(prestataireId, dateDebutMois,
     * dateFinMois, assureurIdRecherche,
     * typeBeneficiaireIdRecherche);
     * Long nbreJour = factureIndividuelService.findNbreJour(prestataireId,
     * dateDebutMois, dateFinMois,
     * assureurIdRecherche, typeBeneficiaireIdRecherche);
     * log.
     * debug("====== infosFactureIndividuelleFiltreDtos.size()   ============= : {}"
     * ,
     * infosFactureIndividuelleFiltreDtos.size());
     * InfosDashboardDto infosDashboardDto = new InfosDashboardDto();
     * String idsPersonnePhysique = "";
     * List<Long> idAssureurs = new ArrayList<Long>();
     * for (int i = 0; i < infosFactureIndividuelleFiltreDtos.size(); i++) {
     * idAssureurs.add(infosFactureIndividuelleFiltreDtos.get(i).getAssureurId());
     * if (idsPersonnePhysique.equals("")) {
     * idsPersonnePhysique = "" +
     * infosFactureIndividuelleFiltreDtos.get(i).getPersonnePhysiqueId();
     * } else {
     * idsPersonnePhysique += "@" +
     * infosFactureIndividuelleFiltreDtos.get(i).getPersonnePhysiqueId();
     * }
     * }
     * List<InfosFactureIndividuelleFiltreDto>
     * filtreInfosFactureIndividuelleFiltreDtos = new
     * ArrayList<InfosFactureIndividuelleFiltreDto>();
     * List<InfosFactureIndividuelleFiltreDto>
     * lastInfosFactureIndividuelleFiltreDtos = new
     * ArrayList<InfosFactureIndividuelleFiltreDto>();
     * InfosPersonnePhysiqueDto[] infosPersonnePhysiques = null;
     * 
     * long nbreFactureEnvoyee = 0;
     * long nbreFactureEnTraitement = 0;
     * long nbreFactureReglee = 0;
     * long nbreFacture = 0;
     * long moyenneFactureParPatient = 0;
     * long nbrePatient = 0;
     * long nbreMoyenPatient = 0;
     * 
     * double montantTotal = 0;
     * double montantMoyen = 0;
     * if (!idsPersonnePhysique.equals("")) {
     * // try {
     * RestTemplate restTemplate = new RestTemplate();
     * HttpHeaders headers = new HttpHeaders();
     * String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
     * headers.setContentType(MediaType.APPLICATION_JSON);
     * headers.add(AUTHORIZATION_HEADER, bearerToken);
     * HttpEntity<Long[]> requestEntityPersonnePhysique = new HttpEntity<>(headers);
     * ResponseEntity<InfosPersonnePhysiqueDto[]> responseEntityFiltreAge =
     * restTemplate.exchange(
     * applicationProperties.getRestUrlGestUdam() +
     * "/api/personne-physiques/filtre/infos"
     * + "?idsPersonnePhysique=" + idsPersonnePhysique + "&trancheDebut=" +
     * trancheAgeDebut
     * + "&trancheFin=" + trancheAgeFin,
     * HttpMethod.GET, requestEntityPersonnePhysique,
     * InfosPersonnePhysiqueDto[].class);
     * 
     * infosPersonnePhysiques = responseEntityFiltreAge.getBody();
     * 
     * List<Long> factureIndivIds = new ArrayList<Long>();
     * 
     * for (int i = 0; i < infosFactureIndividuelleFiltreDtos.size(); i++) {
     * for (int j = 0; j < infosPersonnePhysiques.length; j++) {
     * if
     * (Long.compare(infosFactureIndividuelleFiltreDtos.get(i).getPersonnePhysiqueId
     * (),
     * infosPersonnePhysiques[j].getId()) == 0) {
     * infosFactureIndividuelleFiltreDtos.get(i).setNom(infosPersonnePhysiques[j].
     * getNom());
     * infosFactureIndividuelleFiltreDtos.get(i).setPrenom(infosPersonnePhysiques[j]
     * .getPrenom());
     * filtreInfosFactureIndividuelleFiltreDtos.add(
     * infosFactureIndividuelleFiltreDtos.get(i));
     * factureIndivIds.add(infosFactureIndividuelleFiltreDtos.get(i).getId());
     * if (infosFactureIndividuelleFiltreDtos.get(i).getMontant() != null) {
     * montantTotal += infosFactureIndividuelleFiltreDtos.get(i).getMontant();
     * }
     * 
     * /*
     * if (infosFactureIndividuelleFiltreDtos.get(i).getEtat() ==
     * EtatFactureIndiv.ENVOYE) {
     * nbreFactureEnvoyee++;
     * }
     * if (infosFactureIndividuelleFiltreDtos.get(i).getEtat() ==
     * EtatFactureIndiv.ACCEPTE) {
     * nbreFactureEnTraitement++;
     * }
     *
     * if (infosFactureIndividuelleFiltreDtos.get(i).getEtat() ==
     * EtatFactureIndiv.TRAITE ||
     * infosFactureIndividuelleFiltreDtos.get(i).getEtat() ==
     * EtatFactureIndiv.REJETE ||
     * infosFactureIndividuelleFiltreDtos.get(i).getEtat() ==
     * EtatFactureIndiv.ANNULE ) {
     * nbreFactureReglee++;
     * }
     */
    /*
     * }
     * }
     * }
     * 
     * // Récupération de la liste des facture globales
     * List<DetailFactureGlobalDTO> detailFactureGlobalDTOs =
     * detailFactureGlobalService
     * .findAllFactureGlobalesByFactureIndivs(factureIndivIds);
     * for (int i = 0; i < detailFactureGlobalDTOs.size(); i++) {
     * if (detailFactureGlobalDTOs.get(i).getFactureGlobale().getEtat() ==
     * EtatFactureGlobale.ENVOYE) {
     * nbreFactureEnvoyee++;
     * }
     * if (detailFactureGlobalDTOs.get(i).getFactureGlobale().getEtat() ==
     * EtatFactureGlobale.ACCEPTE
     * || detailFactureGlobalDTOs.get(i).getFactureGlobale()
     * .getEtat() == EtatFactureGlobale.RECEPTIONNE) {
     * nbreFactureEnTraitement++;
     * }
     * 
     * if (detailFactureGlobalDTOs.get(i).getFactureGlobale().getEtat() ==
     * EtatFactureGlobale.TRAITE
     * || detailFactureGlobalDTOs.get(i).getFactureGlobale().getEtat() ==
     * EtatFactureGlobale.REJETE
     * || detailFactureGlobalDTOs.get(i).getFactureGlobale().getEtat() ==
     * EtatFactureGlobale.REGLE) {
     * nbreFactureReglee++;
     * }
     * }
     * // log.debug("====== filtreInfosFactureIndividuelleFiltreDtos.size()
     * // ============= : {}", filtreInfosFactureIndividuelleFiltreDtos.size());
     * nbreFacture = Long.valueOf(filtreInfosFactureIndividuelleFiltreDtos.size());
     * montantMoyen = Math.round(montantTotal / nbreFacture);
     * nbrePatient = Long.valueOf(infosPersonnePhysiques.length);
     * nbreMoyenPatient = nbrePatient / nbreJour;
     * moyenneFactureParPatient = nbreFacture /
     * filtreInfosFactureIndividuelleFiltreDtos.size();
     * infosDashboardDto.setMontantTotal(montantTotal);
     * infosDashboardDto.setMontantMoyen(montantMoyen);
     * infosDashboardDto.setNbreFactureEnvoyee(nbreFactureEnvoyee);
     * infosDashboardDto.setNbreFactureEnTraitement(nbreFactureEnTraitement);
     * infosDashboardDto.setNbreFactureReglee(nbreFactureReglee);
     * 
     * infosDashboardDto.setNbrePatient(nbrePatient);
     * infosDashboardDto.setNbreMoyenPatient(nbreMoyenPatient);
     * 
     * infosDashboardDto.setNbreFacture(nbreFacture);
     * infosDashboardDto.setMoyenneFactureParPatient(moyenneFactureParPatient);
     * 
     * // Récupération des informations de l'assureur
     * AssureurDto[] infosAssureurs = null;
     * Set<Long> setAssureurs = new HashSet<Long>();
     * setAssureurs.addAll(idAssureurs);
     * ArrayList<Long> distinctListAssureurs = new ArrayList<Long>(setAssureurs);
     * HttpEntity<List<Long>> entityIdsAssureur = new
     * HttpEntity<List<Long>>(distinctListAssureurs, headers);
     * infosAssureurs = restTemplate.postForObject(
     * this.applicationProperties.getRestUrlAdmin() + "/api/mutuelles/assureurs",
     * entityIdsAssureur,
     * AssureurDto[].class);
     * 
     * // Récupérer les 20 dernières factures
     * int nbre = 20;
     * if (filtreInfosFactureIndividuelleFiltreDtos.size() < 20) {
     * nbre = filtreInfosFactureIndividuelleFiltreDtos.size();
     * }
     * 
     * log.debug("====== infosAssureurs.size()   ============= : {}",
     * infosAssureurs.length);
     * 
     * for (int i = 0; i < nbre; i++) {
     * for (int j = 0; j < infosAssureurs.length; j++) {
     * if
     * (Long.compare(filtreInfosFactureIndividuelleFiltreDtos.get(i).getAssureurId()
     * ,
     * infosAssureurs[j].getMutuelleId()) == 0) {
     * // log.debug("====== AssureurId() ============= : {}",
     * // filtreInfosFactureIndividuelleFiltreDtos.get(i).getAssureurId());
     * // log.debug("====== MutuelleId() ============= : {}",
     * // infosAssureurs[j].getMutuelleId());
     * filtreInfosFactureIndividuelleFiltreDtos.get(i).setAssureur(infosAssureurs[j]
     * .getLibelle());
     * lastInfosFactureIndividuelleFiltreDtos.add(
     * filtreInfosFactureIndividuelleFiltreDtos.get(i));
     * 
     * }
     * }
     * 
     * }
     * infosDashboardDto.setLastFactures(lastInfosFactureIndividuelleFiltreDtos);
     * 
     * /*
     * } catch(Exception e) {
     *
     * }
     */
    /*
     * } else {
     * 
     * }
     * 
     * return infosDashboardDto;
     * }
     */

    @GetMapping("/facture-individuels/factures-prestataire/count")
    public Long getCountFactureIndividuelByPrestataire(Long prestataireId) {
        return factureIndividuelService.countAllFacturesByPrestataire(prestataireId);
    }

    @GetMapping("/facture-individuels/last-prestation")
    public ResponseEntity<List<FactureIndividuelDTO>> getLastFactureIndivByPrestataire(
            @RequestParam(value = "prestataireId") Long prestataireId, Pageable pageable) {
        log.debug("REST request to get a page of factureIndiv by prestataire ", prestataireId);
        Pageable pageable2 = PageRequest.of(0, 20);
        Page<FactureIndividuelDTO> page = factureIndividuelService.findLastFactureIndivByPrestataire(prestataireId,
                pageable2);

        // RECUPERER LES STRUCTURES CORRESPONDANTES
        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers1 = new HttpHeaders();
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        headers1.setContentType(MediaType.APPLICATION_JSON);
        headers1.add(AUTHORIZATION_HEADER, bearerToken);

        HttpEntity<MutuelleDTO> requestEntityMutuelle = new HttpEntity<>(headers1);
        HttpEntity<PrestataireDTO> requestEntityPrestataire = new HttpEntity<>(headers1);
        HttpEntity<TypeBeneficiaireDTO> requestEntityTypeBeneficiaire = new HttpEntity<>(headers1);
        HttpEntity<AdhesionDTO> requestEntityAdhesion = new HttpEntity<>(headers1);

        for (FactureIndividuelDTO factureIndividuelDTO : page.getContent()) {
            MutuelleDTO assureur = new MutuelleDTO();
            try {
                ResponseEntity<MutuelleDTO> responseEntityAssureur = restTemplate.exchange(
                        applicationProperties.getRestUrlAdmin() + "/api/mutuelles/"
                                + factureIndividuelDTO.getAssureurId(),
                        HttpMethod.GET, requestEntityMutuelle, MutuelleDTO.class);
                assureur = responseEntityAssureur.getBody();
                factureIndividuelDTO.setAssureur(assureur);

                PrestataireDTO prestataire = new PrestataireDTO();
                ResponseEntity<PrestataireDTO> responseEntityPrestataire = restTemplate.exchange(
                        applicationProperties.getRestUrlAdmin() + "/api/prestataires/"
                                + factureIndividuelDTO.getPrestataireId(),
                        HttpMethod.GET, requestEntityPrestataire, PrestataireDTO.class);
                prestataire = responseEntityPrestataire.getBody();
                factureIndividuelDTO.setPrestataire(prestataire);

            } catch (Exception e) {
                // TODO: handle exception
            }

            try {

                TypeBeneficiaireDTO typeBeneficiaire = new TypeBeneficiaireDTO();
                AdhesionDTO adhesion = new AdhesionDTO();

                if (factureIndividuelDTO.getTypeBeneficiaireId() != null) {

                    ResponseEntity<TypeBeneficiaireDTO> responseEntityTypeBeneficiaire = restTemplate.exchange(
                            applicationProperties.getRestUrlGestam() + "/api/type-beneficiaires/"
                                    + factureIndividuelDTO.getTypeBeneficiaireId(),
                            HttpMethod.GET, requestEntityTypeBeneficiaire, TypeBeneficiaireDTO.class);
                    typeBeneficiaire = responseEntityTypeBeneficiaire.getBody();
                    factureIndividuelDTO.setTypeBeneficiaire(typeBeneficiaire);

                }

                ResponseEntity<AdhesionDTO> responseEntityAdhesion = restTemplate.exchange(
                        applicationProperties.getRestUrlGestam() + "/api/adhesions/personne-physique/"
                                + factureIndividuelDTO.getPersonnePhysiqueId() + "/structure/"
                                + assureur.getStructure().getId(),
                        HttpMethod.GET, requestEntityAdhesion, AdhesionDTO.class);
                adhesion = responseEntityAdhesion.getBody();
                factureIndividuelDTO.setAdhesion(adhesion);
            } catch (Exception e) {
                // TODO: handle exception
            }

        }

        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(page,
                "/api/facture-individuels/last-prestation");
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    private Instant formatDate(String date, String format) {
        try {
            return new SimpleDateFormat(format).parse(date).toInstant();
        } catch (ParseException e) {
            return null;
        }
    }

    /**
     * POST /facture-individuels/initiative-gratuite : Create a new
     * factureIndividuel.
     *
     * @param factureIndivAvecDetailDto the factureIndividuelDTO to create
     * @return the ResponseEntity with status 201 (Created) and with body the new
     *         factureIndividuelDTO, or with status 400 (Bad Request) if the
     *         factureIndividuel has already an ID
     * @throws URISyntaxException if the Location URI syntax is incorrect
     */
    @PostMapping("/facture-individuels/initiative-gratuite")
    @Transactional
    public ResponseEntity<DataResponseFactureIndivDto> createFactureIndividuelleIndivInitiativeGratuite(
            @Valid @RequestBody FactureIndivAvecDetailDto factureIndivAvecDetailDto) throws URISyntaxException {
        log.debug("REST request to save FactureIndividuel with detail : {}", factureIndivAvecDetailDto);
        if (factureIndivAvecDetailDto.getFi().getId() != null) {
            throw new BadRequestAlertException("A new factureIndividuel cannot already have an ID", ENTITY_NAME,
                    "idexists");
        }

        log.debug("@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@---getDatePrestation---))) : {}",
                factureIndivAvecDetailDto.getFi().getDatePrestation());

        Instant currentDate = Instant.now();

        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add(AUTHORIZATION_HEADER, bearerToken);

        List<DetailFactureIndivPrestaAvecLibelleDto> dfiplsDto = new ArrayList<DetailFactureIndivPrestaAvecLibelleDto>();
        DetailFactureIndivPrestaAvecLibelleDto dfiplDto = new DetailFactureIndivPrestaAvecLibelleDto();
        DataResponseFactureIndivDto response = new DataResponseFactureIndivDto();
        FactureIndividuelDTO result = new FactureIndividuelDTO();
        boolean validite = false;
        boolean temoin = false;

        List<PrestationChoisieDto> prestationsChoisies = factureIndivAvecDetailDto.getPrestationsChoisies();
        // List<PrestationChoisieDto> prestationsChoisiesAvecProduits =
        // factureIndivAvecDetailDto.getPrestationsChoisies();
        List<PrestationChoisieDto> prestationsChoisiesAvecProduits = new ArrayList<PrestationChoisieDto>();
        for (int i = 0; i < prestationsChoisies.size(); i++) {
            dfiplDto = new DetailFactureIndivPrestaAvecLibelleDto();
            dfiplDto.setMontant(prestationsChoisies.get(i).getMontant());
            dfiplDto.setMesure(prestationsChoisies.get(i).getMesure());
            dfiplDto.setPartAssureur(prestationsChoisies.get(i).getPartAssureur());
            dfiplDto.setPartClient(prestationsChoisies.get(i).getPartClient());
            dfiplDto.setPrestation(prestationsChoisies.get(i).getPrestation().getLibelle());
            dfiplDto.setQteNbreJour(prestationsChoisies.get(i).getQteNbreJour());
            dfiplDto.setTauxCouverture(prestationsChoisies.get(i).getTauxCouverture());
            dfiplsDto.add(dfiplDto);
            for (int j = 0; j < prestationsChoisies.get(i).getProduits().size(); j++) {
                temoin = true;
                if (prestationsChoisies.get(i).getProduits().get(j).getQuantiteStock() >= prestationsChoisies.get(i)
                        .getProduits().get(j).getQuantite()
                        && prestationsChoisies.get(i).getProduits().get(j).getEstIdentifiable()) {
                    for (int k = 0; k < prestationsChoisies.get(i).getProduits().get(j).getReferences().size(); k++) {
                        if (prestationsChoisies.get(i).getProduits().get(j).getReferences().get(k).equals("")
                                || prestationsChoisies.get(i).getProduits().get(j).getReferences().get(k) == null) {
                            throw new BadRequestAlertException("BAD_REFERENCE", ENTITY_NAME,
                                    "Vous devez renseigner les références du produit : "
                                            + prestationsChoisies.get(i).getProduits().get(j).getLibelleProduit());
                        } else {
                            // prestationsChoisiesAvecProduits.add(prestationsChoisies.get(i));
                        }
                    }
                } else if (prestationsChoisies.get(i).getProduits().get(j).getQuantiteStock() < prestationsChoisies
                        .get(i).getProduits().get(j).getQuantite()
                        && prestationsChoisies.get(i).getProduits().get(j).getEstIdentifiable()) {
                    throw new BadRequestAlertException("BAD_STOCK", ENTITY_NAME, "Le stock du produit : "
                            + prestationsChoisies.get(i).getProduits().get(j).getLibelleProduit() + " est épuisé.");
                } else if (!prestationsChoisies.get(i).getProduits().get(j).getEstIdentifiable()) {
                    // prestationsChoisiesAvecProduits.add(prestationsChoisies.get(i));
                }
                if (prestationsChoisies.get(i).getProduits() != null
                        && prestationsChoisies.get(i).getProduits().size() > 0) {
                    prestationsChoisiesAvecProduits.add(prestationsChoisies.get(i));
                }
            }
        }

        // try {

        // Recherche du prestataire en fonction de l'id de la structure
        HttpEntity<StructureDTO> entityStructureDTO = new HttpEntity<StructureDTO>(headers);
        PrestataireDTO prestataire = new PrestataireDTO();
        ResponseEntity<PrestataireDTO> responseEntityPrestataire = restTemplate.exchange(
                this.applicationProperties.getRestUrlAdmin() + "/api/prestataires/structure/"
                        + factureIndivAvecDetailDto.getFi().getPrestataireId(),
                HttpMethod.GET, entityStructureDTO, PrestataireDTO.class);
        prestataire = responseEntityPrestataire.getBody();
        if (prestataire == null) {
            throw new BadRequestAlertException("PRESTATAIRE_INTROUVABLE", ENTITY_NAME, "Prestataire introuvable!");
        }
        factureIndivAvecDetailDto.getFi().setPrestataireId(prestataire.getId());

        // Recherche de l'assureur en fonction de l'id de la structure
        MutuelleDTO mutuelle = new MutuelleDTO();
        ResponseEntity<MutuelleDTO> responseEntityMutuelle = restTemplate.exchange(
                this.applicationProperties.getRestUrlAdmin() + "/api/mutuelles/structure/"
                        + factureIndivAvecDetailDto.getFi().getAssureurId(),
                HttpMethod.GET, entityStructureDTO, MutuelleDTO.class);
        mutuelle = responseEntityMutuelle.getBody();
        if (mutuelle == null) {
            throw new BadRequestAlertException("ASSUREUR_INTROUVABLE", ENTITY_NAME, "Assureur introuvable!");
        }
        factureIndivAvecDetailDto.getFi().setAssureurId(mutuelle.getId());
        // PersonnePhysiqueDTO personnePhysiqueDTO = new PersonnePhysiqueDTO();
        // Enregistrement de PersonnePhysique
        if (factureIndivAvecDetailDto.getClient().getId() == null) {
            // Ajout infos client et PersonnePhysique
            ClientDTO clientDTO = new ClientDTO();
            factureIndivAvecDetailDto.getClient().setPrestataireId(prestataire.getId());
            factureIndivAvecDetailDto.getClient().setDateInsert(currentDate);
            factureIndivAvecDetailDto.getClient().setUserIdInsert(factureIndivAvecDetailDto.getUserInfos().getId());
            factureIndivAvecDetailDto.getClient()
                    .setTypeBeneficiaireId(factureIndivAvecDetailDto.getTypeBeneficiaire().getId());
            clientDTO.setRegionId(factureIndivAvecDetailDto.getClient().getRegionId());
            clientDTO = clientService.save(factureIndivAvecDetailDto.getClient());
            clientService.save(clientDTO);
        } else {
            // Modification infos client et PersonnePhysique
            ClientDTO clientDTO = new ClientDTO();
            factureIndivAvecDetailDto.getClient().setPrestataireId(prestataire.getId());
            factureIndivAvecDetailDto.getClient().setLastDateUpdate(currentDate);
            factureIndivAvecDetailDto.getClient().setUserIdUpdate(factureIndivAvecDetailDto.getUserInfos().getId());
            clientDTO = clientService.save(factureIndivAvecDetailDto.getClient());

            clientService.save(clientDTO);
        }

        log.debug("prestationsChoisiesAvecProduits.size() : {}", prestationsChoisiesAvecProduits.size());
        UserInfosDTO user = factureIndivAvecDetailDto.getUserInfos();
        log.debug("user :{}", user);
        SimpleDateFormat formater = null;
        Date aujourdhui = new Date();
        formater = new SimpleDateFormat("yyyy'-'MM'SD'dd'F'hhmmss");

        DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy - hh:mm")
                .withZone(ZoneId.systemDefault());
        factureIndivAvecDetailDto.getFi().setNumero(formater.format(aujourdhui));
        factureIndivAvecDetailDto.getFi().setInsertDate(currentDate);
        factureIndivAvecDetailDto.getFi().setEtat(EtatFactureIndiv.GENERE);
        factureIndivAvecDetailDto.getFi().setNatureFacture(NatureFacture.PRESTATION);
        factureIndivAvecDetailDto.getFi().setInsertUserId(user.getId());
        factureIndivAvecDetailDto.getFi()
                .setTypeBeneficiaireId(factureIndivAvecDetailDto.getTypeBeneficiaire().getId());
        // Mise à jour de la facture pour la génération du reçu
        try {
            String dateNaissance = "";
            if (factureIndivAvecDetailDto.getInfosFacture().getDateNaissance() != null
                    && !factureIndivAvecDetailDto.getInfosFacture().getDateNaissance().equals("")) {
                dateNaissance = factureIndivAvecDetailDto.getInfosFacture().getDateNaissance()
                        .format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));
            }
            FactureIndivPdfDTO fipDTO = new FactureIndivPdfDTO(formater.format(aujourdhui),
                    DATE_TIME_FORMATTER.format(currentDate),
                    "" + factureIndivAvecDetailDto.getFi().getServiceTraitant(),
                    "" + factureIndivAvecDetailDto.getFi().getMedecinTraitant(),
                    // infos Etat CIvil Assure
                    "" + factureIndivAvecDetailDto.getClient().getTypePiece(),
                    "" + factureIndivAvecDetailDto.getClient().getPiece(),
                    "" + factureIndivAvecDetailDto.getClient().getNom(),
                    "" + factureIndivAvecDetailDto.getClient().getPrenom(), "" + dateNaissance, "", // Lieu de naissance
                    "" + factureIndivAvecDetailDto.getClient().getGenre(),
                    "" + factureIndivAvecDetailDto.getClient().getAdresse(),
                    "" + factureIndivAvecDetailDto.getClient().getTelephone(),
                    // infos Assure
                    "", // + personnePhysiqueDTO.getImmatriculation(), // +
                        // factureIndivAvecDetailDto.getInfosFacture().getImmatriculation(),
                    "", // + factureIndivAvecDetailDto.getInfosFacture().getCodeAssure(),
                    "", // + personnePhysiqueDTO.getImmatriculation(), // +
                        // factureIndivAvecDetailDto.getInfosFacture().getImmatriculation(),
                    "" + factureIndivAvecDetailDto.getAssureur().getType().getLibelle(), // BIG METTRE LE REGIME
                    "" + factureIndivAvecDetailDto.getAssureur().getLibelle(),
                    "" + factureIndivAvecDetailDto.getTypeBeneficiaire().getLibelle(), "" + " - ",
                    // infos Accompagnant
                    "" + factureIndivAvecDetailDto.getFi().getAccompagnantNom(),
                    "" + factureIndivAvecDetailDto.getFi().getAccompagnantPrenom(),
                    "" + factureIndivAvecDetailDto.getFi().getAccompagnantTel(),
                    // Infos Point de prestatation
                    "" + factureIndivAvecDetailDto.getUserInfos().getCodeStructure(),
                    "" + factureIndivAvecDetailDto.getUserInfos().getLibelleStructure(),
                    // infos prestation
                    dfiplsDto,
                    // Infos Montant
                    factureIndivAvecDetailDto.getFi().getMontant(), factureIndivAvecDetailDto.getFi().getTiersPayant(),
                    factureIndivAvecDetailDto.getFi().getTicketModerateur(),
                    user.getFirstName() + " " + user.getLastName());
            // fipDTO.set
            ObjectMapper mapper = new ObjectMapper();
            // mapper.disable(JsonParser.Feature.ALLOW_UNQUOTED_FIELD_NAMES);
            DataOjectDto doDTO = new DataOjectDto(fipDTO, "");
            factureIndivAvecDetailDto.getFi()
                    .setDataObject(mapper.writerWithDefaultPrettyPrinter().writeValueAsString(doDTO));

        } catch (Exception e) {

            throw new BadRequestAlertException("ERREUR_PDF", ENTITY_NAME,
                    "Erreur enregistrement les informations du pdf de la facture.");

        }
        result = factureIndividuelService.save(factureIndivAvecDetailDto.getFi());
        log.debug("result1111 :{}", result, temoin);
        if (temoin) {
            // Request to return JSON format
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.add(AUTHORIZATION_HEADER, bearerToken);

            DataSortieStockFactureIndivDto dssfiDto = new DataSortieStockFactureIndivDto();
            dssfiDto.setPrestations(prestationsChoisiesAvecProduits);
            dssfiDto.setIdStructure(user.getIdStructure());
            dssfiDto.setIdUser(user.getId());
            dssfiDto.setIdFactureIndiv(result.getId());

        }

        response.setFacture(result);
        log.debug("response:{}", response);

        return ResponseEntity
                .created(new URI("/api/facture-individuels/initiative-gratuite/" + response.getFacture().getId()))
                .headers(HeaderUtil.createEntityCreationAlert(ENTITY_NAME, response.getFacture().getId().toString()))
                .body(response);
    }

    /**
     * POST /facture-individuels/initiative-gratuite : Create a new
     * factureIndividuel.
     *
     * @param factureIndivAvecDetailDto the factureIndividuelDTO to create
     * @return the ResponseEntity with status 201 (Created) and with body the new
     *         factureIndividuelDTO, or with status 400 (Bad Request) if the
     *         factureIndividuel has already an ID
     * @throws URISyntaxException if the Location URI syntax is incorrect
     */
    @PostMapping("/facture-individuels/initiative-gratuitee")
    @Transactional
    public ResponseEntity<DataResponseFactureIndivDto> createFactureIndividuelleIndivInitiativeGratuitee(
            @Valid @RequestBody FactureIndivAvecDetailDtos factureIndivAvecDetailDto) throws URISyntaxException {
        log.debug("REST request to save FactureIndividuel with detail : {}", factureIndivAvecDetailDto);
        if (factureIndivAvecDetailDto.getFi().getId() != null) {
            throw new BadRequestAlertException("A new factureIndividuel cannot already have an ID", ENTITY_NAME,
                    "idexists");
        }
        log.debug("@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@---getDatePrestation---))) : {}",
                factureIndivAvecDetailDto.getFi().getDatePrestation());

        Instant currentDate = Instant.now();

        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add(AUTHORIZATION_HEADER, bearerToken);

        List<DetailFactureIndivPrestaAvecLibelleDto> dfiplsDto = new ArrayList<DetailFactureIndivPrestaAvecLibelleDto>();
        DetailFactureIndivPrestaAvecLibelleDto dfiplDto = new DetailFactureIndivPrestaAvecLibelleDto();
        DataResponseFactureIndivDto response = new DataResponseFactureIndivDto();
        FactureIndividuelDTO result = new FactureIndividuelDTO();
        boolean validite = false;
        boolean temoin = false;

        List<PrestationChoisieDto> prestationsChoisies = factureIndivAvecDetailDto.getPrestationsChoisies();
        // List<PrestationChoisieDto> prestationsChoisiesAvecProduits =
        // factureIndivAvecDetailDto.getPrestationsChoisies();
        List<PrestationChoisieDto> prestationsChoisiesAvecProduits = new ArrayList<PrestationChoisieDto>();
        for (int i = 0; i < prestationsChoisies.size(); i++) {
            dfiplDto = new DetailFactureIndivPrestaAvecLibelleDto();
            dfiplDto.setMontant(prestationsChoisies.get(i).getMontant());
            dfiplDto.setMesure(prestationsChoisies.get(i).getMesure());
            dfiplDto.setPartAssureur(prestationsChoisies.get(i).getPartAssureur());
            dfiplDto.setPartClient(prestationsChoisies.get(i).getPartClient());
            dfiplDto.setPrestation(prestationsChoisies.get(i).getPrestation().getLibelle());
            dfiplDto.setQteNbreJour(prestationsChoisies.get(i).getQteNbreJour());
            dfiplDto.setTauxCouverture(prestationsChoisies.get(i).getTauxCouverture());
            dfiplsDto.add(dfiplDto);

        }

        // try {

        // Recherche du prestataire en fonction de l'id de la structure
        HttpEntity<StructureDTO> entityStructureDTO = new HttpEntity<StructureDTO>(headers);
        PrestataireDTO prestataire = new PrestataireDTO();
        ResponseEntity<PrestataireDTO> responseEntityPrestataire = restTemplate.exchange(
                this.applicationProperties.getRestUrlAdmin() + "/api/prestataires/structure/"
                        + factureIndivAvecDetailDto.getFi().getPrestataireId(),
                HttpMethod.GET, entityStructureDTO, PrestataireDTO.class);
        prestataire = responseEntityPrestataire.getBody();
        if (prestataire == null) {
            throw new BadRequestAlertException("PRESTATAIRE_INTROUVABLE", ENTITY_NAME, "Prestataire introuvable!");
        }
        // factureIndivAvecDetailDto.getFi().setPrestataireId(prestataire.getId());

        // Recherche de l'assureur en fonction de l'id de la structure
        MutuelleDTO mutuelle = new MutuelleDTO();
        ResponseEntity<MutuelleDTO> responseEntityMutuelle = restTemplate.exchange(
                this.applicationProperties.getRestUrlAdmin() + "/api/mutuelles/structure/"
                        + factureIndivAvecDetailDto.getFi().getAssureurId(),
                HttpMethod.GET, entityStructureDTO, MutuelleDTO.class);
        mutuelle = responseEntityMutuelle.getBody();

        // Recherche du prestataire en fonction de l'id de la structure
        HttpEntity<PrestataireDTO> entityPrestataireDTO = new HttpEntity<PrestataireDTO>(headers);
        HttpEntity<TypeBeneficiaireDTOS> typeBeneficiaireDTOS = new HttpEntity<TypeBeneficiaireDTOS>(headers);

        HttpEntity<String> entityStringDTO = new HttpEntity<String>(headers);

        ResponseEntity<PrestataireDTO> responseEntityPrestatairee = restTemplate.exchange(
                this.applicationProperties.getRestUrlAdmin() + "/api/prestataires/structuree/"
                        + factureIndivAvecDetailDto.getFi().getPrestataireId(),
                HttpMethod.GET, entityPrestataireDTO, PrestataireDTO.class);

        ResponseEntity<String> responseEntityLibelle = restTemplate.exchange(
                this.applicationProperties.getRestUrlAdmin() + "/api/structures/libelleseulement?idStructure="
                        + responseEntityPrestatairee.getBody().getStructure().getId(),
                HttpMethod.GET, entityStringDTO, String.class);

        ResponseEntity<TypeBeneficiaireDTOS> responseEntityTB = restTemplate.exchange(
                this.applicationProperties.getRestUrlGestUdam() + "/api/type-beneficiaires/"
                        + factureIndivAvecDetailDto.getInfosFacture().getTypeBeneficiaireId(),
                HttpMethod.GET, typeBeneficiaireDTOS, TypeBeneficiaireDTOS.class);

        HttpEntity<BeneficiaireDTO> entityBen = new HttpEntity<BeneficiaireDTO>(headers);

        if (prestataire == null) {
            throw new BadRequestAlertException("PRESTATAIRE_INTROUVABLE", ENTITY_NAME,
                    "Prestataire introuvable!");
        }
        // factureIndivAvecDetailDto.getFi().setPrestataireId(prestataire.getId());

        factureIndivAvecDetailDto.getUserInfos().setLibelleStructure(responseEntityLibelle.getBody());

        factureIndivAvecDetailDto.getUserInfos().setFirstName("Agent");
        factureIndivAvecDetailDto.getUserInfos().setLastName("Hopitalia");

        if (mutuelle == null) {
            throw new BadRequestAlertException("ASSUREUR_INTROUVABLE", ENTITY_NAME, "Assureur introuvable!");
        }
        factureIndivAvecDetailDto.getFi().setAssureurId(mutuelle.getId());
        // PersonnePhysiqueDTO personnePhysiqueDTO = new PersonnePhysiqueDTO();
        // Enregistrement de PersonnePhysique
        if (factureIndivAvecDetailDto.getClient().getId() == null) {
            // Ajout infos client et PersonnePhysique
            ClientDTO clientDTO = new ClientDTO();
            factureIndivAvecDetailDto.getClient().setPrestataireId(prestataire.getId());
            factureIndivAvecDetailDto.getClient().setDateInsert(currentDate);
            factureIndivAvecDetailDto.getClient().setUserIdInsert(factureIndivAvecDetailDto.getUserInfos().getId());
            factureIndivAvecDetailDto.getClient()
                    .setTypeBeneficiaireId(responseEntityTB.getBody().getId());

            clientDTO.setRegionId(factureIndivAvecDetailDto.getClient().getRegionId());
            clientDTO = clientService.save(factureIndivAvecDetailDto.getClient());
            clientService.save(clientDTO);
        } else {
            // Modification infos client et PersonnePhysique
            ClientDTO clientDTO = new ClientDTO();
            factureIndivAvecDetailDto.getClient().setPrestataireId(prestataire.getId());
            factureIndivAvecDetailDto.getClient().setLastDateUpdate(currentDate);
            factureIndivAvecDetailDto.getClient().setUserIdUpdate(factureIndivAvecDetailDto.getUserInfos().getId());
            clientDTO = clientService.save(factureIndivAvecDetailDto.getClient());

            clientService.save(clientDTO);
        }

        log.debug("prestationsChoisiesAvecProduits.size() : {}", prestationsChoisiesAvecProduits.size());
        UserInfosDTO user = factureIndivAvecDetailDto.getUserInfos();
        log.debug("user :{}", user);
        SimpleDateFormat formater = null;
        Date aujourdhui = new Date();
        formater = new SimpleDateFormat("yyyy'-'MM'SD'dd'F'hhmmss");

        DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy - hh:mm")
                .withZone(ZoneId.systemDefault());
        factureIndivAvecDetailDto.getFi().setNumero(formater.format(aujourdhui));
        factureIndivAvecDetailDto.getFi().setInsertDate(currentDate);
        factureIndivAvecDetailDto.getFi().setEtat(EtatFactureIndiv.GENERE);
        factureIndivAvecDetailDto.getFi().setNatureFacture(NatureFacture.PRESTATION);
        factureIndivAvecDetailDto.getFi().setInsertUserId(user.getId());
        factureIndivAvecDetailDto.getFi()
                .setTypeBeneficiaireId(responseEntityTB.getBody().getId());
        factureIndivAvecDetailDto.getFi()
                .setPointPrestationId(responseEntityPrestatairee.getBody().getStructure().getId());
        factureIndivAvecDetailDto.setTypeBeneficiaire(responseEntityTB.getBody());
        // Mise à jour de la facture pour la génération du reçu
        try {
            String dateNaissance = "";
            if (factureIndivAvecDetailDto.getInfosFacture().getDateNaissance() != null
                    && !factureIndivAvecDetailDto.getInfosFacture().getDateNaissance().equals("")) {
                dateNaissance = factureIndivAvecDetailDto.getInfosFacture().getDateNaissance()
                        .format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));
            }
            FactureIndivPdfDTO fipDTO = new FactureIndivPdfDTO(formater.format(aujourdhui),
                    DATE_TIME_FORMATTER.format(currentDate),
                    "" + factureIndivAvecDetailDto.getFi().getServiceTraitant(),
                    "" + factureIndivAvecDetailDto.getFi().getMedecinTraitant(),
                    // infos Etat CIvil Assure
                    "" + factureIndivAvecDetailDto.getClient().getTypePiece(),
                    "" + factureIndivAvecDetailDto.getClient().getPiece(),
                    "" + factureIndivAvecDetailDto.getClient().getNom(),
                    "" + factureIndivAvecDetailDto.getClient().getPrenom(), "" + dateNaissance, "", // Lieu de naissance
                    "" + factureIndivAvecDetailDto.getClient().getGenre(),
                    "" + factureIndivAvecDetailDto.getClient().getAdresse(),
                    "" + factureIndivAvecDetailDto.getClient().getTelephone(),
                    // infos Assure
                    "", // + personnePhysiqueDTO.getImmatriculation(), // +
                    // factureIndivAvecDetailDto.getInfosFacture().getImmatriculation(),
                    "", // + factureIndivAvecDetailDto.getInfosFacture().getCodeAssure(),
                    "", // + personnePhysiqueDTO.getImmatriculation(), // +
                    // factureIndivAvecDetailDto.getInfosFacture().getImmatriculation(),
                    "" + factureIndivAvecDetailDto.getAssureur().getType().getLibelle(), // BIG METTRE LE REGIME
                    "" + factureIndivAvecDetailDto.getAssureur().getLibelle(),
                    "" + factureIndivAvecDetailDto.getTypeBeneficiaire().getLibelle(), "" + " - ",
                    // infos Accompagnant
                    "" + factureIndivAvecDetailDto.getFi().getAccompagnantNom(),
                    "" + factureIndivAvecDetailDto.getFi().getAccompagnantPrenom(),
                    "" + factureIndivAvecDetailDto.getFi().getAccompagnantTel(),
                    // Infos Point de prestatation
                    "" + factureIndivAvecDetailDto.getUserInfos().getCodeStructure(),
                    "" + factureIndivAvecDetailDto.getUserInfos().getLibelleStructure(),
                    // infos prestation
                    dfiplsDto,
                    // Infos Montant
                    factureIndivAvecDetailDto.getFi().getMontant(), factureIndivAvecDetailDto.getFi().getTiersPayant(),
                    factureIndivAvecDetailDto.getFi().getTicketModerateur(),
                    user.getFirstName() + " " + user.getLastName());
            // fipDTO.set
            ObjectMapper mapper = new ObjectMapper();
            // mapper.disable(JsonParser.Feature.ALLOW_UNQUOTED_FIELD_NAMES);
            DataOjectDto doDTO = new DataOjectDto(fipDTO, "");
            factureIndivAvecDetailDto.getFi()
                    .setDataObject(mapper.writerWithDefaultPrettyPrinter().writeValueAsString(doDTO));

        } catch (Exception e) {

            throw new BadRequestAlertException("ERREUR_PDF", ENTITY_NAME,
                    "Erreur enregistrement les informations du pdf de la facture.");
        }
        result = factureIndividuelService.save(factureIndivAvecDetailDto.getFi());

        log.debug("result1111 :{}", result, temoin);
        if (temoin) {
            // Request to return JSON format
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.add(AUTHORIZATION_HEADER, bearerToken);

            DataSortieStockFactureIndivDto dssfiDto = new DataSortieStockFactureIndivDto();
            dssfiDto.setPrestations(prestationsChoisiesAvecProduits);
            dssfiDto.setIdStructure(user.getIdStructure());
            dssfiDto.setIdUser(user.getId());
            dssfiDto.setIdFactureIndiv(result.getId());

        }

        response.setFacture(result);
        log.debug("response:{}", response);

        return ResponseEntity
                .created(new URI("/api/facture-individuels/initiative-gratuitee/" + response.getFacture().getId()))
                .headers(HeaderUtil.createEntityCreationAlert(ENTITY_NAME, response.getFacture().getId().toString()))
                .body(response);
    }

    /*
     * Initiative gratuité gestam
     *
     * @PostMapping("/facture-individuels/initiative-gratuite")
     *
     * @Transactional
     * public ResponseEntity<DataResponseFactureIndivDto>
     * createFactureIndividuelleIndivInitiativeGratuite(
     *
     * @Valid @RequestBody FactureIndivAvecDetailDto factureIndivAvecDetailDto)
     * throws URISyntaxException {
     * log.debug("REST request to save FactureIndividuel with detail : {}",
     * factureIndivAvecDetailDto);
     * if (factureIndivAvecDetailDto.getFi().getId() != null) {
     * throw new
     * BadRequestAlertException("A new factureIndividuel cannot already have an ID",
     * ENTITY_NAME,
     * "idexists");
     * }
     *
     * log.debug("@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@---getDatePrestation---))) : {}",
     * factureIndivAvecDetailDto.getFi().getDatePrestation());
     *
     * Instant currentDate = Instant.now();
     *
     * RestTemplate restTemplate = new RestTemplate();
     * HttpHeaders headers = new HttpHeaders();
     * String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
     * headers.setContentType(MediaType.APPLICATION_JSON);
     * headers.add(AUTHORIZATION_HEADER, bearerToken);
     *
     * List<DetailFactureIndivPrestaAvecLibelleDto> dfiplsDto = new
     * ArrayList<DetailFactureIndivPrestaAvecLibelleDto>();
     * DetailFactureIndivPrestaAvecLibelleDto dfiplDto = new
     * DetailFactureIndivPrestaAvecLibelleDto();
     * DataResponseFactureIndivDto response = new DataResponseFactureIndivDto();
     * FactureIndividuelDTO result = new FactureIndividuelDTO();
     * boolean validite = false;
     * boolean temoin = false;
     *
     * List<PrestationChoisieDto> prestationsChoisies =
     * factureIndivAvecDetailDto.getPrestationsChoisies();
     * // List<PrestationChoisieDto> prestationsChoisiesAvecProduits =
     * // factureIndivAvecDetailDto.getPrestationsChoisies();
     * List<PrestationChoisieDto> prestationsChoisiesAvecProduits = new
     * ArrayList<PrestationChoisieDto>();
     * for (int i = 0; i < prestationsChoisies.size(); i++) {
     * dfiplDto = new DetailFactureIndivPrestaAvecLibelleDto();
     * dfiplDto.setMontant(prestationsChoisies.get(i).getMontant());
     * dfiplDto.setMesure(prestationsChoisies.get(i).getMesure());
     * dfiplDto.setPartAssureur(prestationsChoisies.get(i).getPartAssureur());
     * dfiplDto.setPartClient(prestationsChoisies.get(i).getPartClient());
     * dfiplDto.setPrestation(prestationsChoisies.get(i).getPrestation().getLibelle(
     * ));
     * dfiplDto.setQteNbreJour(prestationsChoisies.get(i).getQteNbreJour());
     * dfiplDto.setTauxCouverture(prestationsChoisies.get(i).getTauxCouverture());
     * dfiplsDto.add(dfiplDto);
     * for (int j = 0; j < prestationsChoisies.get(i).getProduits().size(); j++) {
     * temoin = true;
     * if (prestationsChoisies.get(i).getProduits().get(j).getQuantiteStock() >=
     * prestationsChoisies.get(i)
     * .getProduits().get(j).getQuantite()
     * && prestationsChoisies.get(i).getProduits().get(j).getEstIdentifiable()) {
     * for (int k = 0; k <
     * prestationsChoisies.get(i).getProduits().get(j).getReferences().size(); k++)
     * {
     * if (prestationsChoisies.get(i).getProduits().get(j).getReferences().get(k).
     * equals("")
     * || prestationsChoisies.get(i).getProduits().get(j).getReferences().get(k) ==
     * null) {
     * throw new BadRequestAlertException("BAD_REFERENCE", ENTITY_NAME,
     * "Vous devez renseigner les références du produit : "
     * + prestationsChoisies.get(i).getProduits().get(j).getLibelleProduit());
     * } else {
     * // prestationsChoisiesAvecProduits.add(prestationsChoisies.get(i));
     * }
     * }
     * } else if (prestationsChoisies.get(i).getProduits().get(j).getQuantiteStock()
     * < prestationsChoisies
     * .get(i).getProduits().get(j).getQuantite()
     * && prestationsChoisies.get(i).getProduits().get(j).getEstIdentifiable()) {
     * throw new BadRequestAlertException("BAD_STOCK", ENTITY_NAME,
     * "Le stock du produit : "
     * + prestationsChoisies.get(i).getProduits().get(j).getLibelleProduit() +
     * " est épuisé.");
     * } else if
     * (!prestationsChoisies.get(i).getProduits().get(j).getEstIdentifiable()) {
     * // prestationsChoisiesAvecProduits.add(prestationsChoisies.get(i));
     * }
     * if (prestationsChoisies.get(i).getProduits() != null
     * && prestationsChoisies.get(i).getProduits().size() > 0) {
     * prestationsChoisiesAvecProduits.add(prestationsChoisies.get(i));
     * }
     * }
     * }
     *
     * // try {
     *
     * // Recherche du prestataire en fonction de l'id de la structure
     * HttpEntity<StructureDTO> entityStructureDTO = new
     * HttpEntity<StructureDTO>(headers);
     * PrestataireDTO prestataire = new PrestataireDTO();
     * ResponseEntity<PrestataireDTO> responseEntityPrestataire =
     * restTemplate.exchange(
     * this.applicationProperties.getRestUrlAdmin() + "/api/prestataires/structure/"
     * + factureIndivAvecDetailDto.getFi().getPrestataireId(),
     * HttpMethod.GET, entityStructureDTO, PrestataireDTO.class);
     * prestataire = responseEntityPrestataire.getBody();
     * if (prestataire == null) {
     * throw new BadRequestAlertException("PRESTATAIRE_INTROUVABLE", ENTITY_NAME,
     * "Prestataire introuvable!");
     * }
     * factureIndivAvecDetailDto.getFi().setPrestataireId(prestataire.getId());
     *
     * // Recherche de l'assureur en fonction de l'id de la structure
     * MutuelleDTO mutuelle = new MutuelleDTO();
     * ResponseEntity<MutuelleDTO> responseEntityMutuelle = restTemplate.exchange(
     * this.applicationProperties.getRestUrlAdmin() + "/api/mutuelles/structure/"
     * + factureIndivAvecDetailDto.getFi().getAssureurId(),
     * HttpMethod.GET, entityStructureDTO, MutuelleDTO.class);
     * mutuelle = responseEntityMutuelle.getBody();
     * if (mutuelle == null) {
     * throw new BadRequestAlertException("ASSUREUR_INTROUVABLE", ENTITY_NAME,
     * "Assureur introuvable!");
     * }
     * factureIndivAvecDetailDto.getFi().setAssureurId(mutuelle.getId());
     * PersonnePhysiqueDTO personnePhysiqueDTO = new PersonnePhysiqueDTO();
     * // Enregistrement de PersonnePhysique
     * if (factureIndivAvecDetailDto.getClient().getId() == null) {
     * // Ajout infos client et PersonnePhysique
     * ClientDTO clientDTO = new ClientDTO();
     * factureIndivAvecDetailDto.getClient().setPrestataireId(prestataire.getId());
     * factureIndivAvecDetailDto.getClient().setDateInsert(currentDate);
     * factureIndivAvecDetailDto.getClient().setUserIdInsert(
     * factureIndivAvecDetailDto.getUserInfos().getId());
     * factureIndivAvecDetailDto.getClient()
     * .setTypeBeneficiaireId(factureIndivAvecDetailDto.getTypeBeneficiaire().getId(
     * ));
     * clientDTO = clientService.save(factureIndivAvecDetailDto.getClient());
     * String ina = factureIndivAvecDetailDto.getAssureur().getType().getCode() + ""
     * + factureIndivAvecDetailDto.getAssureur().getCode() + "" + clientDTO.getId();
     *
     * personnePhysiqueDTO.setImmatriculation(ina);
     * personnePhysiqueDTO.setPrenom(factureIndivAvecDetailDto.getClient().getPrenom
     * ());
     * personnePhysiqueDTO.setNom(factureIndivAvecDetailDto.getClient().getNom());
     * personnePhysiqueDTO.setDateNaissance(factureIndivAvecDetailDto.getClient().
     * getDateNaissance());
     * personnePhysiqueDTO.setEmail(factureIndivAvecDetailDto.getClient().getEmail()
     * );
     * personnePhysiqueDTO.setGenre(factureIndivAvecDetailDto.getClient().getGenre()
     * );
     * personnePhysiqueDTO.setTelephone(factureIndivAvecDetailDto.getClient().
     * getTelephone());
     * personnePhysiqueDTO.setTypePiece(factureIndivAvecDetailDto.getClient().
     * getTypePiece());
     * personnePhysiqueDTO.setPiece(factureIndivAvecDetailDto.getClient().getPiece()
     * );
     * personnePhysiqueDTO.setAdresse(factureIndivAvecDetailDto.getClient().
     * getAdresse());
     * personnePhysiqueDTO.setEmail(factureIndivAvecDetailDto.getClient().getEmail()
     * );
     * HttpEntity<PersonnePhysiqueDTO> entityCriteres = new
     * HttpEntity<PersonnePhysiqueDTO>(personnePhysiqueDTO,
     * headers);
     * personnePhysiqueDTO = restTemplate.postForObject(
     * this.applicationProperties.getRestUrlGestam() + "/api/personne-physiques",
     * entityCriteres,
     * PersonnePhysiqueDTO.class);
     * factureIndivAvecDetailDto.getFi().setPersonnePhysiqueId(personnePhysiqueDTO.
     * getId());
     * clientDTO.setPersonnePhysiqueId(personnePhysiqueDTO.getId());
     * clientService.save(clientDTO);
     * } else {
     * // Modification infos client et PersonnePhysique
     * ClientDTO clientDTO = new ClientDTO();
     * factureIndivAvecDetailDto.getClient().setPrestataireId(prestataire.getId());
     * factureIndivAvecDetailDto.getClient().setLastDateUpdate(currentDate);
     * factureIndivAvecDetailDto.getClient().setUserIdUpdate(
     * factureIndivAvecDetailDto.getUserInfos().getId());
     * clientDTO = clientService.save(factureIndivAvecDetailDto.getClient());
     * String ina = factureIndivAvecDetailDto.getAssureur().getType().getCode() + ""
     * + factureIndivAvecDetailDto.getAssureur().getCode() + "" + clientDTO.getId();
     * // +PersonnePhysiqueDTO personnePhysiqueDTO = new PersonnePhysiqueDTO();
     * personnePhysiqueDTO.setId(factureIndivAvecDetailDto.getClient().
     * getPersonnePhysiqueId());
     * personnePhysiqueDTO.setImmatriculation(ina);
     * personnePhysiqueDTO.setPrenom(factureIndivAvecDetailDto.getClient().getPrenom
     * ());
     * personnePhysiqueDTO.setNom(factureIndivAvecDetailDto.getClient().getNom());
     * personnePhysiqueDTO.setDateNaissance(factureIndivAvecDetailDto.getClient().
     * getDateNaissance());
     * personnePhysiqueDTO.setEmail(factureIndivAvecDetailDto.getClient().getEmail()
     * );
     * personnePhysiqueDTO.setGenre(factureIndivAvecDetailDto.getClient().getGenre()
     * );
     * personnePhysiqueDTO.setTelephone(factureIndivAvecDetailDto.getClient().
     * getTelephone());
     * personnePhysiqueDTO.setTypePiece(factureIndivAvecDetailDto.getClient().
     * getTypePiece());
     * personnePhysiqueDTO.setPiece(factureIndivAvecDetailDto.getClient().getPiece()
     * );
     * personnePhysiqueDTO.setAdresse(factureIndivAvecDetailDto.getClient().
     * getAdresse());
     * personnePhysiqueDTO.setEmail(factureIndivAvecDetailDto.getClient().getEmail()
     * );
     * HttpEntity<PersonnePhysiqueDTO> entityPersonnePhysiqueDTO = new
     * HttpEntity<PersonnePhysiqueDTO>(
     * personnePhysiqueDTO,
     * headers);
     *
     * restTemplate.exchange(applicationProperties.getRestUrlGestam() +
     * "/api/personne-physiques", HttpMethod.PUT,
     * entityPersonnePhysiqueDTO, PersonnePhysiqueDTO.class);
     * factureIndivAvecDetailDto.getFi().setPersonnePhysiqueId(personnePhysiqueDTO.
     * getId());
     * /// clientDTO.setPersonnePhysiqueId(personnePhysiqueDTO.getId());
     * clientService.save(clientDTO);
     * }
     *
     * log.debug("prestationsChoisiesAvecProduits.size() : {}",
     * prestationsChoisiesAvecProduits.size());
     * UserInfosDTO user = factureIndivAvecDetailDto.getUserInfos();
     * SimpleDateFormat formater = null;
     * Date aujourdhui = new Date();
     * formater = new SimpleDateFormat("yyyy'-'MM'SD'dd'F'hhmmss");
     *
     * DateTimeFormatter DATE_TIME_FORMATTER =
     * DateTimeFormatter.ofPattern("dd/MM/yyyy - hh:mm")
     * .withZone(ZoneId.systemDefault());
     * factureIndivAvecDetailDto.getFi().setNumero(formater.format(aujourdhui));
     * factureIndivAvecDetailDto.getFi().setInsertDate(currentDate);
     * factureIndivAvecDetailDto.getFi().setEtat(EtatFactureIndiv.GENERE);
     * factureIndivAvecDetailDto.getFi().setNatureFacture(NatureFacture.PRESTATION);
     * factureIndivAvecDetailDto.getFi().setInsertUserId(user.getId());
     * factureIndivAvecDetailDto.getFi()
     * .setTypeBeneficiaireId(factureIndivAvecDetailDto.getTypeBeneficiaire().getId(
     * ));
     * // Mise à jour de la facture pour la génération du reçu
     * try {
     * String dateNaissance = "";
     * if (factureIndivAvecDetailDto.getInfosFacture().getDateNaissance() != null
     * &&
     * !factureIndivAvecDetailDto.getInfosFacture().getDateNaissance().equals("")) {
     * dateNaissance =
     * factureIndivAvecDetailDto.getInfosFacture().getDateNaissance()
     * .format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));
     * }
     * FactureIndivPdfDTO fipDTO = new
     * FactureIndivPdfDTO(formater.format(aujourdhui),
     * DATE_TIME_FORMATTER.format(currentDate),
     * "" + factureIndivAvecDetailDto.getFi().getServiceTraitant(),
     * "" + factureIndivAvecDetailDto.getFi().getMedecinTraitant(),
     * // infos Etat CIvil Assure
     * "" + factureIndivAvecDetailDto.getClient().getTypePiece(),
     * "" + factureIndivAvecDetailDto.getClient().getPiece(),
     * "" + factureIndivAvecDetailDto.getClient().getNom(),
     * "" + factureIndivAvecDetailDto.getClient().getPrenom(), "" + dateNaissance,
     * "", // Lieu de naissance
     * "" + factureIndivAvecDetailDto.getClient().getGenre(),
     * "" + factureIndivAvecDetailDto.getClient().getAdresse(),
     * "" + factureIndivAvecDetailDto.getClient().getTelephone(),
     * // infos Assure
     * "" + personnePhysiqueDTO.getImmatriculation(), // +
     * // factureIndivAvecDetailDto.getInfosFacture().getImmatriculation(),
     * "", // + factureIndivAvecDetailDto.getInfosFacture().getCodeAssure(),
     * "" + personnePhysiqueDTO.getImmatriculation(), // +
     * // factureIndivAvecDetailDto.getInfosFacture().getImmatriculation(),
     * "" + factureIndivAvecDetailDto.getAssureur().getType().getLibelle(), // BIG
     * METTRE LE REGIME
     * "" + factureIndivAvecDetailDto.getAssureur().getLibelle(),
     * "" + factureIndivAvecDetailDto.getTypeBeneficiaire().getLibelle(), "" +
     * " - ",
     * // infos Accompagnant
     * "" + factureIndivAvecDetailDto.getFi().getAccompagnantNom(),
     * "" + factureIndivAvecDetailDto.getFi().getAccompagnantPrenom(),
     * "" + factureIndivAvecDetailDto.getFi().getAccompagnantTel(),
     * // Infos Point de prestatation
     * "" + factureIndivAvecDetailDto.getUserInfos().getCodeStructure(),
     * "" + factureIndivAvecDetailDto.getUserInfos().getLibelleStructure(),
     * // infos prestation
     * dfiplsDto,
     * // Infos Montant
     * factureIndivAvecDetailDto.getFi().getMontant(),
     * factureIndivAvecDetailDto.getFi().getTiersPayant(),
     * factureIndivAvecDetailDto.getFi().getTicketModerateur(),
     * user.getFirstName() + " " + user.getLastName());
     * // fipDTO.set
     * ObjectMapper mapper = new ObjectMapper();
     * // mapper.disable(JsonParser.Feature.ALLOW_UNQUOTED_FIELD_NAMES);
     * DataOjectDto doDTO = new DataOjectDto(fipDTO, "");
     * factureIndivAvecDetailDto.getFi()
     * .setDataObject(mapper.writerWithDefaultPrettyPrinter().writeValueAsString(
     * doDTO));
     *
     * } catch (Exception e) {
     * // throw new BadRequestAlertException("ERREUR_PDF", ENTITY_NAME,
     * // e.getMessage());
     * throw new BadRequestAlertException("ERREUR_PDF", ENTITY_NAME,
     * "Erreur enregistrement les informations du pdf de la facture.");
     * // throw new BadRequestAlertException("", ENTITY_NAME, "Echec, Mise à jour de
     * la
     * // facture pour la génération du reçu.");
     * }
     * result = factureIndividuelService.save(factureIndivAvecDetailDto.getFi());
     *
     * if (temoin) {
     * // Request to return JSON format
     * headers.setContentType(MediaType.APPLICATION_JSON);
     * headers.add(AUTHORIZATION_HEADER, bearerToken);
     *
     * DataSortieStockFactureIndivDto dssfiDto = new
     * DataSortieStockFactureIndivDto();
     * dssfiDto.setPrestations(prestationsChoisiesAvecProduits);
     * dssfiDto.setIdStructure(user.getIdStructure());
     * dssfiDto.setIdUser(user.getId());
     * dssfiDto.setIdFactureIndiv(result.getId());
     *
     * // try {
     * HttpEntity<DataSortieStockFactureIndivDto> entityCriteres = new
     * HttpEntity<DataSortieStockFactureIndivDto>(
     * dssfiDto, headers);
     * validite = restTemplate.postForObject(
     * this.applicationProperties.getRestUrlGestionStock() +
     * "/api/sorties/facture-individuelle",
     * entityCriteres, Boolean.class);
     *
     * if (!validite) {
     * factureIndividuelService.delete(result.getId());
     * response.setMsg("Echec, enregistrement de la facture.");
     * // throw new Exception("Echec, enregistrement de la facture.");
     * } else {
     * for (int i = 0; i < factureIndivAvecDetailDto.getDfi().size(); i++) {
     * factureIndivAvecDetailDto.getDfi().get(i).setFactureIndividuel(result);
     * detailFactureIndivPrestaService.save(factureIndivAvecDetailDto.getDfi().get(i
     * ));
     * }
     * }
     *
     * /*
     * } catch (Exception e) { factureIndividuelService.delete(result.getId());
     * response.setMsg("Echec, enregistrement de la facture."); // throw new
     * BadRequestAlertException("badgestionstock",ENTITY_NAME, "Echec mise // à jour
     * stock."); }
     */
    /*
     * } else {
     * for (int i = 0; i < factureIndivAvecDetailDto.getDfi().size(); i++) {
     * factureIndivAvecDetailDto.getDfi().get(i).setFactureIndividuel(result);
     * detailFactureIndivPrestaService.save(factureIndivAvecDetailDto.getDfi().get(i
     * ));
     * }
     * }
     *
     * /*
     * } catch (Exception e) { // throw new BadRequestAlertException("",
     * ENTITY_NAME, e.toString()); throw new
     * BadRequestAlertException("Echec, enregistrement de la facture.", ENTITY_NAME,
     * "Echec, enregistrement de la facture."); }
     */

    /*
     * response.setFacture(result);
     * return ResponseEntity
     * .created(new URI("/api/facture-individuels/initiative-gratuite/" +
     * response.getFacture().getId()))
     * .headers(HeaderUtil.createEntityCreationAlert(ENTITY_NAME,
     * response.getFacture().getId().toString()))
     * .body(response);
     * }
     *
     */

    /* AJOUT BIG 20210611 */
    @PutMapping("/facture-individuels/initiative-gratuite/modify")
    @Transactional
    public ResponseEntity<DataResponseFactureIndivDto> modifyFactureIndividuelleIndivInitiativeGratuite(
            @Valid @RequestBody FactureIndivAvecDetailDto factureIndivAvecDetailDto) throws URISyntaxException {
        log.debug("REST request to save MODIF FactureIndividuel with detail : {}", factureIndivAvecDetailDto);

        /** AJOUT BIG - 20210614 ELIMINITATION DE CETTE PARTIE */

        return null;
    }

    /**
     * POST /facture-individuels/details/solde : Create a new factureIndividuel for
     * solde.
     *
     * @param factureIndivAvecDetailDto the factureIndividuelDTO to create
     * @return the ResponseEntity with status 201 (Created) and with body the new
     *         factureIndividuelDTO, or with status 400 (Bad Request) if the
     *         factureIndividuel has already an ID
     * @throws URISyntaxException if the Location URI syntax is incorrect
     */
    @PostMapping("/facture-individuels/details/solde")
    @Transactional
    public ResponseEntity<DataResponseFactureIndivDto> createFactureIndividuelleSolde(
            @Valid @RequestBody FactureIndivAvecDetailDto factureIndivAvecDetailDto) throws URISyntaxException {
        log.debug("REST request to save FactureIndividuel Solde with detail : {}", factureIndivAvecDetailDto);
        if (factureIndivAvecDetailDto.getFi().getId() != null) {
            throw new BadRequestAlertException("A new factureIndividuel cannot already have an ID", ENTITY_NAME,
                    "idexists");
        }

        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add(AUTHORIZATION_HEADER, bearerToken);

        List<DetailFactureIndivPrestaAvecLibelleDto> dfiplsDto = new ArrayList<DetailFactureIndivPrestaAvecLibelleDto>();
        DetailFactureIndivPrestaAvecLibelleDto dfiplDto = new DetailFactureIndivPrestaAvecLibelleDto();
        DataResponseFactureIndivDto response = new DataResponseFactureIndivDto();
        FactureIndividuelDTO result = new FactureIndividuelDTO();
        boolean validite = false;
        boolean temoin = false;

        List<PrestationChoisieDto> prestationsChoisies = factureIndivAvecDetailDto.getPrestationsChoisies();
        // List<PrestationChoisieDto> prestationsChoisiesAvecProduits =
        // factureIndivAvecDetailDto.getPrestationsChoisies();
        List<PrestationChoisieDto> prestationsChoisiesAvecProduits = new ArrayList<PrestationChoisieDto>();
        for (int i = 0; i < prestationsChoisies.size(); i++) {
            dfiplDto = new DetailFactureIndivPrestaAvecLibelleDto();
            dfiplDto.setMontant(prestationsChoisies.get(i).getMontant());
            dfiplDto.setMesure(prestationsChoisies.get(i).getMesure());
            dfiplDto.setPartAssureur(prestationsChoisies.get(i).getPartAssureur());
            dfiplDto.setPartClient(prestationsChoisies.get(i).getPartClient());
            dfiplDto.setPrestation(prestationsChoisies.get(i).getPrestation().getLibelle());
            dfiplDto.setQteNbreJour(prestationsChoisies.get(i).getQteNbreJour());
            dfiplDto.setTauxCouverture(prestationsChoisies.get(i).getTauxCouverture());
            dfiplsDto.add(dfiplDto);
            for (int j = 0; j < prestationsChoisies.get(i).getProduits().size(); j++) {
                temoin = true;
                if (prestationsChoisies.get(i).getProduits().get(j).getQuantiteStock() >= prestationsChoisies.get(i)
                        .getProduits().get(j).getQuantite()
                        && prestationsChoisies.get(i).getProduits().get(j).getEstIdentifiable()) {
                    for (int k = 0; k < prestationsChoisies.get(i).getProduits().get(j).getReferences().size(); k++) {
                        if (prestationsChoisies.get(i).getProduits().get(j).getReferences().get(k).equals("")
                                || prestationsChoisies.get(i).getProduits().get(j).getReferences().get(k) == null) {
                            throw new BadRequestAlertException("BAD_REFERENCE", ENTITY_NAME,
                                    "Vous devez renseigner les références du produit : "
                                            + prestationsChoisies.get(i).getProduits().get(j).getLibelleProduit());
                        } else {
                            // prestationsChoisiesAvecProduits.add(prestationsChoisies.get(i));
                        }
                    }
                } else if (prestationsChoisies.get(i).getProduits().get(j).getQuantiteStock() < prestationsChoisies
                        .get(i).getProduits().get(j).getQuantite()
                        && prestationsChoisies.get(i).getProduits().get(j).getEstIdentifiable()) {
                    throw new BadRequestAlertException("BAD_STOCK", ENTITY_NAME, "Le stock du produit : "
                            + prestationsChoisies.get(i).getProduits().get(j).getLibelleProduit() + " est épuisé.");
                } else if (!prestationsChoisies.get(i).getProduits().get(j).getEstIdentifiable()) {
                    // prestationsChoisiesAvecProduits.add(prestationsChoisies.get(i));
                }
                if (prestationsChoisies.get(i).getProduits() != null
                        && prestationsChoisies.get(i).getProduits().size() > 0) {
                    prestationsChoisiesAvecProduits.add(prestationsChoisies.get(i));
                }
            }
        }

        try {

            // Recherche du prestataire en fonction de l'id de la structure
            HttpEntity<StructureDTO> entityStructureDTO = new HttpEntity<StructureDTO>(headers);
            PrestataireDTO prestataire = new PrestataireDTO();
            ResponseEntity<PrestataireDTO> responseEntityPrestataire = restTemplate.exchange(
                    this.applicationProperties.getRestUrlAdmin() + "/api/prestataires/structure/"
                            + factureIndivAvecDetailDto.getFi().getPrestataireId(),
                    HttpMethod.GET, entityStructureDTO, PrestataireDTO.class);
            prestataire = responseEntityPrestataire.getBody();
            if (prestataire == null) {
                throw new BadRequestAlertException("PRESTATAIRE_INTROUVABLE", ENTITY_NAME, "Prestataire introuvable!");
            }
            factureIndivAvecDetailDto.getFi().setPrestataireId(prestataire.getId());

            // Recherche de l'assureur en fonction de l'id de la structure
            MutuelleDTO mutuelle = new MutuelleDTO();
            ResponseEntity<MutuelleDTO> responseEntityMutuelle = restTemplate.exchange(
                    this.applicationProperties.getRestUrlAdmin() + "/api/mutuelles/structure/"
                            + factureIndivAvecDetailDto.getFi().getAssureurId(),
                    HttpMethod.GET, entityStructureDTO, MutuelleDTO.class);
            mutuelle = responseEntityMutuelle.getBody();
            if (mutuelle == null) {
                throw new BadRequestAlertException("ASSUREUR_INTROUVABLE", ENTITY_NAME, "Assureur introuvable!");
            }
            factureIndivAvecDetailDto.getFi().setAssureurId(mutuelle.getId());

            log.debug("prestationsChoisiesAvecProduits.size() : {}", prestationsChoisiesAvecProduits.size());
            UserInfosDTO user = factureIndivAvecDetailDto.getUserInfos();
            SimpleDateFormat formater = null;
            Date aujourdhui = new Date();
            formater = new SimpleDateFormat("yyyy'-'MM'SD'dd'F'hhmmss");

            Instant currentDate = Instant.now();
            DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy - hh:mm")
                    .withZone(ZoneId.systemDefault());
            factureIndivAvecDetailDto.getFi().setNumero(formater.format(aujourdhui));
            factureIndivAvecDetailDto.getFi().setInsertDate(currentDate);
            factureIndivAvecDetailDto.getFi().setEtat(EtatFactureIndiv.GENERE);
            factureIndivAvecDetailDto.getFi().setNatureFacture(NatureFacture.PRESTATION);
            factureIndivAvecDetailDto.getFi().setInsertUserId(user.getId());
            factureIndivAvecDetailDto.getFi()
                    .setTypeBeneficiaireId(factureIndivAvecDetailDto.getInfosFacture().getTypeBeneficiaireId());
            // Mise à jour de la facture pour la génération du reçu
            try {
                String dateNaissance = "";
                if (factureIndivAvecDetailDto.getInfosFacture().getDateNaissance() != null
                        && !factureIndivAvecDetailDto.getInfosFacture().getDateNaissance().equals("")) {
                    dateNaissance = factureIndivAvecDetailDto.getInfosFacture().getDateNaissance()
                            .format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));
                }
                FactureIndivPdfDTO fipDTO = new FactureIndivPdfDTO(formater.format(aujourdhui),
                        DATE_TIME_FORMATTER.format(currentDate),
                        "" + factureIndivAvecDetailDto.getFi().getServiceTraitant(),
                        "" + factureIndivAvecDetailDto.getFi().getMedecinTraitant(),
                        // infos Etat CIvil Assure
                        "" + factureIndivAvecDetailDto.getFi().getTypePiece(),
                        "" + factureIndivAvecDetailDto.getFi().getNimeroPiece(),
                        "" + factureIndivAvecDetailDto.getInfosFacture().getNom(),
                        "" + factureIndivAvecDetailDto.getInfosFacture().getPrenom(), "" + dateNaissance,
                        "" + factureIndivAvecDetailDto.getInfosFacture().getLieuNaissance(),
                        "" + factureIndivAvecDetailDto.getInfosFacture().getGenre(),
                        "" + factureIndivAvecDetailDto.getInfosFacture().getAdresse(),
                        "" + factureIndivAvecDetailDto.getInfosFacture().getTelephone(),
                        // infos Assure
                        "" + factureIndivAvecDetailDto.getInfosFacture().getImmatriculation(),
                        "" + factureIndivAvecDetailDto.getInfosFacture().getCodeAssure(),
                        "" + factureIndivAvecDetailDto.getInfosFacture().getImmatriculation(),
                        "" + factureIndivAvecDetailDto.getInfosFacture().getRegime(),
                        "" + factureIndivAvecDetailDto.getInfosFacture().getStructureAffiliation(),
                        "" + factureIndivAvecDetailDto.getInfosFacture().getTypeBeneficiaire(), "",
                        // infos Accompagnant
                        "" + factureIndivAvecDetailDto.getFi().getAccompagnantNom(),
                        "" + factureIndivAvecDetailDto.getFi().getAccompagnantPrenom(),
                        "" + factureIndivAvecDetailDto.getFi().getAccompagnantTel(),
                        // Infos Point de prestatation
                        "" + factureIndivAvecDetailDto.getUserInfos().getCodeStructure(),
                        "" + factureIndivAvecDetailDto.getUserInfos().getLibelleStructure(),
                        // infos prestation
                        dfiplsDto,
                        // Infos Montant
                        factureIndivAvecDetailDto.getFi().getMontant(),
                        factureIndivAvecDetailDto.getFi().getTiersPayant(),
                        factureIndivAvecDetailDto.getFi().getTicketModerateur(),
                        user.getFirstName() + " " + user.getLastName());
                ObjectMapper mapper = new ObjectMapper();
                // mapper.disable(JsonParser.Feature.ALLOW_UNQUOTED_FIELD_NAMES);
                DataOjectDto doDTO = new DataOjectDto(fipDTO, "");
                factureIndivAvecDetailDto.getFi()
                        .setDataObject(mapper.writerWithDefaultPrettyPrinter().writeValueAsString(doDTO));
            } catch (Exception e) {
                // throw new BadRequestAlertException("ERREUR_PDF", ENTITY_NAME,
                // e.getMessage());
                throw new BadRequestAlertException("ERREUR_PDF", ENTITY_NAME,
                        "Erreur enregistrement les informations du pdf de la facture.");
                // throw new BadRequestAlertException("", ENTITY_NAME, "Echec, Mise à jour de la
                // facture pour la génération du reçu.");
            }
            result = factureIndividuelService.save(factureIndivAvecDetailDto.getFi());

            if (temoin) {
                // Request to return JSON format
                headers.setContentType(MediaType.APPLICATION_JSON);
                headers.add(AUTHORIZATION_HEADER, bearerToken);

                DataSortieStockFactureIndivDto dssfiDto = new DataSortieStockFactureIndivDto();
                dssfiDto.setPrestations(prestationsChoisiesAvecProduits);
                dssfiDto.setIdStructure(user.getIdStructure());
                dssfiDto.setIdUser(user.getId());
                dssfiDto.setIdFactureIndiv(result.getId());

                try {
                    HttpEntity<DataSortieStockFactureIndivDto> entityCriteres = new HttpEntity<DataSortieStockFactureIndivDto>(
                            dssfiDto, headers);
                    validite = restTemplate.postForObject(
                            this.applicationProperties.getRestUrlGestionStock() + "/api/sorties/facture-individuelle",
                            entityCriteres, Boolean.class);

                    if (!validite) {
                        factureIndividuelService.delete(result.getId());
                        response.setMsg("Echec, enregistrement de la facture.");
                        // throw new Exception("Echec, enregistrement de la facture.");
                    } else {
                        for (int i = 0; i < factureIndivAvecDetailDto.getDfi().size(); i++) {
                            factureIndivAvecDetailDto.getDfi().get(i).setFactureIndividuel(result);
                            detailFactureIndivPrestaService.save(factureIndivAvecDetailDto.getDfi().get(i));
                        }
                    }

                } catch (Exception e) {
                    factureIndividuelService.delete(result.getId());
                    response.setMsg("Echec, enregistrement de la facture.");
                    // throw new BadRequestAlertException("badgestionstock",ENTITY_NAME, "Echec mise
                    // à jour stock.");
                }
            } else {
                for (int i = 0; i < factureIndivAvecDetailDto.getDfi().size(); i++) {
                    factureIndivAvecDetailDto.getDfi().get(i).setFactureIndividuel(result);
                    detailFactureIndivPrestaService.save(factureIndivAvecDetailDto.getDfi().get(i));
                }
            }
        } catch (Exception e) {
            // throw new BadRequestAlertException("", ENTITY_NAME, e.toString());
            throw new BadRequestAlertException("Echec, enregistrement de la facture.", ENTITY_NAME,
                    "Echec, enregistrement de la facture.");
        }

        response.setFacture(result);
        return ResponseEntity.created(new URI("/api/facture-individuels/details/" + response.getFacture().getId()))
                .headers(HeaderUtil.createEntityCreationAlert(ENTITY_NAME, response.getFacture().getId().toString()))
                .body(response);
    }

    // palmares udam//////////////////////
    @GetMapping("/facture-individuels/palmaresUdam")
    public ResponseEntity<PalmaresUdamDto> palmaresUdam(
            @RequestParam(value = "assureurId") Long assureurId, @RequestParam(value = "dateDebut") LocalDate dateDebut,
            @RequestParam(value = "dateFin") LocalDate dateFin) {
        log.debug("assureurId = {}, dateDebut = {}, dateFin = {}", assureurId, dateDebut, dateFin);

        // Instant instantDateDebut =
        // dateDebut.atStartOfDay(ZoneId.systemDefault()).toInstant();
        // Instant instantDateFin =
        // dateFin.atStartOfDay(ZoneId.systemDefault()).toInstant();
        // log.debug("assureurId = {}, instantDateDebut = {}, instantDateFin = {}",
        // assureurId, instantDateDebut,
        // instantDateFin);

        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add(AUTHORIZATION_HEADER, bearerToken);
        HttpEntity<BeneficiaireDTO> requestEntityBeneficiaireDTO = new HttpEntity<>(headers);
        HttpEntity<PrestationDTO> requestEntityPrestationDTO = new HttpEntity<>(headers);
        HttpEntity<PrestataireDTO> requestEntityPrestataireDTO = new HttpEntity<>(headers);

        // log.debug("assureurId = {}, InstantdateDebut = {}, InstantdateFin = {}",
        // assureurId, instantDateDebut,
        // instantDateFin);
        List<PalmaresBenefUdamDto> nb = factureIndividuelService.findPlusGrandConsomateurUdam(assureurId,
                dateDebut, dateFin);
        log.debug("nbttttt = {},nb.isEmpty()", nb, (!(nb.isEmpty())));
        if (!(nb.isEmpty())) {
            PalmaresBenefUdamDto plusgrand = Collections.max(nb, Comparator.comparing(s -> s.getNbrFacture()));
            log.debug("plusgrand = {}", plusgrand);
            BeneficiaireDTO beneficiaireDTO = new BeneficiaireDTO();
            log.debug("getIdBeneficiaire() = {}", plusgrand.getIdBeneficiaire());

            if (plusgrand.getIdBeneficiaire() != null) {
                try {
                    ResponseEntity<BeneficiaireDTO> responseEntityBeneficiaireDTO = restTemplate.exchange(
                            applicationProperties.getRestUrlGestUdam() + "/api/beneficiaires/"
                                    + plusgrand.getIdBeneficiaire(),
                            HttpMethod.GET, requestEntityBeneficiaireDTO, BeneficiaireDTO.class);
                    beneficiaireDTO = responseEntityBeneficiaireDTO.getBody();
                    log.debug("beneficiaireDTO = {}", beneficiaireDTO);

                } catch (Exception e) {
                    e.getMessage();
                    // TODO: handle exception
                }

            }

            log.debug("beneficiaireDTO2 = {}", beneficiaireDTO);
            if (beneficiaireDTO != null) {
                plusgrand.setBeneficiaire(beneficiaireDTO);
            }
            List<PalmaresBenefUdamDto> nbPresta = factureIndividuelService
                    .findPlusGrandConsomateurPrestationUdam(assureurId, dateDebut, dateFin);
            log.debug("nbPresta = {}", nbPresta);
            PalmaresBenefUdamDto plusgrandPresta = Collections.max(nbPresta,
                    Comparator.comparing(s -> s.getNbrPrestation()));
            log.debug("plusgrand = {}", plusgrand);
            BeneficiaireDTO beneficiaireDTOP = new BeneficiaireDTO();
            if (plusgrandPresta.getIdBeneficiaire() != null) {
                try {
                    ResponseEntity<BeneficiaireDTO> responseEntityBeneficiaireDTO = restTemplate.exchange(
                            applicationProperties.getRestUrlGestUdam() + "/api/beneficiaires/"
                                    + plusgrandPresta.getIdBeneficiaire(),
                            HttpMethod.GET, requestEntityBeneficiaireDTO, BeneficiaireDTO.class);
                    beneficiaireDTOP = responseEntityBeneficiaireDTO.getBody();

                } catch (Exception e) {
                    e.getMessage();
                    // TODO: handle exception
                }

            }

            if (beneficiaireDTOP != null) {
                plusgrandPresta.setBeneficiaire(beneficiaireDTOP);
            }

            // structure

            HttpEntity<PrestataireDTO> requestEntityPrestataireDTO1 = new HttpEntity<>(headers);
            /*
             * log.debug("assureurId = {}, InstantdateDebut = {}, InstantdateFin = {}",
             * assureurId, instantDateDebut,
             * instantDateFin);
             */
            List<PalmaresPrestataireDto> nbPrestatairePrestation = factureIndividuelService
                    .findPalmaresPrestatairePrestationUdam(assureurId, dateDebut, dateFin);
            PalmaresPrestataireDto plusgrandStructure = Collections.max(nbPrestatairePrestation,
                    Comparator.comparing(s -> s.getNbrPrestation()));

            PrestataireDTO prestataireDTO1 = new PrestataireDTO();
            ResponseEntity<PrestataireDTO> responseEntityPrestataireDTO1 = restTemplate.exchange(
                    this.applicationProperties.getRestUrlAdmin() + "/api/prestataires/"
                            + plusgrandStructure.getIdPrestataire(),
                    HttpMethod.GET, requestEntityPrestataireDTO1, PrestataireDTO.class);
            prestataireDTO1 = responseEntityPrestataireDTO1.getBody();
            if (prestataireDTO1 != null) {
                plusgrandStructure.setPrestataire(prestataireDTO1);
            }
            log.debug("plus garnd+++ = {},prestataireDTO1={}", plusgrandStructure, prestataireDTO1);

            // acte plus prescrit
            List<PalmaresPrestataireDto> nbPrestataireActes = factureIndividuelService
                    .findPalmaredPrestataireActesUdam(assureurId, dateDebut, dateFin);
            PalmaresPrestataireDto plusPrescitPrestataireActe = Collections.max(nbPrestataireActes,
                    Comparator.comparing(s -> s.getNbrPrestation()));
            log.debug("plusPrescitPrestataireActe = {}", plusPrescitPrestataireActe.getNbrPrestation());

            PrestationDTO prestationDTO = new PrestationDTO();
            ResponseEntity<PrestationDTO> responseEntityPrestationDTO = restTemplate.exchange(
                    this.applicationProperties.getRestUrlAdmin() + "/api/prestations/"
                            + plusPrescitPrestataireActe.getPrestationId(),
                    HttpMethod.GET, requestEntityPrestationDTO, PrestationDTO.class);
            prestationDTO = responseEntityPrestationDTO.getBody();
            log.debug("prestationDTO = {}", prestationDTO);
            if (prestationDTO != null) {
                plusPrescitPrestataireActe.setPrestation(prestationDTO);
            }
            // acteplus chers
            List<PalmaresPrestataireDto> nbPrestataireActePlusChers = factureIndividuelService
                    .findPalmaredPrestataireActesUdam(assureurId, dateDebut, dateFin);
            PalmaresPrestataireDto plusCherPrestataireActe = Collections.max(nbPrestataireActePlusChers,
                    Comparator.comparing(s -> s.getMontantPrestation()));
            log.debug("plusCherPrestataireActe = {}", plusCherPrestataireActe);
            PrestationDTO prestation1DTO = new PrestationDTO();
            ResponseEntity<PrestationDTO> responseEntityPrestation1DTO = restTemplate.exchange(
                    this.applicationProperties.getRestUrlAdmin() + "/api/prestations/"
                            + plusCherPrestataireActe.getPrestationId(),
                    HttpMethod.GET, requestEntityPrestationDTO, PrestationDTO.class);
            prestation1DTO = responseEntityPrestation1DTO.getBody();
            if (prestation1DTO != null) {
                plusCherPrestataireActe.setPrestation(prestation1DTO);
            }

            PalmaresUdamDto palmares = new PalmaresUdamDto();
            palmares.setNomBen(beneficiaireDTO.getNom());
            palmares.setPrenomBen(beneficiaireDTO.getPrenom());
            palmares.setNomBenP(beneficiaireDTOP.getNom());
            palmares.setPrenomBenP(beneficiaireDTOP.getPrenom());
            palmares.setMontantTotalFactureBenef(plusgrand.getMontantTotalFactureBeneficiaire());
            palmares.setNbFacture(plusgrand.getNbrFacture());
            palmares.setNbrPrestation(plusgrandPresta.getNbrPrestation());
            palmares.setActePlusPrescritLib(plusPrescitPrestataireActe.getPrestation().getLibelle());
            palmares.setActePlusPrescritNbPrestation(plusPrescitPrestataireActe.getNbrPrestation());
            palmares.setActePlusCherLib(plusCherPrestataireActe.getPrestation().getLibelle());
            palmares.setActePlusCherMontant(plusCherPrestataireActe.getMontantPrestation());
            palmares.setStructureLib(plusgrandStructure.getPrestataire().getPyramideSanitaire().getLibelle());
            palmares.setNbPrestationStructure(plusgrandStructure.getNbrPrestation());

            log.debug("palmares3333 = {}", palmares);
            return ResponseEntity.ok().headers(headers).body(palmares);
            // return ResponseUtil.wrapOrNotFound(palmares);
        } else {
            throw new BadRequestAlertException("Pas de données pour cette période", ENTITY_NAME,
                    "Pas de données pour cette période");
        }

    }

    ////////////////////// fin ///////////////////////

    // palmares consommateur pour udam

    /*
     * @GetMapping("/facture-individuels/palmares-consomateurUdam")
     * public ResponseEntity<PalmaresBenefUdamDto> findPlusGrandConsomateurUdam(
     *
     * @RequestParam(value = "assureurId") Long assureurId, @RequestParam(value =
     * "dateDebut") LocalDate dateDebut,
     *
     * @RequestParam(value = "dateFin") LocalDate dateFin) {
     * log.debug("assureurId = {}, dateDebut = {}, dateFin = {}", assureurId,
     * dateDebut, dateFin);
     *
     * Instant instantDateDebut =
     * dateDebut.atStartOfDay(ZoneId.systemDefault()).toInstant();
     * Instant instantDateFin =
     * dateFin.atStartOfDay(ZoneId.systemDefault()).toInstant();
     *
     * RestTemplate restTemplate = new RestTemplate();
     * HttpHeaders headers = new HttpHeaders();
     * String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
     * headers.setContentType(MediaType.APPLICATION_JSON);
     * headers.add(AUTHORIZATION_HEADER, bearerToken);
     * HttpEntity<BeneficiaireDTO> requestEntityBeneficiaireDTO = new
     * HttpEntity<>(headers);
     * log.debug("assureurId = {}, InstantdateDebut = {}, InstantdateFin = {}",
     * assureurId, instantDateDebut,
     * instantDateFin);
     * List<PalmaresBenefUdamDto> nb =
     * factureIndividuelService.findPlusGrandConsomateurUdam(assureurId,
     * instantDateDebut, instantDateFin);
     * log.debug("nbttttt = {}", nb);
     * PalmaresBenefUdamDto plusgrand = Collections.max(nb, Comparator.comparing(s
     * -> s.getNbrFacture()));
     * log.debug("plusgrand = {}", plusgrand);
     * BeneficiaireDTO beneficiaireDTO = new BeneficiaireDTO();
     * log.debug("getIdBeneficiaire() = {}", plusgrand.getIdBeneficiaire());
     *
     * if (plusgrand.getIdBeneficiaire() != null) {
     * try {
     * ResponseEntity<BeneficiaireDTO> responseEntityBeneficiaireDTO =
     * restTemplate.exchange(
     * applicationProperties.getRestUrlGestUdam() + "/api/beneficiaires/"
     * + plusgrand.getIdBeneficiaire(),
     * HttpMethod.GET, requestEntityBeneficiaireDTO, BeneficiaireDTO.class);
     * beneficiaireDTO = responseEntityBeneficiaireDTO.getBody();
     * log.debug("beneficiaireDTO = {}", beneficiaireDTO);
     *
     * } catch (Exception e) {
     * e.getMessage();
     * // TODO: handle exception
     * }
     *
     * }
     *
     * log.debug("beneficiaireDTO2 = {}", beneficiaireDTO);
     * if (beneficiaireDTO != null) {
     * plusgrand.setBeneficiaire(beneficiaireDTO);
     * }
     *
     * Optional<PalmaresBenefUdamDto> optionalBenef = Optional.of(plusgrand);
     *
     * return ResponseUtil.wrapOrNotFound(optionalBenef);
     * }
     *
     * // palmaresPrestation udam
     *
     * @GetMapping("/facture-individuels/palmares-prestationUdam")
     * public PalmaresBenefUdamDto findPlusGrandConsomateurPrestationUdam(
     *
     * @RequestParam(value = "assureurId") Long assureurId,
     *
     * @RequestParam(value = "dateDebut") LocalDate dateDebut,
     *
     * @RequestParam(value = "dateFin") LocalDate dateFin) {
     * log.debug("assureurId = {}, dateDebut = {}, dateFin = {}", assureurId,
     * dateDebut, dateFin);
     * if (assureurId== null||dateDebut==null||dateFin==null) {
     * throw new BadRequestAlertException("Les paramètres ne doivent pas être null",
     * ENTITY_NAME, "nomempty");
     * }
     *
     * Instant instantDateDebut =
     * dateDebut.atStartOfDay(ZoneId.systemDefault()).toInstant();
     * Instant instantDateFin =
     * dateFin.atStartOfDay(ZoneId.systemDefault()).toInstant();
     *
     * RestTemplate restTemplate = new RestTemplate();
     * HttpHeaders headers = new HttpHeaders();
     * String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
     * headers.setContentType(MediaType.APPLICATION_JSON);
     * headers.add(AUTHORIZATION_HEADER, bearerToken);
     * HttpEntity<BeneficiaireDTO> requestEntityBeneficiaireDTO = new
     * HttpEntity<>(headers);
     * log.debug("assureurId = {}, InstantdateDebut = {}, InstantdateFin = {}",
     * assureurId, instantDateDebut,
     * instantDateFin);
     * List<PalmaresBenefUdamDto> nbPresta = factureIndividuelService
     * .findPlusGrandConsomateurPrestationUdam(assureurId, instantDateDebut,
     * instantDateFin);
     * log.debug("nbPresta = {}", nbPresta);
     * PalmaresBenefUdamDto plusgrand = Collections.max(nbPresta,
     * Comparator.comparing(s -> s.getNbrPrestation()));
     * if (plusgrand!=null){
     * log.debug("plusgrand = {}", plusgrand);
     * BeneficiaireDTO beneficiaireDTO = new BeneficiaireDTO();
     * if (plusgrand.getIdBeneficiaire() != null) {
     * try {
     * ResponseEntity<BeneficiaireDTO> responseEntityBeneficiaireDTO =
     * restTemplate.exchange(
     * applicationProperties.getRestUrlGestUdam() + "/api/beneficiaires/"
     * + plusgrand.getIdBeneficiaire(),
     * HttpMethod.GET, requestEntityBeneficiaireDTO, BeneficiaireDTO.class);
     * beneficiaireDTO = responseEntityBeneficiaireDTO.getBody();
     *
     * } catch (Exception e) {
     * e.getMessage();
     * // TODO: handle exception
     * }
     *
     * }
     *
     * if (beneficiaireDTO != null) {
     * plusgrand.setBeneficiaire(beneficiaireDTO);
     * }
     *
     * return plusgrand;
     * }else{
     * throw new BadRequestAlertException("Ces données n'exitent pas! ",
     * ENTITY_NAME, "nomempty");
     * }
     *
     * }
     */
    //////////////////////////////////////////// Fin udam
    //////////////////////////////////////////// ///////////////////////////////////

    ////// PALMARES MHS

    @GetMapping("/facture-individuels/palmares-consomateur")
    public ResponseEntity<PalmaresBenefDto> findPlusGrandConsomateur(
            @RequestParam(value = "assureurId") Long assureurId, @RequestParam(value = "dateDebut") LocalDate dateDebut,
            @RequestParam(value = "dateFin") LocalDate dateFin) {
        log.debug("assureurId = {}, dateDebut = {}, dateFin = {}", assureurId, dateDebut, dateFin);

        Instant instantDateDebut = dateDebut.atStartOfDay(ZoneId.systemDefault()).toInstant();
        Instant instantDateFin = dateFin.atStartOfDay(ZoneId.systemDefault()).toInstant();

        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add(AUTHORIZATION_HEADER, bearerToken);
        HttpEntity<PersonnePhysiqueDTO> requestEntityPersonnePhysiqueDTO = new HttpEntity<>(headers);
        log.debug("assureurId = {}, InstantdateDebut = {}, InstantdateFin = {}", assureurId, instantDateDebut,
                instantDateFin);
        List<PalmaresBenefDto> nb = factureIndividuelService.findPlusGrandConsomateur(assureurId, instantDateDebut,
                instantDateFin);
        PalmaresBenefDto plusgrand = Collections.max(nb, Comparator.comparing(s -> s.getNbrFacture()));
        PersonnePhysiqueDTO personnePhysiqueDTO = new PersonnePhysiqueDTO();
        ResponseEntity<PersonnePhysiqueDTO> responseEntityPersonnePhysiqueDTO = restTemplate.exchange(
                this.applicationProperties.getRestUrlGestam() + "/api/personne-physiques/"
                        + plusgrand.getIdPersonnePhysique(),
                HttpMethod.GET, requestEntityPersonnePhysiqueDTO, PersonnePhysiqueDTO.class);
        personnePhysiqueDTO = responseEntityPersonnePhysiqueDTO.getBody();
        if (personnePhysiqueDTO != null) {
            plusgrand.setPersonnePhysique(personnePhysiqueDTO);
        }

        Optional<PalmaresBenefDto> optionalBenef = Optional.of(plusgrand);

        return ResponseUtil.wrapOrNotFound(optionalBenef);
    }

    @GetMapping("/facture-individuels/palmares-prestation")
    public PalmaresBenefDto findPlusGrandConsomateurPrestation(@RequestParam(value = "assureurId") Long assureurId,
            @RequestParam(value = "dateDebut") LocalDate dateDebut,
            @RequestParam(value = "dateFin") LocalDate dateFin) {
        log.debug("assureurId = {}, dateDebut = {}, dateFin = {}", assureurId, dateDebut, dateFin);

        Instant instantDateDebut = dateDebut.atStartOfDay(ZoneId.systemDefault()).toInstant();
        Instant instantDateFin = dateFin.atStartOfDay(ZoneId.systemDefault()).toInstant();

        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add(AUTHORIZATION_HEADER, bearerToken);
        HttpEntity<PersonnePhysiqueDTO> requestEntityPersonnePhysiqueDTO = new HttpEntity<>(headers);
        log.debug("assureurId = {}, InstantdateDebut = {}, InstantdateFin = {}", assureurId, instantDateDebut,
                instantDateFin);
        List<PalmaresBenefDto> nbPresta = factureIndividuelService.findPlusGrandConsomateurPrestation(assureurId,
                instantDateDebut, instantDateFin);
        PalmaresBenefDto plusgrand = Collections.max(nbPresta, Comparator.comparing(s -> s.getNbrPrestation()));

        PersonnePhysiqueDTO personnePhysiqueDTO = new PersonnePhysiqueDTO();
        ResponseEntity<PersonnePhysiqueDTO> responseEntityPersonnePhysiqueDTO = restTemplate.exchange(
                this.applicationProperties.getRestUrlGestam() + "/api/personne-physiques/"
                        + plusgrand.getIdPersonnePhysique(),
                HttpMethod.GET, requestEntityPersonnePhysiqueDTO, PersonnePhysiqueDTO.class);
        personnePhysiqueDTO = responseEntityPersonnePhysiqueDTO.getBody();
        if (personnePhysiqueDTO != null) {
            plusgrand.setPersonnePhysique(personnePhysiqueDTO);
        }

        return plusgrand;
    }

    @GetMapping("/facture-individuels/palmares-prestataire")
    public PalmaresPrestataireDto findPalmaresPrestataire(@RequestParam(value = "assureurId") Long assureurId,
            @RequestParam(value = "dateDebut") LocalDate dateDebut, @RequestParam(value = "dateFin") LocalDate dateFin,
            @RequestParam(value = "natureFacture") String natureFacture) {
        log.debug("assureurId = {}, dateDebut = {}, dateFin = {}", assureurId, dateDebut, dateFin);

        Instant instantDateDebut = dateDebut.atStartOfDay(ZoneId.systemDefault()).toInstant();
        Instant instantDateFin = dateFin.atStartOfDay(ZoneId.systemDefault()).toInstant();

        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add(AUTHORIZATION_HEADER, bearerToken);
        HttpEntity<PrestataireDTO> requestEntityPrestataireDTO = new HttpEntity<>(headers);
        log.debug("assureurId = {}, InstantdateDebut = {}, InstantdateFin = {}", assureurId, instantDateDebut,
                instantDateFin);
        List<PalmaresPrestataireDto> nbPrestataire = factureIndividuelService.findPalmaresPrestataire(assureurId,
                instantDateDebut, instantDateFin, natureFacture);
        PalmaresPrestataireDto plusgrand = Collections.max(nbPrestataire, Comparator.comparing(s -> s.getNbrFacture()));

        PrestataireDTO prestataireDTO = new PrestataireDTO();
        ResponseEntity<PrestataireDTO> responseEntityPrestataireDTO = restTemplate.exchange(
                this.applicationProperties.getRestUrlAdmin() + "/api/prestataires/" + plusgrand.getIdPrestataire(),
                HttpMethod.GET, requestEntityPrestataireDTO, PrestataireDTO.class);
        prestataireDTO = responseEntityPrestataireDTO.getBody();
        if (prestataireDTO != null) {
            plusgrand.setPrestataire(prestataireDTO);
        }

        return plusgrand;
    }

    @GetMapping("/facture-individuels/palmares-prestataireUdam")
    public PalmaresPrestataireDto findPalmaresPrestataireUdam(@RequestParam(value = "assureurId") Long assureurId,
            @RequestParam(value = "dateDebut") LocalDate dateDebut, @RequestParam(value = "dateFin") LocalDate dateFin,
            @RequestParam(value = "natureFacture") String natureFacture) {
        log.debug("assureurId = {}, dateDebut = {}, dateFin = {}", assureurId, dateDebut, dateFin);

        // Instant instantDateDebut =
        // dateDebut.atStartOfDay(ZoneId.systemDefault()).toInstant();
        // Instant instantDateFin =
        // dateFin.atStartOfDay(ZoneId.systemDefault()).toInstant();

        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add(AUTHORIZATION_HEADER, bearerToken);
        HttpEntity<PrestataireDTO> requestEntityPrestataireDTO = new HttpEntity<>(headers);

        List<PalmaresPrestataireDto> nbPrestataire = factureIndividuelService.findPalmaresPrestataireUdam(assureurId,
                dateDebut, dateFin, natureFacture);
        PalmaresPrestataireDto plusgrand = Collections.max(nbPrestataire, Comparator.comparing(s -> s.getNbrFacture()));

        PrestataireDTO prestataireDTO = new PrestataireDTO();
        ResponseEntity<PrestataireDTO> responseEntityPrestataireDTO = restTemplate.exchange(
                this.applicationProperties.getRestUrlAdmin() + "/api/prestataires/" + plusgrand.getIdPrestataire(),
                HttpMethod.GET, requestEntityPrestataireDTO, PrestataireDTO.class);
        prestataireDTO = responseEntityPrestataireDTO.getBody();
        if (prestataireDTO != null) {
            plusgrand.setPrestataire(prestataireDTO);
        }

        return plusgrand;
    }

    @GetMapping("/facture-individuels/palmares-prestataire-prestation")
    public PalmaresPrestataireDto findPalmaresPrestatairePrestation(@RequestParam(value = "assureurId") Long assureurId,
            @RequestParam(value = "dateDebut") LocalDate dateDebut,
            @RequestParam(value = "dateFin") LocalDate dateFin) {
        log.debug("assureurId = {}, dateDebut = {}, dateFin = {}", assureurId, dateDebut, dateFin);

        Instant instantDateDebut = dateDebut.atStartOfDay(ZoneId.systemDefault()).toInstant();
        Instant instantDateFin = dateFin.atStartOfDay(ZoneId.systemDefault()).toInstant();

        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add(AUTHORIZATION_HEADER, bearerToken);
        HttpEntity<PrestataireDTO> requestEntityPrestataireDTO = new HttpEntity<>(headers);
        log.debug("assureurId = {}, InstantdateDebut = {}, InstantdateFin = {}", assureurId, instantDateDebut,
                instantDateFin);
        List<PalmaresPrestataireDto> nbPrestatairePrestation = factureIndividuelService
                .findPalmaresPrestatairePrestation(assureurId, instantDateDebut, instantDateFin);
        PalmaresPrestataireDto plusgrand = Collections.max(nbPrestatairePrestation,
                Comparator.comparing(s -> s.getNbrPrestation()));

        PrestataireDTO prestataireDTO = new PrestataireDTO();
        ResponseEntity<PrestataireDTO> responseEntityPrestataireDTO = restTemplate.exchange(
                this.applicationProperties.getRestUrlAdmin() + "/api/prestataires/" + plusgrand.getIdPrestataire(),
                HttpMethod.GET, requestEntityPrestataireDTO, PrestataireDTO.class);
        prestataireDTO = responseEntityPrestataireDTO.getBody();
        if (prestataireDTO != null) {
            plusgrand.setPrestataire(prestataireDTO);
        }
        log.debug("plus garnd+++1 = {}", plusgrand);
        return plusgrand;
    }

    @GetMapping("/facture-individuels/palmares-prestataire-pharmacie")
    public PalmaresPrestaPharmaDto findPalmaresPrestatairePharmacie(@RequestParam(value = "assureurId") Long assureurId,
            @RequestParam(value = "dateDebut") LocalDate dateDebut,
            @RequestParam(value = "dateFin") LocalDate dateFin) {
        log.debug("assureurId = {}, dateDebut = {}, dateFin = {}", assureurId, dateDebut, dateFin);

        Instant instantDateDebut = dateDebut.atStartOfDay(ZoneId.systemDefault()).toInstant();
        Instant instantDateFin = dateFin.atStartOfDay(ZoneId.systemDefault()).toInstant();

        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add(AUTHORIZATION_HEADER, bearerToken);
        HttpEntity<PrestataireDTO> requestEntityPrestataireDTO = new HttpEntity<>(headers);
        log.debug("assureurId = {}, InstantdateDebut = {}, InstantdateFin = {}", assureurId, instantDateDebut,
                instantDateFin);
        List<PalmaresPrestaPharmaDto> nbPrestatairePharmacie = factureIndividuelService
                .findPalmaresPrestatairePharmacie(assureurId, instantDateDebut, instantDateFin);
        PalmaresPrestaPharmaDto plusgrand = Collections.max(nbPrestatairePharmacie,
                Comparator.comparing(s -> s.getNbrOrdonnance()));

        PrestataireDTO prestataireDTO = new PrestataireDTO();
        ResponseEntity<PrestataireDTO> responseEntityPrestataireDTO = restTemplate.exchange(
                this.applicationProperties.getRestUrlAdmin() + "/api/prestataires/" + plusgrand.getIdPrestataire(),
                HttpMethod.GET, requestEntityPrestataireDTO, PrestataireDTO.class);
        prestataireDTO = responseEntityPrestataireDTO.getBody();
        if (prestataireDTO != null) {
            plusgrand.setPrestataire(prestataireDTO);
        }

        return plusgrand;
    }

    @GetMapping("/facture-individuels/palmares-prestataire-actes-plusPrescrit")
    public PalmaresPrestataireDto findPalmaredPrestataireActesPlusPrescrit(
            @RequestParam(value = "assureurId") Long assureurId, @RequestParam(value = "dateDebut") LocalDate dateDebut,
            @RequestParam(value = "dateFin") LocalDate dateFin) {
        log.debug("assureurId = {}, dateDebut = {}, dateFin = {}", assureurId, dateDebut, dateFin);

        Instant instantDateDebut = dateDebut.atStartOfDay(ZoneId.systemDefault()).toInstant();
        Instant instantDateFin = dateFin.atStartOfDay(ZoneId.systemDefault()).toInstant();

        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add(AUTHORIZATION_HEADER, bearerToken);
        HttpEntity<PrestationDTO> requestEntityPrestationDTO = new HttpEntity<>(headers);
        log.debug("assureurId = {}, InstantdateDebut = {}, InstantdateFin = {}", assureurId, instantDateDebut,
                instantDateFin);
        List<PalmaresPrestataireDto> nbPrestataireActes = factureIndividuelService
                .findPalmaredPrestataireActes(assureurId, instantDateDebut, instantDateFin);
        PalmaresPrestataireDto plusPrescitPrestataireActe = Collections.max(nbPrestataireActes,
                Comparator.comparing(s -> s.getNbrPrestation()));

        PrestationDTO prestationDTO = new PrestationDTO();
        ResponseEntity<PrestationDTO> responseEntityPrestationDTO = restTemplate.exchange(
                this.applicationProperties.getRestUrlAdmin() + "/api/prestations/"
                        + plusPrescitPrestataireActe.getPrestationId(),
                HttpMethod.GET, requestEntityPrestationDTO, PrestationDTO.class);
        prestationDTO = responseEntityPrestationDTO.getBody();
        if (prestationDTO != null) {
            plusPrescitPrestataireActe.setPrestation(prestationDTO);
        }

        return plusPrescitPrestataireActe;
    }

    @GetMapping("/facture-individuels/palmares-prestataire-actes-plusCher")
    public PalmaresPrestataireDto findPalmaredPrestataireActesPlusCher(
            @RequestParam(value = "assureurId") Long assureurId, @RequestParam(value = "dateDebut") LocalDate dateDebut,
            @RequestParam(value = "dateFin") LocalDate dateFin) {
        log.debug("assureurId = {}, dateDebut = {}, dateFin = {}", assureurId, dateDebut, dateFin);

        Instant instantDateDebut = dateDebut.atStartOfDay(ZoneId.systemDefault()).toInstant();
        Instant instantDateFin = dateFin.atStartOfDay(ZoneId.systemDefault()).toInstant();

        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add(AUTHORIZATION_HEADER, bearerToken);
        HttpEntity<PrestationDTO> requestEntityPrestationDTO = new HttpEntity<>(headers);
        log.debug("assureurId = {}, InstantdateDebut = {}, InstantdateFin = {}", assureurId, instantDateDebut,
                instantDateFin);
        List<PalmaresPrestataireDto> nbPrestataireActes = factureIndividuelService
                .findPalmaredPrestataireActes(assureurId, instantDateDebut, instantDateFin);
        PalmaresPrestataireDto plusCherPrestataireActe = Collections.max(nbPrestataireActes,
                Comparator.comparing(s -> s.getMontantPrestation()));

        PrestationDTO prestationDTO = new PrestationDTO();
        ResponseEntity<PrestationDTO> responseEntityPrestationDTO = restTemplate.exchange(
                this.applicationProperties.getRestUrlAdmin() + "/api/prestations/"
                        + plusCherPrestataireActe.getPrestationId(),
                HttpMethod.GET, requestEntityPrestationDTO, PrestationDTO.class);
        prestationDTO = responseEntityPrestationDTO.getBody();
        if (prestationDTO != null) {
            plusCherPrestataireActe.setPrestation(prestationDTO);
        }

        return plusCherPrestataireActe;
    }

    @GetMapping("/facture-individuels/palmares-prestataire-medicament-plusPrescrit")
    public PalmaresPrestaPharmaDto findPalmaresPrestataireOrdonnanceMedicPlusPrescrit(
            @RequestParam(value = "assureurId") Long assureurId, @RequestParam(value = "dateDebut") LocalDate dateDebut,
            @RequestParam(value = "dateFin") LocalDate dateFin) {
        log.debug("assureurId = {}, dateDebut = {}, dateFin = {}", assureurId, dateDebut, dateFin);

        Instant instantDateDebut = dateDebut.atStartOfDay(ZoneId.systemDefault()).toInstant();
        Instant instantDateFin = dateFin.atStartOfDay(ZoneId.systemDefault()).toInstant();

        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add(AUTHORIZATION_HEADER, bearerToken);
        HttpEntity<PrestationDTO> requestEntityPrestationDTO = new HttpEntity<>(headers);
        log.debug("assureurId = {}, InstantdateDebut = {}, InstantdateFin = {}", assureurId, instantDateDebut,
                instantDateFin);
        List<PalmaresPrestaPharmaDto> nbPrestataireMedic = factureIndividuelService
                .findPalmaresPrestataireOrdonnanceMedic(assureurId, instantDateDebut, instantDateFin);
        PalmaresPrestaPharmaDto plusPrescitPrestataireMedic = Collections.max(nbPrestataireMedic,
                Comparator.comparing(s -> s.getNbrOrdonnance()));

        MedicamentDTO medicamentDTO = new MedicamentDTO();
        ResponseEntity<MedicamentDTO> responseEntityMedicamentDTO = restTemplate.exchange(
                this.applicationProperties.getRestUrlAdmin() + "/api/medicaments/"
                        + plusPrescitPrestataireMedic.getMedicamentId(),
                HttpMethod.GET, requestEntityPrestationDTO, MedicamentDTO.class);
        medicamentDTO = responseEntityMedicamentDTO.getBody();
        if (medicamentDTO != null) {
            plusPrescitPrestataireMedic.setMedicament(medicamentDTO);
        }

        return plusPrescitPrestataireMedic;
    }

    @GetMapping("/facture-individuels/palmares-prestataire-medicament-plusCher")
    public PalmaresPrestaPharmaDto findPalmaredPrestataireMedicamentPlusCher(
            @RequestParam(value = "assureurId") Long assureurId, @RequestParam(value = "dateDebut") LocalDate dateDebut,
            @RequestParam(value = "dateFin") LocalDate dateFin) {
        log.debug("assureurId = {}, dateDebut = {}, dateFin = {}", assureurId, dateDebut, dateFin);

        Instant instantDateDebut = dateDebut.atStartOfDay(ZoneId.systemDefault()).toInstant();
        Instant instantDateFin = dateFin.atStartOfDay(ZoneId.systemDefault()).toInstant();

        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add(AUTHORIZATION_HEADER, bearerToken);
        HttpEntity<PrestationDTO> requestEntityPrestationDTO = new HttpEntity<>(headers);
        log.debug("assureurId = {}, InstantdateDebut = {}, InstantdateFin = {}", assureurId, instantDateDebut,
                instantDateFin);
        List<PalmaresPrestaPharmaDto> nbPrestataireMedic = factureIndividuelService
                .findPalmaresPrestataireOrdonnanceMedic(assureurId, instantDateDebut, instantDateFin);
        PalmaresPrestaPharmaDto plusCherPrestataireMedic = Collections.max(nbPrestataireMedic,
                Comparator.comparing(s -> s.getMontantOrdonnance()));

        MedicamentDTO medicamentDTO = new MedicamentDTO();
        ResponseEntity<MedicamentDTO> responseEntityMedicamentDTO = restTemplate.exchange(
                this.applicationProperties.getRestUrlAdmin() + "/api/medicaments/"
                        + plusCherPrestataireMedic.getMedicamentId(),
                HttpMethod.GET, requestEntityPrestationDTO, MedicamentDTO.class);
        medicamentDTO = responseEntityMedicamentDTO.getBody();
        if (medicamentDTO != null) {
            plusCherPrestataireMedic.setMedicament(medicamentDTO);
            ;
        }

        return plusCherPrestataireMedic;
    }

    @GetMapping("/facture-individuels/totalFactureIndiv-assureur")
    public Long getTotalFactureIndivAssureur(@RequestParam("assureurId") Long assureurId) {
        log.debug("total facture par assureur = {}", assureurId);
        return factureIndividuelService.findTotalFactureIndivAssureur(assureurId);
    }

    @GetMapping("/facture-individuels/assureur/montant-total")
    public double getTotalMontantFactureAssureur(@RequestParam(value = "assureurId") Long assureurId) {
        log.debug("Total Facture par assureur = {}", assureurId);
        return factureIndividuelService.findMontantTotalFacturesAssureur(assureurId);
    }

    //////////////////////////////////////////////////////////////////////////////////////////////////////////
    // get facture individuelle par facture globale pour UDAM by ND
    /**
     * GET /facture-individuels : get all the factureIndividuels.
     *
     * @param pageable the pagination information
     * @return the ResponseEntity with status 200 (OK) and the list of
     *         factureIndividuels in body
     */
    @GetMapping("/facture-individuels/udam/facture-globale")
    public ResponseEntity<List<FactureIndividuelDTO>> getAllFactureIndividuelUdams(Pageable pageable,
            Long factureGlobaleId) {
        log.debug("REST request to get a page of FactureIndividuels");
        Page<FactureIndividuelDTO> page = factureIndividuelService.findAllByFactureGlobaleudam(pageable,
                factureGlobaleId);
        log.debug("page///// = {}", page);
        // RECUPERER LES STRUCTURES CORRESPONDANTES
        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add(AUTHORIZATION_HEADER, bearerToken);

        HttpEntity<MutuelleDTO> requestEntityMutuelle = new HttpEntity<>(headers);
        HttpEntity<PrestataireDTO> requestEntityPrestataire = new HttpEntity<>(headers);
        HttpEntity<TypeBeneficiaireDTO> requestEntityTypeBeneficiaire = new HttpEntity<>(headers);
        HttpEntity<AdhesionDTO> requestEntityAdhesion = new HttpEntity<>(headers);
        PersonnePhysiqueDTO personnePhysiqueDTO;
        FactureIndivPdfDTO factureIndivPdf = new FactureIndivPdfDTO();
        ObjectMapper mapper = new ObjectMapper();
        for (FactureIndividuelDTO factureIndividuelDTO : page.getContent()) {
            try {
                personnePhysiqueDTO = new PersonnePhysiqueDTO();
                factureIndivPdf = new FactureIndivPdfDTO();
                JsonNode rootNode = mapper.readTree(factureIndividuelDTO.getDataObject());
                JsonNode fiPDFNode = rootNode.path("fiPDF");
                factureIndivPdf = mapper.treeToValue(fiPDFNode, FactureIndivPdfDTO.class);
                personnePhysiqueDTO.setNom(new String(factureIndivPdf.getNomAssure().getBytes("ISO-8859-15"), "UTF-8"));
                personnePhysiqueDTO
                        .setPrenom(new String(factureIndivPdf.getPrenomAssure().getBytes("ISO-8859-15"), "UTF-8"));
                personnePhysiqueDTO
                        .setAdresse(new String(factureIndivPdf.getAdresseAssure().getBytes("ISO-8859-15"), "UTF-8"));
                personnePhysiqueDTO.setTelephone(
                        new String(factureIndivPdf.getTelephoneAssure().getBytes("ISO-8859-15"), "UTF-8"));
                String genre = new String(factureIndivPdf.getSexeAssure().getBytes("ISO-8859-15"), "UTF-8");
                if (genre.toUpperCase().trim().equals(Genre.MASCULIN)) {
                    personnePhysiqueDTO.setGenre(Genre.MASCULIN);
                }
                if (genre.toUpperCase().trim().equals(Genre.FEMININ)) {
                    personnePhysiqueDTO.setGenre(Genre.FEMININ);
                }

                personnePhysiqueDTO.setTypeBeneficiaire(
                        new String(factureIndivPdf.getTypeBeneficiaire().getBytes("ISO-8859-15"), "UTF-8"));
                personnePhysiqueDTO
                        .setCode(new String(factureIndivPdf.getMatriculeAssure().getBytes("ISO-8859-15"), "UTF-8"));
                personnePhysiqueDTO.setDatePEC(
                        new String(factureIndivPdf.getPeriodeCouverture().getBytes("ISO-8859-15"), "UTF-8"));

                // log.debug("factureIndivPdffffffffffffff",factureIndivPdf);

                // personnePhysiqueDTO.setImmatriculation(new
                // String(factureIndivPdf.getInaAssure().getBytes("ISO-8859-15"), "UTF-8"));
                factureIndividuelDTO.setPersonnePhysique(personnePhysiqueDTO);
            } catch (Exception e) {
                // TODO: handle exception
            }
            MutuelleDTO assureur = new MutuelleDTO();
            try {
                ResponseEntity<MutuelleDTO> responseEntityAssureur = restTemplate.exchange(
                        applicationProperties.getRestUrlAdmin() + "/api/mutuelles/"
                                + factureIndividuelDTO.getAssureurId(),
                        HttpMethod.GET, requestEntityMutuelle, MutuelleDTO.class);
                assureur = responseEntityAssureur.getBody();
                factureIndividuelDTO.setAssureur(assureur);

                PrestataireDTO prestataire = new PrestataireDTO();
                ResponseEntity<PrestataireDTO> responseEntityPrestataire = restTemplate.exchange(
                        applicationProperties.getRestUrlAdmin() + "/api/prestataires/"
                                + factureIndividuelDTO.getPrestataireId(),
                        HttpMethod.GET, requestEntityPrestataire, PrestataireDTO.class);
                prestataire = responseEntityPrestataire.getBody();
                factureIndividuelDTO.setPrestataire(prestataire);

                if (factureIndividuelDTO.getEtat().equals(EtatFactureIndiv.ACCEPTE))
                    factureIndividuelDTO.setIsAccepted(true);
                else
                    factureIndividuelDTO.setIsAccepted(false);

            } catch (Exception e) {
                // TODO: handle exception
            }

            try {

                TypeBeneficiaireDTO typeBeneficiaire = new TypeBeneficiaireDTO();
                AdhesionDTO adhesion = new AdhesionDTO();

                if (factureIndividuelDTO.getTypeBeneficiaireId() != null) {
                    try {
                        ResponseEntity<TypeBeneficiaireDTO> responseEntityTypeBeneficiaire = restTemplate.exchange(
                                applicationProperties.getRestUrlGestUdam() + "/api/type-beneficiaires/"
                                        + factureIndividuelDTO.getTypeBeneficiaireId(),
                                HttpMethod.GET, requestEntityTypeBeneficiaire, TypeBeneficiaireDTO.class);
                        typeBeneficiaire = responseEntityTypeBeneficiaire.getBody();
                        factureIndividuelDTO.setTypeBeneficiaire(typeBeneficiaire);
                    } catch (Exception e) {
                        // TODO: handle exception
                    }

                }
                try {
                    ResponseEntity<AdhesionDTO> responseEntityAdhesion = restTemplate.exchange(
                            applicationProperties.getRestUrlGestUdam() + "/api/adhesions/personne-physique/"
                                    + factureIndividuelDTO.getPersonnePhysiqueId() + "/structure/"
                                    + assureur.getStructure().getId(),
                            HttpMethod.GET, requestEntityAdhesion, AdhesionDTO.class);
                    adhesion = responseEntityAdhesion.getBody();
                } catch (Exception e) {
                    // TODO: handle exception
                }

                factureIndividuelDTO.setAdhesion(adhesion);
            } catch (Exception e) {
                // TODO: handle exception
            }

        }

        headers = PaginationUtil.generatePaginationHttpHeaders(page, "/api/facture-individuels");
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    // liste des factures individuelles généré sur UDAM By ND
    /**
     * GET /facture-individuels : get all the factureIndividuels genere.
     *
     * @param pageable the pagination information
     * @return the ResponseEntity with status 200 (OK) and the list of
     *         factureIndividuels in body
     */
    @GetMapping("/facture-individuels/genere")
    public ResponseEntity<List<FactureIndividuelDTO>> getAllFactureIndividuelgeneres(Pageable pageable,
            Long assureurId) {
        log.debug("REST request to get a page of FactureIndividuels");
        Page<FactureIndividuelDTO> page = factureIndividuelService.getAllFactureIndividuelgeneres(pageable, assureurId);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(page, "/api/facture-individuels");
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    @GetMapping("/facture-individuels/genere/gratuit")
    public ResponseEntity<List<FactureIndividuelDTO>> getAllFactureIndividuelgeneresGratuit(Pageable pageable) {
        log.debug("REST request to get a page of FactureIndividuels");
        Page<FactureIndividuelDTO> page = factureIndividuelService.getAllFactureIndividuelgeneresGratuit(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(page, "/api/facture-individuels");
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /////////////////////////////////////////////// detail FI///////////////////

    @GetMapping("facture-individuels/facture-individueldetails")
    public ResponseEntity<List<DetailFactureIndivPrestaDTO>> getDetailFactureIndivPrestaByID(Pageable pageable,
            Long idFactIndiv) {
        log.debug("REST request to get a page of FactureIndividuels");
        Page<DetailFactureIndivPrestaDTO> page = factureIndividuelService.getDetailFactureIndivPrestaByID(pageable,
                idFactIndiv);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(page, "/api/facture-individuels");
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

    // -----------------------Methodes facturation UDAM ---------------------

    /**
     * GET /facture-individuels/recherche/prestataire : get all the FactureIndivs By
     * Structure
     * and typePiece.
     *
     * @param structureId,dateDebut,dateFin,pageable the pagination information
     * @return the ResponseEntity with status 200 (OK) and the list of FactureIndivs
     *         in body
     */
    @GetMapping("/facture-individuels/recherche/prestataire")
    public ResponseEntity<FactureIndivUdamMontantTotalDTO> getFactureIndivssUdamByStructureAndMotcles(
            Long structureId, String dateDebut, String dateFin,
            String codeAssure, String sexe, String telAssure,
            String telAccompagnant, String typePiece, String piece,
            String assureur, String natureFacture, String etat,
            String serviceTraitant, Pageable pageable) throws URISyntaxException {
        log.debug("REST request to get All of FactureIndivs By criteres");
        // Enlever les espaces des critères de recherches
        dateDebut = dateDebut.trim();
        dateFin = dateFin.trim();
        codeAssure = codeAssure.trim();
        sexe = sexe.trim();
        telAssure = telAssure.trim();
        telAccompagnant = telAccompagnant.trim();
        typePiece = typePiece.trim();
        piece = piece.trim();
        assureur = assureur.trim();
        natureFacture = natureFacture.trim();
        etat = etat.trim();
        serviceTraitant = serviceTraitant.trim();

        List<InfosFactureIndivsWithBeneficiaireAndDetailsDTO> factures = new ArrayList<InfosFactureIndivsWithBeneficiaireAndDetailsDTO>();
        InfosFactureIndivsWithBeneficiaireAndDetailsDTO facture = new InfosFactureIndivsWithBeneficiaireAndDetailsDTO();

        Page<FactureIndividuelDTO> page = null;

        MontantsTotauxFactureIndivUdamDTO mntTotal = null;

        Instant dateDebutCotisation = Instant.now();
        Instant dateFinCotisation = Instant.now();

        if (!dateDebut.equals("")) {
            dateDebut = dateDebut + " 00:00:00";
            try {
                dateDebutCotisation = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateDebut).toInstant();
            } catch (ParseException e) {

            }
        } else {
            SimpleDateFormat formater = null;
            Date aujourdhui = new Date();
            formater = new SimpleDateFormat("yyyy-MM-dd 00:00:00");
            dateDebut = formater.format(aujourdhui);
            dateDebutCotisation = formatDate(dateDebut, "yyyy-MM-dd");
        }
        if (!dateFin.equals("")) {
            dateFin = dateFin + " 23:59:59";
            try {
                dateFinCotisation = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateFin).toInstant();
            } catch (ParseException e) {

            }
        } else {
            SimpleDateFormat formater = null;
            Date aujourdhui = new Date();
            formater = new SimpleDateFormat("yyyy-MM-dd 23:59:59");
            dateFin = formater.format(aujourdhui);
            dateFinCotisation = formatDate(dateFin, "yyyy-MM-dd HH:mm:ss");
        }

        // headers.setAccept(Arrays.asList(new MediaType[] { MediaType.APPLICATION_JSON
        // }));
        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        // Request to return JSON format
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add(AUTHORIZATION_HEADER, bearerToken);

        // Recherche de l'assureur en fonction de l'id de la structure
        if (!assureur.equals("")) {
            try {
                HttpEntity<StructureDTO> entityStructureDTO = new HttpEntity<StructureDTO>(headers);
                MutuelleDTO mutuelle = new MutuelleDTO();
                ResponseEntity<MutuelleDTO> responseEntityMutuelle = restTemplate.exchange(
                        this.applicationProperties.getRestUrlAdmin() + "/api/mutuelles/structure/" + assureur,
                        HttpMethod.GET, entityStructureDTO, MutuelleDTO.class);
                mutuelle = responseEntityMutuelle.getBody();
                assureur = "" + mutuelle.getId();
            } catch (Exception e) {
                throw new BadRequestAlertException("Facture introuvable.", ENTITY_NAME, "MUTUELLE_INTROUVABLE");
            }

        }

        InfosAssureRechercheFactureIndivUdamDTO[] infosbeneficiaire = null;

        AssureurDto[] infosAssureurs = null;

        if (!typePiece.equals("") || !piece.equals("") || !sexe.equals("") || !codeAssure.equals("")
                || !telAssure.equals("")) {
            CriteresRechercheFactureIndivUdamDTO criteres = new CriteresRechercheFactureIndivUdamDTO(typePiece, piece,
                    sexe, codeAssure, telAssure);
            // Medicaments
            HttpEntity<CriteresRechercheFactureIndivUdamDTO> entityCriteres = new HttpEntity<CriteresRechercheFactureIndivUdamDTO>(
                    criteres, headers);
            infosbeneficiaire = restTemplate.postForObject(
                    // Faire pointer vers UDAM
                    this.applicationProperties.getRestUrlGestUdam()
                            + "/api/beneficiaire/recherche-infos-beneficiaire/criteres",
                    entityCriteres, InfosAssureRechercheFactureIndivUdamDTO[].class);
        }

        if (infosbeneficiaire != null && infosbeneficiaire.length > 0) {
            List<Long> idsPersonnePhysique = new ArrayList<Long>();
            for (int i = 0; i < infosbeneficiaire.length; i++) {

                idsPersonnePhysique.add(infosbeneficiaire[i].getId());
            }

            if (!sexe.equals("") || !codeAssure.equals("")
                    || !telAssure.equals("") || !sexe.equals("")) {

                mntTotal = factureIndividuelService.getMontantByStructureAndMotcles(structureId, dateDebutCotisation,
                        dateFinCotisation, idsPersonnePhysique, !telAccompagnant.equals("") ? telAccompagnant : null,
                        !typePiece.equals("") ? typePiece : null, !piece.equals("") ? piece : null,
                        !assureur.equals("") ? Long.parseLong(assureur) : null,
                        !natureFacture.equals("") ? natureFacture : null, !etat.equals("") ? etat : null,
                        !serviceTraitant.equals("") ? serviceTraitant : null);

                page = factureIndividuelService.findByStructureEtMotcles(structureId, dateDebutCotisation,
                        dateFinCotisation, idsPersonnePhysique, !telAccompagnant.equals("") ? telAccompagnant : null,
                        !typePiece.equals("") ? typePiece : null, !piece.equals("") ? piece : null,
                        !assureur.equals("") ? Long.parseLong(assureur) : null,
                        !natureFacture.equals("") ? natureFacture : null, !etat.equals("") ? etat : null,
                        !serviceTraitant.equals("") ? serviceTraitant : null, pageable);

                for (int i = 0; i < page.getContent().size(); i++) {
                    for (int j = 0; j < infosbeneficiaire.length; j++) {
                        facture = new InfosFactureIndivsWithBeneficiaireAndDetailsDTO();

                        facture.setInfosBeneficiaire(infosbeneficiaire[j]);
                        facture.setFacture(page.getContent().get(i));
                        factures.add(facture);
                        break;
                    }
                }

            } else {
                if (sexe.equals("") && codeAssure.equals("")
                        && telAssure.equals("")) {
                    mntTotal = factureIndividuelService.getMontantByStructureAndMotcles(structureId,
                            dateDebutCotisation,
                            dateFinCotisation, null, !telAccompagnant.equals("") ? telAccompagnant : null,
                            !typePiece.equals("") ? typePiece : null, !piece.equals("") ? piece : null,
                            !assureur.equals("") ? Long.parseLong(assureur) : null,
                            !natureFacture.equals("") ? natureFacture : null, !etat.equals("") ? etat : null,
                            !serviceTraitant.equals("") ? serviceTraitant : null);

                    page = factureIndividuelService.findByStructureEtMotcles(structureId, dateDebutCotisation,
                            dateFinCotisation, null, !telAccompagnant.equals("") ? telAccompagnant : null,
                            !typePiece.equals("") ? typePiece : null, !piece.equals("") ? piece : null,
                            !assureur.equals("") ? Long.parseLong(assureur) : null,
                            !natureFacture.equals("") ? natureFacture : null, !etat.equals("") ? etat : null,
                            !serviceTraitant.equals("") ? serviceTraitant : null, pageable);

                    for (int i = 0; i < page.getContent().size(); i++) {
                        for (int j = 0; j < infosbeneficiaire.length; j++) {
                            facture = new InfosFactureIndivsWithBeneficiaireAndDetailsDTO();
                            log.debug("infosbeneficiairesss dans la boucle :  {} ", infosbeneficiaire[j]);
                            facture.setInfosBeneficiaire(infosbeneficiaire[j]);
                            facture.setFacture(page.getContent().get(i));
                            factures.add(facture);
                            break;
                        }
                    }

                }
            }

        } else {
            if (!sexe.equals("")) {
                throw new BadRequestAlertException("A new factureIndividuel cannot already have an ID", ENTITY_NAME,
                        "Aucune Facture de ce genre");
            } else {
                mntTotal = factureIndividuelService.getMontantByStructureAndMotcles(structureId, dateDebutCotisation,
                        dateFinCotisation, null, !telAccompagnant.equals("") ? telAccompagnant : null,
                        !typePiece.equals("") ? typePiece : null, !piece.equals("") ? piece : null,
                        !assureur.equals("") ? Long.parseLong(assureur) : null,
                        !natureFacture.equals("") ? natureFacture : null, !etat.equals("") ? etat : null,
                        !serviceTraitant.equals("") ? serviceTraitant : null);

                page = factureIndividuelService.findByStructureEtMotcles(structureId, dateDebutCotisation,
                        dateFinCotisation, null, !telAccompagnant.equals("") ? telAccompagnant : null,
                        !typePiece.equals("") ? typePiece : null, !piece.equals("") ? piece : null,
                        !assureur.equals("") ? Long.parseLong(assureur) : null,
                        !natureFacture.equals("") ? natureFacture : null, !etat.equals("") ? etat : null,
                        !serviceTraitant.equals("") ? serviceTraitant : null, pageable);
            }

            log.debug("page.getContent().size()========>", "======" + page.getContent().size());
            if (page.getContent().size() > 0) {
                List<Long> idsAssureList = new ArrayList<Long>();
                String idsAssures = "";
                for (int i = 0; i < page.getContent().size(); i++) {
                    idsAssureList.add(page.getContent().get(i).getPersonnePhysiqueId());
                    if (idsAssures.equals("")) {
                        idsAssures = "" + page.getContent().get(i).getPersonnePhysiqueId();
                    } else {
                        idsAssures += "@" + page.getContent().get(i).getPersonnePhysiqueId();
                    }
                }
                Set<Long> setAssures = new HashSet<Long>();
                setAssures.addAll(idsAssureList);
                ArrayList<Long> distinctListAssures = new ArrayList<Long>(setAssures);
                for (int i = 0; i < distinctListAssures.size(); i++) {
                    if (idsAssures.equals("")) {
                        idsAssures = "" + distinctListAssures.get(i);
                    } else {
                        idsAssures += "@" + distinctListAssures.get(i);
                    }
                }

                List<Long> idsAssureur = new ArrayList<Long>();
                for (int i = 0; i < page.getContent().size(); i++) {
                    idsAssureur.add(page.getContent().get(i).getAssureurId());
                }
                Set<Long> setAssureurs = new HashSet<Long>();
                setAssureurs.addAll(idsAssureur);

                // Compléter les informations
                InfosAssureRechercheFactureIndivUdamDTO infosAssureRechercheFactureIndivDto;
                FactureIndivPdfDTO factureIndivPdf = new FactureIndivPdfDTO();
                ObjectMapper mapper = new ObjectMapper();
                for (int i = 0; i < page.getContent().size(); i++) {
                    facture = new InfosFactureIndivsWithBeneficiaireAndDetailsDTO();
                    facture.setFacture(page.getContent().get(i));
                    // Compléter les informations du bénéficiaire
                    try {
                        infosAssureRechercheFactureIndivDto = new InfosAssureRechercheFactureIndivUdamDTO();
                        factureIndivPdf = new FactureIndivPdfDTO();
                        JsonNode rootNode = mapper.readTree(facture.getFacture().getDataObject());
                        JsonNode fiPDFNode = rootNode.path("fiPDF");
                        factureIndivPdf = mapper.treeToValue(fiPDFNode, FactureIndivPdfDTO.class);
                        infosAssureRechercheFactureIndivDto
                                .setNom(new String(factureIndivPdf.getNomAssure().getBytes("ISO-8859-15"), "UTF-8"));
                        infosAssureRechercheFactureIndivDto.setPrenom(
                                new String(factureIndivPdf.getPrenomAssure().getBytes("ISO-8859-15"), "UTF-8"));
                        // infosAssureRechercheFactureIndivDto.setIna(new
                        // String(factureIndivPdf.getInaAssure().getBytes("ISO-8859-15"), "UTF-8"));
                        infosAssureRechercheFactureIndivDto.setCodeAssure(
                                new String(factureIndivPdf.getCodeAssure().getBytes("ISO-8859-15"), "UTF-8"));
                        facture.setInfosBeneficiaire(infosAssureRechercheFactureIndivDto);
                        facture.setAssureur(
                                new String(factureIndivPdf.getStructureAssurance().getBytes("ISO-8859-15"), "UTF-8"));
                    } catch (Exception e) {
                        // TODO: handle exception
                    }

                    factures.add(facture);
                }
            }
        }

        FactureIndivUdamMontantTotalDTO cmtDTO = new FactureIndivUdamMontantTotalDTO();
        cmtDTO.setMontantTotal(mntTotal);
        cmtDTO.setFactures(factures);
        headers = PaginationUtil.generatePaginationHttpHeaders(page, "/api/facture-individuels/recherche/prestataire");
        headers.add("mntTotal", "" + mntTotal);
        return ResponseEntity.ok().headers(headers).body(cmtDTO);
    }

    /**
     * POST /facture-individuels : Create a new factureIndividuel.
     *
     * @param factureIndividuelDTO the factureIndividuelDTO to create
     * @return the ResponseEntity with status 201 (Created) and with body the new
     *         factureIndividuelDTO, or with status 400 (Bad Request) if the
     *         factureIndividuel has already an ID
     * @throws URISyntaxException if the Location URI syntax is incorrect
     */
    @PostMapping("/facture-individuels-udam")
    public ResponseEntity<FactureIndividuelDTO> createFactureIndividuelUdam(
            @Valid @RequestBody FactureIndividuelDTO factureIndividuelDTO) throws URISyntaxException {
        log.debug("REST request to save FactureIndividuel : {}", factureIndividuelDTO);
        if (factureIndividuelDTO.getId() != null) {
            throw new BadRequestAlertException("A new factureIndividuel cannot already have an ID", ENTITY_NAME,
                    "idexists");
        }
        factureIndividuelDTO.setEtat(EtatFactureIndiv.GENERE);
        factureIndividuelDTO.setProvenance("UDAM");
        FactureIndividuelDTO result = factureIndividuelService.save(factureIndividuelDTO);
        return ResponseEntity.created(new URI("/api/facture-individuels-udam/" + result.getId()))
                .headers(HeaderUtil.createEntityCreationAlert(ENTITY_NAME, result.getId().toString())).body(result);
    }

    /**
     * PUT /facture-individuels : Updates an existing factureIndividuel.
     *
     * @param factureIndividuelDTO the factureIndividuelDTO to update
     * @return the ResponseEntity with status 200 (OK) and with body the updated
     *         factureIndividuelDTO, or with status 400 (Bad Request) if the
     *         factureIndividuelDTO is not valid, or with status 500 (Internal
     *         Server Error) if the factureIndividuelDTO couldn't be updated
     * @throws URISyntaxException if the Location URI syntax is incorrect
     */
    @PutMapping("/facture-individuels-udam")
    public ResponseEntity<FactureIndividuelDTO> updateFactureIndividuelUdam(
            @Valid @RequestBody FactureIndividuelDTO factureIndividuelDTO) throws URISyntaxException {
        log.debug("REST request to update FactureIndividuel : {}", factureIndividuelDTO);
        if (factureIndividuelDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        factureIndividuelDTO.setProvenance("UDAM");
        FactureIndividuelDTO result = factureIndividuelService.save(factureIndividuelDTO);
        return ResponseEntity.ok()
                .headers(HeaderUtil.createEntityUpdateAlert(ENTITY_NAME, factureIndividuelDTO.getId().toString()))
                .body(result);
    }

    @GetMapping("/facture-individuels/udam/prepare-facture-globales")
    public List<FactureGlobaleDTO> preprareFactureGlobalesUdamByPrestataire(
            @RequestParam(value = "structureId") Long structureId,
            @RequestParam(value = "fromDate") @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate fromDate,
            @RequestParam(value = "toDate") @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate toDate,
            @RequestParam("typeFacture") TypeFactureGB typeFacture, @RequestParam("etat") EtatFactureIndiv etat) {
        log.debug("REST request to get a page of FactureIndividuels");

        // RECUPERER LA STRUCTURE CORRESPONDANTE
        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add(AUTHORIZATION_HEADER, bearerToken);
        HttpEntity<PrestataireDTO> requestEntityPrestataire = new HttpEntity<>(headers);
        PrestataireDTO prestataire = new PrestataireDTO();
        ResponseEntity<PrestataireDTO> responseEntityPrestataire = restTemplate.exchange(
                applicationProperties.getRestUrlAdmin() + "/api/prestataires/structure/" + structureId, HttpMethod.GET,
                requestEntityPrestataire, PrestataireDTO.class);
        prestataire = responseEntityPrestataire.getBody();

        log.debug(" prestataireID : " + prestataire.getId());
        log.debug(" codeDistrict : " + prestataire.getPyramideSanitaire().getCode());

        List<FactureGlobaleDTO> listFactureGlobales = new ArrayList<FactureGlobaleDTO>();
        List<FactureGlobaleDTO> listFactureGlobalesWithObject = new ArrayList<FactureGlobaleDTO>();

        // Instant dateDebut = fromDate.atStartOfDay().toInstant(ZoneOffset.UTC);
        // Instant dateFin = toDate.atStartOfDay().toInstant(ZoneOffset.UTC);

        if (typeFacture == TypeFactureGB.GROUPE) {
            listFactureGlobales = factureIndividuelService.prepareValidFactureGlobalesByPrestataire(prestataire.getId(),
                    fromDate,
                    toDate);

        } else if (typeFacture == TypeFactureGB.ECLATE) {
            listFactureGlobales = factureIndividuelService
                    .prepareValidFactureGlobalesGroupByTypeBeneficiaire(prestataire.getId(), fromDate,
                            toDate);
        }
        HttpEntity<MutuelleDTO> requestEntityMutuelle = new HttpEntity<>(headers);
        HttpEntity<TypeBeneficiaireDTO> requestEntityTypeBeneficiaire = new HttpEntity<>(headers);

        for (FactureGlobaleDTO factureGlobaleDTO : listFactureGlobales) {

            log.debug(" ======ASSUREUR============= : " + factureGlobaleDTO.getAssureurId());
            log.debug(" ======PRESTATAIRE============= : " + factureGlobaleDTO.getPrestataireId());
            log.debug(" ======token============= : " + bearerToken);

            MutuelleDTO assureur = new MutuelleDTO();
            ResponseEntity<MutuelleDTO> responseEntityAssureur = restTemplate.exchange(
                    applicationProperties.getRestUrlAdmin() + "/api/mutuelles/" + factureGlobaleDTO.getAssureurId(),
                    HttpMethod.GET, requestEntityMutuelle, MutuelleDTO.class);
            assureur = responseEntityAssureur.getBody();
            log.debug(" ====== +++ assureur +++ ============= : " + assureur);

            factureGlobaleDTO.setAssureur(assureur);
            factureGlobaleDTO.setPrestataire(prestataire);
            factureGlobaleDTO.setDateDebut(fromDate);
            factureGlobaleDTO.setCodeDistrict(prestataire.getPyramideSanitaire().getCode());
            factureGlobaleDTO.setDateFin(toDate);

            if (factureGlobaleDTO.getTypeBeneficiaireId() != null) {
                TypeBeneficiaireDTO typeBeneficiaire = new TypeBeneficiaireDTO();

                try {
                    ResponseEntity<TypeBeneficiaireDTO> responseEntityTypeBeneficiaire = restTemplate.exchange(
                            applicationProperties.getRestUrlGestUdam() + "/api/type-beneficiaires/"
                                    + factureGlobaleDTO.getTypeBeneficiaireId(),
                            HttpMethod.GET, requestEntityTypeBeneficiaire, TypeBeneficiaireDTO.class);
                    typeBeneficiaire = responseEntityTypeBeneficiaire.getBody();

                    factureGlobaleDTO.setTypeBeneficiaire(typeBeneficiaire);
                    List<Long> listPatients = factureIndividuelService.findValidPatientsByTypeBeneficiaire(
                            typeBeneficiaire.getId(), factureGlobaleDTO.getPrestataireId(),
                            factureGlobaleDTO.getAssureurId(), fromDate,
                            toDate);
                    List<FactureIndividuelDTO> listFactureIndivs = factureIndividuelService
                            .findValidFacturesNotTraitedByTypeBeneficiaire(typeBeneficiaire.getId(),
                                    factureGlobaleDTO.getPrestataireId(), factureGlobaleDTO.getAssureurId(), fromDate,
                                    toDate);

                    factureGlobaleDTO.setNbrPatient(listPatients.size());
                    factureGlobaleDTO.setNbrFacturesIndiv(listFactureIndivs.size());
                    factureGlobaleDTO.setListFacturesIndivs(listFactureIndivs);

                } catch (Exception e) {

                    // TODO: handle exception
                }

            }

            listFactureGlobalesWithObject.add(factureGlobaleDTO);

        }

        return listFactureGlobalesWithObject;
    }

    @GetMapping("/facture-individuels-udam/print")
    public FactureIndivPdfDTO getDataObjectFactureUdam(@RequestParam Long id) {
        log.debug("REST request to get info donnees pdf: {}", id);
        FactureIndivPdfDTO factureIndivPdf = new FactureIndivPdfDTO();

        Optional<FactureIndividuelDTO> facture = factureIndividuelService.findOne(id);
        if (facture.isPresent()) {
            ObjectMapper mapper = new ObjectMapper();
            mapper.enable(JsonParser.Feature.ALLOW_UNQUOTED_FIELD_NAMES);
            try {
                JsonNode rootNode = mapper.readTree(facture.get().getDataObject());
                JsonNode fiPDFNode = rootNode.path("fiPDF");
                factureIndivPdf = mapper.treeToValue(fiPDFNode, FactureIndivPdfDTO.class);
                factureIndivPdf.setTypeBeneficiaire(
                        new String(factureIndivPdf.getTypeBeneficiaire().getBytes("ISO-8859-15"), "UTF-8"));
                factureIndivPdf
                        .setNomAssure(new String(factureIndivPdf.getNomAssure().getBytes("ISO-8859-15"), "UTF-8"));
                factureIndivPdf.setPrenomAssure(
                        new String(factureIndivPdf.getPrenomAssure().getBytes("ISO-8859-15"), "UTF-8"));
                factureIndivPdf.setLibelleStructure(
                        new String(factureIndivPdf.getLibelleStructure().getBytes("ISO-8859-15"), "UTF-8"));
                factureIndivPdf.setAgentFacturation(
                        new String(factureIndivPdf.getAgentFacturation().getBytes("ISO-8859-15"), "UTF-8"));
                factureIndivPdf.setStructureAssurance(
                        new String(factureIndivPdf.getStructureAssurance().getBytes("ISO-8859-15"), "UTF-8"));
                factureIndivPdf.setRegimeAssure(
                        new String(factureIndivPdf.getRegimeAssure().getBytes("ISO-8859-15"), "UTF-8"));
                if (factureIndivPdf.getServiceTraitant() == null) {
                    factureIndivPdf.setServiceTraitant(" ");
                } else {
                    factureIndivPdf.setServiceTraitant(
                            new String(factureIndivPdf.getServiceTraitant().getBytes("ISO-8859-15"), "UTF-8"));
                }
                log.debug("factureIndivPdf.getMedecinTraitant() : {}", factureIndivPdf.getMedecinTraitant());
                if (factureIndivPdf.getMedecinTraitant() == null) {
                    factureIndivPdf.setMedecinTraitant(" ");
                } else {
                    factureIndivPdf.setMedecinTraitant(
                            new String(factureIndivPdf.getMedecinTraitant().getBytes("ISO-8859-15"), "UTF-8"));
                }
            } catch (Exception e) {
                e.printStackTrace();
                throw new BadRequestAlertException("Impossible de charger les données JSON de la facture,", ENTITY_NAME,
                        "dataobjectcorrompu");
            }
        } else {
            throw new BadRequestAlertException("Aucune facture individuelle n'a été trouvé avec ce ID.", ENTITY_NAME,
                    "idnotexist");
        }

        return factureIndivPdf;
    }

    /**
     * POST /facture-individuels/details : Create a new factureIndividuel.
     *
     * @param factureIndivAvecDetailDto the factureIndividuelDTO to create
     * @return the ResponseEntity with status 201 (Created) and with body the new
     *         factureIndividuelDTO, or with status 400 (Bad Request) if the
     *         factureIndividuel has already an ID
     * @throws URISyntaxException if the Location URI syntax is incorrect
     */
    @PostMapping("/facture-individuels-udam/details")
    @Transactional
    public ResponseEntity<DataResponseFactureIndivDto> createFactureIndividuelleUdam(
            @Valid @RequestBody FactureIndivUdamAvecDetailDTO factureIndivAvecDetailDto) throws URISyntaxException {
        log.debug("REST request to save FactureIndividuel with detail111 : {}", factureIndivAvecDetailDto);
        if (factureIndivAvecDetailDto.getFi().getId() != null) {
            throw new BadRequestAlertException("A new factureIndividuel cannot already have an ID", ENTITY_NAME,
                    "idexists");
        }
        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add(AUTHORIZATION_HEADER, bearerToken);

        List<DetailFactureIndivPrestaAvecLibelleDto> dfiplsDto = new ArrayList<DetailFactureIndivPrestaAvecLibelleDto>();
        DetailFactureIndivPrestaAvecLibelleDto dfiplDto = new DetailFactureIndivPrestaAvecLibelleDto();

        List<DetailFactureIndivForfaitAvecLibelleDTO> dfiflsDto = new ArrayList<DetailFactureIndivForfaitAvecLibelleDTO>();
        DetailFactureIndivForfaitAvecLibelleDTO dfiflDto = new DetailFactureIndivForfaitAvecLibelleDTO();

        DataResponseFactureIndivDto response = new DataResponseFactureIndivDto();
        FactureIndividuelDTO result = new FactureIndividuelDTO();
        boolean validite = false;
        boolean temoin = false;

        List<ForfaitChoisiDTO> forfaitsChoisis = factureIndivAvecDetailDto.getForfaitsChoisis();

        List<PrestationChoisieDto> prestationsChoisies = factureIndivAvecDetailDto.getPrestationsChoisies();

        List<PrestationChoisieDto> prestationsChoisiesAvecProduits = new ArrayList<PrestationChoisieDto>();

        if (factureIndivAvecDetailDto.getFi().getTypeFacturation().toString() == "PARACTE") {
            if (prestationsChoisies.size() > 0) {
                for (int i = 0; i < prestationsChoisies.size(); i++) {
                    dfiplDto = new DetailFactureIndivPrestaAvecLibelleDto();
                    dfiplDto.setMontant(prestationsChoisies.get(i).getMontant());
                    dfiplDto.setMesure(prestationsChoisies.get(i).getMesure());
                    dfiplDto.setPartAssureur(prestationsChoisies.get(i).getPartAssureur());
                    dfiplDto.setPartClient(prestationsChoisies.get(i).getPartClient());
                    dfiplDto.setPrestation(prestationsChoisies.get(i).getPrestation().getLibelle());
                    dfiplDto.setQteNbreJour(prestationsChoisies.get(i).getQteNbreJour());
                    dfiplDto.setTauxCouverture(prestationsChoisies.get(i).getTauxCouverture());

                    dfiplsDto.add(dfiplDto);
                    for (int j = 0; j < prestationsChoisies.get(i).getProduits().size(); j++) {
                        temoin = true;
                        if (prestationsChoisies.get(i).getProduits().get(j).getQuantiteStock() >= prestationsChoisies
                                .get(i)
                                .getProduits().get(j).getQuantite()
                                && prestationsChoisies.get(i).getProduits().get(j).getEstIdentifiable()) {
                            for (int k = 0; k < prestationsChoisies.get(i).getProduits().get(j).getReferences()
                                    .size(); k++) {
                                if (prestationsChoisies.get(i).getProduits().get(j).getReferences().get(k).equals("")
                                        || prestationsChoisies.get(i).getProduits().get(j).getReferences()
                                                .get(k) == null) {
                                    throw new BadRequestAlertException("BAD_REFERENCE", ENTITY_NAME,
                                            "Vous devez renseigner les références du produit : "
                                                    + prestationsChoisies.get(i).getProduits().get(j)
                                                            .getLibelleProduit());
                                } else {
                                    // prestationsChoisiesAvecProduits.add(prestationsChoisies.get(i));
                                }
                            }
                        } else if (prestationsChoisies.get(i).getProduits().get(j)
                                .getQuantiteStock() < prestationsChoisies
                                        .get(i).getProduits().get(j).getQuantite()
                                && prestationsChoisies.get(i).getProduits().get(j).getEstIdentifiable()) {
                            throw new BadRequestAlertException("BAD_STOCK", ENTITY_NAME, "Le stock du produit : "
                                    + prestationsChoisies.get(i).getProduits().get(j).getLibelleProduit()
                                    + " est épuisé.");
                        } else if (!prestationsChoisies.get(i).getProduits().get(j).getEstIdentifiable()) {
                            // prestationsChoisiesAvecProduits.add(prestationsChoisies.get(i));
                        }
                        if (prestationsChoisies.get(i).getProduits() != null
                                && prestationsChoisies.get(i).getProduits().size() > 0) {
                            prestationsChoisiesAvecProduits.add(prestationsChoisies.get(i));
                        }
                    }
                }

                // try {

                // Recherche du prestataire en fonction de l'id de la structure
                HttpEntity<StructureDTO> entityStructureDTO = new HttpEntity<StructureDTO>(headers);
                PrestataireDTO prestataire = new PrestataireDTO();
                ResponseEntity<PrestataireDTO> responseEntityPrestataire = restTemplate.exchange(
                        this.applicationProperties.getRestUrlAdmin() + "/api/prestataires/structure/"
                                + factureIndivAvecDetailDto.getFi().getPrestataireId(),
                        HttpMethod.GET, entityStructureDTO, PrestataireDTO.class);
                prestataire = responseEntityPrestataire.getBody();
                if (prestataire == null) {
                    throw new BadRequestAlertException("PRESTATAIRE_INTROUVABLE", ENTITY_NAME,
                            "Prestataire introuvable!");
                }
                factureIndivAvecDetailDto.getFi().setPrestataireId(prestataire.getId());

                // Recherche de l'assureur en fonction de l'id de la structure

                MutuelleDTO mutuelle = new MutuelleDTO();
                ResponseEntity<MutuelleDTO> responseEntityMutuelle = restTemplate.exchange(
                        this.applicationProperties.getRestUrlAdmin() + "/api/mutuelles/structure/"
                                + factureIndivAvecDetailDto.getFi().getAssureurId(),
                        HttpMethod.GET, entityStructureDTO, MutuelleDTO.class);
                mutuelle = responseEntityMutuelle.getBody();
                log.debug("mutuelle  : {}", mutuelle);
                if (mutuelle == null) {
                    throw new BadRequestAlertException("ASSUREUR_INTROUVABLE", ENTITY_NAME, "Assureur introuvable!");
                }
                factureIndivAvecDetailDto.getFi().setAssureurId(mutuelle.getId());

                UserInfosDTO user = factureIndivAvecDetailDto.getUserInfos();
                SimpleDateFormat formater = null;
                Date aujourdhui = new Date();
                formater = new SimpleDateFormat("yyyy'-'MM'SD'dd'F'hhmmss");

                Instant currentDate = Instant.now();
                DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy - hh:mm")
                        .withZone(ZoneId.systemDefault());
                factureIndivAvecDetailDto.getFi().setNumero(formater.format(aujourdhui));
                factureIndivAvecDetailDto.getFi().setInsertDate(currentDate);
                factureIndivAvecDetailDto.getFi().setEtat(EtatFactureIndiv.GENERE);
                factureIndivAvecDetailDto.getFi().setNatureFacture(NatureFacture.PRESTATION);
                factureIndivAvecDetailDto.getFi().setInsertUserId(user.getId());
                factureIndivAvecDetailDto.getFi()
                        .setTypeBeneficiaireId(factureIndivAvecDetailDto.getInfosFacture().getTypeBeneficiaireId());

                // Mise à jour de la facture pour la génération du reçu
                try {
                    String dateNaissance = "";
                    if (factureIndivAvecDetailDto.getInfosFacture().getDateNaissance() != null
                            && !factureIndivAvecDetailDto.getInfosFacture().getDateNaissance().equals("")) {
                        dateNaissance = factureIndivAvecDetailDto.getInfosFacture().getDateNaissance()
                                .format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));
                    }
                    FactureIndivPdfDTO fipDTO = new FactureIndivPdfDTO(formater.format(aujourdhui),
                            DATE_TIME_FORMATTER.format(currentDate),
                            "" + factureIndivAvecDetailDto.getFi().getServiceTraitant(),
                            "" + factureIndivAvecDetailDto.getFi().getMedecinTraitant(),
                            // infos Etat CIvil Assure
                            "" + factureIndivAvecDetailDto.getFi().getTypePiece(),
                            "" + factureIndivAvecDetailDto.getFi().getNimeroPiece(),
                            "" + factureIndivAvecDetailDto.getInfosFacture().getNom(),
                            "" + factureIndivAvecDetailDto.getInfosFacture().getPrenom(), "" + dateNaissance,
                            "" + factureIndivAvecDetailDto.getInfosFacture().getLieuNaissance(),
                            "" + factureIndivAvecDetailDto.getInfosFacture().getGenre(),
                            "" + factureIndivAvecDetailDto.getInfosFacture().getAdresse(),
                            "" + factureIndivAvecDetailDto.getInfosFacture().getTelephone(),
                            // infos Assure
                            "" + factureIndivAvecDetailDto.getInfosFacture().getImmatriculation(),
                            "" + factureIndivAvecDetailDto.getInfosFacture().getCodeAssure(),
                            "" + factureIndivAvecDetailDto.getInfosFacture().getImmatriculation(),
                            "" + factureIndivAvecDetailDto.getInfosFacture().getRegime(),
                            "" + factureIndivAvecDetailDto.getInfosFacture().getStructureAffiliation(),
                            "" + factureIndivAvecDetailDto.getInfosFacture().getTypeBeneficiaire(),

                            "" + factureIndivAvecDetailDto.getInfosFacture().getDateDebutCotisation()
                                    .format(DateTimeFormatter.ofPattern("dd/MM/yyyy")) + " - "
                                    + factureIndivAvecDetailDto.getInfosFacture().getDateFinCotisation()
                                            .format(DateTimeFormatter.ofPattern("dd/MM/yyyy")),
                            // infos Accompagnant
                            "" + factureIndivAvecDetailDto.getFi().getAccompagnantNom(),
                            "" + factureIndivAvecDetailDto.getFi().getAccompagnantPrenom(),
                            "" + factureIndivAvecDetailDto.getFi().getAccompagnantTel(),
                            // Infos Point de prestatation
                            "" + factureIndivAvecDetailDto.getUserInfos().getCodeStructure(),
                            "" + factureIndivAvecDetailDto.getUserInfos().getLibelleStructure(),
                            // infos prestation
                            dfiplsDto,
                            // Infos Montant
                            factureIndivAvecDetailDto.getFi().getMontant(),
                            factureIndivAvecDetailDto.getFi().getTiersPayant(),
                            factureIndivAvecDetailDto.getFi().getTicketModerateur(),
                            user.getFirstName() + " " + user.getLastName());
                    ObjectMapper mapper = new ObjectMapper();
                    // mapper.disable(JsonParser.Feature.ALLOW_UNQUOTED_FIELD_NAMES);
                    DataOjectDto doDTO = new DataOjectDto(fipDTO, "");
                    factureIndivAvecDetailDto.getFi()
                            .setDataObject(mapper.writerWithDefaultPrettyPrinter().writeValueAsString(doDTO));
                } catch (Exception e) {
                    // throw new BadRequestAlertException("ERREUR_PDF", ENTITY_NAME,
                    // e.getMessage());
                    throw new BadRequestAlertException("ERREUR_PDF", ENTITY_NAME,
                            "Erreur enregistrement les informations du pdf de la facture.");
                    // throw new BadRequestAlertException("", ENTITY_NAME, "Echec, Mise à jour de la
                    // facture pour la génération du reçu.");
                }
                result = factureIndividuelService.save(factureIndivAvecDetailDto.getFi());

                if (temoin) {
                    // Request to return JSON format
                    headers.setContentType(MediaType.APPLICATION_JSON);
                    headers.add(AUTHORIZATION_HEADER, bearerToken);

                    DataSortieStockFactureIndivDto dssfiDto = new DataSortieStockFactureIndivDto();
                    dssfiDto.setPrestations(prestationsChoisiesAvecProduits);
                    dssfiDto.setIdStructure(user.getIdStructure());
                    dssfiDto.setIdUser(user.getId());
                    dssfiDto.setIdFactureIndiv(result.getId());

                    try {
                        HttpEntity<DataSortieStockFactureIndivDto> entityCriteres = new HttpEntity<DataSortieStockFactureIndivDto>(
                                dssfiDto, headers);
                        validite = restTemplate.postForObject(
                                this.applicationProperties.getRestUrlGestionStock()
                                        + "/api/sorties/facture-individuelle",
                                entityCriteres, Boolean.class);

                        if (!validite) {
                            factureIndividuelService.delete(result.getId());
                            response.setMsg("Echec, enregistrement de la facture.");
                            // throw new Exception("Echec, enregistrement de la facture.");
                        } else {
                            for (int i = 0; i < factureIndivAvecDetailDto.getDfip().size(); i++) {
                                factureIndivAvecDetailDto.getDfip().get(i).setFactureIndividuel(result);
                                detailFactureIndivPrestaService.save(factureIndivAvecDetailDto.getDfip().get(i));
                            }
                        }

                    } catch (Exception e) {
                        factureIndividuelService.delete(result.getId());
                        response.setMsg("Echec, enregistrement de la facture.");
                        // throw new BadRequestAlertException("badgestionstock",ENTITY_NAME, "Echec mise
                        // à jour stock.");
                    }
                } else {
                    for (int i = 0; i < factureIndivAvecDetailDto.getDfip().size(); i++) {
                        factureIndivAvecDetailDto.getDfip().get(i).setFactureIndividuel(result);
                        detailFactureIndivPrestaService.save(factureIndivAvecDetailDto.getDfip().get(i));
                    }
                }
            }
        } else {
            if (factureIndivAvecDetailDto.getFi().getTypeFacturation().toString() == "FORFAITAIRE") {

                if (forfaitsChoisis.size() > 0) {
                    for (int i = 0; i < forfaitsChoisis.size(); i++) {
                        dfiflDto = new DetailFactureIndivForfaitAvecLibelleDTO();
                        dfiflDto.setMontant(forfaitsChoisis.get(i).getMontant());
                        dfiflDto.setPartAssureur(forfaitsChoisis.get(i).getPartAssureur());
                        dfiflDto.setPartClient(forfaitsChoisis.get(i).getPartClient());
                        dfiflDto.setForfait(forfaitsChoisis.get(i).getForfait().getLibelle());
                        dfiflDto.setTauxCouverture(forfaitsChoisis.get(i).getTauxCouverture());

                        dfiflsDto.add(dfiflDto);
                    }

                    // try {

                    // Recherche du prestataire en fonction de l'id de la structure
                    HttpEntity<StructureDTO> entityStructureDTO = new HttpEntity<StructureDTO>(headers);
                    PrestataireDTO prestataire = new PrestataireDTO();
                    log.debug(
                            "this.applicationProperties.getRestUrlAdmin() + /api/prestataires/structure/ + factureIndivAvecDetailDto.getFi().getPrestataireId() QUI VA DANS ADMIN : {}",
                            this.applicationProperties.getRestUrlAdmin() + "/api/prestataires/structure/"
                                    + factureIndivAvecDetailDto.getFi().getPrestataireId());

                    log.debug("factureIndivAvecDetailDto.getFi().getPrestataireId() {} ",
                            factureIndivAvecDetailDto.getFi().getPrestataireId());
                    ResponseEntity<PrestataireDTO> responseEntityPrestataire = restTemplate.exchange(
                            this.applicationProperties.getRestUrlAdmin() + "/api/prestataires/structure/"
                                    + factureIndivAvecDetailDto.getFi().getPrestataireId(),
                            HttpMethod.GET, entityStructureDTO, PrestataireDTO.class);
                    prestataire = responseEntityPrestataire.getBody();
                    if (prestataire == null) {
                        throw new BadRequestAlertException("PRESTATAIRE_INTROUVABLE", ENTITY_NAME,
                                "Prestataire introuvable!");
                    }
                    factureIndivAvecDetailDto.getFi().setPrestataireId(prestataire.getId());

                    // Recherche de l'assureur en fonction de l'id de la structure
                    MutuelleDTO mutuelle = new MutuelleDTO();
                    ResponseEntity<MutuelleDTO> responseEntityMutuelle = restTemplate.exchange(
                            this.applicationProperties.getRestUrlAdmin() + "/api/mutuelles/structure/"
                                    + factureIndivAvecDetailDto.getFi().getAssureurId(),
                            HttpMethod.GET, entityStructureDTO, MutuelleDTO.class);

                    mutuelle = responseEntityMutuelle.getBody();
                    log.debug("mutuelle  : {}", mutuelle);
                    if (mutuelle == null) {
                        throw new BadRequestAlertException("ASSUREUR_INTROUVABLE", ENTITY_NAME,
                                "Assureur introuvable!");
                    }
                    factureIndivAvecDetailDto.getFi().setAssureurId(mutuelle.getId());

                    UserInfosDTO user = factureIndivAvecDetailDto.getUserInfos();
                    SimpleDateFormat formater = null;
                    Date aujourdhui = new Date();
                    formater = new SimpleDateFormat("yyyy'-'MM'SD'dd'F'hhmmss");

                    Instant currentDate = Instant.now();
                    DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy - hh:mm")
                            .withZone(ZoneId.systemDefault());
                    factureIndivAvecDetailDto.getFi().setNumero(formater.format(aujourdhui));
                    factureIndivAvecDetailDto.getFi().setInsertDate(currentDate);
                    factureIndivAvecDetailDto.getFi().setEtat(EtatFactureIndiv.GENERE);
                    factureIndivAvecDetailDto.getFi().setNatureFacture(NatureFacture.PRESTATION);
                    factureIndivAvecDetailDto.getFi().setInsertUserId(user.getId());
                    factureIndivAvecDetailDto.getFi()
                            .setTypeBeneficiaireId(factureIndivAvecDetailDto.getInfosFacture().getTypeBeneficiaireId());
                    // Mise à jour de la facture pour la génération du reçu
                    try {
                        String dateNaissance = "";
                        if (factureIndivAvecDetailDto.getInfosFacture().getDateNaissance() != null
                                && !factureIndivAvecDetailDto.getInfosFacture().getDateNaissance().equals("")) {
                            dateNaissance = factureIndivAvecDetailDto.getInfosFacture().getDateNaissance()
                                    .format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));
                        }
                        FactureIndivPdfDTO fipDTO = new FactureIndivPdfDTO(formater.format(aujourdhui),
                                DATE_TIME_FORMATTER.format(currentDate),
                                "" + factureIndivAvecDetailDto.getFi().getServiceTraitant(),
                                "" + factureIndivAvecDetailDto.getFi().getMedecinTraitant(),
                                // infos Etat CIvil Assure
                                "" + factureIndivAvecDetailDto.getFi().getTypePiece(),
                                "" + factureIndivAvecDetailDto.getFi().getNimeroPiece(),
                                "" + factureIndivAvecDetailDto.getInfosFacture().getNom(),
                                "" + factureIndivAvecDetailDto.getInfosFacture().getPrenom(), "" + dateNaissance,
                                "" + factureIndivAvecDetailDto.getInfosFacture().getLieuNaissance(),
                                "" + factureIndivAvecDetailDto.getInfosFacture().getGenre(),
                                "" + factureIndivAvecDetailDto.getInfosFacture().getAdresse(),
                                "" + factureIndivAvecDetailDto.getInfosFacture().getTelephone(),
                                // infos Assure
                                "" + factureIndivAvecDetailDto.getInfosFacture().getImmatriculation(),
                                "" + factureIndivAvecDetailDto.getInfosFacture().getCodeAssure(),
                                "" + factureIndivAvecDetailDto.getInfosFacture().getImmatriculation(),
                                "" + factureIndivAvecDetailDto.getInfosFacture().getRegime(),
                                "" + factureIndivAvecDetailDto.getInfosFacture().getStructureAffiliation(),
                                "" + factureIndivAvecDetailDto.getInfosFacture().getTypeBeneficiaire(),
                                "" + factureIndivAvecDetailDto.getInfosFacture().getDateDebutCotisation()
                                        .format(DateTimeFormatter.ofPattern("dd/MM/yyyy")) + " - "
                                        + factureIndivAvecDetailDto.getInfosFacture().getDateFinCotisation()
                                                .format(DateTimeFormatter.ofPattern("dd/MM/yyyy")),
                                // infos Accompagnant
                                "" + factureIndivAvecDetailDto.getFi().getAccompagnantNom(),
                                "" + factureIndivAvecDetailDto.getFi().getAccompagnantPrenom(),
                                "" + factureIndivAvecDetailDto.getFi().getAccompagnantTel(),
                                // Infos Point de prestatation
                                "" + factureIndivAvecDetailDto.getUserInfos().getCodeStructure(),
                                "" + factureIndivAvecDetailDto.getUserInfos().getLibelleStructure(),
                                // infos prestation
                                dfiplsDto,
                                // infos forfait
                                dfiflsDto,
                                // Infos Montant
                                factureIndivAvecDetailDto.getFi().getMontant(),
                                factureIndivAvecDetailDto.getFi().getTiersPayant(),
                                factureIndivAvecDetailDto.getFi().getTicketModerateur(),
                                user.getFirstName() + " " + user.getLastName());
                        ObjectMapper mapper = new ObjectMapper();
                        // mapper.disable(JsonParser.Feature.ALLOW_UNQUOTED_FIELD_NAMES);
                        DataOjectDto doDTO = new DataOjectDto(fipDTO, "");
                        factureIndivAvecDetailDto.getFi()
                                .setDataObject(mapper.writerWithDefaultPrettyPrinter().writeValueAsString(doDTO));
                    } catch (Exception e) {
                        // throw new BadRequestAlertException("ERREUR_PDF", ENTITY_NAME,
                        // e.getMessage());
                        throw new BadRequestAlertException("ERREUR_PDF", ENTITY_NAME,
                                "Erreur enregistrement les informations du pdf de la facture.");
                        // throw new BadRequestAlertException("", ENTITY_NAME, "Echec, Mise à jour de la
                        // facture pour la génération du reçu.");
                    }
                    result = factureIndividuelService.save(factureIndivAvecDetailDto.getFi());

                    if (temoin) {
                        // Request to return JSON format
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add(AUTHORIZATION_HEADER, bearerToken);

                        DataSortieStockFactureIndivDto dssfiDto = new DataSortieStockFactureIndivDto();
                        dssfiDto.setPrestations(prestationsChoisiesAvecProduits);
                        dssfiDto.setIdStructure(user.getIdStructure());
                        dssfiDto.setIdUser(user.getId());
                        dssfiDto.setIdFactureIndiv(result.getId());

                        try {
                            HttpEntity<DataSortieStockFactureIndivDto> entityCriteres = new HttpEntity<DataSortieStockFactureIndivDto>(
                                    dssfiDto, headers);
                            validite = restTemplate.postForObject(
                                    this.applicationProperties.getRestUrlGestionStock()
                                            + "/api/sorties/facture-individuelle",
                                    entityCriteres, Boolean.class);

                            if (!validite) {
                                factureIndividuelService.delete(result.getId());
                                response.setMsg("Echec, enregistrement de la facture.");
                                // throw new Exception("Echec, enregistrement de la facture.");
                            } else {
                                for (int i = 0; i < factureIndivAvecDetailDto.getDfif().size(); i++) {
                                    factureIndivAvecDetailDto.getDfif().get(i).setFactureIndividuel(result);
                                    detailFactureIndivPrestaService.save(factureIndivAvecDetailDto.getDfif().get(i));
                                }
                            }

                        } catch (Exception e) {
                            factureIndividuelService.delete(result.getId());
                            response.setMsg("Echec, enregistrement de la facture.");
                            // throw new BadRequestAlertException("badgestionstock",ENTITY_NAME, "Echec mise
                            // à jour stock.");
                        }
                    } else {
                        for (int i = 0; i < factureIndivAvecDetailDto.getDfif().size(); i++) {
                            factureIndivAvecDetailDto.getDfif().get(i).setFactureIndividuel(result);
                            detailFactureIndivPrestaService.save(factureIndivAvecDetailDto.getDfif().get(i));
                        }
                    }
                }

            }
        }

        response.setFacture(result);
        return ResponseEntity.created(new URI("/api/facture-individuels/details/" + response.getFacture().getId()))
                .headers(HeaderUtil.createEntityCreationAlert(ENTITY_NAME, response.getFacture().getId().toString()))
                .body(response);
    }

    /**
     * POST /facture-individuels/details : Create a new factureIndividuel.
     *
     * @param factureIndivAvecDetailDto the factureIndividuelDTO to create
     * @return the ResponseEntity with status 201 (Created) and with body the new
     *         factureIndividuelDTO, or with status 400 (Bad Request) if the
     *         factureIndividuel has already an ID
     * @throws URISyntaxException if the Location URI syntax is incorrect
     */
    @PostMapping("/facture-individuels/palmaresBenefUdam")
    @Transactional
    public PalmaresTypeBenefDTO getActeByTypeBenefUdam(@Valid @RequestBody PalmaresTypeBenefDTO palmaresBenef)
            throws URISyntaxException {
        log.debug(
                "REST request pour recuperer le nombre d'acte par type beneficiaire pour une structure donnee et a une date donnee : {}",
                palmaresBenef);
        if (palmaresBenef != null) {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
            LocalDate dateDeb = null;
            LocalDate dateEnd = null;

            if (!palmaresBenef.getDateDebut().trim().equals("")) {
                dateDeb = LocalDate.parse(palmaresBenef.getDateDebut().trim());
                // log.debug("Date debut : {}", dateDeb);
            }

            if (!palmaresBenef.getDateFin().trim().equals("")) {
                dateEnd = LocalDate.parse(palmaresBenef.getDateFin().trim());
                // log.debug("Date End : {}", dateEnd);
            }
            // LocalDate dateDeb = LocalDate.parse(palmaresBenef.getDateDebut(), formatter);
            // LocalDate dateEnd = LocalDate.parse(palmaresBenef.getDateFin(), formatter);
            Long idAssureur = palmaresBenef.getIdStructure();
            // log.debug("Assureur Id : {}", idAssureur);

            if (palmaresBenef.getPrestaBenef().size() > 0) {
                for (int i = 0; i < palmaresBenef.getPrestaBenef().size(); i++) {
                    // log.debug("TypeBenef Id : {}",
                    // palmaresBenef.getPrestaBenef().get(i).getTypeBeneficiaire().getId());
                    palmaresBenef.getPrestaBenef().get(i)
                            .setNombrePresta(factureIndividuelService.findNombreActeByTypeBenef(
                                    palmaresBenef.getPrestaBenef().get(i).getTypeBeneficiaire().getId(), idAssureur,
                                    dateDeb, dateEnd));
                }
            }
        }
        return palmaresBenef;
    }

    @GetMapping("/facture-individuels-benef")
    public ResponseEntity<PagedResponse<FactureIndividuelDTO>> getFactureIndividuelByPersonnePhysique(
            Pageable pageable,
            @RequestParam String code) {

        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add(AUTHORIZATION_HEADER, bearerToken);
        HttpEntity<BeneficiaireDTO> beneficiaire = new HttpEntity<>(headers);
        Long idBenef;
        try {
            ResponseEntity<BeneficiaireDTO> respBenef = restTemplate.exchange(
                    this.applicationProperties.getRestUrlGestUdam() + "/api/beneficiairess?code=" + code,
                    HttpMethod.GET,
                    beneficiaire,
                    BeneficiaireDTO.class);
            idBenef = respBenef.getBody().getId();
            // Traitez la réponse ici
        } catch (Exception e) {
            throw new BadRequestAlertException("Bénéficiaire Introuvable", ENTITY_NAME,
                    "Bénéficiaire Introuvable.");
        }

        Page<FactureIndividuelDTO> page = factureIndividuelService.findAllFacturesByPersonnePhysiquePag(pageable,
                idBenef);

        PagedResponse<FactureIndividuelDTO> response = new PagedResponse<>(
                page.getContent(),
                page.getTotalElements(),
                page.getTotalPages(),
                pageable.getPageSize());

        HttpHeaders headersResponse = PaginationUtil.generatePaginationHttpHeaders(page,
                "/api/facture-individuels-benef");

        return ResponseEntity.ok().headers(headersResponse).body(response);
    }

    @PostMapping("/facture-individuels-udam/detailss")
    @Transactional
    public ResponseEntity<DataResponseFactureIndivDto> createFactureIndividuelleUdamm(
            @Valid @RequestBody FactureIndivUdamAvecDetailDTO factureIndivAvecDetailDto) throws URISyntaxException {
        log.debug("REST request to save FactureIndividuel with detail : {}", factureIndivAvecDetailDto);
        if (factureIndivAvecDetailDto.getFi().getId() != null) {
            throw new BadRequestAlertException("A new factureIndividuel cannot already have an ID", ENTITY_NAME,
                    "idexists");
        }
        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add(AUTHORIZATION_HEADER, bearerToken);

        List<DetailFactureIndivPrestaAvecLibelleDto> dfiplsDto = new ArrayList<DetailFactureIndivPrestaAvecLibelleDto>();
        DetailFactureIndivPrestaAvecLibelleDto dfiplDto = new DetailFactureIndivPrestaAvecLibelleDto();

        List<DetailFactureIndivForfaitAvecLibelleDTO> dfiflsDto = new ArrayList<DetailFactureIndivForfaitAvecLibelleDTO>();
        // DetailFactureIndivForfaitAvecLibelleDTO dfiflDto = new
        // DetailFactureIndivForfaitAvecLibelleDTO();

        DataResponseFactureIndivDto response = new DataResponseFactureIndivDto();
        FactureIndividuelDTO result = new FactureIndividuelDTO();
        boolean validite = false;
        boolean temoin = false;

        // List<ForfaitChoisiDTO> forfaitsChoisis =
        // factureIndivAvecDetailDto.getForfaitsChoisis();

        List<PrestationChoisieDto> prestationsChoisies = factureIndivAvecDetailDto.getPrestationsChoisies();

        List<PrestationChoisieDto> prestationsChoisiesAvecProduits = new ArrayList<PrestationChoisieDto>();

        if (factureIndivAvecDetailDto.getFi().getTypeFacturation().toString() == "PARACTE") {
            if (prestationsChoisies.size() > 0) {
                for (int i = 0; i < prestationsChoisies.size(); i++) {
                    dfiplDto = new DetailFactureIndivPrestaAvecLibelleDto();
                    dfiplDto.setMontant(prestationsChoisies.get(i).getMontant());
                    dfiplDto.setMesure(prestationsChoisies.get(i).getMesure());
                    dfiplDto.setPartAssureur(prestationsChoisies.get(i).getPartAssureur());
                    dfiplDto.setPartClient(prestationsChoisies.get(i).getPartClient());
                    dfiplDto.setPrestation(prestationsChoisies.get(i).getPrestation().getLibelle());
                    dfiplDto.setQteNbreJour(prestationsChoisies.get(i).getQteNbreJour());
                    dfiplDto.setTauxCouverture(prestationsChoisies.get(i).getTauxCouverture());

                    dfiplsDto.add(dfiplDto);
                    /*
                     * for (int j = 0; j < prestationsChoisies.get(i).getProduits().size(); j++) {
                     * temoin = true;
                     * if (prestationsChoisies.get(i).getProduits().get(j).getQuantiteStock() >=
                     * prestationsChoisies
                     * .get(i)
                     * .getProduits().get(j).getQuantite()
                     * && prestationsChoisies.get(i).getProduits().get(j).getEstIdentifiable()) {
                     * for (int k = 0; k <
                     * prestationsChoisies.get(i).getProduits().get(j).getReferences()
                     * .size(); k++) {
                     * if (prestationsChoisies.get(i).getProduits().get(j).getReferences().get(k).
                     * equals("")
                     * || prestationsChoisies.get(i).getProduits().get(j).getReferences()
                     * .get(k) == null) {
                     * throw new BadRequestAlertException("BAD_REFERENCE", ENTITY_NAME,
                     * "Vous devez renseigner les références du produit : "
                     * + prestationsChoisies.get(i).getProduits().get(j)
                     * .getLibelleProduit());
                     * } else {
                     * // prestationsChoisiesAvecProduits.add(prestationsChoisies.get(i));
                     * }
                     * }
                     * } else if (prestationsChoisies.get(i).getProduits().get(j)
                     * .getQuantiteStock() < prestationsChoisies
                     * .get(i).getProduits().get(j).getQuantite()
                     * && prestationsChoisies.get(i).getProduits().get(j).getEstIdentifiable()) {
                     * throw new BadRequestAlertException("BAD_STOCK", ENTITY_NAME,
                     * "Le stock du produit : "
                     * + prestationsChoisies.get(i).getProduits().get(j).getLibelleProduit()
                     * + " est épuisé.");
                     * } else if
                     * (!prestationsChoisies.get(i).getProduits().get(j).getEstIdentifiable()) {
                     * // prestationsChoisiesAvecProduits.add(prestationsChoisies.get(i));
                     * }
                     * if (prestationsChoisies.get(i).getProduits() != null
                     * && prestationsChoisies.get(i).getProduits().size() > 0) {
                     * prestationsChoisiesAvecProduits.add(prestationsChoisies.get(i));
                     * }
                     * }
                     */
                }

                HttpEntity<BeneficiaireDTO> entityBen = new HttpEntity<BeneficiaireDTO>(headers);

                ResponseEntity<BeneficiaireDTO> responseEntityBenef = restTemplate.exchange(
                        this.applicationProperties.getRestUrlGestUdam() + "/api/beneficiaires/idBeneficiaire?code="
                                + factureIndivAvecDetailDto.getFi().getCodeBeneficiaire(),
                        HttpMethod.GET, entityBen, BeneficiaireDTO.class);

                // try {

                // Recherche du prestataire en fonction de l'id de la structure
                HttpEntity<StructureDTO> entityStructureDTO = new HttpEntity<StructureDTO>(headers);

                HttpEntity<PrestataireDTO> entityPrestataireDTO = new HttpEntity<PrestataireDTO>(headers);

                HttpEntity<String> entityStringDTO = new HttpEntity<String>(headers);

                PrestataireDTO prestataire = new PrestataireDTO();

                ResponseEntity<PrestataireDTO> responseEntityPrestataire = restTemplate.exchange(
                        this.applicationProperties.getRestUrlAdmin() + "/api/prestataires/structure/"
                                + factureIndivAvecDetailDto.getFi().getPrestataireId(),
                        HttpMethod.GET, entityStructureDTO, PrestataireDTO.class);

                ResponseEntity<PrestataireDTO> responseEntityPrestatairee = restTemplate.exchange(
                        this.applicationProperties.getRestUrlAdmin() + "/api/prestataires/structuree/"
                                + factureIndivAvecDetailDto.getFi().getPrestataireId(),
                        HttpMethod.GET, entityPrestataireDTO, PrestataireDTO.class);

                prestataire = responseEntityPrestataire.getBody();

                ResponseEntity<String> responseEntityLibelle = restTemplate.exchange(
                        this.applicationProperties.getRestUrlAdmin() + "/api/structures/libelleseulement?idStructure="
                                + responseEntityPrestatairee.getBody().getStructure().getId(),
                        HttpMethod.GET, entityStringDTO, String.class);

                if (prestataire == null) {
                    throw new BadRequestAlertException("PRESTATAIRE_INTROUVABLE", ENTITY_NAME,
                            "Prestataire introuvable!");
                }
                // factureIndivAvecDetailDto.getFi().setPrestataireId(prestataire.getId());

                factureIndivAvecDetailDto.getUserInfos().setLibelleStructure(responseEntityLibelle.getBody());

                factureIndivAvecDetailDto.getUserInfos().setFirstName("Agent");
                factureIndivAvecDetailDto.getUserInfos().setLastName("Hopitalia");

                // Recherche de l'assureur en fonction de l'id de la structure

                MutuelleDTO mutuelle = new MutuelleDTO();
                ResponseEntity<MutuelleDTO> responseEntityMutuelle = restTemplate.exchange(
                        this.applicationProperties.getRestUrlAdmin() + "/api/mutuelles/structure/"
                                + factureIndivAvecDetailDto.getFi().getAssureurId(),
                        HttpMethod.GET, entityStructureDTO, MutuelleDTO.class);
                mutuelle = responseEntityMutuelle.getBody();
                log.debug("mutuelle  : {}", mutuelle);
                if (mutuelle == null) {
                    throw new BadRequestAlertException("ASSUREUR_INTROUVABLE", ENTITY_NAME, "Assureur introuvable!");
                }
                factureIndivAvecDetailDto.getFi().setAssureurId(mutuelle.getId());

                UserInfosDTO user = factureIndivAvecDetailDto.getUserInfos();
                SimpleDateFormat formater = null;
                Date aujourdhui = new Date();
                formater = new SimpleDateFormat("yyyy'-'MM'SD'dd'F'hhmmss");

                Instant currentDate = Instant.now();
                DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy - hh:mm")
                        .withZone(ZoneId.systemDefault());
                factureIndivAvecDetailDto.getFi().setNumero(formater.format(aujourdhui));
                factureIndivAvecDetailDto.getFi().setInsertDate(currentDate);
                factureIndivAvecDetailDto.getFi().setEtat(EtatFactureIndiv.GENERE);
                factureIndivAvecDetailDto.getFi().setNatureFacture(NatureFacture.PRESTATION);
                factureIndivAvecDetailDto.getFi().setInsertUserId(user.getId());
                factureIndivAvecDetailDto.getFi()
                        .setPointPrestationId(responseEntityPrestatairee.getBody().getStructure().getId());
                log.debug("ddhhdhhhdhhdhdhhd : {}", responseEntityPrestatairee.getBody().getStructure().getId());

                factureIndivAvecDetailDto.getFi().setInsertUserId(user.getId());
                factureIndivAvecDetailDto.getFi().setPersonnePhysiqueId(responseEntityBenef.getBody().getId());
                if (factureIndivAvecDetailDto.getFi().getCodeBeneficiaire() == null) {

                    throw new BadRequestAlertException("Merci de remplir le code beneficiaire", ENTITY_NAME,
                            "Merci de remplir le code beneficiaire");
                }

                factureIndivAvecDetailDto.getFi()
                        .setTypeBeneficiaireId(responseEntityBenef.getBody().getTypeBeneficiaire().getId());
                // Mise à jour de la facture pour la génération du reçu
                try {
                    String dateNaissance = "";
                    if (responseEntityBenef.getBody().getDateNaissance() != null
                            && !responseEntityBenef.getBody().getDateNaissance().equals("")) {
                        dateNaissance = responseEntityBenef.getBody().getDateNaissance();
                    }
                    FactureIndivPdfDTO fipDTO = new FactureIndivPdfDTO(formater.format(aujourdhui),
                            DATE_TIME_FORMATTER.format(currentDate),
                            "" + factureIndivAvecDetailDto.getFi().getServiceTraitant(),
                            "" + factureIndivAvecDetailDto.getFi().getMedecinTraitant(),
                            // infos Etat CIvil Assure
                            "" + factureIndivAvecDetailDto.getFi().getTypePiece(),
                            "" + factureIndivAvecDetailDto.getFi().getNimeroPiece(),
                            "" + responseEntityBenef.getBody().getNom(),
                            "" + responseEntityBenef.getBody().getPrenom(),
                            "" + dateNaissance,
                            "" + responseEntityBenef.getBody().getLieuNaissance(),
                            "" + responseEntityBenef.getBody().getSexe(),
                            "" + responseEntityBenef.getBody().getAdresse(),
                            "" + responseEntityBenef.getBody().getTelephone(),
                            // infos Assure
                            "" + responseEntityBenef.getBody().getCode(),
                            "" + responseEntityBenef.getBody().getCode(),
                            "" + responseEntityBenef.getBody().getCode(),
                            "" + factureIndivAvecDetailDto.getInfosFacture().getRegime(),
                            "" + factureIndivAvecDetailDto.getInfosFacture().getStructureAffiliation(),
                            "" + responseEntityBenef.getBody().getTypeBeneficiaire().getLibelle(),
                            "" + responseEntityBenef.getBody().getDateDebutc()
                                    .format(DateTimeFormatter.ofPattern("dd/MM/yyyy")) + " - "
                                    + responseEntityBenef.getBody().getDateFinc()
                                            .format(DateTimeFormatter.ofPattern("dd/MM/yyyy")),
                            // infos Accompagnant
                            "" + factureIndivAvecDetailDto.getFi().getAccompagnantNom(),
                            "" + factureIndivAvecDetailDto.getFi().getAccompagnantPrenom(),
                            "" + factureIndivAvecDetailDto.getFi().getAccompagnantTel(),
                            // Infos Point de prestatation
                            "" + factureIndivAvecDetailDto.getUserInfos().getCodeStructure(),
                            "" + factureIndivAvecDetailDto.getUserInfos().getLibelleStructure(),
                            // infos prestation
                            dfiplsDto,
                            // Infos Montant
                            factureIndivAvecDetailDto.getFi().getMontant(),
                            factureIndivAvecDetailDto.getFi().getTiersPayant(),
                            factureIndivAvecDetailDto.getFi().getTicketModerateur(),
                            user.getFirstName() + " " + user.getLastName());
                    ObjectMapper mapper = new ObjectMapper();
                    // mapper.disable(JsonParser.Feature.ALLOW_UNQUOTED_FIELD_NAMES);
                    DataOjectDto doDTO = new DataOjectDto(fipDTO, "");
                    factureIndivAvecDetailDto.getFi()
                            .setDataObject(mapper.writerWithDefaultPrettyPrinter().writeValueAsString(doDTO));
                } catch (Exception e) {
                    // throw new BadRequestAlertException("ERREUR_PDF", ENTITY_NAME,
                    // e.getMessage());
                    throw new BadRequestAlertException("ERREUR_PDF", ENTITY_NAME,
                            "Erreur enregistrement les informations du pdf de la facture.");
                    // throw new BadRequestAlertException("", ENTITY_NAME, "Echec, Mise à jour de la
                    // facture pour la génération du reçu.");
                }
                result = factureIndividuelService.save(factureIndivAvecDetailDto.getFi());

                if (temoin) {
                    // Request to return JSON format
                    headers.setContentType(MediaType.APPLICATION_JSON);
                    headers.add(AUTHORIZATION_HEADER, bearerToken);

                    DataSortieStockFactureIndivDto dssfiDto = new DataSortieStockFactureIndivDto();
                    dssfiDto.setPrestations(prestationsChoisiesAvecProduits);
                    dssfiDto.setIdStructure(user.getIdStructure());
                    dssfiDto.setIdUser(user.getId());
                    dssfiDto.setIdFactureIndiv(result.getId());

                    try {
                        /*
                         * HttpEntity<DataSortieStockFactureIndivDto> entityCriteres = new
                         * HttpEntity<DataSortieStockFactureIndivDto>(
                         * dssfiDto, headers);
                         * validite = restTemplate.postForObject(
                         * this.applicationProperties.getRestUrlGestionStock()
                         * + "/api/sorties/facture-individuelle",
                         * entityCriteres, Boolean.class);
                         */
                        for (int i = 0; i < factureIndivAvecDetailDto.getDfip().size(); i++) {
                            factureIndivAvecDetailDto.getDfip().get(i).setFactureIndividuel(result);
                            detailFactureIndivPrestaService.save(factureIndivAvecDetailDto.getDfip().get(i));
                        }
                        /*
                         * if (!validite) {
                         * factureIndividuelService.delete(result.getId());
                         * response.setMsg("Echec, enregistrement de la facture.");
                         * // throw new Exception("Echec, enregistrement de la facture.");
                         * } else {
                         * for (int i = 0; i < factureIndivAvecDetailDto.getDfip().size(); i++) {
                         * factureIndivAvecDetailDto.getDfip().get(i).setFactureIndividuel(result);
                         * detailFactureIndivPrestaService.save(factureIndivAvecDetailDto.getDfip().get(
                         * i));
                         * }
                         * }
                         */

                    } catch (Exception e) {
                        factureIndividuelService.delete(result.getId());
                        response.setMsg("Echec, enregistrement de la facture.");
                        response.setStatus(true);
                        // throw new BadRequestAlertException("badgestionstock",ENTITY_NAME, "Echec mise
                        // à jour stock.");
                    }
                } else {
                    for (int i = 0; i < factureIndivAvecDetailDto.getDfip().size(); i++) {
                        factureIndivAvecDetailDto.getDfip().get(i).setFactureIndividuel(result);
                        detailFactureIndivPrestaService.save(factureIndivAvecDetailDto.getDfip().get(i));
                        response.setMsg("Facture générée avec succés.");
                        response.setStatus(true);
                    }
                }
            }
        }

        else {
            throw new BadRequestAlertException("Seulement Facturation par acte", ENTITY_NAME,
                    "Seulement Facturation par acte");
        }

        response.setFacture(result);
        return ResponseEntity.created(new URI("/api/facture-individuels/details/" + response.getFacture().getId()))
                .headers(HeaderUtil.createEntityCreationAlert(ENTITY_NAME, response.getFacture().getId().toString()))
                .body(response);
    }

    // Début Synchronisation offline

    @PostMapping("/facture-individuels-udam/synchronisation")
    @Transactional
    public ResponseEntity<DataResponseFactureIndivDto> createFactureIndividuelleUdamSync(
            @Valid @RequestBody FactureIndivUdamAvecDetailDTO factureIndivAvecDetailDto) throws URISyntaxException {
        log.debug("REST request to save FactureIndividuel with detail : {}", factureIndivAvecDetailDto);
        if (factureIndivAvecDetailDto.getFi().getId() != null) {
            throw new BadRequestAlertException("A new factureIndividuel cannot already have an ID", ENTITY_NAME,
                    "idexists");
        }
        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add(AUTHORIZATION_HEADER, bearerToken);

        List<DetailFactureIndivPrestaAvecLibelleDto> dfiplsDto = new ArrayList<DetailFactureIndivPrestaAvecLibelleDto>();
        DetailFactureIndivPrestaAvecLibelleDto dfiplDto = new DetailFactureIndivPrestaAvecLibelleDto();

        List<DetailFactureIndivForfaitAvecLibelleDTO> dfiflsDto = new ArrayList<DetailFactureIndivForfaitAvecLibelleDTO>();

        DataResponseFactureIndivDto response = new DataResponseFactureIndivDto();
        FactureIndividuelDTO result = new FactureIndividuelDTO();
        boolean validite = false;
        boolean temoin = false;

        List<PrestationChoisieDto> prestationsChoisies = factureIndivAvecDetailDto.getPrestationsChoisies();

        List<PrestationChoisieDto> prestationsChoisiesAvecProduits = new ArrayList<PrestationChoisieDto>();

        if (factureIndivAvecDetailDto.getFi().getTypeFacturation().toString() == "PARACTE") {
            if (prestationsChoisies.size() > 0) {
                for (int i = 0; i < prestationsChoisies.size(); i++) {
                    dfiplDto = new DetailFactureIndivPrestaAvecLibelleDto();
                    dfiplDto.setMontant(prestationsChoisies.get(i).getMontant());
                    dfiplDto.setMesure(prestationsChoisies.get(i).getMesure());
                    dfiplDto.setPartAssureur(prestationsChoisies.get(i).getPartAssureur());
                    dfiplDto.setPartClient(prestationsChoisies.get(i).getPartClient());
                    dfiplDto.setPrestation(prestationsChoisies.get(i).getPrestation().getLibelle());
                    dfiplDto.setQteNbreJour(prestationsChoisies.get(i).getQteNbreJour());
                    dfiplDto.setTauxCouverture(prestationsChoisies.get(i).getTauxCouverture());
                    dfiplsDto.add(dfiplDto);

                }

                HttpEntity<BeneficiaireDTO> entityBen = new HttpEntity<BeneficiaireDTO>(headers);

                ResponseEntity<BeneficiaireDTO> responseEntityBenef = restTemplate.exchange(
                        this.applicationProperties.getRestUrlGestUdam() + "/api/beneficiaires/idBeneficiaire?code="
                                + factureIndivAvecDetailDto.getFi().getCodeBeneficiaire(),
                        HttpMethod.GET, entityBen, BeneficiaireDTO.class);

                log.debug("bbbbbbbebeeeeeeeennnnnn : {}", responseEntityBenef.getBody());

                HttpEntity<StructureDTO> entityStructureDTO = new HttpEntity<StructureDTO>(headers);

                HttpEntity<PrestataireDTO> entityPrestataireDTO = new HttpEntity<PrestataireDTO>(headers);

                HttpEntity<Long> entityPrestataireDTOLong = new HttpEntity<Long>(headers);

                HttpEntity<String> entityStringDTO = new HttpEntity<String>(headers);

                PrestataireDTO prestataire = new PrestataireDTO();

                ResponseEntity<Long> responseEntityPrestataireStructure = restTemplate.exchange(
                        this.applicationProperties.getRestUrlAdmin() + "/api/prestataires/structureId?structureId="
                                + factureIndivAvecDetailDto.getUserInfos().getIdStructure(),
                        HttpMethod.GET, entityPrestataireDTOLong, Long.class);

                log.debug("bbbbjllllllll : {}", responseEntityPrestataireStructure.getBody());

                ResponseEntity<PrestataireDTO> responseEntityPrestataire = restTemplate.exchange(
                        this.applicationProperties.getRestUrlAdmin() + "/api/prestataires/structure/"
                                + factureIndivAvecDetailDto.getUserInfos().getIdStructure(),
                        HttpMethod.GET, entityStructureDTO, PrestataireDTO.class);

                ResponseEntity<PrestataireDTO> responseEntityPrestatairee = restTemplate.exchange(
                        this.applicationProperties.getRestUrlAdmin() + "/api/prestataires/structuree/"
                                + responseEntityPrestataireStructure.getBody(),
                        HttpMethod.GET, entityPrestataireDTO, PrestataireDTO.class);

                prestataire = responseEntityPrestataire.getBody();

                ResponseEntity<String> responseEntityLibelle = restTemplate.exchange(
                        this.applicationProperties.getRestUrlAdmin() + "/api/structures/libelleseulement?idStructure="
                                + responseEntityPrestatairee.getBody().getStructure().getId(),
                        HttpMethod.GET, entityStringDTO, String.class);

                HttpEntity<TypeBeneficiaireDTOS> typeBeneficiaireDTOS = new HttpEntity<TypeBeneficiaireDTOS>(headers);

                ResponseEntity<TypeBeneficiaireDTOS> responseEntityTB = restTemplate.exchange(
                        this.applicationProperties.getRestUrlGestUdam() + "/api/type-beneficiaires/"
                                + responseEntityBenef.getBody().getTypeBeneficiaire().getId(),
                        HttpMethod.GET, typeBeneficiaireDTOS, TypeBeneficiaireDTOS.class);

                if (prestataire == null) {
                    throw new BadRequestAlertException("PRESTATAIRE_INTROUVABLE", ENTITY_NAME,
                            "Prestataire introuvable!");
                }

                factureIndivAvecDetailDto.getUserInfos().setLibelleStructure(responseEntityLibelle.getBody());

                UserInfosDTO user = factureIndivAvecDetailDto.getUserInfos();
                SimpleDateFormat formater = null;
                Date aujourdhui = new Date();
                formater = new SimpleDateFormat("yyyy'-'MM'SD'dd'F'hhmmss");
                Instant currentDate = Instant.now();
                DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy - hh:mm")
                        .withZone(ZoneId.systemDefault());
                factureIndivAvecDetailDto.getFi().setNumero(formater.format(aujourdhui));
                factureIndivAvecDetailDto.getFi().setInsertDate(currentDate);
                factureIndivAvecDetailDto.getFi().setEtat(EtatFactureIndiv.GENERE);
                factureIndivAvecDetailDto.getFi().setNatureFacture(NatureFacture.PRESTATION);
                factureIndivAvecDetailDto.getFi().setInsertUserId(user.getId());
                factureIndivAvecDetailDto.getFi().setAssureurId(responseEntityTB.getBody().getStructureId());
                factureIndivAvecDetailDto.getFi()
                        .setPointPrestationId(responseEntityPrestatairee.getBody().getStructure().getId());
                factureIndivAvecDetailDto.getFi().setIdRegion(factureIndivAvecDetailDto.getUserInfos().getIdRegion());
                factureIndivAvecDetailDto.getFi()
                        .setCatTypeBeneficiaireId(responseEntityTB.getBody().getCategorieTB().getId());
                factureIndivAvecDetailDto.getFi().setPrestataireId(responseEntityPrestataireStructure.getBody());

                log.debug("ddhhdhhhdhhdhdhhd : {}", responseEntityPrestatairee.getBody().getStructure().getId());

                factureIndivAvecDetailDto.getFi().setInsertUserId(user.getId());
                factureIndivAvecDetailDto.getFi().setPersonnePhysiqueId(responseEntityBenef.getBody().getId());
                if (factureIndivAvecDetailDto.getFi().getCodeBeneficiaire() == null) {

                    throw new BadRequestAlertException("Merci de remplir le code beneficiaire", ENTITY_NAME,
                            "Merci de remplir le code beneficiaire");
                }

                factureIndivAvecDetailDto.getFi()
                        .setTypeBeneficiaireId(responseEntityBenef.getBody().getTypeBeneficiaire().getId());
                // Mise à jour de la facture pour la génération du reçu
                try {
                    String dateNaissance = "";
                    if (responseEntityBenef.getBody().getDateNaissance() != null
                            && !responseEntityBenef.getBody().getDateNaissance().equals("")) {
                        dateNaissance = responseEntityBenef.getBody().getDateNaissance();
                    }
                    FactureIndivPdfDTO fipDTO = new FactureIndivPdfDTO(formater.format(aujourdhui),
                            DATE_TIME_FORMATTER.format(currentDate),
                            "" + factureIndivAvecDetailDto.getFi().getServiceTraitant(),
                            "" + factureIndivAvecDetailDto.getFi().getMedecinTraitant(),
                            // infos Etat CIvil Assure
                            "" + factureIndivAvecDetailDto.getFi().getTypePiece(),
                            "" + factureIndivAvecDetailDto.getFi().getNimeroPiece(),
                            "" + responseEntityBenef.getBody().getNom(),
                            "" + responseEntityBenef.getBody().getPrenom(),
                            "" + dateNaissance,
                            "" + responseEntityBenef.getBody().getLieuNaissance(),
                            "" + responseEntityBenef.getBody().getSexe(),
                            "" + responseEntityBenef.getBody().getAdresse(),
                            "" + responseEntityBenef.getBody().getTelephone(),
                            // infos Assure
                            "" + responseEntityBenef.getBody().getCode(),
                            "" + responseEntityBenef.getBody().getCode(),
                            "" + responseEntityBenef.getBody().getCode(),
                            "" + factureIndivAvecDetailDto.getInfosFacture().getRegime(),
                            "" + factureIndivAvecDetailDto.getInfosFacture().getStructureAffiliation(),
                            "" + responseEntityBenef.getBody().getTypeBeneficiaire().getLibelle(),
                            "" + responseEntityBenef.getBody().getDateDebutc()
                                    .format(DateTimeFormatter.ofPattern("dd/MM/yyyy")) + " - "
                                    + responseEntityBenef.getBody().getDateFinc()
                                            .format(DateTimeFormatter.ofPattern("dd/MM/yyyy")),
                            // infos Accompagnant
                            "" + factureIndivAvecDetailDto.getFi().getAccompagnantNom(),
                            "" + factureIndivAvecDetailDto.getFi().getAccompagnantPrenom(),
                            "" + factureIndivAvecDetailDto.getFi().getAccompagnantTel(),
                            // Infos Point de prestatation
                            "" + factureIndivAvecDetailDto.getUserInfos().getCodeStructure(),
                            "" + factureIndivAvecDetailDto.getUserInfos().getLibelleStructure(),
                            // infos prestation
                            dfiplsDto,
                            // Infos Montant
                            factureIndivAvecDetailDto.getFi().getMontant(),
                            factureIndivAvecDetailDto.getFi().getTiersPayant(),
                            factureIndivAvecDetailDto.getFi().getTicketModerateur(),
                            user.getFirstName() + " " + user.getLastName());
                    ObjectMapper mapper = new ObjectMapper();
                    // mapper.disable(JsonParser.Feature.ALLOW_UNQUOTED_FIELD_NAMES);
                    DataOjectDto doDTO = new DataOjectDto(fipDTO, "");
                    factureIndivAvecDetailDto.getFi()
                            .setDataObject(mapper.writerWithDefaultPrettyPrinter().writeValueAsString(doDTO));
                } catch (Exception e) {
                    // throw new BadRequestAlertException("ERREUR_PDF", ENTITY_NAME,
                    // e.getMessage());
                    throw new BadRequestAlertException("ERREUR_PDF", ENTITY_NAME,
                            "Erreur enregistrement les informations du pdf de la facture.");
                    // throw new BadRequestAlertException("", ENTITY_NAME, "Echec, Mise à jour de la
                    // facture pour la génération du reçu.");
                }
                result = factureIndividuelService.save(factureIndivAvecDetailDto.getFi());

                if (temoin) {
                    // Request to return JSON format
                    headers.setContentType(MediaType.APPLICATION_JSON);
                    headers.add(AUTHORIZATION_HEADER, bearerToken);

                    DataSortieStockFactureIndivDto dssfiDto = new DataSortieStockFactureIndivDto();
                    dssfiDto.setPrestations(prestationsChoisiesAvecProduits);
                    dssfiDto.setIdStructure(user.getIdStructure());
                    dssfiDto.setIdUser(user.getId());
                    dssfiDto.setIdFactureIndiv(result.getId());

                    try {
                        /*
                         * HttpEntity<DataSortieStockFactureIndivDto> entityCriteres = new
                         * HttpEntity<DataSortieStockFactureIndivDto>(
                         * dssfiDto, headers);
                         * validite = restTemplate.postForObject(
                         * this.applicationProperties.getRestUrlGestionStock()
                         * + "/api/sorties/facture-individuelle",
                         * entityCriteres, Boolean.class);
                         */
                        for (int i = 0; i < factureIndivAvecDetailDto.getDfip().size(); i++) {
                            factureIndivAvecDetailDto.getDfip().get(i).setFactureIndividuel(result);
                            detailFactureIndivPrestaService.save(factureIndivAvecDetailDto.getDfip().get(i));
                        }
                        /*
                         * if (!validite) {
                         * factureIndividuelService.delete(result.getId());
                         * response.setMsg("Echec, enregistrement de la facture.");
                         * // throw new Exception("Echec, enregistrement de la facture.");
                         * } else {
                         * for (int i = 0; i < factureIndivAvecDetailDto.getDfip().size(); i++) {
                         * factureIndivAvecDetailDto.getDfip().get(i).setFactureIndividuel(result);
                         * detailFactureIndivPrestaService.save(factureIndivAvecDetailDto.getDfip().get(
                         * i));
                         * }
                         * }
                         */

                    } catch (Exception e) {
                        factureIndividuelService.delete(result.getId());
                        response.setMsg("Echec, enregistrement de la facture.");
                        response.setStatus(false);
                        // throw new BadRequestAlertException("badgestionstock",ENTITY_NAME, "Echec mise
                        // à jour stock.");
                    }
                } else {
                    for (int i = 0; i < factureIndivAvecDetailDto.getDfip().size(); i++) {
                        factureIndivAvecDetailDto.getDfip().get(i).setFactureIndividuel(result);
                        detailFactureIndivPrestaService.save(factureIndivAvecDetailDto.getDfip().get(i));
                        response.setMsg("Facture générée avec succés.");
                        response.setStatus(true);
                    }
                }
            }
        }

        else {
            throw new BadRequestAlertException("Seulement Facturation par acte", ENTITY_NAME,
                    "Seulement Facturation par acte");
        }

        response.setFacture(result);
        return ResponseEntity.created(new URI("/api/facture-individuels/details/" + response.getFacture().getId()))
                .headers(HeaderUtil.createEntityCreationAlert(ENTITY_NAME, response.getFacture().getId().toString()))
                .body(response);
    }

    /**
     * POST /facture-individuels/synchronisation-gratuit : Create a new
     * factureIndividuel.
     *
     * @param factureIndivAvecDetailDto the factureIndividuelDTO to create
     * @return the ResponseEntity with status 201 (Created) and with body the new
     *         factureIndividuelDTO, or with status 400 (Bad Request) if the
     *         factureIndividuel has already an ID
     * @throws URISyntaxException if the Location URI syntax is incorrect
     */
    @PostMapping("/facture-individuels/synchronisation-gratuit")
    @Transactional
    public ResponseEntity<DataResponseFactureIndivDto> createFactureIndividuelleIndivInitiativeGratuiteSync(
            @Valid @RequestBody FactureIndivAvecDetailDtos factureIndivAvecDetailDto) throws URISyntaxException {
        log.debug("REST request to save FactureIndividuel with detail : {}", factureIndivAvecDetailDto);
        if (factureIndivAvecDetailDto.getFi().getId() != null) {
            throw new BadRequestAlertException("A new factureIndividuel cannot already have an ID", ENTITY_NAME,
                    "idexists");
        }
        log.debug("@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@---getDatePrestation---))) : {}",
                factureIndivAvecDetailDto.getFi().getDatePrestation());

        Instant currentDate = Instant.now();

        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add(AUTHORIZATION_HEADER, bearerToken);

        List<DetailFactureIndivPrestaAvecLibelleDto> dfiplsDto = new ArrayList<DetailFactureIndivPrestaAvecLibelleDto>();
        DetailFactureIndivPrestaAvecLibelleDto dfiplDto = new DetailFactureIndivPrestaAvecLibelleDto();
        DataResponseFactureIndivDto response = new DataResponseFactureIndivDto();
        FactureIndividuelDTO result = new FactureIndividuelDTO();
        boolean validite = false;
        boolean temoin = false;

        List<PrestationChoisieDto> prestationsChoisies = factureIndivAvecDetailDto.getPrestationsChoisies();
        // List<PrestationChoisieDto> prestationsChoisiesAvecProduits =
        // factureIndivAvecDetailDto.getPrestationsChoisies();
        List<PrestationChoisieDto> prestationsChoisiesAvecProduits = new ArrayList<PrestationChoisieDto>();
        for (int i = 0; i < prestationsChoisies.size(); i++) {
            dfiplDto = new DetailFactureIndivPrestaAvecLibelleDto();
            dfiplDto.setMontant(prestationsChoisies.get(i).getMontant());
            dfiplDto.setMesure(prestationsChoisies.get(i).getMesure());
            dfiplDto.setPartAssureur(prestationsChoisies.get(i).getPartAssureur());
            dfiplDto.setPartClient(prestationsChoisies.get(i).getPartClient());
            dfiplDto.setPrestation(prestationsChoisies.get(i).getPrestation().getLibelle());
            dfiplDto.setQteNbreJour(prestationsChoisies.get(i).getQteNbreJour());
            dfiplDto.setTauxCouverture(prestationsChoisies.get(i).getTauxCouverture());
            dfiplsDto.add(dfiplDto);

        }

        // try {

        // Recherche du prestataire en fonction de l'id de la structure
        HttpEntity<StructureDTO> entityStructureDTO = new HttpEntity<StructureDTO>(headers);

        HttpEntity<PrestataireDTO> entityPrestataireDTO = new HttpEntity<PrestataireDTO>(headers);

        HttpEntity<Long> entityPrestataireDTOLong = new HttpEntity<Long>(headers);

        HttpEntity<String> entityStringDTO = new HttpEntity<String>(headers);

        PrestataireDTO prestataire = new PrestataireDTO();

        ResponseEntity<Long> responseEntityPrestataireStructure = restTemplate.exchange(
                this.applicationProperties.getRestUrlAdmin() + "/api/prestataires/structureId?structureId="
                        + factureIndivAvecDetailDto.getUserInfos().getIdStructure(),
                HttpMethod.GET, entityPrestataireDTOLong, Long.class);

        ResponseEntity<PrestataireDTO> responseEntityPrestataire = restTemplate.exchange(
                this.applicationProperties.getRestUrlAdmin() + "/api/prestataires/structure/"
                        + factureIndivAvecDetailDto.getUserInfos().getIdStructure(),
                HttpMethod.GET, entityStructureDTO, PrestataireDTO.class);

        ResponseEntity<PrestataireDTO> responseEntityPrestatairee = restTemplate.exchange(
                this.applicationProperties.getRestUrlAdmin() + "/api/prestataires/structuree/"
                        + responseEntityPrestataireStructure.getBody(),
                HttpMethod.GET, entityPrestataireDTO, PrestataireDTO.class);

        prestataire = responseEntityPrestataire.getBody();

        ResponseEntity<String> responseEntityLibelle = restTemplate.exchange(
                this.applicationProperties.getRestUrlAdmin() + "/api/structures/libelleseulement?idStructure="
                        + responseEntityPrestatairee.getBody().getStructure().getId(),
                HttpMethod.GET, entityStringDTO, String.class);

        HttpEntity<TypeBeneficiaireDTOS> typeBeneficiaireDTOS = new HttpEntity<TypeBeneficiaireDTOS>(headers);

        ResponseEntity<TypeBeneficiaireDTOS> responseEntityTB = restTemplate.exchange(
                this.applicationProperties.getRestUrlGestUdam() + "/api/type-beneficiaires/gratuit?code="
                        + factureIndivAvecDetailDto.getClient().getCniPere(),
                HttpMethod.GET, typeBeneficiaireDTOS, TypeBeneficiaireDTOS.class);

        if (prestataire == null) {
            throw new BadRequestAlertException("PRESTATAIRE_INTROUVABLE", ENTITY_NAME, "Prestataire introuvable!");
        }
        // factureIndivAvecDetailDto.getFi().setPrestataireId(prestataire.getId());

        // Recherche de l'assureur en fonction de l'id de la structure
        MutuelleDTO mutuelle = new MutuelleDTO();
        ResponseEntity<MutuelleDTO> responseEntityMutuelle = restTemplate.exchange(
                this.applicationProperties.getRestUrlAdmin() + "/api/mutuelles/structure/"
                        + factureIndivAvecDetailDto.getAssureur().getId(),
                HttpMethod.GET, entityStructureDTO, MutuelleDTO.class);
        mutuelle = responseEntityMutuelle.getBody();

        // Recherche du prestataire en fonction de l'id de la structure

        if (prestataire == null) {
            throw new BadRequestAlertException("PRESTATAIRE_INTROUVABLE", ENTITY_NAME,
                    "Prestataire introuvable!");
        }
        // factureIndivAvecDetailDto.getFi().setPrestataireId(prestataire.getId());

        if (mutuelle == null) {
            throw new BadRequestAlertException("ASSUREUR_INTROUVABLE", ENTITY_NAME, "Assureur introuvable!");
        }
        factureIndivAvecDetailDto.getFi().setAssureurId(mutuelle.getId());
        // PersonnePhysiqueDTO personnePhysiqueDTO = new PersonnePhysiqueDTO();
        // Enregistrement de PersonnePhysique
        if (factureIndivAvecDetailDto.getClient().getId() == null) {
            // Ajout infos client et PersonnePhysique
            ClientDTO clientDTO = new ClientDTO();
            factureIndivAvecDetailDto.getClient().setPrestataireId(responseEntityPrestataireStructure.getBody());
            factureIndivAvecDetailDto.getClient().setDateInsert(currentDate);
            factureIndivAvecDetailDto.getClient().setUserIdInsert(factureIndivAvecDetailDto.getUserInfos().getId());
            factureIndivAvecDetailDto.getClient()
                    .setTypeBeneficiaireId(responseEntityTB.getBody().getId());

            clientDTO.setRegionId(factureIndivAvecDetailDto.getClient().getRegionId());
            clientDTO = clientService.save(factureIndivAvecDetailDto.getClient());
            clientService.save(clientDTO);
        } else {
            // Modification infos client et PersonnePhysique
            ClientDTO clientDTO = new ClientDTO();
            factureIndivAvecDetailDto.getClient().setPrestataireId(responseEntityPrestataireStructure.getBody());
            factureIndivAvecDetailDto.getClient().setLastDateUpdate(currentDate);
            factureIndivAvecDetailDto.getClient().setUserIdUpdate(factureIndivAvecDetailDto.getUserInfos().getId());
            clientDTO = clientService.save(factureIndivAvecDetailDto.getClient());

            clientService.save(clientDTO);
        }

        log.debug("prestationsChoisiesAvecProduits.size() : {}", prestationsChoisiesAvecProduits.size());
        UserInfosDTO user = factureIndivAvecDetailDto.getUserInfos();
        log.debug("user :{}", user);
        SimpleDateFormat formater = null;
        Date aujourdhui = new Date();
        formater = new SimpleDateFormat("yyyy'-'MM'SD'dd'F'hhmmss");

        DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy - hh:mm")
                .withZone(ZoneId.systemDefault());
        factureIndivAvecDetailDto.getFi().setNumero(formater.format(aujourdhui));
        factureIndivAvecDetailDto.getFi().setInsertDate(currentDate);
        factureIndivAvecDetailDto.getFi().setEtat(EtatFactureIndiv.GENERE);
        factureIndivAvecDetailDto.getFi().setNatureFacture(NatureFacture.PRESTATION);
        factureIndivAvecDetailDto.getFi().setInsertUserId(user.getId());
        factureIndivAvecDetailDto.getFi()
                .setTypeBeneficiaireId(responseEntityTB.getBody().getId());
        factureIndivAvecDetailDto.getFi()
                .setPointPrestationId(responseEntityPrestatairee.getBody().getStructure().getId());
        factureIndivAvecDetailDto.setTypeBeneficiaire(responseEntityTB.getBody());
        // Mise à jour de la facture pour la génération du reçu
        try {
            String dateNaissance = "";
            if (factureIndivAvecDetailDto.getInfosFacture().getDateNaissance() != null
                    && !factureIndivAvecDetailDto.getInfosFacture().getDateNaissance().equals("")) {
                dateNaissance = factureIndivAvecDetailDto.getInfosFacture().getDateNaissance()
                        .format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));
            }
            FactureIndivPdfDTO fipDTO = new FactureIndivPdfDTO(formater.format(aujourdhui),
                    DATE_TIME_FORMATTER.format(currentDate),
                    "" + factureIndivAvecDetailDto.getFi().getServiceTraitant(),
                    "" + factureIndivAvecDetailDto.getFi().getMedecinTraitant(),
                    // infos Etat CIvil Assure
                    "" + factureIndivAvecDetailDto.getClient().getTypePiece(),
                    "" + factureIndivAvecDetailDto.getClient().getPiece(),
                    "" + factureIndivAvecDetailDto.getClient().getNom(),
                    "" + factureIndivAvecDetailDto.getClient().getPrenom(), "" + dateNaissance, "", // Lieu de naissance
                    "" + factureIndivAvecDetailDto.getClient().getGenre(),
                    "" + factureIndivAvecDetailDto.getClient().getAdresse(),
                    "" + factureIndivAvecDetailDto.getClient().getTelephone(),
                    // infos Assure
                    "", // + personnePhysiqueDTO.getImmatriculation(), // +
                    // factureIndivAvecDetailDto.getInfosFacture().getImmatriculation(),
                    "", // + factureIndivAvecDetailDto.getInfosFacture().getCodeAssure(),
                    "", // + personnePhysiqueDTO.getImmatriculation(), // +
                    // factureIndivAvecDetailDto.getInfosFacture().getImmatriculation(),
                    "" + factureIndivAvecDetailDto.getAssureur().getType().getLibelle(), // BIG METTRE LE REGIME
                    "" + factureIndivAvecDetailDto.getAssureur().getLibelle(),
                    "" + factureIndivAvecDetailDto.getTypeBeneficiaire().getLibelle(), "" + " - ",
                    // infos Accompagnant
                    "" + factureIndivAvecDetailDto.getFi().getAccompagnantNom(),
                    "" + factureIndivAvecDetailDto.getFi().getAccompagnantPrenom(),
                    "" + factureIndivAvecDetailDto.getFi().getAccompagnantTel(),
                    // Infos Point de prestatation
                    "" + factureIndivAvecDetailDto.getUserInfos().getCodeStructure(),
                    "" + factureIndivAvecDetailDto.getUserInfos().getLibelleStructure(),
                    // infos prestation
                    dfiplsDto,
                    // Infos Montant
                    factureIndivAvecDetailDto.getFi().getMontant(), factureIndivAvecDetailDto.getFi().getTiersPayant(),
                    factureIndivAvecDetailDto.getFi().getTicketModerateur(),
                    user.getFirstName() + " " + user.getLastName());
            // fipDTO.set
            ObjectMapper mapper = new ObjectMapper();
            // mapper.disable(JsonParser.Feature.ALLOW_UNQUOTED_FIELD_NAMES);
            DataOjectDto doDTO = new DataOjectDto(fipDTO, "");
            factureIndivAvecDetailDto.getFi()
                    .setDataObject(mapper.writerWithDefaultPrettyPrinter().writeValueAsString(doDTO));

        } catch (Exception e) {

            throw new BadRequestAlertException("ERREUR_PDF", ENTITY_NAME,
                    "Erreur enregistrement les informations du pdf de la facture.");
        }
        result = factureIndividuelService.save(factureIndivAvecDetailDto.getFi());

        log.debug("result1111 :{}", result, temoin);
        if (temoin) {
            // Request to return JSON format
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.add(AUTHORIZATION_HEADER, bearerToken);

            DataSortieStockFactureIndivDto dssfiDto = new DataSortieStockFactureIndivDto();
            dssfiDto.setPrestations(prestationsChoisiesAvecProduits);
            dssfiDto.setIdStructure(user.getIdStructure());
            dssfiDto.setIdUser(user.getId());
            dssfiDto.setIdFactureIndiv(result.getId());

        }

        response.setFacture(result);
        log.debug("response:{}", response);

        return ResponseEntity
                .created(new URI("/api/facture-individuels/initiative-gratuitee/" + response.getFacture().getId()))
                .headers(HeaderUtil.createEntityCreationAlert(ENTITY_NAME, response.getFacture().getId().toString()))
                .body(response);
    }

    // Fin Synchronisation offline
}
