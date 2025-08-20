package sn.cmu.sitfac.web.rest;
import sn.cmu.sitfac.service.NatureFactureService;
import sn.cmu.sitfac.web.rest.errors.BadRequestAlertException;
import sn.cmu.sitfac.web.rest.util.HeaderUtil;
import sn.cmu.sitfac.web.rest.util.PaginationUtil;
import sn.cmu.sitfac.service.dto.NatureFactureDTO;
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
 * REST controller for managing NatureFacture.
 */
@RestController
@RequestMapping("/api")
public class NatureFactureResource {

    private final Logger log = LoggerFactory.getLogger(NatureFactureResource.class);

    private static final String ENTITY_NAME = "sitfacNatureFacture";

    private final NatureFactureService natureFactureService;

    public NatureFactureResource(NatureFactureService natureFactureService) {
        this.natureFactureService = natureFactureService;
    }

    /**
     * POST  /nature-factures : Create a new natureFacture.
     *
     * @param natureFactureDTO the natureFactureDTO to create
     * @return the ResponseEntity with status 201 (Created) and with body the new natureFactureDTO, or with status 400 (Bad Request) if the natureFacture has already an ID
     * @throws URISyntaxException if the Location URI syntax is incorrect
     */
    @PostMapping("/nature-factures")
    public ResponseEntity<NatureFactureDTO> createNatureFacture(@Valid @RequestBody NatureFactureDTO natureFactureDTO) throws URISyntaxException {
        log.debug("REST request to save NatureFacture : {}", natureFactureDTO);
        if (natureFactureDTO.getId() != null) {
            throw new BadRequestAlertException("A new natureFacture cannot already have an ID", ENTITY_NAME, "idexists");
        }
        NatureFactureDTO result = natureFactureService.save(natureFactureDTO);
        return ResponseEntity.created(new URI("/api/nature-factures/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(ENTITY_NAME, result.getId().toString()))
            .body(result);
    }

    /**
     * PUT  /nature-factures : Updates an existing natureFacture.
     *
     * @param natureFactureDTO the natureFactureDTO to update
     * @return the ResponseEntity with status 200 (OK) and with body the updated natureFactureDTO,
     * or with status 400 (Bad Request) if the natureFactureDTO is not valid,
     * or with status 500 (Internal Server Error) if the natureFactureDTO couldn't be updated
     * @throws URISyntaxException if the Location URI syntax is incorrect
     */
    @PutMapping("/nature-factures")
    public ResponseEntity<NatureFactureDTO> updateNatureFacture(@Valid @RequestBody NatureFactureDTO natureFactureDTO) throws URISyntaxException {
        log.debug("REST request to update NatureFacture : {}", natureFactureDTO);
        if (natureFactureDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        NatureFactureDTO result = natureFactureService.save(natureFactureDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(ENTITY_NAME, natureFactureDTO.getId().toString()))
            .body(result);
    }

    /**
     * GET  /nature-factures : get all the natureFactures.
     *
     * @param pageable the pagination information
     * @return the ResponseEntity with status 200 (OK) and the list of natureFactures in body
     */
    @GetMapping("/nature-factures")
    public ResponseEntity<List<NatureFactureDTO>> getAllNatureFactures(Pageable pageable) {
        log.debug("REST request to get a page of NatureFactures");
        Page<NatureFactureDTO> page = natureFactureService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(page, "/api/nature-factures");
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * GET  /nature-factures/:id : get the "id" natureFacture.
     *
     * @param id the id of the natureFactureDTO to retrieve
     * @return the ResponseEntity with status 200 (OK) and with body the natureFactureDTO, or with status 404 (Not Found)
     */
    @GetMapping("/nature-factures/{id}")
    public ResponseEntity<NatureFactureDTO> getNatureFacture(@PathVariable Long id) {
        log.debug("REST request to get NatureFacture : {}", id);
        Optional<NatureFactureDTO> natureFactureDTO = natureFactureService.findOne(id);
        return ResponseUtil.wrapOrNotFound(natureFactureDTO);
    }

    /**
     * DELETE  /nature-factures/:id : delete the "id" natureFacture.
     *
     * @param id the id of the natureFactureDTO to delete
     * @return the ResponseEntity with status 200 (OK)
     */
    @DeleteMapping("/nature-factures/{id}")
    public ResponseEntity<Void> deleteNatureFacture(@PathVariable Long id) {
        log.debug("REST request to delete NatureFacture : {}", id);
        natureFactureService.delete(id);
        return ResponseEntity.ok().headers(HeaderUtil.createEntityDeletionAlert(ENTITY_NAME, id.toString())).build();
    }
}
