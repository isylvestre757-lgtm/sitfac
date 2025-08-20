package sn.cmu.sitfac.web.rest;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import io.github.jhipster.web.util.ResponseUtil;
import sn.cmu.sitfac.repository.DetailFactureIndivRepository;
import sn.cmu.sitfac.service.DetailFactureIndivService;
import sn.cmu.sitfac.service.dto.DetailFactureIndivDTO;
import sn.cmu.sitfac.web.rest.errors.BadRequestAlertException;
import sn.cmu.sitfac.web.rest.util.HeaderUtil;
import sn.cmu.sitfac.web.rest.util.PaginationUtil;

/**
 * REST controller for managing {@link sn.cmu.sitfac.domain.DetailFactureIndiv}.
 */
@RestController
@RequestMapping("/api")
public class DetailFactureIndivResource {

    private final Logger log = LoggerFactory.getLogger(DetailFactureIndivResource.class);

    private static final String ENTITY_NAME = "sitfacDetailFactureIndiv";

    // @Value("${jhipster.clientApp.name}")
    // private String applicationName;

    private final DetailFactureIndivService detailFactureIndivService;

    private final DetailFactureIndivRepository detailFactureIndivRepository;

    public DetailFactureIndivResource(
        DetailFactureIndivService detailFactureIndivService,
        DetailFactureIndivRepository detailFactureIndivRepository
    ) {
        this.detailFactureIndivService = detailFactureIndivService;
        this.detailFactureIndivRepository = detailFactureIndivRepository;
    }

    /**
     * {@code POST  /detail-facture-indivs} : Create a new detailFactureIndiv.
     *
     * @param detailFactureIndivDTO the detailFactureIndivDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new detailFactureIndivDTO, or with status {@code 400 (Bad Request)} if the detailFactureIndiv has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("/detail-facture-indivs")
    public ResponseEntity<DetailFactureIndivDTO> createDetailFactureIndiv(@RequestBody DetailFactureIndivDTO detailFactureIndivDTO)
        throws URISyntaxException {
        log.debug("REST request to save DetailFactureIndiv : {}", detailFactureIndivDTO);
        if (detailFactureIndivDTO.getId() != null) {
            throw new BadRequestAlertException("A new detailFactureIndiv cannot already have an ID", ENTITY_NAME, "idexists");
        }
        DetailFactureIndivDTO result = detailFactureIndivService.save(detailFactureIndivDTO);
        return ResponseEntity
            .created(new URI("/api/detail-facture-indivs/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(ENTITY_NAME, result.getId().toString()))
            .body(result);
    }

    /**
     * {@code PUT  /detail-facture-indivs/:id} : Updates an existing detailFactureIndiv.
     *
     * @param id the id of the detailFactureIndivDTO to save.
     * @param detailFactureIndivDTO the detailFactureIndivDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated detailFactureIndivDTO,
     * or with status {@code 400 (Bad Request)} if the detailFactureIndivDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the detailFactureIndivDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/detail-facture-indivs/{id}")
    public ResponseEntity<DetailFactureIndivDTO> updateDetailFactureIndiv(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody DetailFactureIndivDTO detailFactureIndivDTO
    ) throws URISyntaxException {
        log.debug("REST request to update DetailFactureIndiv : {}, {}", id, detailFactureIndivDTO);
        if (detailFactureIndivDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, detailFactureIndivDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!detailFactureIndivRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        DetailFactureIndivDTO result = detailFactureIndivService.update(detailFactureIndivDTO);
        return ResponseEntity
            .ok()
            .headers(HeaderUtil.createEntityCreationAlert(ENTITY_NAME, result.getId().toString()))
            .body(result);
    }

    /**
     * {@code PATCH  /detail-facture-indivs/:id} : Partial updates given fields of an existing detailFactureIndiv, field will ignore if it is null
     *
     * @param id the id of the detailFactureIndivDTO to save.
     * @param detailFactureIndivDTO the detailFactureIndivDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated detailFactureIndivDTO,
     * or with status {@code 400 (Bad Request)} if the detailFactureIndivDTO is not valid,
     * or with status {@code 404 (Not Found)} if the detailFactureIndivDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the detailFactureIndivDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/detail-facture-indivs/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<DetailFactureIndivDTO> partialUpdateDetailFactureIndiv(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody DetailFactureIndivDTO detailFactureIndivDTO
    ) throws URISyntaxException {
        log.debug("REST request to partial update DetailFactureIndiv partially : {}, {}", id, detailFactureIndivDTO);
        if (detailFactureIndivDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, detailFactureIndivDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!detailFactureIndivRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<DetailFactureIndivDTO> result = detailFactureIndivService.partialUpdate(detailFactureIndivDTO);

        return ResponseUtil.wrapOrNotFound(result);
    }

    /**
     * {@code GET  /detail-facture-indivs} : get all the detailFactureIndivs.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of detailFactureIndivs in body.
     */
    @GetMapping("/detail-facture-indivs")
    public ResponseEntity<List<DetailFactureIndivDTO>> getAllDetailFactureIndivs(Pageable pageable
    ) {
        log.debug("REST request to get a page of DetailFactureIndivs");
        Page<DetailFactureIndivDTO> page = detailFactureIndivService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(page, "/api/detail-facture-indivs");
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /detail-facture-indivs/:id} : get the "id" detailFactureIndiv.
     *
     * @param id the id of the detailFactureIndivDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the detailFactureIndivDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/detail-facture-indivs/{id}")
    public ResponseEntity<DetailFactureIndivDTO> getDetailFactureIndiv(@PathVariable Long id) {
        log.debug("REST request to get DetailFactureIndiv : {}", id);
        Optional<DetailFactureIndivDTO> detailFactureIndivDTO = detailFactureIndivService.findOne(id);
        return ResponseUtil.wrapOrNotFound(detailFactureIndivDTO);
    }

    /**
     * {@code DELETE  /detail-facture-indivs/:id} : delete the "id" detailFactureIndiv.
     *
     * @param id the id of the detailFactureIndivDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/detail-facture-indivs/{id}")
    public ResponseEntity<Void> deleteDetailFactureIndiv(@PathVariable Long id) {
        log.debug("REST request to delete DetailFactureIndiv : {}", id);
        detailFactureIndivService.delete(id);
        return ResponseEntity.ok().headers(HeaderUtil.createEntityDeletionAlert(ENTITY_NAME, id.toString())).build();
    }
}
