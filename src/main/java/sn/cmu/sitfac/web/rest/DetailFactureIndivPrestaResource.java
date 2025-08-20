package sn.cmu.sitfac.web.rest;

import sn.cmu.sitfac.config.ApplicationProperties;
import sn.cmu.sitfac.service.DetailFactureIndivPrestaService;
import sn.cmu.sitfac.web.rest.errors.BadRequestAlertException;
import sn.cmu.sitfac.web.rest.util.HeaderUtil;
import sn.cmu.sitfac.web.rest.util.PaginationUtil;
import sn.cmu.sitfac.service.dto.CriteresRechercheFactureIndivDto;
import sn.cmu.sitfac.service.dto.DetailFactureIndivPrestaDTO;
import sn.cmu.sitfac.service.dto.InfosAssureRechercheFactureIndivDto;
import sn.cmu.sitfac.service.dto.MontantTotalSuiviActesFactureIndivDto;
import sn.cmu.sitfac.service.dto.MontantsTotauxFactureIndivDto;
import sn.cmu.sitfac.service.dto.MutuelleDTO;
import sn.cmu.sitfac.service.dto.PersonnePhysiqueDTO;
import sn.cmu.sitfac.service.dto.PrestataireDTO;
import sn.cmu.sitfac.service.dto.PrestationDTO;
import sn.cmu.sitfac.service.dto.PrestationsIDDto;
import sn.cmu.sitfac.service.dto.PrestationsListDto;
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

import javax.servlet.http.HttpServletRequest;

import java.net.URI;
import java.net.URISyntaxException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

/**
 * REST controller for managing DetailFactureIndivPresta.
 */
@RestController
@RequestMapping("/api")
public class DetailFactureIndivPrestaResource {

    private final Logger log = LoggerFactory.getLogger(DetailFactureIndivPrestaResource.class);

    private static final String ENTITY_NAME = "sitfacDetailFactureIndivPresta";

    private final DetailFactureIndivPrestaService detailFactureIndivPrestaService;

    public static final String AUTHORIZATION_HEADER = "Authorization";

    @Autowired
    private HttpServletRequest request;

    @Autowired
    ApplicationProperties applicationProperties;

    public DetailFactureIndivPrestaResource(DetailFactureIndivPrestaService detailFactureIndivPrestaService) {
        this.detailFactureIndivPrestaService = detailFactureIndivPrestaService;
    }

    /**
     * POST  /detail-facture-indiv-prestas : Create a new detailFactureIndivPresta.
     *
     * @param detailFactureIndivPrestaDTO the detailFactureIndivPrestaDTO to create
     * @return the ResponseEntity with status 201 (Created) and with body the new detailFactureIndivPrestaDTO, or with status 400 (Bad Request) if the detailFactureIndivPresta has already an ID
     * @throws URISyntaxException if the Location URI syntax is incorrect
     */
    @PostMapping("/detail-facture-indiv-prestas")
    public ResponseEntity<DetailFactureIndivPrestaDTO> createDetailFactureIndivPresta(@RequestBody DetailFactureIndivPrestaDTO detailFactureIndivPrestaDTO) throws URISyntaxException {
        log.debug("REST request to save DetailFactureIndivPresta : {}", detailFactureIndivPrestaDTO);
        if (detailFactureIndivPrestaDTO.getId() != null) {
            throw new BadRequestAlertException("A new detailFactureIndivPresta cannot already have an ID", ENTITY_NAME, "idexists");
        }
        DetailFactureIndivPrestaDTO result = detailFactureIndivPrestaService.save(detailFactureIndivPrestaDTO);
        return ResponseEntity.created(new URI("/api/detail-facture-indiv-prestas/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(ENTITY_NAME, result.getId().toString()))
            .body(result);
    }

    /**
     * PUT  /detail-facture-indiv-prestas : Updates an existing detailFactureIndivPresta.
     *
     * @param detailFactureIndivPrestaDTO the detailFactureIndivPrestaDTO to update
     * @return the ResponseEntity with status 200 (OK) and with body the updated detailFactureIndivPrestaDTO,
     * or with status 400 (Bad Request) if the detailFactureIndivPrestaDTO is not valid,
     * or with status 500 (Internal Server Error) if the detailFactureIndivPrestaDTO couldn't be updated
     * @throws URISyntaxException if the Location URI syntax is incorrect
     */
    @PutMapping("/detail-facture-indiv-prestas")
    public ResponseEntity<DetailFactureIndivPrestaDTO> updateDetailFactureIndivPresta(@RequestBody DetailFactureIndivPrestaDTO detailFactureIndivPrestaDTO) throws URISyntaxException {
        log.debug("REST request to update DetailFactureIndivPresta : {}", detailFactureIndivPrestaDTO);
        if (detailFactureIndivPrestaDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        DetailFactureIndivPrestaDTO result = detailFactureIndivPrestaService.save(detailFactureIndivPrestaDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(ENTITY_NAME, detailFactureIndivPrestaDTO.getId().toString()))
            .body(result);
    }

    /**
     * GET  /detail-facture-indiv-prestas : get all the detailFactureIndivPrestas.
     *
     * @param pageable the pagination information
     * @return the ResponseEntity with status 200 (OK) and the list of detailFactureIndivPrestas in body
     */
    @GetMapping("/detail-facture-indiv-prestas")
    public ResponseEntity<List<DetailFactureIndivPrestaDTO>> getAllDetailFactureIndivPrestas(Pageable pageable) {
        log.debug("REST request to get a page of DetailFactureIndivPrestas");
        Page<DetailFactureIndivPrestaDTO> page = detailFactureIndivPrestaService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(page, "/api/detail-facture-indiv-prestas");
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * GET  /detail-facture-indiv-prestas/:id : get the "id" detailFactureIndivPresta.
     *
     * @param id the id of the detailFactureIndivPrestaDTO to retrieve
     * @return the ResponseEntity with status 200 (OK) and with body the detailFactureIndivPrestaDTO, or with status 404 (Not Found)
     */
    @GetMapping("/detail-facture-indiv-prestas/{id}")
    public ResponseEntity<DetailFactureIndivPrestaDTO> getDetailFactureIndivPresta(@PathVariable Long id) {
        log.debug("REST request to get DetailFactureIndivPresta : {}", id);
        Optional<DetailFactureIndivPrestaDTO> detailFactureIndivPrestaDTO = detailFactureIndivPrestaService.findOne(id);
        return ResponseUtil.wrapOrNotFound(detailFactureIndivPrestaDTO);
    }

    /**
     * DELETE  /detail-facture-indiv-prestas/:id : delete the "id" detailFactureIndivPresta.
     *
     * @param id the id of the detailFactureIndivPrestaDTO to delete
     * @return the ResponseEntity with status 200 (OK)
     */
    @DeleteMapping("/detail-facture-indiv-prestas/{id}")
    public ResponseEntity<Void> deleteDetailFactureIndivPresta(@PathVariable Long id) {
        log.debug("REST request to delete DetailFactureIndivPresta : {}", id);
        detailFactureIndivPrestaService.delete(id);
        return ResponseEntity.ok().headers(HeaderUtil.createEntityDeletionAlert(ENTITY_NAME, id.toString())).build();
    }

     /**
     * GET /detail-facture-indiv-prestas/suivi-actes : get all the FactureIndivs By Structure
     * and typePiece.
     *
     * @param structureId,dateDebut,dateFin,pageable the pagination information
     * @return the ResponseEntity with status 200 (OK) and the list of FactureIndivs
     *         in body
     */
    @GetMapping("/detail-facture-indiv-prestas/suivi-actes")
    public ResponseEntity<MontantTotalSuiviActesFactureIndivDto> suiviActes(Long structureId,
            String dateDebut, String dateFin, String codeAssure, String ina, String telAssure, String telAccompagnant,
            String typePiece, String piece, String prestataire, String natureFacture, String etat, String serviceTraitant,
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

            mntTotal = detailFactureIndivPrestaService.suiviActes(mutuelle.getId(), dateDebutCotisation,
                    dateFinCotisation, null, !telAccompagnant.equals("") ? telAccompagnant : null,
                    !typePiece.equals("") ? typePiece : null, !piece.equals("") ? piece : null,
                    !prestataire.equals("") ? prestataireDTO.getId() : null, !natureFacture.equals("") ? natureFacture : null,
                    !etat.equals("") ? etat : null, !serviceTraitant.equals("") ? serviceTraitant : null);

            page = detailFactureIndivPrestaService.suiviActes(mutuelle.getId(), dateDebutCotisation,
                    dateFinCotisation, null, !telAccompagnant.equals("") ? telAccompagnant : null,
                    !typePiece.equals("") ? typePiece : null, !piece.equals("") ? piece : null,
                    !prestataire.equals("") ? prestataireDTO.getId() : null, !natureFacture.equals("") ? natureFacture : null,
                    !etat.equals("") ? etat : null, !serviceTraitant.equals("") ? serviceTraitant : null, pageable);
        } else {

            mntTotal = detailFactureIndivPrestaService.suiviActes(mutuelle.getId(), dateDebutCotisation,
                    dateFinCotisation, null, !telAccompagnant.equals("") ? telAccompagnant : null,
                    !typePiece.equals("") ? typePiece : null, !piece.equals("") ? piece : null,
                    !prestataire.equals("") ? prestataireDTO.getId() : null, !natureFacture.equals("") ? natureFacture : null,
                    !etat.equals("") ? etat : null, !serviceTraitant.equals("") ? serviceTraitant : null);

            page = detailFactureIndivPrestaService.suiviActes(mutuelle.getId(), dateDebutCotisation,
                    dateFinCotisation, null, !telAccompagnant.equals("") ? telAccompagnant : null,
                    !typePiece.equals("") ? typePiece : null, !piece.equals("") ? piece : null,
                    !prestataire.equals("") ? prestataireDTO.getId() : null, !natureFacture.equals("") ? natureFacture : null,
                    !etat.equals("") ? etat : null, !serviceTraitant.equals("") ? serviceTraitant : null, pageable);
        }

        if (page.getContent().size() > 0) {
                List<Long> prestationsIds = new ArrayList<Long>();
                for(int i = 0; i < page.getContent().size(); i++) {
                    prestationsIds.add(page.getContent().get(i).getIdPrestation());
                }
                PrestationsIDDto prestationsIDDto = new PrestationsIDDto();
                prestationsIDDto.setPrestationsIds(prestationsIds);

                //Prestations OBJ
                HttpEntity<PrestationsIDDto> entityPrestationsID = new HttpEntity<PrestationsIDDto>(prestationsIDDto,headers);
                PrestationsListDto psDTO = restTemplate.postForObject(this.applicationProperties.getRestUrlAdmin()+"/api/prestations/services", entityPrestationsID, PrestationsListDto.class);
                log.debug("psDTO.getPrestations().size()----------------->{}", psDTO.getPrestations().size());

                for(int y = 0; y < page.getContent().size(); y++)
                {
                    for(int z = 0; z < psDTO.getPrestations().size(); z++)
                    {
                        if(page.getContent().get(y).getIdPrestation()==psDTO.getPrestations().get(z).getId())
                        {
                            page.getContent().get(y).setLibellePrestation(psDTO.getPrestations().get(z).getLibelle());
                            break;
                        }
                    }
                }
        }

        MontantTotalSuiviActesFactureIndivDto montantTotalSuiviActesFactureIndivDto = new MontantTotalSuiviActesFactureIndivDto();
        montantTotalSuiviActesFactureIndivDto.setMntTotal(mntTotal);
        montantTotalSuiviActesFactureIndivDto.setSuiviActes(page.getContent());

        headers = PaginationUtil.generatePaginationHttpHeaders(page, "/api/detail-facture-indiv-prestas/suivi-actes");
        headers.add("mntTotal", "" + mntTotal);
        return ResponseEntity.ok().headers(headers).body(montantTotalSuiviActesFactureIndivDto);
    }


         /**
     * GET /detail-facture-indiv-prestas/suivi-actes/udms : get all the FactureIndivs By Structure
     * and typePiece.
     *
     * @param structureId,dateDebut,dateFin,pageable the pagination information
     * @return the ResponseEntity with status 200 (OK) and the list of FactureIndivs
     *         in body
     */
    @GetMapping("/detail-facture-indiv-prestas/suivi-actes/udms")
    public ResponseEntity<MontantTotalSuiviActesFactureIndivDto> suiviActesUdms(Long structureId,
            String dateDebut, String dateFin, String codeAssure, String ina, String telAssure, String telAccompagnant,
            String typePiece, String piece, String assureur, String natureFacture, String etat, String serviceTraitant,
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

            mntTotal = detailFactureIndivPrestaService.suiviActes(!assureur.equals("") ? mutuelle.getId() : null, dateDebutCotisation,
                    dateFinCotisation, null, !telAccompagnant.equals("") ? telAccompagnant : null,
                    !typePiece.equals("") ? typePiece : null, !piece.equals("") ? piece : null,
                    null, !natureFacture.equals("") ? natureFacture : null,
                    !etat.equals("") ? etat : null, !serviceTraitant.equals("") ? serviceTraitant : null);

            page = detailFactureIndivPrestaService.suiviActes(!assureur.equals("") ? mutuelle.getId() : null, dateDebutCotisation,
                    dateFinCotisation, null, !telAccompagnant.equals("") ? telAccompagnant : null,
                    !typePiece.equals("") ? typePiece : null, !piece.equals("") ? piece : null,
                    null, !natureFacture.equals("") ? natureFacture : null,
                    !etat.equals("") ? etat : null, !serviceTraitant.equals("") ? serviceTraitant : null, pageable);
        } else {

            mntTotal = detailFactureIndivPrestaService.suiviActes(!assureur.equals("") ? mutuelle.getId() : null, dateDebutCotisation,
                    dateFinCotisation, null, !telAccompagnant.equals("") ? telAccompagnant : null,
                    !typePiece.equals("") ? typePiece : null, !piece.equals("") ? piece : null,
                    null, !natureFacture.equals("") ? natureFacture : null,
                    !etat.equals("") ? etat : null, !serviceTraitant.equals("") ? serviceTraitant : null);

            page = detailFactureIndivPrestaService.suiviActes(!assureur.equals("") ? mutuelle.getId() : null, dateDebutCotisation,
                    dateFinCotisation, null, !telAccompagnant.equals("") ? telAccompagnant : null,
                    !typePiece.equals("") ? typePiece : null, !piece.equals("") ? piece : null,
                    null, !natureFacture.equals("") ? natureFacture : null,
                    !etat.equals("") ? etat : null, !serviceTraitant.equals("") ? serviceTraitant : null, pageable);
        }

        if (page.getContent().size() > 0) {
                List<Long> prestationsIds = new ArrayList<Long>();
                for(int i = 0; i < page.getContent().size(); i++) {
                    prestationsIds.add(page.getContent().get(i).getIdPrestation());
                }
                PrestationsIDDto prestationsIDDto = new PrestationsIDDto();
                prestationsIDDto.setPrestationsIds(prestationsIds);

                //Prestations OBJ
                HttpEntity<PrestationsIDDto> entityPrestationsID = new HttpEntity<PrestationsIDDto>(prestationsIDDto,headers);
                PrestationsListDto psDTO = restTemplate.postForObject(this.applicationProperties.getRestUrlAdmin()+"/api/prestations/services", entityPrestationsID, PrestationsListDto.class);
                log.debug("psDTO.getPrestations().size()----------------->{}", psDTO.getPrestations().size());

                for(int y = 0; y < page.getContent().size(); y++)
                {
                    for(int z = 0; z < psDTO.getPrestations().size(); z++)
                    {
                        if(page.getContent().get(y).getIdPrestation()==psDTO.getPrestations().get(z).getId())
                        {
                            page.getContent().get(y).setLibellePrestation(psDTO.getPrestations().get(z).getLibelle());
                            break;
                        }
                    }
                }
        }

        MontantTotalSuiviActesFactureIndivDto montantTotalSuiviActesFactureIndivDto = new MontantTotalSuiviActesFactureIndivDto();
        montantTotalSuiviActesFactureIndivDto.setMntTotal(mntTotal);
        montantTotalSuiviActesFactureIndivDto.setSuiviActes(page.getContent());

        headers = PaginationUtil.generatePaginationHttpHeaders(page, "/api/detail-facture-indiv-prestas/suivi-actes/udms");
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

     /**
     * GET  /detail-facture-indiv-prestas : get all the detailFactureIndivPrestas.
     *
     * @param pageable the pagination information
     * @return the ResponseEntity with status 200 (OK) and the list of detailFactureIndivPrestas in body
     */
    @GetMapping("/detail-facture-indiv-prestas/situationGlobale")
    public ResponseEntity<List<DetailFactureIndivPrestaDTO>> situationGlobale(@RequestParam(value = "prestataireId") Long prestataireId ,@RequestParam(value = "dateDebut") LocalDate dateDebut, @RequestParam(value = "dateFin") LocalDate dateFin, Pageable pageable) {
        log.debug("REST request to get a page of DetailFactureIndivPrestas");
        Instant dateDebutInstant = dateDebut.atStartOfDay(ZoneId.systemDefault()).toInstant();
        Instant dateFinInstant= dateFin.atStartOfDay(ZoneId.systemDefault()).toInstant();
        Page<DetailFactureIndivPrestaDTO> page = detailFactureIndivPrestaService.situationActivité(prestataireId, dateDebutInstant, dateFinInstant, pageable);

        //Recuperer info prestation
        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers1 = new HttpHeaders();
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        headers1.setContentType(MediaType.APPLICATION_JSON);
        headers1.add(AUTHORIZATION_HEADER, bearerToken);

        HttpEntity<PrestationDTO> requestEntityPrestation = new HttpEntity<>(headers1);
        HttpEntity<PersonnePhysiqueDTO> requestEntityPersonnePhysique = new HttpEntity<>(headers1);



        try{
            for(DetailFactureIndivPrestaDTO dPrestaDTO : page.getContent()){
                PrestationDTO prestationDTO = new PrestationDTO();
                PersonnePhysiqueDTO personnePhysiqueDTO = new PersonnePhysiqueDTO();
                ResponseEntity<PrestationDTO> responseEntityPrestation = restTemplate.exchange(
                    applicationProperties.getRestUrlAdmin() + "/api/prestations/"
                                    + dPrestaDTO.getPrestationId(),
                    HttpMethod.GET, requestEntityPrestation, PrestationDTO.class);
                    prestationDTO = responseEntityPrestation.getBody();
                ResponseEntity<PersonnePhysiqueDTO> responseEntityPersonnePhysique = restTemplate.exchange(
                    applicationProperties.getRestUrlGestam()+"/api/personne-physiques/"+
                            dPrestaDTO.getFactureIndividuel().getPersonnePhysiqueId(),
                            HttpMethod.GET, requestEntityPrestation, PersonnePhysiqueDTO.class);
                        personnePhysiqueDTO = responseEntityPersonnePhysique.getBody();

                    dPrestaDTO.setPrestation(prestationDTO);
                    dPrestaDTO.getFactureIndividuel().setPersonnePhysique(personnePhysiqueDTO);
            }

        }catch(Exception e){

        }


        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(page, "/api/detail-facture-indiv-prestas");
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    // abalde de
     /**
     * POST  /detail-facture-indiv-prestas : Create a new detailFactureIndivPresta.
     *
     * @param detailFactureIndivPrestaDTO the detailFactureIndivPrestaDTO to create
     * @return the ResponseEntity with status 201 (Created) and with body the new detailFactureIndivPrestaDTO, or with status 400 (Bad Request) if the detailFactureIndivPresta has already an ID
     * @throws URISyntaxException if the Location URI syntax is incorrect
     */
    @PostMapping("/detail-facture-indiv-prestas-udam")
    public ResponseEntity<DetailFactureIndivPrestaDTO> createDetailFactureIndivPrestaUdam(@RequestBody DetailFactureIndivPrestaDTO detailFactureIndivPrestaDTO) throws URISyntaxException {
        log.debug("REST request to save DetailFactureIndivPresta : {}", detailFactureIndivPrestaDTO);
        if (detailFactureIndivPrestaDTO.getId() != null) {
            throw new BadRequestAlertException("A new detailFactureIndivPresta cannot already have an ID", ENTITY_NAME, "idexists");
        }
        detailFactureIndivPrestaDTO.setProvenance("UDAM");
        DetailFactureIndivPrestaDTO result = detailFactureIndivPrestaService.save(detailFactureIndivPrestaDTO);
        return ResponseEntity.created(new URI("/api/detail-facture-indiv-prestas/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(ENTITY_NAME, result.getId().toString()))
            .body(result);
    }

    /**
     * PUT  /detail-facture-indiv-prestas : Updates an existing detailFactureIndivPresta.
     *
     * @param detailFactureIndivPrestaDTO the detailFactureIndivPrestaDTO to update
     * @return the ResponseEntity with status 200 (OK) and with body the updated detailFactureIndivPrestaDTO,
     * or with status 400 (Bad Request) if the detailFactureIndivPrestaDTO is not valid,
     * or with status 500 (Internal Server Error) if the detailFactureIndivPrestaDTO couldn't be updated
     * @throws URISyntaxException if the Location URI syntax is incorrect
     */
    @PutMapping("/detail-facture-indiv-prestas-udam")
    public ResponseEntity<DetailFactureIndivPrestaDTO> updateDetailFactureIndivPrestaUdam(@RequestBody DetailFactureIndivPrestaDTO detailFactureIndivPrestaDTO) throws URISyntaxException {
        log.debug("REST request to update DetailFactureIndivPresta : {}", detailFactureIndivPrestaDTO);
        if (detailFactureIndivPrestaDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        detailFactureIndivPrestaDTO.setProvenance("UDAM");
        DetailFactureIndivPrestaDTO result = detailFactureIndivPrestaService.save(detailFactureIndivPrestaDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(ENTITY_NAME, detailFactureIndivPrestaDTO.getId().toString()))
            .body(result);
    }
}
