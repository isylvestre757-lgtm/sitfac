package sn.cmu.sitfac.web.rest;

import sn.cmu.sitfac.SitfacApp;

import sn.cmu.sitfac.domain.LogTraitementFactIndiv;
import sn.cmu.sitfac.repository.LogTraitementFactIndivRepository;
import sn.cmu.sitfac.service.LogTraitementFactIndivService;
import sn.cmu.sitfac.service.dto.LogTraitementFactIndivDTO;
import sn.cmu.sitfac.service.mapper.LogTraitementFactIndivMapper;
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

import sn.cmu.sitfac.domain.enumeration.EtatFactureIndiv;
/**
 * Test class for the LogTraitementFactIndivResource REST controller.
 *
 * @see LogTraitementFactIndivResource
 */
@RunWith(SpringRunner.class)
@SpringBootTest(classes = SitfacApp.class)
public class LogTraitementFactIndivResourceIntTest {

    private static final Long DEFAULT_ASSUREUR_ID = 1L;
    private static final Long UPDATED_ASSUREUR_ID = 2L;

    private static final Long DEFAULT_PRESTATAIRE_ID = 1L;
    private static final Long UPDATED_PRESTATAIRE_ID = 2L;

    private static final String DEFAULT_COMMENTAIRE = "AAAAAAAAAA";
    private static final String UPDATED_COMMENTAIRE = "BBBBBBBBBB";

    private static final EtatFactureIndiv DEFAULT_ETAT = EtatFactureIndiv.SAISIE;
    private static final EtatFactureIndiv UPDATED_ETAT = EtatFactureIndiv.GENERE;

    @Autowired
    private LogTraitementFactIndivRepository logTraitementFactIndivRepository;

    @Autowired
    private LogTraitementFactIndivMapper logTraitementFactIndivMapper;

    @Autowired
    private LogTraitementFactIndivService logTraitementFactIndivService;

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

    private MockMvc restLogTraitementFactIndivMockMvc;

    private LogTraitementFactIndiv logTraitementFactIndiv;

    @Before
    public void setup() {
        MockitoAnnotations.initMocks(this);
        final LogTraitementFactIndivResource logTraitementFactIndivResource = new LogTraitementFactIndivResource(logTraitementFactIndivService);
        this.restLogTraitementFactIndivMockMvc = MockMvcBuilders.standaloneSetup(logTraitementFactIndivResource)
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
    public static LogTraitementFactIndiv createEntity(EntityManager em) {
        LogTraitementFactIndiv logTraitementFactIndiv = new LogTraitementFactIndiv()
            .assureurId(DEFAULT_ASSUREUR_ID)
            .prestataireId(DEFAULT_PRESTATAIRE_ID)
            .commentaire(DEFAULT_COMMENTAIRE)
            .etat(DEFAULT_ETAT);
        return logTraitementFactIndiv;
    }

    @Before
    public void initTest() {
        logTraitementFactIndiv = createEntity(em);
    }

    @Test
    @Transactional
    public void createLogTraitementFactIndiv() throws Exception {
        int databaseSizeBeforeCreate = logTraitementFactIndivRepository.findAll().size();

        // Create the LogTraitementFactIndiv
        LogTraitementFactIndivDTO logTraitementFactIndivDTO = logTraitementFactIndivMapper.toDto(logTraitementFactIndiv);
        restLogTraitementFactIndivMockMvc.perform(post("/api/log-traitement-fact-indivs")
            .contentType(TestUtil.APPLICATION_JSON_UTF8)
            .content(TestUtil.convertObjectToJsonBytes(logTraitementFactIndivDTO)))
            .andExpect(status().isCreated());

        // Validate the LogTraitementFactIndiv in the database
        List<LogTraitementFactIndiv> logTraitementFactIndivList = logTraitementFactIndivRepository.findAll();
        assertThat(logTraitementFactIndivList).hasSize(databaseSizeBeforeCreate + 1);
        LogTraitementFactIndiv testLogTraitementFactIndiv = logTraitementFactIndivList.get(logTraitementFactIndivList.size() - 1);
        assertThat(testLogTraitementFactIndiv.getAssureurId()).isEqualTo(DEFAULT_ASSUREUR_ID);
        assertThat(testLogTraitementFactIndiv.getPrestataireId()).isEqualTo(DEFAULT_PRESTATAIRE_ID);
        assertThat(testLogTraitementFactIndiv.getCommentaire()).isEqualTo(DEFAULT_COMMENTAIRE);
        assertThat(testLogTraitementFactIndiv.getEtat()).isEqualTo(DEFAULT_ETAT);
    }

    @Test
    @Transactional
    public void createLogTraitementFactIndivWithExistingId() throws Exception {
        int databaseSizeBeforeCreate = logTraitementFactIndivRepository.findAll().size();

        // Create the LogTraitementFactIndiv with an existing ID
        logTraitementFactIndiv.setId(1L);
        LogTraitementFactIndivDTO logTraitementFactIndivDTO = logTraitementFactIndivMapper.toDto(logTraitementFactIndiv);

        // An entity with an existing ID cannot be created, so this API call must fail
        restLogTraitementFactIndivMockMvc.perform(post("/api/log-traitement-fact-indivs")
            .contentType(TestUtil.APPLICATION_JSON_UTF8)
            .content(TestUtil.convertObjectToJsonBytes(logTraitementFactIndivDTO)))
            .andExpect(status().isBadRequest());

        // Validate the LogTraitementFactIndiv in the database
        List<LogTraitementFactIndiv> logTraitementFactIndivList = logTraitementFactIndivRepository.findAll();
        assertThat(logTraitementFactIndivList).hasSize(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    public void getAllLogTraitementFactIndivs() throws Exception {
        // Initialize the database
        logTraitementFactIndivRepository.saveAndFlush(logTraitementFactIndiv);

        // Get all the logTraitementFactIndivList
        restLogTraitementFactIndivMockMvc.perform(get("/api/log-traitement-fact-indivs?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_UTF8_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(logTraitementFactIndiv.getId().intValue())))
            .andExpect(jsonPath("$.[*].assureurId").value(hasItem(DEFAULT_ASSUREUR_ID.intValue())))
            .andExpect(jsonPath("$.[*].prestataireId").value(hasItem(DEFAULT_PRESTATAIRE_ID.intValue())))
            .andExpect(jsonPath("$.[*].commentaire").value(hasItem(DEFAULT_COMMENTAIRE.toString())))
            .andExpect(jsonPath("$.[*].etat").value(hasItem(DEFAULT_ETAT.toString())));
    }
    
    @Test
    @Transactional
    public void getLogTraitementFactIndiv() throws Exception {
        // Initialize the database
        logTraitementFactIndivRepository.saveAndFlush(logTraitementFactIndiv);

        // Get the logTraitementFactIndiv
        restLogTraitementFactIndivMockMvc.perform(get("/api/log-traitement-fact-indivs/{id}", logTraitementFactIndiv.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_UTF8_VALUE))
            .andExpect(jsonPath("$.id").value(logTraitementFactIndiv.getId().intValue()))
            .andExpect(jsonPath("$.assureurId").value(DEFAULT_ASSUREUR_ID.intValue()))
            .andExpect(jsonPath("$.prestataireId").value(DEFAULT_PRESTATAIRE_ID.intValue()))
            .andExpect(jsonPath("$.commentaire").value(DEFAULT_COMMENTAIRE.toString()))
            .andExpect(jsonPath("$.etat").value(DEFAULT_ETAT.toString()));
    }

    @Test
    @Transactional
    public void getNonExistingLogTraitementFactIndiv() throws Exception {
        // Get the logTraitementFactIndiv
        restLogTraitementFactIndivMockMvc.perform(get("/api/log-traitement-fact-indivs/{id}", Long.MAX_VALUE))
            .andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    public void updateLogTraitementFactIndiv() throws Exception {
        // Initialize the database
        logTraitementFactIndivRepository.saveAndFlush(logTraitementFactIndiv);

        int databaseSizeBeforeUpdate = logTraitementFactIndivRepository.findAll().size();

        // Update the logTraitementFactIndiv
        LogTraitementFactIndiv updatedLogTraitementFactIndiv = logTraitementFactIndivRepository.findById(logTraitementFactIndiv.getId()).get();
        // Disconnect from session so that the updates on updatedLogTraitementFactIndiv are not directly saved in db
        em.detach(updatedLogTraitementFactIndiv);
        updatedLogTraitementFactIndiv
            .assureurId(UPDATED_ASSUREUR_ID)
            .prestataireId(UPDATED_PRESTATAIRE_ID)
            .commentaire(UPDATED_COMMENTAIRE)
            .etat(UPDATED_ETAT);
        LogTraitementFactIndivDTO logTraitementFactIndivDTO = logTraitementFactIndivMapper.toDto(updatedLogTraitementFactIndiv);

        restLogTraitementFactIndivMockMvc.perform(put("/api/log-traitement-fact-indivs")
            .contentType(TestUtil.APPLICATION_JSON_UTF8)
            .content(TestUtil.convertObjectToJsonBytes(logTraitementFactIndivDTO)))
            .andExpect(status().isOk());

        // Validate the LogTraitementFactIndiv in the database
        List<LogTraitementFactIndiv> logTraitementFactIndivList = logTraitementFactIndivRepository.findAll();
        assertThat(logTraitementFactIndivList).hasSize(databaseSizeBeforeUpdate);
        LogTraitementFactIndiv testLogTraitementFactIndiv = logTraitementFactIndivList.get(logTraitementFactIndivList.size() - 1);
        assertThat(testLogTraitementFactIndiv.getAssureurId()).isEqualTo(UPDATED_ASSUREUR_ID);
        assertThat(testLogTraitementFactIndiv.getPrestataireId()).isEqualTo(UPDATED_PRESTATAIRE_ID);
        assertThat(testLogTraitementFactIndiv.getCommentaire()).isEqualTo(UPDATED_COMMENTAIRE);
        assertThat(testLogTraitementFactIndiv.getEtat()).isEqualTo(UPDATED_ETAT);
    }

    @Test
    @Transactional
    public void updateNonExistingLogTraitementFactIndiv() throws Exception {
        int databaseSizeBeforeUpdate = logTraitementFactIndivRepository.findAll().size();

        // Create the LogTraitementFactIndiv
        LogTraitementFactIndivDTO logTraitementFactIndivDTO = logTraitementFactIndivMapper.toDto(logTraitementFactIndiv);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restLogTraitementFactIndivMockMvc.perform(put("/api/log-traitement-fact-indivs")
            .contentType(TestUtil.APPLICATION_JSON_UTF8)
            .content(TestUtil.convertObjectToJsonBytes(logTraitementFactIndivDTO)))
            .andExpect(status().isBadRequest());

        // Validate the LogTraitementFactIndiv in the database
        List<LogTraitementFactIndiv> logTraitementFactIndivList = logTraitementFactIndivRepository.findAll();
        assertThat(logTraitementFactIndivList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    public void deleteLogTraitementFactIndiv() throws Exception {
        // Initialize the database
        logTraitementFactIndivRepository.saveAndFlush(logTraitementFactIndiv);

        int databaseSizeBeforeDelete = logTraitementFactIndivRepository.findAll().size();

        // Delete the logTraitementFactIndiv
        restLogTraitementFactIndivMockMvc.perform(delete("/api/log-traitement-fact-indivs/{id}", logTraitementFactIndiv.getId())
            .accept(TestUtil.APPLICATION_JSON_UTF8))
            .andExpect(status().isOk());

        // Validate the database is empty
        List<LogTraitementFactIndiv> logTraitementFactIndivList = logTraitementFactIndivRepository.findAll();
        assertThat(logTraitementFactIndivList).hasSize(databaseSizeBeforeDelete - 1);
    }

    @Test
    @Transactional
    public void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(LogTraitementFactIndiv.class);
        LogTraitementFactIndiv logTraitementFactIndiv1 = new LogTraitementFactIndiv();
        logTraitementFactIndiv1.setId(1L);
        LogTraitementFactIndiv logTraitementFactIndiv2 = new LogTraitementFactIndiv();
        logTraitementFactIndiv2.setId(logTraitementFactIndiv1.getId());
        assertThat(logTraitementFactIndiv1).isEqualTo(logTraitementFactIndiv2);
        logTraitementFactIndiv2.setId(2L);
        assertThat(logTraitementFactIndiv1).isNotEqualTo(logTraitementFactIndiv2);
        logTraitementFactIndiv1.setId(null);
        assertThat(logTraitementFactIndiv1).isNotEqualTo(logTraitementFactIndiv2);
    }

    @Test
    @Transactional
    public void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(LogTraitementFactIndivDTO.class);
        LogTraitementFactIndivDTO logTraitementFactIndivDTO1 = new LogTraitementFactIndivDTO();
        logTraitementFactIndivDTO1.setId(1L);
        LogTraitementFactIndivDTO logTraitementFactIndivDTO2 = new LogTraitementFactIndivDTO();
        assertThat(logTraitementFactIndivDTO1).isNotEqualTo(logTraitementFactIndivDTO2);
        logTraitementFactIndivDTO2.setId(logTraitementFactIndivDTO1.getId());
        assertThat(logTraitementFactIndivDTO1).isEqualTo(logTraitementFactIndivDTO2);
        logTraitementFactIndivDTO2.setId(2L);
        assertThat(logTraitementFactIndivDTO1).isNotEqualTo(logTraitementFactIndivDTO2);
        logTraitementFactIndivDTO1.setId(null);
        assertThat(logTraitementFactIndivDTO1).isNotEqualTo(logTraitementFactIndivDTO2);
    }

    @Test
    @Transactional
    public void testEntityFromId() {
        assertThat(logTraitementFactIndivMapper.fromId(42L).getId()).isEqualTo(42);
        assertThat(logTraitementFactIndivMapper.fromId(null)).isNull();
    }
}
