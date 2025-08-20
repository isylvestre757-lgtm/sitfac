package sn.cmu.sitfac.web.rest;

import sn.cmu.sitfac.SitfacApp;

import sn.cmu.sitfac.domain.FactureIndividuelRejet;
import sn.cmu.sitfac.repository.FactureIndividuelRejetRepository;
import sn.cmu.sitfac.service.FactureIndividuelRejetService;
import sn.cmu.sitfac.service.dto.FactureIndividuelRejetDTO;
import sn.cmu.sitfac.service.mapper.FactureIndividuelRejetMapper;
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
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;


import static sn.cmu.sitfac.web.rest.TestUtil.createFormattingConversionService;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Test class for the FactureIndividuelRejetResource REST controller.
 *
 * @see FactureIndividuelRejetResource
 */
@RunWith(SpringRunner.class)
@SpringBootTest(classes = SitfacApp.class)
public class FactureIndividuelRejetResourceIntTest {

    private static final String DEFAULT_COMMENTAIRE = "AAAAAAAAAA";
    private static final String UPDATED_COMMENTAIRE = "BBBBBBBBBB";

    private static final LocalDate DEFAULT_DATE_REJET = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_DATE_REJET = LocalDate.now(ZoneId.systemDefault());

    @Autowired
    private FactureIndividuelRejetRepository factureIndividuelRejetRepository;

    @Autowired
    private FactureIndividuelRejetMapper factureIndividuelRejetMapper;

    @Autowired
    private FactureIndividuelRejetService factureIndividuelRejetService;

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

    private MockMvc restFactureIndividuelRejetMockMvc;

    private FactureIndividuelRejet factureIndividuelRejet;

    @Before
    public void setup() {
        MockitoAnnotations.initMocks(this);
        final FactureIndividuelRejetResource factureIndividuelRejetResource = new FactureIndividuelRejetResource(factureIndividuelRejetService);
        this.restFactureIndividuelRejetMockMvc = MockMvcBuilders.standaloneSetup(factureIndividuelRejetResource)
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
    public static FactureIndividuelRejet createEntity(EntityManager em) {
        FactureIndividuelRejet factureIndividuelRejet = new FactureIndividuelRejet()
            .commentaire(DEFAULT_COMMENTAIRE)
            .dateRejet(DEFAULT_DATE_REJET);
        return factureIndividuelRejet;
    }

    @Before
    public void initTest() {
        factureIndividuelRejet = createEntity(em);
    }

    @Test
    @Transactional
    public void createFactureIndividuelRejet() throws Exception {
        int databaseSizeBeforeCreate = factureIndividuelRejetRepository.findAll().size();

        // Create the FactureIndividuelRejet
        FactureIndividuelRejetDTO factureIndividuelRejetDTO = factureIndividuelRejetMapper.toDto(factureIndividuelRejet);
        restFactureIndividuelRejetMockMvc.perform(post("/api/facture-individuel-rejets")
            .contentType(TestUtil.APPLICATION_JSON_UTF8)
            .content(TestUtil.convertObjectToJsonBytes(factureIndividuelRejetDTO)))
            .andExpect(status().isCreated());

        // Validate the FactureIndividuelRejet in the database
        List<FactureIndividuelRejet> factureIndividuelRejetList = factureIndividuelRejetRepository.findAll();
        assertThat(factureIndividuelRejetList).hasSize(databaseSizeBeforeCreate + 1);
        FactureIndividuelRejet testFactureIndividuelRejet = factureIndividuelRejetList.get(factureIndividuelRejetList.size() - 1);
        assertThat(testFactureIndividuelRejet.getCommentaire()).isEqualTo(DEFAULT_COMMENTAIRE);
        assertThat(testFactureIndividuelRejet.getDateRejet()).isEqualTo(DEFAULT_DATE_REJET);
    }

    @Test
    @Transactional
    public void createFactureIndividuelRejetWithExistingId() throws Exception {
        int databaseSizeBeforeCreate = factureIndividuelRejetRepository.findAll().size();

        // Create the FactureIndividuelRejet with an existing ID
        factureIndividuelRejet.setId(1L);
        FactureIndividuelRejetDTO factureIndividuelRejetDTO = factureIndividuelRejetMapper.toDto(factureIndividuelRejet);

        // An entity with an existing ID cannot be created, so this API call must fail
        restFactureIndividuelRejetMockMvc.perform(post("/api/facture-individuel-rejets")
            .contentType(TestUtil.APPLICATION_JSON_UTF8)
            .content(TestUtil.convertObjectToJsonBytes(factureIndividuelRejetDTO)))
            .andExpect(status().isBadRequest());

        // Validate the FactureIndividuelRejet in the database
        List<FactureIndividuelRejet> factureIndividuelRejetList = factureIndividuelRejetRepository.findAll();
        assertThat(factureIndividuelRejetList).hasSize(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    public void getAllFactureIndividuelRejets() throws Exception {
        // Initialize the database
        factureIndividuelRejetRepository.saveAndFlush(factureIndividuelRejet);

        // Get all the factureIndividuelRejetList
        restFactureIndividuelRejetMockMvc.perform(get("/api/facture-individuel-rejets?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_UTF8_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(factureIndividuelRejet.getId().intValue())))
            .andExpect(jsonPath("$.[*].commentaire").value(hasItem(DEFAULT_COMMENTAIRE.toString())))
            .andExpect(jsonPath("$.[*].dateRejet").value(hasItem(DEFAULT_DATE_REJET.toString())));
    }
    
    @Test
    @Transactional
    public void getFactureIndividuelRejet() throws Exception {
        // Initialize the database
        factureIndividuelRejetRepository.saveAndFlush(factureIndividuelRejet);

        // Get the factureIndividuelRejet
        restFactureIndividuelRejetMockMvc.perform(get("/api/facture-individuel-rejets/{id}", factureIndividuelRejet.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_UTF8_VALUE))
            .andExpect(jsonPath("$.id").value(factureIndividuelRejet.getId().intValue()))
            .andExpect(jsonPath("$.commentaire").value(DEFAULT_COMMENTAIRE.toString()))
            .andExpect(jsonPath("$.dateRejet").value(DEFAULT_DATE_REJET.toString()));
    }

    @Test
    @Transactional
    public void getNonExistingFactureIndividuelRejet() throws Exception {
        // Get the factureIndividuelRejet
        restFactureIndividuelRejetMockMvc.perform(get("/api/facture-individuel-rejets/{id}", Long.MAX_VALUE))
            .andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    public void updateFactureIndividuelRejet() throws Exception {
        // Initialize the database
        factureIndividuelRejetRepository.saveAndFlush(factureIndividuelRejet);

        int databaseSizeBeforeUpdate = factureIndividuelRejetRepository.findAll().size();

        // Update the factureIndividuelRejet
        FactureIndividuelRejet updatedFactureIndividuelRejet = factureIndividuelRejetRepository.findById(factureIndividuelRejet.getId()).get();
        // Disconnect from session so that the updates on updatedFactureIndividuelRejet are not directly saved in db
        em.detach(updatedFactureIndividuelRejet);
        updatedFactureIndividuelRejet
            .commentaire(UPDATED_COMMENTAIRE)
            .dateRejet(UPDATED_DATE_REJET);
        FactureIndividuelRejetDTO factureIndividuelRejetDTO = factureIndividuelRejetMapper.toDto(updatedFactureIndividuelRejet);

        restFactureIndividuelRejetMockMvc.perform(put("/api/facture-individuel-rejets")
            .contentType(TestUtil.APPLICATION_JSON_UTF8)
            .content(TestUtil.convertObjectToJsonBytes(factureIndividuelRejetDTO)))
            .andExpect(status().isOk());

        // Validate the FactureIndividuelRejet in the database
        List<FactureIndividuelRejet> factureIndividuelRejetList = factureIndividuelRejetRepository.findAll();
        assertThat(factureIndividuelRejetList).hasSize(databaseSizeBeforeUpdate);
        FactureIndividuelRejet testFactureIndividuelRejet = factureIndividuelRejetList.get(factureIndividuelRejetList.size() - 1);
        assertThat(testFactureIndividuelRejet.getCommentaire()).isEqualTo(UPDATED_COMMENTAIRE);
        assertThat(testFactureIndividuelRejet.getDateRejet()).isEqualTo(UPDATED_DATE_REJET);
    }

    @Test
    @Transactional
    public void updateNonExistingFactureIndividuelRejet() throws Exception {
        int databaseSizeBeforeUpdate = factureIndividuelRejetRepository.findAll().size();

        // Create the FactureIndividuelRejet
        FactureIndividuelRejetDTO factureIndividuelRejetDTO = factureIndividuelRejetMapper.toDto(factureIndividuelRejet);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restFactureIndividuelRejetMockMvc.perform(put("/api/facture-individuel-rejets")
            .contentType(TestUtil.APPLICATION_JSON_UTF8)
            .content(TestUtil.convertObjectToJsonBytes(factureIndividuelRejetDTO)))
            .andExpect(status().isBadRequest());

        // Validate the FactureIndividuelRejet in the database
        List<FactureIndividuelRejet> factureIndividuelRejetList = factureIndividuelRejetRepository.findAll();
        assertThat(factureIndividuelRejetList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    public void deleteFactureIndividuelRejet() throws Exception {
        // Initialize the database
        factureIndividuelRejetRepository.saveAndFlush(factureIndividuelRejet);

        int databaseSizeBeforeDelete = factureIndividuelRejetRepository.findAll().size();

        // Delete the factureIndividuelRejet
        restFactureIndividuelRejetMockMvc.perform(delete("/api/facture-individuel-rejets/{id}", factureIndividuelRejet.getId())
            .accept(TestUtil.APPLICATION_JSON_UTF8))
            .andExpect(status().isOk());

        // Validate the database is empty
        List<FactureIndividuelRejet> factureIndividuelRejetList = factureIndividuelRejetRepository.findAll();
        assertThat(factureIndividuelRejetList).hasSize(databaseSizeBeforeDelete - 1);
    }

    @Test
    @Transactional
    public void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(FactureIndividuelRejet.class);
        FactureIndividuelRejet factureIndividuelRejet1 = new FactureIndividuelRejet();
        factureIndividuelRejet1.setId(1L);
        FactureIndividuelRejet factureIndividuelRejet2 = new FactureIndividuelRejet();
        factureIndividuelRejet2.setId(factureIndividuelRejet1.getId());
        assertThat(factureIndividuelRejet1).isEqualTo(factureIndividuelRejet2);
        factureIndividuelRejet2.setId(2L);
        assertThat(factureIndividuelRejet1).isNotEqualTo(factureIndividuelRejet2);
        factureIndividuelRejet1.setId(null);
        assertThat(factureIndividuelRejet1).isNotEqualTo(factureIndividuelRejet2);
    }

    @Test
    @Transactional
    public void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(FactureIndividuelRejetDTO.class);
        FactureIndividuelRejetDTO factureIndividuelRejetDTO1 = new FactureIndividuelRejetDTO();
        factureIndividuelRejetDTO1.setId(1L);
        FactureIndividuelRejetDTO factureIndividuelRejetDTO2 = new FactureIndividuelRejetDTO();
        assertThat(factureIndividuelRejetDTO1).isNotEqualTo(factureIndividuelRejetDTO2);
        factureIndividuelRejetDTO2.setId(factureIndividuelRejetDTO1.getId());
        assertThat(factureIndividuelRejetDTO1).isEqualTo(factureIndividuelRejetDTO2);
        factureIndividuelRejetDTO2.setId(2L);
        assertThat(factureIndividuelRejetDTO1).isNotEqualTo(factureIndividuelRejetDTO2);
        factureIndividuelRejetDTO1.setId(null);
        assertThat(factureIndividuelRejetDTO1).isNotEqualTo(factureIndividuelRejetDTO2);
    }

    @Test
    @Transactional
    public void testEntityFromId() {
        assertThat(factureIndividuelRejetMapper.fromId(42L).getId()).isEqualTo(42);
        assertThat(factureIndividuelRejetMapper.fromId(null)).isNull();
    }
}
