package sn.cmu.sitfac.web.rest;

import sn.cmu.sitfac.service.ServicesService;
import sn.cmu.sitfac.web.rest.errors.BadRequestAlertException;
import sn.cmu.sitfac.service.dto.ServicesDTO;
import sn.cmu.sitfac.web.rest.util.HeaderUtil;
import sn.cmu.sitfac.web.rest.util.PaginationUtil;
import io.github.jhipster.web.util.ResponseUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;

import java.time.Instant;
import sn.cmu.sitfac.domain.enumeration.EtatServices;

/**
 * REST controller for managing {@link sn.cmu.sitfac.domain.Services}.
 */
@RestController
@RequestMapping("/api")
public class ServicesResource {

    private final Logger log = LoggerFactory.getLogger(ServicesResource.class);

    private static final String ENTITY_NAME = "sitfacServices";

    private final ServicesService servicesService;

    public ServicesResource(ServicesService servicesService) {
        this.servicesService = servicesService;
    }

    /**
     * {@code POST  /services} : Create a new services.
     *
     * @param servicesDTO the servicesDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new servicesDTO, or with status {@code 400 (Bad Request)} if the services has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("/services")
    public ResponseEntity<ServicesDTO> createServices(@RequestBody ServicesDTO servicesDTO) throws URISyntaxException {
        log.debug("REST request to save Services : {}", servicesDTO);
        if (servicesDTO.getId() != null) {
            throw new BadRequestAlertException("A new services cannot already have an ID", ENTITY_NAME, "idexists");
        }
        // Vérification unicité code
        Optional<ServicesDTO> verifCodeServicesDTO = servicesService.findByCode(servicesDTO.getStructure_id(), servicesDTO.getCode());
        if (verifCodeServicesDTO.isPresent()) {
            throw new BadRequestAlertException("Le code '"+servicesDTO.getCode()+"' est déjà utilisé par le service : '"+verifCodeServicesDTO.get().getCode()+"'.", ENTITY_NAME, "codeexists");
        }
        // Vérification unicité libellé
        Optional<ServicesDTO> verifLibelleServicesDTO = servicesService.findByLibelle(servicesDTO.getStructure_id(), servicesDTO.getLibelle());
        if (verifLibelleServicesDTO.isPresent()) {
            throw new BadRequestAlertException("Le libellé '"+servicesDTO.getLibelle()+"' est déjà utilisé par le service : '"+verifLibelleServicesDTO.get().getLibelle()+"'.", ENTITY_NAME, "libelleexists");
        }
        Instant currentDate = Instant.now();
        servicesDTO.setDate_creation(currentDate);

        ServicesDTO result = servicesService.save(servicesDTO);
        return ResponseEntity.created(new URI("/api/services/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(ENTITY_NAME, result.getId().toString()))
            .body(result);
    }

    /**
     * {@code PUT  /services} : Updates an existing services.
     *
     * @param servicesDTO the servicesDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated servicesDTO,
     * or with status {@code 400 (Bad Request)} if the servicesDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the servicesDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/services")
    public ResponseEntity<ServicesDTO> updateServices(@RequestBody ServicesDTO servicesDTO) throws URISyntaxException {
        log.debug("REST request to update Services : {}", servicesDTO);
        if (servicesDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        // Vérification unicité code
        Optional<ServicesDTO> verifCodeServicesDTO = servicesService.findByCodeBeforeUpdate(servicesDTO.getStructure_id(), servicesDTO.getId(), servicesDTO.getCode());
        if (verifCodeServicesDTO.isPresent()) {
            throw new BadRequestAlertException("Le code '"+servicesDTO.getCode()+"' est déjà utilisé par le service : '"+verifCodeServicesDTO.get().getCode()+"'.", ENTITY_NAME, "codeexists");
        }
        // Vérification unicité libellé
        Optional<ServicesDTO> verifLibelleServicesDTO = servicesService.findByLibelleBeforeUpdate(servicesDTO.getStructure_id(), servicesDTO.getId(), servicesDTO.getLibelle());
        if (verifLibelleServicesDTO.isPresent()) {
            throw new BadRequestAlertException("Le libellé '"+servicesDTO.getLibelle()+"' est déjà utilisé par le service : '"+verifLibelleServicesDTO.get().getLibelle()+"'.", ENTITY_NAME, "libelleexists");
        }
        Instant currentDate = Instant.now();
        servicesDTO.setDate_last_update(currentDate);

        ServicesDTO result = servicesService.save(servicesDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityCreationAlert(ENTITY_NAME, servicesDTO.getId().toString()))
            .body(result);
    }

    /**
     * {@code GET  /services} : get all the services.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of services in body.
     */
    @GetMapping("/services")
    public ResponseEntity<List<ServicesDTO>> getAllServices(Pageable pageable) {
        log.debug("REST request to get a page of Services");
        Page<ServicesDTO> page = servicesService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(page, "/api/services");
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /services/:id} : get the "id" services.
     *
     * @param id the id of the servicesDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the servicesDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/services/{id}")
    public ResponseEntity<ServicesDTO> getServices(@PathVariable Long id) {
        log.debug("REST request to get Services : {}", id);
        Optional<ServicesDTO> servicesDTO = servicesService.findOne(id);
        return ResponseUtil.wrapOrNotFound(servicesDTO);
    }

    /**
     * {@code DELETE  /services/:id} : delete the "id" services.
     *
     * @param id the id of the servicesDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/services/{userId}/{id}")
    public ResponseEntity<Void> deleteServices(@PathVariable Long userId, @PathVariable Long id) {
        log.debug("REST request to delete Services : {}", id);
        Optional<ServicesDTO> servicesDTO = servicesService.findOne(id);
        if (servicesDTO.isPresent()) {
            if (servicesDTO.get().getEtat() == EtatServices.SUPPRIME) {
                throw new BadRequestAlertException("Le service "+servicesDTO.get().getLibelle()+" est déjà supprimé !", ENTITY_NAME, "serviceDejaSupprime"); 
            }
        } else {
            throw new BadRequestAlertException("Service introuvable !", ENTITY_NAME, "serviceIntrouvable");
        }
        Instant currentDate = Instant.now();

        servicesDTO.get().setEtat(EtatServices.SUPPRIME);
        servicesDTO.get().setDate_last_update(currentDate);
        servicesDTO.get().setId_last_user_update(userId);

        servicesService.save(servicesDTO.get());
        return ResponseEntity.noContent().headers(HeaderUtil.createEntityDeletionAlert(ENTITY_NAME, id.toString())).build();
    }


    /**
     * GET /services/recherche : get all the services By Structure and motCles.
     *
     * @param structureId the id of structure
     * @param motCles the code or libelle
     * @param pageable the pagination information
     * @return the ResponseEntity with status 200 (OK) and the list of services in body
     */
    @GetMapping("/services/recherche")
    public ResponseEntity<List<ServicesDTO>> getServicesByStructureAndMotcles(
            Long structureId, String motCles, Pageable pageable) {
        log.debug("REST request to get All of Services By critères");
        // Enlever les espaces des critères de recherches
        motCles = motCles.trim();

        Page<ServicesDTO> page = servicesService.findByStructureAndMotcles(structureId, !motCles.equals("") ? motCles : null, pageable);

        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(page, "/api/services/recherche");
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * GET /services/recherche : get all the services By Structure and motCles.
     *
     * @param structureId the id of structure
     * @return the ResponseEntity with status 200 (OK) and the list of services in body
     */
    @GetMapping("/services/structure/{structureId}")
    public List<ServicesDTO> getServicesByStructure(@PathVariable Long structureId) {
        log.debug("REST request to get All of Services By critères");

        return servicesService.findByStructure(structureId);
    }

}
