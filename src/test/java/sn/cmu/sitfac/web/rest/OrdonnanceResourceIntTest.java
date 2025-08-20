package sn.cmu.sitfac.web.rest;

import sn.cmu.sitfac.SitfacApp;

import sn.cmu.sitfac.domain.Ordonnance;
import sn.cmu.sitfac.repository.OrdonnanceRepository;
import sn.cmu.sitfac.service.ClientService;
import sn.cmu.sitfac.service.DetailFactureIndivPrestaService;
import sn.cmu.sitfac.service.DetailOrdonnanceMedicService;
import sn.cmu.sitfac.service.DetailOrdonnancePrestaService;
import sn.cmu.sitfac.service.DetailOrdonnanceService;
import sn.cmu.sitfac.service.FactureIndividuelService;
import sn.cmu.sitfac.service.OrdonnanceService;
import sn.cmu.sitfac.service.OrdonnanceTraitementService;
import sn.cmu.sitfac.service.dto.OrdonnanceDTO;
import sn.cmu.sitfac.service.mapper.OrdonnanceMapper;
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

import sn.cmu.sitfac.domain.enumeration.NatureOrdonnance;
import sn.cmu.sitfac.domain.enumeration.EtatOrdonnance;
/**
 * Test class for the OrdonnanceResource REST controller.
 *
 * @see OrdonnanceResource
 */
@RunWith(SpringRunner.class)
@SpringBootTest(classes = SitfacApp.class)
public class OrdonnanceResourceIntTest {

    private static final Long DEFAULT_PERSONNE_PHYSIQUE_ID = 1L;
    private static final Long UPDATED_PERSONNE_PHYSIQUE_ID = 2L;

    private static final Long DEFAULT_PRESTATAIRE_ID = 1L;
    private static final Long UPDATED_PRESTATAIRE_ID = 2L;

    private static final String DEFAULT_NUMERO = "AAAAAAAAAA";
    private static final String UPDATED_NUMERO = "BBBBBBBBBB";

    private static final NatureOrdonnance DEFAULT_NATURE_ORDONNANCE = NatureOrdonnance.MEDICAMENT;
    private static final NatureOrdonnance UPDATED_NATURE_ORDONNANCE = NatureOrdonnance.PRESTATION;

    private static final Long DEFAULT_USER_INSERT_ID = 1L;
    private static final Long UPDATED_USER_INSERT_ID = 2L;

    private static final Long DEFAULT_USER_UPDATE_ID = 1L;
    private static final Long UPDATED_USER_UPDATE_ID = 2L;

    private static final EtatOrdonnance DEFAULT_ETAT = EtatOrdonnance.GENERE;
    private static final EtatOrdonnance UPDATED_ETAT = EtatOrdonnance.ENCOURS;

    private static final Instant DEFAULT_DATE_DELIVRANCE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_DATE_DELIVRANCE = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final Instant DEFAULT_DATE_LAST_UPDATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_DATE_LAST_UPDATE = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    @Autowired
    private OrdonnanceRepository ordonnanceRepository;

    @Autowired
    private OrdonnanceMapper ordonnanceMapper;

    @Autowired
    private OrdonnanceService ordonnanceService;
    
    @Autowired
    private DetailOrdonnanceMedicService detailOrdonnanceMedicService;

    @Autowired
    private DetailOrdonnancePrestaService detailOrdonnancePrestaService;

    @Autowired
    private OrdonnanceTraitementService ordonnanceTraitementService;

    @Autowired
    private FactureIndividuelService factureIndividuelService;

    @Autowired
    private DetailOrdonnanceService detailOrdonnanceService;

    @Autowired
    private ClientService clientService;

    @Autowired
    DetailFactureIndivPrestaService detailFactureIndivPrestaService;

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

    private MockMvc restOrdonnanceMockMvc;

    private Ordonnance ordonnance;

    @Before
    public void setup() {
        MockitoAnnotations.initMocks(this);
        final OrdonnanceResource ordonnanceResource = new OrdonnanceResource(ordonnanceService,detailOrdonnanceMedicService,detailOrdonnancePrestaService,ordonnanceTraitementService,factureIndividuelService,detailOrdonnanceService,clientService, detailFactureIndivPrestaService);
        this.restOrdonnanceMockMvc = MockMvcBuilders.standaloneSetup(ordonnanceResource)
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
    public static Ordonnance createEntity(EntityManager em) {
        Ordonnance ordonnance = new Ordonnance()
            .personnePhysiqueId(DEFAULT_PERSONNE_PHYSIQUE_ID)
            .prestataireId(DEFAULT_PRESTATAIRE_ID)
            .numero(DEFAULT_NUMERO)
            .natureOrdonnance(DEFAULT_NATURE_ORDONNANCE)
            .userInsertId(DEFAULT_USER_INSERT_ID)
            .userUpdateId(DEFAULT_USER_UPDATE_ID)
            .etat(DEFAULT_ETAT)
            .dateDelivrance(DEFAULT_DATE_DELIVRANCE)
            .dateLastUpdate(DEFAULT_DATE_LAST_UPDATE);
        return ordonnance;
    }

    @Before
    public void initTest() {
        ordonnance = createEntity(em);
    }

    @Test
    @Transactional
    public void createOrdonnance() throws Exception {
        int databaseSizeBeforeCreate = ordonnanceRepository.findAll().size();

        // Create the Ordonnance
        OrdonnanceDTO ordonnanceDTO = ordonnanceMapper.toDto(ordonnance);
        restOrdonnanceMockMvc.perform(post("/api/ordonnances")
            .contentType(TestUtil.APPLICATION_JSON_UTF8)
            .content(TestUtil.convertObjectToJsonBytes(ordonnanceDTO)))
            .andExpect(status().isCreated());

        // Validate the Ordonnance in the database
        List<Ordonnance> ordonnanceList = ordonnanceRepository.findAll();
        assertThat(ordonnanceList).hasSize(databaseSizeBeforeCreate + 1);
        Ordonnance testOrdonnance = ordonnanceList.get(ordonnanceList.size() - 1);
        assertThat(testOrdonnance.getPersonnePhysiqueId()).isEqualTo(DEFAULT_PERSONNE_PHYSIQUE_ID);
        assertThat(testOrdonnance.getPrestataireId()).isEqualTo(DEFAULT_PRESTATAIRE_ID);
        assertThat(testOrdonnance.getNumero()).isEqualTo(DEFAULT_NUMERO);
        assertThat(testOrdonnance.getNatureOrdonnance()).isEqualTo(DEFAULT_NATURE_ORDONNANCE);
        assertThat(testOrdonnance.getUserInsertId()).isEqualTo(DEFAULT_USER_INSERT_ID);
        assertThat(testOrdonnance.getUserUpdateId()).isEqualTo(DEFAULT_USER_UPDATE_ID);
        assertThat(testOrdonnance.getEtat()).isEqualTo(DEFAULT_ETAT);
        assertThat(testOrdonnance.getDateDelivrance()).isEqualTo(DEFAULT_DATE_DELIVRANCE);
        assertThat(testOrdonnance.getDateLastUpdate()).isEqualTo(DEFAULT_DATE_LAST_UPDATE);
    }

    @Test
    @Transactional
    public void createOrdonnanceWithExistingId() throws Exception {
        int databaseSizeBeforeCreate = ordonnanceRepository.findAll().size();

        // Create the Ordonnance with an existing ID
        ordonnance.setId(1L);
        OrdonnanceDTO ordonnanceDTO = ordonnanceMapper.toDto(ordonnance);

        // An entity with an existing ID cannot be created, so this API call must fail
        restOrdonnanceMockMvc.perform(post("/api/ordonnances")
            .contentType(TestUtil.APPLICATION_JSON_UTF8)
            .content(TestUtil.convertObjectToJsonBytes(ordonnanceDTO)))
            .andExpect(status().isBadRequest());

        // Validate the Ordonnance in the database
        List<Ordonnance> ordonnanceList = ordonnanceRepository.findAll();
        assertThat(ordonnanceList).hasSize(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    public void getAllOrdonnances() throws Exception {
        // Initialize the database
        ordonnanceRepository.saveAndFlush(ordonnance);

        // Get all the ordonnanceList
        restOrdonnanceMockMvc.perform(get("/api/ordonnances?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_UTF8_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(ordonnance.getId().intValue())))
            .andExpect(jsonPath("$.[*].personnePhysiqueId").value(hasItem(DEFAULT_PERSONNE_PHYSIQUE_ID.intValue())))
            .andExpect(jsonPath("$.[*].prestataireId").value(hasItem(DEFAULT_PRESTATAIRE_ID.intValue())))
            .andExpect(jsonPath("$.[*].numero").value(hasItem(DEFAULT_NUMERO.toString())))
            .andExpect(jsonPath("$.[*].natureOrdonnance").value(hasItem(DEFAULT_NATURE_ORDONNANCE.toString())))
            .andExpect(jsonPath("$.[*].userInsertId").value(hasItem(DEFAULT_USER_INSERT_ID.intValue())))
            .andExpect(jsonPath("$.[*].userUpdateId").value(hasItem(DEFAULT_USER_UPDATE_ID.intValue())))
            .andExpect(jsonPath("$.[*].etat").value(hasItem(DEFAULT_ETAT.toString())))
            .andExpect(jsonPath("$.[*].dateDelivrance").value(hasItem(DEFAULT_DATE_DELIVRANCE.toString())))
            .andExpect(jsonPath("$.[*].dateLastUpdate").value(hasItem(DEFAULT_DATE_LAST_UPDATE.toString())));
    }
    
    @Test
    @Transactional
    public void getOrdonnance() throws Exception {
        // Initialize the database
        ordonnanceRepository.saveAndFlush(ordonnance);

        // Get the ordonnance
        restOrdonnanceMockMvc.perform(get("/api/ordonnances/{id}", ordonnance.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_UTF8_VALUE))
            .andExpect(jsonPath("$.id").value(ordonnance.getId().intValue()))
            .andExpect(jsonPath("$.personnePhysiqueId").value(DEFAULT_PERSONNE_PHYSIQUE_ID.intValue()))
            .andExpect(jsonPath("$.prestataireId").value(DEFAULT_PRESTATAIRE_ID.intValue()))
            .andExpect(jsonPath("$.numero").value(DEFAULT_NUMERO.toString()))
            .andExpect(jsonPath("$.natureOrdonnance").value(DEFAULT_NATURE_ORDONNANCE.toString()))
            .andExpect(jsonPath("$.userInsertId").value(DEFAULT_USER_INSERT_ID.intValue()))
            .andExpect(jsonPath("$.userUpdateId").value(DEFAULT_USER_UPDATE_ID.intValue()))
            .andExpect(jsonPath("$.etat").value(DEFAULT_ETAT.toString()))
            .andExpect(jsonPath("$.dateDelivrance").value(DEFAULT_DATE_DELIVRANCE.toString()))
            .andExpect(jsonPath("$.dateLastUpdate").value(DEFAULT_DATE_LAST_UPDATE.toString()));
    }

    @Test
    @Transactional
    public void getNonExistingOrdonnance() throws Exception {
        // Get the ordonnance
        restOrdonnanceMockMvc.perform(get("/api/ordonnances/{id}", Long.MAX_VALUE))
            .andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    public void updateOrdonnance() throws Exception {
        // Initialize the database
        ordonnanceRepository.saveAndFlush(ordonnance);

        int databaseSizeBeforeUpdate = ordonnanceRepository.findAll().size();

        // Update the ordonnance
        Ordonnance updatedOrdonnance = ordonnanceRepository.findById(ordonnance.getId()).get();
        // Disconnect from session so that the updates on updatedOrdonnance are not directly saved in db
        em.detach(updatedOrdonnance);
        updatedOrdonnance
            .personnePhysiqueId(UPDATED_PERSONNE_PHYSIQUE_ID)
            .prestataireId(UPDATED_PRESTATAIRE_ID)
            .numero(UPDATED_NUMERO)
            .natureOrdonnance(UPDATED_NATURE_ORDONNANCE)
            .userInsertId(UPDATED_USER_INSERT_ID)
            .userUpdateId(UPDATED_USER_UPDATE_ID)
            .etat(UPDATED_ETAT)
            .dateDelivrance(UPDATED_DATE_DELIVRANCE)
            .dateLastUpdate(UPDATED_DATE_LAST_UPDATE);
        OrdonnanceDTO ordonnanceDTO = ordonnanceMapper.toDto(updatedOrdonnance);

        restOrdonnanceMockMvc.perform(put("/api/ordonnances")
            .contentType(TestUtil.APPLICATION_JSON_UTF8)
            .content(TestUtil.convertObjectToJsonBytes(ordonnanceDTO)))
            .andExpect(status().isOk());

        // Validate the Ordonnance in the database
        List<Ordonnance> ordonnanceList = ordonnanceRepository.findAll();
        assertThat(ordonnanceList).hasSize(databaseSizeBeforeUpdate);
        Ordonnance testOrdonnance = ordonnanceList.get(ordonnanceList.size() - 1);
        assertThat(testOrdonnance.getPersonnePhysiqueId()).isEqualTo(UPDATED_PERSONNE_PHYSIQUE_ID);
        assertThat(testOrdonnance.getPrestataireId()).isEqualTo(UPDATED_PRESTATAIRE_ID);
        assertThat(testOrdonnance.getNumero()).isEqualTo(UPDATED_NUMERO);
        assertThat(testOrdonnance.getNatureOrdonnance()).isEqualTo(UPDATED_NATURE_ORDONNANCE);
        assertThat(testOrdonnance.getUserInsertId()).isEqualTo(UPDATED_USER_INSERT_ID);
        assertThat(testOrdonnance.getUserUpdateId()).isEqualTo(UPDATED_USER_UPDATE_ID);
        assertThat(testOrdonnance.getEtat()).isEqualTo(UPDATED_ETAT);
        assertThat(testOrdonnance.getDateDelivrance()).isEqualTo(UPDATED_DATE_DELIVRANCE);
        assertThat(testOrdonnance.getDateLastUpdate()).isEqualTo(UPDATED_DATE_LAST_UPDATE);
    }

    @Test
    @Transactional
    public void updateNonExistingOrdonnance() throws Exception {
        int databaseSizeBeforeUpdate = ordonnanceRepository.findAll().size();

        // Create the Ordonnance
        OrdonnanceDTO ordonnanceDTO = ordonnanceMapper.toDto(ordonnance);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restOrdonnanceMockMvc.perform(put("/api/ordonnances")
            .contentType(TestUtil.APPLICATION_JSON_UTF8)
            .content(TestUtil.convertObjectToJsonBytes(ordonnanceDTO)))
            .andExpect(status().isBadRequest());

        // Validate the Ordonnance in the database
        List<Ordonnance> ordonnanceList = ordonnanceRepository.findAll();
        assertThat(ordonnanceList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    public void deleteOrdonnance() throws Exception {
        // Initialize the database
        ordonnanceRepository.saveAndFlush(ordonnance);

        int databaseSizeBeforeDelete = ordonnanceRepository.findAll().size();

        // Delete the ordonnance
        restOrdonnanceMockMvc.perform(delete("/api/ordonnances/{id}", ordonnance.getId())
            .accept(TestUtil.APPLICATION_JSON_UTF8))
            .andExpect(status().isOk());

        // Validate the database is empty
        List<Ordonnance> ordonnanceList = ordonnanceRepository.findAll();
        assertThat(ordonnanceList).hasSize(databaseSizeBeforeDelete - 1);
    }

    @Test
    @Transactional
    public void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Ordonnance.class);
        Ordonnance ordonnance1 = new Ordonnance();
        ordonnance1.setId(1L);
        Ordonnance ordonnance2 = new Ordonnance();
        ordonnance2.setId(ordonnance1.getId());
        assertThat(ordonnance1).isEqualTo(ordonnance2);
        ordonnance2.setId(2L);
        assertThat(ordonnance1).isNotEqualTo(ordonnance2);
        ordonnance1.setId(null);
        assertThat(ordonnance1).isNotEqualTo(ordonnance2);
    }

    @Test
    @Transactional
    public void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(OrdonnanceDTO.class);
        OrdonnanceDTO ordonnanceDTO1 = new OrdonnanceDTO();
        ordonnanceDTO1.setId(1L);
        OrdonnanceDTO ordonnanceDTO2 = new OrdonnanceDTO();
        assertThat(ordonnanceDTO1).isNotEqualTo(ordonnanceDTO2);
        ordonnanceDTO2.setId(ordonnanceDTO1.getId());
        assertThat(ordonnanceDTO1).isEqualTo(ordonnanceDTO2);
        ordonnanceDTO2.setId(2L);
        assertThat(ordonnanceDTO1).isNotEqualTo(ordonnanceDTO2);
        ordonnanceDTO1.setId(null);
        assertThat(ordonnanceDTO1).isNotEqualTo(ordonnanceDTO2);
    }

    @Test
    @Transactional
    public void testEntityFromId() {
        assertThat(ordonnanceMapper.fromId(42L).getId()).isEqualTo(42);
        assertThat(ordonnanceMapper.fromId(null)).isNull();
    }
}
