package sn.cmu.sitfac.web.rest;

import sn.cmu.sitfac.config.ApplicationProperties;
import sn.cmu.sitfac.service.RendezVousService;
import sn.cmu.sitfac.web.rest.errors.BadRequestAlertException;
import sn.cmu.sitfac.web.rest.util.HeaderUtil;
import sn.cmu.sitfac.web.rest.util.PaginationUtil;
import sn.cmu.sitfac.service.dto.CredentielDto;
import sn.cmu.sitfac.service.dto.InfoApiSamaDto;
import sn.cmu.sitfac.service.dto.OauthDto;
import sn.cmu.sitfac.service.dto.RendezVousDTO;
import sn.cmu.sitfac.service.dto.ResponseDto;
import sn.cmu.sitfac.service.dto.UpdateRendezVousDto;
import io.github.jhipster.web.util.ResponseUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.net.URISyntaxException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import javax.servlet.http.HttpServletRequest;

/**
 * REST controller for managing RendezVous.
 */
@RestController
@RequestMapping("/api")
public class RendezVousResource {

    private final Logger log = LoggerFactory.getLogger(RendezVousResource.class);

    private static final String ENTITY_NAME = "sitfacRendezVous";

    private final RendezVousService rendezVousService;

    RestTemplate restTemplate = new RestTemplate();
    HttpHeaders headers = new HttpHeaders();

    @Autowired
    private HttpServletRequest request;

    @Autowired
    private ApplicationProperties applicationProperties;

    public static final String AUTHORIZATION_HEADER = "Authorization";

    public RendezVousResource(RendezVousService rendezVousService) {
        this.rendezVousService = rendezVousService;
    }

    /**
     * POST  /rendez-vous : Create a new rendezVous.
     *
     * @param rendezVousDTO the rendezVousDTO to create
     * @return the ResponseEntity with status 201 (Created) and with body the new rendezVousDTO, or with status 400 (Bad Request) if the rendezVous has already an ID
     * @throws URISyntaxException if the Location URI syntax is incorrect
     */
    @PostMapping("/rendez-vous")
    public ResponseDto<RendezVousDTO> createRendezVous(@RequestBody RendezVousDTO rendezVousDTO) throws URISyntaxException {
        log.debug("REST request to save RendezVous : {}", rendezVousDTO);
        ResponseDto<RendezVousDTO> response = new ResponseDto<RendezVousDTO>();
        response.setData(rendezVousDTO);
        response.setMsg("");
        DateFormat dateFormat = new SimpleDateFormat("hh:mm"); 
        if (rendezVousDTO.getId() != null) {
            response.setStatus(false);
            response.setData(null);
            response.setMsg("Echec ajout rendez-vous, données invalides.");
        }
        if (response.getMsg().equals("") && (rendezVousDTO.getServiceCode() == null || rendezVousDTO.getServiceCode().trim().equalsIgnoreCase(""))) {
            response.setStatus(false);
            response.setData(null);
            response.setMsg("Le service est obligatoire.");
        }
        if (response.getMsg().equals("") && (rendezVousDTO.getPreferredMoment() == null || rendezVousDTO.getPreferredMoment().trim().equalsIgnoreCase(""))) {
            response.setStatus(false);
            response.setData(null);
            response.setMsg("Le moment est obligatoire.");
        }
        // Vérification heure début
        try {
            if (response.getMsg().equals("") && (rendezVousDTO.getStartTime() == null || rendezVousDTO.getStartTime().trim().equalsIgnoreCase(""))) {
                response.setStatus(false);
                response.setData(null);
                response.setMsg("L'heure de début est obligatoire.");
            }
            if (response.getMsg().equals("")) {
                Date heureDebut = dateFormat.parse(rendezVousDTO.getStartTime());
                rendezVousDTO.setStartTime(dateFormat.format(heureDebut));
            }
            
        } catch(Exception e) {
            response.setStatus(false);
            response.setData(null);
            response.setMsg("Le format de l'heure de début est : 'HH:MM'.");
        }
        // Vérification heure fin
        try {
            if (response.getMsg().equals("") && (rendezVousDTO.getFinishTime() == null || rendezVousDTO.getFinishTime().trim().equalsIgnoreCase(""))) {
                response.setStatus(false);
                response.setData(null);
                response.setMsg("L'heure de fin est obligatoire.");
            }
            if (response.getMsg().equals("")) {
                Date heureDebut = dateFormat.parse(rendezVousDTO.getFinishTime());
                rendezVousDTO.setFinishTime(dateFormat.format(heureDebut));
            }
            
        } catch(Exception e) {
            response.setStatus(false);
            response.setData(null);
            response.setMsg("Le format l'heure de fin est : 'HH:MM'.");
        }
        if (response.getMsg().equals("") && (rendezVousDTO.getSpecialityCode() == null || rendezVousDTO.getSpecialityCode().trim().equalsIgnoreCase(""))) {
            response.setStatus(false);
            response.setData(null);
            response.setMsg("La spécialité est obligatoire.");
        }
        if (response.getMsg().equals("") && rendezVousDTO.getPreferredDay() == null) {
            response.setStatus(false);
            response.setData(null);
            response.setMsg("La date du rendez-vous est obligatoire.");
        }
        
        if (response.getMsg().equals("") && rendezVousDTO.getPreferredDay().isBefore(LocalDate.now())) {
            response.setStatus(false);
            response.setData(null);
            response.setMsg("La date du rendez-vous ne peut être antérieure à la date du jour.");
        }

        if (response.getMsg().equals("") && (rendezVousDTO.getRecipientCode() == null || rendezVousDTO.getRecipientCode().trim().equalsIgnoreCase(""))) {
            response.setStatus(false);
            response.setData(null);
            response.setMsg("Le code du point de prestation est obligatoire.");
        }

        if (response.getMsg().equals("") && (rendezVousDTO.getInsuredCode() == null || rendezVousDTO.getInsuredCode().trim().equalsIgnoreCase(""))) {
            response.setStatus(false);
            response.setData(null);
            response.setMsg("Le code de l'assureur est obligatoire.");
        }

        if (response.getMsg().equals("") && (rendezVousDTO.getBeneficiaireCode() == null || rendezVousDTO.getBeneficiaireCode().trim().equalsIgnoreCase(""))) {
            response.setStatus(false);
            response.setData(null);
            response.setMsg("Le code du bénéficiaire est obligatoire.");
        }
        
        if (response.getMsg().equals("")) {
            // Vérification code bénéficiaire, code assureur, code prestataire
            String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
            RestTemplate restTemplate = new RestTemplate();
            HttpHeaders headers = new HttpHeaders();
            headers.set("Accept", "application/json");
            headers.add(AUTHORIZATION_HEADER, bearerToken);

            HttpEntity<ResponseDto<RendezVousDTO>> entityVerif = new HttpEntity<ResponseDto<RendezVousDTO>>(response, headers);
            response = restTemplate.postForObject(this.applicationProperties.getRestUrlGestam()+"/api/adhesions/verif-infos-rendez-vous",  entityVerif, ResponseDto.class);
        
            if(response.isStatus()) {
                rendezVousDTO.setStatus(2);
                RendezVousDTO result = rendezVousService.save(rendezVousDTO);
                if (result.getId() != null) {
                    response.setData( result);
                    response.getData().setStatus(2);
                    response.getData().setCode(""+result.getId());
                    response.setStatus(true);
                    response.setMsg("Ajout rendez-vous effectué avec succès.");
                } else {
                    response.setData(null); 
                    response.setStatus(false);
                    response.setMsg("Echec ajout rendez-vous.");
                }
            } else {
                response.setData(null); 
                response.setStatus(false);
            }
        }
        

        
        return response;
    }

    /**
     * PUT  /rendez-vous : Updates an existing rendezVous.
     *
     * @param rendezVousDTO the rendezVousDTO to update
     * @return the ResponseEntity with status 200 (OK) and with body the updated rendezVousDTO,
     * or with status 400 (Bad Request) if the rendezVousDTO is not valid,
     * or with status 500 (Internal Server Error) if the rendezVousDTO couldn't be updated
     * @throws URISyntaxException if the Location URI syntax is incorrect
     */
    @PutMapping("/rendez-vous")
    public ResponseEntity<RendezVousDTO> updateRendezVous(@RequestBody RendezVousDTO rendezVousDTO) throws URISyntaxException {
        log.debug("REST request to update RendezVous : {}", rendezVousDTO);
        if (rendezVousDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        RendezVousDTO result = rendezVousService.save(rendezVousDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(ENTITY_NAME, rendezVousDTO.getId().toString()))
            .body(result);
    }

    /**
     * PUT  /rendez-vous/update-etat : Updates an existing rendezVous.
     *
     * @param rendezVousDTO the rendezVousDTO to update
     * @return the ResponseEntity with status 200 (OK) and with body the updated rendezVousDTO,
     * or with status 400 (Bad Request) if the rendezVousDTO is not valid,
     * or with status 500 (Internal Server Error) if the rendezVousDTO couldn't be updated
     * @throws URISyntaxException if the Location URI syntax is incorrect
     */
    @PutMapping("/rendez-vous/update-etat")
    public ResponseDto<RendezVousDTO> updateEtatRendezVous(@RequestBody RendezVousDTO rendezVousDTO) throws URISyntaxException {
        log.debug("REST request to update RendezVous : {}", rendezVousDTO);
        ResponseDto<RendezVousDTO> response = new ResponseDto<RendezVousDTO>();
        if (rendezVousDTO.getId() == null) {
            //throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
            response.setMsg("Rendez-vous introuvable, le champ id ne peut être nul.");
            response.setStatus(false);
        }
        Optional<RendezVousDTO> optionalRv = rendezVousService.findOne(rendezVousDTO.getId());
        if (optionalRv.isPresent()) {
            if (rendezVousDTO.getStatus()==0 || rendezVousDTO.getStatus()==1) {
                if (rendezVousDTO.getStatus()==optionalRv.get().getStatus()) {
                    response.setStatus(false);
                    if (rendezVousDTO.getStatus()==0) {
                        response.setMsg("Rendez-vous déjà rejeté.");
                    } else if (rendezVousDTO.getStatus()==1) {
                        response.setMsg("Rendez-vous déjà confirmé.");
                    }
               } else {
                    RendezVousDTO result = rendezVousService.save(rendezVousDTO);
                    response.setData(result);
                    response.setStatus(true);
                    if (rendezVousDTO.getStatus()==0) {
                        response.setMsg("Rendez-vous rejeté avec succès.");
                    } else if (rendezVousDTO.getStatus()==1) {
                        response.setMsg("Rendez-vous confirmé  avec succès.");
                    }
                    RestTemplate restTemplate = new RestTemplate();
                    HttpHeaders headers = new HttpHeaders();
                    String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
                    log.info("TOKEN TOKEN ------------------------ : {}", bearerToken);
                    
                    headers.setContentType(MediaType.APPLICATION_JSON);        
                    headers.add(AUTHORIZATION_HEADER, bearerToken);
                    HttpEntity entity = new HttpEntity(headers);

                    UriComponentsBuilder builder = UriComponentsBuilder.fromHttpUrl(this.applicationProperties.getRestUrlAdmin()+"/api/table-valeurs/credentiels-api-sama");
                
                    HttpEntity<InfoApiSamaDto> responseEntityInfosApi = restTemplate.exchange(
                        builder.toUriString(), 
                        HttpMethod.GET, 
                        entity, 
                        InfoApiSamaDto.class);
                    InfoApiSamaDto infoApiSamaDto = responseEntityInfosApi.getBody();
                        
                    headers = new HttpHeaders();
                    headers.setContentType(MediaType.APPLICATION_JSON);
                    HttpEntity<CredentielDto> entityCredentielDto = new HttpEntity<CredentielDto>(infoApiSamaDto.getCredentiel(), headers);
        
                    OauthDto oauthDto = restTemplate.postForObject(infoApiSamaDto.getUrl()+"/oauth/token", entityCredentielDto, OauthDto.class);
                    if (oauthDto != null) {
                        // log.info("Token API SAMA ------------------------ : {}", "============>"+oauthDto.getAccess_token());
                        // Mise à jour de la table Rendez-vous côté SAMA
                        headers = new HttpHeaders();
                        headers.setContentType(MediaType.APPLICATION_JSON);
                        headers.add(AUTHORIZATION_HEADER, "Bearer "+oauthDto.getAccess_token());
                        UpdateRendezVousDto updateRendezVousDto = new UpdateRendezVousDto();
                        updateRendezVousDto.setStatus(rendezVousDTO.getStatus());
                        HttpEntity<UpdateRendezVousDto> entityUpdateRendezVousDto = new HttpEntity<UpdateRendezVousDto>(updateRendezVousDto, headers);
                        try {
                            restTemplate.postForObject(infoApiSamaDto.getUrl()+"/appointments/"+rendezVousDTO.getId(), entityUpdateRendezVousDto, String.class);
                        } catch(Exception e) {
                            // Echec Mise à jour API SAMA
                            log.info("Echec Mise à jour API SAMA ------------------------ : {}", "============>"+oauthDto.getAccess_token());
                        }
                        
                        
                    }
                }
                
            
            } else {
                response.setStatus(false);
                response.setMsg("Le champ status est invalide, 1 pour confirmer et 0 pour rejeter.");
            }
        } else {
            response.setMsg("Rendez-vous introuvable.");
        }
        return response;
    }

    /**
     * GET  /rendez-vous : get all the rendezVous.
     *
     * @param pageable the pagination information
     * @return the ResponseEntity with status 200 (OK) and the list of rendezVous in body
     */
    @GetMapping("/rendez-vous")
    public ResponseEntity<List<RendezVousDTO>> getAllRendezVous(Pageable pageable) {
        log.debug("REST request to get a page of RendezVous");
        Page<RendezVousDTO> page = rendezVousService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(page, "/api/rendez-vous");
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * GET  /rendez-vous/:id : get the "id" rendezVous.
     *
     * @param id the id of the rendezVousDTO to retrieve
     * @return the ResponseEntity with status 200 (OK) and with body the rendezVousDTO, or with status 404 (Not Found)
     */
    @GetMapping("/rendez-vous/{id}")
    public ResponseEntity<RendezVousDTO> getRendezVous(@PathVariable Long id) {
        log.debug("REST request to get RendezVous : {}", id);
        Optional<RendezVousDTO> rendezVousDTO = rendezVousService.findOne(id);
        return ResponseUtil.wrapOrNotFound(rendezVousDTO);
    }

    /**
     * DELETE  /rendez-vous/:id : delete the "id" rendezVous.
     *
     * @param id the id of the rendezVousDTO to delete
     * @return the ResponseEntity with status 200 (OK)
     */
    @DeleteMapping("/rendez-vous/{id}")
    public ResponseEntity<Void> deleteRendezVous(@PathVariable Long id) {
        log.debug("REST request to delete RendezVous : {}", id);
        rendezVousService.delete(id);
        return ResponseEntity.ok().headers(HeaderUtil.createEntityDeletionAlert(ENTITY_NAME, id.toString())).build();
    }

    /**
     * GET  /rendez-vous/structure/mot-cles : get the rendezVous.
     *
     * @param pageable the pagination information
     * @return the ResponseEntity with status 200 (OK) and the list of rendezVous in body
     */
    @GetMapping("/rendez-vous/structure/mot-cles")
    public ResponseEntity<List<RendezVousDTO>> getRendezVousByCOdeStructure(
    String codeStructure, 
    String motCles, 
    String dateDebut,
    String dateFin,
    Pageable pageable) {
        dateDebut = dateDebut.trim();
        dateFin = dateFin.trim();

        LocalDate aujourdhui=LocalDate.now();

        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        if (dateDebut.equals("")) {
            dateDebut = aujourdhui.format(dateTimeFormatter);
        }

        if (dateFin.equals("")) {
            dateFin = aujourdhui.format(dateTimeFormatter);
        }
        
 
        LocalDate dateDebutRv = LocalDate.parse(dateDebut, dateTimeFormatter);
        LocalDate dateFinRv = LocalDate.parse(dateFin, dateTimeFormatter);

       

        log.debug("REST request to get a page of RendezVous By COde Structure : {}-{}-{}-{}", codeStructure, motCles, dateDebut, dateFin);
        Page<RendezVousDTO> page = rendezVousService.findByCOdeStructure(codeStructure,!motCles.equals("") ? motCles : null,dateDebutRv,dateFinRv,pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(page, "/api/rendez-vous/structure/mot-cles");
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * GET  /rendez-vous/beneficiaire : get the rendezVous.
     *
     * @param codeBeneficiaire
     * @return the list of rendezVous in body
     */
    @GetMapping("/rendez-vous/beneficiaire")
    public List<RendezVousDTO> getRendezVousByCodeBeneficiaire(@RequestParam(value = "codeBeneficiaire") String codeBeneficiaire) {

        log.debug("REST request to get a page of RendezVous By codeBeneficiaire : {}", codeBeneficiaire);
        List<RendezVousDTO> rendezVousDTOs = rendezVousService.findByCodeBeneficiaire(codeBeneficiaire);
        return rendezVousDTOs;
    }
    private Instant formatDate (String date, String format) {
        try {
            return  new SimpleDateFormat(format).parse(date).toInstant();
        } catch (ParseException e) {
            return null;
        }
    }
}
