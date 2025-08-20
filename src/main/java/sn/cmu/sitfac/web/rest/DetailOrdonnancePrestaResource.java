package sn.cmu.sitfac.web.rest;

import sn.cmu.sitfac.config.ApplicationProperties;
import sn.cmu.sitfac.service.DetailOrdonnancePrestaService;
import sn.cmu.sitfac.web.rest.errors.BadRequestAlertException;
import sn.cmu.sitfac.web.rest.util.HeaderUtil;
import sn.cmu.sitfac.web.rest.util.PaginationUtil;
import sn.cmu.sitfac.service.dto.DetailOrdonnancePrestaDTO;
import sn.cmu.sitfac.service.dto.DetailOrdonnancePrestasListDto;
import sn.cmu.sitfac.service.dto.PrestationsIDDto;
import sn.cmu.sitfac.service.dto.PrestationsListDto;
import io.github.jhipster.web.util.ResponseUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import javax.servlet.http.HttpServletRequest;
import org.springframework.http.HttpEntity;
import org.springframework.http.MediaType;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * REST controller for managing DetailOrdonnancePresta.
 */
@RestController
@RequestMapping("/api")
public class DetailOrdonnancePrestaResource {

    private final Logger log = LoggerFactory.getLogger(DetailOrdonnancePrestaResource.class);

    private static final String ENTITY_NAME = "sitfacDetailOrdonnancePresta";

    private final DetailOrdonnancePrestaService detailOrdonnancePrestaService;

    public static final String AUTHORIZATION_HEADER = "Authorization";

    RestTemplate restTemplate = new RestTemplate();

    HttpHeaders headers = new HttpHeaders();

    @Autowired
    private HttpServletRequest request;
    
    @Autowired
    ApplicationProperties applicationProperties;

    public DetailOrdonnancePrestaResource(DetailOrdonnancePrestaService detailOrdonnancePrestaService) {
        this.detailOrdonnancePrestaService = detailOrdonnancePrestaService;
    }

    /**
     * POST  /detail-ordonnance-prestas : Create a new detailOrdonnancePresta.
     *
     * @param detailOrdonnancePrestaDTO the detailOrdonnancePrestaDTO to create
     * @return the ResponseEntity with status 201 (Created) and with body the new detailOrdonnancePrestaDTO, or with status 400 (Bad Request) if the detailOrdonnancePresta has already an ID
     * @throws URISyntaxException if the Location URI syntax is incorrect
     */
    @PostMapping("/detail-ordonnance-prestas")
    public ResponseEntity<DetailOrdonnancePrestaDTO> createDetailOrdonnancePresta(@RequestBody DetailOrdonnancePrestaDTO detailOrdonnancePrestaDTO) throws URISyntaxException {
        log.debug("REST request to save DetailOrdonnancePresta : {}", detailOrdonnancePrestaDTO);
        if (detailOrdonnancePrestaDTO.getId() != null) {
            throw new BadRequestAlertException("A new detailOrdonnancePresta cannot already have an ID", ENTITY_NAME, "idexists");
        }
        DetailOrdonnancePrestaDTO result = detailOrdonnancePrestaService.save(detailOrdonnancePrestaDTO);
        return ResponseEntity.created(new URI("/api/detail-ordonnance-prestas/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(ENTITY_NAME, result.getId().toString()))
            .body(result);
    }

    /**
     * PUT  /detail-ordonnance-prestas : Updates an existing detailOrdonnancePresta.
     *
     * @param detailOrdonnancePrestaDTO the detailOrdonnancePrestaDTO to update
     * @return the ResponseEntity with status 200 (OK) and with body the updated detailOrdonnancePrestaDTO,
     * or with status 400 (Bad Request) if the detailOrdonnancePrestaDTO is not valid,
     * or with status 500 (Internal Server Error) if the detailOrdonnancePrestaDTO couldn't be updated
     * @throws URISyntaxException if the Location URI syntax is incorrect
     */
    @PutMapping("/detail-ordonnance-prestas")
    public ResponseEntity<DetailOrdonnancePrestaDTO> updateDetailOrdonnancePresta(@RequestBody DetailOrdonnancePrestaDTO detailOrdonnancePrestaDTO) throws URISyntaxException {
        log.debug("REST request to update DetailOrdonnancePresta : {}", detailOrdonnancePrestaDTO);
        if (detailOrdonnancePrestaDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        DetailOrdonnancePrestaDTO result = detailOrdonnancePrestaService.save(detailOrdonnancePrestaDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(ENTITY_NAME, detailOrdonnancePrestaDTO.getId().toString()))
            .body(result);
    }

    /**
     * GET  /detail-ordonnance-prestas : get all the detailOrdonnancePrestas.
     *
     * @param pageable the pagination information
     * @return the ResponseEntity with status 200 (OK) and the list of detailOrdonnancePrestas in body
     */
    @GetMapping("/detail-ordonnance-prestas")
    public ResponseEntity<List<DetailOrdonnancePrestaDTO>> getAllDetailOrdonnancePrestas(Pageable pageable) {
        log.debug("REST request to get a page of DetailOrdonnancePrestas");
        Page<DetailOrdonnancePrestaDTO> page = detailOrdonnancePrestaService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(page, "/api/detail-ordonnance-prestas");
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * GET  /detail-ordonnance-prestas/:id : get the "id" detailOrdonnancePresta.
     *
     * @param id the id of the detailOrdonnancePrestaDTO to retrieve
     * @return the ResponseEntity with status 200 (OK) and with body the detailOrdonnancePrestaDTO, or with status 404 (Not Found)
     */
    @GetMapping("/detail-ordonnance-prestas/{id}")
    public ResponseEntity<DetailOrdonnancePrestaDTO> getDetailOrdonnancePresta(@PathVariable Long id) {
        log.debug("REST request to get DetailOrdonnancePresta : {}", id);
        Optional<DetailOrdonnancePrestaDTO> detailOrdonnancePrestaDTO = detailOrdonnancePrestaService.findOne(id);
        return ResponseUtil.wrapOrNotFound(detailOrdonnancePrestaDTO);
    }

    /**
     * DELETE  /detail-ordonnance-prestas/:id : delete the "id" detailOrdonnancePresta.
     *
     * @param id the id of the detailOrdonnancePrestaDTO to delete
     * @return the ResponseEntity with status 200 (OK)
     */
    @DeleteMapping("/detail-ordonnance-prestas/{id}")
    public ResponseEntity<Void> deleteDetailOrdonnancePresta(@PathVariable Long id) {
        log.debug("REST request to delete DetailOrdonnancePresta : {}", id);
        detailOrdonnancePrestaService.delete(id);
        return ResponseEntity.ok().headers(HeaderUtil.createEntityDeletionAlert(ENTITY_NAME, id.toString())).build();
    }

    /**
     * GET  /detail-ordonnance-prestas/find : get all the detailOrdonnanceMedics by numero_ordonnance.
     *
     * @param pageable the pagination information
     * @return the ResponseEntity with status 200 (OK) and the list of detailOrdonnanceMedics in body
     */
    @PostMapping("/detail-ordonnance-prestas/find")
    public DetailOrdonnancePrestasListDto getAllDetailOrdonnancePrestaByNumero(@RequestBody String numeroOrdonnance) {
        log.debug("REST request to get a page of DetailOrdonnancePrestas");
        DetailOrdonnancePrestasListDto detailOrdonnancePrestasListDto = new DetailOrdonnancePrestasListDto();
        List<DetailOrdonnancePrestaDTO> detailOrdonnancePrestaDTOs = detailOrdonnancePrestaService.findByNumeroOrdonnance(numeroOrdonnance);
        
        if (detailOrdonnancePrestaDTOs.size() > 0) 
        {
            try 
            {
                RestTemplate restTemplate = new RestTemplate();
                HttpHeaders headers = new HttpHeaders(); 
                String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
                headers.setContentType(MediaType.APPLICATION_JSON);        
                headers.add(AUTHORIZATION_HEADER, bearerToken);

                List<Long> prestationsIds = new ArrayList<Long>();
                for(int d = 0; d < detailOrdonnancePrestaDTOs.size(); d++) {
                    prestationsIds.add(detailOrdonnancePrestaDTOs.get(d).getPrestationId());
                }
                PrestationsIDDto prestationsIDDto = new PrestationsIDDto();
                prestationsIDDto.setPrestationsIds(prestationsIds);
                
                //Prestations OBJ
                HttpEntity<PrestationsIDDto> entityPrestationsID = new HttpEntity<PrestationsIDDto>(prestationsIDDto,headers);
                PrestationsListDto psDTO = restTemplate.postForObject(this.applicationProperties.getRestUrlAdmin()+"/api/prestations/services", entityPrestationsID, PrestationsListDto.class); 
                
                for(int y = 0; y < detailOrdonnancePrestaDTOs.size(); y++) 
                {
                    for(int z = 0; z < psDTO.getPrestations().size(); z++) 
                    {
                        if(detailOrdonnancePrestaDTOs.get(y).getPrestationId()==psDTO.getPrestations().get(z).getId())
                        {
                            detailOrdonnancePrestaDTOs.get(y).setPrestation(psDTO.getPrestations().get(z));
                            break;
                        }
                    }
                }
                
            }
            catch(Exception e) {
                throw new BadRequestAlertException(e.getMessage(), ENTITY_NAME, "Echec de la requete");
            }
            

        }
        detailOrdonnancePrestasListDto.setDetailOrdonnancePrestas(detailOrdonnancePrestaDTOs);
        return detailOrdonnancePrestasListDto;
    }
}
