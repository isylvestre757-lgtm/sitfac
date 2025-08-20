package sn.cmu.sitfac.web.rest;

import java.net.URI;
import java.net.URISyntaxException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import javax.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.json.JsonParser;
import org.springframework.boot.json.JsonParserFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.HttpStatusCodeException;
import org.springframework.web.client.RestTemplate;

import io.github.jhipster.web.util.ResponseUtil;
import sn.cmu.sitfac.config.ApplicationProperties;
import sn.cmu.sitfac.domain.enumeration.Genre;
import sn.cmu.sitfac.domain.enumeration.TypePiece;
import sn.cmu.sitfac.service.ClientService;
import sn.cmu.sitfac.service.EnrolUserService;
import sn.cmu.sitfac.service.dto.ClientDTO;
import sn.cmu.sitfac.service.dto.EnrolUserDTO;
import sn.cmu.sitfac.service.dto.InfosFactureIndividuelleDto;
import sn.cmu.sitfac.service.dto.InfosRegimeAdhesionDto;
import sn.cmu.sitfac.web.rest.errors.BadRequestAlertException;
import sn.cmu.sitfac.web.rest.util.HeaderUtil;
import sn.cmu.sitfac.web.rest.util.PaginationUtil;
 

/**
 * REST controller for managing EnrolUser.
 */
@RestController
@RequestMapping("/api")
public class EnrolUserResource {

    private final Logger log = LoggerFactory.getLogger(EnrolUserResource.class);

    private static final String ENTITY_NAME = "sitfacEnrolUser";

    private final EnrolUserService enrolUserService;

    private final ClientService clientService;

    RestTemplate restTemplate = new RestTemplate();
    HttpHeaders headers = new HttpHeaders();

   // private static final String REST_URI_GESTAM  = "http://localhost:9091/api/adhesions/cotisation-convention";
    
    public static final String AUTHORIZATION_HEADER = "Authorization";

    @Autowired
    private HttpServletRequest request;

    private LocalDate v_today;

    @Autowired
    ApplicationProperties applicationProperties;

    public EnrolUserResource(EnrolUserService enrolUserService, ClientService clientService) {
        this.enrolUserService = enrolUserService;
        this.clientService = clientService;
        this.v_today = LocalDate.now();
    }

    /**
     * POST  /enrol-users : Create a new enrolUser.
     *
     * @param enrolUserDTO the enrolUserDTO to create
     * @return the ResponseEntity with status 201 (Created) and with body the new enrolUserDTO, or with status 400 (Bad Request) if the enrolUser has already an ID
     * @throws URISyntaxException if the Location URI syntax is incorrect
     */
    @PostMapping("/enrol-users")
    public ResponseEntity<EnrolUserDTO> createEnrolUser(@RequestBody EnrolUserDTO enrolUserDTO) throws URISyntaxException {
        log.debug("REST request to save EnrolUser : {}", enrolUserDTO);
        if (enrolUserDTO.getId() != null) 
        {
            if (enrolUserDTO.getId() != 0) 
            {
                throw new BadRequestAlertException("A new enrolUser cannot already have an ID", ENTITY_NAME, "idexists");
            }
        }
        
        enrolUserDTO.setDateEnrolement(this.v_today);
        if (enrolUserDTO.getTypePiece().equalsIgnoreCase("CIN")) {
            enrolUserDTO.setTypePiece("CNI");
        }
        
        
        if (enrolUserDTO.getGenre().equalsIgnoreCase("M"))
            enrolUserDTO.setGenre(Genre.MASCULIN.name());
        else if (enrolUserDTO.getGenre().equalsIgnoreCase("F")) enrolUserDTO.setGenre(Genre.FEMININ.name());
        
        
        
        EnrolUserDTO result = enrolUserService.save(enrolUserDTO);
        return ResponseEntity.created(new URI("/api/enrol-users/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(ENTITY_NAME, result.getId().toString()))
            .body(result);
    }

    /**
     * PUT  /enrol-users : Updates an existing enrolUser.
     *
     * @param enrolUserDTO the enrolUserDTO to update
     * @return the ResponseEntity with status 200 (OK) and with body the updated enrolUserDTO,
     * or with status 400 (Bad Request) if the enrolUserDTO is not valid,
     * or with status 500 (Internal Server Error) if the enrolUserDTO couldn't be updated
     * @throws URISyntaxException if the Location URI syntax is incorrect
     */
    @PutMapping("/enrol-users")
    public ResponseEntity<EnrolUserDTO> updateEnrolUser(@RequestBody EnrolUserDTO enrolUserDTO) throws URISyntaxException {
        log.debug("REST request to update EnrolUser : {}", enrolUserDTO);
        if (enrolUserDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        EnrolUserDTO result = enrolUserService.save(enrolUserDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(ENTITY_NAME, enrolUserDTO.getId().toString()))
            .body(result);
    }

    /**
     * GET  /enrol-users : get all the enrolUsers.
     *
     * @param pageable the pagination information
     * @return the ResponseEntity with status 200 (OK) and the list of enrolUsers in body
     */
    @GetMapping("/enrol-users")
    public ResponseEntity<List<EnrolUserDTO>> getAllEnrolUsers(Pageable pageable) {
        log.debug("REST request to get a page of EnrolUsers");
        Page<EnrolUserDTO> page = enrolUserService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(page, "/api/enrol-users");
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * GET  /enrol-users/:id : get the "id" enrolUser.
     *
     * @param id the id of the enrolUserDTO to retrieve
     * @return the ResponseEntity with status 200 (OK) and with body the enrolUserDTO, or with status 404 (Not Found)
     */
    @GetMapping("/enrol-users/{id}")
    public ResponseEntity<EnrolUserDTO> getEnrolUser(@PathVariable Long id) {
        log.debug("REST request to get EnrolUser : {}", id);
        Optional<EnrolUserDTO> enrolUserDTO = enrolUserService.findOne(id);
        return ResponseUtil.wrapOrNotFound(enrolUserDTO);
    }

    /**
     * DELETE  /enrol-users/:id : delete the "id" enrolUser.
     *
     * @param id the id of the enrolUserDTO to delete
     * @return the ResponseEntity with status 200 (OK)
     */
    @DeleteMapping("/enrol-users/{id}")
    public ResponseEntity<Void> deleteEnrolUser(@PathVariable Long id) {
        log.debug("REST request to delete EnrolUser : {}", id);
        enrolUserService.delete(id);
        return ResponseEntity.ok().headers(HeaderUtil.createEntityDeletionAlert(ENTITY_NAME, id.toString())).build();
    }

    /**
     * GET  /adhesion-convention/enrollement/:idEnrollement : get all the conventions By Prestataire.
     *
     * @param idEnrollement
     * @return the ResponseEntity with status 200 (OK) and the list of conventions in body
     */
    @GetMapping("/adhesion-convention/enrollement/{idEnrollement}")
    public InfosFactureIndividuelleDto getConventionsByPrestataire(@PathVariable Long idEnrollement) {
        log.debug("REST request to get EnrolUser : {}", idEnrollement);
        Optional<EnrolUserDTO> enrolUserDTO = enrolUserService.findOne(idEnrollement);
        InfosFactureIndividuelleDto infos = new InfosFactureIndividuelleDto();
        infos.setChoixRegime("");
        InfosFactureIndividuelleDto infosSolde = new InfosFactureIndividuelleDto();
        InfosFactureIndividuelleDto infosMutuelle = new InfosFactureIndividuelleDto();
        InfosRegimeAdhesionDto infosRegimeSolde = new InfosRegimeAdhesionDto();
        InfosRegimeAdhesionDto infosRegimeMutuelle = new InfosRegimeAdhesionDto();
        if (enrolUserDTO.isPresent()){
            if (enrolUserDTO.get().getEtat().equals("")){
                try {
                    List<String> regimes=new ArrayList<>();
                    int nbreRegime = 0;
                    RestTemplate restTemplate = new RestTemplate();
                    HttpHeaders headers = new HttpHeaders();
                    headers.set("Accept", "application/json");
                    String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
                    log.info("TOKEN S TOKEN ------------------------ : {}", bearerToken);
            
                    headers.setContentType(MediaType.APPLICATION_JSON);        
                    headers.add(AUTHORIZATION_HEADER, bearerToken);
    
                    HttpEntity<EnrolUserDTO> entityEnrolUserDTO = new HttpEntity<EnrolUserDTO>(enrolUserDTO.get(), headers);
                    infosMutuelle = restTemplate.postForObject(this.applicationProperties.getRestUrlGestam()+"/api/adhesions/cotisation-convention", entityEnrolUserDTO, InfosFactureIndividuelleDto.class);
                    if (infosMutuelle != null) { 
                        log.info("INFOS MUTUELLE------------------------ : {}", "===========>"+infosMutuelle.getRegime());
                        regimes.add(infosMutuelle.getRegime());
                        infosRegimeMutuelle.setCodeAssure(infosMutuelle.getCodeAssure());
                        infosRegimeMutuelle.setIdAssure(infosMutuelle.getIdAssure());
                        infosRegimeMutuelle.setRegime(infosMutuelle.getRegime());
                        infosRegimeMutuelle.setStructureId(infosMutuelle.getStructureAffiliationId());
                        infosRegimeMutuelle.setTypeBeneficiaireId(infosMutuelle.getTypeBeneficiaireId());
                        infosRegimeMutuelle.setTypeBeneficiaire(infosMutuelle.getTypeBeneficiaire());
                        infosRegimeMutuelle.setCodeRegime("MUTUELLE");
                        nbreRegime++;
                        infosMutuelle.setChoixRegime("MUTUELLE");
                        infosMutuelle.setPeriodeCouverture(infosMutuelle.getDateDebutCotisation().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))+" - "+infosMutuelle.getDateFinCotisation().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
                    }
                    log.info("JE TEST E BIG--------- : {}", "===========>", infosMutuelle);
                   /*  final String uri = this.applicationProperties.getRestUrlGestam() + "api/adhesions/solde/"+"{numeroPiece}";
     
                    Map<String, String> params = new HashMap<String, String>();
                    params.put("numeroPiece", ""+enrolUserDTO.get().getNumeroPiece()+"");
                    infosSolde = restTemplate.getForObject(uri, InfosFactureIndividuelleDto.class, params); */
                    
                    HttpEntity<InfosFactureIndividuelleDto> entityInfosFactureIndividuelleDto = new HttpEntity<InfosFactureIndividuelleDto>(headers);
                    ResponseEntity<InfosFactureIndividuelleDto> responseEntityAgentSolde = restTemplate.exchange(
                        this.applicationProperties.getRestUrlGestam() + "/api/adhesions/solde/"+"?piece={piece}&prestataireId={prestataireId}",
                        HttpMethod.GET,
                        entityInfosFactureIndividuelleDto,
                        InfosFactureIndividuelleDto.class,
                        enrolUserDTO.get().getNumeroPiece(),
                        enrolUserDTO.get().getStructureId()
                    );
                    infosSolde = responseEntityAgentSolde.getBody();
                    
                    /* // Recherche du prestataire en fonction de l'id de la structure
                    HttpEntity<InfosFactureIndividuelleDto> entityInfosFactureIndividuelleDto = new HttpEntity<InfosFactureIndividuelleDto>(headers);
                    ResponseEntity<InfosFactureIndividuelleDto> responseEntityPrestataire = restTemplate.exchange(
                            this.applicationProperties.getRestUrlGestam() + "api/adhesions/solde/"
                                    + enrolUserDTO.get().getNumeroPiece(),
                            HttpMethod.GET, entityInfosFactureIndividuelleDto, InfosFactureIndividuelleDto.class);
                    infosSolde = responseEntityPrestataire.getBody(); */
                    if (infosSolde.getIdAssure() != null) { 
                        log.info("INFOS SOLDE------------------------ : {}", "===========>"+infosSolde.getRegime());
                        regimes.add(infosSolde.getRegime());
                        infosRegimeSolde.setCodeAssure(infosSolde.getCodeAssure());
                        infosRegimeSolde.setIdAssure(infosSolde.getIdAssure());
                        infosRegimeSolde.setRegime(infosSolde.getRegime());
                        infosRegimeSolde.setStructureId(infosSolde.getStructureAffiliationId());
                        infosRegimeSolde.setTypeBeneficiaireId(infosSolde.getTypeBeneficiaireId());
                        infosRegimeSolde.setTypeBeneficiaire(infosSolde.getTypeBeneficiaire());
                        infosRegimeSolde.setCodeRegime("SOLDE");
                        nbreRegime++;
                        infosSolde.setChoixRegime("SOLDE");
                        /* if (nbreRegime == 1) {
                            
                        } else {
                            infosSolde.setChoixRegime("");
                        } */
                        infosSolde.setIdEnrollement(enrolUserDTO.get().getId());
                        infosSolde.setModeIdentification(enrolUserDTO.get().getModeIdentification());
                        infosSolde.setNbreRegime(nbreRegime);
                    }

                   

                    /* String url = this.applicationProperties.getRestUrlGestam() + "api/adhesions/solde/";
                    Uri.Builder uriBuilder = Uri.parse(url).buildUpon();
                    uriBuilder.appendQueryParameter("piece", enrolUserDTO.get().getNumeroPiece());

                    url = uriBuilder.build().toString();

                    HttpEntity<InfosFactureIndividuelleDto> response = restTemplate.exchange(url, HttpMethod.GET, entityInfosFactureIndividuelleDto , InfosFactureIndividuelleDto.class);
 */

                    if (nbreRegime == 0) { 
                        
                        //log.info("------------------------INFOS MUTUELLE SANS PERIODE------------------------",infosMutuelle);
                        // Reemplissage des informations
                        infos = new InfosFactureIndividuelleDto();
                        
                        infos.setTypePiece(enrolUserDTO.get().getTypePiece());
                        infos.setPiece(enrolUserDTO.get().getNumeroPiece());
                        infos.setNom(enrolUserDTO.get().getNom());
                        infos.setPrenom(enrolUserDTO.get().getPrenom());
                        infos.setDateNaissance(enrolUserDTO.get().getDateNaissance());
                        infos.setAdresse(enrolUserDTO.get().getAdresse());
                        infos.setNbreRegime(nbreRegime);
                        infos.setClient(new ClientDTO());
                        
                        if (enrolUserDTO.get().getGenre() != null && enrolUserDTO.get().getGenre().startsWith("M")) {
                            
                            infos.setGenre(Genre.MASCULIN.toString());
                        }else if (enrolUserDTO.get().getGenre() != null && enrolUserDTO.get().getGenre().startsWith("F")) {
                            infos.setGenre(Genre.FEMININ.toString());
                        }

                        //Rechercher des informations dans la table client pour les initiatives de gratuité
                        Optional<ClientDTO> clientDTO = clientService.getClientByPieceTypePiece(enrolUserDTO.get().getTypePiece(), enrolUserDTO.get().getNumeroPiece());
                        if (clientDTO.isPresent()) {
                            log.info("------------------------INFOS INITIATIVE GRATUITE------------------------");
                            infos.setClient(clientDTO.get());
                            infos.setChoixRegime("INITIATIVE GRATUITE");
                        } else {
                            infos.setChoixRegime("");
                            infos.setMsgErreur("Assuré Introuvable !");
                            ClientDTO client = new ClientDTO();
                            client.setNom(infos.getNom());
                            client.setPrenom(infos.getPrenom());                        
                            Genre genre= Genre.valueOf(infos.getGenre());
                            client.setGenre(genre);
                            TypePiece typePiece = TypePiece.valueOf(infos.getTypePiece());
                            client.setTypePiece(typePiece);
                            client.setPiece(infos.getPiece());
                            client.setDateNaissance(infos.getDateNaissance());
                            client.setAdresse(infos.getAdresse());
                            infos.setClient(client);
                        }
                        /* else {
                            ClientDTO client = new ClientDTO();
                            client.setNom(infos.getNom());
                            client.setPrenom(infos.getPrenom());                        
                            Genre genre= Genre.valueOf(infos.getGenre());
                            client.setGenre(genre);
                            TypePiece typePiece = TypePiece.valueOf(infos.getTypePiece());
                            client.setTypePiece(typePiece);
                            client.setPiece(infos.getPiece());
                            client.setDateNaissance(infos.getDateNaissance());
                            client.setAdresse(infos.getAdresse());
                            infos.setClient(client);
                        } */
                        
                    } else {
                        if (nbreRegime == 1) {
                            
                            if (infosMutuelle!=null) {
                                infos=infosMutuelle;
                            } else if (infosSolde!=null) {
                                infos=infosSolde;
                            }
                            infos.setNbreRegime(nbreRegime);
                        } else if (nbreRegime == 2) {
                            infos=infosSolde;
                            List<InfosRegimeAdhesionDto> infosRegimeAdhesionDtos = new ArrayList<InfosRegimeAdhesionDto>();
                            infosRegimeAdhesionDtos.add(infosRegimeSolde);
                            infosRegimeAdhesionDtos.add(infosRegimeMutuelle);
                            
                            infos.setInfosRegimes(infosRegimeAdhesionDtos);
                            infos.setNbreRegime(nbreRegime);
                            infos.setRegimes(regimes);
                        }
                    }
                    log.info("INFOS INFOS 3------------------------ : {}", "===========>"+infos);
                    
                }catch(HttpStatusCodeException e) {
                    JsonParser springParser = JsonParserFactory.getJsonParser();
                    Map<String, Object> map = springParser.parseMap(e.getResponseBodyAsString());
                    for (Map.Entry<String, Object> entry : map.entrySet()) {
                        if (entry.getKey().equals("errorKey")) {
                            // throw new BadRequestAlertException("", ENTITY_NAME, entry.getValue().toString());
                            infos.setMsgErreur(entry.getValue().toString());
                            infos.setTypePiece(enrolUserDTO.get().getTypePiece());
                            infos.setPiece(enrolUserDTO.get().getNumeroPiece());
                            infos.setNom(enrolUserDTO.get().getNom());
                            infos.setPrenom(enrolUserDTO.get().getPrenom());
                            infos.setDateNaissance(enrolUserDTO.get().getDateNaissance());
                            infos.setAdresse(enrolUserDTO.get().getAdresse());
                            
                            if (enrolUserDTO.get().getGenre() != null && enrolUserDTO.get().getGenre().startsWith("M")) {
                            
                                infos.setGenre(Genre.MASCULIN.toString());
                            }else if (enrolUserDTO.get().getGenre() != null && enrolUserDTO.get().getGenre().startsWith("F")) {
                                infos.setGenre(Genre.FEMININ.toString());
                            }
                            
                            ClientDTO client = new ClientDTO();
                            client.setNom(infos.getNom());
                            client.setPrenom(infos.getPrenom());                        
                            Genre genre= Genre.valueOf(infos.getGenre());
                            client.setGenre(genre);
                            TypePiece typePiece = TypePiece.valueOf(infos.getTypePiece());
                            client.setTypePiece(typePiece);
                            client.setPiece(infos.getPiece());
                            client.setDateNaissance(infos.getDateNaissance());
                            client.setAdresse(infos.getAdresse());
                            infos.setClient(client);
                            
                        }
                    }
                    /* Optional<ClientDTO> clientDTO = clientService.getClientByPieceTypePiece(enrolUserDTO.get().getTypePiece(), enrolUserDTO.get().getNumeroPiece());
                    if (clientDTO.isPresent()) {
                        infos.setClient(clientDTO.get());
                    } else {
                        ClientDTO client = new ClientDTO();
                        client.setNom(infos.getNom());
                        client.setPrenom(infos.getPrenom());                        
                        Genre genre= Genre.valueOf(infos.getGenre());
                        client.setGenre(genre);
                        TypePiece typePiece = TypePiece.valueOf(infos.getTypePiece());
                        client.setTypePiece(typePiece);
                        client.setPiece(infos.getPiece());
                        client.setDateNaissance(infos.getDateNaissance());
                        client.setAdresse(infos.getAdresse());
                        infos.setClient(client);
                    } */
                }
            } else {
                //throw new BadRequestAlertException("", ENTITY_NAME, "Enrollement déjà validé.");
                infos.setMsgErreur("Enrollement déjà validé.");
            }
            enrolUserDTO.get().setEtat("VALIDE");
            // enrolUserService.save(enrolUserDTO.get());
        }
        
        return infos;
    }
}
