package sn.cmu.sitfac.web.rest;

import sn.cmu.sitfac.SitfacApp;

import sn.cmu.sitfac.domain.Pathologie;
import sn.cmu.sitfac.repository.PathologieRepository;
import sn.cmu.sitfac.service.PathologieService;
import sn.cmu.sitfac.service.dto.PathologieDTO;
import sn.cmu.sitfac.service.mapper.PathologieMapper;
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
 * Test class for the PathologieResource REST controller.
 *
 * @see PathologieResource
 */
@RunWith(SpringRunner.class)
@SpringBootTest(classes = SitfacApp.class)
public class PathologieResourceIntTest {

    private static final String DEFAULT_CODE = "AAAAAAAAAA";
    private static final String UPDATED_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_LIBELLE = "AAAAAAAAAA";
    private static final String UPDATED_LIBELLE = "BBBBBBBBBB";

    @Autowired
    private PathologieRepository pathologieRepository;

    @Autowired
    private PathologieMapper pathologieMapper;

    @Autowired
    private PathologieService pathologieService;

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

    private MockMvc restPathologieMockMvc;

    private Pathologie pathologie;

    @Before
    public void setup() {
        MockitoAnnotations.initMocks(this);
        final PathologieResource pathologieResource = new PathologieResource(pathologieService);
        this.restPathologieMockMvc = MockMvcBuilders.standaloneSetup(pathologieResource)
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
    public static Pathologie createEntity(EntityManager em) {
        Pathologie pathologie = new Pathologie()
            .code(DEFAULT_CODE)
            .libelle(DEFAULT_LIBELLE);
        return pathologie;
    }

    @Before
    public void initTest() {
        pathologie = createEntity(em);
    }

    @Test
    @Transactional
    public void createPathologie() throws Exception {
        int databaseSizeBeforeCreate = pathologieRepository.findAll().size();

        // Create the Pathologie
        PathologieDTO pathologieDTO = pathologieMapper.toDto(pathologie);
        restPathologieMockMvc.perform(post("/api/pathologies")
            .contentType(TestUtil.APPLICATION_JSON_UTF8)
            .content(TestUtil.convertObjectToJsonBytes(pathologieDTO)))
            .andExpect(status().isCreated());

        // Validate the Pathologie in the database
        List<Pathologie> pathologieList = pathologieRepository.findAll();
        assertThat(pathologieList).hasSize(databaseSizeBeforeCreate + 1);
        Pathologie testPathologie = pathologieList.get(pathologieList.size() - 1);
        assertThat(testPathologie.getCode()).isEqualTo(DEFAULT_CODE);
        assertThat(testPathologie.getLibelle()).isEqualTo(DEFAULT_LIBELLE);
    }

    @Test
    @Transactional
    public void createPathologieWithExistingId() throws Exception {
        int databaseSizeBeforeCreate = pathologieRepository.findAll().size();

        // Create the Pathologie with an existing ID
        pathologie.setId(1L);
        PathologieDTO pathologieDTO = pathologieMapper.toDto(pathologie);

        // An entity with an existing ID cannot be created, so this API call must fail
        restPathologieMockMvc.perform(post("/api/pathologies")
            .contentType(TestUtil.APPLICATION_JSON_UTF8)
            .content(TestUtil.convertObjectToJsonBytes(pathologieDTO)))
            .andExpect(status().isBadRequest());

        // Validate the Pathologie in the database
        List<Pathologie> pathologieList = pathologieRepository.findAll();
        assertThat(pathologieList).hasSize(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    public void checkCodeIsRequired() throws Exception {
        int databaseSizeBeforeTest = pathologieRepository.findAll().size();
        // set the field null
        pathologie.setCode(null);

        // Create the Pathologie, which fails.
        PathologieDTO pathologieDTO = pathologieMapper.toDto(pathologie);

        restPathologieMockMvc.perform(post("/api/pathologies")
            .contentType(TestUtil.APPLICATION_JSON_UTF8)
            .content(TestUtil.convertObjectToJsonBytes(pathologieDTO)))
            .andExpect(status().isBadRequest());

        List<Pathologie> pathologieList = pathologieRepository.findAll();
        assertThat(pathologieList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    public void checkLibelleIsRequired() throws Exception {
        int databaseSizeBeforeTest = pathologieRepository.findAll().size();
        // set the field null
        pathologie.setLibelle(null);

        // Create the Pathologie, which fails.
        PathologieDTO pathologieDTO = pathologieMapper.toDto(pathologie);

        restPathologieMockMvc.perform(post("/api/pathologies")
            .contentType(TestUtil.APPLICATION_JSON_UTF8)
            .content(TestUtil.convertObjectToJsonBytes(pathologieDTO)))
            .andExpect(status().isBadRequest());

        List<Pathologie> pathologieList = pathologieRepository.findAll();
        assertThat(pathologieList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    public void getAllPathologies() throws Exception {
        // Initialize the database
        pathologieRepository.saveAndFlush(pathologie);

        // Get all the pathologieList
        restPathologieMockMvc.perform(get("/api/pathologies?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_UTF8_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(pathologie.getId().intValue())))
            .andExpect(jsonPath("$.[*].code").value(hasItem(DEFAULT_CODE.toString())))
            .andExpect(jsonPath("$.[*].libelle").value(hasItem(DEFAULT_LIBELLE.toString())));
    }
    
    @Test
    @Transactional
    public void getPathologie() throws Exception {
        // Initialize the database
        pathologieRepository.saveAndFlush(pathologie);

        // Get the pathologie
        restPathologieMockMvc.perform(get("/api/pathologies/{id}", pathologie.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_UTF8_VALUE))
            .andExpect(jsonPath("$.id").value(pathologie.getId().intValue()))
            .andExpect(jsonPath("$.code").value(DEFAULT_CODE.toString()))
            .andExpect(jsonPath("$.libelle").value(DEFAULT_LIBELLE.toString()));
    }

    @Test
    @Transactional
    public void getNonExistingPathologie() throws Exception {
        // Get the pathologie
        restPathologieMockMvc.perform(get("/api/pathologies/{id}", Long.MAX_VALUE))
            .andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    public void updatePathologie() throws Exception {
        // Initialize the database
        pathologieRepository.saveAndFlush(pathologie);

        int databaseSizeBeforeUpdate = pathologieRepository.findAll().size();

        // Update the pathologie
        Pathologie updatedPathologie = pathologieRepository.findById(pathologie.getId()).get();
        // Disconnect from session so that the updates on updatedPathologie are not directly saved in db
        em.detach(updatedPathologie);
        updatedPathologie
            .code(UPDATED_CODE)
            .libelle(UPDATED_LIBELLE);
        PathologieDTO pathologieDTO = pathologieMapper.toDto(updatedPathologie);

        restPathologieMockMvc.perform(put("/api/pathologies")
            .contentType(TestUtil.APPLICATION_JSON_UTF8)
            .content(TestUtil.convertObjectToJsonBytes(pathologieDTO)))
            .andExpect(status().isOk());

        // Validate the Pathologie in the database
        List<Pathologie> pathologieList = pathologieRepository.findAll();
        assertThat(pathologieList).hasSize(databaseSizeBeforeUpdate);
        Pathologie testPathologie = pathologieList.get(pathologieList.size() - 1);
        assertThat(testPathologie.getCode()).isEqualTo(UPDATED_CODE);
        assertThat(testPathologie.getLibelle()).isEqualTo(UPDATED_LIBELLE);
    }

    @Test
    @Transactional
    public void updateNonExistingPathologie() throws Exception {
        int databaseSizeBeforeUpdate = pathologieRepository.findAll().size();

        // Create the Pathologie
        PathologieDTO pathologieDTO = pathologieMapper.toDto(pathologie);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restPathologieMockMvc.perform(put("/api/pathologies")
            .contentType(TestUtil.APPLICATION_JSON_UTF8)
            .content(TestUtil.convertObjectToJsonBytes(pathologieDTO)))
            .andExpect(status().isBadRequest());

        // Validate the Pathologie in the database
        List<Pathologie> pathologieList = pathologieRepository.findAll();
        assertThat(pathologieList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    public void deletePathologie() throws Exception {
        // Initialize the database
        pathologieRepository.saveAndFlush(pathologie);

        int databaseSizeBeforeDelete = pathologieRepository.findAll().size();

        // Delete the pathologie
        restPathologieMockMvc.perform(delete("/api/pathologies/{id}", pathologie.getId())
            .accept(TestUtil.APPLICATION_JSON_UTF8))
            .andExpect(status().isOk());

        // Validate the database is empty
        List<Pathologie> pathologieList = pathologieRepository.findAll();
        assertThat(pathologieList).hasSize(databaseSizeBeforeDelete - 1);
    }

    @Test
    @Transactional
    public void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Pathologie.class);
        Pathologie pathologie1 = new Pathologie();
        pathologie1.setId(1L);
        Pathologie pathologie2 = new Pathologie();
        pathologie2.setId(pathologie1.getId());
        assertThat(pathologie1).isEqualTo(pathologie2);
        pathologie2.setId(2L);
        assertThat(pathologie1).isNotEqualTo(pathologie2);
        pathologie1.setId(null);
        assertThat(pathologie1).isNotEqualTo(pathologie2);
    }

    @Test
    @Transactional
    public void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(PathologieDTO.class);
        PathologieDTO pathologieDTO1 = new PathologieDTO();
        pathologieDTO1.setId(1L);
        PathologieDTO pathologieDTO2 = new PathologieDTO();
        assertThat(pathologieDTO1).isNotEqualTo(pathologieDTO2);
        pathologieDTO2.setId(pathologieDTO1.getId());
        assertThat(pathologieDTO1).isEqualTo(pathologieDTO2);
        pathologieDTO2.setId(2L);
        assertThat(pathologieDTO1).isNotEqualTo(pathologieDTO2);
        pathologieDTO1.setId(null);
        assertThat(pathologieDTO1).isNotEqualTo(pathologieDTO2);
    }

    @Test
    @Transactional
    public void testEntityFromId() {
        assertThat(pathologieMapper.fromId(42L).getId()).isEqualTo(42);
        assertThat(pathologieMapper.fromId(null)).isNull();
    }
}
