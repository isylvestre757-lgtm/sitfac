package sn.cmu.sitfac.web.rest;
import sn.cmu.sitfac.service.TypeClientService;
import sn.cmu.sitfac.web.rest.errors.BadRequestAlertException;
import sn.cmu.sitfac.web.rest.util.HeaderUtil;
import sn.cmu.sitfac.service.dto.TypeClientDTO;
import io.github.jhipster.web.util.ResponseUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.net.URI;
import java.net.URISyntaxException;

import java.util.List;
import java.util.Optional;

/**
 * REST controller for managing TypeClient.
 */
@RestController
@RequestMapping("/api")
public class TypeClientResource {

    private final Logger log = LoggerFactory.getLogger(TypeClientResource.class);

    private static final String ENTITY_NAME = "sitfacTypeClient";

    private final TypeClientService typeClientService;

    public TypeClientResource(TypeClientService typeClientService) {
        this.typeClientService = typeClientService;
    }

    /**
     * POST  /type-clients : Create a new typeClient.
     *
     * @param typeClientDTO the typeClientDTO to create
     * @return the ResponseEntity with status 201 (Created) and with body the new typeClientDTO, or with status 400 (Bad Request) if the typeClient has already an ID
     * @throws URISyntaxException if the Location URI syntax is incorrect
     */
    @PostMapping("/type-clients")
    public ResponseEntity<TypeClientDTO> createTypeClient(@Valid @RequestBody TypeClientDTO typeClientDTO) throws URISyntaxException {
        log.debug("REST request to save TypeClient : {}", typeClientDTO);
        if (typeClientDTO.getId() != null) {
            throw new BadRequestAlertException("A new typeClient cannot already have an ID", ENTITY_NAME, "idexists");
        }
        TypeClientDTO result = typeClientService.save(typeClientDTO);
        return ResponseEntity.created(new URI("/api/type-clients/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(ENTITY_NAME, result.getId().toString()))
            .body(result);
    }

    /**
     * PUT  /type-clients : Updates an existing typeClient.
     *
     * @param typeClientDTO the typeClientDTO to update
     * @return the ResponseEntity with status 200 (OK) and with body the updated typeClientDTO,
     * or with status 400 (Bad Request) if the typeClientDTO is not valid,
     * or with status 500 (Internal Server Error) if the typeClientDTO couldn't be updated
     * @throws URISyntaxException if the Location URI syntax is incorrect
     */
    @PutMapping("/type-clients")
    public ResponseEntity<TypeClientDTO> updateTypeClient(@Valid @RequestBody TypeClientDTO typeClientDTO) throws URISyntaxException {
        log.debug("REST request to update TypeClient : {}", typeClientDTO);
        if (typeClientDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        TypeClientDTO result = typeClientService.save(typeClientDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(ENTITY_NAME, typeClientDTO.getId().toString()))
            .body(result);
    }

    /**
     * GET  /type-clients : get all the typeClients.
     *
     * @return the ResponseEntity with status 200 (OK) and the list of typeClients in body
     */
    @GetMapping("/type-clients")
    public List<TypeClientDTO> getAllTypeClients() {
        log.debug("REST request to get all TypeClients");
        return typeClientService.findAll();
    }

    /**
     * GET  /type-clients/:id : get the "id" typeClient.
     *
     * @param id the id of the typeClientDTO to retrieve
     * @return the ResponseEntity with status 200 (OK) and with body the typeClientDTO, or with status 404 (Not Found)
     */
    @GetMapping("/type-clients/{id}")
    public ResponseEntity<TypeClientDTO> getTypeClient(@PathVariable Long id) {
        log.debug("REST request to get TypeClient : {}", id);
        Optional<TypeClientDTO> typeClientDTO = typeClientService.findOne(id);
        return ResponseUtil.wrapOrNotFound(typeClientDTO);
    }

    /**
     * DELETE  /type-clients/:id : delete the "id" typeClient.
     *
     * @param id the id of the typeClientDTO to delete
     * @return the ResponseEntity with status 200 (OK)
     */
    @DeleteMapping("/type-clients/{id}")
    public ResponseEntity<Void> deleteTypeClient(@PathVariable Long id) {
        log.debug("REST request to delete TypeClient : {}", id);
        typeClientService.delete(id);
        return ResponseEntity.ok().headers(HeaderUtil.createEntityDeletionAlert(ENTITY_NAME, id.toString())).build();
    }
}
