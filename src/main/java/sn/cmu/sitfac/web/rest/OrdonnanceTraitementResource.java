package sn.cmu.sitfac.web.rest;

import sn.cmu.sitfac.config.ApplicationProperties;
import sn.cmu.sitfac.service.OrdonnanceTraitementService;
import sn.cmu.sitfac.web.rest.errors.BadRequestAlertException;
import sn.cmu.sitfac.web.rest.util.HeaderUtil;
import sn.cmu.sitfac.web.rest.util.PaginationUtil;
import sn.cmu.sitfac.service.dto.CriteresRechercheFactureIndivDto;
import sn.cmu.sitfac.service.dto.InfosAssureRechercheFactureIndivDto;
import sn.cmu.sitfac.service.dto.MedicamentsIDDto;
import sn.cmu.sitfac.service.dto.MedicamentsListDto;
import sn.cmu.sitfac.service.dto.MontantTotalSuiviActesFactureIndivDto;
import sn.cmu.sitfac.service.dto.MontantsTotauxFactureIndivDto;
import sn.cmu.sitfac.service.dto.MutuelleDTO;
import sn.cmu.sitfac.service.dto.OrdonnanceTraitementDTO;
import sn.cmu.sitfac.service.dto.PrestataireDTO;
import sn.cmu.sitfac.service.dto.StructureDTO;
import sn.cmu.sitfac.service.dto.SuiviActesFactureIndivDto;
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
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;
import org.springframework.http.MediaType;

import java.net.URI;
import java.net.URISyntaxException;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import javax.servlet.http.HttpServletRequest;

import java.text.ParseException;
import java.text.SimpleDateFormat;

/**
 * REST controller for managing OrdonnanceTraitement.
 */
@RestController
@RequestMapping("/api")
public class OrdonnanceTraitementResource {

    private final Logger log = LoggerFactory.getLogger(OrdonnanceTraitementResource.class);

    private static final String ENTITY_NAME = "sitfacOrdonnanceTraitement";

    private final OrdonnanceTraitementService ordonnanceTraitementService;

    public static final String AUTHORIZATION_HEADER = "Authorization";

    @Autowired
    private HttpServletRequest request; 

    @Autowired
    ApplicationProperties applicationProperties;

    public OrdonnanceTraitementResource(OrdonnanceTraitementService ordonnanceTraitementService) {
        this.ordonnanceTraitementService = ordonnanceTraitementService;
    }

    /**
     * POST  /ordonnance-traitements : Create a new ordonnanceTraitement.
     *
     * @param ordonnanceTraitementDTO the ordonnanceTraitementDTO to create
     * @return the ResponseEntity with status 201 (Created) and with body the new ordonnanceTraitementDTO, or with status 400 (Bad Request) if the ordonnanceTraitement has already an ID
     * @throws URISyntaxException if the Location URI syntax is incorrect
     */
    @PostMapping("/ordonnance-traitements")
    public ResponseEntity<OrdonnanceTraitementDTO> createOrdonnanceTraitement(@RequestBody OrdonnanceTraitementDTO ordonnanceTraitementDTO) throws URISyntaxException {
        log.debug("REST request to save OrdonnanceTraitement : {}", ordonnanceTraitementDTO);
        if (ordonnanceTraitementDTO.getId() != null) {
            throw new BadRequestAlertException("A new ordonnanceTraitement cannot already have an ID", ENTITY_NAME, "idexists");
        }
        OrdonnanceTraitementDTO result = ordonnanceTraitementService.save(ordonnanceTraitementDTO);
        return ResponseEntity.created(new URI("/api/ordonnance-traitements/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(ENTITY_NAME, result.getId().toString()))
            .body(result);
    }

    /**
     * PUT  /ordonnance-traitements : Updates an existing ordonnanceTraitement.
     *
     * @param ordonnanceTraitementDTO the ordonnanceTraitementDTO to update
     * @return the ResponseEntity with status 200 (OK) and with body the updated ordonnanceTraitementDTO,
     * or with status 400 (Bad Request) if the ordonnanceTraitementDTO is not valid,
     * or with status 500 (Internal Server Error) if the ordonnanceTraitementDTO couldn't be updated
     * @throws URISyntaxException if the Location URI syntax is incorrect
     */
    @PutMapping("/ordonnance-traitements")
    public ResponseEntity<OrdonnanceTraitementDTO> updateOrdonnanceTraitement(@RequestBody OrdonnanceTraitementDTO ordonnanceTraitementDTO) throws URISyntaxException {
        log.debug("REST request to update OrdonnanceTraitement : {}", ordonnanceTraitementDTO);
        if (ordonnanceTraitementDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        OrdonnanceTraitementDTO result = ordonnanceTraitementService.save(ordonnanceTraitementDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(ENTITY_NAME, ordonnanceTraitementDTO.getId().toString()))
            .body(result);
    }

    /**
     * GET  /ordonnance-traitements : get all the ordonnanceTraitements.
     *
     * @param pageable the pagination information
     * @return the ResponseEntity with status 200 (OK) and the list of ordonnanceTraitements in body
     */
    @GetMapping("/ordonnance-traitements")
    public ResponseEntity<List<OrdonnanceTraitementDTO>> getAllOrdonnanceTraitements(Pageable pageable) {
        log.debug("REST request to get a page of OrdonnanceTraitements");
        Page<OrdonnanceTraitementDTO> page = ordonnanceTraitementService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(page, "/api/ordonnance-traitements");
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * GET  /ordonnance-traitements/ordonnance : get all the ordonnanceTraitements by ordonnance_id.
     *
     * @param pageable the pagination information
     * @return the ResponseEntity with status 200 (OK) and the list of ordonnanceTraitements in body
     */
    @GetMapping("/ordonnance-traitements/ordonnance")
    public ResponseEntity<List<OrdonnanceTraitementDTO>> getAllOrdonnanceTraitementsByOrdonnanceId(Long ordonnanceId,Pageable pageable) {
        log.debug("REST request to get a page of OrdonnanceTraitements");
        Page<OrdonnanceTraitementDTO> page = ordonnanceTraitementService.findAllByOrdonnanceId(ordonnanceId,pageable);

        // RECUPERER LES STRUCTURES CORRESPONDANTES
        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add(AUTHORIZATION_HEADER, bearerToken);
        HttpEntity<PrestataireDTO> requestEntityPrestataire = new HttpEntity<>(headers);
        for (OrdonnanceTraitementDTO ordonnanceTraitementDTO : page.getContent()) {
            PrestataireDTO prestataire = new PrestataireDTO();
            ResponseEntity<PrestataireDTO> responseEntityPrestataire = restTemplate.exchange(
                            applicationProperties.getRestUrlAdmin() + "/api/prestataires/structure/"
                                            + ordonnanceTraitementDTO.getPrestataireId(),
                            HttpMethod.GET, requestEntityPrestataire, PrestataireDTO.class);
            prestataire = responseEntityPrestataire.getBody();
            ordonnanceTraitementDTO.setPrestataire(prestataire);
        }

        headers = PaginationUtil.generatePaginationHttpHeaders(page, "/api/ordonnance-traitements");
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * GET  /ordonnance-traitements/:id : get the "id" ordonnanceTraitement.
     *
     * @param id the id of the ordonnanceTraitementDTO to retrieve
     * @return the ResponseEntity with status 200 (OK) and with body the ordonnanceTraitementDTO, or with status 404 (Not Found)
     */
    @GetMapping("/ordonnance-traitements/{id}")
    public ResponseEntity<OrdonnanceTraitementDTO> getOrdonnanceTraitement(@PathVariable Long id) {
        log.debug("REST request to get OrdonnanceTraitement : {}", id);
        Optional<OrdonnanceTraitementDTO> ordonnanceTraitementDTO = ordonnanceTraitementService.findOne(id);
        return ResponseUtil.wrapOrNotFound(ordonnanceTraitementDTO);
    }

    /**
     * DELETE  /ordonnance-traitements/:id : delete the "id" ordonnanceTraitement.
     *
     * @param id the id of the ordonnanceTraitementDTO to delete
     * @return the ResponseEntity with status 200 (OK)
     */
    @DeleteMapping("/ordonnance-traitements/{id}")
    public ResponseEntity<Void> deleteOrdonnanceTraitement(@PathVariable Long id) {
        log.debug("REST request to delete OrdonnanceTraitement : {}", id);
        ordonnanceTraitementService.delete(id);
        return ResponseEntity.ok().headers(HeaderUtil.createEntityDeletionAlert(ENTITY_NAME, id.toString())).build();
    }

    /**
     * GET /ordonnance-traitements/suivi-medicaments : get all the FactureIndivs By Structure
     * and typePiece.
     *
     * @param structureId,dateDebut,dateFin,pageable the pagination information
     * @return the ResponseEntity with status 200 (OK) and the list of FactureIndivs
     *         in body
     */
    @GetMapping("/ordonnance-traitements/suivi-medicaments")
    public ResponseEntity<MontantTotalSuiviActesFactureIndivDto> suiviMedicaments( Long structureId,
             String dateDebut,  String dateFin,  String codeAssure,  String ina,  String telAssure,  String telAccompagnant,
             String typePiece,  String piece,  String prestataire,  String natureFacture,  String etat,  String serviceTraitant,
            Pageable pageable) {
        log.debug("REST request to get All of FactureIndivs By critères : {} ",structureId);

        // Enlever les espaces des critères de recherches
        dateDebut = dateDebut.trim();
        dateFin = dateFin.trim();
        codeAssure = codeAssure.trim();
        ina = ina.trim();
        telAssure = telAssure.trim();
        telAccompagnant = telAccompagnant.trim();
        typePiece = typePiece.trim();
        piece = piece.trim();
        prestataire = prestataire.trim();
        natureFacture = natureFacture.trim();
        etat = etat.trim();
        serviceTraitant = serviceTraitant.trim();

        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        // Request to return JSON format
        headers.set("Accept", "application/json");
        headers.add(AUTHORIZATION_HEADER, bearerToken);

        // Recherche de l'assureur en fonction de l'id de la structure
        HttpEntity<StructureDTO> entityStructureDTO = new HttpEntity<StructureDTO>(headers);
        MutuelleDTO mutuelle = new MutuelleDTO();
        ResponseEntity<MutuelleDTO> responseEntityMutuelle = restTemplate.exchange(
                this.applicationProperties.getRestUrlAdmin() + "/api/mutuelles/structure/"
                        + structureId,
                HttpMethod.GET, entityStructureDTO, MutuelleDTO.class);
        mutuelle = responseEntityMutuelle.getBody();
        if (mutuelle == null) {
            throw new BadRequestAlertException("ASSUREUR_INTROUVABLE", ENTITY_NAME, "1");
        }

        // Recherche du prestataire en fonction de l'id de la structure
        PrestataireDTO prestataireDTO = new PrestataireDTO();
        if (!prestataire.equals("")) {
            try {
                UriComponentsBuilder builder = UriComponentsBuilder.fromHttpUrl(this.applicationProperties.getRestUrlAdmin()+"/api/prestataires/structure/"+prestataire);
                HttpEntity entity = new HttpEntity(headers);
                HttpEntity<PrestataireDTO> responseEntityStructure = restTemplate.exchange(
                        builder.toUriString(), 
                        HttpMethod.GET, 
                        entity, 
                        PrestataireDTO.class);
                        prestataireDTO = responseEntityStructure.getBody();
                if (prestataireDTO == null) {
                    throw new BadRequestAlertException("PRESTATAIRE_INTROUVABLE", ENTITY_NAME, "2");
                }
            } catch (Exception e) {
                throw new BadRequestAlertException("PRESTATAIRE_INTROUVABLE", ENTITY_NAME, "3");
            }
            
        }

        

        Page<SuiviActesFactureIndivDto> page = null;

        MontantsTotauxFactureIndivDto mntTotal = null;

        /* LocalDate dateDebutCotisation = LocalDate.now();
        LocalDate dateFinCotisation = LocalDate.now();

        if (!dateDebut.equals("")) {
            dateDebutCotisation = LocalDate.parse(dateDebut);
        }
        if (!dateFin.equals("")) {
            dateFinCotisation = LocalDate.parse(dateFin);
        } */
        Instant dateDebutCotisation = Instant.now();
        Instant dateFinCotisation = Instant.now();

        if (!dateDebut.equals("")) {
            dateDebut = dateDebut+" 00:00:00";
            try {
                dateDebutCotisation = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateDebut).toInstant();
            } catch (ParseException e) {
                
            }
        } else {
            SimpleDateFormat formater = null;
            Date aujourdhui = new Date();
            formater = new SimpleDateFormat("yyyy-MM-dd 00:00:00");
            dateDebut = formater.format(aujourdhui);
            dateDebutCotisation = formatDate (dateDebut, "yyyy-MM-dd");
        }
        if (!dateFin.equals("")) {
            dateFin = dateFin+" 23:59:59";
            try {
                dateFinCotisation = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateFin).toInstant();
            } catch (ParseException e) {
                
            }
        } else {
            SimpleDateFormat formater = null;
            Date aujourdhui = new Date();
            formater = new SimpleDateFormat("yyyy-MM-dd 23:59:59");
            dateFin = formater.format(aujourdhui);
            dateFinCotisation = formatDate (dateFin, "yyyy-MM-dd HH:mm:ss");
        }

        
        InfosAssureRechercheFactureIndivDto[] infosassures = null;
        if (!typePiece.equals("") || !piece.equals("") || !ina.equals("") || !codeAssure.equals("")
                || !telAssure.equals("")) {
            CriteresRechercheFactureIndivDto criteres = new CriteresRechercheFactureIndivDto(typePiece, piece, ina,
                    codeAssure, telAssure);
            // Medicaments
            HttpEntity<CriteresRechercheFactureIndivDto> entityCriteres = new HttpEntity<CriteresRechercheFactureIndivDto>(
                    criteres, headers);
            infosassures = restTemplate.postForObject(this.applicationProperties.getRestUrlGestam()+"/api/adhesions/recherche-infos-assure/criteres",
                    entityCriteres, InfosAssureRechercheFactureIndivDto[].class);
        }
        if (infosassures != null && infosassures.length > 0) {
            List<Long> idsPersonnePhysique = new ArrayList<Long>();
            for (int i = 0; i < infosassures.length; i++) {
                idsPersonnePhysique.add(infosassures[i].getId());
            }
            List<Long> idsAllOrdonnanceTraitement = ordonnanceTraitementService.getListeOrdonnanceTraitrement(mutuelle.getId(), dateDebutCotisation,
                    dateFinCotisation, null, !telAccompagnant.equals("") ? telAccompagnant : null,
                    !typePiece.equals("") ? typePiece : null, !piece.equals("") ? piece : null,
                    !prestataire.equals("") ? prestataireDTO.getId() : null, !natureFacture.equals("") ? natureFacture : null,
                    !etat.equals("") ? etat : null, !serviceTraitant.equals("") ? serviceTraitant : null);
            if (idsAllOrdonnanceTraitement.size()==0) {
                idsAllOrdonnanceTraitement.add(new Long(-1));
            }

            if (idsAllOrdonnanceTraitement.size()>0) {
                mntTotal = ordonnanceTraitementService.suiviActes(idsAllOrdonnanceTraitement);
                List<Long> idsOrdonnanceTraitement = ordonnanceTraitementService.getListeOrdonnanceTraitrement(mutuelle.getId(), dateDebutCotisation,
                dateFinCotisation, null, !telAccompagnant.equals("") ? telAccompagnant : null,
                !typePiece.equals("") ? typePiece : null, !piece.equals("") ? piece : null,
                !prestataire.equals("") ? prestataireDTO.getId() : null, !natureFacture.equals("") ? natureFacture : null,
                !etat.equals("") ? etat : null, !serviceTraitant.equals("") ? serviceTraitant : null, pageable);
                if (idsOrdonnanceTraitement.size()==0) {
                    idsOrdonnanceTraitement.add(new Long(-1));
                }
                page = ordonnanceTraitementService.suiviActes(idsOrdonnanceTraitement, pageable);
            }
            
        } else {

            List<Long> idsAllOrdonnanceTraitement = ordonnanceTraitementService.getListeOrdonnanceTraitrement(mutuelle.getId(), dateDebutCotisation,
                    dateFinCotisation, null, !telAccompagnant.equals("") ? telAccompagnant : null,
                    !typePiece.equals("") ? typePiece : null, !piece.equals("") ? piece : null,
                    !prestataire.equals("") ? prestataireDTO.getId() : null, !natureFacture.equals("") ? natureFacture : null,
                    !etat.equals("") ? etat : null, !serviceTraitant.equals("") ? serviceTraitant : null);
            if (idsAllOrdonnanceTraitement.size()==0) {
                idsAllOrdonnanceTraitement.add(new Long(-1));
            }
            if (idsAllOrdonnanceTraitement.size()>0) {
                mntTotal = ordonnanceTraitementService.suiviActes(idsAllOrdonnanceTraitement);
                List<Long> idsOrdonnanceTraitement = ordonnanceTraitementService.getListeOrdonnanceTraitrement(mutuelle.getId(), dateDebutCotisation,
                    dateFinCotisation, null, !telAccompagnant.equals("") ? telAccompagnant : null,
                    !typePiece.equals("") ? typePiece : null, !piece.equals("") ? piece : null,
                    !prestataire.equals("") ? prestataireDTO.getId() : null, !natureFacture.equals("") ? natureFacture : null,
                    !etat.equals("") ? etat : null, !serviceTraitant.equals("") ? serviceTraitant : null, pageable);
                if (idsOrdonnanceTraitement.size()==0) {
                    idsOrdonnanceTraitement.add(new Long(-1));
                }
                page = ordonnanceTraitementService.suiviActes(idsOrdonnanceTraitement, pageable);
            }
            
        }

        if (page != null && page.getContent().size() > 0) {
                List<Long> medicamentsIds = new ArrayList<Long>();
                for(int i = 0; i < page.getContent().size(); i++) {
                    medicamentsIds.add(page.getContent().get(i).getIdPrestation());
                }
                MedicamentsIDDto medicamentsIDDto = new MedicamentsIDDto();
                medicamentsIDDto.setMedicamentsIds(medicamentsIds);

                //Prestations OBJ
                HttpEntity<MedicamentsIDDto> entityPrestationsID = new HttpEntity<MedicamentsIDDto>(medicamentsIDDto, headers);
                MedicamentsListDto psDTO = restTemplate.postForObject(this.applicationProperties.getRestUrlAdmin()+"/api/medicaments/services", entityPrestationsID, MedicamentsListDto.class); 
                log.debug("psDTO.getMedicaments().size()----------------->{}", psDTO.getMedicaments().size());

                for(int y = 0; y < page.getContent().size(); y++) 
                {
                    for(int z = 0; z < psDTO.getMedicaments().size(); z++) 
                    {
                        if(Long.compare(page.getContent().get(y).getIdPrestation(), psDTO.getMedicaments().get(z).getId()) == 0)
                        {
                            page.getContent().get(y).setLibellePrestation(psDTO.getMedicaments().get(z).getNomCommercial());
                            break;
                        }
                    }
                }
        }

        MontantTotalSuiviActesFactureIndivDto montantTotalSuiviActesFactureIndivDto = new MontantTotalSuiviActesFactureIndivDto();
        montantTotalSuiviActesFactureIndivDto.setMntTotal(mntTotal);
        montantTotalSuiviActesFactureIndivDto.setSuiviActes(page != null ? page.getContent() : null);
        
        headers = PaginationUtil.generatePaginationHttpHeaders(page, "/api/ordonnance-traitements/suivi-medicaments");
        headers.add("mntTotal", "" + mntTotal);
        
        return ResponseEntity.ok().headers(headers).body(montantTotalSuiviActesFactureIndivDto);
    }

        /**
     * GET /ordonnance-traitements/suivi-medicaments/udms : get all the FactureIndivs By Structure
     * and typePiece.
     *
     * @param structureId,dateDebut,dateFin,pageable the pagination information
     * @return the ResponseEntity with status 200 (OK) and the list of FactureIndivs
     *         in body
     */
    @GetMapping("/ordonnance-traitements/suivi-medicaments/udms")
    public ResponseEntity<MontantTotalSuiviActesFactureIndivDto> suiviMedicamentsUdms( Long structureId,
             String dateDebut,  String dateFin,  String codeAssure,  String ina,  String telAssure,  String telAccompagnant,
             String typePiece,  String piece,  String assureur,  String natureFacture,  String etat,  String serviceTraitant,
            Pageable pageable) {
        log.debug("REST request to get All of FactureIndivs By critères : {} ",structureId);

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

        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        // Request to return JSON format
        headers.set("Accept", "application/json");
        headers.add(AUTHORIZATION_HEADER, bearerToken);

        // Recherche de l'assureur en fonction de l'id de la structure
        HttpEntity<StructureDTO> entityStructureDTO = new HttpEntity<StructureDTO>(headers);
        MutuelleDTO mutuelle = new MutuelleDTO();
        if (!assureur.equals("")) {
            ResponseEntity<MutuelleDTO> responseEntityMutuelle = restTemplate.exchange(
                this.applicationProperties.getRestUrlAdmin() + "/api/mutuelles/structure/"
                        + assureur,
                HttpMethod.GET, entityStructureDTO, MutuelleDTO.class);
            mutuelle = responseEntityMutuelle.getBody();
            if (mutuelle == null) {
                throw new BadRequestAlertException("ASSUREUR_INTROUVABLE", ENTITY_NAME, "1");
            }
        }
        

        /* // Recherche du prestataire en fonction de l'id de la structure
        PrestataireDTO prestataireDTO = new PrestataireDTO();
        if (!prestataire.equals("")) {
            try {
                UriComponentsBuilder builder = UriComponentsBuilder.fromHttpUrl(this.applicationProperties.getRestUrlAdmin()+"api/prestataires/structure/"+prestataire);
                HttpEntity entity = new HttpEntity(headers);
                HttpEntity<PrestataireDTO> responseEntityStructure = restTemplate.exchange(
                        builder.toUriString(), 
                        HttpMethod.GET, 
                        entity, 
                        PrestataireDTO.class);
                        prestataireDTO = responseEntityStructure.getBody();
                if (prestataireDTO == null) {
                    throw new BadRequestAlertException("PRESTATAIRE_INTROUVABLE", ENTITY_NAME, "2");
                }
            } catch (Exception e) {
                throw new BadRequestAlertException("PRESTATAIRE_INTROUVABLE", ENTITY_NAME, "3");
            }
            
        } */

        

        Page<SuiviActesFactureIndivDto> page = null;

        MontantsTotauxFactureIndivDto mntTotal = null;
        Instant dateDebutCotisation = Instant.now();
        Instant dateFinCotisation = Instant.now();

        if (!dateDebut.equals("")) {
            dateDebut = dateDebut+" 00:00:00";
            try {
                dateDebutCotisation = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateDebut).toInstant();
            } catch (ParseException e) {
                
            }
        } else {
            SimpleDateFormat formater = null;
            Date aujourdhui = new Date();
            formater = new SimpleDateFormat("yyyy-MM-dd 00:00:00");
            dateDebut = formater.format(aujourdhui);
            dateDebutCotisation = formatDate (dateDebut, "yyyy-MM-dd");
        }
        if (!dateFin.equals("")) {
            dateFin = dateFin+" 23:59:59";
            try {
                dateFinCotisation = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateFin).toInstant();
            } catch (ParseException e) {
                
            }
        } else {
            SimpleDateFormat formater = null;
            Date aujourdhui = new Date();
            formater = new SimpleDateFormat("yyyy-MM-dd 23:59:59");
            dateFin = formater.format(aujourdhui);
            dateFinCotisation = formatDate (dateFin, "yyyy-MM-dd HH:mm:ss");
        }

        
        InfosAssureRechercheFactureIndivDto[] infosassures = null;
        if (!typePiece.equals("") || !piece.equals("") || !ina.equals("") || !codeAssure.equals("")
                || !telAssure.equals("")) {
            CriteresRechercheFactureIndivDto criteres = new CriteresRechercheFactureIndivDto(typePiece, piece, ina,
                    codeAssure, telAssure);
            // Medicaments
            HttpEntity<CriteresRechercheFactureIndivDto> entityCriteres = new HttpEntity<CriteresRechercheFactureIndivDto>(
                    criteres, headers);
            infosassures = restTemplate.postForObject(this.applicationProperties.getRestUrlGestam()+"/api/adhesions/recherche-infos-assure/criteres",
                    entityCriteres, InfosAssureRechercheFactureIndivDto[].class);
        }
        if (infosassures != null && infosassures.length > 0) {
            List<Long> idsPersonnePhysique = new ArrayList<Long>();
            for (int i = 0; i < infosassures.length; i++) {
                idsPersonnePhysique.add(infosassures[i].getId());
            }
            
            List<Long> idsAllOrdonnanceTraitement =  ordonnanceTraitementService.getListeOrdonnanceTraitrement(!assureur.equals("") ? mutuelle.getId() : null, dateDebutCotisation,
                    dateFinCotisation, null, !telAccompagnant.equals("") ? telAccompagnant : null,
                    !typePiece.equals("") ? typePiece : null, !piece.equals("") ? piece : null,
                    null, !natureFacture.equals("") ? natureFacture : null,
                    !etat.equals("") ? etat : null, !serviceTraitant.equals("") ? serviceTraitant : null);
            if (idsAllOrdonnanceTraitement.size()==0) {
                idsAllOrdonnanceTraitement.add(new Long(-1));
            }
            if (idsAllOrdonnanceTraitement.size()>0) {
                mntTotal = ordonnanceTraitementService.suiviActes(idsAllOrdonnanceTraitement);
                List<Long> idsOrdonnanceTraitement = ordonnanceTraitementService.getListeOrdonnanceTraitrement(!assureur.equals("") ? mutuelle.getId() : null, dateDebutCotisation,
                        dateFinCotisation, null, !telAccompagnant.equals("") ? telAccompagnant : null,
                        !typePiece.equals("") ? typePiece : null, !piece.equals("") ? piece : null,
                        null, !natureFacture.equals("") ? natureFacture : null,
                        !etat.equals("") ? etat : null, !serviceTraitant.equals("") ? serviceTraitant : null, pageable);
                if (idsOrdonnanceTraitement.size()==0) {
                    idsOrdonnanceTraitement.add(new Long(-1));
                }
                page = ordonnanceTraitementService.suiviActes(idsOrdonnanceTraitement, pageable);
            }
            
        } else {

            List<Long> idsAllOrdonnanceTraitement = ordonnanceTraitementService.getListeOrdonnanceTraitrement(!assureur.equals("") ? mutuelle.getId() : null, dateDebutCotisation,
                    dateFinCotisation, null, !telAccompagnant.equals("") ? telAccompagnant : null,
                    !typePiece.equals("") ? typePiece : null, !piece.equals("") ? piece : null,
                    null, !natureFacture.equals("") ? natureFacture : null,
                    !etat.equals("") ? etat : null, !serviceTraitant.equals("") ? serviceTraitant : null);
            if (idsAllOrdonnanceTraitement.size()==0) {
                idsAllOrdonnanceTraitement.add(new Long(-1));
            }
            if (idsAllOrdonnanceTraitement.size()>0) {
                mntTotal = ordonnanceTraitementService.suiviActes(idsAllOrdonnanceTraitement);
                List<Long> idsOrdonnanceTraitement = ordonnanceTraitementService.getListeOrdonnanceTraitrement(!assureur.equals("") ? mutuelle.getId() : null, dateDebutCotisation,
                    dateFinCotisation, null, !telAccompagnant.equals("") ? telAccompagnant : null,
                    !typePiece.equals("") ? typePiece : null, !piece.equals("") ? piece : null,
                    null, !natureFacture.equals("") ? natureFacture : null,
                    !etat.equals("") ? etat : null, !serviceTraitant.equals("") ? serviceTraitant : null, pageable);
                if (idsOrdonnanceTraitement.size()==0) {
                    idsOrdonnanceTraitement.add(new Long(-1));
                }
                page = ordonnanceTraitementService.suiviActes(idsOrdonnanceTraitement, pageable);
            }
            
        }

        if (page.getContent().size() > 0) {
                List<Long> medicamentsIds = new ArrayList<Long>();
                for(int i = 0; i < page.getContent().size(); i++) {
                    medicamentsIds.add(page.getContent().get(i).getIdPrestation());
                }
                MedicamentsIDDto medicamentsIDDto = new MedicamentsIDDto();
                medicamentsIDDto.setMedicamentsIds(medicamentsIds);
                
                //Prestations OBJ
                HttpEntity<MedicamentsIDDto> entityPrestationsID = new HttpEntity<MedicamentsIDDto>(medicamentsIDDto, headers);
                MedicamentsListDto psDTO = restTemplate.postForObject(this.applicationProperties.getRestUrlAdmin()+"/api/medicaments/services", entityPrestationsID, MedicamentsListDto.class); 
                log.debug("psDTO.getMedicaments().size()----------------->{}", psDTO.getMedicaments().size());

                for(int y = 0; y < page.getContent().size(); y++) 
                {
                    for(int z = 0; z < psDTO.getMedicaments().size(); z++) 
                    {
                        if(Long.compare(page.getContent().get(y).getIdPrestation(), psDTO.getMedicaments().get(z).getId()) == 0)
                        {
                            page.getContent().get(y).setLibellePrestation(psDTO.getMedicaments().get(z).getNomCommercial());
                            break;
                        }
                    }
                }
        }

        MontantTotalSuiviActesFactureIndivDto montantTotalSuiviActesFactureIndivDto = new MontantTotalSuiviActesFactureIndivDto();
        montantTotalSuiviActesFactureIndivDto.setMntTotal(mntTotal);
        montantTotalSuiviActesFactureIndivDto.setSuiviActes(page.getContent());
        
        headers = PaginationUtil.generatePaginationHttpHeaders(page, "/api/ordonnance-traitements/suivi-medicaments/udms");
        headers.add("mntTotal", "" + mntTotal);
        return ResponseEntity.ok().headers(headers).body(montantTotalSuiviActesFactureIndivDto);
    }

    private Instant formatDate (String date, String format) {
        try {
            return  new SimpleDateFormat(format).parse(date).toInstant();
        } catch (ParseException e) {
            return null;
        }
    }
}
