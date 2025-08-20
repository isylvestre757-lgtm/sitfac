package sn.cmu.sitfac.web.rest;

import sn.cmu.sitfac.SitfacApp;

import sn.cmu.sitfac.domain.DetailOrdonnance;
import sn.cmu.sitfac.repository.DetailOrdonnanceRepository;
import sn.cmu.sitfac.service.DetailOrdonnanceService;
import sn.cmu.sitfac.service.dto.DetailOrdonnanceDTO;
import sn.cmu.sitfac.service.mapper.DetailOrdonnanceMapper;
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
 * Test class for the DetailOrdonnanceResource REST controller.
 *
 * @see DetailOrdonnanceResource
 */
@RunWith(SpringRunner.class)
@SpringBootTest(classes = SitfacApp.class)
public class DetailOrdonnanceResourceIntTest {

    @Autowired
    private DetailOrdonnanceRepository detailOrdonnanceRepository;

    @Autowired
    private DetailOrdonnanceMapper detailOrdonnanceMapper;

    @Autowired
    private DetailOrdonnanceService detailOrdonnanceService;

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

    private MockMvc restDetailOrdonnanceMockMvc;

    private DetailOrdonnance detailOrdonnance;

    @Before
    public void setup() {
        MockitoAnnotations.initMocks(this);
        final DetailOrdonnanceResource detailOrdonnanceResource = new DetailOrdonnanceResource(detailOrdonnanceService);
        this.restDetailOrdonnanceMockMvc = MockMvcBuilders.standaloneSetup(detailOrdonnanceResource)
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
    public static DetailOrdonnance createEntity(EntityManager em) {
        DetailOrdonnance detailOrdonnance = new DetailOrdonnance();
        return detailOrdonnance;
    }

    @Before
    public void initTest() {
        detailOrdonnance = createEntity(em);
    }

    @Test
    @Transactional
    public void createDetailOrdonnance() throws Exception {
        int databaseSizeBeforeCreate = detailOrdonnanceRepository.findAll().size();

        // Create the DetailOrdonnance
        DetailOrdonnanceDTO detailOrdonnanceDTO = detailOrdonnanceMapper.toDto(detailOrdonnance);
        restDetailOrdonnanceMockMvc.perform(post("/api/detail-ordonnances")
            .contentType(TestUtil.APPLICATION_JSON_UTF8)
            .content(TestUtil.convertObjectToJsonBytes(detailOrdonnanceDTO)))
            .andExpect(status().isCreated());

        // Validate the DetailOrdonnance in the database
        List<DetailOrdonnance> detailOrdonnanceList = detailOrdonnanceRepository.findAll();
        assertThat(detailOrdonnanceList).hasSize(databaseSizeBeforeCreate + 1);
        DetailOrdonnance testDetailOrdonnance = detailOrdonnanceList.get(detailOrdonnanceList.size() - 1);
    }

    @Test
    @Transactional
    public void createDetailOrdonnanceWithExistingId() throws Exception {
        int databaseSizeBeforeCreate = detailOrdonnanceRepository.findAll().size();

        // Create the DetailOrdonnance with an existing ID
        detailOrdonnance.setId(1L);
        DetailOrdonnanceDTO detailOrdonnanceDTO = detailOrdonnanceMapper.toDto(detailOrdonnance);

        // An entity with an existing ID cannot be created, so this API call must fail
        restDetailOrdonnanceMockMvc.perform(post("/api/detail-ordonnances")
            .contentType(TestUtil.APPLICATION_JSON_UTF8)
            .content(TestUtil.convertObjectToJsonBytes(detailOrdonnanceDTO)))
            .andExpect(status().isBadRequest());

        // Validate the DetailOrdonnance in the database
        List<DetailOrdonnance> detailOrdonnanceList = detailOrdonnanceRepository.findAll();
        assertThat(detailOrdonnanceList).hasSize(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    public void getAllDetailOrdonnances() throws Exception {
        // Initialize the database
        detailOrdonnanceRepository.saveAndFlush(detailOrdonnance);

        // Get all the detailOrdonnanceList
        restDetailOrdonnanceMockMvc.perform(get("/api/detail-ordonnances?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_UTF8_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(detailOrdonnance.getId().intValue())));
    }
    
    @Test
    @Transactional
    public void getDetailOrdonnance() throws Exception {
        // Initialize the database
        detailOrdonnanceRepository.saveAndFlush(detailOrdonnance);

        // Get the detailOrdonnance
        restDetailOrdonnanceMockMvc.perform(get("/api/detail-ordonnances/{id}", detailOrdonnance.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_UTF8_VALUE))
            .andExpect(jsonPath("$.id").value(detailOrdonnance.getId().intValue()));
    }

    @Test
    @Transactional
    public void getNonExistingDetailOrdonnance() throws Exception {
        // Get the detailOrdonnance
        restDetailOrdonnanceMockMvc.perform(get("/api/detail-ordonnances/{id}", Long.MAX_VALUE))
            .andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    public void updateDetailOrdonnance() throws Exception {
        // Initialize the database
        detailOrdonnanceRepository.saveAndFlush(detailOrdonnance);

        int databaseSizeBeforeUpdate = detailOrdonnanceRepository.findAll().size();

        // Update the detailOrdonnance
        DetailOrdonnance updatedDetailOrdonnance = detailOrdonnanceRepository.findById(detailOrdonnance.getId()).get();
        // Disconnect from session so that the updates on updatedDetailOrdonnance are not directly saved in db
        em.detach(updatedDetailOrdonnance);
        DetailOrdonnanceDTO detailOrdonnanceDTO = detailOrdonnanceMapper.toDto(updatedDetailOrdonnance);

        restDetailOrdonnanceMockMvc.perform(put("/api/detail-ordonnances")
            .contentType(TestUtil.APPLICATION_JSON_UTF8)
            .content(TestUtil.convertObjectToJsonBytes(detailOrdonnanceDTO)))
            .andExpect(status().isOk());

        // Validate the DetailOrdonnance in the database
        List<DetailOrdonnance> detailOrdonnanceList = detailOrdonnanceRepository.findAll();
        assertThat(detailOrdonnanceList).hasSize(databaseSizeBeforeUpdate);
        DetailOrdonnance testDetailOrdonnance = detailOrdonnanceList.get(detailOrdonnanceList.size() - 1);
    }

    @Test
    @Transactional
    public void updateNonExistingDetailOrdonnance() throws Exception {
        int databaseSizeBeforeUpdate = detailOrdonnanceRepository.findAll().size();

        // Create the DetailOrdonnance
        DetailOrdonnanceDTO detailOrdonnanceDTO = detailOrdonnanceMapper.toDto(detailOrdonnance);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restDetailOrdonnanceMockMvc.perform(put("/api/detail-ordonnances")
            .contentType(TestUtil.APPLICATION_JSON_UTF8)
            .content(TestUtil.convertObjectToJsonBytes(detailOrdonnanceDTO)))
            .andExpect(status().isBadRequest());

        // Validate the DetailOrdonnance in the database
        List<DetailOrdonnance> detailOrdonnanceList = detailOrdonnanceRepository.findAll();
        assertThat(detailOrdonnanceList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    public void deleteDetailOrdonnance() throws Exception {
        // Initialize the database
        detailOrdonnanceRepository.saveAndFlush(detailOrdonnance);

        int databaseSizeBeforeDelete = detailOrdonnanceRepository.findAll().size();

        // Delete the detailOrdonnance
        restDetailOrdonnanceMockMvc.perform(delete("/api/detail-ordonnances/{id}", detailOrdonnance.getId())
            .accept(TestUtil.APPLICATION_JSON_UTF8))
            .andExpect(status().isOk());

        // Validate the database is empty
        List<DetailOrdonnance> detailOrdonnanceList = detailOrdonnanceRepository.findAll();
        assertThat(detailOrdonnanceList).hasSize(databaseSizeBeforeDelete - 1);
    }

    @Test
    @Transactional
    public void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(DetailOrdonnance.class);
        DetailOrdonnance detailOrdonnance1 = new DetailOrdonnance();
        detailOrdonnance1.setId(1L);
        DetailOrdonnance detailOrdonnance2 = new DetailOrdonnance();
        detailOrdonnance2.setId(detailOrdonnance1.getId());
        assertThat(detailOrdonnance1).isEqualTo(detailOrdonnance2);
        detailOrdonnance2.setId(2L);
        assertThat(detailOrdonnance1).isNotEqualTo(detailOrdonnance2);
        detailOrdonnance1.setId(null);
        assertThat(detailOrdonnance1).isNotEqualTo(detailOrdonnance2);
    }

    @Test
    @Transactional
    public void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(DetailOrdonnanceDTO.class);
        DetailOrdonnanceDTO detailOrdonnanceDTO1 = new DetailOrdonnanceDTO();
        detailOrdonnanceDTO1.setId(1L);
        DetailOrdonnanceDTO detailOrdonnanceDTO2 = new DetailOrdonnanceDTO();
        assertThat(detailOrdonnanceDTO1).isNotEqualTo(detailOrdonnanceDTO2);
        detailOrdonnanceDTO2.setId(detailOrdonnanceDTO1.getId());
        assertThat(detailOrdonnanceDTO1).isEqualTo(detailOrdonnanceDTO2);
        detailOrdonnanceDTO2.setId(2L);
        assertThat(detailOrdonnanceDTO1).isNotEqualTo(detailOrdonnanceDTO2);
        detailOrdonnanceDTO1.setId(null);
        assertThat(detailOrdonnanceDTO1).isNotEqualTo(detailOrdonnanceDTO2);
    }

    @Test
    @Transactional
    public void testEntityFromId() {
        assertThat(detailOrdonnanceMapper.fromId(42L).getId()).isEqualTo(42);
        assertThat(detailOrdonnanceMapper.fromId(null)).isNull();
    }
}
