package sn.cmu.sitfac.web.rest;

import sn.cmu.sitfac.SitfacApp;

import sn.cmu.sitfac.domain.NatureFacture;
import sn.cmu.sitfac.repository.NatureFactureRepository;
import sn.cmu.sitfac.service.NatureFactureService;
import sn.cmu.sitfac.service.dto.NatureFactureDTO;
import sn.cmu.sitfac.service.mapper.NatureFactureMapper;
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
 * Test class for the NatureFactureResource REST controller.
 *
 * @see NatureFactureResource
 */
@RunWith(SpringRunner.class)
@SpringBootTest(classes = SitfacApp.class)
public class NatureFactureResourceIntTest {

    private static final String DEFAULT_CODE = "AAAAAAAAAA";
    private static final String UPDATED_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_LIBELLE = "AAAAAAAAAA";
    private static final String UPDATED_LIBELLE = "BBBBBBBBBB";

    @Autowired
    private NatureFactureRepository natureFactureRepository;

    @Autowired
    private NatureFactureMapper natureFactureMapper;

    @Autowired
    private NatureFactureService natureFactureService;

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

    private MockMvc restNatureFactureMockMvc;

    private NatureFacture natureFacture;

    @Before
    public void setup() {
        MockitoAnnotations.initMocks(this);
        final NatureFactureResource natureFactureResource = new NatureFactureResource(natureFactureService);
        this.restNatureFactureMockMvc = MockMvcBuilders.standaloneSetup(natureFactureResource)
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
    public static NatureFacture createEntity(EntityManager em) {
        NatureFacture natureFacture = new NatureFacture()
            .code(DEFAULT_CODE)
            .libelle(DEFAULT_LIBELLE);
        return natureFacture;
    }

    @Before
    public void initTest() {
        natureFacture = createEntity(em);
    }

    @Test
    @Transactional
    public void createNatureFacture() throws Exception {
        int databaseSizeBeforeCreate = natureFactureRepository.findAll().size();

        // Create the NatureFacture
        NatureFactureDTO natureFactureDTO = natureFactureMapper.toDto(natureFacture);
        restNatureFactureMockMvc.perform(post("/api/nature-factures")
            .contentType(TestUtil.APPLICATION_JSON_UTF8)
            .content(TestUtil.convertObjectToJsonBytes(natureFactureDTO)))
            .andExpect(status().isCreated());

        // Validate the NatureFacture in the database
        List<NatureFacture> natureFactureList = natureFactureRepository.findAll();
        assertThat(natureFactureList).hasSize(databaseSizeBeforeCreate + 1);
        NatureFacture testNatureFacture = natureFactureList.get(natureFactureList.size() - 1);
        assertThat(testNatureFacture.getCode()).isEqualTo(DEFAULT_CODE);
        assertThat(testNatureFacture.getLibelle()).isEqualTo(DEFAULT_LIBELLE);
    }

    @Test
    @Transactional
    public void createNatureFactureWithExistingId() throws Exception {
        int databaseSizeBeforeCreate = natureFactureRepository.findAll().size();

        // Create the NatureFacture with an existing ID
        natureFacture.setId(1L);
        NatureFactureDTO natureFactureDTO = natureFactureMapper.toDto(natureFacture);

        // An entity with an existing ID cannot be created, so this API call must fail
        restNatureFactureMockMvc.perform(post("/api/nature-factures")
            .contentType(TestUtil.APPLICATION_JSON_UTF8)
            .content(TestUtil.convertObjectToJsonBytes(natureFactureDTO)))
            .andExpect(status().isBadRequest());

        // Validate the NatureFacture in the database
        List<NatureFacture> natureFactureList = natureFactureRepository.findAll();
        assertThat(natureFactureList).hasSize(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    public void checkCodeIsRequired() throws Exception {
        int databaseSizeBeforeTest = natureFactureRepository.findAll().size();
        // set the field null
        natureFacture.setCode(null);

        // Create the NatureFacture, which fails.
        NatureFactureDTO natureFactureDTO = natureFactureMapper.toDto(natureFacture);

        restNatureFactureMockMvc.perform(post("/api/nature-factures")
            .contentType(TestUtil.APPLICATION_JSON_UTF8)
            .content(TestUtil.convertObjectToJsonBytes(natureFactureDTO)))
            .andExpect(status().isBadRequest());

        List<NatureFacture> natureFactureList = natureFactureRepository.findAll();
        assertThat(natureFactureList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    public void checkLibelleIsRequired() throws Exception {
        int databaseSizeBeforeTest = natureFactureRepository.findAll().size();
        // set the field null
        natureFacture.setLibelle(null);

        // Create the NatureFacture, which fails.
        NatureFactureDTO natureFactureDTO = natureFactureMapper.toDto(natureFacture);

        restNatureFactureMockMvc.perform(post("/api/nature-factures")
            .contentType(TestUtil.APPLICATION_JSON_UTF8)
            .content(TestUtil.convertObjectToJsonBytes(natureFactureDTO)))
            .andExpect(status().isBadRequest());

        List<NatureFacture> natureFactureList = natureFactureRepository.findAll();
        assertThat(natureFactureList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    public void getAllNatureFactures() throws Exception {
        // Initialize the database
        natureFactureRepository.saveAndFlush(natureFacture);

        // Get all the natureFactureList
        restNatureFactureMockMvc.perform(get("/api/nature-factures?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_UTF8_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(natureFacture.getId().intValue())))
            .andExpect(jsonPath("$.[*].code").value(hasItem(DEFAULT_CODE.toString())))
            .andExpect(jsonPath("$.[*].libelle").value(hasItem(DEFAULT_LIBELLE.toString())));
    }
    
    @Test
    @Transactional
    public void getNatureFacture() throws Exception {
        // Initialize the database
        natureFactureRepository.saveAndFlush(natureFacture);

        // Get the natureFacture
        restNatureFactureMockMvc.perform(get("/api/nature-factures/{id}", natureFacture.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_UTF8_VALUE))
            .andExpect(jsonPath("$.id").value(natureFacture.getId().intValue()))
            .andExpect(jsonPath("$.code").value(DEFAULT_CODE.toString()))
            .andExpect(jsonPath("$.libelle").value(DEFAULT_LIBELLE.toString()));
    }

    @Test
    @Transactional
    public void getNonExistingNatureFacture() throws Exception {
        // Get the natureFacture
        restNatureFactureMockMvc.perform(get("/api/nature-factures/{id}", Long.MAX_VALUE))
            .andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    public void updateNatureFacture() throws Exception {
        // Initialize the database
        natureFactureRepository.saveAndFlush(natureFacture);

        int databaseSizeBeforeUpdate = natureFactureRepository.findAll().size();

        // Update the natureFacture
        NatureFacture updatedNatureFacture = natureFactureRepository.findById(natureFacture.getId()).get();
        // Disconnect from session so that the updates on updatedNatureFacture are not directly saved in db
        em.detach(updatedNatureFacture);
        updatedNatureFacture
            .code(UPDATED_CODE)
            .libelle(UPDATED_LIBELLE);
        NatureFactureDTO natureFactureDTO = natureFactureMapper.toDto(updatedNatureFacture);

        restNatureFactureMockMvc.perform(put("/api/nature-factures")
            .contentType(TestUtil.APPLICATION_JSON_UTF8)
            .content(TestUtil.convertObjectToJsonBytes(natureFactureDTO)))
            .andExpect(status().isOk());

        // Validate the NatureFacture in the database
        List<NatureFacture> natureFactureList = natureFactureRepository.findAll();
        assertThat(natureFactureList).hasSize(databaseSizeBeforeUpdate);
        NatureFacture testNatureFacture = natureFactureList.get(natureFactureList.size() - 1);
        assertThat(testNatureFacture.getCode()).isEqualTo(UPDATED_CODE);
        assertThat(testNatureFacture.getLibelle()).isEqualTo(UPDATED_LIBELLE);
    }

    @Test
    @Transactional
    public void updateNonExistingNatureFacture() throws Exception {
        int databaseSizeBeforeUpdate = natureFactureRepository.findAll().size();

        // Create the NatureFacture
        NatureFactureDTO natureFactureDTO = natureFactureMapper.toDto(natureFacture);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restNatureFactureMockMvc.perform(put("/api/nature-factures")
            .contentType(TestUtil.APPLICATION_JSON_UTF8)
            .content(TestUtil.convertObjectToJsonBytes(natureFactureDTO)))
            .andExpect(status().isBadRequest());

        // Validate the NatureFacture in the database
        List<NatureFacture> natureFactureList = natureFactureRepository.findAll();
        assertThat(natureFactureList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    public void deleteNatureFacture() throws Exception {
        // Initialize the database
        natureFactureRepository.saveAndFlush(natureFacture);

        int databaseSizeBeforeDelete = natureFactureRepository.findAll().size();

        // Delete the natureFacture
        restNatureFactureMockMvc.perform(delete("/api/nature-factures/{id}", natureFacture.getId())
            .accept(TestUtil.APPLICATION_JSON_UTF8))
            .andExpect(status().isOk());

        // Validate the database is empty
        List<NatureFacture> natureFactureList = natureFactureRepository.findAll();
        assertThat(natureFactureList).hasSize(databaseSizeBeforeDelete - 1);
    }

    @Test
    @Transactional
    public void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(NatureFacture.class);
        NatureFacture natureFacture1 = new NatureFacture();
        natureFacture1.setId(1L);
        NatureFacture natureFacture2 = new NatureFacture();
        natureFacture2.setId(natureFacture1.getId());
        assertThat(natureFacture1).isEqualTo(natureFacture2);
        natureFacture2.setId(2L);
        assertThat(natureFacture1).isNotEqualTo(natureFacture2);
        natureFacture1.setId(null);
        assertThat(natureFacture1).isNotEqualTo(natureFacture2);
    }

    @Test
    @Transactional
    public void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(NatureFactureDTO.class);
        NatureFactureDTO natureFactureDTO1 = new NatureFactureDTO();
        natureFactureDTO1.setId(1L);
        NatureFactureDTO natureFactureDTO2 = new NatureFactureDTO();
        assertThat(natureFactureDTO1).isNotEqualTo(natureFactureDTO2);
        natureFactureDTO2.setId(natureFactureDTO1.getId());
        assertThat(natureFactureDTO1).isEqualTo(natureFactureDTO2);
        natureFactureDTO2.setId(2L);
        assertThat(natureFactureDTO1).isNotEqualTo(natureFactureDTO2);
        natureFactureDTO1.setId(null);
        assertThat(natureFactureDTO1).isNotEqualTo(natureFactureDTO2);
    }

    @Test
    @Transactional
    public void testEntityFromId() {
        assertThat(natureFactureMapper.fromId(42L).getId()).isEqualTo(42);
        assertThat(natureFactureMapper.fromId(null)).isNull();
    }
}
