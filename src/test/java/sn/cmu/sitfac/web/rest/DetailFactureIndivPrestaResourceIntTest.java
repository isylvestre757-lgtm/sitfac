package sn.cmu.sitfac.web.rest;

import sn.cmu.sitfac.SitfacApp;

import sn.cmu.sitfac.domain.DetailFactureIndivPresta;
import sn.cmu.sitfac.repository.DetailFactureIndivPrestaRepository;
import sn.cmu.sitfac.service.DetailFactureIndivPrestaService;
import sn.cmu.sitfac.service.dto.DetailFactureIndivPrestaDTO;
import sn.cmu.sitfac.service.mapper.DetailFactureIndivPrestaMapper;
import sn.cmu.sitfac.web.rest.errors.ExceptionTranslator;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.MockitoAnnotations;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.web.PageableHandlerMethodArgumentResolver;
import org.springframework.http.MediaType;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.Validator;

import javax.persistence.EntityManager;
import java.util.List;


import static sn.cmu.sitfac.web.rest.TestUtil.createFormattingConversionService;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Test class for the DetailFactureIndivPrestaResource REST controller.
 *
 * @see DetailFactureIndivPrestaResource
 */
@RunWith(SpringRunner.class)
@SpringBootTest(classes = SitfacApp.class)
public class DetailFactureIndivPrestaResourceIntTest {

    private static final Double DEFAULT_MONTANT = 1D;
    private static final Double UPDATED_MONTANT = 2D;

    private static final Integer DEFAULT_QUANTITE = 1;
    private static final Integer UPDATED_QUANTITE = 2;

    private static final String DEFAULT_MESURE = "AAAAAAAAAA";
    private static final String UPDATED_MESURE = "BBBBBBBBBB";

    private static final Long DEFAULT_TAUX_COUVERTURE = 1L;
    private static final Long UPDATED_TAUX_COUVERTURE = 2L;

    private static final Long DEFAULT_PRESTATION_ID = 1L;
    private static final Long UPDATED_PRESTATION_ID = 2L;

    @Autowired
    private DetailFactureIndivPrestaRepository detailFactureIndivPrestaRepository;

    @Autowired
    private DetailFactureIndivPrestaMapper detailFactureIndivPrestaMapper;

    @Autowired
    private DetailFactureIndivPrestaService detailFactureIndivPrestaService;

    @Autowired
    private MappingJackson2HttpMessageConverter jacksonMessageConverter;

    @Autowired
    private PageableHandlerMethodArgumentResolver pageableArgumentResolver;

    @Autowired
    private ExceptionTranslator exceptionTranslator;

    @Autowired
    private EntityManager em;

    @Autowired
    private Validator validator;

    private MockMvc restDetailFactureIndivPrestaMockMvc;

    private DetailFactureIndivPresta detailFactureIndivPresta;

    @Before
    public void setup() {
        MockitoAnnotations.initMocks(this);
        final DetailFactureIndivPrestaResource detailFactureIndivPrestaResource = new DetailFactureIndivPrestaResource(detailFactureIndivPrestaService);
        this.restDetailFactureIndivPrestaMockMvc = MockMvcBuilders.standaloneSetup(detailFactureIndivPrestaResource)
            .setCustomArgumentResolvers(pageableArgumentResolver)
            .setControllerAdvice(exceptionTranslator)
            .setConversionService(createFormattingConversionService())
            .setMessageConverters(jacksonMessageConverter)
            .setValidator(validator).build();
    }

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static DetailFactureIndivPresta createEntity(EntityManager em) {
        DetailFactureIndivPresta detailFactureIndivPresta = new DetailFactureIndivPresta()
            .montant(DEFAULT_MONTANT)
            .quantite(DEFAULT_QUANTITE)
            .mesure(DEFAULT_MESURE)
            .tauxCouverture(DEFAULT_TAUX_COUVERTURE)
            .prestationId(DEFAULT_PRESTATION_ID);
        return detailFactureIndivPresta;
    }

    @Before
    public void initTest() {
        detailFactureIndivPresta = createEntity(em);
    }

    @Test
    @Transactional
    public void createDetailFactureIndivPresta() throws Exception {
        int databaseSizeBeforeCreate = detailFactureIndivPrestaRepository.findAll().size();

        // Create the DetailFactureIndivPresta
        DetailFactureIndivPrestaDTO detailFactureIndivPrestaDTO = detailFactureIndivPrestaMapper.toDto(detailFactureIndivPresta);
        restDetailFactureIndivPrestaMockMvc.perform(post("/api/detail-facture-indiv-prestas")
            .contentType(TestUtil.APPLICATION_JSON_UTF8)
            .content(TestUtil.convertObjectToJsonBytes(detailFactureIndivPrestaDTO)))
            .andExpect(status().isCreated());

        // Validate the DetailFactureIndivPresta in the database
        List<DetailFactureIndivPresta> detailFactureIndivPrestaList = detailFactureIndivPrestaRepository.findAll();
        assertThat(detailFactureIndivPrestaList).hasSize(databaseSizeBeforeCreate + 1);
        DetailFactureIndivPresta testDetailFactureIndivPresta = detailFactureIndivPrestaList.get(detailFactureIndivPrestaList.size() - 1);
        assertThat(testDetailFactureIndivPresta.getMontant()).isEqualTo(DEFAULT_MONTANT);
        assertThat(testDetailFactureIndivPresta.getQuantite()).isEqualTo(DEFAULT_QUANTITE);
        assertThat(testDetailFactureIndivPresta.getMesure()).isEqualTo(DEFAULT_MESURE);
        assertThat(testDetailFactureIndivPresta.getTauxCouverture()).isEqualTo(DEFAULT_TAUX_COUVERTURE);
        assertThat(testDetailFactureIndivPresta.getPrestationId()).isEqualTo(DEFAULT_PRESTATION_ID);
    }

    @Test
    @Transactional
    public void createDetailFactureIndivPrestaWithExistingId() throws Exception {
        int databaseSizeBeforeCreate = detailFactureIndivPrestaRepository.findAll().size();

        // Create the DetailFactureIndivPresta with an existing ID
        detailFactureIndivPresta.setId(1L);
        DetailFactureIndivPrestaDTO detailFactureIndivPrestaDTO = detailFactureIndivPrestaMapper.toDto(detailFactureIndivPresta);

        // An entity with an existing ID cannot be created, so this API call must fail
        restDetailFactureIndivPrestaMockMvc.perform(post("/api/detail-facture-indiv-prestas")
            .contentType(TestUtil.APPLICATION_JSON_UTF8)
            .content(TestUtil.convertObjectToJsonBytes(detailFactureIndivPrestaDTO)))
            .andExpect(status().isBadRequest());

        // Validate the DetailFactureIndivPresta in the database
        List<DetailFactureIndivPresta> detailFactureIndivPrestaList = detailFactureIndivPrestaRepository.findAll();
        assertThat(detailFactureIndivPrestaList).hasSize(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    public void getAllDetailFactureIndivPrestas() throws Exception {
        // Initialize the database
        detailFactureIndivPrestaRepository.saveAndFlush(detailFactureIndivPresta);

        // Get all the detailFactureIndivPrestaList
        restDetailFactureIndivPrestaMockMvc.perform(get("/api/detail-facture-indiv-prestas?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_UTF8_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(detailFactureIndivPresta.getId().intValue())))
            .andExpect(jsonPath("$.[*].montant").value(hasItem(DEFAULT_MONTANT.doubleValue())))
            .andExpect(jsonPath("$.[*].quantite").value(hasItem(DEFAULT_QUANTITE)))
            .andExpect(jsonPath("$.[*].mesure").value(hasItem(DEFAULT_MESURE.toString())))
            .andExpect(jsonPath("$.[*].tauxCouverture").value(hasItem(DEFAULT_TAUX_COUVERTURE.intValue())))
            .andExpect(jsonPath("$.[*].prestationId").value(hasItem(DEFAULT_PRESTATION_ID.intValue())));
    }
    
    @Test
    @Transactional
    public void getDetailFactureIndivPresta() throws Exception {
        // Initialize the database
        detailFactureIndivPrestaRepository.saveAndFlush(detailFactureIndivPresta);

        // Get the detailFactureIndivPresta
        restDetailFactureIndivPrestaMockMvc.perform(get("/api/detail-facture-indiv-prestas/{id}", detailFactureIndivPresta.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_UTF8_VALUE))
            .andExpect(jsonPath("$.id").value(detailFactureIndivPresta.getId().intValue()))
            .andExpect(jsonPath("$.montant").value(DEFAULT_MONTANT.doubleValue()))
            .andExpect(jsonPath("$.quantite").value(DEFAULT_QUANTITE))
            .andExpect(jsonPath("$.mesure").value(DEFAULT_MESURE.toString()))
            .andExpect(jsonPath("$.tauxCouverture").value(DEFAULT_TAUX_COUVERTURE.intValue()))
            .andExpect(jsonPath("$.prestationId").value(DEFAULT_PRESTATION_ID.intValue()));
    }

    @Test
    @Transactional
    public void getNonExistingDetailFactureIndivPresta() throws Exception {
        // Get the detailFactureIndivPresta
        restDetailFactureIndivPrestaMockMvc.perform(get("/api/detail-facture-indiv-prestas/{id}", Long.MAX_VALUE))
            .andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    public void updateDetailFactureIndivPresta() throws Exception {
        // Initialize the database
        detailFactureIndivPrestaRepository.saveAndFlush(detailFactureIndivPresta);

        int databaseSizeBeforeUpdate = detailFactureIndivPrestaRepository.findAll().size();

        // Update the detailFactureIndivPresta
        DetailFactureIndivPresta updatedDetailFactureIndivPresta = detailFactureIndivPrestaRepository.findById(detailFactureIndivPresta.getId()).get();
        // Disconnect from session so that the updates on updatedDetailFactureIndivPresta are not directly saved in db
        em.detach(updatedDetailFactureIndivPresta);
        updatedDetailFactureIndivPresta
            .montant(UPDATED_MONTANT)
            .quantite(UPDATED_QUANTITE)
            .mesure(UPDATED_MESURE)
            .tauxCouverture(UPDATED_TAUX_COUVERTURE)
            .prestationId(UPDATED_PRESTATION_ID);
        DetailFactureIndivPrestaDTO detailFactureIndivPrestaDTO = detailFactureIndivPrestaMapper.toDto(updatedDetailFactureIndivPresta);

        restDetailFactureIndivPrestaMockMvc.perform(put("/api/detail-facture-indiv-prestas")
            .contentType(TestUtil.APPLICATION_JSON_UTF8)
            .content(TestUtil.convertObjectToJsonBytes(detailFactureIndivPrestaDTO)))
            .andExpect(status().isOk());

        // Validate the DetailFactureIndivPresta in the database
        List<DetailFactureIndivPresta> detailFactureIndivPrestaList = detailFactureIndivPrestaRepository.findAll();
        assertThat(detailFactureIndivPrestaList).hasSize(databaseSizeBeforeUpdate);
        DetailFactureIndivPresta testDetailFactureIndivPresta = detailFactureIndivPrestaList.get(detailFactureIndivPrestaList.size() - 1);
        assertThat(testDetailFactureIndivPresta.getMontant()).isEqualTo(UPDATED_MONTANT);
        assertThat(testDetailFactureIndivPresta.getQuantite()).isEqualTo(UPDATED_QUANTITE);
        assertThat(testDetailFactureIndivPresta.getMesure()).isEqualTo(UPDATED_MESURE);
        assertThat(testDetailFactureIndivPresta.getTauxCouverture()).isEqualTo(UPDATED_TAUX_COUVERTURE);
        assertThat(testDetailFactureIndivPresta.getPrestationId()).isEqualTo(UPDATED_PRESTATION_ID);
    }

    @Test
    @Transactional
    public void updateNonExistingDetailFactureIndivPresta() throws Exception {
        int databaseSizeBeforeUpdate = detailFactureIndivPrestaRepository.findAll().size();

        // Create the DetailFactureIndivPresta
        DetailFactureIndivPrestaDTO detailFactureIndivPrestaDTO = detailFactureIndivPrestaMapper.toDto(detailFactureIndivPresta);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restDetailFactureIndivPrestaMockMvc.perform(put("/api/detail-facture-indiv-prestas")
            .contentType(TestUtil.APPLICATION_JSON_UTF8)
            .content(TestUtil.convertObjectToJsonBytes(detailFactureIndivPrestaDTO)))
            .andExpect(status().isBadRequest());

        // Validate the DetailFactureIndivPresta in the database
        List<DetailFactureIndivPresta> detailFactureIndivPrestaList = detailFactureIndivPrestaRepository.findAll();
        assertThat(detailFactureIndivPrestaList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    public void deleteDetailFactureIndivPresta() throws Exception {
        // Initialize the database
        detailFactureIndivPrestaRepository.saveAndFlush(detailFactureIndivPresta);

        int databaseSizeBeforeDelete = detailFactureIndivPrestaRepository.findAll().size();

        // Delete the detailFactureIndivPresta
        restDetailFactureIndivPrestaMockMvc.perform(delete("/api/detail-facture-indiv-prestas/{id}", detailFactureIndivPresta.getId())
            .accept(TestUtil.APPLICATION_JSON_UTF8))
            .andExpect(status().isOk());

        // Validate the database is empty
        List<DetailFactureIndivPresta> detailFactureIndivPrestaList = detailFactureIndivPrestaRepository.findAll();
        assertThat(detailFactureIndivPrestaList).hasSize(databaseSizeBeforeDelete - 1);
    }

    @Test
    @Transactional
    public void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(DetailFactureIndivPresta.class);
        DetailFactureIndivPresta detailFactureIndivPresta1 = new DetailFactureIndivPresta();
        detailFactureIndivPresta1.setId(1L);
        DetailFactureIndivPresta detailFactureIndivPresta2 = new DetailFactureIndivPresta();
        detailFactureIndivPresta2.setId(detailFactureIndivPresta1.getId());
        assertThat(detailFactureIndivPresta1).isEqualTo(detailFactureIndivPresta2);
        detailFactureIndivPresta2.setId(2L);
        assertThat(detailFactureIndivPresta1).isNotEqualTo(detailFactureIndivPresta2);
        detailFactureIndivPresta1.setId(null);
        assertThat(detailFactureIndivPresta1).isNotEqualTo(detailFactureIndivPresta2);
    }

    @Test
    @Transactional
    public void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(DetailFactureIndivPrestaDTO.class);
        DetailFactureIndivPrestaDTO detailFactureIndivPrestaDTO1 = new DetailFactureIndivPrestaDTO();
        detailFactureIndivPrestaDTO1.setId(1L);
        DetailFactureIndivPrestaDTO detailFactureIndivPrestaDTO2 = new DetailFactureIndivPrestaDTO();
        assertThat(detailFactureIndivPrestaDTO1).isNotEqualTo(detailFactureIndivPrestaDTO2);
        detailFactureIndivPrestaDTO2.setId(detailFactureIndivPrestaDTO1.getId());
        assertThat(detailFactureIndivPrestaDTO1).isEqualTo(detailFactureIndivPrestaDTO2);
        detailFactureIndivPrestaDTO2.setId(2L);
        assertThat(detailFactureIndivPrestaDTO1).isNotEqualTo(detailFactureIndivPrestaDTO2);
        detailFactureIndivPrestaDTO1.setId(null);
        assertThat(detailFactureIndivPrestaDTO1).isNotEqualTo(detailFactureIndivPrestaDTO2);
    }

    @Test
    @Transactional
    public void testEntityFromId() {
        assertThat(detailFactureIndivPrestaMapper.fromId(42L).getId()).isEqualTo(42);
        assertThat(detailFactureIndivPrestaMapper.fromId(null)).isNull();
    }
}
