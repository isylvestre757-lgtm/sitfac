package sn.cmu.sitfac.web.rest;

import sn.cmu.sitfac.config.ApplicationProperties;
import sn.cmu.sitfac.service.ClientService;
import sn.cmu.sitfac.web.rest.errors.BadRequestAlertException;
import sn.cmu.sitfac.web.rest.util.HeaderUtil;
import sn.cmu.sitfac.web.rest.util.PaginationUtil;
import sn.cmu.sitfac.service.dto.ClientDTO;
import sn.cmu.sitfac.service.dto.PrestataireDTO;
import io.github.jhipster.web.util.ResponseUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.net.URI;
import java.net.URISyntaxException;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import javax.servlet.http.HttpServletRequest;
import org.springframework.http.MediaType;
import org.springframework.http.HttpMethod;

/**
 * REST controller for managing Client.
 */
@RestController
@RequestMapping("/api")
public class ClientResource {

    private final Logger log = LoggerFactory.getLogger(ClientResource.class);

    private static final String ENTITY_NAME = "sitfacClient";
    public static final String AUTHORIZATION_HEADER = "Authorization";

    @Autowired
    ApplicationProperties applicationProperties;

    private final ClientService clientService;

    @Autowired
    private HttpServletRequest request;


    public ClientResource(ClientService clientService) {
        this.clientService = clientService;
    }

    /**
     * POST  /clients : Create a new client.
     *
     * @param clientDTO the clientDTO to create
     * @return the ResponseEntity with status 201 (Created) and with body the new clientDTO, or with status 400 (Bad Request) if the client has already an ID
     * @throws URISyntaxException if the Location URI syntax is incorrect
     */
    @PostMapping("/clients")
    public ResponseEntity<ClientDTO> createClient(@RequestBody ClientDTO clientDTO) throws URISyntaxException {
        log.debug("REST request to save Client : {}", clientDTO);
        if (clientDTO.getId() != null) {
            throw new BadRequestAlertException("A new client cannot already have an ID", ENTITY_NAME, "idexists");
        }
        ClientDTO result = clientService.save(clientDTO);
        return ResponseEntity.created(new URI("/api/clients/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(ENTITY_NAME, result.getId().toString()))
            .body(result);
    }

    /**
     * PUT  /clients : Updates an existing client.
     *
     * @param clientDTO the clientDTO to update
     * @return the ResponseEntity with status 200 (OK) and with body the updated clientDTO,
     * or with status 400 (Bad Request) if the clientDTO is not valid,
     * or with status 500 (Internal Server Error) if the clientDTO couldn't be updated
     * @throws URISyntaxException if the Location URI syntax is incorrect
     */
    @PutMapping("/clients")
    public ResponseEntity<ClientDTO> updateClient(@RequestBody ClientDTO clientDTO) throws URISyntaxException {
        log.debug("REST request to update Client : {}", clientDTO);
        if (clientDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        ClientDTO result = clientService.save(clientDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(ENTITY_NAME, clientDTO.getId().toString()))
            .body(result);
    }

    /**
     * GET  /clients : get all the clients.
     *
     * @param pageable the pagination information
     * @return the ResponseEntity with status 200 (OK) and the list of clients in body
     */
    @GetMapping("/clients")
    public ResponseEntity<List<ClientDTO>> getAllClients(Pageable pageable) {
        log.debug("REST request to get a page of Clients");
        Page<ClientDTO> page = clientService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(page, "/api/clients");
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * GET  /clients/:id : get the "id" client.
     *
     * @param id the id of the clientDTO to retrieve
     * @return the ResponseEntity with status 200 (OK) and with body the clientDTO, or with status 404 (Not Found)
     */
    @GetMapping("/clients/{id}")
    public ResponseEntity<ClientDTO> getClient(@PathVariable Long id) {
        log.debug("REST request to get Client : {}", id);
        Optional<ClientDTO> clientDTO = clientService.findOne(id);
        return ResponseUtil.wrapOrNotFound(clientDTO);
    }

    /**
     * DELETE  /clients/:id : delete the "id" client.
     *
     * @param id the id of the clientDTO to delete
     * @return the ResponseEntity with status 200 (OK)
     */
    @DeleteMapping("/clients/{id}")
    public ResponseEntity<Void> deleteClient(@PathVariable Long id) {
        log.debug("REST request to delete Client : {}", id);
        clientService.delete(id);
        return ResponseEntity.ok().headers(HeaderUtil.createEntityDeletionAlert(ENTITY_NAME, id.toString())).build();
    }

    /**
     * GET  /clients/type-piece-piece : get By TypePiece and Piece
     *
     * @param typePiece,piece
     * @return the ResponseEntity with status 200 (OK) and with body the clientDTO, or with status 404 (Not Found)
     */
    @GetMapping("/clients/type-piece-piece")
    public ResponseEntity<ClientDTO> getClientByPieceTypePiece(String typePiece, String piece) {
        log.debug("REST request to get Client By TypePiece and Piece : {} - {}", typePiece, piece);
        Optional<ClientDTO> clientDTO = clientService.getClientByPieceTypePiece(typePiece, piece);
        if (clientDTO.isPresent()) {
            return ResponseUtil.wrapOrNotFound(clientDTO);
        } else {
            throw new BadRequestAlertException("CLIENT_INTROUVABLE", ENTITY_NAME, "CLient Introuvable");
        }
        
    }

    /**
     * GET  /clients/recherche : get BY nom, prenom, dateNaissance, nomMere, prenomMere, prenomPere, cniMere, cniPere
     *
     * @param nom, prenom, dateNaissance, nomMere, prenomMere, prenomPere, cniMere, cniPere
     * @return the ResponseEntity with status 200 (OK) and with body the clientDTO, or with status 404 (Not Found)
     */
    @GetMapping("/clients/criteres")
    public ResponseEntity<ClientDTO> getClientByCriteres(String nom, String prenom, String dateNaissance) {
        log.debug("REST request to get Client By nom, prenom, dateNaissance: {} - {}", nom, prenom);
        LocalDate dateDeNaissance = LocalDate.parse(dateNaissance);
        List<ClientDTO> clientsDTO = clientService.getClientByCriteres(nom, prenom, dateDeNaissance);
        if (clientsDTO.size() > 0) {
            return ResponseEntity.ok().body(clientsDTO.get(0));
        } else {
            throw new BadRequestAlertException("CLIENT_INTROUVABLE", ENTITY_NAME, "CLient Introuvable.");
        }
        
    }

    /**
     * GET  /clients/recherche : get BY nom, prenom, dateNaissance, nomMere, prenomMere, prenomPere, cniMere, cniPere
     *
     * @param nom, prenom, dateNaissance, nomMere, prenomMere, prenomPere, cniMere, cniPere
     * @return the ResponseEntity with status 200 (OK) and with body the clientDTO, or with status 404 (Not Found)
     */
    @GetMapping("/clients/criteres/list")
    public ResponseEntity<List<ClientDTO>> getListClientByCriteres(String nom, String prenom, String dateNaissance) {
        log.debug("REST request to get Client By nom, prenom, dateNaissance: {} - {}", nom, prenom);
        LocalDate dateDeNaissance = LocalDate.parse(dateNaissance);
        List<ClientDTO> clientsDTO = clientService.getClientByCriteres(nom, prenom, dateDeNaissance);
        if (clientsDTO.size() > 0) {
            return ResponseEntity.ok().body(clientsDTO);
        } else {
            //throw new BadRequestAlertException("CLIENT_INTROUVABLE", ENTITY_NAME, "CLient Introuvable.");
            return null;
        }
        
    }

    /**
     * GET  /clients/prestataire : get By Prestataire
     *
     * @param structureId
     * @param typePiece,piece,dateNaissance
     * @return the ResponseEntity with status 200 (OK) and with body the clientDTO, or with status 404 (Not Found)
     */
    @GetMapping("/clients/prestataire")
    public List<ClientDTO> getClientByPrestataire(Long structureId, String typePiece, String piece, String dateNaissance) {
        log.debug("REST request to get Client By Prestataire  : {} - {} - {} - {}", structureId, typePiece, piece, dateNaissance);
        LocalDate dateDeNaissance = LocalDate.parse(dateNaissance);

        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add(AUTHORIZATION_HEADER, bearerToken);


        HttpEntity<PrestataireDTO> requestEntityPrestataire = new HttpEntity<>(headers);
        PrestataireDTO prestataireDTO = new PrestataireDTO();
        ResponseEntity<PrestataireDTO> responseEntityPrestataire = restTemplate.exchange(
                        applicationProperties.getRestUrlAdmin() + "/api/prestataires/structure/"
                                + structureId,
                        HttpMethod.GET, requestEntityPrestataire, PrestataireDTO.class);
                prestataireDTO = responseEntityPrestataire.getBody();
        return  clientService.getClientByPrestataire(prestataireDTO.getId(), typePiece, piece, dateDeNaissance);
        
    }
}
