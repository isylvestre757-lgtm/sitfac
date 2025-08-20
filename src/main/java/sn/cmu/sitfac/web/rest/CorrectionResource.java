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
import sn.cmu.sitfac.repository.CorrectionRepository;
import sn.cmu.sitfac.service.CorrectionService;
import sn.cmu.sitfac.service.dto.CorrectionDTO;
import sn.cmu.sitfac.web.rest.errors.BadRequestAlertException;
import sn.cmu.sitfac.web.rest.util.HeaderUtil;
import sn.cmu.sitfac.web.rest.util.PaginationUtil;

/**
 * REST controller for managing {@link sn.cmu.sitfac.domain.Correction}.
 */
@RestController
@RequestMapping("/api")
public class CorrectionResource {

    private final Logger log = LoggerFactory.getLogger(CorrectionResource.class);

    private static final String ENTITY_NAME = "sitfacCorrection";

    // @Value("${jhipster.clientApp.name}")
    // private String applicationName;

    private final CorrectionService correctionService;

    private final CorrectionRepository correctionRepository;

    public CorrectionResource(CorrectionService correctionService, CorrectionRepository correctionRepository) {
        this.correctionService = correctionService;
        this.correctionRepository = correctionRepository;
    }

    /**
     * {@code POST  /corrections} : Create a new correction.
     *
     * @param correctionDTO the correctionDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new correctionDTO, or with status {@code 400 (Bad Request)} if the correction has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("/corrections")
    public ResponseEntity<CorrectionDTO> createCorrection(@RequestBody CorrectionDTO correctionDTO) throws URISyntaxException {
        log.debug("REST request to save Correction : {}", correctionDTO);
        if (correctionDTO.getId() != null) {
            throw new BadRequestAlertException("A new correction cannot already have an ID", ENTITY_NAME, "idexists");
        }
        CorrectionDTO result = correctionService.save(correctionDTO);
        return ResponseEntity
            .created(new URI("/api/corrections/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(ENTITY_NAME, result.getId().toString()))
            .body(result);
    }

    /**
     * {@code PUT  /corrections/:id} : Updates an existing correction.
     *
     * @param id the id of the correctionDTO to save.
     * @param correctionDTO the correctionDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated correctionDTO,
     * or with status {@code 400 (Bad Request)} if the correctionDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the correctionDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/corrections/{id}")
    public ResponseEntity<CorrectionDTO> updateCorrection(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody CorrectionDTO correctionDTO
    ) throws URISyntaxException {
        log.debug("REST request to update Correction : {}, {}", id, correctionDTO);
        if (correctionDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, correctionDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!correctionRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        CorrectionDTO result = correctionService.update(correctionDTO);
        return ResponseEntity
            .ok()
            .headers(HeaderUtil.createEntityCreationAlert(ENTITY_NAME, result.getId().toString()))
            .body(result);
    }

    /**
     * {@code PATCH  /corrections/:id} : Partial updates given fields of an existing correction, field will ignore if it is null
     *
     * @param id the id of the correctionDTO to save.
     * @param correctionDTO the correctionDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated correctionDTO,
     * or with status {@code 400 (Bad Request)} if the correctionDTO is not valid,
     * or with status {@code 404 (Not Found)} if the correctionDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the correctionDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/corrections/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<CorrectionDTO> partialUpdateCorrection(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody CorrectionDTO correctionDTO
    ) throws URISyntaxException {
        log.debug("REST request to partial update Correction partially : {}, {}", id, correctionDTO);
        if (correctionDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, correctionDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!correctionRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<CorrectionDTO> result = correctionService.partialUpdate(correctionDTO);

        return ResponseUtil.wrapOrNotFound(result);
    }

    /**
     * {@code GET  /corrections} : get all the corrections.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of corrections in body.
     */
    @GetMapping("/corrections")
    public ResponseEntity<List<CorrectionDTO>> getAllCorrections(Pageable pageable) {
        log.debug("REST request to get a page of Corrections");
        Page<CorrectionDTO> page = correctionService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(page, "/api/corrections");
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /corrections/:id} : get the "id" correction.
     *
     * @param id the id of the correctionDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the correctionDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/corrections/{id}")
    public ResponseEntity<CorrectionDTO> getCorrection(@PathVariable Long id) {
        log.debug("REST request to get Correction : {}", id);
        Optional<CorrectionDTO> correctionDTO = correctionService.findOne(id);
        return ResponseUtil.wrapOrNotFound(correctionDTO);
    }

    /**
     * {@code DELETE  /corrections/:id} : delete the "id" correction.
     *
     * @param id the id of the correctionDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/corrections/{id}")
    public ResponseEntity<Void> deleteCorrection(@PathVariable Long id) {
        log.debug("REST request to delete Correction : {}", id);
        correctionService.delete(id);
        return ResponseEntity.ok().headers(HeaderUtil.createEntityDeletionAlert(ENTITY_NAME, id.toString())).build();
    }
}
