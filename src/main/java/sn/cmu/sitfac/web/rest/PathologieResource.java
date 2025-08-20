package sn.cmu.sitfac.web.rest;
import sn.cmu.sitfac.service.PathologieService;
import sn.cmu.sitfac.web.rest.errors.BadRequestAlertException;
import sn.cmu.sitfac.web.rest.util.HeaderUtil;
import sn.cmu.sitfac.web.rest.util.PaginationUtil;
import sn.cmu.sitfac.service.dto.PathologieDTO;
import io.github.jhipster.web.util.ResponseUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.net.URI;
import java.net.URISyntaxException;

import java.util.List;
import java.util.Optional;

/**
 * REST controller for managing Pathologie.
 */
@RestController
@RequestMapping("/api")
public class PathologieResource {

    private final Logger log = LoggerFactory.getLogger(PathologieResource.class);

    private static final String ENTITY_NAME = "sitfacPathologie";

    private final PathologieService pathologieService;

    public PathologieResource(PathologieService pathologieService) {
        this.pathologieService = pathologieService;
    }

    /**
     * POST  /pathologies : Create a new pathologie.
     *
     * @param pathologieDTO the pathologieDTO to create
     * @return the ResponseEntity with status 201 (Created) and with body the new pathologieDTO, or with status 400 (Bad Request) if the pathologie has already an ID
     * @throws URISyntaxException if the Location URI syntax is incorrect
     */
    @PostMapping("/pathologies")
    public ResponseEntity<PathologieDTO> createPathologie(@Valid @RequestBody PathologieDTO pathologieDTO) throws URISyntaxException {
        log.debug("REST request to save Pathologie : {}", pathologieDTO);
        if (pathologieDTO.getId() != null) {
            throw new BadRequestAlertException("A new pathologie cannot already have an ID", ENTITY_NAME, "idexists");
        }
        PathologieDTO result = pathologieService.save(pathologieDTO);
        return ResponseEntity.created(new URI("/api/pathologies/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(ENTITY_NAME, result.getId().toString()))
            .body(result);
    }

    /**
     * PUT  /pathologies : Updates an existing pathologie.
     *
     * @param pathologieDTO the pathologieDTO to update
     * @return the ResponseEntity with status 200 (OK) and with body the updated pathologieDTO,
     * or with status 400 (Bad Request) if the pathologieDTO is not valid,
     * or with status 500 (Internal Server Error) if the pathologieDTO couldn't be updated
     * @throws URISyntaxException if the Location URI syntax is incorrect
     */
    @PutMapping("/pathologies")
    public ResponseEntity<PathologieDTO> updatePathologie(@Valid @RequestBody PathologieDTO pathologieDTO) throws URISyntaxException {
        log.debug("REST request to update Pathologie : {}", pathologieDTO);
        if (pathologieDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        PathologieDTO result = pathologieService.save(pathologieDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(ENTITY_NAME, pathologieDTO.getId().toString()))
            .body(result);
    }

    /**
     * GET  /pathologies : get all the pathologies.
     *
     * @param pageable the pagination information
     * @return the ResponseEntity with status 200 (OK) and the list of pathologies in body
     */
    @GetMapping("/pathologies")
    public ResponseEntity<List<PathologieDTO>> getAllPathologies(Pageable pageable) {
        log.debug("REST request to get a page of Pathologies");
        Page<PathologieDTO> page = pathologieService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(page, "/api/pathologies");
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * GET  /pathologies/:id : get the "id" pathologie.
     *
     * @param id the id of the pathologieDTO to retrieve
     * @return the ResponseEntity with status 200 (OK) and with body the pathologieDTO, or with status 404 (Not Found)
     */
    @GetMapping("/pathologies/{id}")
    public ResponseEntity<PathologieDTO> getPathologie(@PathVariable Long id) {
        log.debug("REST request to get Pathologie : {}", id);
        Optional<PathologieDTO> pathologieDTO = pathologieService.findOne(id);
        return ResponseUtil.wrapOrNotFound(pathologieDTO);
    }

    /**
     * DELETE  /pathologies/:id : delete the "id" pathologie.
     *
     * @param id the id of the pathologieDTO to delete
     * @return the ResponseEntity with status 200 (OK)
     */
    @DeleteMapping("/pathologies/{id}")
    public ResponseEntity<Void> deletePathologie(@PathVariable Long id) {
        log.debug("REST request to delete Pathologie : {}", id);
        pathologieService.delete(id);
        return ResponseEntity.ok().headers(HeaderUtil.createEntityDeletionAlert(ENTITY_NAME, id.toString())).build();
    }

    /**
     * GET  /pathologies/libelle : get all the pathologies by libelle.
     *
     * @param libelle
     * @return the ResponseEntity with status 200 (OK) and the list of pathologies in body
     */
    @GetMapping("/pathologies/libelle")
    public List<PathologieDTO> getPathologiesByLibelle(@RequestParam(value = "libelle") String libelle) {
        log.debug("REST request to get List of Pathologies by Libelle : {}", libelle);
    
        return pathologieService.getPathologiesByLibelle(libelle);
    }
}
