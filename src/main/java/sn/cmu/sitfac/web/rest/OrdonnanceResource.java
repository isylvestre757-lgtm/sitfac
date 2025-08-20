package sn.cmu.sitfac.web.rest;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.net.URI;
import java.net.URISyntaxException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import javax.servlet.http.HttpServletRequest;
import javax.transaction.Transactional;
import javax.validation.Valid;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.configurationprocessor.json.JSONObject;
import org.apache.commons.io.IOUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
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
import org.springframework.web.util.UriComponentsBuilder;

import io.github.jhipster.web.util.ResponseUtil;
import io.jsonwebtoken.io.IOException;
import net.sf.jasperreports.engine.JREmptyDataSource;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import sn.cmu.sitfac.config.ApplicationProperties;
import sn.cmu.sitfac.domain.Ordonnance;
import sn.cmu.sitfac.domain.enumeration.EtatFactureIndiv;
import sn.cmu.sitfac.domain.enumeration.EtatOrdonnance;
import sn.cmu.sitfac.domain.enumeration.NatureFacture;
import sn.cmu.sitfac.domain.enumeration.NatureOrdonnance;
import sn.cmu.sitfac.service.ClientService;
import sn.cmu.sitfac.service.DetailFactureIndivPrestaService;
import sn.cmu.sitfac.service.DetailOrdonnanceMedicService;
import sn.cmu.sitfac.service.DetailOrdonnancePrestaService;
import sn.cmu.sitfac.service.DetailOrdonnanceService;
import sn.cmu.sitfac.service.FactureIndividuelService;
import sn.cmu.sitfac.service.OrdonnanceService;
import sn.cmu.sitfac.service.OrdonnanceTraitementService;
import sn.cmu.sitfac.service.dto.ClientDTO;
import sn.cmu.sitfac.service.dto.CriteresRechercheDto;
import sn.cmu.sitfac.service.dto.DataOjectDto;
import sn.cmu.sitfac.service.dto.DetailFactureIndivPrestaAvecLibelleDto;
import sn.cmu.sitfac.service.dto.DetailFactureIndivPrestaDTO;
import sn.cmu.sitfac.service.dto.DetailOrdonnanceDTO;
import sn.cmu.sitfac.service.dto.DetailOrdonnanceMedicDTO;
import sn.cmu.sitfac.service.dto.DetailOrdonnanceMedicamentDto;
import sn.cmu.sitfac.service.dto.DetailOrdonnanceMedicsListDto;
import sn.cmu.sitfac.service.dto.DetailOrdonnancePrestaDTO;
import sn.cmu.sitfac.service.dto.DetailOrdonnancePrestasListDto;
import sn.cmu.sitfac.service.dto.FactureIndivPdfDTO;
import sn.cmu.sitfac.service.dto.FactureIndividuelDTO;
import sn.cmu.sitfac.service.dto.InfosAdhesionsCotisationDto;
import sn.cmu.sitfac.service.dto.InfosBeneficiairesCotisationDTO;
import sn.cmu.sitfac.service.dto.InfosAdhesionsCotisationsListDto;
import sn.cmu.sitfac.service.dto.InfosBeneficiairesCotisationsListDTO;
import sn.cmu.sitfac.service.dto.InfosFactureIndividuelleFiltreDto;
import sn.cmu.sitfac.service.dto.InfosAssureRechercheOrdonnanceDto;
import sn.cmu.sitfac.service.dto.InfosBeneficiaireRechercheOrdonnanceDTO;
import sn.cmu.sitfac.service.dto.InfosOrdonnanceWithBeneficiaireDTO;
import sn.cmu.sitfac.service.dto.InfosOrdonnanceWithBeneficiaireAndDetailsDTO;
import sn.cmu.sitfac.service.dto.BeneficiaireDTO;
import sn.cmu.sitfac.service.dto.InfosOrdonnanceDto;
import sn.cmu.sitfac.service.dto.InfosOrdonnanceWithAssureAndDetailsDto;
import sn.cmu.sitfac.service.dto.InfosOrdonnanceWithAssureDto;
import sn.cmu.sitfac.service.dto.InfosTraitementOrdonnanceDto;
import sn.cmu.sitfac.service.dto.InfosTraitementOrdonnanceUdamDTO;
import sn.cmu.sitfac.service.dto.MedicamentsIDDto;
import sn.cmu.sitfac.service.dto.MedicamentsListDto;
import sn.cmu.sitfac.service.dto.MutuelleDTO;
import sn.cmu.sitfac.service.dto.OrdonnanceAvecDetailDto;
import sn.cmu.sitfac.service.dto.OrdonnanceDTO;
import sn.cmu.sitfac.service.dto.OrdonnanceTraitementDTO;
import sn.cmu.sitfac.service.dto.PersonnePhysiqueDTO;
import sn.cmu.sitfac.service.dto.PrestataireDTO;
import sn.cmu.sitfac.service.dto.PrestationsIDDto;
import sn.cmu.sitfac.service.dto.PrestationsListDto;
import sn.cmu.sitfac.service.dto.StructureDTO;
import sn.cmu.sitfac.service.dto.UserInfosDTO;
import sn.cmu.sitfac.web.rest.errors.BadRequestAlertException;
import sn.cmu.sitfac.web.rest.util.HeaderUtil;
import sn.cmu.sitfac.web.rest.util.PaginationUtil;
import org.springframework.web.client.RestTemplate;


/**
 * REST controller for managing Ordonnance.
 */
@RestController
@RequestMapping("/api")
public class OrdonnanceResource {

    private final Logger log = LoggerFactory.getLogger(OrdonnanceResource.class);

    private static final String ENTITY_NAME = "sitfacOrdonnance";

    private final OrdonnanceService ordonnanceService;

    private final DetailOrdonnanceMedicService detailOrdonnanceMedicService;

    private final DetailOrdonnancePrestaService detailOrdonnancePrestaService;

    private final OrdonnanceTraitementService ordonnanceTraitementService;

    private final FactureIndividuelService factureIndividuelService;

    private final DetailOrdonnanceService detailOrdonnanceService;

    private final ClientService clientService;

    private final DetailFactureIndivPrestaService detailFactureIndivPrestaService;

    //private static final String REST_URI_GESTAM_INFOS_ASSURE1  = "http://localhost:9091/api/adhesions/recherche-infos-assure/mots-cles";

   // private static final String REST_URI_GESTAM_INFOS_ASSURE2  = "http://localhost:9091/api/adhesions/recherche-infos-assure/personne-physique";

    //private static final String REST_URI_GESTAM_INFOS_ASSURE_ALL  = "http://localhost:9091/api/adhesions/recherche-infos-assure/all";

    public static final String AUTHORIZATION_HEADER = "Authorization";

    private Instant v_today;

    @Autowired
    private HttpServletRequest request;

    @Autowired
    ApplicationProperties applicationProperties;

    RestTemplate restTemplate = new RestTemplate();

    public static final String NATURE_OPERATION_PRESTATION = "PRESTATION";

    public OrdonnanceResource(OrdonnanceService ordonnanceService, DetailOrdonnanceMedicService detailOrdonnanceMedicService, DetailOrdonnancePrestaService detailOrdonnancePrestaService, OrdonnanceTraitementService ordonnanceTraitementService, FactureIndividuelService factureIndividuelService, DetailOrdonnanceService detailOrdonnanceService, ClientService clientService, DetailFactureIndivPrestaService detailFactureIndivPrestaService) {
        this.ordonnanceService = ordonnanceService;
        this.detailOrdonnanceMedicService = detailOrdonnanceMedicService;
        this.detailOrdonnancePrestaService = detailOrdonnancePrestaService;
        this.ordonnanceTraitementService = ordonnanceTraitementService;
        this.factureIndividuelService = factureIndividuelService;
        this.detailOrdonnanceService = detailOrdonnanceService;
        this.clientService = clientService;
        this.v_today = Instant.now();
        this.detailFactureIndivPrestaService = detailFactureIndivPrestaService;
    }

    /**
     * POST  /ordonnances : Create a new ordonnance.
     *
     * @param ordonnanceDTO the ordonnanceDTO to create
     * @return the ResponseEntity with status 201 (Created) and with body the new ordonnanceDTO, or with status 400 (Bad Request) if the ordonnance has already an ID
     * @throws URISyntaxException if the Location URI syntax is incorrect
     */
    @PostMapping("/ordonnances")
    public ResponseEntity<OrdonnanceDTO> createOrdonnance(@RequestBody OrdonnanceDTO ordonnanceDTO) throws URISyntaxException {
        log.debug("REST request to save Ordonnance : {}", ordonnanceDTO);
        if (ordonnanceDTO.getId() != null) {
            throw new BadRequestAlertException("A new ordonnance cannot already have an ID", ENTITY_NAME, "idexists");
        }
        OrdonnanceDTO result = ordonnanceService.save(ordonnanceDTO);
        return ResponseEntity.created(new URI("/api/ordonnances/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(ENTITY_NAME, result.getId().toString()))
            .body(result);
    }

    /**
     * PUT  /ordonnances : Updates an existing ordonnance.
     *
     * @param ordonnanceDTO the ordonnanceDTO to update
     * @return the ResponseEntity with status 200 (OK) and with body the updated ordonnanceDTO,
     * or with status 400 (Bad Request) if the ordonnanceDTO is not valid,
     * or with status 500 (Internal Server Error) if the ordonnanceDTO couldn't be updated
     * @throws URISyntaxException if the Location URI syntax is incorrect
     */
    @PutMapping("/ordonnances")
    public ResponseEntity<OrdonnanceDTO> updateOrdonnance(@RequestBody OrdonnanceDTO ordonnanceDTO) throws URISyntaxException {
        log.debug("REST request to update Ordonnance : {}", ordonnanceDTO);
        if (ordonnanceDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        OrdonnanceDTO result = ordonnanceService.save(ordonnanceDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(ENTITY_NAME, ordonnanceDTO.getId().toString()))
            .body(result);
    }

    /**
     * GET  /ordonnances : get all the ordonnances.
     *
     * @param pageable the pagination information
     * @return the ResponseEntity with status 200 (OK) and the list of ordonnances in body
     */
    @GetMapping("/ordonnances")
    public ResponseEntity<List<OrdonnanceDTO>> getAllOrdonnances(Pageable pageable) {
        log.debug("REST request to get a page of Ordonnances");
        Page<OrdonnanceDTO> page = ordonnanceService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(page, "/api/ordonnances");
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * GET  /ordonnances/:id : get the "id" ordonnance.
     *
     * @param id the id of the ordonnanceDTO to retrieve
     * @return the ResponseEntity with status 200 (OK) and with body the ordonnanceDTO, or with status 404 (Not Found)
     */
    @GetMapping("/ordonnances/{id}")
    public ResponseEntity<OrdonnanceDTO> getOrdonnance(@PathVariable Long id) {
        log.debug("REST request to get Ordonnance : {}", id);
        Optional<OrdonnanceDTO> ordonnanceDTO = ordonnanceService.findOne(id);
        return ResponseUtil.wrapOrNotFound(ordonnanceDTO);
    }

    /**
     * DELETE  /ordonnances/:id : delete the "id" ordonnance.
     *
     * @param id the id of the ordonnanceDTO to delete
     * @return the ResponseEntity with status 200 (OK)
     */
    @DeleteMapping("/ordonnances/{id}")
    public ResponseEntity<Void> deleteOrdonnance(@PathVariable Long id) {
        log.debug("REST request to delete Ordonnance : {}", id);
        ordonnanceService.delete(id);
        return ResponseEntity.ok().headers(HeaderUtil.createEntityDeletionAlert(ENTITY_NAME, id.toString())).build();
    }

     /**
     * GET  /ordonnances/find : get ordonnance by numero.
     *
     * @param numeroOrdonnance,prestataireId
     * @return the ResponseEntity with status 200 (OK) and ordonnance in body
     */

    @GetMapping("/ordonnances/find")
    public InfosTraitementOrdonnanceDto getOrdonnanceByNumero(@RequestParam(value = "numeroOrdonnance") String numeroOrdonnance, @RequestParam(value = "prestataireId") Long prestataireId) {
        log.debug("REST request to get an Ordonnance By Numero{}",numeroOrdonnance);
        Optional<OrdonnanceDTO> ordonnanceDTO = ordonnanceService.findByNumero(numeroOrdonnance);
        log.debug("REST ordonnanceDTO {}",ordonnanceDTO);
        InfosTraitementOrdonnanceDto infos = new InfosTraitementOrdonnanceDto();

        if (ordonnanceDTO.isPresent())
        {
            if(ordonnanceDTO.get().getEtat() == EtatOrdonnance.TRAITE) {
                throw new BadRequestAlertException("ORDONNANCE_TRAITEE", ENTITY_NAME, "Cette ordonnance est déjà traitée.");
            }
                try {
                    RestTemplate restTemplate = new RestTemplate();
                    HttpHeaders headers = new HttpHeaders();
                    String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
                    headers.setContentType(MediaType.APPLICATION_JSON);
                    headers.add(AUTHORIZATION_HEADER, bearerToken);
                    HttpEntity<BeneficiaireDTO> requestEntityBeneficiaireDTO = new HttpEntity<>(headers);
                    BeneficiaireDTO beneficiaireDTO = new BeneficiaireDTO();
                    //Ordonnance
                    infos.setNumeroOrdonnance(ordonnanceDTO.get().getNumero());
                    infos.setEtatOrdonnance(ordonnanceDTO.get().getEtat());
                    infos.setDateDelivrance(ordonnanceDTO.get().getDateDelivrance());
                    infos.setNatureOrdonnance(ordonnanceDTO.get().getNatureOrdonnance());
                
                    try {
                        //Prestataire
                        HttpEntity<StructureDTO> entityStructureDTO = new HttpEntity<StructureDTO>(headers);
                        StructureDTO  prestataire = new StructureDTO();
                        ResponseEntity<StructureDTO> responseEntityPrestataire= restTemplate.exchange(this.applicationProperties.getRestUrlAdmin()+"/api/structures/"+ordonnanceDTO.get().getPrestataireId(),HttpMethod.GET, entityStructureDTO,StructureDTO.class);
                        prestataire = responseEntityPrestataire.getBody();
                        infos.setPrestataire(prestataire);
                      
                        try {
                            //Personne
                           // HttpEntity<PersonnePhysiqueDTO> entityPersonnePhysiqueDTO = new HttpEntity<PersonnePhysiqueDTO>(headers);
                           // PersonnePhysiqueDTO  personne = new PersonnePhysiqueDTO();

                            //ResponseEntity<PersonnePhysiqueDTO> responseEntityPersonne= restTemplate.exchange(this.applicationProperties.getRestUrlGestUdam()+"/api/beneficiaire/"
                           // +ordonnanceDTO.get().getPersonnePhysiqueId(),HttpMethod.GET, entityPersonnePhysiqueDTO,PersonnePhysiqueDTO.class);

                            ResponseEntity<BeneficiaireDTO> responseEntityBeneficiaireDTO = restTemplate.exchange(
                                applicationProperties.getRestUrlGestUdam() + "/api/beneficiaires/"
                                        + ordonnanceDTO.get().getPersonnePhysiqueId(),
                                HttpMethod.GET, requestEntityBeneficiaireDTO, BeneficiaireDTO.class);
                        beneficiaireDTO = responseEntityBeneficiaireDTO.getBody();
                        log.debug("beneficiaireDTO = {}", beneficiaireDTO);

                        beneficiaireDTO = responseEntityBeneficiaireDTO.getBody();
                            infos.setPrenom(beneficiaireDTO.getPrenom());
                            infos.setNom(beneficiaireDTO.getNom());
                            infos.setDateNaissance(beneficiaireDTO.getDateNaissance());
                            infos.setLieuNaissance(beneficiaireDTO.getLieuNaissance());
                            infos.setAdresse(beneficiaireDTO.getAdresse());
                            infos.setTelephone(beneficiaireDTO.getTelephone());
                            infos.setTypeBenefDTO(beneficiaireDTO.getTypeBeneficiaire());
                            infos.setCodeAssure(beneficiaireDTO.getCode());
                            infos.setEmail(beneficiaireDTO.getEmail());
                            infos.setSexe(beneficiaireDTO.getSexe());
                            infos.setTypePiece(beneficiaireDTO.getTypePiece());
                            infos.setPiece(beneficiaireDTO.getNumeroPiece());
                            log.debug("infos111 = {}", infos);

                           /* List<InfosAdhesionsCotisationDto> adhesions = new ArrayList<InfosAdhesionsCotisationDto>();
                            // Adhesions Mutuelle
                            CriteresRechercheDto data = new CriteresRechercheDto();
                            data.setStructureId(prestataireId);//Prestataire connecté

                            data.setPersonnePhysiqueId(beneficiaireDTO.getId());
                            HttpEntity<CriteresRechercheDto> entityEnrolUserDTO = new HttpEntity<CriteresRechercheDto>(data, headers);
                            InfosAdhesionsCotisationsListDto infosAdhesions = restTemplate.postForObject(this.applicationProperties.getRestUrlGestUdam()+"/api/adhesions/recherche/with-cotisation", entityEnrolUserDTO, InfosAdhesionsCotisationsListDto.class);
                            //infos.setAdhesions(infosAdhesions.getInfosAdhesionsCotisation());
                            adhesions = infosAdhesions.getInfosAdhesionsCotisation();
                            log.debug("INFOadhesions = {}", adhesions);
*/
                            // Adhesions Solde
                           /* HttpEntity<InfosAdhesionsCotisationsListDto> entityInfosFactureIndividuelleDto = new HttpEntity<InfosAdhesionsCotisationsListDto>(headers);
                            ResponseEntity<InfosAdhesionsCotisationsListDto> responseEntityAgentSolde = restTemplate.exchange(
                                this.applicationProperties.getRestUrlGestam() + "/api/adhesions/agent-solde/personne-physiqueId/"+"?personnePhysiqueId={personnePhysiqueId}&prestataireId={prestataireId}",
                                HttpMethod.GET,
                                entityInfosFactureIndividuelleDto,
                                InfosAdhesionsCotisationsListDto.class,
                                beneficiaireDTO.getId(),
                                prestataireId
                            );
                            InfosAdhesionsCotisationsListDto infosAdhesionsSolde = responseEntityAgentSolde.getBody();
                            if (infosAdhesionsSolde != null) {
                                for (int i=0;i<infosAdhesionsSolde.getInfosAdhesionsCotisation().size();i++) {
                                    adhesions.add(infosAdhesionsSolde.getInfosAdhesionsCotisation().get(i));
                                }
                            }*/

                            infos.setAdhesionId(beneficiaireDTO.getAdhesionId());

                            // Adhesions Initiative Gratuité
                            if (infos.getAdhesionId()==null) {
                                Optional<ClientDTO> clientDTO = clientService.getClientByPersonnePhysique(beneficiaireDTO.getId());
                                if (clientDTO.isPresent()) {
                                    HttpEntity<InfosAdhesionsCotisationsListDto> entityInitiativeGratuite = new HttpEntity<InfosAdhesionsCotisationsListDto>(headers);
                                    ResponseEntity<InfosAdhesionsCotisationsListDto> responseEntityAgentInitiativeGratuite = restTemplate.exchange(
                                        this.applicationProperties.getRestUrlGestUdam() + "/api/adhesions/initiative-gratuite/ordonnance/"+"?typeBeneficiaireId={typeBeneficiaireId}&prestataireId={prestataireId}",
                                        HttpMethod.GET,
                                        entityInitiativeGratuite,
                                        InfosAdhesionsCotisationsListDto.class,
                                        clientDTO.get().getTypeBeneficiaireId(),
                                        prestataireId
                                    );
                                   /* InfosAdhesionsCotisationsListDto infosInitiativeGratuite = responseEntityAgentInitiativeGratuite.getBody();
                                    log.info("------------------------INFOS INITIATIVE GRATUITE------------------------ {}",">"+infosInitiativeGratuite.getInfosAdhesionsCotisation().size());
                                    if (infosInitiativeGratuite != null) {
                                        for (int i=0;i<infosInitiativeGratuite.getInfosAdhesionsCotisation().size();i++) {
                                            infosInitiativeGratuite.getInfosAdhesionsCotisation().get(i).setIdAssure(clientDTO.get().getPersonnePhysiqueId());
                                            adhesions.add(infosInitiativeGratuite.getInfosAdhesionsCotisation().get(i));
                                        }
                                    }*/

                                }
                            }


                            //DetailsOrdonnance
                            if (infos.getNatureOrdonnance().name() == NATURE_OPERATION_PRESTATION)
                            {
                                //PRESTATION
                                HttpEntity<String> entityString = new HttpEntity<String>(numeroOrdonnance, headers);
                                DetailOrdonnancePrestasListDto infosDetailOrdonnancePrestas = restTemplate.postForObject(this.applicationProperties.getRestUrlSitfac()+"/api/detail-ordonnance-prestas/find", entityString, DetailOrdonnancePrestasListDto.class);
                                infos.setDops(infosDetailOrdonnancePrestas.getDetailOrdonnancePrestas());
                            }
                            else
                            {
                                //MEDICAMENT
                                /* HttpEntity<String> entityString = new HttpEntity<String>(numeroOrdonnance, headers);
                                List<DetailOrdonnanceMedicamentDto> infosDetailOrdonnanceMedics = (List<DetailOrdonnanceMedicamentDto>) restTemplate.postForObject(this.applicationProperties.getRestUrlSitfac()+"/api/detail-ordonnance-medics/find" , entityString, List.class);
                                infos.setDoms(infosDetailOrdonnanceMedics); */

                                HttpEntity<String> entityString = new HttpEntity<String>(numeroOrdonnance, headers);
                                DetailOrdonnanceMedicsListDto infosDetailOrdonnanceMedics = restTemplate.postForObject(this.applicationProperties.getRestUrlSitfac()+"/api/detail-ordonnance-medics/find/infos", entityString, DetailOrdonnanceMedicsListDto.class);
                                infos.setDoms(infosDetailOrdonnanceMedics.getDetailOrdonnanceMedicaments());
                            }

                        }catch(Exception e) {
                            infos =  new InfosTraitementOrdonnanceDto(); //Personne
                            throw new BadRequestAlertException(e.getMessage(), ENTITY_NAME, "Echec de la récupération des données de l'ordonnance dans GESTAM. ");
                        }

                    }catch(Exception e) {
                        infos =  new InfosTraitementOrdonnanceDto(); //Prestataire
                        throw new BadRequestAlertException( e.getMessage(), ENTITY_NAME,"Echec de la récupération des données de l'ordonnance dans ADMIN. ");
                    }

                }catch(Exception e) {
                    infos =  new InfosTraitementOrdonnanceDto(); // Ordonnance
                    throw new BadRequestAlertException( e.getMessage(), ENTITY_NAME,"Echec de la récupération des données de l'ordonnance. " );
                }

        }
        else
        {
            throw new BadRequestAlertException("ORDONNANCE_NOT_FOUND", ENTITY_NAME, "Aucune ordonnance n'a été trouvée avec ce numéro.");
        }
        log.debug("REST request to get a InfosOrdonnanceDto ", infos);
        return infos;

    }


    /**
     * PUT  /ordonnances/traite : Updates an existing ordonnance.
     *
     * @param ordonnanceDTO the ordonnanceDTO to update
     * @return the ResponseEntity with status 200 (OK) and with body the updated ordonnanceDTO,
     * or with status 400 (Bad Request) if the ordonnanceDTO is not valid,
     * or with status 500 (Internal Server Error) if the ordonnanceDTO couldn't be updated
     * @throws URISyntaxException if the Location URI syntax is incorrect
     */
    @Transactional
    @PutMapping("/ordonnances/traite")
    public ResponseEntity<OrdonnanceDTO> traiterOrdonnance(@RequestBody InfosOrdonnanceDto infosOrdonnanceDTO)
            throws URISyntaxException {
        log.debug("REST request to update Ordonnance : {}", infosOrdonnanceDTO);
        this.v_today = Instant.now();
        if (infosOrdonnanceDTO.getNumeroOrdonnance() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        int nbreVente = 0;
        Optional<OrdonnanceDTO> ordonnanceDTO = ordonnanceService.findByNumero(infosOrdonnanceDTO.getNumeroOrdonnance());
        ResponseEntity<OrdonnanceDTO> responseEntityOrdonnance = null;
        if (ordonnanceDTO.isPresent())
        {
            if(ordonnanceDTO.get().getEtat() == EtatOrdonnance.TRAITE) {
                throw new BadRequestAlertException("ORDONNANCE_TRAITEE", ENTITY_NAME, "Cette ordonnance est déjà traitée.");
            }
            Boolean est_traite = true;
            List<DetailFactureIndivPrestaAvecLibelleDto> dfiplsDto = new ArrayList<DetailFactureIndivPrestaAvecLibelleDto>();
            DetailFactureIndivPrestaAvecLibelleDto dfiplDto = new DetailFactureIndivPrestaAvecLibelleDto();
            OrdonnanceTraitementDTO ordonnanceTraitementDTO  = new OrdonnanceTraitementDTO();
            log.debug("AssureurId===========> : {},{}",infosOrdonnanceDTO.getNatureOrdonnance(),NatureOrdonnance.MEDICAMENT );
           
            if (infosOrdonnanceDTO.getNatureOrdonnance()==NatureOrdonnance.MEDICAMENT) //MEDICAMENT
            {
                Optional<DetailOrdonnanceMedicDTO> detailOrdonnanceMedicDTO;
                Integer quantiteFournie = 0;
                Integer quantiteFournieNew = 0;
                for (DetailOrdonnanceMedicamentDto ord : infosOrdonnanceDTO.getDoms())
                {
                    quantiteFournie = 0;
                    quantiteFournieNew = 0;
                    detailOrdonnanceMedicDTO = detailOrdonnanceMedicService.findOne(ord.getId());
                    if (detailOrdonnanceMedicDTO.isPresent()) {
                        if (ord.getQuantiteFournie() != null && ord.getQuantiteFournie() >= 0) {
                            nbreVente++;
                            if (detailOrdonnanceMedicDTO.get().getQuantiteFournie() != null) {
                                quantiteFournie = detailOrdonnanceMedicDTO.get().getQuantiteFournie();
                            }
                            if (ord.getQuantiteFournie() != null) {
                                quantiteFournieNew = ord.getQuantiteFournie();
                            }
                            detailOrdonnanceMedicDTO.get().setQuantiteFournie(quantiteFournie+quantiteFournieNew);
                            if (detailOrdonnanceMedicDTO.get().getQuantitePrescrite() != detailOrdonnanceMedicDTO.get().getQuantiteFournie())
                            {
                                est_traite = false;
                            }
                            detailOrdonnanceMedicService.save(detailOrdonnanceMedicDTO.get());
                            dfiplDto = new DetailFactureIndivPrestaAvecLibelleDto();
                            dfiplDto.setMontant(ord.getMontant()*ord.getQuantiteFournie());
                            dfiplDto.setMesure("Unité");
                            dfiplDto.setPartAssureur(ord.getTiersPayant()*ord.getQuantiteFournie());
                            dfiplDto.setPartClient(ord.getTicketModerateur()*ord.getQuantiteFournie());
                            dfiplDto.setPrestation(ord.getMedicament().getNomCommercial());
                            dfiplDto.setQteNbreJour(ord.getQuantiteFournie());
                            dfiplDto.setTauxCouverture(ord.getTauxCouverture().floatValue());
                            dfiplsDto.add(dfiplDto);

                            ordonnanceTraitementDTO = new OrdonnanceTraitementDTO();
                            ordonnanceTraitementDTO.setOrdonnance(ordonnanceDTO.get());
                            ordonnanceTraitementDTO.setPrestataireId(infosOrdonnanceDTO.getUserInfos().getIdStructure());
                            ordonnanceTraitementDTO.setAssureurId(infosOrdonnanceDTO.getFactureIndividuel().getAssureurId());
                            /* ordonnanceTraitementDTO.setPrix(infosOrdonnanceDTO.getMontantTotal());
                            ordonnanceTraitementDTO.setTicketModerateur(ord.getTicketModerateur());
                            ordonnanceTraitementDTO.setTiersPayant(ord.getTiersPayant()); */
                            ordonnanceTraitementDTO.setTaux(ord.getTauxCouverture());
                            ordonnanceTraitementDTO.setPrix(ord.getMontant()*ord.getQuantiteFournie());
                            ordonnanceTraitementDTO.setTiersPayant((ord.getMontant()*ord.getTauxCouverture()*ord.getQuantiteFournie())/100);
                            ordonnanceTraitementDTO.setTicketModerateur(ordonnanceTraitementDTO.getPrix()-ordonnanceTraitementDTO.getTiersPayant());
                            ordonnanceTraitementDTO.setDateTraitement(this.v_today);
                            ordonnanceTraitementDTO.setPrestationMedicamentId(ord.getMedicamentId());
                            ordonnanceTraitementDTO.setQuantiteFournie(Double.parseDouble(ord.getQuantiteFournie().toString()));
                            ordonnanceTraitementDTO.setUserInsertId(infosOrdonnanceDTO.getUserInfos().getId());
                           // log.debug("Requ ordonnanceTraitementDTO : {}", ordonnanceTraitementDTO);
                            ordonnanceTraitementService.save(ordonnanceTraitementDTO);

                        } else {
                            if (detailOrdonnanceMedicDTO.get().getQuantitePrescrite() != detailOrdonnanceMedicDTO.get().getQuantiteFournie())
                            {
                                est_traite = false;
                            }
                        }

                    } else {
                        throw new BadRequestAlertException("ORDONNANCE_INCOHERENCE", ENTITY_NAME, "Incohérence dans la saisie des données.");
                    }
                }
            }
            else // PRESTATION
            {
                Optional<DetailOrdonnancePrestaDTO> detailOrdonnancePrestaDTO;
                Integer quantiteFournie = 0;
                Integer quantiteFournieNew = 0;
                for (DetailOrdonnancePrestaDTO ord : infosOrdonnanceDTO.getDops())
                {
                    quantiteFournie = 0;
                    quantiteFournieNew = 0;
                    detailOrdonnancePrestaDTO = detailOrdonnancePrestaService.findOne(ord.getId());
                    if (detailOrdonnancePrestaDTO.isPresent()) {
                        if (ord.getQuantiteFournie() != null && ord.getQuantiteFournie() > 0) {
                            nbreVente++;
                            if (detailOrdonnancePrestaDTO.get().getQuantiteFournie() != null) {
                                quantiteFournie = detailOrdonnancePrestaDTO.get().getQuantiteFournie();
                            }
                            if (ord.getQuantiteFournie() != null) {
                                quantiteFournieNew = ord.getQuantiteFournie();
                            }
                            detailOrdonnancePrestaDTO.get().setQuantiteFournie(quantiteFournie+quantiteFournieNew);
                            if (detailOrdonnancePrestaDTO.get().getQuantitePrescrite() != detailOrdonnancePrestaDTO.get().getQuantiteFournie())
                            {
                                est_traite = false;
                            }
                            detailOrdonnancePrestaService.save(detailOrdonnancePrestaDTO.get());

                            dfiplDto = new DetailFactureIndivPrestaAvecLibelleDto();
                            dfiplDto.setMontant(ord.getMontant());
                            dfiplDto.setMesure("Unité");
                            // dfiplDto.setPartAssureur();
                            // dfiplDto.setPartClient();
                            dfiplDto.setPrestation(ord.getPrestation().getLibelle());
                            dfiplDto.setQteNbreJour(ord.getQuantiteFournie());
                            //dfiplDto.setTauxCouverture(ord.);
                            dfiplsDto.add(dfiplDto);

                            ordonnanceTraitementDTO = new OrdonnanceTraitementDTO();
                            ordonnanceTraitementDTO.setOrdonnance(ordonnanceDTO.get());
                            ordonnanceTraitementDTO.setPrestataireId(infosOrdonnanceDTO.getUserInfos().getIdStructure());
                            ordonnanceTraitementDTO.setAssureurId(infosOrdonnanceDTO.getFactureIndividuel().getAssureurId());
                            ordonnanceTraitementDTO.setTaux(ord.getTauxCouverture());
                            ordonnanceTraitementDTO.setPrix(ord.getMontant()*ord.getQuantiteFournie());
                            ordonnanceTraitementDTO.setTiersPayant((ord.getMontant()*ord.getTauxCouverture()*ord.getQuantiteFournie())/100);
                            ordonnanceTraitementDTO.setTicketModerateur(ordonnanceTraitementDTO.getPrix()-ordonnanceTraitementDTO.getTiersPayant());

                            ordonnanceTraitementDTO.setDateTraitement(this.v_today);
                            ordonnanceTraitementDTO.setPrestationMedicamentId(ord.getPrestationId());
                            ordonnanceTraitementDTO.setQuantiteFournie(Double.parseDouble(ord.getQuantiteFournie().toString()));
                            ordonnanceTraitementDTO.setUserInsertId(infosOrdonnanceDTO.getUserInfos().getId());
                            ordonnanceTraitementService.save(ordonnanceTraitementDTO);
                        }  else {
                            if (detailOrdonnancePrestaDTO.get().getQuantitePrescrite() != detailOrdonnancePrestaDTO.get().getQuantiteFournie())
                            {
                                est_traite = false;
                            }
                        }

                    } else {
                        throw new BadRequestAlertException("ORDONNANCE_INCOHERENCE", ENTITY_NAME, "Incohérence dans la saisie des données.");
                    }

                }
            }

            if (nbreVente == 0) {
                if (infosOrdonnanceDTO.getNatureOrdonnance()==NatureOrdonnance.MEDICAMENT) {
                    throw new BadRequestAlertException("MEDICAMENT_QUANTITE_FOURNIE", ENTITY_NAME, "Vous devez au moins fournir une quantité pour un médicament.");
                } else {
                    throw new BadRequestAlertException("PRESTATION_QUANTITE_FOURNIE", ENTITY_NAME, "Vous devez au moins fournir une quantité pour une prestation.");
                }

            }

            if (est_traite)
            {
                ordonnanceDTO.get().setEtat(EtatOrdonnance.TRAITE);
            }
            else
            {
                ordonnanceDTO.get().setEtat(EtatOrdonnance.ENCOURS);
            }

            ordonnanceDTO.get().setUserUpdateId(infosOrdonnanceDTO.getUserInfos().getId());
            ordonnanceDTO.get().setDateLastUpdate(this.v_today);
            OrdonnanceDTO result = ordonnanceService.save(ordonnanceDTO.get());



            SimpleDateFormat formater = null;
            Date aujourdhui = new Date();
            formater = new SimpleDateFormat("yyyy'-'MM'SD'dd'F'hhmmss");

            Instant currentDate = Instant.now();
            DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("dd-MM-yy").withZone(ZoneId.systemDefault());
            FactureIndividuelDTO factureIndividuelDTO = new FactureIndividuelDTO();

            RestTemplate restTemplate = new RestTemplate();
            HttpHeaders headers = new HttpHeaders();
            String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.add(AUTHORIZATION_HEADER, bearerToken);

            // Recherche du prestataire en fonction de l'id de la structure
            HttpEntity<StructureDTO> entityStructureDTO = new HttpEntity<StructureDTO>(headers);
            PrestataireDTO prestataire = new PrestataireDTO();
            ResponseEntity<PrestataireDTO> responseEntityPrestataire = restTemplate.exchange(
                    this.applicationProperties.getRestUrlAdmin() + "/api/prestataires/structure/"
                            + infosOrdonnanceDTO.getFactureIndividuel().getPrestataireId(),
                    HttpMethod.GET, entityStructureDTO, PrestataireDTO.class);
            prestataire = responseEntityPrestataire.getBody();
            if (prestataire == null) {
                throw new BadRequestAlertException("PRESTATAIRE_INTROUVABLE", ENTITY_NAME, "Prestataire introuvable!");
            }
            infosOrdonnanceDTO.getFactureIndividuel().setPrestataireId(prestataire.getId());

            // Recherche de l'assureur en fonction de l'id de la structure
            MutuelleDTO mutuelle = new MutuelleDTO();
            log.debug("AssureurId===========> : {}", "========>"+infosOrdonnanceDTO.getFactureIndividuel().getAssureurId());
            ResponseEntity<MutuelleDTO> responseEntityMutuelle = restTemplate.exchange(
                    this.applicationProperties.getRestUrlAdmin() + "/api/mutuelles/structure/"
                            + infosOrdonnanceDTO.getFactureIndividuel().getAssureurId(),
                    HttpMethod.GET, entityStructureDTO, MutuelleDTO.class);
            mutuelle = responseEntityMutuelle.getBody();
            if (mutuelle == null) {
                throw new BadRequestAlertException("ASSUREUR_INTROUVABLE", ENTITY_NAME, "Assureur introuvable!");
            }
            infosOrdonnanceDTO.getFactureIndividuel().setAssureurId(mutuelle.getId());

            infosOrdonnanceDTO.getFactureIndividuel().setNumero(formater.format(aujourdhui));
            infosOrdonnanceDTO.getFactureIndividuel().setInsertDate(currentDate);
            infosOrdonnanceDTO.getFactureIndividuel().setEtat(EtatFactureIndiv.GENERE);
            if (infosOrdonnanceDTO.getNatureOrdonnance()==NatureOrdonnance.MEDICAMENT) {
                infosOrdonnanceDTO.getFactureIndividuel().setNatureFacture(NatureFacture.MEDICAMENT);
            } else {
                infosOrdonnanceDTO.getFactureIndividuel().setNatureFacture(NatureFacture.PRESTATION);
            }
            infosOrdonnanceDTO.getFactureIndividuel().setInsertUserId(infosOrdonnanceDTO.getUserInfos().getId());
            // Mise à jour de la facture pour la génération du reçu
            try {
                String dateNaissance = "";
                if (infosOrdonnanceDTO.getDateNaissance() != null && !infosOrdonnanceDTO.getDateNaissance().equals("")) {
                    dateNaissance = infosOrdonnanceDTO.getDateNaissance()
                    .format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));
                }
                String periodeCotisation = "";
                if (infosOrdonnanceDTO.getAdhesion().getDateDebutCotisation() != null && !infosOrdonnanceDTO.getAdhesion().getDateDebutCotisation().equals("")) {
                    periodeCotisation = infosOrdonnanceDTO.getAdhesion().getDateDebutCotisation().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))+" - "+ infosOrdonnanceDTO.getAdhesion().getDateFinCotisation().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
                }
                if(infosOrdonnanceDTO.getFactureIndividuel().getServiceTraitant() == null) {
                    infosOrdonnanceDTO.getFactureIndividuel().setServiceTraitant("");
                }
                FactureIndivPdfDTO fipDTO = new FactureIndivPdfDTO(
                formater.format(aujourdhui),
                DATE_TIME_FORMATTER.format(currentDate),
                "" + infosOrdonnanceDTO.getFactureIndividuel().getServiceTraitant(),
                "",
                // infos Etat CIvil Assure
                "" + infosOrdonnanceDTO.getFactureIndividuel().getTypePiece(),
                "" + infosOrdonnanceDTO.getFactureIndividuel().getNimeroPiece(),
                "" + infosOrdonnanceDTO.getNom(),
                "" + infosOrdonnanceDTO.getPrenom(),
                "" + dateNaissance,
                "" + infosOrdonnanceDTO.getLieuNaissance(),
                "" + infosOrdonnanceDTO.getGenre(),
                "" + infosOrdonnanceDTO.getAdresse(),
                "" + infosOrdonnanceDTO.getTelephone(),
                // infos Assure
                "" + infosOrdonnanceDTO.getImmatriculation(),
                "" + infosOrdonnanceDTO.getCodeAssure(),
                "" + infosOrdonnanceDTO.getImmatriculation(),
                "" + infosOrdonnanceDTO.getAdhesion().getRegime(),
                "" + infosOrdonnanceDTO.getAdhesion().getStructureAffiliation(),
                "" + infosOrdonnanceDTO.getAdhesion().getTypeBeneficiaire(),
                "" + periodeCotisation,
                // infos Accompagnant
                "" + infosOrdonnanceDTO.getFactureIndividuel().getAccompagnantNom(),
                "" + infosOrdonnanceDTO.getFactureIndividuel().getAccompagnantPrenom(),
                "" + infosOrdonnanceDTO.getFactureIndividuel().getAccompagnantTel(),
                // Infos Point de prestatation
                "" + infosOrdonnanceDTO.getUserInfos().getCodeStructure(),
                "" + infosOrdonnanceDTO.getUserInfos().getLibelleStructure(),
                // infos prestation
                dfiplsDto,
                // Infos Montant
                infosOrdonnanceDTO.getFactureIndividuel().getMontant(),
                infosOrdonnanceDTO.getFactureIndividuel().getTiersPayant(),
                infosOrdonnanceDTO.getFactureIndividuel().getTicketModerateur(),
                infosOrdonnanceDTO.getUserInfos().getFirstName() + " " + infosOrdonnanceDTO.getUserInfos().getLastName());
                ObjectMapper mapper = new ObjectMapper();
                // mapper.disable(JsonParser.Feature.ALLOW_UNQUOTED_FIELD_NAMES);
                DataOjectDto doDTO = new DataOjectDto(fipDTO, "");
                infosOrdonnanceDTO.getFactureIndividuel().setDataObject(mapper.writerWithDefaultPrettyPrinter().writeValueAsString(doDTO));
            } catch (Exception e) {
                throw new BadRequestAlertException("ERREUR_PDF", ENTITY_NAME, "Erreur enregistrement les informations du pdf de la facture.");
            }
            factureIndividuelDTO = factureIndividuelService.save(infosOrdonnanceDTO.getFactureIndividuel());

            if (infosOrdonnanceDTO.getNatureOrdonnance()==NatureOrdonnance.PRESTATION) //PRESTATION
            {
                DetailFactureIndivPrestaDTO detailFactureIndivPrestaDTO = new DetailFactureIndivPrestaDTO();
                for (DetailOrdonnancePrestaDTO ord : infosOrdonnanceDTO.getDops())
                {
                    detailFactureIndivPrestaDTO = new DetailFactureIndivPrestaDTO();
                    detailFactureIndivPrestaDTO.setMesure("UNITE");
                    detailFactureIndivPrestaDTO.setFactureIndividuel(factureIndividuelDTO);
                    detailFactureIndivPrestaDTO.setTauxCouverture(Math.round(ord.getTauxCouverture()));
                    detailFactureIndivPrestaDTO.setMontant(ord.getMontant());
                    detailFactureIndivPrestaDTO.setPrestationId(ord.getPrestationId());
                    detailFactureIndivPrestaDTO.setQuantite(ord.getQuantiteFournie());
                    detailFactureIndivPrestaService.save(detailFactureIndivPrestaDTO);
                }


            }

            DetailOrdonnanceDTO detailOrdonnanceDTO = new DetailOrdonnanceDTO();
            detailOrdonnanceDTO.setFactureIndividuel(factureIndividuelDTO);
            detailOrdonnanceDTO.setOrdonnance(result);
            detailOrdonnanceService.save(detailOrdonnanceDTO);

            responseEntityOrdonnance = ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(ENTITY_NAME, ordonnanceDTO.get().getId().toString()))
            .body(result);
        }


        return responseEntityOrdonnance;
    }


    /**
     * POST /ordonnances/details : Create a new Ordonnance.
     *
     * @param ordonnanceAvecDetailDto the OrdonnanceDTO to create
     * @return the ResponseEntity with status 201 (Created) and with body the new
     *         OrdonnanceDTO, or with status 400 (Bad Request) if the
     *         Ordonnance has already an ID
     * @throws URISyntaxException if the Location URI syntax is incorrect
     */
    @Transactional
    @PostMapping("/ordonnances/details")
    public ResponseEntity<OrdonnanceDTO> createOrdonnance(
            @Valid @RequestBody OrdonnanceAvecDetailDto ordonnanceAvecDetailDto) throws URISyntaxException {
        log.debug("REST request to save Ordonnance with detail : {}", ordonnanceAvecDetailDto);
        if (ordonnanceAvecDetailDto.getOrdonnance().getId() != null) {
            throw new BadRequestAlertException("A new Ordonnance cannot already have an ID", ENTITY_NAME,
                    "idexists");
        }
        UserInfosDTO user = ordonnanceAvecDetailDto.getUserInfos();
        Instant currentDate = Instant.now();
        SimpleDateFormat formater = null;
        Date aujourdhui = new Date();
        formater = new SimpleDateFormat("yyyy'-'MM'SD'dd'F'hhmmss");
        ordonnanceAvecDetailDto.getOrdonnance().setNumero(formater.format(aujourdhui));
        ordonnanceAvecDetailDto.getOrdonnance().setDateDelivrance(currentDate);
        ordonnanceAvecDetailDto.getOrdonnance().setEtat(EtatOrdonnance.GENERE);
        ordonnanceAvecDetailDto.getOrdonnance().setUserInsertId(user.getId());
        ordonnanceAvecDetailDto.getOrdonnance().setPrestataireId(user.getIdStructure());
        // Mise à jour de la facture pour la génération du reçu
        JSONObject json = new JSONObject();
        JSONObject subJson = new JSONObject();
        // log.debug("getDateNaissance() : {}", ordonnanceAvecDetailDto.getInfosOrdonnance().getDateNaissance().format(DateTimeFormatter.ofPattern("dd-MM-yyyy")));
        try {
            /* FactureIndivPdfDTO fipDTO = new FactureIndivPdfDTO(
                sb.toString(),
                currentDate.format(DateTimeFormatter.ofPattern("dd-MM-yy")),
                ""+ordonnanceAvecDetailDto.getOrdonnance().getServiceTraitant(),
                "",
                //infos Etat CIvil Assure
                ""+ordonnanceAvecDetailDto.getOrdonnance().getTypePiece(),
                ""+ordonnanceAvecDetailDto.getOrdonnance().getNimeroPiece(),
                ""+ordonnanceAvecDetailDto.getOrdonnance()().getNom(),
                ""+ordonnanceAvecDetailDto.getOrdonnance()().getPrenom(),
                ""+ordonnanceAvecDetailDto.getOrdonnance()().getDateNaissance().format(DateTimeFormatter.ofPattern("dd-MM-yy")),
                ""+ordonnanceAvecDetailDto.getOrdonnance()().getLieuNaissance(),
                ""+ordonnanceAvecDetailDto.getOrdonnance()().getGenre(),
                ""+ordonnanceAvecDetailDto.getOrdonnance()().getAdresse(),
                "",
                ""+ordonnanceAvecDetailDto.getOrdonnance()().getTelephone(),
                //infos Assure
                ""+ordonnanceAvecDetailDto.getOrdonnance()().getCodeAssure(),
                ""+ordonnanceAvecDetailDto.getOrdonnance()().getImmatriculation(),
                ""+ordonnanceAvecDetailDto.getOrdonnance()().getRegime(),
                ""+ordonnanceAvecDetailDto.getOrdonnance()().getStructureAffiliation(),
                ""+ordonnanceAvecDetailDto.getOrdonnance()().getTypeBeneficiaire(),
                ""+ordonnanceAvecDetailDto.getOrdonnance()().getDateDebutCotisation().format(DateTimeFormatter.ofPattern("dd-MM-yy"))+" - "+ordonnanceAvecDetailDto.getOrdonnance()().getDateFinCotisation().format(DateTimeFormatter.ofPattern("dd-MM-yy")),
                //infos Accompagnant
                ""+ordonnanceAvecDetailDto.getOrdonnance().getAccompagnantNom(),
                ""+ordonnanceAvecDetailDto.getOrdonnance().getAccompagnantPrenom(),
                ""+ordonnanceAvecDetailDto.getOrdonnance().getAccompagnantTel(),
                //Infos Point de prestatation
                ""+ordonnanceAvecDetailDto.getUserInfos().getCodeStructure(),
                ""+ordonnanceAvecDetailDto.getUserInfos().getLibelletructure(),
                //infos prestation
                ordonnanceAvecDetailDto.getPrestations(),
                //Infos Montant
                ordonnanceAvecDetailDto.getOrdonnance().getMontant(),
                ordonnanceAvecDetailDto.getOrdonnance().getTicketModerateur(),
                ordonnanceAvecDetailDto.getOrdonnance().getTiersPayant()
            );
            ObjectMapper mapper = new ObjectMapper();
            DataOjectDto doDTO = new DataOjectDto(fipDTO, "");
            ordonnanceAvecDetailDto.getOrdonnance().setDataObject(mapper.writerWithDefaultPrettyPrinter().writeValueAsString(doDTO)); */
        } catch (Exception e) {
            throw new BadRequestAlertException("", ENTITY_NAME, e.toString());
            //throw new BadRequestAlertException("", ENTITY_NAME, "Echec, Mise à jour de la facture pour la génération du reçu.");
        }
        OrdonnanceDTO result = ordonnanceService.save(ordonnanceAvecDetailDto.getOrdonnance());
        if (ordonnanceAvecDetailDto.getOrdonnance().getNatureOrdonnance() == NatureOrdonnance.PRESTATION) {
            for (int i=0; i < ordonnanceAvecDetailDto.getPrestations().size(); i++) {
                ordonnanceAvecDetailDto.getPrestations().get(i).setOrdonnance(result);
                ordonnanceAvecDetailDto.getPrestations().get(i).setQuantiteFournie(0);
                detailOrdonnancePrestaService.save(ordonnanceAvecDetailDto.getPrestations().get(i));
            }
        } else if (ordonnanceAvecDetailDto.getOrdonnance().getNatureOrdonnance() == NatureOrdonnance.MEDICAMENT) {
            for (int i=0; i < ordonnanceAvecDetailDto.getMedicaments().size(); i++) {
                ordonnanceAvecDetailDto.getMedicaments().get(i).setOrdonnance(result);
                ordonnanceAvecDetailDto.getMedicaments().get(i).setQuantiteFournie(0);
                detailOrdonnanceMedicService.save(ordonnanceAvecDetailDto.getMedicaments().get(i));
            }
        }


        return ResponseEntity.created(new URI("/api/ordonnances/details/" + result.getId()))
                .headers(HeaderUtil.createEntityCreationAlert(ENTITY_NAME, result.getId().toString())).body(result);
    }

    /**
     * GET  /ordonnances/structure/mot-cles : get all the ordonnances By Structure and typePiece.
     *
     * @param structureId,motCles,dateCotisation,dateDebut,dateFin,pageable the pagination information
     * @return the ResponseEntity with status 200 (OK) and the list of ordonnances in body
     */
    @GetMapping("/ordonnances/structure/mot-cles")
    public ResponseEntity<List<InfosOrdonnanceWithAssureDto>> getOrdonnancesByStructureAndMotcles(
        Long structureId,
        String motCles,
        String dateDebut,
        String dateFin,
        Pageable pageable) {
        dateDebut = dateDebut.trim();
        dateFin = dateFin.trim();
        log.debug("REST request to get All of Ordonnances By structureId, mot-cles, dateDebut and dateFin {}-{}-{}-{}",structureId,motCles,dateDebut,dateFin);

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

        Instant dateDebutDelivrance = formatDate(dateDebut+" 00:00:00","yyyy-MM-dd HH:mm:ss");
        Instant dateFinDelivrance = formatDate(dateFin+" 23:59:59","yyyy-MM-dd HH:mm:ss");

        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();

        InfosAssureRechercheOrdonnanceDto infosAssure = new InfosAssureRechercheOrdonnanceDto();

        //List<InfosAssureRechercheOrdonnanceDto> infosAssures = new ArrayList<InfosAssureRechercheOrdonnanceDto>();

        InfosOrdonnanceWithAssureDto infosDto = new InfosOrdonnanceWithAssureDto();
        List<InfosOrdonnanceWithAssureDto> infoDtos = new ArrayList<InfosOrdonnanceWithAssureDto>();

        Page<OrdonnanceDTO> page = null;
        headers.setAccept(Arrays.asList(new MediaType[] { MediaType.APPLICATION_JSON }));
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        // Request to return JSON format
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add(AUTHORIZATION_HEADER, bearerToken);
        HttpEntity<InfosAssureRechercheOrdonnanceDto> requestEntity = new HttpEntity<>(headers);


         if (motCles.trim() != null && !motCles.trim().equals("")) {
            try {
                // Send request with GET method, and Headers.
                ResponseEntity<InfosAssureRechercheOrdonnanceDto> response = restTemplate.exchange(this.applicationProperties.getRestUrlGestUdam()+"/api/adhesions/recherche-infos-assure/mots-cles/"+motCles.trim(), //
                HttpMethod.GET, requestEntity, InfosAssureRechercheOrdonnanceDto.class);

                infosAssure = response.getBody();
            } catch (Exception e) {

            }

            if (infosAssure.getId() != null) {
                page = ordonnanceService.findByAssureAndNumeroAndPrestataire(structureId, dateDebutDelivrance, dateFinDelivrance, infosAssure.getId(), motCles.trim(), pageable);

            } else {
                page = ordonnanceService.findByNumeroAndPrestataire(structureId, dateDebutDelivrance, dateFinDelivrance, motCles.trim(), pageable);
            }
         } else {
            page = ordonnanceService.findByNumeroAndPrestataire(structureId, dateDebutDelivrance, dateFinDelivrance, motCles.trim(), pageable);
         }
         if (infosAssure.getId() != null) {
            for (int i = 0; i < page.getContent().size(); i++) {
                infosDto = new InfosOrdonnanceWithAssureDto();
                infosDto.setInfosAssure(infosAssure);
                infosDto.setOrdonnance(page.getContent().get(i));
                infoDtos.add(infosDto);
            }

         } else {
            List<Long> idsAssure = new ArrayList<Long>();
            // UriComponentsBuilder builder = UriComponentsBuilder.fromHttpUrl(this.applicationProperties.getRestUrlGestUdam()+"api/adhesions/recherche-infos-assure/all");
            String ids = "";
            for (int i = 0; i < page.getContent().size(); i++) {
                idsAssure.add(page.getContent().get(i).getPersonnePhysiqueId());
                if (ids.equals("")) {
                    ids = ""+page.getContent().get(i).getPersonnePhysiqueId();
                } else {
                    ids += "@"+page.getContent().get(i).getPersonnePhysiqueId();
                }
                // builder.queryParam("idsAssure", idsAssure);
            }

            //List<ClientDTO> clientDTOs=clientService.getClientByPersonnePhysiques(idsAssure);
            if (!ids.equals("")) {
                HttpEntity<InfosAssureRechercheOrdonnanceDto[]> entityidsAssure = new HttpEntity<InfosAssureRechercheOrdonnanceDto[]>(headers);
                try {
                    ResponseEntity<InfosAssureRechercheOrdonnanceDto[]> response = restTemplate.exchange(this.applicationProperties.getRestUrlGestUdam()+"/api/adhesions/recherche-infos-assure/all/"+ids, //
                    HttpMethod.GET, entityidsAssure, InfosAssureRechercheOrdonnanceDto[].class);
                    InfosAssureRechercheOrdonnanceDto[] tabInfosAssures = response.getBody();
                    for (int i = 0; i < page.getContent().size(); i++) {
                        for (int j = 0; j < tabInfosAssures.length; j++) {
                            if (page.getContent().get(i).getPersonnePhysiqueId().equals(tabInfosAssures[j].getId())) {
                                infosDto = new InfosOrdonnanceWithAssureDto();
                                infosDto.setInfosAssure(tabInfosAssures[j]);
                                infosDto.setOrdonnance(page.getContent().get(i));
                                infoDtos.add(infosDto);
                                break;

                            }
                        }
                    }
                } catch (Exception e) {

                }
            }

         }

        headers = PaginationUtil.generatePaginationHttpHeaders(page, "/api/ordonnances/structure/mot-cles");
        return ResponseEntity.ok().headers(headers).body(infoDtos);
    }

    /**
     * GET  /ordonnances/details : get all the ordonnances By ordonnanceId.
     *
     * @param ordonnanceId
     * @return the ResponseEntity with status 200 (OK) and the list of ordonnances in body
     */
    @GetMapping("/ordonnances/details")
    public ResponseEntity<InfosOrdonnanceWithAssureAndDetailsDto> getOrdonnanceById(@RequestParam(value = "ordonnanceId") Long ordonnanceId) {
        log.debug("REST request to get  Ordonnance By id : {}", ordonnanceId);
        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        headers.setAccept(Arrays.asList(new MediaType[] { MediaType.APPLICATION_JSON }));

        Optional<OrdonnanceDTO> ordonnanceDTO = ordonnanceService.findOne(ordonnanceId);
        InfosAssureRechercheOrdonnanceDto infosAssure = new InfosAssureRechercheOrdonnanceDto();
        InfosOrdonnanceWithAssureAndDetailsDto infosDto = new InfosOrdonnanceWithAssureAndDetailsDto();
        Long id = new Long(0);
        if (ordonnanceDTO.isPresent()) {
            id = ordonnanceDTO.get().getPersonnePhysiqueId();
            Page<OrdonnanceDTO> page = null;

            String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
            // Request to return JSON format
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.add(AUTHORIZATION_HEADER, bearerToken);
            HttpEntity<InfosAssureRechercheOrdonnanceDto[]> entityRecherche = new HttpEntity<InfosAssureRechercheOrdonnanceDto[]>(headers);

            //try {
                // Send request with GET method, and Headers.
                ResponseEntity<InfosAssureRechercheOrdonnanceDto> response = restTemplate.exchange(this.applicationProperties.getRestUrlGestUdam()+"/api/personne-physiques/recherche-infos-assure/personne-physique/"+ordonnanceDTO.get().getPersonnePhysiqueId(), //
                HttpMethod.GET, entityRecherche, InfosAssureRechercheOrdonnanceDto.class);

                infosAssure = response.getBody();

                infosDto = new InfosOrdonnanceWithAssureAndDetailsDto();
                infosDto.setInfosAssure(infosAssure);
                infosDto.setOrdonnance(ordonnanceDTO.get());


                // Recherche du prestataire en fonction de l'id de la structure
                HttpEntity<StructureDTO> entityStructureDTO = new HttpEntity<StructureDTO>(headers);
                PrestataireDTO prestataire = new PrestataireDTO();
                ResponseEntity<PrestataireDTO> responseEntityPrestataire = restTemplate.exchange(
                        this.applicationProperties.getRestUrlAdmin() + "/api/prestataires/structure/"
                                + ordonnanceDTO.get().getPrestataireId(),
                        HttpMethod.GET, entityStructureDTO, PrestataireDTO.class);
                prestataire = responseEntityPrestataire.getBody();
                if (prestataire == null) {
                    throw new BadRequestAlertException("PRESTATAIRE_INTROUVABLE", ENTITY_NAME, "Prestataire introuvable!");
                }
                infosDto.setPrestataire(prestataire);


                if (ordonnanceDTO.get().getNatureOrdonnance() == NatureOrdonnance.MEDICAMENT) {
                    infosDto.setMedicaments(detailOrdonnanceMedicService.findByOrdonnanceId(ordonnanceDTO.get().getId()));
                    List<Long> idsMedicaments = new ArrayList<Long>();
                    for (int i = 0; i < infosDto.getMedicaments().size(); i++) {
                        idsMedicaments.add(infosDto.getMedicaments().get(i).getMedicamentId());
                    }
                    MedicamentsIDDto MedicamentsIDDto = new MedicamentsIDDto();
                    MedicamentsIDDto.setMedicamentsIds(idsMedicaments);

                    //Medicaments
                    HttpEntity<MedicamentsIDDto> entityMedicamentsID = new HttpEntity<MedicamentsIDDto>(MedicamentsIDDto,headers);
                    ResponseEntity<MedicamentsListDto> psDTO = restTemplate.postForEntity(this.applicationProperties.getRestUrlAdmin()+"/api/medicaments/services", entityMedicamentsID, MedicamentsListDto.class);
                    for (int i = 0; i < infosDto.getMedicaments().size(); i++) {
                        for (int j = 0; j < psDTO.getBody().getMedicaments().size(); j++) {
                            if(infosDto.getMedicaments().get(i).getMedicamentId() == psDTO.getBody().getMedicaments().get(j).getId()) {
                                infosDto.getMedicaments().get(i).setMedicament(psDTO.getBody().getMedicaments().get(j));
                                break;
                            }
                        }
                    }
                } else if (ordonnanceDTO.get().getNatureOrdonnance() == NatureOrdonnance.PRESTATION) {
                    infosDto.setPrestations(detailOrdonnancePrestaService.findByOrdonnanceId(ordonnanceDTO.get().getId()));
                    List<Long> idsPrestations = new ArrayList<Long>();
                    for (int i = 0; i < infosDto.getPrestations().size(); i++) {
                        idsPrestations.add(infosDto.getPrestations().get(i).getPrestationId());
                    }
                    PrestationsIDDto prestationsIDDto = new PrestationsIDDto();
                    prestationsIDDto.setPrestationsIds(idsPrestations);

                    //Prestations
                    HttpEntity<PrestationsIDDto> entityPrestationsID = new HttpEntity<PrestationsIDDto>(prestationsIDDto,headers);
                    PrestationsListDto psDTO = restTemplate.postForObject(this.applicationProperties.getRestUrlAdmin()+"/api/prestations/services", entityPrestationsID, PrestationsListDto.class);
                    for (int i = 0; i < infosDto.getPrestations().size(); i++) {
                        for (int j = 0; j < psDTO.getPrestations().size(); j++) {
                            if(infosDto.getPrestations().get(i).getPrestationId() == psDTO.getPrestations().get(j).getId()) {
                                infosDto.getPrestations().get(i).setPrestation(psDTO.getPrestations().get(j));
                                break;
                            }
                        }
                    }
                }
            /* } catch (Exception e) {

            } */

        }
        return ResponseEntity.ok()
        .headers(HeaderUtil.createEntityUpdateAlert(ENTITY_NAME, id.toString()))
        .body(infosDto);
    }

    private Instant formatDate (String date, String format) {
        try {
            return  new SimpleDateFormat(format).parse(date).toInstant();
        } catch (ParseException e) {
            return null;
        }
    }

    @RequestMapping(value = "/ordonnances/rapport-ordonnance", method = RequestMethod.GET, produces = "application/pdf")
    public ResponseEntity<byte[]> genereOrdonnance(Long id) {
        log.debug("REST request to generate and display pdf: {}", id);
        //SUPPRIMER A REFAIRE
        return null;
    }


    // *********************************** Facturation UDAM *****************************************  //


    /**
     * GET  /ordonnances/structure/mot-cles : get all the ordonnances By Structure and typePiece.
     *
     * @param structureId,motCles,dateCotisation,dateDebut,dateFin,pageable the pagination information
     * @return the ResponseEntity with status 200 (OK) and the list of ordonnances in body
     */
    @GetMapping("/ordonnances-udam/structure/mot-cles")
    public List<InfosOrdonnanceWithBeneficiaireDTO> getOrdonnancesUdamByStructureAndMotcles(
        Long structureId,
        String motCles,
        String dateDebut,
        String dateFin) {
    
        // Suppression des espaces blancs
        if (dateDebut != null) {
            dateDebut = dateDebut.trim();
        }
        if (dateFin != null) {
            dateFin = dateFin.trim();
        }
        
        log.debug("REST request to get All of Ordonnances By structureId, mot-cles, dateDebut and dateFin {}-{}-{}-{}", structureId, motCles, dateDebut, dateFin);
    
        // Initialiser le format de date
        SimpleDateFormat formater = new SimpleDateFormat("yyyy-MM-dd");
        Date aujourdhui = new Date();
    
        // Si dateDebut ou dateFin est vide, on met la date actuelle
        if ((dateDebut == null || dateDebut.isEmpty()) && (motCles.trim() == null || motCles.trim().equals(""))) {
            dateDebut = formater.format(aujourdhui);
        }
        if ((dateFin == null || dateFin.isEmpty())&& (motCles.trim() == null || motCles.trim().equals(""))) {
            dateFin = formater.format(aujourdhui);
        }
    
        // Transformation des dates en Instant
        Instant dateDebutDelivrance = formatDate(dateDebut + " 00:00:00", "yyyy-MM-dd HH:mm:ss");
        Instant dateFinDelivrance = formatDate(dateFin + " 23:59:59", "yyyy-MM-dd HH:mm:ss");
    
        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        headers.setAccept(Arrays.asList(new MediaType[] { MediaType.APPLICATION_JSON }));
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        // Request to return JSON format
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add(AUTHORIZATION_HEADER, bearerToken);
        HttpEntity<InfosBeneficiaireRechercheOrdonnanceDTO> requestEntity = new HttpEntity<>(headers);

        // Appel au service pour récupérer les ordonnances
        List<OrdonnanceDTO> listOrd = ordonnanceService
                .findOrdonnanceByNumeroAndPrestataire(structureId, dateDebutDelivrance, dateFinDelivrance, motCles);
    
        log.debug("listOrd: {}", listOrd);
        List<InfosOrdonnanceWithBeneficiaireDTO> infoDtos = new ArrayList<>();
        if(listOrd.size()>0){

        // Transformation des ordonnances en DTO avec bénéficiaire
      
        for (OrdonnanceDTO ordonnance : listOrd) {
            InfosOrdonnanceWithBeneficiaireDTO infosDto = new InfosOrdonnanceWithBeneficiaireDTO();
            infosDto.setOrdonnance(ordonnance);
            BeneficiaireDTO infosAssure = new BeneficiaireDTO();

            try {
                // Send request with GET method, and Headers.
                ResponseEntity<BeneficiaireDTO> response = restTemplate.exchange(this.applicationProperties.getRestUrlGestUdam()+"/api/beneficiaires/"+ordonnance.getPersonnePhysiqueId(), //
                HttpMethod.GET, requestEntity, BeneficiaireDTO.class);

                infosAssure = response.getBody();
                infosDto.setInfosAssure(infosAssure);;
                //log.debug("infosAssureAAA : {} ", infosAssure);
            } catch (Exception e) {

            }
            // TODO: Mapper les propriétés d'OrdonnanceDTO vers InfosOrdonnanceWithBeneficiaireDTO
            infoDtos.add(infosDto);
        }
    
        }
    
        return infoDtos;
    }

   /*  public ResponseEntity<List<InfosOrdonnanceWithBeneficiaireDTO>> getOrdonnancesUdamByStructureAndMotcles(
        Long structureId,
        String motCles,
        String dateDebut,
        String dateFin,
        Pageable pageable) {
        dateDebut = dateDebut.trim();
        dateFin = dateFin.trim();
        log.debug("REST request to get All of Ordonnances By structureId, mot-cles, dateDebut and dateFin {}-{}-{}-{}",structureId,motCles,dateDebut,dateFin);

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

        Instant dateDebutDelivrance = formatDate(dateDebut+" 00:00:00","yyyy-MM-dd HH:mm:ss");
        Instant dateFinDelivrance = formatDate(dateFin+" 23:59:59","yyyy-MM-dd HH:mm:ss");

        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();

        InfosBeneficiaireRechercheOrdonnanceDTO infosAssure = new InfosBeneficiaireRechercheOrdonnanceDTO();

        //List<InfosBeneficiaireRechercheOrdonnanceDTO> infosAssures = new ArrayList<InfosBeneficiaireRechercheOrdonnanceDTO>();

        InfosOrdonnanceWithBeneficiaireDTO infosDto = new InfosOrdonnanceWithBeneficiaireDTO();
        List<InfosOrdonnanceWithBeneficiaireDTO> infoDtos = new ArrayList<InfosOrdonnanceWithBeneficiaireDTO>();

        Page<OrdonnanceDTO> page = null;
        headers.setAccept(Arrays.asList(new MediaType[] { MediaType.APPLICATION_JSON }));
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        // Request to return JSON format
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add(AUTHORIZATION_HEADER, bearerToken);
        HttpEntity<InfosBeneficiaireRechercheOrdonnanceDTO> requestEntity = new HttpEntity<>(headers);


         if (motCles.trim() != null && !motCles.trim().equals("")) {
            try {
                // Send request with GET method, and Headers.
                ResponseEntity<InfosBeneficiaireRechercheOrdonnanceDTO> response = restTemplate.exchange(this.applicationProperties.getRestUrlGestUdam()+"/api/beneficaire/recherche-infos-assure/mots-cles/"+motCles.trim(), //
                HttpMethod.GET, requestEntity, InfosBeneficiaireRechercheOrdonnanceDTO.class);

                infosAssure = response.getBody();
            } catch (Exception e) {

            }

            if (infosAssure.getId() != null) {
                page = ordonnanceService.findByAssureAndNumeroAndPrestataire(structureId, dateDebutDelivrance, dateFinDelivrance, infosAssure.getId(), motCles.trim(), pageable);

            } else {
                page = ordonnanceService.findByNumeroAndPrestataire(structureId, dateDebutDelivrance, dateFinDelivrance, motCles.trim(), pageable);
            }
         } else {
            page = ordonnanceService.findByNumeroAndPrestataire(structureId, dateDebutDelivrance, dateFinDelivrance, motCles.trim(), pageable);
         }
         if (infosAssure.getId() != null) {
            for (int i = 0; i < page.getContent().size(); i++) {
                infosDto = new InfosOrdonnanceWithBeneficiaireDTO();
                infosDto.setInfosAssure(infosAssure);
                infosDto.setOrdonnance(page.getContent().get(i));
                infoDtos.add(infosDto);
            }

         } else {
            List<Long> idsAssure = new ArrayList<Long>();
            // UriComponentsBuilder builder = UriComponentsBuilder.fromHttpUrl(this.applicationProperties.getRestUrlGestUdam()+"api/adhesions/recherche-infos-assure/all");
            String ids = "";
            for (int i = 0; i < page.getContent().size(); i++) {
                idsAssure.add(page.getContent().get(i).getPersonnePhysiqueId());
                if (ids.equals("")) {
                    ids = ""+page.getContent().get(i).getPersonnePhysiqueId();
                } else {
                    ids += "@"+page.getContent().get(i).getPersonnePhysiqueId();
                }
                // builder.queryParam("idsAssure", idsAssure);
            }

            //List<ClientDTO> clientDTOs=clientService.getClientByPersonnePhysiques(idsAssure);
            if (!ids.equals("")) {
                HttpEntity<InfosBeneficiaireRechercheOrdonnanceDTO[]> entityidsAssure = new HttpEntity<InfosBeneficiaireRechercheOrdonnanceDTO[]>(headers);
                try {
                    ResponseEntity<InfosBeneficiaireRechercheOrdonnanceDTO[]> response = restTemplate.exchange(this.applicationProperties.getRestUrlGestUdam()+"/api/beneficiaire/recherche-infos-assure/all/"+ids, //
                    HttpMethod.GET, entityidsAssure, InfosBeneficiaireRechercheOrdonnanceDTO[].class);
                    InfosBeneficiaireRechercheOrdonnanceDTO[] tabInfosAssures = response.getBody();
                    for (int i = 0; i < page.getContent().size(); i++) {
                        for (int j = 0; j < tabInfosAssures.length; j++) {
                            if (page.getContent().get(i).getPersonnePhysiqueId().equals(tabInfosAssures[j].getId())) {
                                infosDto = new InfosOrdonnanceWithBeneficiaireDTO();
                                infosDto.setInfosAssure(tabInfosAssures[j]);
                                infosDto.setOrdonnance(page.getContent().get(i));
                                infoDtos.add(infosDto);
                                break;

                            }
                        }
                    }
                } catch (Exception e) {

                }
            }

         }

        headers = PaginationUtil.generatePaginationHttpHeaders(page, "/api/ordonnances-udam/structure/mot-cles");
        return ResponseEntity.ok().headers(headers).body(infoDtos);
    }
 */



       /**
     * GET  /ordonnances/details : get all the ordonnances By ordonnanceId.
     *
     * @param ordonnanceId
     * @return the ResponseEntity with status 200 (OK) and the list of ordonnances in body
     */
    @GetMapping("/ordonnances-udam/details")
    public ResponseEntity<InfosOrdonnanceWithBeneficiaireAndDetailsDTO> getOrdonnanceUdamById(@RequestParam(value = "ordonnanceId") Long ordonnanceId) {
        log.debug("REST request to get  Ordonnance By id : {}", ordonnanceId);
        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        headers.setAccept(Arrays.asList(new MediaType[] { MediaType.APPLICATION_JSON }));

        Optional<OrdonnanceDTO> ordonnanceDTO = ordonnanceService.findOne(ordonnanceId);
        InfosBeneficiaireRechercheOrdonnanceDTO infosAssure = new InfosBeneficiaireRechercheOrdonnanceDTO();
        InfosOrdonnanceWithBeneficiaireAndDetailsDTO infosDto = new InfosOrdonnanceWithBeneficiaireAndDetailsDTO();
        Long id = new Long(0);
        if (ordonnanceDTO.isPresent()) {
            id = ordonnanceDTO.get().getPersonnePhysiqueId();
            Page<OrdonnanceDTO> page = null;

            String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
            // Request to return JSON format
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.add(AUTHORIZATION_HEADER, bearerToken);
            HttpEntity<InfosBeneficiaireRechercheOrdonnanceDTO[]> entityRecherche = new HttpEntity<InfosBeneficiaireRechercheOrdonnanceDTO[]>(headers);

            //try {
                // Send request with GET method, and Headers.
                ResponseEntity<InfosBeneficiaireRechercheOrdonnanceDTO> response = restTemplate.exchange(this.applicationProperties.getRestUrlGestUdam()+"/api//beneficiaires/recherche-infos-beneficiaire/beneficiaire/"+ordonnanceDTO.get().getPersonnePhysiqueId(), //
                HttpMethod.GET, entityRecherche, InfosBeneficiaireRechercheOrdonnanceDTO.class);

                infosAssure = response.getBody();

                infosDto = new InfosOrdonnanceWithBeneficiaireAndDetailsDTO();
                infosDto.setInfosAssure(infosAssure);
                infosDto.setOrdonnance(ordonnanceDTO.get());


                // Recherche du prestataire en fonction de l'id de la structure
                HttpEntity<StructureDTO> entityStructureDTO = new HttpEntity<StructureDTO>(headers);
                PrestataireDTO prestataire = new PrestataireDTO();
                ResponseEntity<PrestataireDTO> responseEntityPrestataire = restTemplate.exchange(
                        this.applicationProperties.getRestUrlAdmin() + "/api/prestataires/structure/"
                                + ordonnanceDTO.get().getPrestataireId(),
                        HttpMethod.GET, entityStructureDTO, PrestataireDTO.class);
                prestataire = responseEntityPrestataire.getBody();
                if (prestataire == null) {
                    throw new BadRequestAlertException("PRESTATAIRE_INTROUVABLE", ENTITY_NAME, "Prestataire introuvable!");
                }
                infosDto.setPrestataire(prestataire);


                if (ordonnanceDTO.get().getNatureOrdonnance() == NatureOrdonnance.MEDICAMENT) {
                    infosDto.setMedicaments(detailOrdonnanceMedicService.findByOrdonnanceId(ordonnanceDTO.get().getId()));
                    List<Long> idsMedicaments = new ArrayList<Long>();
                    for (int i = 0; i < infosDto.getMedicaments().size(); i++) {
                        idsMedicaments.add(infosDto.getMedicaments().get(i).getMedicamentId());
                    }
                    MedicamentsIDDto MedicamentsIDDto = new MedicamentsIDDto();
                    MedicamentsIDDto.setMedicamentsIds(idsMedicaments);

                    //Medicaments
                    HttpEntity<MedicamentsIDDto> entityMedicamentsID = new HttpEntity<MedicamentsIDDto>(MedicamentsIDDto,headers);
                    ResponseEntity<MedicamentsListDto> psDTO = restTemplate.postForEntity(this.applicationProperties.getRestUrlAdmin()+"/api/medicaments/services", entityMedicamentsID, MedicamentsListDto.class);
                    for (int i = 0; i < infosDto.getMedicaments().size(); i++) {
                        for (int j = 0; j < psDTO.getBody().getMedicaments().size(); j++) {
                            if(infosDto.getMedicaments().get(i).getMedicamentId() == psDTO.getBody().getMedicaments().get(j).getId()) {
                                infosDto.getMedicaments().get(i).setMedicament(psDTO.getBody().getMedicaments().get(j));
                                break;
                            }
                        }
                    }
                } else if (ordonnanceDTO.get().getNatureOrdonnance() == NatureOrdonnance.PRESTATION) {
                    infosDto.setPrestations(detailOrdonnancePrestaService.findByOrdonnanceId(ordonnanceDTO.get().getId()));
                    List<Long> idsPrestations = new ArrayList<Long>();
                    for (int i = 0; i < infosDto.getPrestations().size(); i++) {
                        idsPrestations.add(infosDto.getPrestations().get(i).getPrestationId());
                    }
                    PrestationsIDDto prestationsIDDto = new PrestationsIDDto();
                    prestationsIDDto.setPrestationsIds(idsPrestations);

                    //Prestations
                    HttpEntity<PrestationsIDDto> entityPrestationsID = new HttpEntity<PrestationsIDDto>(prestationsIDDto,headers);
                    PrestationsListDto psDTO = restTemplate.postForObject(this.applicationProperties.getRestUrlAdmin()+"/api/prestations/services", entityPrestationsID, PrestationsListDto.class);
                    for (int i = 0; i < infosDto.getPrestations().size(); i++) {
                        for (int j = 0; j < psDTO.getPrestations().size(); j++) {
                            if(infosDto.getPrestations().get(i).getPrestationId() == psDTO.getPrestations().get(j).getId()) {
                                infosDto.getPrestations().get(i).setPrestation(psDTO.getPrestations().get(j));
                                break;
                            }
                        }
                    }
                }
            /* } catch (Exception e) {

            } */

        }
        return ResponseEntity.ok()
        .headers(HeaderUtil.createEntityUpdateAlert(ENTITY_NAME, id.toString()))
        .body(infosDto);
    }






     /**
     * GET  /ordonnances-udam/find : get ordonnance by numero.
     *
     * @param numeroOrdonnance,prestataireId
     * @return the ResponseEntity with status 200 (OK) and ordonnance in body
     */

    @GetMapping("/ordonnances-udam/find")
    public InfosTraitementOrdonnanceUdamDTO getOrdonnanceUdamByNumero(@RequestParam(value = "numeroOrdonnance") String numeroOrdonnance, @RequestParam(value = "prestataireId") Long structureId) {
        log.debug("REST request to get an Ordonnance By Numero");
        Optional<OrdonnanceDTO> ordonnanceDTO = ordonnanceService.findByNumero(numeroOrdonnance);
        InfosTraitementOrdonnanceUdamDTO infos = new InfosTraitementOrdonnanceUdamDTO();

         //On va dans admin d'abord pour trouver l'id du prestataire

         Long prestataireId;

         PrestataireDTO prestataireDTO = new PrestataireDTO();
 
 
         try {
             String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
             log.info("TOKEN TOKEN ------------------------ : {}", bearerToken);
 
             HttpHeaders headers = new HttpHeaders();
             headers.set("Accept", "application/json");
             headers.add(AUTHORIZATION_HEADER, bearerToken);
 
             HttpEntity entity = new HttpEntity(headers);
 
             UriComponentsBuilder builder = UriComponentsBuilder.fromHttpUrl(
                 this.applicationProperties.getRestUrlAdmin()+"/api/prestataires/structure/"+structureId
             );
 
             HttpEntity<PrestataireDTO> responseEntityPrestataire = restTemplate.exchange(
                 builder.toUriString(),
                 HttpMethod.GET,
                 entity,
                 PrestataireDTO.class
             );
             prestataireDTO = responseEntityPrestataire.getBody();
 
              prestataireId = prestataireDTO.getId();
 
             log.debug("NOTRE FAMEUX PRESTATAIRE {}",prestataireDTO);
 
             log.debug("Et on recupère ce dont on a besoin {}",prestataireId);
         } catch (Exception e) {
             throw new BadRequestAlertException(
                 "ERREUR_LISTE_PRESTATAIRE",
                 ENTITY_NAME,
                 "Une erreur est survenue lors de la récupération de la liste des Prestataires."
             );
         }
         

        if (ordonnanceDTO.isPresent())
        {
            if(ordonnanceDTO.get().getEtat() == EtatOrdonnance.TRAITE) {
                throw new BadRequestAlertException("ORDONNANCE_TRAITEE", ENTITY_NAME, "Cette ordonnance est déjà traitée.");
            }
                try {
                    RestTemplate restTemplate = new RestTemplate();
                    HttpHeaders headers = new HttpHeaders();
                    String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
                    headers.setContentType(MediaType.APPLICATION_JSON);
                    headers.add(AUTHORIZATION_HEADER, bearerToken);
                    //Ordonnance
                    infos.setNumeroOrdonnance(ordonnanceDTO.get().getNumero());
                    infos.setEtatOrdonnance(ordonnanceDTO.get().getEtat());
                    infos.setDateDelivrance(ordonnanceDTO.get().getDateDelivrance());
                    infos.setNatureOrdonnance(ordonnanceDTO.get().getNatureOrdonnance());

                    try {
                        //Prestataire
                        HttpEntity<StructureDTO> entityStructureDTO = new HttpEntity<StructureDTO>(headers);
                        StructureDTO  prestataire = new StructureDTO();
                        ResponseEntity<StructureDTO> responseEntityPrestataire= restTemplate.exchange(this.applicationProperties.getRestUrlAdmin()+"/api/structures/"+ordonnanceDTO.get().getPrestataireId(),HttpMethod.GET, entityStructureDTO,StructureDTO.class);
                        prestataire = responseEntityPrestataire.getBody();
                        infos.setPrestataire(prestataire);
                        try {
                            //Personne
                            HttpEntity<BeneficiaireDTO> entityPersonnePhysiqueDTO = new HttpEntity<BeneficiaireDTO>(headers);
                            BeneficiaireDTO  personne = new BeneficiaireDTO();
                            ResponseEntity<BeneficiaireDTO> responseEntityPersonne= restTemplate.exchange(this.applicationProperties.getRestUrlGestUdam()+"/api/beneficiaires/"+ordonnanceDTO.get().getPersonnePhysiqueId(),HttpMethod.GET, entityPersonnePhysiqueDTO,BeneficiaireDTO.class);
                            personne = responseEntityPersonne.getBody();
                            infos.setPrenom(personne.getPrenom());
                            infos.setNom(personne.getNom());
                            infos.setDateNaissance(personne.getDateNaissance());
                            infos.setLieuNaissance(personne.getLieuNaissance());
                            infos.setAdresse(personne.getAdresse());
                            infos.setTelephone(personne.getTelephone());
                        //    infos.setImmatriculation(personne.getImmatriculation());
                            infos.setCodeAssure(personne.getCode());
                            infos.setEmail(personne.getEmail());
                            infos.setGenre(personne.getSexe());
                            infos.setTypePiece(personne.getTypePiece());
                            infos.setPiece(personne.getNumeroPiece());

                            List<InfosBeneficiairesCotisationDTO> adhesions = new ArrayList<InfosBeneficiairesCotisationDTO>();
                            // Adhesions Mutuelle
                            CriteresRechercheDto data = new CriteresRechercheDto();
                            data.setStructureId(prestataireId);//Prestataire connecté

                            data.setPersonnePhysiqueId(personne.getId());
                            log.debug("-------data111------- :  {}",data.toString());
                            HttpEntity<CriteresRechercheDto> entityEnrolUserDTO = new HttpEntity<CriteresRechercheDto>(data, headers);
                            InfosBeneficiairesCotisationsListDTO infosAdhesions = restTemplate.postForObject(this.applicationProperties.getRestUrlGestUdam()+"/api/beneficiaire/adhesions/recherche/with-cotisation", entityEnrolUserDTO, InfosBeneficiairesCotisationsListDTO.class);
                            log.debug("infosAdhesions11:{}", infosAdhesions.getInfosAdhesionsCotisation());
                            //infos.setAdhesions(infosAdhesions.getInfosAdhesionsCotisation());
                            adhesions = infosAdhesions.getInfosAdhesionsCotisation();
                            log.debug("adhesions", adhesions);
                            for(int i = 0; i<adhesions.size(); i++)
                            {
                                //Assurreur
                                 HttpEntity<StructureDTO> entityStructureAssurreurDTO = new HttpEntity<StructureDTO>(headers);
                                 StructureDTO  assureur = new StructureDTO();
                                ResponseEntity<StructureDTO> responseEntityStructureAssurreurDTO= restTemplate.exchange(this.applicationProperties.getRestUrlAdmin()+"/api/structures/"+ adhesions.get(i).getStructureAffiliationId(),HttpMethod.GET, entityStructureAssurreurDTO,StructureDTO.class);
                                assureur = responseEntityStructureAssurreurDTO.getBody();

                                adhesions.get(i).setStructureAffiliation(assureur.getLibelle());
                            }
                            

                            infos.setAdhesions(adhesions);

                            // // Adhesions Initiative Gratuité
                            // if (adhesions.size()==0) {
                            //     Optional<ClientDTO> clientDTO = clientService.getClientByPersonnePhysique(personne.getId());
                            //     if (clientDTO.isPresent()) {
                            //         HttpEntity<InfosAdhesionsCotisationsListDto> entityInitiativeGratuite = new HttpEntity<InfosAdhesionsCotisationsListDto>(headers);
                            //         ResponseEntity<InfosAdhesionsCotisationsListDto> responseEntityAgentInitiativeGratuite = restTemplate.exchange(
                            //             this.applicationProperties.getRestUrlGestUdam() + "/api/adhesions/initiative-gratuite/ordonnance/"+"?typeBeneficiaireId={typeBeneficiaireId}&prestataireId={prestataireId}",
                            //             HttpMethod.GET,
                            //             entityInitiativeGratuite,
                            //             InfosAdhesionsCotisationsListDto.class,
                            //             clientDTO.get().getTypeBeneficiaireId(),
                            //             prestataireId
                            //         );
                            //         InfosAdhesionsCotisationsListDto infosInitiativeGratuite = responseEntityAgentInitiativeGratuite.getBody();
                            //         log.info("------------------------INFOS INITIATIVE GRATUITE------------------------ {}",">"+infosInitiativeGratuite.getInfosAdhesionsCotisation().size());
                            //         if (infosInitiativeGratuite != null) {
                            //             for (int i=0;i<infosInitiativeGratuite.getInfosAdhesionsCotisation().size();i++) {
                            //                 infosInitiativeGratuite.getInfosAdhesionsCotisation().get(i).setIdAssure(clientDTO.get().getPersonnePhysiqueId());
                            //                 adhesions.add(infosInitiativeGratuite.getInfosAdhesionsCotisation().get(i));
                            //             }
                            //         }

                            //     }
                            // }


                            //DetailsOrdonnance
                            if (infos.getNatureOrdonnance().name() == NATURE_OPERATION_PRESTATION)
                            {
                                //PRESTATION
                                HttpEntity<String> entityString = new HttpEntity<String>(numeroOrdonnance, headers);
                                DetailOrdonnancePrestasListDto infosDetailOrdonnancePrestas = restTemplate.postForObject(this.applicationProperties.getRestUrlSitfac()+"/api/detail-ordonnance-prestas/find", entityString, DetailOrdonnancePrestasListDto.class);
                                infos.setDops(infosDetailOrdonnancePrestas.getDetailOrdonnancePrestas());
                            }
                            else
                            {
                                //MEDICAMENT
                                /* HttpEntity<String> entityString = new HttpEntity<String>(numeroOrdonnance, headers);
                                List<DetailOrdonnanceMedicamentDto> infosDetailOrdonnanceMedics = (List<DetailOrdonnanceMedicamentDto>) restTemplate.postForObject(this.applicationProperties.getRestUrlSitfac()+"/api/detail-ordonnance-medics/find" , entityString, List.class);
                                infos.setDoms(infosDetailOrdonnanceMedics); */

                                HttpEntity<String> entityString = new HttpEntity<String>(numeroOrdonnance, headers);
                                DetailOrdonnanceMedicsListDto infosDetailOrdonnanceMedics = restTemplate.postForObject(this.applicationProperties.getRestUrlSitfac()+"/api/detail-ordonnance-medics/find/infos", entityString, DetailOrdonnanceMedicsListDto.class);
                                infos.setDoms(infosDetailOrdonnanceMedics.getDetailOrdonnanceMedicaments());
                            }

                        }catch(Exception e) {
                            infos =  new InfosTraitementOrdonnanceUdamDTO(); //Personne
                            throw new BadRequestAlertException(e.getMessage(), ENTITY_NAME, "Echec de la récupération des données de l'ordonnance dans UDAM. ");
                        }

                    }catch(Exception e) {
                        infos =  new InfosTraitementOrdonnanceUdamDTO(); //Prestataire
                        throw new BadRequestAlertException( e.getMessage(), ENTITY_NAME,"Echec de la récupération des données de l'ordonnance dans ADMIN. ");
                    }

                }catch(Exception e) {
                    infos =  new InfosTraitementOrdonnanceUdamDTO(); // Ordonnance
                    throw new BadRequestAlertException( e.getMessage(), ENTITY_NAME,"Echec de la récupération des données de l'ordonnance. " );
                }

        }
        else
        {
            throw new BadRequestAlertException("ORDONNANCE_NOT_FOUND", ENTITY_NAME, "Aucune ordonnance n'a été trouvée avec ce numéro.");
        }
        log.debug("REST request to get a InfosOrdonnanceDto ", infos);
        return infos;

    }


     /**
     * PUT  /ordonnances/traite : Updates an existing ordonnance.
     *
     * @param ordonnanceDTO the ordonnanceDTO to update
     * @return the ResponseEntity with status 200 (OK) and with body the updated ordonnanceDTO,
     * or with status 400 (Bad Request) if the ordonnanceDTO is not valid,
     * or with status 500 (Internal Server Error) if the ordonnanceDTO couldn't be updated
     * @throws URISyntaxException if the Location URI syntax is incorrect
     */
    @Transactional
    @PutMapping("/ordonnances-udam/traite")
    public ResponseEntity<OrdonnanceDTO> traiterOrdonnanceUdam(@RequestBody InfosOrdonnanceDto infosOrdonnanceDTO)
            throws URISyntaxException {
        log.debug("REST request to update Ordonnance : {}", infosOrdonnanceDTO);
        this.v_today = Instant.now();
        if (infosOrdonnanceDTO.getNumeroOrdonnance() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        int nbreVente = 0;
        Optional<OrdonnanceDTO> ordonnanceDTO = ordonnanceService.findByNumero(infosOrdonnanceDTO.getNumeroOrdonnance());
        ResponseEntity<OrdonnanceDTO> responseEntityOrdonnance = null;
        if (ordonnanceDTO.isPresent())
        {
            if(ordonnanceDTO.get().getEtat() == EtatOrdonnance.TRAITE) {
                throw new BadRequestAlertException("ORDONNANCE_TRAITEE", ENTITY_NAME, "Cette ordonnance est déjà traitée.");
            }
            Boolean est_traite = true;
            List<DetailFactureIndivPrestaAvecLibelleDto> dfiplsDto = new ArrayList<DetailFactureIndivPrestaAvecLibelleDto>();
            DetailFactureIndivPrestaAvecLibelleDto dfiplDto = new DetailFactureIndivPrestaAvecLibelleDto();
            OrdonnanceTraitementDTO ordonnanceTraitementDTO  = new OrdonnanceTraitementDTO();
            if (infosOrdonnanceDTO.getNatureOrdonnance()==NatureOrdonnance.MEDICAMENT) //MEDICAMENT
            {
                Optional<DetailOrdonnanceMedicDTO> detailOrdonnanceMedicDTO;
                Integer quantiteFournie = 0;
                Integer quantiteFournieNew = 0;
                for (DetailOrdonnanceMedicamentDto ord : infosOrdonnanceDTO.getDoms())
                {
                    quantiteFournie = 0;
                    quantiteFournieNew = 0;
                    detailOrdonnanceMedicDTO = detailOrdonnanceMedicService.findOne(ord.getId());
                    if (detailOrdonnanceMedicDTO.isPresent()) {
                        if (ord.getQuantiteFournie() != null && ord.getQuantiteFournie() >= 0) {
                            nbreVente++;
                            if (detailOrdonnanceMedicDTO.get().getQuantiteFournie() != null) {
                                quantiteFournie = detailOrdonnanceMedicDTO.get().getQuantiteFournie();
                            }
                            if (ord.getQuantiteFournie() != null) {
                                quantiteFournieNew = ord.getQuantiteFournie();
                            }
                            detailOrdonnanceMedicDTO.get().setQuantiteFournie(quantiteFournie+quantiteFournieNew);
                            if (detailOrdonnanceMedicDTO.get().getQuantitePrescrite() != detailOrdonnanceMedicDTO.get().getQuantiteFournie())
                            {
                                est_traite = false;
                            }
                            detailOrdonnanceMedicService.save(detailOrdonnanceMedicDTO.get());
                            dfiplDto = new DetailFactureIndivPrestaAvecLibelleDto();
                            dfiplDto.setMontant(ord.getMontant()*ord.getQuantiteFournie());
                            dfiplDto.setMesure("Unité");
                            dfiplDto.setPartAssureur(ord.getTiersPayant()*ord.getQuantiteFournie());
                            dfiplDto.setPartClient(ord.getTicketModerateur()*ord.getQuantiteFournie());
                            dfiplDto.setPrestation(ord.getMedicament().getNomCommercial());
                            dfiplDto.setQteNbreJour(ord.getQuantiteFournie());
                            dfiplDto.setTauxCouverture(ord.getTauxCouverture().floatValue());
                            dfiplsDto.add(dfiplDto);

                            ordonnanceTraitementDTO = new OrdonnanceTraitementDTO();
                            ordonnanceTraitementDTO.setOrdonnance(ordonnanceDTO.get());
                            ordonnanceTraitementDTO.setPrestataireId(infosOrdonnanceDTO.getUserInfos().getIdStructure());
                            ordonnanceTraitementDTO.setAssureurId(infosOrdonnanceDTO.getFactureIndividuel().getAssureurId());
                            /* ordonnanceTraitementDTO.setPrix(infosOrdonnanceDTO.getMontantTotal());
                            ordonnanceTraitementDTO.setTicketModerateur(ord.getTicketModerateur());
                            ordonnanceTraitementDTO.setTiersPayant(ord.getTiersPayant()); */
                            ordonnanceTraitementDTO.setTaux(ord.getTauxCouverture());
                            ordonnanceTraitementDTO.setPrix(ord.getMontant()*ord.getQuantiteFournie());
                            ordonnanceTraitementDTO.setTiersPayant((ord.getMontant()*ord.getTauxCouverture()*ord.getQuantiteFournie())/100);
                            ordonnanceTraitementDTO.setTicketModerateur(ordonnanceTraitementDTO.getPrix()-ordonnanceTraitementDTO.getTiersPayant());
                            ordonnanceTraitementDTO.setDateTraitement(this.v_today);
                            ordonnanceTraitementDTO.setPrestationMedicamentId(ord.getMedicamentId());
                            ordonnanceTraitementDTO.setQuantiteFournie(Double.parseDouble(ord.getQuantiteFournie().toString()));
                            ordonnanceTraitementDTO.setUserInsertId(infosOrdonnanceDTO.getUserInfos().getId());
                            ordonnanceTraitementService.save(ordonnanceTraitementDTO);

                        } else {
                            if (detailOrdonnanceMedicDTO.get().getQuantitePrescrite() != detailOrdonnanceMedicDTO.get().getQuantiteFournie())
                            {
                                est_traite = false;
                            }
                        }

                    } else {
                        throw new BadRequestAlertException("ORDONNANCE_INCOHERENCE", ENTITY_NAME, "Incohérence dans la saisie des données.");
                    }
                }
            }
            else // PRESTATION
            {
                Optional<DetailOrdonnancePrestaDTO> detailOrdonnancePrestaDTO;
                Integer quantiteFournie = 0;
                Integer quantiteFournieNew = 0;
                for (DetailOrdonnancePrestaDTO ord : infosOrdonnanceDTO.getDops())
                {
                    quantiteFournie = 0;
                    quantiteFournieNew = 0;
                    detailOrdonnancePrestaDTO = detailOrdonnancePrestaService.findOne(ord.getId());
                    if (detailOrdonnancePrestaDTO.isPresent()) {
                        if (ord.getQuantiteFournie() != null && ord.getQuantiteFournie() > 0) {
                            nbreVente++;
                            if (detailOrdonnancePrestaDTO.get().getQuantiteFournie() != null) {
                                quantiteFournie = detailOrdonnancePrestaDTO.get().getQuantiteFournie();
                            }
                            if (ord.getQuantiteFournie() != null) {
                                quantiteFournieNew = ord.getQuantiteFournie();
                            }
                            detailOrdonnancePrestaDTO.get().setQuantiteFournie(quantiteFournie+quantiteFournieNew);
                            if (detailOrdonnancePrestaDTO.get().getQuantitePrescrite() != detailOrdonnancePrestaDTO.get().getQuantiteFournie())
                            {
                                est_traite = false;
                            }
                            detailOrdonnancePrestaService.save(detailOrdonnancePrestaDTO.get());

                            dfiplDto = new DetailFactureIndivPrestaAvecLibelleDto();
                            dfiplDto.setMontant(ord.getMontant());
                            dfiplDto.setMesure("Unité");
                            // dfiplDto.setPartAssureur();
                            // dfiplDto.setPartClient();
                            dfiplDto.setPrestation(ord.getPrestation().getLibelle());
                            dfiplDto.setQteNbreJour(ord.getQuantiteFournie());
                            //dfiplDto.setTauxCouverture(ord.);
                            dfiplsDto.add(dfiplDto);

                            ordonnanceTraitementDTO = new OrdonnanceTraitementDTO();
                            ordonnanceTraitementDTO.setOrdonnance(ordonnanceDTO.get());
                            ordonnanceTraitementDTO.setPrestataireId(infosOrdonnanceDTO.getUserInfos().getIdStructure());
                            ordonnanceTraitementDTO.setAssureurId(infosOrdonnanceDTO.getFactureIndividuel().getAssureurId());
                            ordonnanceTraitementDTO.setTaux(ord.getTauxCouverture());
                            ordonnanceTraitementDTO.setPrix(ord.getMontant()*ord.getQuantiteFournie());
                            ordonnanceTraitementDTO.setTiersPayant((ord.getMontant()*ord.getTauxCouverture()*ord.getQuantiteFournie())/100);
                            ordonnanceTraitementDTO.setTicketModerateur(ordonnanceTraitementDTO.getPrix()-ordonnanceTraitementDTO.getTiersPayant());

                            ordonnanceTraitementDTO.setDateTraitement(this.v_today);
                            ordonnanceTraitementDTO.setPrestationMedicamentId(ord.getPrestationId());
                            ordonnanceTraitementDTO.setQuantiteFournie(Double.parseDouble(ord.getQuantiteFournie().toString()));
                            ordonnanceTraitementDTO.setUserInsertId(infosOrdonnanceDTO.getUserInfos().getId());
                            ordonnanceTraitementService.save(ordonnanceTraitementDTO);
                        }  else {
                            if (detailOrdonnancePrestaDTO.get().getQuantitePrescrite() != detailOrdonnancePrestaDTO.get().getQuantiteFournie())
                            {
                                est_traite = false;
                            }
                        }

                    } else {
                        throw new BadRequestAlertException("ORDONNANCE_INCOHERENCE", ENTITY_NAME, "Incohérence dans la saisie des données.");
                    }

                }
            }

            if (nbreVente == 0) {
                if (infosOrdonnanceDTO.getNatureOrdonnance()==NatureOrdonnance.MEDICAMENT) {
                    throw new BadRequestAlertException("MEDICAMENT_QUANTITE_FOURNIE", ENTITY_NAME, "Vous devez au moins fournir une quantité pour un médicament.");
                } else {
                    throw new BadRequestAlertException("PRESTATION_QUANTITE_FOURNIE", ENTITY_NAME, "Vous devez au moins fournir une quantité pour une prestation.");
                }

            }

            if (est_traite)
            {
                ordonnanceDTO.get().setEtat(EtatOrdonnance.TRAITE);
            }
            else
            {
                ordonnanceDTO.get().setEtat(EtatOrdonnance.ENCOURS);
            }

            ordonnanceDTO.get().setUserUpdateId(infosOrdonnanceDTO.getUserInfos().getId());
            ordonnanceDTO.get().setDateLastUpdate(this.v_today);
            OrdonnanceDTO result = ordonnanceService.save(ordonnanceDTO.get());



            SimpleDateFormat formater = null;
            Date aujourdhui = new Date();
            formater = new SimpleDateFormat("yyyy'-'MM'SD'dd'F'hhmmss");

            Instant currentDate = Instant.now();
            DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("dd-MM-yy").withZone(ZoneId.systemDefault());
            FactureIndividuelDTO factureIndividuelDTO = new FactureIndividuelDTO();

            RestTemplate restTemplate = new RestTemplate();
            HttpHeaders headers = new HttpHeaders();
            String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.add(AUTHORIZATION_HEADER, bearerToken);

            // Recherche du prestataire en fonction de l'id de la structure
            HttpEntity<StructureDTO> entityStructureDTO = new HttpEntity<StructureDTO>(headers);
            PrestataireDTO prestataire = new PrestataireDTO();
            ResponseEntity<PrestataireDTO> responseEntityPrestataire = restTemplate.exchange(
                    this.applicationProperties.getRestUrlAdmin() + "/api/prestataires/structure/"
                            + infosOrdonnanceDTO.getFactureIndividuel().getPrestataireId(),
                    HttpMethod.GET, entityStructureDTO, PrestataireDTO.class);
            prestataire = responseEntityPrestataire.getBody();
            if (prestataire == null) {
                throw new BadRequestAlertException("PRESTATAIRE_INTROUVABLE", ENTITY_NAME, "Prestataire introuvable!");
            }
            infosOrdonnanceDTO.getFactureIndividuel().setPrestataireId(prestataire.getId());

            // Recherche de l'assureur en fonction de l'id de la structure
            MutuelleDTO mutuelle = new MutuelleDTO();
            log.debug("AssureurId===========> : {}", "========>"+infosOrdonnanceDTO.getFactureIndividuel().getAssureurId());
            ResponseEntity<MutuelleDTO> responseEntityMutuelle = restTemplate.exchange(
                    this.applicationProperties.getRestUrlAdmin() + "/api/mutuelles/structure/"
                            + infosOrdonnanceDTO.getFactureIndividuel().getAssureurId(),
                    HttpMethod.GET, entityStructureDTO, MutuelleDTO.class);
            mutuelle = responseEntityMutuelle.getBody();
            if (mutuelle == null) {
                throw new BadRequestAlertException("ASSUREUR_INTROUVABLE", ENTITY_NAME, "Assureur introuvable!");
            }
            infosOrdonnanceDTO.getFactureIndividuel().setAssureurId(mutuelle.getId());

            infosOrdonnanceDTO.getFactureIndividuel().setNumero(formater.format(aujourdhui));
            infosOrdonnanceDTO.getFactureIndividuel().setInsertDate(currentDate);
            infosOrdonnanceDTO.getFactureIndividuel().setEtat(EtatFactureIndiv.GENERE);
            infosOrdonnanceDTO.getFactureIndividuel().setProvenance("UDAM");
            if (infosOrdonnanceDTO.getNatureOrdonnance()==NatureOrdonnance.MEDICAMENT) {
                infosOrdonnanceDTO.getFactureIndividuel().setNatureFacture(NatureFacture.MEDICAMENT);
            } else {
                infosOrdonnanceDTO.getFactureIndividuel().setNatureFacture(NatureFacture.PRESTATION);
            }
            infosOrdonnanceDTO.getFactureIndividuel().setInsertUserId(infosOrdonnanceDTO.getUserInfos().getId());
            // Mise à jour de la facture pour la génération du reçu
            try {
                String dateNaissance = "";
                if (infosOrdonnanceDTO.getDateNaissance() != null && !infosOrdonnanceDTO.getDateNaissance().equals("")) {
                    dateNaissance = infosOrdonnanceDTO.getDateNaissance()
                    .format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));
                }
                String periodeCotisation = "";
                if (infosOrdonnanceDTO.getAdhesion().getDateDebutCotisation() != null && !infosOrdonnanceDTO.getAdhesion().getDateDebutCotisation().equals("")) {
                    periodeCotisation = infosOrdonnanceDTO.getAdhesion().getDateDebutCotisation().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))+" - "+ infosOrdonnanceDTO.getAdhesion().getDateFinCotisation().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
                }
                if(infosOrdonnanceDTO.getFactureIndividuel().getServiceTraitant() == null) {
                    infosOrdonnanceDTO.getFactureIndividuel().setServiceTraitant("");
                }
                FactureIndivPdfDTO fipDTO = new FactureIndivPdfDTO(
                formater.format(aujourdhui),
                DATE_TIME_FORMATTER.format(currentDate),
                "" + infosOrdonnanceDTO.getFactureIndividuel().getServiceTraitant(),
                "",
                // infos Etat CIvil Assure
                "" + infosOrdonnanceDTO.getFactureIndividuel().getTypePiece(),
                "" + infosOrdonnanceDTO.getFactureIndividuel().getNimeroPiece(),
                "" + infosOrdonnanceDTO.getNom(),
                "" + infosOrdonnanceDTO.getPrenom(),
                "" + dateNaissance,
                "" + infosOrdonnanceDTO.getLieuNaissance(),
                "" + infosOrdonnanceDTO.getGenre(),
                "" + infosOrdonnanceDTO.getAdresse(),
                "" + infosOrdonnanceDTO.getTelephone(),
                // infos Assure
                "" + infosOrdonnanceDTO.getImmatriculation(),
                "" + infosOrdonnanceDTO.getCodeAssure(),
                "" + infosOrdonnanceDTO.getImmatriculation(),
                "" + infosOrdonnanceDTO.getAdhesion().getRegime(),
                "" + infosOrdonnanceDTO.getAdhesion().getStructureAffiliation(),
                "" + infosOrdonnanceDTO.getAdhesion().getTypeBeneficiaire(),
                "" + periodeCotisation,
                // infos Accompagnant
                "" + infosOrdonnanceDTO.getFactureIndividuel().getAccompagnantNom(),
                "" + infosOrdonnanceDTO.getFactureIndividuel().getAccompagnantPrenom(),
                "" + infosOrdonnanceDTO.getFactureIndividuel().getAccompagnantTel(),
                // Infos Point de prestatation
                "" + infosOrdonnanceDTO.getUserInfos().getCodeStructure(),
                "" + infosOrdonnanceDTO.getUserInfos().getLibelleStructure(),
                // infos prestation
                dfiplsDto,
                // Infos Montant
                infosOrdonnanceDTO.getFactureIndividuel().getMontant(),
                infosOrdonnanceDTO.getFactureIndividuel().getTiersPayant(),
                infosOrdonnanceDTO.getFactureIndividuel().getTicketModerateur(),
                infosOrdonnanceDTO.getUserInfos().getFirstName() + " " + infosOrdonnanceDTO.getUserInfos().getLastName());
                ObjectMapper mapper = new ObjectMapper();
                // mapper.disable(JsonParser.Feature.ALLOW_UNQUOTED_FIELD_NAMES);
                DataOjectDto doDTO = new DataOjectDto(fipDTO, "");
                infosOrdonnanceDTO.getFactureIndividuel().setDataObject(mapper.writerWithDefaultPrettyPrinter().writeValueAsString(doDTO));
            } catch (Exception e) {
                throw new BadRequestAlertException("ERREUR_PDF", ENTITY_NAME, "Erreur enregistrement les informations du pdf de la facture.");
            }
            factureIndividuelDTO = factureIndividuelService.save(infosOrdonnanceDTO.getFactureIndividuel());

            if (infosOrdonnanceDTO.getNatureOrdonnance()==NatureOrdonnance.PRESTATION) //PRESTATION
            {
                DetailFactureIndivPrestaDTO detailFactureIndivPrestaDTO = new DetailFactureIndivPrestaDTO();
                for (DetailOrdonnancePrestaDTO ord : infosOrdonnanceDTO.getDops())
                {
                    detailFactureIndivPrestaDTO = new DetailFactureIndivPrestaDTO();
                    detailFactureIndivPrestaDTO.setMesure("UNITE");
                    detailFactureIndivPrestaDTO.setFactureIndividuel(factureIndividuelDTO);
                    detailFactureIndivPrestaDTO.setTauxCouverture(Math.round(ord.getTauxCouverture()));
                    detailFactureIndivPrestaDTO.setMontant(ord.getMontant());
                    detailFactureIndivPrestaDTO.setPrestationId(ord.getPrestationId());
                    detailFactureIndivPrestaDTO.setQuantite(ord.getQuantiteFournie());
                    detailFactureIndivPrestaService.save(detailFactureIndivPrestaDTO);
                }


            }

            DetailOrdonnanceDTO detailOrdonnanceDTO = new DetailOrdonnanceDTO();
            detailOrdonnanceDTO.setFactureIndividuel(factureIndividuelDTO);
            detailOrdonnanceDTO.setOrdonnance(result);
            detailOrdonnanceService.save(detailOrdonnanceDTO);

            responseEntityOrdonnance = ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(ENTITY_NAME, ordonnanceDTO.get().getId().toString()))
            .body(result);
        }


        return responseEntityOrdonnance;
    }

    // ******************************** Facturation UDAM  ***************************************** //
}
