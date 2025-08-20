package sn.cmu.sitfac.web.rest;

import sn.cmu.sitfac.service.TarifPrestaStructureService;
import sn.cmu.sitfac.web.rest.errors.BadRequestAlertException;
import sn.cmu.sitfac.service.dto.InfosTarifPrestaStructureDTO;
import sn.cmu.sitfac.service.dto.TarifPrestaStructureDTO;
import sn.cmu.sitfac.web.rest.util.HeaderUtil;
import sn.cmu.sitfac.web.rest.util.PaginationUtil;
import io.github.jhipster.web.util.ResponseUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;

import java.time.Instant;

/**
 * REST controller for managing {@link sn.cmu.sitfac.domain.TarifPrestaStructure}.
 */
@RestController
@RequestMapping("/api")
public class TarifPrestaStructureResource {

    private final Logger log = LoggerFactory.getLogger(TarifPrestaStructureResource.class);

    private static final String ENTITY_NAME = "sitfacTarifPrestaStructure";

    private final TarifPrestaStructureService tarifPrestaStructureService;

    public TarifPrestaStructureResource(TarifPrestaStructureService tarifPrestaStructureService) {
        this.tarifPrestaStructureService = tarifPrestaStructureService;
    }

    /**
     * {@code POST  /tarif-presta-structures} : Create a new tarifPrestaStructure.
     *
     * @param tarifPrestaStructureDTO the tarifPrestaStructureDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new tarifPrestaStructureDTO, or with status {@code 400 (Bad Request)} if the tarifPrestaStructure has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("/tarif-presta-structures")
public ResponseEntity<List<TarifPrestaStructureDTO>> createPaquetSoin(
        @Valid @RequestBody InfosTarifPrestaStructureDTO infoTarifStructureDto) throws URISyntaxException {
    log.debug("REST request to save PaquetSoin : {}", infoTarifStructureDto);

    if (infoTarifStructureDto.getId() != null) {
        throw new BadRequestAlertException("Un nouvel enregistrement ne peut pas déjà avoir un ID", ENTITY_NAME, "idexists");
    }

    Instant dateCreation = Instant.now();
    List<TarifPrestaStructureDTO> results = new ArrayList<>();  // Liste pour stocker les résultats

   // if (infoTarifStructureDto.getPrestationsChoisis() != null && infoTarifStructureDto.getPrestationsChoisis().length > 0) {
        for (int i = 0; i < infoTarifStructureDto.getPrestationsChoisis().length; i++) {
            TarifPrestaStructureDTO tarifPrestaStructureDTO = new TarifPrestaStructureDTO();
            tarifPrestaStructureDTO.setDate_creation(dateCreation);
            tarifPrestaStructureDTO.setPrestation_id(infoTarifStructureDto.getPrestationsChoisis()[i].getId());
            tarifPrestaStructureDTO.setMontant(infoTarifStructureDto.getPrestationsChoisis()[i].getMontant());
            tarifPrestaStructureDTO.setId_user_insert(infoTarifStructureDto.getUserInsertId());
            tarifPrestaStructureDTO.setStructure_id(infoTarifStructureDto.getStructureId());
            TarifPrestaStructureDTO savedDTO = tarifPrestaStructureService.save(tarifPrestaStructureDTO);  // Sauvegarde de chaque DTO
            results.add(savedDTO);  // Ajout à la liste des résultats
        }
    /*} else {
        throw new BadRequestAlertException("Aucune prestation n'a été choisie", ENTITY_NAME, "noprivisionchosen");
    }*/

    // Retourne la liste des enregistrements créés
    return ResponseEntity
            .created(new URI("/api/tarif-presta-structures/"))
            .headers(HeaderUtil.createEntityCreationAlert(ENTITY_NAME,""))
            .body(results);
}


    /**
     * {@code PUT  /tarif-presta-structures} : Updates an existing tarifPrestaStructure.
     *
     * @param tarifPrestaStructureDTO the tarifPrestaStructureDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated tarifPrestaStructureDTO,
     * or with status {@code 400 (Bad Request)} if the tarifPrestaStructureDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the tarifPrestaStructureDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/tarif-presta-structures")
    public ResponseEntity<TarifPrestaStructureDTO> updateTarifPrestaStructure(@RequestBody TarifPrestaStructureDTO tarifPrestaStructureDTO) throws URISyntaxException {
        log.debug("REST request to update TarifPrestaStructure : {}", tarifPrestaStructureDTO);
        if (tarifPrestaStructureDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
     
        Instant currentDate = Instant.now();
        tarifPrestaStructureDTO.setDate_last_update(currentDate);

        TarifPrestaStructureDTO result = tarifPrestaStructureService.save(tarifPrestaStructureDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityCreationAlert(ENTITY_NAME, tarifPrestaStructureDTO.getId().toString()))
            .body(result);
    }

    /**
     * {@code GET  /tarif-presta-structures} : get all the tarifPrestaStructure.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of tarifPrestaStructure in body.
     */
    @GetMapping("/tarif-presta-structures")
    public ResponseEntity<List<TarifPrestaStructureDTO>> getAllTarifPrestaStructure(Pageable pageable) {
        log.debug("REST request to get a page of TarifPrestaStructure");
        Page<TarifPrestaStructureDTO> page = tarifPrestaStructureService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(page, "/api/tarif-presta-structures");
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /tarif-presta-structures/:id} : get the "id" tarifPrestaStructure.
     *
     * @param id the id of the tarifPrestaStructureDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the tarifPrestaStructureDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/tarif-presta-structures/{id}")
    public ResponseEntity<TarifPrestaStructureDTO> getTarifPrestaStructure(@PathVariable Long id) {
        log.debug("REST request to get TarifPrestaStructure : {}", id);
        Optional<TarifPrestaStructureDTO> tarifPrestaStructureDTO = tarifPrestaStructureService.findOne(id);
           return ResponseUtil.wrapOrNotFound(tarifPrestaStructureDTO);
    }

    /**
     * {@code DELETE  /tarif-presta-structures/:id} : delete the "id" tarifPrestaStructure.
     *
     * @param id the id of the tarifPrestaStructureDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/tarif-presta-structures/{userId}/{id}")
    public ResponseEntity<Void> deleteTarifPrestaStructure(@PathVariable Long userId, @PathVariable Long id) {
        log.debug("REST request to delete TarifPrestaStructure : {}", id);
        Optional<TarifPrestaStructureDTO> tarifPrestaStructureDTO = tarifPrestaStructureService.findOne(id);
        Instant currentDate = Instant.now();
        tarifPrestaStructureDTO.get().setDate_last_update(currentDate);
        tarifPrestaStructureDTO.get().setId_last_user_update(userId);

        tarifPrestaStructureService.save(tarifPrestaStructureDTO.get());
        return ResponseEntity.noContent().headers(HeaderUtil.createEntityDeletionAlert(ENTITY_NAME, id.toString())).build();
    }


    /**
     * GET /tarif-presta-structures/recherche : get all the tarifPrestaStructure By Structure and motCles.
     *
     * @param structureId the id of structure
     * @return the ResponseEntity with status 200 (OK) and the list of tarifPrestaStructure in body
     */
    @GetMapping("/tarif-presta-structures/structure/{structureId}")
    public List<TarifPrestaStructureDTO> getTarifPrestaStructureByStructure(@PathVariable Long structureId) {
        log.debug("REST request to get All of TarifPrestaStructure By critères");

        return tarifPrestaStructureService.findByStructure(structureId);
    }

    /**
     * GET /tarif-presta-structures/recherche : get all the tarifPrestaStructure By Structure and motCles.
     *
     * @param structureId the id of structure
     * @return the ResponseEntity with status 200 (OK) and the list of tarifPrestaStructure in body
     */
    @GetMapping("/tarif-presta-structures/structure/{structureId}/{prestationId}")
    public List<TarifPrestaStructureDTO> getTarifPrestaStructureByStructureAndPresta(@PathVariable Long structureId,@PathVariable Long prestationId) {
        log.debug("REST request to get All of TarifPrestaStructure By critères");

        return tarifPrestaStructureService.findByStructureAndPresta(structureId,prestationId);
    }

}
