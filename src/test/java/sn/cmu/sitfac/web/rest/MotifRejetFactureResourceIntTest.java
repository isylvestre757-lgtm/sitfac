package sn.cmu.sitfac.web.rest;

import sn.cmu.sitfac.SitfacApp;

import sn.cmu.sitfac.domain.MotifRejetFacture;
import sn.cmu.sitfac.repository.MotifRejetFactureRepository;
import sn.cmu.sitfac.service.MotifRejetFactureService;
import sn.cmu.sitfac.service.dto.MotifRejetFactureDTO;
import sn.cmu.sitfac.service.mapper.MotifRejetFactureMapper;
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
 * Test class for the MotifRejetFactureResource REST controller.
 *
 * @see MotifRejetFactureResource
 */
@RunWith(SpringRunner.class)
@SpringBootTest(classes = SitfacApp.class)
public class MotifRejetFactureResourceIntTest {

    private static final String DEFAULT_CODE = "AAAAAAAAAA";
    private static final String UPDATED_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_LIBELLE = "AAAAAAAAAA";
    private static final String UPDATED_LIBELLE = "BBBBBBBBBB";

    @Autowired
    private MotifRejetFactureRepository motifRejetFactureRepository;

    @Autowired
    private MotifRejetFactureMapper motifRejetFactureMapper;

    @Autowired
    private MotifRejetFactureService motifRejetFactureService;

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

    private MockMvc restMotifRejetFactureMockMvc;

    private MotifRejetFacture motifRejetFacture;

    @Before
    public void setup() {
        MockitoAnnotations.initMocks(this);
        final MotifRejetFactureResource motifRejetFactureResource = new MotifRejetFactureResource(motifRejetFactureService);
        this.restMotifRejetFactureMockMvc = MockMvcBuilders.standaloneSetup(motifRejetFactureResource)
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
    public static MotifRejetFacture createEntity(EntityManager em) {
        MotifRejetFacture motifRejetFacture = new MotifRejetFacture()
            .code(DEFAULT_CODE)
            .libelle(DEFAULT_LIBELLE);
        return motifRejetFacture;
    }

    @Before
    public void initTest() {
        motifRejetFacture = createEntity(em);
    }

    @Test
    @Transactional
    public void createMotifRejetFacture() throws Exception {
        int databaseSizeBeforeCreate = motifRejetFactureRepository.findAll().size();

        // Create the MotifRejetFacture
        MotifRejetFactureDTO motifRejetFactureDTO = motifRejetFactureMapper.toDto(motifRejetFacture);
        restMotifRejetFactureMockMvc.perform(post("/api/motif-rejet-factures")
            .contentType(TestUtil.APPLICATION_JSON_UTF8)
            .content(TestUtil.convertObjectToJsonBytes(motifRejetFactureDTO)))
            .andExpect(status().isCreated());

        // Validate the MotifRejetFacture in the database
        List<MotifRejetFacture> motifRejetFactureList = motifRejetFactureRepository.findAll();
        assertThat(motifRejetFactureList).hasSize(databaseSizeBeforeCreate + 1);
        MotifRejetFacture testMotifRejetFacture = motifRejetFactureList.get(motifRejetFactureList.size() - 1);
        assertThat(testMotifRejetFacture.getCode()).isEqualTo(DEFAULT_CODE);
        assertThat(testMotifRejetFacture.getLibelle()).isEqualTo(DEFAULT_LIBELLE);
    }

    @Test
    @Transactional
    public void createMotifRejetFactureWithExistingId() throws Exception {
        int databaseSizeBeforeCreate = motifRejetFactureRepository.findAll().size();

        // Create the MotifRejetFacture with an existing ID
        motifRejetFacture.setId(1L);
        MotifRejetFactureDTO motifRejetFactureDTO = motifRejetFactureMapper.toDto(motifRejetFacture);

        // An entity with an existing ID cannot be created, so this API call must fail
        restMotifRejetFactureMockMvc.perform(post("/api/motif-rejet-factures")
            .contentType(TestUtil.APPLICATION_JSON_UTF8)
            .content(TestUtil.convertObjectToJsonBytes(motifRejetFactureDTO)))
            .andExpect(status().isBadRequest());

        // Validate the MotifRejetFacture in the database
        List<MotifRejetFacture> motifRejetFactureList = motifRejetFactureRepository.findAll();
        assertThat(motifRejetFactureList).hasSize(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    public void getAllMotifRejetFactures() throws Exception {
        // Initialize the database
        motifRejetFactureRepository.saveAndFlush(motifRejetFacture);

        // Get all the motifRejetFactureList
        restMotifRejetFactureMockMvc.perform(get("/api/motif-rejet-factures?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_UTF8_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(motifRejetFacture.getId().intValue())))
            .andExpect(jsonPath("$.[*].code").value(hasItem(DEFAULT_CODE.toString())))
            .andExpect(jsonPath("$.[*].libelle").value(hasItem(DEFAULT_LIBELLE.toString())));
    }
    
    @Test
    @Transactional
    public void getMotifRejetFacture() throws Exception {
        // Initialize the database
        motifRejetFactureRepository.saveAndFlush(motifRejetFacture);

        // Get the motifRejetFacture
        restMotifRejetFactureMockMvc.perform(get("/api/motif-rejet-factures/{id}", motifRejetFacture.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_UTF8_VALUE))
            .andExpect(jsonPath("$.id").value(motifRejetFacture.getId().intValue()))
            .andExpect(jsonPath("$.code").value(DEFAULT_CODE.toString()))
            .andExpect(jsonPath("$.libelle").value(DEFAULT_LIBELLE.toString()));
    }

    @Test
    @Transactional
    public void getNonExistingMotifRejetFacture() throws Exception {
        // Get the motifRejetFacture
        restMotifRejetFactureMockMvc.perform(get("/api/motif-rejet-factures/{id}", Long.MAX_VALUE))
            .andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    public void updateMotifRejetFacture() throws Exception {
        // Initialize the database
        motifRejetFactureRepository.saveAndFlush(motifRejetFacture);

        int databaseSizeBeforeUpdate = motifRejetFactureRepository.findAll().size();

        // Update the motifRejetFacture
        MotifRejetFacture updatedMotifRejetFacture = motifRejetFactureRepository.findById(motifRejetFacture.getId()).get();
        // Disconnect from session so that the updates on updatedMotifRejetFacture are not directly saved in db
        em.detach(updatedMotifRejetFacture);
        updatedMotifRejetFacture
            .code(UPDATED_CODE)
            .libelle(UPDATED_LIBELLE);
        MotifRejetFactureDTO motifRejetFactureDTO = motifRejetFactureMapper.toDto(updatedMotifRejetFacture);

        restMotifRejetFactureMockMvc.perform(put("/api/motif-rejet-factures")
            .contentType(TestUtil.APPLICATION_JSON_UTF8)
            .content(TestUtil.convertObjectToJsonBytes(motifRejetFactureDTO)))
            .andExpect(status().isOk());

        // Validate the MotifRejetFacture in the database
        List<MotifRejetFacture> motifRejetFactureList = motifRejetFactureRepository.findAll();
        assertThat(motifRejetFactureList).hasSize(databaseSizeBeforeUpdate);
        MotifRejetFacture testMotifRejetFacture = motifRejetFactureList.get(motifRejetFactureList.size() - 1);
        assertThat(testMotifRejetFacture.getCode()).isEqualTo(UPDATED_CODE);
        assertThat(testMotifRejetFacture.getLibelle()).isEqualTo(UPDATED_LIBELLE);
    }

    @Test
    @Transactional
    public void updateNonExistingMotifRejetFacture() throws Exception {
        int databaseSizeBeforeUpdate = motifRejetFactureRepository.findAll().size();

        // Create the MotifRejetFacture
        MotifRejetFactureDTO motifRejetFactureDTO = motifRejetFactureMapper.toDto(motifRejetFacture);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMotifRejetFactureMockMvc.perform(put("/api/motif-rejet-factures")
            .contentType(TestUtil.APPLICATION_JSON_UTF8)
            .content(TestUtil.convertObjectToJsonBytes(motifRejetFactureDTO)))
            .andExpect(status().isBadRequest());

        // Validate the MotifRejetFacture in the database
        List<MotifRejetFacture> motifRejetFactureList = motifRejetFactureRepository.findAll();
        assertThat(motifRejetFactureList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    public void deleteMotifRejetFacture() throws Exception {
        // Initialize the database
        motifRejetFactureRepository.saveAndFlush(motifRejetFacture);

        int databaseSizeBeforeDelete = motifRejetFactureRepository.findAll().size();

        // Delete the motifRejetFacture
        restMotifRejetFactureMockMvc.perform(delete("/api/motif-rejet-factures/{id}", motifRejetFacture.getId())
            .accept(TestUtil.APPLICATION_JSON_UTF8))
            .andExpect(status().isOk());

        // Validate the database is empty
        List<MotifRejetFacture> motifRejetFactureList = motifRejetFactureRepository.findAll();
        assertThat(motifRejetFactureList).hasSize(databaseSizeBeforeDelete - 1);
    }

    @Test
    @Transactional
    public void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(MotifRejetFacture.class);
        MotifRejetFacture motifRejetFacture1 = new MotifRejetFacture();
        motifRejetFacture1.setId(1L);
        MotifRejetFacture motifRejetFacture2 = new MotifRejetFacture();
        motifRejetFacture2.setId(motifRejetFacture1.getId());
        assertThat(motifRejetFacture1).isEqualTo(motifRejetFacture2);
        motifRejetFacture2.setId(2L);
        assertThat(motifRejetFacture1).isNotEqualTo(motifRejetFacture2);
        motifRejetFacture1.setId(null);
        assertThat(motifRejetFacture1).isNotEqualTo(motifRejetFacture2);
    }

    @Test
    @Transactional
    public void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(MotifRejetFactureDTO.class);
        MotifRejetFactureDTO motifRejetFactureDTO1 = new MotifRejetFactureDTO();
        motifRejetFactureDTO1.setId(1L);
        MotifRejetFactureDTO motifRejetFactureDTO2 = new MotifRejetFactureDTO();
        assertThat(motifRejetFactureDTO1).isNotEqualTo(motifRejetFactureDTO2);
        motifRejetFactureDTO2.setId(motifRejetFactureDTO1.getId());
        assertThat(motifRejetFactureDTO1).isEqualTo(motifRejetFactureDTO2);
        motifRejetFactureDTO2.setId(2L);
        assertThat(motifRejetFactureDTO1).isNotEqualTo(motifRejetFactureDTO2);
        motifRejetFactureDTO1.setId(null);
        assertThat(motifRejetFactureDTO1).isNotEqualTo(motifRejetFactureDTO2);
    }

    @Test
    @Transactional
    public void testEntityFromId() {
        assertThat(motifRejetFactureMapper.fromId(42L).getId()).isEqualTo(42);
        assertThat(motifRejetFactureMapper.fromId(null)).isNull();
    }
}
