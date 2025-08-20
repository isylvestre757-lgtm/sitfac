package sn.cmu.sitfac.web.rest;
import sn.cmu.sitfac.service.FactureIndividuelRejetService;
import sn.cmu.sitfac.web.rest.errors.BadRequestAlertException;
import sn.cmu.sitfac.web.rest.util.HeaderUtil;
import sn.cmu.sitfac.web.rest.util.PaginationUtil;
import sn.cmu.sitfac.service.dto.FactureIndividuelRejetDTO;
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
 * REST controller for managing FactureIndividuelRejet.
 */
@RestController
@RequestMapping("/api")
public class FactureIndividuelRejetResource {

    private final Logger log = LoggerFactory.getLogger(FactureIndividuelRejetResource.class);

    private static final String ENTITY_NAME = "sitfacFactureIndividuelRejet";

    private final FactureIndividuelRejetService factureIndividuelRejetService;

    public FactureIndividuelRejetResource(FactureIndividuelRejetService factureIndividuelRejetService) {
        this.factureIndividuelRejetService = factureIndividuelRejetService;
    }

    /**
     * POST  /facture-individuel-rejets : Create a new factureIndividuelRejet.
     *
     * @param factureIndividuelRejetDTO the factureIndividuelRejetDTO to create
     * @return the ResponseEntity with status 201 (Created) and with body the new factureIndividuelRejetDTO, or with status 400 (Bad Request) if the factureIndividuelRejet has already an ID
     * @throws URISyntaxException if the Location URI syntax is incorrect
     */
    @PostMapping("/facture-individuel-rejets")
    public ResponseEntity<FactureIndividuelRejetDTO> createFactureIndividuelRejet(@RequestBody FactureIndividuelRejetDTO factureIndividuelRejetDTO) throws URISyntaxException {
        log.debug("REST request to save FactureIndividuelRejet : {}", factureIndividuelRejetDTO);
        if (factureIndividuelRejetDTO.getId() != null) {
            throw new BadRequestAlertException("A new factureIndividuelRejet cannot already have an ID", ENTITY_NAME, "idexists");
        }
        FactureIndividuelRejetDTO result = factureIndividuelRejetService.save(factureIndividuelRejetDTO);
        return ResponseEntity.created(new URI("/api/facture-individuel-rejets/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(ENTITY_NAME, result.getId().toString()))
            .body(result);
    }

    /**
     * PUT  /facture-individuel-rejets : Updates an existing factureIndividuelRejet.
     *
     * @param factureIndividuelRejetDTO the factureIndividuelRejetDTO to update
     * @return the ResponseEntity with status 200 (OK) and with body the updated factureIndividuelRejetDTO,
     * or with status 400 (Bad Request) if the factureIndividuelRejetDTO is not valid,
     * or with status 500 (Internal Server Error) if the factureIndividuelRejetDTO couldn't be updated
     * @throws URISyntaxException if the Location URI syntax is incorrect
     */
    @PutMapping("/facture-individuel-rejets")
    public ResponseEntity<FactureIndividuelRejetDTO> updateFactureIndividuelRejet(@RequestBody FactureIndividuelRejetDTO factureIndividuelRejetDTO) throws URISyntaxException {
        log.debug("REST request to update FactureIndividuelRejet : {}", factureIndividuelRejetDTO);
        if (factureIndividuelRejetDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        FactureIndividuelRejetDTO result = factureIndividuelRejetService.save(factureIndividuelRejetDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(ENTITY_NAME, factureIndividuelRejetDTO.getId().toString()))
            .body(result);
    }

    /**
     * GET  /facture-individuel-rejets : get all the factureIndividuelRejets.
     *
     * @param pageable the pagination information
     * @return the ResponseEntity with status 200 (OK) and the list of factureIndividuelRejets in body
     */
    @GetMapping("/facture-individuel-rejets")
    public ResponseEntity<List<FactureIndividuelRejetDTO>> getAllFactureIndividuelRejets(Pageable pageable) {
        log.debug("REST request to get a page of FactureIndividuelRejets");
        Page<FactureIndividuelRejetDTO> page = factureIndividuelRejetService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(page, "/api/facture-individuel-rejets");
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * GET  /facture-individuel-rejets/:id : get the "id" factureIndividuelRejet.
     *
     * @param id the id of the factureIndividuelRejetDTO to retrieve
     * @return the ResponseEntity with status 200 (OK) and with body the factureIndividuelRejetDTO, or with status 404 (Not Found)
     */
    @GetMapping("/facture-individuel-rejets/{id}")
    public ResponseEntity<FactureIndividuelRejetDTO> getFactureIndividuelRejet(@PathVariable Long id) {
        log.debug("REST request to get FactureIndividuelRejet : {}", id);
        Optional<FactureIndividuelRejetDTO> factureIndividuelRejetDTO = factureIndividuelRejetService.findOne(id);
        return ResponseUtil.wrapOrNotFound(factureIndividuelRejetDTO);
    }

    /**
     * DELETE  /facture-individuel-rejets/:id : delete the "id" factureIndividuelRejet.
     *
     * @param id the id of the factureIndividuelRejetDTO to delete
     * @return the ResponseEntity with status 200 (OK)
     */
    @DeleteMapping("/facture-individuel-rejets/{id}")
    public ResponseEntity<Void> deleteFactureIndividuelRejet(@PathVariable Long id) {
        log.debug("REST request to delete FactureIndividuelRejet : {}", id);
        factureIndividuelRejetService.delete(id);
        return ResponseEntity.ok().headers(HeaderUtil.createEntityDeletionAlert(ENTITY_NAME, id.toString())).build();
    }
}
