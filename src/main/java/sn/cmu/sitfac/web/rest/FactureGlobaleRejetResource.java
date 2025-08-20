package sn.cmu.sitfac.web.rest;
import sn.cmu.sitfac.service.FactureGlobaleRejetService;
import sn.cmu.sitfac.web.rest.errors.BadRequestAlertException;
import sn.cmu.sitfac.web.rest.util.HeaderUtil;
import sn.cmu.sitfac.web.rest.util.PaginationUtil;
import sn.cmu.sitfac.service.dto.FactureGlobaleRejetDTO;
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
import java.time.Instant;
import java.util.List;
import java.util.Optional;

import javax.transaction.Transactional;
import javax.validation.Valid;

/**
 * REST controller for managing FactureGlobaleRejet.
 */
@RestController
@RequestMapping("/api")
public class FactureGlobaleRejetResource {

    private final Logger log = LoggerFactory.getLogger(FactureGlobaleRejetResource.class);

    private static final String ENTITY_NAME = "sitfacFactureGlobaleRejet";

    private final FactureGlobaleRejetService factureGlobaleRejetService;

    public FactureGlobaleRejetResource(FactureGlobaleRejetService factureGlobaleRejetService) {
        this.factureGlobaleRejetService = factureGlobaleRejetService;
    }

    /**
     * POST  /facture-globale-rejets : Create a new factureGlobaleRejet.
     *
     * @param factureGlobaleRejetDTO the factureGlobaleRejetDTO to create
     * @return the ResponseEntity with status 201 (Created) and with body the new factureGlobaleRejetDTO, or with status 400 (Bad Request) if the factureGlobaleRejet has already an ID
     * @throws URISyntaxException if the Location URI syntax is incorrect
     */
    @PostMapping("/facture-globale-rejets")
    public ResponseEntity<FactureGlobaleRejetDTO> createFactureGlobaleRejet(@RequestBody FactureGlobaleRejetDTO factureGlobaleRejetDTO) throws URISyntaxException {
        log.debug("REST request to save FactureGlobaleRejet : {}", factureGlobaleRejetDTO);
        if (factureGlobaleRejetDTO.getId() != null) {
            throw new BadRequestAlertException("A new factureGlobaleRejet cannot already have an ID", ENTITY_NAME, "idexists");
        }
        factureGlobaleRejetDTO.setDateRejet(Instant.now());
        FactureGlobaleRejetDTO result = factureGlobaleRejetService.save(factureGlobaleRejetDTO);
        return ResponseEntity.created(new URI("/api/facture-globale-rejets/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(ENTITY_NAME, result.getId().toString()))
            .body(result);
    }

    //////////////////////////////// udam facture rejet/////////////////////////////////
    
    /**
     * POST /facture-globaleRejetUdams : Create a new factureGlobale.
     *
     * @param factureGlobaleRejetDTO the factureGlobaleRejetDTO to create
     * @return the ResponseEntity with status 201 (Created) and with body the new
     *         factureGlobaleRejetDTO, or with status 400 (Bad Request) if the
     *         factureGlobaleRejet has already an ID
     * @throws URISyntaxException if the Location URI syntax is incorrect
     */
    @PostMapping("/facture-globale-rejetUdams")
    @Transactional
    public ResponseEntity<FactureGlobaleRejetDTO> createFactureGlobaleRejetUdam(
        @Valid @RequestBody FactureGlobaleRejetDTO inFosFactureGlobaleRejetDTO) throws URISyntaxException {
         log.debug("REST request to save inFosFactureGlobaleRejetDTO : {}", inFosFactureGlobaleRejetDTO);
        if (inFosFactureGlobaleRejetDTO.getId() != null) {
            throw new BadRequestAlertException("A new factureGlobale cannot already have an ID",
                ENTITY_NAME, "idexists");
        }
        FactureGlobaleRejetDTO factureGlobaleRejetDTO = new FactureGlobaleRejetDTO();
        
       // factureGlobaleRejetDTO.setCommentaire(this.get()); //FG-xxxx
        factureGlobaleRejetDTO.setDateRejet(Instant.now());
        factureGlobaleRejetDTO.setCommentaire(inFosFactureGlobaleRejetDTO.getCommentaire());
        factureGlobaleRejetDTO.setFactureGlobale(inFosFactureGlobaleRejetDTO.getFactureGlobale());
        factureGlobaleRejetDTO.setMotifRejetFacture(inFosFactureGlobaleRejetDTO.getMotifRejetFacture());
        log.debug("REST request to save factureGlobaleRejetDTO : {}", factureGlobaleRejetDTO);
        FactureGlobaleRejetDTO resultFactureGlobaleRejetDTO = factureGlobaleRejetService.save(factureGlobaleRejetDTO);
        return ResponseEntity.created(new URI("/api/facture-globale-rejetUdams/" + resultFactureGlobaleRejetDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(ENTITY_NAME, resultFactureGlobaleRejetDTO.getId().toString()))
            .body(resultFactureGlobaleRejetDTO);
    }


    //////////////////////////// fin ///////////////////////////////////////////////////

    /**
     * PUT  /facture-globale-rejets : Updates an existing factureGlobaleRejet.
     *
     * @param factureGlobaleRejetDTO the factureGlobaleRejetDTO to update
     * @return the ResponseEntity with status 200 (OK) and with body the updated factureGlobaleRejetDTO,
     * or with status 400 (Bad Request) if the factureGlobaleRejetDTO is not valid,
     * or with status 500 (Internal Server Error) if the factureGlobaleRejetDTO couldn't be updated
     * @throws URISyntaxException if the Location URI syntax is incorrect
     */
    @PutMapping("/facture-globale-rejets")
    public ResponseEntity<FactureGlobaleRejetDTO> updateFactureGlobaleRejet(@RequestBody FactureGlobaleRejetDTO factureGlobaleRejetDTO) throws URISyntaxException {
        log.debug("REST request to update FactureGlobaleRejet : {}", factureGlobaleRejetDTO);
        if (factureGlobaleRejetDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        FactureGlobaleRejetDTO result = factureGlobaleRejetService.save(factureGlobaleRejetDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(ENTITY_NAME, factureGlobaleRejetDTO.getId().toString()))
            .body(result);
    }

    /**
     * GET  /facture-globale-rejets : get all the factureGlobaleRejets.
     *
     * @param pageable the pagination information
     * @return the ResponseEntity with status 200 (OK) and the list of factureGlobaleRejets in body
     */
    @GetMapping("/facture-globale-rejets")
    public ResponseEntity<List<FactureGlobaleRejetDTO>> getAllFactureGlobaleRejets(Pageable pageable) {
        log.debug("REST request to get a page of FactureGlobaleRejets");
        Page<FactureGlobaleRejetDTO> page = factureGlobaleRejetService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(page, "/api/facture-globale-rejets");
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * GET  /facture-globale-rejets/:id : get the "id" factureGlobaleRejet.
     *
     * @param id the id of the factureGlobaleRejetDTO to retrieve
     * @return the ResponseEntity with status 200 (OK) and with body the factureGlobaleRejetDTO, or with status 404 (Not Found)
     */
    @GetMapping("/facture-globale-rejets/{id}")
    public ResponseEntity<FactureGlobaleRejetDTO> getFactureGlobaleRejet(@PathVariable Long id) {
        log.debug("REST request to get FactureGlobaleRejet : {}", id);
        Optional<FactureGlobaleRejetDTO> factureGlobaleRejetDTO = factureGlobaleRejetService.findOne(id);
        return ResponseUtil.wrapOrNotFound(factureGlobaleRejetDTO);
    }
    

    /**
     * GET  /facture-globale-rejets/factureGlobale/:id : get the "id" factureGlobale.
     *
     * @param id the id of the factureGlobaleDTO to retrieve
     * @return the ResponseEntity with status 200 (OK) and with body the factureGlobaleRejetDTO, or with status 404 (Not Found)
     */
    @GetMapping("/facture-globale-rejets/factureGlobale/{id}")
    public ResponseEntity<FactureGlobaleRejetDTO> getFactureGlobaleRejetByfactureGlobaleId(@PathVariable Long id) {
        log.debug("REST request to get FactureGlobaleRejet : {}", id);
        Optional<FactureGlobaleRejetDTO> factureGlobaleRejetDTO = factureGlobaleRejetService.findByfactureGlobaleId(id);
        return ResponseUtil.wrapOrNotFound(factureGlobaleRejetDTO);
    }

    /**
     * DELETE  /facture-globale-rejets/:id : delete the "id" factureGlobaleRejet.
     *
     * @param id the id of the factureGlobaleRejetDTO to delete
     * @return the ResponseEntity with status 200 (OK)
     */
    @DeleteMapping("/facture-globale-rejets/{id}")
    public ResponseEntity<Void> deleteFactureGlobaleRejet(@PathVariable Long id) {
        log.debug("REST request to delete FactureGlobaleRejet : {}", id);
        factureGlobaleRejetService.delete(id);
        return ResponseEntity.ok().headers(HeaderUtil.createEntityDeletionAlert(ENTITY_NAME, id.toString())).build();
    }
}
