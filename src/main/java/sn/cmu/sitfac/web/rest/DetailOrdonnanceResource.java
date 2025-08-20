package sn.cmu.sitfac.web.rest;
import sn.cmu.sitfac.service.DetailOrdonnanceService;
import sn.cmu.sitfac.web.rest.errors.BadRequestAlertException;
import sn.cmu.sitfac.web.rest.util.HeaderUtil;
import sn.cmu.sitfac.web.rest.util.PaginationUtil;
import sn.cmu.sitfac.service.dto.DetailOrdonnanceDTO;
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
 * REST controller for managing DetailOrdonnance.
 */
@RestController
@RequestMapping("/api")
public class DetailOrdonnanceResource {

    private final Logger log = LoggerFactory.getLogger(DetailOrdonnanceResource.class);

    private static final String ENTITY_NAME = "sitfacDetailOrdonnance";

    private final DetailOrdonnanceService detailOrdonnanceService;

    public DetailOrdonnanceResource(DetailOrdonnanceService detailOrdonnanceService) {
        this.detailOrdonnanceService = detailOrdonnanceService;
    }

    /**
     * POST  /detail-ordonnances : Create a new detailOrdonnance.
     *
     * @param detailOrdonnanceDTO the detailOrdonnanceDTO to create
     * @return the ResponseEntity with status 201 (Created) and with body the new detailOrdonnanceDTO, or with status 400 (Bad Request) if the detailOrdonnance has already an ID
     * @throws URISyntaxException if the Location URI syntax is incorrect
     */
    @PostMapping("/detail-ordonnances")
    public ResponseEntity<DetailOrdonnanceDTO> createDetailOrdonnance(@RequestBody DetailOrdonnanceDTO detailOrdonnanceDTO) throws URISyntaxException {
        log.debug("REST request to save DetailOrdonnance : {}", detailOrdonnanceDTO);
        if (detailOrdonnanceDTO.getId() != null) {
            throw new BadRequestAlertException("A new detailOrdonnance cannot already have an ID", ENTITY_NAME, "idexists");
        }
        DetailOrdonnanceDTO result = detailOrdonnanceService.save(detailOrdonnanceDTO);
        return ResponseEntity.created(new URI("/api/detail-ordonnances/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(ENTITY_NAME, result.getId().toString()))
            .body(result);
    }

    /**
     * PUT  /detail-ordonnances : Updates an existing detailOrdonnance.
     *
     * @param detailOrdonnanceDTO the detailOrdonnanceDTO to update
     * @return the ResponseEntity with status 200 (OK) and with body the updated detailOrdonnanceDTO,
     * or with status 400 (Bad Request) if the detailOrdonnanceDTO is not valid,
     * or with status 500 (Internal Server Error) if the detailOrdonnanceDTO couldn't be updated
     * @throws URISyntaxException if the Location URI syntax is incorrect
     */
    @PutMapping("/detail-ordonnances")
    public ResponseEntity<DetailOrdonnanceDTO> updateDetailOrdonnance(@RequestBody DetailOrdonnanceDTO detailOrdonnanceDTO) throws URISyntaxException {
        log.debug("REST request to update DetailOrdonnance : {}", detailOrdonnanceDTO);
        if (detailOrdonnanceDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        DetailOrdonnanceDTO result = detailOrdonnanceService.save(detailOrdonnanceDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(ENTITY_NAME, detailOrdonnanceDTO.getId().toString()))
            .body(result);
    }

    /**
     * GET  /detail-ordonnances : get all the detailOrdonnances.
     *
     * @param pageable the pagination information
     * @return the ResponseEntity with status 200 (OK) and the list of detailOrdonnances in body
     */
    @GetMapping("/detail-ordonnances")
    public ResponseEntity<List<DetailOrdonnanceDTO>> getAllDetailOrdonnances(Pageable pageable) {
        log.debug("REST request to get a page of DetailOrdonnances");
        Page<DetailOrdonnanceDTO> page = detailOrdonnanceService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(page, "/api/detail-ordonnances");
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * GET  /detail-ordonnances/:id : get the "id" detailOrdonnance.
     *
     * @param id the id of the detailOrdonnanceDTO to retrieve
     * @return the ResponseEntity with status 200 (OK) and with body the detailOrdonnanceDTO, or with status 404 (Not Found)
     */
    @GetMapping("/detail-ordonnances/{id}")
    public ResponseEntity<DetailOrdonnanceDTO> getDetailOrdonnance(@PathVariable Long id) {
        log.debug("REST request to get DetailOrdonnance : {}", id);
        Optional<DetailOrdonnanceDTO> detailOrdonnanceDTO = detailOrdonnanceService.findOne(id);
        return ResponseUtil.wrapOrNotFound(detailOrdonnanceDTO);
    }

    /**
     * DELETE  /detail-ordonnances/:id : delete the "id" detailOrdonnance.
     *
     * @param id the id of the detailOrdonnanceDTO to delete
     * @return the ResponseEntity with status 200 (OK)
     */
    @DeleteMapping("/detail-ordonnances/{id}")
    public ResponseEntity<Void> deleteDetailOrdonnance(@PathVariable Long id) {
        log.debug("REST request to delete DetailOrdonnance : {}", id);
        detailOrdonnanceService.delete(id);
        return ResponseEntity.ok().headers(HeaderUtil.createEntityDeletionAlert(ENTITY_NAME, id.toString())).build();
    }
}
