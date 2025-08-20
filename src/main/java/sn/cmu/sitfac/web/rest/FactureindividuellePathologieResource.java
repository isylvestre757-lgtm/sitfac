package sn.cmu.sitfac.web.rest;
import sn.cmu.sitfac.service.FactureindividuellePathologieService;
import sn.cmu.sitfac.web.rest.errors.BadRequestAlertException;
import sn.cmu.sitfac.web.rest.util.HeaderUtil;
import sn.cmu.sitfac.web.rest.util.PaginationUtil;
import sn.cmu.sitfac.service.dto.FactureindividuellePathologieDTO;
import io.github.jhipster.web.util.ResponseUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.net.URISyntaxException;

import java.util.List;
import java.util.Optional;

/**
 * REST controller for managing FactureindividuellePathologie.
 */
@RestController
@RequestMapping("/api")
public class FactureindividuellePathologieResource {

    private final Logger log = LoggerFactory.getLogger(FactureindividuellePathologieResource.class);

    private static final String ENTITY_NAME = "sitfacFactureindividuellePathologie";

    private final FactureindividuellePathologieService factureindividuellePathologieService;

    public FactureindividuellePathologieResource(FactureindividuellePathologieService factureindividuellePathologieService) {
        this.factureindividuellePathologieService = factureindividuellePathologieService;
    }

    /**
     * POST  /factureindividuelle-pathologies : Create a new factureindividuellePathologie.
     *
     * @param factureindividuellePathologieDTO the factureindividuellePathologieDTO to create
     * @return the ResponseEntity with status 201 (Created) and with body the new factureindividuellePathologieDTO, or with status 400 (Bad Request) if the factureindividuellePathologie has already an ID
     * @throws URISyntaxException if the Location URI syntax is incorrect
     */
    @PostMapping("/factureindividuelle-pathologies")
    public ResponseEntity<FactureindividuellePathologieDTO> createFactureindividuellePathologie(@RequestBody FactureindividuellePathologieDTO factureindividuellePathologieDTO) throws URISyntaxException {
        log.debug("REST request to save FactureindividuellePathologie : {}", factureindividuellePathologieDTO);
        if (factureindividuellePathologieDTO.getId() != null) {
            throw new BadRequestAlertException("A new factureindividuellePathologie cannot already have an ID", ENTITY_NAME, "idexists");
        }
        FactureindividuellePathologieDTO result = factureindividuellePathologieService.save(factureindividuellePathologieDTO);
        return ResponseEntity.created(new URI("/api/factureindividuelle-pathologies/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(ENTITY_NAME, result.getId().toString()))
            .body(result);
    }

    /**
     * PUT  /factureindividuelle-pathologies : Updates an existing factureindividuellePathologie.
     *
     * @param factureindividuellePathologieDTO the factureindividuellePathologieDTO to update
     * @return the ResponseEntity with status 200 (OK) and with body the updated factureindividuellePathologieDTO,
     * or with status 400 (Bad Request) if the factureindividuellePathologieDTO is not valid,
     * or with status 500 (Internal Server Error) if the factureindividuellePathologieDTO couldn't be updated
     * @throws URISyntaxException if the Location URI syntax is incorrect
     */
    @PutMapping("/factureindividuelle-pathologies")
    public ResponseEntity<FactureindividuellePathologieDTO> updateFactureindividuellePathologie(@RequestBody FactureindividuellePathologieDTO factureindividuellePathologieDTO) throws URISyntaxException {
        log.debug("REST request to update FactureindividuellePathologie : {}", factureindividuellePathologieDTO);
        if (factureindividuellePathologieDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        FactureindividuellePathologieDTO result = factureindividuellePathologieService.save(factureindividuellePathologieDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(ENTITY_NAME, factureindividuellePathologieDTO.getId().toString()))
            .body(result);
    }

    /**
     * GET  /factureindividuelle-pathologies : get all the factureindividuellePathologies.
     *
     * @param pageable the pagination information
     * @return the ResponseEntity with status 200 (OK) and the list of factureindividuellePathologies in body
     */
    @GetMapping("/factureindividuelle-pathologies")
    public ResponseEntity<List<FactureindividuellePathologieDTO>> getAllFactureindividuellePathologies(Pageable pageable) {
        log.debug("REST request to get a page of FactureindividuellePathologies");
        Page<FactureindividuellePathologieDTO> page = factureindividuellePathologieService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(page, "/api/factureindividuelle-pathologies");
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * GET  /factureindividuelle-pathologies/:id : get the "id" factureindividuellePathologie.
     *
     * @param id the id of the factureindividuellePathologieDTO to retrieve
     * @return the ResponseEntity with status 200 (OK) and with body the factureindividuellePathologieDTO, or with status 404 (Not Found)
     */
    @GetMapping("/factureindividuelle-pathologies/{id}")
    public ResponseEntity<FactureindividuellePathologieDTO> getFactureindividuellePathologie(@PathVariable Long id) {
        log.debug("REST request to get FactureindividuellePathologie : {}", id);
        Optional<FactureindividuellePathologieDTO> factureindividuellePathologieDTO = factureindividuellePathologieService.findOne(id);
        return ResponseUtil.wrapOrNotFound(factureindividuellePathologieDTO);
    }

    /**
     * DELETE  /factureindividuelle-pathologies/:id : delete the "id" factureindividuellePathologie.
     *
     * @param id the id of the factureindividuellePathologieDTO to delete
     * @return the ResponseEntity with status 200 (OK)
     */
    @DeleteMapping("/factureindividuelle-pathologies/{id}")
    public ResponseEntity<Void> deleteFactureindividuellePathologie(@PathVariable Long id) {
        log.debug("REST request to delete FactureindividuellePathologie : {}", id);
        factureindividuellePathologieService.delete(id);
        return ResponseEntity.ok().headers(HeaderUtil.createEntityDeletionAlert(ENTITY_NAME, id.toString())).build();
    }
}
