package sn.cmu.sitfac.web.rest;
import sn.cmu.sitfac.service.DetailFactureGlobalService;
import sn.cmu.sitfac.web.rest.errors.BadRequestAlertException;
import sn.cmu.sitfac.web.rest.util.HeaderUtil;
import sn.cmu.sitfac.web.rest.util.PaginationUtil;
import sn.cmu.sitfac.service.dto.DetailFactureGlobalDTO;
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
 * REST controller for managing DetailFactureGlobal.
 */
@RestController
@RequestMapping("/api")
public class DetailFactureGlobalResource {

    private final Logger log = LoggerFactory.getLogger(DetailFactureGlobalResource.class);

    private static final String ENTITY_NAME = "sitfacDetailFactureGlobal";

    private final DetailFactureGlobalService detailFactureGlobalService;

    public DetailFactureGlobalResource(DetailFactureGlobalService detailFactureGlobalService) {
        this.detailFactureGlobalService = detailFactureGlobalService;
    }

    /**
     * POST  /detail-facture-globals : Create a new detailFactureGlobal.
     *
     * @param detailFactureGlobalDTO the detailFactureGlobalDTO to create
     * @return the ResponseEntity with status 201 (Created) and with body the new detailFactureGlobalDTO, or with status 400 (Bad Request) if the detailFactureGlobal has already an ID
     * @throws URISyntaxException if the Location URI syntax is incorrect
     */
    @PostMapping("/detail-facture-globals")
    public ResponseEntity<DetailFactureGlobalDTO> createDetailFactureGlobal(@Valid @RequestBody DetailFactureGlobalDTO detailFactureGlobalDTO) throws URISyntaxException {
        log.debug("REST request to save DetailFactureGlobal : {}", detailFactureGlobalDTO);
        if (detailFactureGlobalDTO.getId() != null) {
            throw new BadRequestAlertException("A new detailFactureGlobal cannot already have an ID", ENTITY_NAME, "idexists");
        }
        DetailFactureGlobalDTO result = detailFactureGlobalService.save(detailFactureGlobalDTO);
        return ResponseEntity.created(new URI("/api/detail-facture-globals/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(ENTITY_NAME, result.getId().toString()))
            .body(result);
    }

    /**
     * PUT  /detail-facture-globals : Updates an existing detailFactureGlobal.
     *
     * @param detailFactureGlobalDTO the detailFactureGlobalDTO to update
     * @return the ResponseEntity with status 200 (OK) and with body the updated detailFactureGlobalDTO,
     * or with status 400 (Bad Request) if the detailFactureGlobalDTO is not valid,
     * or with status 500 (Internal Server Error) if the detailFactureGlobalDTO couldn't be updated
     * @throws URISyntaxException if the Location URI syntax is incorrect
     */
    @PutMapping("/detail-facture-globals")
    public ResponseEntity<DetailFactureGlobalDTO> updateDetailFactureGlobal(@Valid @RequestBody DetailFactureGlobalDTO detailFactureGlobalDTO) throws URISyntaxException {
        log.debug("REST request to update DetailFactureGlobal : {}", detailFactureGlobalDTO);
        if (detailFactureGlobalDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        DetailFactureGlobalDTO result = detailFactureGlobalService.save(detailFactureGlobalDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(ENTITY_NAME, detailFactureGlobalDTO.getId().toString()))
            .body(result);
    }

    /**
     * GET  /detail-facture-globals : get all the detailFactureGlobals.
     *
     * @param pageable the pagination information
     * @return the ResponseEntity with status 200 (OK) and the list of detailFactureGlobals in body
     */
    @GetMapping("/detail-facture-globals")
    public ResponseEntity<List<DetailFactureGlobalDTO>> getAllDetailFactureGlobals(Pageable pageable) {
        log.debug("REST request to get a page of DetailFactureGlobals");
        Page<DetailFactureGlobalDTO> page = detailFactureGlobalService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(page, "/api/detail-facture-globals");
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * GET  /detail-facture-globals/:id : get the "id" detailFactureGlobal.
     *
     * @param id the id of the detailFactureGlobalDTO to retrieve
     * @return the ResponseEntity with status 200 (OK) and with body the detailFactureGlobalDTO, or with status 404 (Not Found)
     */
    @GetMapping("/detail-facture-globals/{id}")
    public ResponseEntity<DetailFactureGlobalDTO> getDetailFactureGlobal(@PathVariable Long id) {
        log.debug("REST request to get DetailFactureGlobal : {}", id);
        Optional<DetailFactureGlobalDTO> detailFactureGlobalDTO = detailFactureGlobalService.findOne(id);
        return ResponseUtil.wrapOrNotFound(detailFactureGlobalDTO);
    }

    /**
     * DELETE  /detail-facture-globals/:id : delete the "id" detailFactureGlobal.
     *
     * @param id the id of the detailFactureGlobalDTO to delete
     * @return the ResponseEntity with status 200 (OK)
     */
    @DeleteMapping("/detail-facture-globals/{id}")
    public ResponseEntity<Void> deleteDetailFactureGlobal(@PathVariable Long id) {
        log.debug("REST request to delete DetailFactureGlobal : {}", id);
        detailFactureGlobalService.delete(id);
        return ResponseEntity.ok().headers(HeaderUtil.createEntityDeletionAlert(ENTITY_NAME, id.toString())).build();
    }

    @GetMapping("/detail-facture-globals/total-facture-indiv-rejetee")
    public Long getTotalFactureIndivRejetee(@RequestParam(value = "factureGlobaleId") Long factureGlobaleId){
        log.debug("Total Facture individuelle rejetees = {}", factureGlobaleId);
        return detailFactureGlobalService.findTotalFactureIndivRejetee(factureGlobaleId);
    }
}
