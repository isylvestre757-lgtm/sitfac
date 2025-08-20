package sn.cmu.sitfac.web.rest;

import sn.cmu.sitfac.config.ApplicationProperties;
import sn.cmu.sitfac.service.DetailOrdonnanceMedicService;
import sn.cmu.sitfac.web.rest.errors.BadRequestAlertException;
import sn.cmu.sitfac.web.rest.util.HeaderUtil;
import sn.cmu.sitfac.web.rest.util.PaginationUtil;
import sn.cmu.sitfac.service.dto.DetailOrdonnanceMedicDTO;
import sn.cmu.sitfac.service.dto.DetailOrdonnanceMedicsListDto;
import sn.cmu.sitfac.service.dto.MedicamentsIDDto;
import sn.cmu.sitfac.service.dto.MedicamentsListDto;
import io.github.jhipster.web.util.ResponseUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpEntity;
import org.springframework.http.MediaType;

import java.net.URI;
import java.net.URISyntaxException;

import java.util.List;
import java.util.Optional;
import java.util.ArrayList;

import org.springframework.web.client.RestTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import javax.servlet.http.HttpServletRequest;




/**
 * REST controller for managing DetailOrdonnanceMedic.
 */
@RestController
@RequestMapping("/api")
public class DetailOrdonnanceMedicResource {

    private final Logger log = LoggerFactory.getLogger(DetailOrdonnanceMedicResource.class);

    private static final String ENTITY_NAME = "sitfacDetailOrdonnanceMedic";

    public static final String AUTHORIZATION_HEADER = "Authorization";

    private final DetailOrdonnanceMedicService detailOrdonnanceMedicService;

    RestTemplate restTemplate = new RestTemplate();

    HttpHeaders headers = new HttpHeaders();

    @Autowired
    private HttpServletRequest request;
    
    @Autowired
    ApplicationProperties applicationProperties;

    public DetailOrdonnanceMedicResource(DetailOrdonnanceMedicService detailOrdonnanceMedicService) {
        this.detailOrdonnanceMedicService = detailOrdonnanceMedicService;
    }

    /**
     * POST  /detail-ordonnance-medics : Create a new detailOrdonnanceMedic.
     *
     * @param detailOrdonnanceMedicDTO the detailOrdonnanceMedicDTO to create
     * @return the ResponseEntity with status 201 (Created) and with body the new detailOrdonnanceMedicDTO, or with status 400 (Bad Request) if the detailOrdonnanceMedic has already an ID
     * @throws URISyntaxException if the Location URI syntax is incorrect
     */
    @PostMapping("/detail-ordonnance-medics")
    public ResponseEntity<DetailOrdonnanceMedicDTO> createDetailOrdonnanceMedic(@RequestBody DetailOrdonnanceMedicDTO detailOrdonnanceMedicDTO) throws URISyntaxException {
        log.debug("REST request to save DetailOrdonnanceMedic : {}", detailOrdonnanceMedicDTO);
        if (detailOrdonnanceMedicDTO.getId() != null) {
            throw new BadRequestAlertException("A new detailOrdonnanceMedic cannot already have an ID", ENTITY_NAME, "idexists");
        }
        DetailOrdonnanceMedicDTO result = detailOrdonnanceMedicService.save(detailOrdonnanceMedicDTO);
        return ResponseEntity.created(new URI("/api/detail-ordonnance-medics/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(ENTITY_NAME, result.getId().toString()))
            .body(result);
    }

    /**
     * PUT  /detail-ordonnance-medics : Updates an existing detailOrdonnanceMedic.
     *
     * @param detailOrdonnanceMedicDTO the detailOrdonnanceMedicDTO to update
     * @return the ResponseEntity with status 200 (OK) and with body the updated detailOrdonnanceMedicDTO,
     * or with status 400 (Bad Request) if the detailOrdonnanceMedicDTO is not valid,
     * or with status 500 (Internal Server Error) if the detailOrdonnanceMedicDTO couldn't be updated
     * @throws URISyntaxException if the Location URI syntax is incorrect
     */
    @PutMapping("/detail-ordonnance-medics")
    public ResponseEntity<DetailOrdonnanceMedicDTO> updateDetailOrdonnanceMedic(@RequestBody DetailOrdonnanceMedicDTO detailOrdonnanceMedicDTO) throws URISyntaxException {
        log.debug("REST request to update DetailOrdonnanceMedic : {}", detailOrdonnanceMedicDTO);
        if (detailOrdonnanceMedicDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        DetailOrdonnanceMedicDTO result = detailOrdonnanceMedicService.save(detailOrdonnanceMedicDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(ENTITY_NAME, detailOrdonnanceMedicDTO.getId().toString()))
            .body(result);
    }

    /**
     * GET  /detail-ordonnance-medics : get all the detailOrdonnanceMedics.
     *
     * @param pageable the pagination information
     * @return the ResponseEntity with status 200 (OK) and the list of detailOrdonnanceMedics in body
     */
    @GetMapping("/detail-ordonnance-medics")
    public ResponseEntity<List<DetailOrdonnanceMedicDTO>> getAllDetailOrdonnanceMedics(Pageable pageable) {
        log.debug("REST request to get a page of DetailOrdonnanceMedics");
        Page<DetailOrdonnanceMedicDTO> page = detailOrdonnanceMedicService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(page, "/api/detail-ordonnance-medics");
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * GET  /detail-ordonnance-medics/:id : get the "id" detailOrdonnanceMedic.
     *
     * @param id the id of the detailOrdonnanceMedicDTO to retrieve
     * @return the ResponseEntity with status 200 (OK) and with body the detailOrdonnanceMedicDTO, or with status 404 (Not Found)
     */
    @GetMapping("/detail-ordonnance-medics/{id}")
    public ResponseEntity<DetailOrdonnanceMedicDTO> getDetailOrdonnanceMedic(@PathVariable Long id) {
        log.debug("REST request to get DetailOrdonnanceMedic : {}", id);
        Optional<DetailOrdonnanceMedicDTO> detailOrdonnanceMedicDTO = detailOrdonnanceMedicService.findOne(id);
        return ResponseUtil.wrapOrNotFound(detailOrdonnanceMedicDTO);
    }

    /**
     * DELETE  /detail-ordonnance-medics/:id : delete the "id" detailOrdonnanceMedic.
     *
     * @param id the id of the detailOrdonnanceMedicDTO to delete
     * @return the ResponseEntity with status 200 (OK)
     */
    @DeleteMapping("/detail-ordonnance-medics/{id}")
    public ResponseEntity<Void> deleteDetailOrdonnanceMedic(@PathVariable Long id) {
        log.debug("REST request to delete DetailOrdonnanceMedic : {}", id);
        detailOrdonnanceMedicService.delete(id);
        return ResponseEntity.ok().headers(HeaderUtil.createEntityDeletionAlert(ENTITY_NAME, id.toString())).build();
    }

    /**
     * GET  /detail-ordonnance-medics : get all the detailOrdonnanceMedics by numero_ordonnance.
     *
     * @param pageable the pagination information
     * @return the ResponseEntity with status 200 (OK) and the list of detailOrdonnanceMedics in body
     */
    @PostMapping("/detail-ordonnance-medics/find")
    public List<DetailOrdonnanceMedicDTO> getAllDetailOrdonnanceMedicsByNumero(@RequestBody String numeroOrdonnance) {
        log.debug("REST request to get a page of DetailOrdonnanceMedics");
        List<DetailOrdonnanceMedicDTO> detailOrdonnanceMedicDTOs = detailOrdonnanceMedicService.findByNumeroOrdonnance(numeroOrdonnance);

        if (detailOrdonnanceMedicDTOs.size() > 0) 
        {
            try 
            {
                RestTemplate restTemplate = new RestTemplate();
                HttpHeaders headers = new HttpHeaders(); 
                String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
                headers.setContentType(MediaType.APPLICATION_JSON);        
                headers.add(AUTHORIZATION_HEADER, bearerToken);

                List<Long> medicamentsIds = new ArrayList<Long>();
                for(int d = 0; d < detailOrdonnanceMedicDTOs.size(); d++) {
                    medicamentsIds.add(detailOrdonnanceMedicDTOs.get(d).getMedicamentId());
                }
                MedicamentsIDDto medicamentsIDDto = new MedicamentsIDDto();
                medicamentsIDDto.setMedicamentsIds(medicamentsIds);
                
                //Medicaments OBJ
                HttpEntity<MedicamentsIDDto> entityPrestationsID = new HttpEntity<MedicamentsIDDto>(medicamentsIDDto,headers);
                MedicamentsListDto psDTO = restTemplate.postForObject(this.applicationProperties.getRestUrlAdmin()+"/api/medicaments/services", entityPrestationsID, MedicamentsListDto.class); 
                
                for(int y = 0; y < detailOrdonnanceMedicDTOs.size(); y++) 
                {
                    for(int z = 0; z < psDTO.getMedicaments().size(); z++) 
                    {
                        if(detailOrdonnanceMedicDTOs.get(y).getMedicamentId()==psDTO.getMedicaments().get(z).getId())
                        {
                            detailOrdonnanceMedicDTOs.get(y).setMedicament(psDTO.getMedicaments().get(z));
                            break;
                        }
                    }
                }
                
            }
            catch(Exception e) {
                throw new BadRequestAlertException(e.getMessage(), ENTITY_NAME, "Echec de la requete");
            }
            

        }

        return detailOrdonnanceMedicDTOs;
    }

    /**
     * GET  /detail-ordonnance-medics/find/infos : get all the detailOrdonnanceMedics by numero_ordonnance.
     *
     * @param numeroOrdonnance
     * @return the ResponseEntity with status 200 (OK) and the list of detailOrdonnanceMedics in body
     */
    @PostMapping("/detail-ordonnance-medics/find/infos")
    public DetailOrdonnanceMedicsListDto getInfosOrdonnanceMedicsByNumero(@RequestBody String numeroOrdonnance) {
        log.debug("REST request to get all DetailOrdonnanceMedics by numeroOrdonnance : {}", numeroOrdonnance);
        List<DetailOrdonnanceMedicDTO> detailOrdonnanceMedicDTOs = detailOrdonnanceMedicService.findByNumeroOrdonnance(numeroOrdonnance);

        if (detailOrdonnanceMedicDTOs.size() > 0) 
        {
            try 
            {
                RestTemplate restTemplate = new RestTemplate();
                HttpHeaders headers = new HttpHeaders(); 
                String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
                headers.setContentType(MediaType.APPLICATION_JSON);        
                headers.add(AUTHORIZATION_HEADER, bearerToken);

                List<Long> medicamentsIds = new ArrayList<Long>();
                for(int d = 0; d < detailOrdonnanceMedicDTOs.size(); d++) {
                    medicamentsIds.add(detailOrdonnanceMedicDTOs.get(d).getMedicamentId());
                }
                MedicamentsIDDto medicamentsIDDto = new MedicamentsIDDto();
                medicamentsIDDto.setMedicamentsIds(medicamentsIds);
                
                //Medicaments OBJ
                HttpEntity<MedicamentsIDDto> entityPrestationsID = new HttpEntity<MedicamentsIDDto>(medicamentsIDDto,headers);
                MedicamentsListDto psDTO = restTemplate.postForObject(this.applicationProperties.getRestUrlAdmin()+"/api/medicaments/services", entityPrestationsID, MedicamentsListDto.class); 
                
                for(int y = 0; y < detailOrdonnanceMedicDTOs.size(); y++) 
                {
                    for(int z = 0; z < psDTO.getMedicaments().size(); z++) 
                    {
                        if(detailOrdonnanceMedicDTOs.get(y).getMedicamentId()==psDTO.getMedicaments().get(z).getId())
                        {
                            detailOrdonnanceMedicDTOs.get(y).setMedicament(psDTO.getMedicaments().get(z));
                            
        log.debug("REST request detailOrdonnanceMedicDTOs : {}", detailOrdonnanceMedicDTOs);
                            break;
                        }
                    }
                }
                
            }
            catch(Exception e) {
                throw new BadRequestAlertException(e.getMessage(), ENTITY_NAME, "Echec de la requete");
            }
            

        }
        DetailOrdonnanceMedicsListDto detailOrdonnanceMedicsListDto = new DetailOrdonnanceMedicsListDto();
        detailOrdonnanceMedicsListDto.setDetailOrdonnanceMedicaments(detailOrdonnanceMedicDTOs);
        return detailOrdonnanceMedicsListDto;
    }
}
