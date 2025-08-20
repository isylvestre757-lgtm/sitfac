package sn.cmu.sitfac.web.rest;

import sn.cmu.sitfac.service.PrestataireSoinsService;
import sn.cmu.sitfac.web.rest.errors.BadRequestAlertException;
import sn.cmu.sitfac.service.dto.PrestataireSoinsDTO;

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
import java.util.List;
import java.util.Optional;

import java.time.Instant;
import sn.cmu.sitfac.domain.enumeration.EtatPrestataireSoins;

/**
 * REST controller for managing {@link sn.cmu.sitfac.domain.PrestataireSoins}.
 */
@RestController
@RequestMapping("/api")
public class PrestataireSoinsResource {

    private final Logger log = LoggerFactory.getLogger(PrestataireSoinsResource.class);

    private static final String ENTITY_NAME = "sitfacPrestataireSoins";

    private final PrestataireSoinsService prestataireSoinsService;

    public PrestataireSoinsResource(PrestataireSoinsService prestataireSoinsService) {
        this.prestataireSoinsService = prestataireSoinsService;
    }

    /**
     * {@code POST  /prestataire-soins} : Create a new prestataireSoins.
     *
     * @param prestataireSoinsDTO the prestataireSoinsDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new prestataireSoinsDTO, or with status {@code 400 (Bad Request)} if the prestataireSoins has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("/prestataire-soins")
    public ResponseEntity<PrestataireSoinsDTO> createPrestataireSoins(@RequestBody PrestataireSoinsDTO prestataireSoinsDTO) throws URISyntaxException {
        log.debug("REST request to save PrestataireSoins : {}", prestataireSoinsDTO);
        if (prestataireSoinsDTO.getId() != null) {
            throw new BadRequestAlertException("A new prestataireSoins cannot already have an ID", ENTITY_NAME, "idexists");
        }

        prestataireSoinsDTO.setNom(prestataireSoinsDTO.getNom().trim());
        prestataireSoinsDTO.setPrenom(prestataireSoinsDTO.getPrenom().trim());
        prestataireSoinsDTO.setAdresse(prestataireSoinsDTO.getAdresse().trim());
        prestataireSoinsDTO.setTelephone(prestataireSoinsDTO.getTelephone().trim());
        prestataireSoinsDTO.setPiece(prestataireSoinsDTO.getPiece().trim());

        if (prestataireSoinsDTO.getNom().trim().equals("")) {
            throw new BadRequestAlertException("Vous devez donner le nom du prestataire de soins.", ENTITY_NAME, "nomempty");
        }
        if (prestataireSoinsDTO.getPrenom().trim().equals("")) {
            throw new BadRequestAlertException("Vous devez donner le prénom du prestataire de soins.", ENTITY_NAME, "prenomempty");
        }
        if (prestataireSoinsDTO.getAdresse().trim().equals("")) {
            throw new BadRequestAlertException("Vous devez donner l'adresse du prestataire de soins.", ENTITY_NAME, "adresseempty");
        }
        if (prestataireSoinsDTO.getTelephone().trim().equals("")) {
            throw new BadRequestAlertException("Vous devez donner le téléphone du prestataire de soins.", ENTITY_NAME, "telephoneempty");
        }
        if (prestataireSoinsDTO.getPiece().trim().equals("")) {
            throw new BadRequestAlertException("Vous devez donner la pièce du prestataire de soins.", ENTITY_NAME, "pieceempty");
        }

        // Vérification unicité du couple type pièce et pièce
        Optional<PrestataireSoinsDTO> verifTypePieceAndPiecePrestataireSoinsDTO = prestataireSoinsService.findByTypePieceAndPiece(prestataireSoinsDTO.getStructureId(), prestataireSoinsDTO.getTypePiece().name(), prestataireSoinsDTO.getPiece());
        if (verifTypePieceAndPiecePrestataireSoinsDTO.isPresent()) {
            throw new BadRequestAlertException("Le couple type pièce et pièce ('"+prestataireSoinsDTO.getTypePiece().name()+", "+prestataireSoinsDTO.getPiece()+"' est déjà utilisé par le prestataire de soins : '"+verifTypePieceAndPiecePrestataireSoinsDTO.get().getNom()+" "+verifTypePieceAndPiecePrestataireSoinsDTO.get().getPrenom()+"'.", ENTITY_NAME, "typePieceAndPieceexists");
        }
        Instant currentDate = Instant.now();
        prestataireSoinsDTO.setDateCreation(currentDate);
        PrestataireSoinsDTO result = prestataireSoinsService.save(prestataireSoinsDTO);
        return ResponseEntity.created(new URI("/api/prestataire-soins/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(ENTITY_NAME, result.getId().toString()))
            .body(result);
    }

    /**
     * {@code PUT  /prestataire-soins} : Updates an existing prestataireSoins.
     *
     * @param prestataireSoinsDTO the prestataireSoinsDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated prestataireSoinsDTO,
     * or with status {@code 400 (Bad Request)} if the prestataireSoinsDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the prestataireSoinsDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/prestataire-soins")
    public ResponseEntity<PrestataireSoinsDTO> updatePrestataireSoins(@RequestBody PrestataireSoinsDTO prestataireSoinsDTO) throws URISyntaxException {
        log.debug("REST request to update PrestataireSoins : {}", prestataireSoinsDTO);
        if (prestataireSoinsDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        prestataireSoinsDTO.setNom(prestataireSoinsDTO.getNom().trim());
        prestataireSoinsDTO.setPrenom(prestataireSoinsDTO.getPrenom().trim());
        prestataireSoinsDTO.setAdresse(prestataireSoinsDTO.getAdresse().trim());
        prestataireSoinsDTO.setTelephone(prestataireSoinsDTO.getTelephone().trim());
        prestataireSoinsDTO.setPiece(prestataireSoinsDTO.getPiece().trim());

        if (prestataireSoinsDTO.getNom().trim().equals("")) {
            throw new BadRequestAlertException("Vous devez donner le nom du prestataire de soins.", ENTITY_NAME, "nomempty");
        }
        if (prestataireSoinsDTO.getPrenom().trim().equals("")) {
            throw new BadRequestAlertException("Vous devez donner le prénom du prestataire de soins.", ENTITY_NAME, "prenomempty");
        }
        if (prestataireSoinsDTO.getAdresse().trim().equals("")) {
            throw new BadRequestAlertException("Vous devez donner l'adresse du prestataire de soins.", ENTITY_NAME, "adresseempty");
        }
        if (prestataireSoinsDTO.getTelephone().trim().equals("")) {
            throw new BadRequestAlertException("Vous devez donner le téléphone du prestataire de soins.", ENTITY_NAME, "telephoneempty");
        }
        if (prestataireSoinsDTO.getPiece().trim().equals("")) {
            throw new BadRequestAlertException("Vous devez donner la pièce du prestataire de soins.", ENTITY_NAME, "pieceempty");
        }
        // Vérification unicité du couple type pièce et pièce
        Optional<PrestataireSoinsDTO> verifTypePieceAndPiecePrestataireSoinsDTO = prestataireSoinsService.findByTypePieceAndPieceBeforeUpdate(prestataireSoinsDTO.getStructureId(), prestataireSoinsDTO.getId(), prestataireSoinsDTO.getTypePiece().name(), prestataireSoinsDTO.getPiece());
        if (verifTypePieceAndPiecePrestataireSoinsDTO.isPresent()) {
            throw new BadRequestAlertException("Le couple type pièce et pièce ('"+prestataireSoinsDTO.getTypePiece()+", "+prestataireSoinsDTO.getPiece()+"' est déjà utilisé par le prestataire de soins : '"+verifTypePieceAndPiecePrestataireSoinsDTO.get().getNom()+" "+verifTypePieceAndPiecePrestataireSoinsDTO.get().getPrenom()+"'.", ENTITY_NAME, "typePieceAndPieceexists");
        }
        Instant currentDate = Instant.now();
        prestataireSoinsDTO.setDateLastUpdate(currentDate);
        PrestataireSoinsDTO result = prestataireSoinsService.save(prestataireSoinsDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(ENTITY_NAME, prestataireSoinsDTO.getId().toString()))
            .body(result);
    }

    /**
     * {@code GET  /prestataire-soins} : get all the prestataireSoins.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of prestataireSoins in body.
     */
    @GetMapping("/prestataire-soins")
    public ResponseEntity<List<PrestataireSoinsDTO>> getAllPrestataireSoins(Pageable pageable) {
        log.debug("REST request to get a page of PrestataireSoins");
        Page<PrestataireSoinsDTO> page = prestataireSoinsService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(page, "/api/prestataire-soins");
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /prestataire-soins/:id} : get the "id" prestataireSoins.
     *
     * @param id the id of the prestataireSoinsDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the prestataireSoinsDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/prestataire-soins/{id}")
    public ResponseEntity<PrestataireSoinsDTO> getPrestataireSoins(@PathVariable Long id) {
        log.debug("REST request to get PrestataireSoins : {}", id);
        Optional<PrestataireSoinsDTO> prestataireSoinsDTO = prestataireSoinsService.findOne(id);
        return ResponseUtil.wrapOrNotFound(prestataireSoinsDTO);
    }

      /**
     * {@code DELETE  /prestataire-soins/:id} : delete the "id" PrestataireSoins.
     *
     * @param id the id of the PrestataireSoinsDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/prestataire-soins/{userId}/{id}")
    public ResponseEntity<Void> deletePrestataireSoins(@PathVariable Long userId, @PathVariable Long id) {
        log.debug("REST request to delete Services : {}", id);
        Optional<PrestataireSoinsDTO> prestataireSoinsDTO = prestataireSoinsService.findOne(id);
        if (prestataireSoinsDTO.isPresent()) {
            if (prestataireSoinsDTO.get().getEtat() == EtatPrestataireSoins.SUPPRIME) {
                throw new BadRequestAlertException("Le prestataire de soins "+prestataireSoinsDTO.get().getNom()+" "+prestataireSoinsDTO.get().getPrenom()+" est déjà supprimé !", ENTITY_NAME, "PrestataireSoinsDejaSupprime"); 
            }
        } else {
            throw new BadRequestAlertException("Prestataire de soins introuvable !", ENTITY_NAME, "PrestataireSoinsIntrouvable");
        }
        Instant currentDate = Instant.now();

        prestataireSoinsDTO.get().setEtat(EtatPrestataireSoins.SUPPRIME);
        prestataireSoinsDTO.get().setDateLastUpdate(currentDate);
        prestataireSoinsDTO.get().setIdLastUserUpdate(userId);

        prestataireSoinsService.save(prestataireSoinsDTO.get());
        return ResponseEntity.noContent().headers(HeaderUtil.createEntityDeletionAlert(ENTITY_NAME, id.toString())).build();
    }


    /**
     * GET /prestataire-soins/recherche : get all the prestataire-soins By Structure and motCles.
     *
     * @param structureId the id of structure
     * @param motCles the nom or prenom, adresse, email, telephone, piece
     * @param pageable the pagination information
     * @return the ResponseEntity with status 200 (OK) and the list of prestataire-soins in body
     */
    @GetMapping("/prestataire-soins/recherche")
    public ResponseEntity<List<PrestataireSoinsDTO>> getPrestataireSoinsByStructureAndMotcles(
            Long structureId, String motCles, Pageable pageable) {
        log.debug("REST request to get All of PrestataireSoins By critères");
        // Enlever les espaces des critères de recherches
        motCles = motCles.trim();

        Page<PrestataireSoinsDTO> page = prestataireSoinsService.findByStructureAndMotcles(structureId, !motCles.equals("") ? motCles : null, pageable);

        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(page, "/api/prestataire-soins/recherche");
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

        /**
     * GET /prestataire-soins/recherche : get all the prestataire-soins By Structure.
     *
     * @param structureId the id of structure
     * @return the ResponseEntity with status 200 (OK) and the list of prestataire-soins in body
     */
    @GetMapping("/prestataire-soins/structure/{structureId}")
    public List<PrestataireSoinsDTO> getPrestataireSoinsByStructure(@PathVariable Long structureId) {
        log.debug("REST request to get All of PrestataireSoins By Structure ; {}", structureId);

        return prestataireSoinsService.findByStructure(structureId);
    }
}
