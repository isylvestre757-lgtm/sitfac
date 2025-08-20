package sn.cmu.sitfac.web.rest;
import sn.cmu.sitfac.service.MotifRejetFactureService;
import sn.cmu.sitfac.web.rest.errors.BadRequestAlertException;
import sn.cmu.sitfac.web.rest.util.HeaderUtil;
import sn.cmu.sitfac.web.rest.util.PaginationUtil;
import sn.cmu.sitfac.service.dto.MotifRejetFactureDTO;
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
 * REST controller for managing MotifRejetFacture.
 */
@RestController
@RequestMapping("/api")
public class MotifRejetFactureResource {

    private final Logger log = LoggerFactory.getLogger(MotifRejetFactureResource.class);

    private static final String ENTITY_NAME = "sitfacMotifRejetFacture";

    private final MotifRejetFactureService motifRejetFactureService;

    public MotifRejetFactureResource(MotifRejetFactureService motifRejetFactureService) {
        this.motifRejetFactureService = motifRejetFactureService;
    }

    /**
     * POST  /motif-rejet-factures : Create a new motifRejetFacture.
     *
     * @param motifRejetFactureDTO the motifRejetFactureDTO to create
     * @return the ResponseEntity with status 201 (Created) and with body the new motifRejetFactureDTO, or with status 400 (Bad Request) if the motifRejetFacture has already an ID
     * @throws URISyntaxException if the Location URI syntax is incorrect
     */
    @PostMapping("/motif-rejet-factures")
    public ResponseEntity<MotifRejetFactureDTO> createMotifRejetFacture(@RequestBody MotifRejetFactureDTO motifRejetFactureDTO) throws URISyntaxException {
        log.debug("REST request to save MotifRejetFacture : {}", motifRejetFactureDTO);
        if (motifRejetFactureDTO.getId() != null) {
            throw new BadRequestAlertException("A new motifRejetFacture cannot already have an ID", ENTITY_NAME, "idexists");
        }
        MotifRejetFactureDTO result = motifRejetFactureService.save(motifRejetFactureDTO);
        return ResponseEntity.created(new URI("/api/motif-rejet-factures/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(ENTITY_NAME, result.getId().toString()))
            .body(result);
    }

    /**
     * PUT  /motif-rejet-factures : Updates an existing motifRejetFacture.
     *
     * @param motifRejetFactureDTO the motifRejetFactureDTO to update
     * @return the ResponseEntity with status 200 (OK) and with body the updated motifRejetFactureDTO,
     * or with status 400 (Bad Request) if the motifRejetFactureDTO is not valid,
     * or with status 500 (Internal Server Error) if the motifRejetFactureDTO couldn't be updated
     * @throws URISyntaxException if the Location URI syntax is incorrect
     */
    @PutMapping("/motif-rejet-factures")
    public ResponseEntity<MotifRejetFactureDTO> updateMotifRejetFacture(@RequestBody MotifRejetFactureDTO motifRejetFactureDTO) throws URISyntaxException {
        log.debug("REST request to update MotifRejetFacture : {}", motifRejetFactureDTO);
        if (motifRejetFactureDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        MotifRejetFactureDTO result = motifRejetFactureService.save(motifRejetFactureDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(ENTITY_NAME, motifRejetFactureDTO.getId().toString()))
            .body(result);
    }

    /**
     * GET  /motif-rejet-factures : get all the motifRejetFactures.
     *
     * @param pageable the pagination information
     * @return the ResponseEntity with status 200 (OK) and the list of motifRejetFactures in body
     */
    @GetMapping("/motif-rejet-factures")
    public ResponseEntity<List<MotifRejetFactureDTO>> getAllMotifRejetFactures(Pageable pageable) {
        log.debug("REST request to get a page of MotifRejetFactures");
        Page<MotifRejetFactureDTO> page = motifRejetFactureService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(page, "/api/motif-rejet-factures");
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * GET  /motif-rejet-factures/:id : get the "id" motifRejetFacture.
     *
     * @param id the id of the motifRejetFactureDTO to retrieve
     * @return the ResponseEntity with status 200 (OK) and with body the motifRejetFactureDTO, or with status 404 (Not Found)
     */
    @GetMapping("/motif-rejet-factures/{id}")
    public ResponseEntity<MotifRejetFactureDTO> getMotifRejetFacture(@PathVariable Long id) {
        log.debug("REST request to get MotifRejetFacture : {}", id);
        Optional<MotifRejetFactureDTO> motifRejetFactureDTO = motifRejetFactureService.findOne(id);
        return ResponseUtil.wrapOrNotFound(motifRejetFactureDTO);
    }

    /**
     * DELETE  /motif-rejet-factures/:id : delete the "id" motifRejetFacture.
     *
     * @param id the id of the motifRejetFactureDTO to delete
     * @return the ResponseEntity with status 200 (OK)
     */
    @DeleteMapping("/motif-rejet-factures/{id}")
    public ResponseEntity<Void> deleteMotifRejetFacture(@PathVariable Long id) {
        log.debug("REST request to delete MotifRejetFacture : {}", id);
        motifRejetFactureService.delete(id);
        return ResponseEntity.ok().headers(HeaderUtil.createEntityDeletionAlert(ENTITY_NAME, id.toString())).build();
    }
}
