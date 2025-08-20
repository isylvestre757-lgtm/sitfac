package sn.cmu.sitfac.web.rest;
import sn.cmu.sitfac.service.LogTraitementFactIndivService;
import sn.cmu.sitfac.web.rest.errors.BadRequestAlertException;
import sn.cmu.sitfac.web.rest.util.HeaderUtil;
import sn.cmu.sitfac.web.rest.util.PaginationUtil;
import sn.cmu.sitfac.service.dto.LogTraitementFactIndivDTO;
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
 * REST controller for managing LogTraitementFactIndiv.
 */
@RestController
@RequestMapping("/api")
public class LogTraitementFactIndivResource {

    private final Logger log = LoggerFactory.getLogger(LogTraitementFactIndivResource.class);

    private static final String ENTITY_NAME = "sitfacLogTraitementFactIndiv";

    private final LogTraitementFactIndivService logTraitementFactIndivService;

    public LogTraitementFactIndivResource(LogTraitementFactIndivService logTraitementFactIndivService) {
        this.logTraitementFactIndivService = logTraitementFactIndivService;
    }

    /**
     * POST  /log-traitement-fact-indivs : Create a new logTraitementFactIndiv.
     *
     * @param logTraitementFactIndivDTO the logTraitementFactIndivDTO to create
     * @return the ResponseEntity with status 201 (Created) and with body the new logTraitementFactIndivDTO, or with status 400 (Bad Request) if the logTraitementFactIndiv has already an ID
     * @throws URISyntaxException if the Location URI syntax is incorrect
     */
    @PostMapping("/log-traitement-fact-indivs")
    public ResponseEntity<LogTraitementFactIndivDTO> createLogTraitementFactIndiv(@RequestBody LogTraitementFactIndivDTO logTraitementFactIndivDTO) throws URISyntaxException {
        log.debug("REST request to save LogTraitementFactIndiv : {}", logTraitementFactIndivDTO);
        if (logTraitementFactIndivDTO.getId() != null) {
            throw new BadRequestAlertException("A new logTraitementFactIndiv cannot already have an ID", ENTITY_NAME, "idexists");
        }
        LogTraitementFactIndivDTO result = logTraitementFactIndivService.save(logTraitementFactIndivDTO);
        return ResponseEntity.created(new URI("/api/log-traitement-fact-indivs/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(ENTITY_NAME, result.getId().toString()))
            .body(result);
    }

    /**
     * PUT  /log-traitement-fact-indivs : Updates an existing logTraitementFactIndiv.
     *
     * @param logTraitementFactIndivDTO the logTraitementFactIndivDTO to update
     * @return the ResponseEntity with status 200 (OK) and with body the updated logTraitementFactIndivDTO,
     * or with status 400 (Bad Request) if the logTraitementFactIndivDTO is not valid,
     * or with status 500 (Internal Server Error) if the logTraitementFactIndivDTO couldn't be updated
     * @throws URISyntaxException if the Location URI syntax is incorrect
     */
    @PutMapping("/log-traitement-fact-indivs")
    public ResponseEntity<LogTraitementFactIndivDTO> updateLogTraitementFactIndiv(@RequestBody LogTraitementFactIndivDTO logTraitementFactIndivDTO) throws URISyntaxException {
        log.debug("REST request to update LogTraitementFactIndiv : {}", logTraitementFactIndivDTO);
        if (logTraitementFactIndivDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        LogTraitementFactIndivDTO result = logTraitementFactIndivService.save(logTraitementFactIndivDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(ENTITY_NAME, logTraitementFactIndivDTO.getId().toString()))
            .body(result);
    }

    /**
     * GET  /log-traitement-fact-indivs : get all the logTraitementFactIndivs.
     *
     * @param pageable the pagination information
     * @return the ResponseEntity with status 200 (OK) and the list of logTraitementFactIndivs in body
     */
    @GetMapping("/log-traitement-fact-indivs")
    public ResponseEntity<List<LogTraitementFactIndivDTO>> getAllLogTraitementFactIndivs(Pageable pageable) {
        log.debug("REST request to get a page of LogTraitementFactIndivs");
        Page<LogTraitementFactIndivDTO> page = logTraitementFactIndivService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(page, "/api/log-traitement-fact-indivs");
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * GET  /log-traitement-fact-indivs/:id : get the "id" logTraitementFactIndiv.
     *
     * @param id the id of the logTraitementFactIndivDTO to retrieve
     * @return the ResponseEntity with status 200 (OK) and with body the logTraitementFactIndivDTO, or with status 404 (Not Found)
     */
    @GetMapping("/log-traitement-fact-indivs/{id}")
    public ResponseEntity<LogTraitementFactIndivDTO> getLogTraitementFactIndiv(@PathVariable Long id) {
        log.debug("REST request to get LogTraitementFactIndiv : {}", id);
        Optional<LogTraitementFactIndivDTO> logTraitementFactIndivDTO = logTraitementFactIndivService.findOne(id);
        return ResponseUtil.wrapOrNotFound(logTraitementFactIndivDTO);
    }

    /**
     * DELETE  /log-traitement-fact-indivs/:id : delete the "id" logTraitementFactIndiv.
     *
     * @param id the id of the logTraitementFactIndivDTO to delete
     * @return the ResponseEntity with status 200 (OK)
     */
    @DeleteMapping("/log-traitement-fact-indivs/{id}")
    public ResponseEntity<Void> deleteLogTraitementFactIndiv(@PathVariable Long id) {
        log.debug("REST request to delete LogTraitementFactIndiv : {}", id);
        logTraitementFactIndivService.delete(id);
        return ResponseEntity.ok().headers(HeaderUtil.createEntityDeletionAlert(ENTITY_NAME, id.toString())).build();
    }
}
