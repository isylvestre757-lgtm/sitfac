package sn.cmu.sitfac.web.rest;

import sn.cmu.sitfac.SitfacApp;

import sn.cmu.sitfac.domain.DetailFactureGlobal;
import sn.cmu.sitfac.domain.FactureGlobale;
import sn.cmu.sitfac.domain.FactureIndividuel;
import sn.cmu.sitfac.repository.DetailFactureGlobalRepository;
import sn.cmu.sitfac.service.DetailFactureGlobalService;
import sn.cmu.sitfac.service.dto.DetailFactureGlobalDTO;
import sn.cmu.sitfac.service.mapper.DetailFactureGlobalMapper;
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
 * Test class for the DetailFactureGlobalResource REST controller.
 *
 * @see DetailFactureGlobalResource
 */
@RunWith(SpringRunner.class)
@SpringBootTest(classes = SitfacApp.class)
public class DetailFactureGlobalResourceIntTest {

    @Autowired
    private DetailFactureGlobalRepository detailFactureGlobalRepository;

    @Autowired
    private DetailFactureGlobalMapper detailFactureGlobalMapper;

    @Autowired
    private DetailFactureGlobalService detailFactureGlobalService;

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

    private MockMvc restDetailFactureGlobalMockMvc;

    private DetailFactureGlobal detailFactureGlobal;

    @Before
    public void setup() {
        MockitoAnnotations.initMocks(this);
        final DetailFactureGlobalResource detailFactureGlobalResource = new DetailFactureGlobalResource(detailFactureGlobalService);
        this.restDetailFactureGlobalMockMvc = MockMvcBuilders.standaloneSetup(detailFactureGlobalResource)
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
    public static DetailFactureGlobal createEntity(EntityManager em) {
        DetailFactureGlobal detailFactureGlobal = new DetailFactureGlobal();
        // Add required entity
        FactureGlobale factureGlobale = FactureGlobaleResourceIntTest.createEntity(em);
        em.persist(factureGlobale);
        em.flush();
        detailFactureGlobal.setFactureGlobale(factureGlobale);
        // Add required entity
        FactureIndividuel factureIndividuel = FactureIndividuelResourceIntTest.createEntity(em);
        em.persist(factureIndividuel);
        em.flush();
        detailFactureGlobal.setFactureIndividuel(factureIndividuel);
        return detailFactureGlobal;
    }

    @Before
    public void initTest() {
        detailFactureGlobal = createEntity(em);
    }

    @Test
    @Transactional
    public void createDetailFactureGlobal() throws Exception {
        int databaseSizeBeforeCreate = detailFactureGlobalRepository.findAll().size();

        // Create the DetailFactureGlobal
        DetailFactureGlobalDTO detailFactureGlobalDTO = detailFactureGlobalMapper.toDto(detailFactureGlobal);
        restDetailFactureGlobalMockMvc.perform(post("/api/detail-facture-globals")
            .contentType(TestUtil.APPLICATION_JSON_UTF8)
            .content(TestUtil.convertObjectToJsonBytes(detailFactureGlobalDTO)))
            .andExpect(status().isCreated());

        // Validate the DetailFactureGlobal in the database
        List<DetailFactureGlobal> detailFactureGlobalList = detailFactureGlobalRepository.findAll();
        assertThat(detailFactureGlobalList).hasSize(databaseSizeBeforeCreate + 1);
        DetailFactureGlobal testDetailFactureGlobal = detailFactureGlobalList.get(detailFactureGlobalList.size() - 1);
    }

    @Test
    @Transactional
    public void createDetailFactureGlobalWithExistingId() throws Exception {
        int databaseSizeBeforeCreate = detailFactureGlobalRepository.findAll().size();

        // Create the DetailFactureGlobal with an existing ID
        detailFactureGlobal.setId(1L);
        DetailFactureGlobalDTO detailFactureGlobalDTO = detailFactureGlobalMapper.toDto(detailFactureGlobal);

        // An entity with an existing ID cannot be created, so this API call must fail
        restDetailFactureGlobalMockMvc.perform(post("/api/detail-facture-globals")
            .contentType(TestUtil.APPLICATION_JSON_UTF8)
            .content(TestUtil.convertObjectToJsonBytes(detailFactureGlobalDTO)))
            .andExpect(status().isBadRequest());

        // Validate the DetailFactureGlobal in the database
        List<DetailFactureGlobal> detailFactureGlobalList = detailFactureGlobalRepository.findAll();
        assertThat(detailFactureGlobalList).hasSize(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    public void getAllDetailFactureGlobals() throws Exception {
        // Initialize the database
        detailFactureGlobalRepository.saveAndFlush(detailFactureGlobal);

        // Get all the detailFactureGlobalList
        restDetailFactureGlobalMockMvc.perform(get("/api/detail-facture-globals?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_UTF8_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(detailFactureGlobal.getId().intValue())));
    }
    
    @Test
    @Transactional
    public void getDetailFactureGlobal() throws Exception {
        // Initialize the database
        detailFactureGlobalRepository.saveAndFlush(detailFactureGlobal);

        // Get the detailFactureGlobal
        restDetailFactureGlobalMockMvc.perform(get("/api/detail-facture-globals/{id}", detailFactureGlobal.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_UTF8_VALUE))
            .andExpect(jsonPath("$.id").value(detailFactureGlobal.getId().intValue()));
    }

    @Test
    @Transactional
    public void getNonExistingDetailFactureGlobal() throws Exception {
        // Get the detailFactureGlobal
        restDetailFactureGlobalMockMvc.perform(get("/api/detail-facture-globals/{id}", Long.MAX_VALUE))
            .andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    public void updateDetailFactureGlobal() throws Exception {
        // Initialize the database
        detailFactureGlobalRepository.saveAndFlush(detailFactureGlobal);

        int databaseSizeBeforeUpdate = detailFactureGlobalRepository.findAll().size();

        // Update the detailFactureGlobal
        DetailFactureGlobal updatedDetailFactureGlobal = detailFactureGlobalRepository.findById(detailFactureGlobal.getId()).get();
        // Disconnect from session so that the updates on updatedDetailFactureGlobal are not directly saved in db
        em.detach(updatedDetailFactureGlobal);
        DetailFactureGlobalDTO detailFactureGlobalDTO = detailFactureGlobalMapper.toDto(updatedDetailFactureGlobal);

        restDetailFactureGlobalMockMvc.perform(put("/api/detail-facture-globals")
            .contentType(TestUtil.APPLICATION_JSON_UTF8)
            .content(TestUtil.convertObjectToJsonBytes(detailFactureGlobalDTO)))
            .andExpect(status().isOk());

        // Validate the DetailFactureGlobal in the database
        List<DetailFactureGlobal> detailFactureGlobalList = detailFactureGlobalRepository.findAll();
        assertThat(detailFactureGlobalList).hasSize(databaseSizeBeforeUpdate);
        DetailFactureGlobal testDetailFactureGlobal = detailFactureGlobalList.get(detailFactureGlobalList.size() - 1);
    }

    @Test
    @Transactional
    public void updateNonExistingDetailFactureGlobal() throws Exception {
        int databaseSizeBeforeUpdate = detailFactureGlobalRepository.findAll().size();

        // Create the DetailFactureGlobal
        DetailFactureGlobalDTO detailFactureGlobalDTO = detailFactureGlobalMapper.toDto(detailFactureGlobal);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restDetailFactureGlobalMockMvc.perform(put("/api/detail-facture-globals")
            .contentType(TestUtil.APPLICATION_JSON_UTF8)
            .content(TestUtil.convertObjectToJsonBytes(detailFactureGlobalDTO)))
            .andExpect(status().isBadRequest());

        // Validate the DetailFactureGlobal in the database
        List<DetailFactureGlobal> detailFactureGlobalList = detailFactureGlobalRepository.findAll();
        assertThat(detailFactureGlobalList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    public void deleteDetailFactureGlobal() throws Exception {
        // Initialize the database
        detailFactureGlobalRepository.saveAndFlush(detailFactureGlobal);

        int databaseSizeBeforeDelete = detailFactureGlobalRepository.findAll().size();

        // Delete the detailFactureGlobal
        restDetailFactureGlobalMockMvc.perform(delete("/api/detail-facture-globals/{id}", detailFactureGlobal.getId())
            .accept(TestUtil.APPLICATION_JSON_UTF8))
            .andExpect(status().isOk());

        // Validate the database is empty
        List<DetailFactureGlobal> detailFactureGlobalList = detailFactureGlobalRepository.findAll();
        assertThat(detailFactureGlobalList).hasSize(databaseSizeBeforeDelete - 1);
    }

    @Test
    @Transactional
    public void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(DetailFactureGlobal.class);
        DetailFactureGlobal detailFactureGlobal1 = new DetailFactureGlobal();
        detailFactureGlobal1.setId(1L);
        DetailFactureGlobal detailFactureGlobal2 = new DetailFactureGlobal();
        detailFactureGlobal2.setId(detailFactureGlobal1.getId());
        assertThat(detailFactureGlobal1).isEqualTo(detailFactureGlobal2);
        detailFactureGlobal2.setId(2L);
        assertThat(detailFactureGlobal1).isNotEqualTo(detailFactureGlobal2);
        detailFactureGlobal1.setId(null);
        assertThat(detailFactureGlobal1).isNotEqualTo(detailFactureGlobal2);
    }

    @Test
    @Transactional
    public void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(DetailFactureGlobalDTO.class);
        DetailFactureGlobalDTO detailFactureGlobalDTO1 = new DetailFactureGlobalDTO();
        detailFactureGlobalDTO1.setId(1L);
        DetailFactureGlobalDTO detailFactureGlobalDTO2 = new DetailFactureGlobalDTO();
        assertThat(detailFactureGlobalDTO1).isNotEqualTo(detailFactureGlobalDTO2);
        detailFactureGlobalDTO2.setId(detailFactureGlobalDTO1.getId());
        assertThat(detailFactureGlobalDTO1).isEqualTo(detailFactureGlobalDTO2);
        detailFactureGlobalDTO2.setId(2L);
        assertThat(detailFactureGlobalDTO1).isNotEqualTo(detailFactureGlobalDTO2);
        detailFactureGlobalDTO1.setId(null);
        assertThat(detailFactureGlobalDTO1).isNotEqualTo(detailFactureGlobalDTO2);
    }

    @Test
    @Transactional
    public void testEntityFromId() {
        assertThat(detailFactureGlobalMapper.fromId(42L).getId()).isEqualTo(42);
        assertThat(detailFactureGlobalMapper.fromId(null)).isNull();
    }
}
