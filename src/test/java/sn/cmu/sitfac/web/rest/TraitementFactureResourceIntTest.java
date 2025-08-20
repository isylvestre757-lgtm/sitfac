package sn.cmu.sitfac.web.rest;

import sn.cmu.sitfac.SitfacApp;

import sn.cmu.sitfac.domain.TraitementFacture;
import sn.cmu.sitfac.repository.TraitementFactureRepository;
import sn.cmu.sitfac.service.FactureGlobaleService;
import sn.cmu.sitfac.service.FactureIndividuelService;
import sn.cmu.sitfac.service.TraitementFactureService;
import sn.cmu.sitfac.service.dto.TraitementFactureDTO;
import sn.cmu.sitfac.service.mapper.TraitementFactureMapper;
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
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;


import static sn.cmu.sitfac.web.rest.TestUtil.createFormattingConversionService;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Test class for the TraitementFactureResource REST controller.
 *
 * @see TraitementFactureResource
 */
@RunWith(SpringRunner.class)
@SpringBootTest(classes = SitfacApp.class)
public class TraitementFactureResourceIntTest {

    private static final Long DEFAULT_USER_ID = 1L;
    private static final Long UPDATED_USER_ID = 2L;

    private static final Instant DEFAULT_DATE_TRAITEMENT = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_DATE_TRAITEMENT = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String DEFAULT_ETAT_TRAITEMENT = "AAAAAAAAAA";
    private static final String UPDATED_ETAT_TRAITEMENT = "BBBBBBBBBB";

    private static final Double DEFAULT_MONTANT = 1D;
    private static final Double UPDATED_MONTANT = 2D;

    private static final Double DEFAULT_TICKET_MODERATEUR = 1D;
    private static final Double UPDATED_TICKET_MODERATEUR = 2D;

    private static final Long DEFAULT_PRESTATAIRE_ID = 1L;
    private static final Long UPDATED_PRESTATAIRE_ID = 2L;

    private static final String DEFAULT_SERVICE_TRAITANT = "AAAAAAAAAA";
    private static final String UPDATED_SERVICE_TRAITANT = "BBBBBBBBBB";

    private static final Long DEFAULT_ASSUREUR_ID = 1L;
    private static final Long UPDATED_ASSUREUR_ID = 2L;

    private static final String DEFAULT_COMMENTAIRE = "AAAAAAAAAA";
    private static final String UPDATED_COMMENTAIRE = "BBBBBBBBBB";

    private static final String DEFAULT_INA = "AAAAAAAAAA";
    private static final String UPDATED_INA = "BBBBBBBBBB";

    private static final Double DEFAULT_TIERS_PAYANT = 1D;
    private static final Double UPDATED_TIERS_PAYANT = 2D;

    private static final Long DEFAULT_ASSURE_ID = 1L;
    private static final Long UPDATED_ASSURE_ID = 2L;

    @Autowired
    private TraitementFactureRepository traitementFactureRepository;

    @Autowired
    private TraitementFactureMapper traitementFactureMapper;

    @Autowired
    private TraitementFactureService traitementFactureService;
    
    @Autowired
    private FactureIndividuelService factureIndividuelService;
    
    @Autowired
    private FactureGlobaleService factureGlobaleService;
    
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

    private MockMvc restTraitementFactureMockMvc;

    private TraitementFacture traitementFacture;

    @Before
    public void setup() {
        MockitoAnnotations.initMocks(this);
        final TraitementFactureResource traitementFactureResource = new TraitementFactureResource(traitementFactureService,factureIndividuelService,factureGlobaleService);
        this.restTraitementFactureMockMvc = MockMvcBuilders.standaloneSetup(traitementFactureResource)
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
    public static TraitementFacture createEntity(EntityManager em) {
        TraitementFacture traitementFacture = new TraitementFacture()
            .userId(DEFAULT_USER_ID)
            .dateTraitement(DEFAULT_DATE_TRAITEMENT)
            .etatTraitement(DEFAULT_ETAT_TRAITEMENT)
            .montant(DEFAULT_MONTANT)
            .ticketModerateur(DEFAULT_TICKET_MODERATEUR)
            .prestataireId(DEFAULT_PRESTATAIRE_ID)
            .serviceTraitant(DEFAULT_SERVICE_TRAITANT)
            .assureurId(DEFAULT_ASSUREUR_ID)
            .commentaire(DEFAULT_COMMENTAIRE)
            .ina(DEFAULT_INA)
            .tiersPayant(DEFAULT_TIERS_PAYANT)
            .assureId(DEFAULT_ASSURE_ID);
        return traitementFacture;
    }

    @Before
    public void initTest() {
        traitementFacture = createEntity(em);
    }

    @Test
    @Transactional
    public void createTraitementFacture() throws Exception {
        int databaseSizeBeforeCreate = traitementFactureRepository.findAll().size();

        // Create the TraitementFacture
        TraitementFactureDTO traitementFactureDTO = traitementFactureMapper.toDto(traitementFacture);
        restTraitementFactureMockMvc.perform(post("/api/traitement-factures")
            .contentType(TestUtil.APPLICATION_JSON_UTF8)
            .content(TestUtil.convertObjectToJsonBytes(traitementFactureDTO)))
            .andExpect(status().isCreated());

        // Validate the TraitementFacture in the database
        List<TraitementFacture> traitementFactureList = traitementFactureRepository.findAll();
        assertThat(traitementFactureList).hasSize(databaseSizeBeforeCreate + 1);
        TraitementFacture testTraitementFacture = traitementFactureList.get(traitementFactureList.size() - 1);
        assertThat(testTraitementFacture.getUserId()).isEqualTo(DEFAULT_USER_ID);
        assertThat(testTraitementFacture.getDateTraitement()).isEqualTo(DEFAULT_DATE_TRAITEMENT);
        assertThat(testTraitementFacture.getEtatTraitement()).isEqualTo(DEFAULT_ETAT_TRAITEMENT);
        assertThat(testTraitementFacture.getMontant()).isEqualTo(DEFAULT_MONTANT);
        assertThat(testTraitementFacture.getTicketModerateur()).isEqualTo(DEFAULT_TICKET_MODERATEUR);
        assertThat(testTraitementFacture.getPrestataireId()).isEqualTo(DEFAULT_PRESTATAIRE_ID);
        assertThat(testTraitementFacture.getServiceTraitant()).isEqualTo(DEFAULT_SERVICE_TRAITANT);
        assertThat(testTraitementFacture.getAssureurId()).isEqualTo(DEFAULT_ASSUREUR_ID);
        assertThat(testTraitementFacture.getCommentaire()).isEqualTo(DEFAULT_COMMENTAIRE);
        assertThat(testTraitementFacture.getIna()).isEqualTo(DEFAULT_INA);
        assertThat(testTraitementFacture.getTiersPayant()).isEqualTo(DEFAULT_TIERS_PAYANT);
        assertThat(testTraitementFacture.getAssureId()).isEqualTo(DEFAULT_ASSURE_ID);
    }

    @Test
    @Transactional
    public void createTraitementFactureWithExistingId() throws Exception {
        int databaseSizeBeforeCreate = traitementFactureRepository.findAll().size();

        // Create the TraitementFacture with an existing ID
        traitementFacture.setId(1L);
        TraitementFactureDTO traitementFactureDTO = traitementFactureMapper.toDto(traitementFacture);

        // An entity with an existing ID cannot be created, so this API call must fail
        restTraitementFactureMockMvc.perform(post("/api/traitement-factures")
            .contentType(TestUtil.APPLICATION_JSON_UTF8)
            .content(TestUtil.convertObjectToJsonBytes(traitementFactureDTO)))
            .andExpect(status().isBadRequest());

        // Validate the TraitementFacture in the database
        List<TraitementFacture> traitementFactureList = traitementFactureRepository.findAll();
        assertThat(traitementFactureList).hasSize(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    public void getAllTraitementFactures() throws Exception {
        // Initialize the database
        traitementFactureRepository.saveAndFlush(traitementFacture);

        // Get all the traitementFactureList
        restTraitementFactureMockMvc.perform(get("/api/traitement-factures?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_UTF8_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(traitementFacture.getId().intValue())))
            .andExpect(jsonPath("$.[*].userId").value(hasItem(DEFAULT_USER_ID.intValue())))
            .andExpect(jsonPath("$.[*].dateTraitement").value(hasItem(DEFAULT_DATE_TRAITEMENT.toString())))
            .andExpect(jsonPath("$.[*].etatTraitement").value(hasItem(DEFAULT_ETAT_TRAITEMENT.toString())))
            .andExpect(jsonPath("$.[*].montant").value(hasItem(DEFAULT_MONTANT.doubleValue())))
            .andExpect(jsonPath("$.[*].ticketModerateur").value(hasItem(DEFAULT_TICKET_MODERATEUR.doubleValue())))
            .andExpect(jsonPath("$.[*].prestataireId").value(hasItem(DEFAULT_PRESTATAIRE_ID.intValue())))
            .andExpect(jsonPath("$.[*].serviceTraitant").value(hasItem(DEFAULT_SERVICE_TRAITANT.toString())))
            .andExpect(jsonPath("$.[*].assureurId").value(hasItem(DEFAULT_ASSUREUR_ID.intValue())))
            .andExpect(jsonPath("$.[*].commentaire").value(hasItem(DEFAULT_COMMENTAIRE.toString())))
            .andExpect(jsonPath("$.[*].ina").value(hasItem(DEFAULT_INA.toString())))
            .andExpect(jsonPath("$.[*].tiersPayant").value(hasItem(DEFAULT_TIERS_PAYANT.doubleValue())))
            .andExpect(jsonPath("$.[*].assureId").value(hasItem(DEFAULT_ASSURE_ID.intValue())));
    }
    
    @Test
    @Transactional
    public void getTraitementFacture() throws Exception {
        // Initialize the database
        traitementFactureRepository.saveAndFlush(traitementFacture);

        // Get the traitementFacture
        restTraitementFactureMockMvc.perform(get("/api/traitement-factures/{id}", traitementFacture.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_UTF8_VALUE))
            .andExpect(jsonPath("$.id").value(traitementFacture.getId().intValue()))
            .andExpect(jsonPath("$.userId").value(DEFAULT_USER_ID.intValue()))
            .andExpect(jsonPath("$.dateTraitement").value(DEFAULT_DATE_TRAITEMENT.toString()))
            .andExpect(jsonPath("$.etatTraitement").value(DEFAULT_ETAT_TRAITEMENT.toString()))
            .andExpect(jsonPath("$.montant").value(DEFAULT_MONTANT.doubleValue()))
            .andExpect(jsonPath("$.ticketModerateur").value(DEFAULT_TICKET_MODERATEUR.doubleValue()))
            .andExpect(jsonPath("$.prestataireId").value(DEFAULT_PRESTATAIRE_ID.intValue()))
            .andExpect(jsonPath("$.serviceTraitant").value(DEFAULT_SERVICE_TRAITANT.toString()))
            .andExpect(jsonPath("$.assureurId").value(DEFAULT_ASSUREUR_ID.intValue()))
            .andExpect(jsonPath("$.commentaire").value(DEFAULT_COMMENTAIRE.toString()))
            .andExpect(jsonPath("$.ina").value(DEFAULT_INA.toString()))
            .andExpect(jsonPath("$.tiersPayant").value(DEFAULT_TIERS_PAYANT.doubleValue()))
            .andExpect(jsonPath("$.assureId").value(DEFAULT_ASSURE_ID.intValue()));
    }

    @Test
    @Transactional
    public void getNonExistingTraitementFacture() throws Exception {
        // Get the traitementFacture
        restTraitementFactureMockMvc.perform(get("/api/traitement-factures/{id}", Long.MAX_VALUE))
            .andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    public void updateTraitementFacture() throws Exception {
        // Initialize the database
        traitementFactureRepository.saveAndFlush(traitementFacture);

        int databaseSizeBeforeUpdate = traitementFactureRepository.findAll().size();

        // Update the traitementFacture
        TraitementFacture updatedTraitementFacture = traitementFactureRepository.findById(traitementFacture.getId()).get();
        // Disconnect from session so that the updates on updatedTraitementFacture are not directly saved in db
        em.detach(updatedTraitementFacture);
        updatedTraitementFacture
            .userId(UPDATED_USER_ID)
            .dateTraitement(UPDATED_DATE_TRAITEMENT)
            .etatTraitement(UPDATED_ETAT_TRAITEMENT)
            .montant(UPDATED_MONTANT)
            .ticketModerateur(UPDATED_TICKET_MODERATEUR)
            .prestataireId(UPDATED_PRESTATAIRE_ID)
            .serviceTraitant(UPDATED_SERVICE_TRAITANT)
            .assureurId(UPDATED_ASSUREUR_ID)
            .commentaire(UPDATED_COMMENTAIRE)
            .ina(UPDATED_INA)
            .tiersPayant(UPDATED_TIERS_PAYANT)
            .assureId(UPDATED_ASSURE_ID);
        TraitementFactureDTO traitementFactureDTO = traitementFactureMapper.toDto(updatedTraitementFacture);

        restTraitementFactureMockMvc.perform(put("/api/traitement-factures")
            .contentType(TestUtil.APPLICATION_JSON_UTF8)
            .content(TestUtil.convertObjectToJsonBytes(traitementFactureDTO)))
            .andExpect(status().isOk());

        // Validate the TraitementFacture in the database
        List<TraitementFacture> traitementFactureList = traitementFactureRepository.findAll();
        assertThat(traitementFactureList).hasSize(databaseSizeBeforeUpdate);
        TraitementFacture testTraitementFacture = traitementFactureList.get(traitementFactureList.size() - 1);
        assertThat(testTraitementFacture.getUserId()).isEqualTo(UPDATED_USER_ID);
        assertThat(testTraitementFacture.getDateTraitement()).isEqualTo(UPDATED_DATE_TRAITEMENT);
        assertThat(testTraitementFacture.getEtatTraitement()).isEqualTo(UPDATED_ETAT_TRAITEMENT);
        assertThat(testTraitementFacture.getMontant()).isEqualTo(UPDATED_MONTANT);
        assertThat(testTraitementFacture.getTicketModerateur()).isEqualTo(UPDATED_TICKET_MODERATEUR);
        assertThat(testTraitementFacture.getPrestataireId()).isEqualTo(UPDATED_PRESTATAIRE_ID);
        assertThat(testTraitementFacture.getServiceTraitant()).isEqualTo(UPDATED_SERVICE_TRAITANT);
        assertThat(testTraitementFacture.getAssureurId()).isEqualTo(UPDATED_ASSUREUR_ID);
        assertThat(testTraitementFacture.getCommentaire()).isEqualTo(UPDATED_COMMENTAIRE);
        assertThat(testTraitementFacture.getIna()).isEqualTo(UPDATED_INA);
        assertThat(testTraitementFacture.getTiersPayant()).isEqualTo(UPDATED_TIERS_PAYANT);
        assertThat(testTraitementFacture.getAssureId()).isEqualTo(UPDATED_ASSURE_ID);
    }

    @Test
    @Transactional
    public void updateNonExistingTraitementFacture() throws Exception {
        int databaseSizeBeforeUpdate = traitementFactureRepository.findAll().size();

        // Create the TraitementFacture
        TraitementFactureDTO traitementFactureDTO = traitementFactureMapper.toDto(traitementFacture);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restTraitementFactureMockMvc.perform(put("/api/traitement-factures")
            .contentType(TestUtil.APPLICATION_JSON_UTF8)
            .content(TestUtil.convertObjectToJsonBytes(traitementFactureDTO)))
            .andExpect(status().isBadRequest());

        // Validate the TraitementFacture in the database
        List<TraitementFacture> traitementFactureList = traitementFactureRepository.findAll();
        assertThat(traitementFactureList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    public void deleteTraitementFacture() throws Exception {
        // Initialize the database
        traitementFactureRepository.saveAndFlush(traitementFacture);

        int databaseSizeBeforeDelete = traitementFactureRepository.findAll().size();

        // Delete the traitementFacture
        restTraitementFactureMockMvc.perform(delete("/api/traitement-factures/{id}", traitementFacture.getId())
            .accept(TestUtil.APPLICATION_JSON_UTF8))
            .andExpect(status().isOk());

        // Validate the database is empty
        List<TraitementFacture> traitementFactureList = traitementFactureRepository.findAll();
        assertThat(traitementFactureList).hasSize(databaseSizeBeforeDelete - 1);
    }

    @Test
    @Transactional
    public void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(TraitementFacture.class);
        TraitementFacture traitementFacture1 = new TraitementFacture();
        traitementFacture1.setId(1L);
        TraitementFacture traitementFacture2 = new TraitementFacture();
        traitementFacture2.setId(traitementFacture1.getId());
        assertThat(traitementFacture1).isEqualTo(traitementFacture2);
        traitementFacture2.setId(2L);
        assertThat(traitementFacture1).isNotEqualTo(traitementFacture2);
        traitementFacture1.setId(null);
        assertThat(traitementFacture1).isNotEqualTo(traitementFacture2);
    }

    @Test
    @Transactional
    public void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(TraitementFactureDTO.class);
        TraitementFactureDTO traitementFactureDTO1 = new TraitementFactureDTO();
        traitementFactureDTO1.setId(1L);
        TraitementFactureDTO traitementFactureDTO2 = new TraitementFactureDTO();
        assertThat(traitementFactureDTO1).isNotEqualTo(traitementFactureDTO2);
        traitementFactureDTO2.setId(traitementFactureDTO1.getId());
        assertThat(traitementFactureDTO1).isEqualTo(traitementFactureDTO2);
        traitementFactureDTO2.setId(2L);
        assertThat(traitementFactureDTO1).isNotEqualTo(traitementFactureDTO2);
        traitementFactureDTO1.setId(null);
        assertThat(traitementFactureDTO1).isNotEqualTo(traitementFactureDTO2);
    }

    @Test
    @Transactional
    public void testEntityFromId() {
        assertThat(traitementFactureMapper.fromId(42L).getId()).isEqualTo(42);
        assertThat(traitementFactureMapper.fromId(null)).isNull();
    }
}
