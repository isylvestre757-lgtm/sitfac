package sn.cmu.sitfac.web.rest;

import sn.cmu.sitfac.SitfacApp;

import sn.cmu.sitfac.domain.FactureindividuellePathologie;
import sn.cmu.sitfac.repository.FactureindividuellePathologieRepository;
import sn.cmu.sitfac.service.FactureindividuellePathologieService;
import sn.cmu.sitfac.service.dto.FactureindividuellePathologieDTO;
import sn.cmu.sitfac.service.mapper.FactureindividuellePathologieMapper;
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
 * Test class for the FactureindividuellePathologieResource REST controller.
 *
 * @see FactureindividuellePathologieResource
 */
@RunWith(SpringRunner.class)
@SpringBootTest(classes = SitfacApp.class)
public class FactureindividuellePathologieResourceIntTest {

    @Autowired
    private FactureindividuellePathologieRepository factureindividuellePathologieRepository;

    @Autowired
    private FactureindividuellePathologieMapper factureindividuellePathologieMapper;

    @Autowired
    private FactureindividuellePathologieService factureindividuellePathologieService;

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

    private MockMvc restFactureindividuellePathologieMockMvc;

    private FactureindividuellePathologie factureindividuellePathologie;

    @Before
    public void setup() {
        MockitoAnnotations.initMocks(this);
        final FactureindividuellePathologieResource factureindividuellePathologieResource = new FactureindividuellePathologieResource(factureindividuellePathologieService);
        this.restFactureindividuellePathologieMockMvc = MockMvcBuilders.standaloneSetup(factureindividuellePathologieResource)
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
    public static FactureindividuellePathologie createEntity(EntityManager em) {
        FactureindividuellePathologie factureindividuellePathologie = new FactureindividuellePathologie();
        return factureindividuellePathologie;
    }

    @Before
    public void initTest() {
        factureindividuellePathologie = createEntity(em);
    }

    @Test
    @Transactional
    public void createFactureindividuellePathologie() throws Exception {
        int databaseSizeBeforeCreate = factureindividuellePathologieRepository.findAll().size();

        // Create the FactureindividuellePathologie
        FactureindividuellePathologieDTO factureindividuellePathologieDTO = factureindividuellePathologieMapper.toDto(factureindividuellePathologie);
        restFactureindividuellePathologieMockMvc.perform(post("/api/factureindividuelle-pathologies")
            .contentType(TestUtil.APPLICATION_JSON_UTF8)
            .content(TestUtil.convertObjectToJsonBytes(factureindividuellePathologieDTO)))
            .andExpect(status().isCreated());

        // Validate the FactureindividuellePathologie in the database
        List<FactureindividuellePathologie> factureindividuellePathologieList = factureindividuellePathologieRepository.findAll();
        assertThat(factureindividuellePathologieList).hasSize(databaseSizeBeforeCreate + 1);
        FactureindividuellePathologie testFactureindividuellePathologie = factureindividuellePathologieList.get(factureindividuellePathologieList.size() - 1);
    }

    @Test
    @Transactional
    public void createFactureindividuellePathologieWithExistingId() throws Exception {
        int databaseSizeBeforeCreate = factureindividuellePathologieRepository.findAll().size();

        // Create the FactureindividuellePathologie with an existing ID
        factureindividuellePathologie.setId(1L);
        FactureindividuellePathologieDTO factureindividuellePathologieDTO = factureindividuellePathologieMapper.toDto(factureindividuellePathologie);

        // An entity with an existing ID cannot be created, so this API call must fail
        restFactureindividuellePathologieMockMvc.perform(post("/api/factureindividuelle-pathologies")
            .contentType(TestUtil.APPLICATION_JSON_UTF8)
            .content(TestUtil.convertObjectToJsonBytes(factureindividuellePathologieDTO)))
            .andExpect(status().isBadRequest());

        // Validate the FactureindividuellePathologie in the database
        List<FactureindividuellePathologie> factureindividuellePathologieList = factureindividuellePathologieRepository.findAll();
        assertThat(factureindividuellePathologieList).hasSize(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    public void getAllFactureindividuellePathologies() throws Exception {
        // Initialize the database
        factureindividuellePathologieRepository.saveAndFlush(factureindividuellePathologie);

        // Get all the factureindividuellePathologieList
        restFactureindividuellePathologieMockMvc.perform(get("/api/factureindividuelle-pathologies?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_UTF8_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(factureindividuellePathologie.getId().intValue())));
    }
    
    @Test
    @Transactional
    public void getFactureindividuellePathologie() throws Exception {
        // Initialize the database
        factureindividuellePathologieRepository.saveAndFlush(factureindividuellePathologie);

        // Get the factureindividuellePathologie
        restFactureindividuellePathologieMockMvc.perform(get("/api/factureindividuelle-pathologies/{id}", factureindividuellePathologie.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_UTF8_VALUE))
            .andExpect(jsonPath("$.id").value(factureindividuellePathologie.getId().intValue()));
    }

    @Test
    @Transactional
    public void getNonExistingFactureindividuellePathologie() throws Exception {
        // Get the factureindividuellePathologie
        restFactureindividuellePathologieMockMvc.perform(get("/api/factureindividuelle-pathologies/{id}", Long.MAX_VALUE))
            .andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    public void updateFactureindividuellePathologie() throws Exception {
        // Initialize the database
        factureindividuellePathologieRepository.saveAndFlush(factureindividuellePathologie);

        int databaseSizeBeforeUpdate = factureindividuellePathologieRepository.findAll().size();

        // Update the factureindividuellePathologie
        FactureindividuellePathologie updatedFactureindividuellePathologie = factureindividuellePathologieRepository.findById(factureindividuellePathologie.getId()).get();
        // Disconnect from session so that the updates on updatedFactureindividuellePathologie are not directly saved in db
        em.detach(updatedFactureindividuellePathologie);
        FactureindividuellePathologieDTO factureindividuellePathologieDTO = factureindividuellePathologieMapper.toDto(updatedFactureindividuellePathologie);

        restFactureindividuellePathologieMockMvc.perform(put("/api/factureindividuelle-pathologies")
            .contentType(TestUtil.APPLICATION_JSON_UTF8)
            .content(TestUtil.convertObjectToJsonBytes(factureindividuellePathologieDTO)))
            .andExpect(status().isOk());

        // Validate the FactureindividuellePathologie in the database
        List<FactureindividuellePathologie> factureindividuellePathologieList = factureindividuellePathologieRepository.findAll();
        assertThat(factureindividuellePathologieList).hasSize(databaseSizeBeforeUpdate);
        FactureindividuellePathologie testFactureindividuellePathologie = factureindividuellePathologieList.get(factureindividuellePathologieList.size() - 1);
    }

    @Test
    @Transactional
    public void updateNonExistingFactureindividuellePathologie() throws Exception {
        int databaseSizeBeforeUpdate = factureindividuellePathologieRepository.findAll().size();

        // Create the FactureindividuellePathologie
        FactureindividuellePathologieDTO factureindividuellePathologieDTO = factureindividuellePathologieMapper.toDto(factureindividuellePathologie);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restFactureindividuellePathologieMockMvc.perform(put("/api/factureindividuelle-pathologies")
            .contentType(TestUtil.APPLICATION_JSON_UTF8)
            .content(TestUtil.convertObjectToJsonBytes(factureindividuellePathologieDTO)))
            .andExpect(status().isBadRequest());

        // Validate the FactureindividuellePathologie in the database
        List<FactureindividuellePathologie> factureindividuellePathologieList = factureindividuellePathologieRepository.findAll();
        assertThat(factureindividuellePathologieList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    public void deleteFactureindividuellePathologie() throws Exception {
        // Initialize the database
        factureindividuellePathologieRepository.saveAndFlush(factureindividuellePathologie);

        int databaseSizeBeforeDelete = factureindividuellePathologieRepository.findAll().size();

        // Delete the factureindividuellePathologie
        restFactureindividuellePathologieMockMvc.perform(delete("/api/factureindividuelle-pathologies/{id}", factureindividuellePathologie.getId())
            .accept(TestUtil.APPLICATION_JSON_UTF8))
            .andExpect(status().isOk());

        // Validate the database is empty
        List<FactureindividuellePathologie> factureindividuellePathologieList = factureindividuellePathologieRepository.findAll();
        assertThat(factureindividuellePathologieList).hasSize(databaseSizeBeforeDelete - 1);
    }

    @Test
    @Transactional
    public void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(FactureindividuellePathologie.class);
        FactureindividuellePathologie factureindividuellePathologie1 = new FactureindividuellePathologie();
        factureindividuellePathologie1.setId(1L);
        FactureindividuellePathologie factureindividuellePathologie2 = new FactureindividuellePathologie();
        factureindividuellePathologie2.setId(factureindividuellePathologie1.getId());
        assertThat(factureindividuellePathologie1).isEqualTo(factureindividuellePathologie2);
        factureindividuellePathologie2.setId(2L);
        assertThat(factureindividuellePathologie1).isNotEqualTo(factureindividuellePathologie2);
        factureindividuellePathologie1.setId(null);
        assertThat(factureindividuellePathologie1).isNotEqualTo(factureindividuellePathologie2);
    }

    @Test
    @Transactional
    public void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(FactureindividuellePathologieDTO.class);
        FactureindividuellePathologieDTO factureindividuellePathologieDTO1 = new FactureindividuellePathologieDTO();
        factureindividuellePathologieDTO1.setId(1L);
        FactureindividuellePathologieDTO factureindividuellePathologieDTO2 = new FactureindividuellePathologieDTO();
        assertThat(factureindividuellePathologieDTO1).isNotEqualTo(factureindividuellePathologieDTO2);
        factureindividuellePathologieDTO2.setId(factureindividuellePathologieDTO1.getId());
        assertThat(factureindividuellePathologieDTO1).isEqualTo(factureindividuellePathologieDTO2);
        factureindividuellePathologieDTO2.setId(2L);
        assertThat(factureindividuellePathologieDTO1).isNotEqualTo(factureindividuellePathologieDTO2);
        factureindividuellePathologieDTO1.setId(null);
        assertThat(factureindividuellePathologieDTO1).isNotEqualTo(factureindividuellePathologieDTO2);
    }

    @Test
    @Transactional
    public void testEntityFromId() {
        assertThat(factureindividuellePathologieMapper.fromId(42L).getId()).isEqualTo(42);
        assertThat(factureindividuellePathologieMapper.fromId(null)).isNull();
    }
}
