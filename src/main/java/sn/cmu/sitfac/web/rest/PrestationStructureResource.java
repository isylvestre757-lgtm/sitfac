package sn.cmu.sitfac.web.rest;

import sn.cmu.sitfac.web.rest.errors.BadRequestAlertException;
import sn.cmu.sitfac.service.PrestationStructureService;
import sn.cmu.sitfac.service.dto.PrestationStructureDTO;

import sn.cmu.sitfac.web.rest.util.HeaderUtil;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Optional;


/**
 * REST controller for managing {@link sn.cmu.sitfac.domain.PrestationStructure}.
 */
@RestController
@RequestMapping("/api")
public class PrestationStructureResource {

    private final Logger log = LoggerFactory.getLogger(PrestationStructureResource.class);

    private static final String ENTITY_NAME = "sitfacPrestationStructure";

    private final PrestationStructureService prestationStructureService;

    public PrestationStructureResource(PrestationStructureService prestationStructureService) {
        this.prestationStructureService = prestationStructureService;
    }

      /**
     * POST  /prestation-structures : Create a new prestationStructure.
     *
     * @param prestationStructureDTO the prestationStructureDTO to create
     * @return the ResponseEntity with status 201 (Created) and with body the new prestationStructureDTO, or with status 400 (Bad Request) if the prestationStructure has already an ID
     * @throws URISyntaxException if the Location URI syntax is incorrect
     */
    @PostMapping("/prestation-structures")
public ResponseEntity<PrestationStructureDTO> createPrestationStructure(@RequestBody PrestationStructureDTO prestationStructureDTO) throws URISyntaxException {
    log.debug("REST request to save PrestationStructure : {}", prestationStructureDTO);
    
    if (prestationStructureDTO.getId() != null) {
        throw new BadRequestAlertException("Une nouvelle prestationStructure ne peut pas déjà avoir un identifiant", ENTITY_NAME, "idexists");
    }

    Optional<PrestationStructureDTO> optPrestationStructure = prestationStructureService.findByStructureAndPrestation(prestationStructureDTO.getStructureId(), prestationStructureDTO.getPrestationId());

    log.debug("Rest optPrestationStructure : {}", optPrestationStructure);
 
    if (optPrestationStructure.isPresent()) {
        // Si la prestation existe déjà, ne rien faire
        return ResponseEntity.ok().build(); // Réponse 200 OK sans corps
    }

    PrestationStructureDTO result = prestationStructureService.save(prestationStructureDTO);
    return ResponseEntity.created(new URI("/api/prestation-structures/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(ENTITY_NAME, result.getId().toString()))
            .body(result);
}

    /*@PostMapping("/prestation-structures")
    public ResponseEntity<PrestationStructureDTO> createPrestationStructure(@RequestBody PrestationStructureDTO prestationStructureDTO) throws URISyntaxException {
        log.debug("REST request to save PrestationStructure : {}", prestationStructureDTO);
        if (prestationStructureDTO.getId() != null) {
            throw new BadRequestAlertException("A new prestationStructure cannot already have an ID", ENTITY_NAME, "idexists");
        }

        if (prestationStructureDTO.getId() != null) {
            throw new BadRequestAlertException("A new prestationStructure cannot already have an ID", ENTITY_NAME, "idexists");
        }
        Optional <PrestationStructureDTO> optCptStructure = prestationStructureService.findByStructureAndPrestation(prestationStructureDTO.getStructureId(),prestationStructureDTO.getPrestationId());

        log.debug("Rest optCptStructure : {}", prestationStructureDTO);
     
        if (optCptStructure.isPresent()) {
            throw new BadRequestAlertException("Ce prestation a déjà été selectionné", ENTITY_NAME, "idexists");
        }
        
        PrestationStructureDTO result = prestationStructureService.save(prestationStructureDTO);
        return ResponseEntity.created(new URI("/api/prestation-structures/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(ENTITY_NAME, result.getId().toString()))
            .body(result);
        
    }
*/
    /**
     * {@code PUT  /prestation-structure} : Updates an existing prestationStructure.
     *
     * @param prestationStructureDTO the prestationStructureDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated prestationStructureDTO,
     * or with status {@code 400 (Bad Request)} if the prestationStructureDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the prestationStructureDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
   /* @PutMapping("/prestation-structure")
    public ResponseEntity<PrestationStructureDTO> updatePrestationStructure(@RequestBody PrestationStructureDTO prestationStructureDTO) throws URISyntaxException {
        log.debug("REST request to update PrestationStructure : {}", prestationStructureDTO);
        if (prestationStructureDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        prestationStructureDTO.setNom(prestationStructureDTO.getNom().trim());
        prestationStructureDTO.setPrenom(prestationStructureDTO.getPrenom().trim());
        prestationStructureDTO.setAdresse(prestationStructureDTO.getAdresse().trim());
        prestationStructureDTO.setTelephone(prestationStructureDTO.getTelephone().trim());
        prestationStructureDTO.setPiece(prestationStructureDTO.getPiece().trim());

        if (prestationStructureDTO.getNom().trim().equals("")) {
            throw new BadRequestAlertException("Vous devez donner le nom du prestataire de soins.", ENTITY_NAME, "nomempty");
        }
        if (prestationStructureDTO.getPrenom().trim().equals("")) {
            throw new BadRequestAlertException("Vous devez donner le prénom du prestataire de soins.", ENTITY_NAME, "prenomempty");
        }
        if (prestationStructureDTO.getAdresse().trim().equals("")) {
            throw new BadRequestAlertException("Vous devez donner l'adresse du prestataire de soins.", ENTITY_NAME, "adresseempty");
        }
        if (prestationStructureDTO.getTelephone().trim().equals("")) {
            throw new BadRequestAlertException("Vous devez donner le téléphone du prestataire de soins.", ENTITY_NAME, "telephoneempty");
        }
        if (prestationStructureDTO.getPiece().trim().equals("")) {
            throw new BadRequestAlertException("Vous devez donner la pièce du prestataire de soins.", ENTITY_NAME, "pieceempty");
        }
      
        Instant currentDate = Instant.now();
        prestationStructureDTO.setDateLastUpdate(currentDate);
        PrestationStructureDTO result = prestationStructureService.save(prestationStructureDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(ENTITY_NAME, prestationStructureDTO.getId().toString()))
            .body(result);
    }

    /**
     * {@code GET  /prestation-structure} : get all the prestationStructure.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of prestationStructure in body.
     */
  /*  @GetMapping("/prestation-structure")
    public ResponseEntity<List<PrestationStructureDTO>> getAllPrestationStructure(Pageable pageable) {
        log.debug("REST request to get a page of PrestationStructure");
        Page<PrestationStructureDTO> page = prestationStructureService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(page, "/api/prestation-structure");
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /prestation-structure/:id} : get the "id" prestationStructure.
     *
     * @param id the id of the prestationStructureDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the prestationStructureDTO, or with status {@code 404 (Not Found)}.
     */
   /*  @GetMapping("/prestation-structure/{id}")
    public ResponseEntity<PrestationStructureDTO> getPrestationStructure(@PathVariable Long id) {
        log.debug("REST request to get PrestationStructure : {}", id);
        Optional<PrestationStructureDTO> prestationStructureDTO = prestationStructureService.findOne(id);
        return ResponseUtil.wrapOrNotFound(prestationStructureDTO);
    }

      /**
     * {@code DELETE  /prestation-structure/:id} : delete the "id" PrestationStructure.
     *
     * @param id the id of the PrestationStructureDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
   /*  @DeleteMapping("/prestation-structure/{userId}/{id}")
    public ResponseEntity<Void> deletePrestationStructure(@PathVariable Long userId, @PathVariable Long id) {
        log.debug("REST request to delete Services : {}", id);
        Optional<PrestationStructureDTO> prestationStructureDTO = prestationStructureService.findOne(id);
        if (prestationStructureDTO.isPresent()) {
            if (prestationStructureDTO.get().getEtat() == EtatPrestationStructure.SUPPRIME) {
                throw new BadRequestAlertException("Le prestataire de soins "+prestationStructureDTO.get().getNom()+" "+prestationStructureDTO.get().getPrenom()+" est déjà supprimé !", ENTITY_NAME, "PrestationStructureDejaSupprime"); 
            }
        } else {
            throw new BadRequestAlertException("Prestataire de soins introuvable !", ENTITY_NAME, "PrestationStructureIntrouvable");
        }
        Instant currentDate = Instant.now();

        prestationStructureDTO.get().setEtat(EtatPrestationStructure.SUPPRIME);
        prestationStructureDTO.get().setDateLastUpdate(currentDate);
        prestationStructureDTO.get().setIdLastUserUpdate(userId);

        prestationStructureService.save(prestationStructureDTO.get());
        return ResponseEntity.noContent().headers(HeaderUtil.createEntityDeletionAlert(ENTITY_NAME, id.toString())).build();
    }


    /**
     * GET /prestation-structure/recherche : get all the prestation-structure By Structure and motCles.
     *
     * @param structureId the id of structure
     * @param motCles the nom or prenom, adresse, email, telephone, piece
     * @param pageable the pagination information
     * @return the ResponseEntity with status 200 (OK) and the list of prestation-structure in body
     */
    /*@GetMapping("/prestation-structure/recherche")
    public ResponseEntity<List<PrestationStructureDTO>> getPrestationStructureByStructureAndMotcles(
            Long structureId, String motCles, Pageable pageable) {
        log.debug("REST request to get All of PrestationStructure By critères");
        // Enlever les espaces des critères de recherches
        motCles = motCles.trim();

        Page<PrestationStructureDTO> page = prestationStructureService.findByStructureAndMotcles(structureId, !motCles.equals("") ? motCles : null, pageable);

        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(page, "/api/prestation-structure/recherche");
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

        /**
     * GET /prestation-structure/recherche : get all the prestation-structure By Structure.
     *
     * @param structureId the id of structure
     * @return the ResponseEntity with status 200 (OK) and the list of prestation-structure in body
     */
    @GetMapping("/prestation-structure/structure/{structureId}")
    public List<PrestationStructureDTO> getPrestationStructureByStructure(@PathVariable Long structureId) {
        log.debug("REST request to get All of PrestationStructure By Structure ; {}", structureId);

        return prestationStructureService.findByStructure(structureId);
    }
}
