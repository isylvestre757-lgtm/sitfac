package sn.cmu.sitfac.web.rest;

import sn.cmu.sitfac.SitfacApp;

import sn.cmu.sitfac.domain.DetailOrdonnancePresta;
import sn.cmu.sitfac.repository.DetailOrdonnancePrestaRepository;
import sn.cmu.sitfac.service.DetailOrdonnancePrestaService;
import sn.cmu.sitfac.service.dto.DetailOrdonnancePrestaDTO;
import sn.cmu.sitfac.service.mapper.DetailOrdonnancePrestaMapper;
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
 * Test class for the DetailOrdonnancePrestaResource REST controller.
 *
 * @see DetailOrdonnancePrestaResource
 */
@RunWith(SpringRunner.class)
@SpringBootTest(classes = SitfacApp.class)
public class DetailOrdonnancePrestaResourceIntTest {

    private static final Long DEFAULT_PRESTATION_ID = 1L;
    private static final Long UPDATED_PRESTATION_ID = 2L;

    private static final Double DEFAULT_MONTANT = 1D;
    private static final Double UPDATED_MONTANT = 2D;

    private static final Integer DEFAULT_QUANTITE_PRESCRITE = 1;
    private static final Integer UPDATED_QUANTITE_PRESCRITE = 2;

    private static final Integer DEFAULT_QUANTITE_FOURNIE = 1;
    private static final Integer UPDATED_QUANTITE_FOURNIE = 2;

    @Autowired
    private DetailOrdonnancePrestaRepository detailOrdonnancePrestaRepository;

    @Autowired
    private DetailOrdonnancePrestaMapper detailOrdonnancePrestaMapper;

    @Autowired
    private DetailOrdonnancePrestaService detailOrdonnancePrestaService;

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

    private MockMvc restDetailOrdonnancePrestaMockMvc;

    private DetailOrdonnancePresta detailOrdonnancePresta;

    @Before
    public void setup() {
        MockitoAnnotations.initMocks(this);
        final DetailOrdonnancePrestaResource detailOrdonnancePrestaResource = new DetailOrdonnancePrestaResource(detailOrdonnancePrestaService);
        this.restDetailOrdonnancePrestaMockMvc = MockMvcBuilders.standaloneSetup(detailOrdonnancePrestaResource)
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
    public static DetailOrdonnancePresta createEntity(EntityManager em) {
        DetailOrdonnancePresta detailOrdonnancePresta = new DetailOrdonnancePresta()
            .prestationId(DEFAULT_PRESTATION_ID)
            .montant(DEFAULT_MONTANT)
            .quantitePrescrite(DEFAULT_QUANTITE_PRESCRITE)
            .quantiteFournie(DEFAULT_QUANTITE_FOURNIE);
        return detailOrdonnancePresta;
    }

    @Before
    public void initTest() {
        detailOrdonnancePresta = createEntity(em);
    }

    @Test
    @Transactional
    public void createDetailOrdonnancePresta() throws Exception {
        int databaseSizeBeforeCreate = detailOrdonnancePrestaRepository.findAll().size();

        // Create the DetailOrdonnancePresta
        DetailOrdonnancePrestaDTO detailOrdonnancePrestaDTO = detailOrdonnancePrestaMapper.toDto(detailOrdonnancePresta);
        restDetailOrdonnancePrestaMockMvc.perform(post("/api/detail-ordonnance-prestas")
            .contentType(TestUtil.APPLICATION_JSON_UTF8)
            .content(TestUtil.convertObjectToJsonBytes(detailOrdonnancePrestaDTO)))
            .andExpect(status().isCreated());

        // Validate the DetailOrdonnancePresta in the database
        List<DetailOrdonnancePresta> detailOrdonnancePrestaList = detailOrdonnancePrestaRepository.findAll();
        assertThat(detailOrdonnancePrestaList).hasSize(databaseSizeBeforeCreate + 1);
        DetailOrdonnancePresta testDetailOrdonnancePresta = detailOrdonnancePrestaList.get(detailOrdonnancePrestaList.size() - 1);
        assertThat(testDetailOrdonnancePresta.getPrestationId()).isEqualTo(DEFAULT_PRESTATION_ID);
        assertThat(testDetailOrdonnancePresta.getMontant()).isEqualTo(DEFAULT_MONTANT);
        assertThat(testDetailOrdonnancePresta.getQuantitePrescrite()).isEqualTo(DEFAULT_QUANTITE_PRESCRITE);
        assertThat(testDetailOrdonnancePresta.getQuantiteFournie()).isEqualTo(DEFAULT_QUANTITE_FOURNIE);
    }

    @Test
    @Transactional
    public void createDetailOrdonnancePrestaWithExistingId() throws Exception {
        int databaseSizeBeforeCreate = detailOrdonnancePrestaRepository.findAll().size();

        // Create the DetailOrdonnancePresta with an existing ID
        detailOrdonnancePresta.setId(1L);
        DetailOrdonnancePrestaDTO detailOrdonnancePrestaDTO = detailOrdonnancePrestaMapper.toDto(detailOrdonnancePresta);

        // An entity with an existing ID cannot be created, so this API call must fail
        restDetailOrdonnancePrestaMockMvc.perform(post("/api/detail-ordonnance-prestas")
            .contentType(TestUtil.APPLICATION_JSON_UTF8)
            .content(TestUtil.convertObjectToJsonBytes(detailOrdonnancePrestaDTO)))
            .andExpect(status().isBadRequest());

        // Validate the DetailOrdonnancePresta in the database
        List<DetailOrdonnancePresta> detailOrdonnancePrestaList = detailOrdonnancePrestaRepository.findAll();
        assertThat(detailOrdonnancePrestaList).hasSize(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    public void getAllDetailOrdonnancePrestas() throws Exception {
        // Initialize the database
        detailOrdonnancePrestaRepository.saveAndFlush(detailOrdonnancePresta);

        // Get all the detailOrdonnancePrestaList
        restDetailOrdonnancePrestaMockMvc.perform(get("/api/detail-ordonnance-prestas?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_UTF8_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(detailOrdonnancePresta.getId().intValue())))
            .andExpect(jsonPath("$.[*].prestationId").value(hasItem(DEFAULT_PRESTATION_ID.intValue())))
            .andExpect(jsonPath("$.[*].montant").value(hasItem(DEFAULT_MONTANT.doubleValue())))
            .andExpect(jsonPath("$.[*].quantitePrescrite").value(hasItem(DEFAULT_QUANTITE_PRESCRITE)))
            .andExpect(jsonPath("$.[*].quantiteFournie").value(hasItem(DEFAULT_QUANTITE_FOURNIE)));
    }
    
    @Test
    @Transactional
    public void getDetailOrdonnancePresta() throws Exception {
        // Initialize the database
        detailOrdonnancePrestaRepository.saveAndFlush(detailOrdonnancePresta);

        // Get the detailOrdonnancePresta
        restDetailOrdonnancePrestaMockMvc.perform(get("/api/detail-ordonnance-prestas/{id}", detailOrdonnancePresta.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_UTF8_VALUE))
            .andExpect(jsonPath("$.id").value(detailOrdonnancePresta.getId().intValue()))
            .andExpect(jsonPath("$.prestationId").value(DEFAULT_PRESTATION_ID.intValue()))
            .andExpect(jsonPath("$.montant").value(DEFAULT_MONTANT.doubleValue()))
            .andExpect(jsonPath("$.quantitePrescrite").value(DEFAULT_QUANTITE_PRESCRITE))
            .andExpect(jsonPath("$.quantiteFournie").value(DEFAULT_QUANTITE_FOURNIE));
    }

    @Test
    @Transactional
    public void getNonExistingDetailOrdonnancePresta() throws Exception {
        // Get the detailOrdonnancePresta
        restDetailOrdonnancePrestaMockMvc.perform(get("/api/detail-ordonnance-prestas/{id}", Long.MAX_VALUE))
            .andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    public void updateDetailOrdonnancePresta() throws Exception {
        // Initialize the database
        detailOrdonnancePrestaRepository.saveAndFlush(detailOrdonnancePresta);

        int databaseSizeBeforeUpdate = detailOrdonnancePrestaRepository.findAll().size();

        // Update the detailOrdonnancePresta
        DetailOrdonnancePresta updatedDetailOrdonnancePresta = detailOrdonnancePrestaRepository.findById(detailOrdonnancePresta.getId()).get();
        // Disconnect from session so that the updates on updatedDetailOrdonnancePresta are not directly saved in db
        em.detach(updatedDetailOrdonnancePresta);
        updatedDetailOrdonnancePresta
            .prestationId(UPDATED_PRESTATION_ID)
            .montant(UPDATED_MONTANT)
            .quantitePrescrite(UPDATED_QUANTITE_PRESCRITE)
            .quantiteFournie(UPDATED_QUANTITE_FOURNIE);
        DetailOrdonnancePrestaDTO detailOrdonnancePrestaDTO = detailOrdonnancePrestaMapper.toDto(updatedDetailOrdonnancePresta);

        restDetailOrdonnancePrestaMockMvc.perform(put("/api/detail-ordonnance-prestas")
            .contentType(TestUtil.APPLICATION_JSON_UTF8)
            .content(TestUtil.convertObjectToJsonBytes(detailOrdonnancePrestaDTO)))
            .andExpect(status().isOk());

        // Validate the DetailOrdonnancePresta in the database
        List<DetailOrdonnancePresta> detailOrdonnancePrestaList = detailOrdonnancePrestaRepository.findAll();
        assertThat(detailOrdonnancePrestaList).hasSize(databaseSizeBeforeUpdate);
        DetailOrdonnancePresta testDetailOrdonnancePresta = detailOrdonnancePrestaList.get(detailOrdonnancePrestaList.size() - 1);
        assertThat(testDetailOrdonnancePresta.getPrestationId()).isEqualTo(UPDATED_PRESTATION_ID);
        assertThat(testDetailOrdonnancePresta.getMontant()).isEqualTo(UPDATED_MONTANT);
        assertThat(testDetailOrdonnancePresta.getQuantitePrescrite()).isEqualTo(UPDATED_QUANTITE_PRESCRITE);
        assertThat(testDetailOrdonnancePresta.getQuantiteFournie()).isEqualTo(UPDATED_QUANTITE_FOURNIE);
    }

    @Test
    @Transactional
    public void updateNonExistingDetailOrdonnancePresta() throws Exception {
        int databaseSizeBeforeUpdate = detailOrdonnancePrestaRepository.findAll().size();

        // Create the DetailOrdonnancePresta
        DetailOrdonnancePrestaDTO detailOrdonnancePrestaDTO = detailOrdonnancePrestaMapper.toDto(detailOrdonnancePresta);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restDetailOrdonnancePrestaMockMvc.perform(put("/api/detail-ordonnance-prestas")
            .contentType(TestUtil.APPLICATION_JSON_UTF8)
            .content(TestUtil.convertObjectToJsonBytes(detailOrdonnancePrestaDTO)))
            .andExpect(status().isBadRequest());

        // Validate the DetailOrdonnancePresta in the database
        List<DetailOrdonnancePresta> detailOrdonnancePrestaList = detailOrdonnancePrestaRepository.findAll();
        assertThat(detailOrdonnancePrestaList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    public void deleteDetailOrdonnancePresta() throws Exception {
        // Initialize the database
        detailOrdonnancePrestaRepository.saveAndFlush(detailOrdonnancePresta);

        int databaseSizeBeforeDelete = detailOrdonnancePrestaRepository.findAll().size();

        // Delete the detailOrdonnancePresta
        restDetailOrdonnancePrestaMockMvc.perform(delete("/api/detail-ordonnance-prestas/{id}", detailOrdonnancePresta.getId())
            .accept(TestUtil.APPLICATION_JSON_UTF8))
            .andExpect(status().isOk());

        // Validate the database is empty
        List<DetailOrdonnancePresta> detailOrdonnancePrestaList = detailOrdonnancePrestaRepository.findAll();
        assertThat(detailOrdonnancePrestaList).hasSize(databaseSizeBeforeDelete - 1);
    }

    @Test
    @Transactional
    public void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(DetailOrdonnancePresta.class);
        DetailOrdonnancePresta detailOrdonnancePresta1 = new DetailOrdonnancePresta();
        detailOrdonnancePresta1.setId(1L);
        DetailOrdonnancePresta detailOrdonnancePresta2 = new DetailOrdonnancePresta();
        detailOrdonnancePresta2.setId(detailOrdonnancePresta1.getId());
        assertThat(detailOrdonnancePresta1).isEqualTo(detailOrdonnancePresta2);
        detailOrdonnancePresta2.setId(2L);
        assertThat(detailOrdonnancePresta1).isNotEqualTo(detailOrdonnancePresta2);
        detailOrdonnancePresta1.setId(null);
        assertThat(detailOrdonnancePresta1).isNotEqualTo(detailOrdonnancePresta2);
    }

    @Test
    @Transactional
    public void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(DetailOrdonnancePrestaDTO.class);
        DetailOrdonnancePrestaDTO detailOrdonnancePrestaDTO1 = new DetailOrdonnancePrestaDTO();
        detailOrdonnancePrestaDTO1.setId(1L);
        DetailOrdonnancePrestaDTO detailOrdonnancePrestaDTO2 = new DetailOrdonnancePrestaDTO();
        assertThat(detailOrdonnancePrestaDTO1).isNotEqualTo(detailOrdonnancePrestaDTO2);
        detailOrdonnancePrestaDTO2.setId(detailOrdonnancePrestaDTO1.getId());
        assertThat(detailOrdonnancePrestaDTO1).isEqualTo(detailOrdonnancePrestaDTO2);
        detailOrdonnancePrestaDTO2.setId(2L);
        assertThat(detailOrdonnancePrestaDTO1).isNotEqualTo(detailOrdonnancePrestaDTO2);
        detailOrdonnancePrestaDTO1.setId(null);
        assertThat(detailOrdonnancePrestaDTO1).isNotEqualTo(detailOrdonnancePrestaDTO2);
    }

    @Test
    @Transactional
    public void testEntityFromId() {
        assertThat(detailOrdonnancePrestaMapper.fromId(42L).getId()).isEqualTo(42);
        assertThat(detailOrdonnancePrestaMapper.fromId(null)).isNull();
    }
}
