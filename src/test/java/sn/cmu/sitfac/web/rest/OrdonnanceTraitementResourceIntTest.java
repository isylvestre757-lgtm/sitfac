package sn.cmu.sitfac.web.rest;

import sn.cmu.sitfac.SitfacApp;

import sn.cmu.sitfac.domain.OrdonnanceTraitement;
import sn.cmu.sitfac.repository.OrdonnanceTraitementRepository;
import sn.cmu.sitfac.service.OrdonnanceTraitementService;
import sn.cmu.sitfac.service.dto.OrdonnanceTraitementDTO;
import sn.cmu.sitfac.service.mapper.OrdonnanceTraitementMapper;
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
 * Test class for the OrdonnanceTraitementResource REST controller.
 *
 * @see OrdonnanceTraitementResource
 */
@RunWith(SpringRunner.class)
@SpringBootTest(classes = SitfacApp.class)
public class OrdonnanceTraitementResourceIntTest {

    private static final Long DEFAULT_PRESTATAIRE_ID = 1L;
    private static final Long UPDATED_PRESTATAIRE_ID = 2L;

    private static final Double DEFAULT_PRIX = 1D;
    private static final Double UPDATED_PRIX = 2D;

    private static final Long DEFAULT_USER_INSERT_ID = 1L;
    private static final Long UPDATED_USER_INSERT_ID = 2L;

    private static final Double DEFAULT_TAUX = 1D;
    private static final Double UPDATED_TAUX = 2D;

    private static final Double DEFAULT_TICKET_MODERATEUR = 1D;
    private static final Double UPDATED_TICKET_MODERATEUR = 2D;

    private static final Double DEFAULT_TIERS_PAYANT = 1D;
    private static final Double UPDATED_TIERS_PAYANT = 2D;

    private static final Double DEFAULT_QUANTITE_FOURNIE = 1D;
    private static final Double UPDATED_QUANTITE_FOURNIE = 2D;

    private static final Instant DEFAULT_DATE_TRAITEMENT = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_DATE_TRAITEMENT = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final Long DEFAULT_PRESTATION_MEDICAMENT_ID = 1L;
    private static final Long UPDATED_PRESTATION_MEDICAMENT_ID = 2L;

    private static final Long DEFAULT_ASSUREUR_ID = 1L;
    private static final Long UPDATED_ASSUREUR_ID = 2L;

    @Autowired
    private OrdonnanceTraitementRepository ordonnanceTraitementRepository;

    @Autowired
    private OrdonnanceTraitementMapper ordonnanceTraitementMapper;

    @Autowired
    private OrdonnanceTraitementService ordonnanceTraitementService;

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

    private MockMvc restOrdonnanceTraitementMockMvc;

    private OrdonnanceTraitement ordonnanceTraitement;

    @Before
    public void setup() {
        MockitoAnnotations.initMocks(this);
        final OrdonnanceTraitementResource ordonnanceTraitementResource = new OrdonnanceTraitementResource(ordonnanceTraitementService);
        this.restOrdonnanceTraitementMockMvc = MockMvcBuilders.standaloneSetup(ordonnanceTraitementResource)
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
    public static OrdonnanceTraitement createEntity(EntityManager em) {
        OrdonnanceTraitement ordonnanceTraitement = new OrdonnanceTraitement()
            .prestataireId(DEFAULT_PRESTATAIRE_ID)
            .prix(DEFAULT_PRIX)
            .userInsertId(DEFAULT_USER_INSERT_ID)
            .taux(DEFAULT_TAUX)
            .ticketModerateur(DEFAULT_TICKET_MODERATEUR)
            .tiersPayant(DEFAULT_TIERS_PAYANT)
            .quantiteFournie(DEFAULT_QUANTITE_FOURNIE)
            .dateTraitement(DEFAULT_DATE_TRAITEMENT)
            .prestationMedicamentId(DEFAULT_PRESTATION_MEDICAMENT_ID)
            .assureurId(DEFAULT_ASSUREUR_ID);
        return ordonnanceTraitement;
    }

    @Before
    public void initTest() {
        ordonnanceTraitement = createEntity(em);
    }

    @Test
    @Transactional
    public void createOrdonnanceTraitement() throws Exception {
        int databaseSizeBeforeCreate = ordonnanceTraitementRepository.findAll().size();

        // Create the OrdonnanceTraitement
        OrdonnanceTraitementDTO ordonnanceTraitementDTO = ordonnanceTraitementMapper.toDto(ordonnanceTraitement);
        restOrdonnanceTraitementMockMvc.perform(post("/api/ordonnance-traitements")
            .contentType(TestUtil.APPLICATION_JSON_UTF8)
            .content(TestUtil.convertObjectToJsonBytes(ordonnanceTraitementDTO)))
            .andExpect(status().isCreated());

        // Validate the OrdonnanceTraitement in the database
        List<OrdonnanceTraitement> ordonnanceTraitementList = ordonnanceTraitementRepository.findAll();
        assertThat(ordonnanceTraitementList).hasSize(databaseSizeBeforeCreate + 1);
        OrdonnanceTraitement testOrdonnanceTraitement = ordonnanceTraitementList.get(ordonnanceTraitementList.size() - 1);
        assertThat(testOrdonnanceTraitement.getPrestataireId()).isEqualTo(DEFAULT_PRESTATAIRE_ID);
        assertThat(testOrdonnanceTraitement.getPrix()).isEqualTo(DEFAULT_PRIX);
        assertThat(testOrdonnanceTraitement.getUserInsertId()).isEqualTo(DEFAULT_USER_INSERT_ID);
        assertThat(testOrdonnanceTraitement.getTaux()).isEqualTo(DEFAULT_TAUX);
        assertThat(testOrdonnanceTraitement.getTicketModerateur()).isEqualTo(DEFAULT_TICKET_MODERATEUR);
        assertThat(testOrdonnanceTraitement.getTiersPayant()).isEqualTo(DEFAULT_TIERS_PAYANT);
        assertThat(testOrdonnanceTraitement.getQuantiteFournie()).isEqualTo(DEFAULT_QUANTITE_FOURNIE);
        assertThat(testOrdonnanceTraitement.getDateTraitement()).isEqualTo(DEFAULT_DATE_TRAITEMENT);
        assertThat(testOrdonnanceTraitement.getPrestationMedicamentId()).isEqualTo(DEFAULT_PRESTATION_MEDICAMENT_ID);
        assertThat(testOrdonnanceTraitement.getAssureurId()).isEqualTo(DEFAULT_ASSUREUR_ID);
    }

    @Test
    @Transactional
    public void createOrdonnanceTraitementWithExistingId() throws Exception {
        int databaseSizeBeforeCreate = ordonnanceTraitementRepository.findAll().size();

        // Create the OrdonnanceTraitement with an existing ID
        ordonnanceTraitement.setId(1L);
        OrdonnanceTraitementDTO ordonnanceTraitementDTO = ordonnanceTraitementMapper.toDto(ordonnanceTraitement);

        // An entity with an existing ID cannot be created, so this API call must fail
        restOrdonnanceTraitementMockMvc.perform(post("/api/ordonnance-traitements")
            .contentType(TestUtil.APPLICATION_JSON_UTF8)
            .content(TestUtil.convertObjectToJsonBytes(ordonnanceTraitementDTO)))
            .andExpect(status().isBadRequest());

        // Validate the OrdonnanceTraitement in the database
        List<OrdonnanceTraitement> ordonnanceTraitementList = ordonnanceTraitementRepository.findAll();
        assertThat(ordonnanceTraitementList).hasSize(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    public void getAllOrdonnanceTraitements() throws Exception {
        // Initialize the database
        ordonnanceTraitementRepository.saveAndFlush(ordonnanceTraitement);

        // Get all the ordonnanceTraitementList
        restOrdonnanceTraitementMockMvc.perform(get("/api/ordonnance-traitements?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_UTF8_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(ordonnanceTraitement.getId().intValue())))
            .andExpect(jsonPath("$.[*].prestataireId").value(hasItem(DEFAULT_PRESTATAIRE_ID.intValue())))
            .andExpect(jsonPath("$.[*].prix").value(hasItem(DEFAULT_PRIX.doubleValue())))
            .andExpect(jsonPath("$.[*].userInsertId").value(hasItem(DEFAULT_USER_INSERT_ID.intValue())))
            .andExpect(jsonPath("$.[*].taux").value(hasItem(DEFAULT_TAUX.doubleValue())))
            .andExpect(jsonPath("$.[*].ticketModerateur").value(hasItem(DEFAULT_TICKET_MODERATEUR.doubleValue())))
            .andExpect(jsonPath("$.[*].tiersPayant").value(hasItem(DEFAULT_TIERS_PAYANT.doubleValue())))
            .andExpect(jsonPath("$.[*].quantiteFournie").value(hasItem(DEFAULT_QUANTITE_FOURNIE.doubleValue())))
            .andExpect(jsonPath("$.[*].dateTraitement").value(hasItem(DEFAULT_DATE_TRAITEMENT.toString())))
            .andExpect(jsonPath("$.[*].prestationMedicamentId").value(hasItem(DEFAULT_PRESTATION_MEDICAMENT_ID.intValue())))
            .andExpect(jsonPath("$.[*].assureurId").value(hasItem(DEFAULT_ASSUREUR_ID.intValue())));
    }
    
    @Test
    @Transactional
    public void getOrdonnanceTraitement() throws Exception {
        // Initialize the database
        ordonnanceTraitementRepository.saveAndFlush(ordonnanceTraitement);

        // Get the ordonnanceTraitement
        restOrdonnanceTraitementMockMvc.perform(get("/api/ordonnance-traitements/{id}", ordonnanceTraitement.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_UTF8_VALUE))
            .andExpect(jsonPath("$.id").value(ordonnanceTraitement.getId().intValue()))
            .andExpect(jsonPath("$.prestataireId").value(DEFAULT_PRESTATAIRE_ID.intValue()))
            .andExpect(jsonPath("$.prix").value(DEFAULT_PRIX.doubleValue()))
            .andExpect(jsonPath("$.userInsertId").value(DEFAULT_USER_INSERT_ID.intValue()))
            .andExpect(jsonPath("$.taux").value(DEFAULT_TAUX.doubleValue()))
            .andExpect(jsonPath("$.ticketModerateur").value(DEFAULT_TICKET_MODERATEUR.doubleValue()))
            .andExpect(jsonPath("$.tiersPayant").value(DEFAULT_TIERS_PAYANT.doubleValue()))
            .andExpect(jsonPath("$.quantiteFournie").value(DEFAULT_QUANTITE_FOURNIE.doubleValue()))
            .andExpect(jsonPath("$.dateTraitement").value(DEFAULT_DATE_TRAITEMENT.toString()))
            .andExpect(jsonPath("$.prestationMedicamentId").value(DEFAULT_PRESTATION_MEDICAMENT_ID.intValue()))
            .andExpect(jsonPath("$.assureurId").value(DEFAULT_ASSUREUR_ID.intValue()));
    }

    @Test
    @Transactional
    public void getNonExistingOrdonnanceTraitement() throws Exception {
        // Get the ordonnanceTraitement
        restOrdonnanceTraitementMockMvc.perform(get("/api/ordonnance-traitements/{id}", Long.MAX_VALUE))
            .andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    public void updateOrdonnanceTraitement() throws Exception {
        // Initialize the database
        ordonnanceTraitementRepository.saveAndFlush(ordonnanceTraitement);

        int databaseSizeBeforeUpdate = ordonnanceTraitementRepository.findAll().size();

        // Update the ordonnanceTraitement
        OrdonnanceTraitement updatedOrdonnanceTraitement = ordonnanceTraitementRepository.findById(ordonnanceTraitement.getId()).get();
        // Disconnect from session so that the updates on updatedOrdonnanceTraitement are not directly saved in db
        em.detach(updatedOrdonnanceTraitement);
        updatedOrdonnanceTraitement
            .prestataireId(UPDATED_PRESTATAIRE_ID)
            .prix(UPDATED_PRIX)
            .userInsertId(UPDATED_USER_INSERT_ID)
            .taux(UPDATED_TAUX)
            .ticketModerateur(UPDATED_TICKET_MODERATEUR)
            .tiersPayant(UPDATED_TIERS_PAYANT)
            .quantiteFournie(UPDATED_QUANTITE_FOURNIE)
            .dateTraitement(UPDATED_DATE_TRAITEMENT)
            .prestationMedicamentId(UPDATED_PRESTATION_MEDICAMENT_ID)
            .assureurId(UPDATED_ASSUREUR_ID);
        OrdonnanceTraitementDTO ordonnanceTraitementDTO = ordonnanceTraitementMapper.toDto(updatedOrdonnanceTraitement);

        restOrdonnanceTraitementMockMvc.perform(put("/api/ordonnance-traitements")
            .contentType(TestUtil.APPLICATION_JSON_UTF8)
            .content(TestUtil.convertObjectToJsonBytes(ordonnanceTraitementDTO)))
            .andExpect(status().isOk());

        // Validate the OrdonnanceTraitement in the database
        List<OrdonnanceTraitement> ordonnanceTraitementList = ordonnanceTraitementRepository.findAll();
        assertThat(ordonnanceTraitementList).hasSize(databaseSizeBeforeUpdate);
        OrdonnanceTraitement testOrdonnanceTraitement = ordonnanceTraitementList.get(ordonnanceTraitementList.size() - 1);
        assertThat(testOrdonnanceTraitement.getPrestataireId()).isEqualTo(UPDATED_PRESTATAIRE_ID);
        assertThat(testOrdonnanceTraitement.getPrix()).isEqualTo(UPDATED_PRIX);
        assertThat(testOrdonnanceTraitement.getUserInsertId()).isEqualTo(UPDATED_USER_INSERT_ID);
        assertThat(testOrdonnanceTraitement.getTaux()).isEqualTo(UPDATED_TAUX);
        assertThat(testOrdonnanceTraitement.getTicketModerateur()).isEqualTo(UPDATED_TICKET_MODERATEUR);
        assertThat(testOrdonnanceTraitement.getTiersPayant()).isEqualTo(UPDATED_TIERS_PAYANT);
        assertThat(testOrdonnanceTraitement.getQuantiteFournie()).isEqualTo(UPDATED_QUANTITE_FOURNIE);
        assertThat(testOrdonnanceTraitement.getDateTraitement()).isEqualTo(UPDATED_DATE_TRAITEMENT);
        assertThat(testOrdonnanceTraitement.getPrestationMedicamentId()).isEqualTo(UPDATED_PRESTATION_MEDICAMENT_ID);
        assertThat(testOrdonnanceTraitement.getAssureurId()).isEqualTo(UPDATED_ASSUREUR_ID);
    }

    @Test
    @Transactional
    public void updateNonExistingOrdonnanceTraitement() throws Exception {
        int databaseSizeBeforeUpdate = ordonnanceTraitementRepository.findAll().size();

        // Create the OrdonnanceTraitement
        OrdonnanceTraitementDTO ordonnanceTraitementDTO = ordonnanceTraitementMapper.toDto(ordonnanceTraitement);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restOrdonnanceTraitementMockMvc.perform(put("/api/ordonnance-traitements")
            .contentType(TestUtil.APPLICATION_JSON_UTF8)
            .content(TestUtil.convertObjectToJsonBytes(ordonnanceTraitementDTO)))
            .andExpect(status().isBadRequest());

        // Validate the OrdonnanceTraitement in the database
        List<OrdonnanceTraitement> ordonnanceTraitementList = ordonnanceTraitementRepository.findAll();
        assertThat(ordonnanceTraitementList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    public void deleteOrdonnanceTraitement() throws Exception {
        // Initialize the database
        ordonnanceTraitementRepository.saveAndFlush(ordonnanceTraitement);

        int databaseSizeBeforeDelete = ordonnanceTraitementRepository.findAll().size();

        // Delete the ordonnanceTraitement
        restOrdonnanceTraitementMockMvc.perform(delete("/api/ordonnance-traitements/{id}", ordonnanceTraitement.getId())
            .accept(TestUtil.APPLICATION_JSON_UTF8))
            .andExpect(status().isOk());

        // Validate the database is empty
        List<OrdonnanceTraitement> ordonnanceTraitementList = ordonnanceTraitementRepository.findAll();
        assertThat(ordonnanceTraitementList).hasSize(databaseSizeBeforeDelete - 1);
    }

    @Test
    @Transactional
    public void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(OrdonnanceTraitement.class);
        OrdonnanceTraitement ordonnanceTraitement1 = new OrdonnanceTraitement();
        ordonnanceTraitement1.setId(1L);
        OrdonnanceTraitement ordonnanceTraitement2 = new OrdonnanceTraitement();
        ordonnanceTraitement2.setId(ordonnanceTraitement1.getId());
        assertThat(ordonnanceTraitement1).isEqualTo(ordonnanceTraitement2);
        ordonnanceTraitement2.setId(2L);
        assertThat(ordonnanceTraitement1).isNotEqualTo(ordonnanceTraitement2);
        ordonnanceTraitement1.setId(null);
        assertThat(ordonnanceTraitement1).isNotEqualTo(ordonnanceTraitement2);
    }

    @Test
    @Transactional
    public void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(OrdonnanceTraitementDTO.class);
        OrdonnanceTraitementDTO ordonnanceTraitementDTO1 = new OrdonnanceTraitementDTO();
        ordonnanceTraitementDTO1.setId(1L);
        OrdonnanceTraitementDTO ordonnanceTraitementDTO2 = new OrdonnanceTraitementDTO();
        assertThat(ordonnanceTraitementDTO1).isNotEqualTo(ordonnanceTraitementDTO2);
        ordonnanceTraitementDTO2.setId(ordonnanceTraitementDTO1.getId());
        assertThat(ordonnanceTraitementDTO1).isEqualTo(ordonnanceTraitementDTO2);
        ordonnanceTraitementDTO2.setId(2L);
        assertThat(ordonnanceTraitementDTO1).isNotEqualTo(ordonnanceTraitementDTO2);
        ordonnanceTraitementDTO1.setId(null);
        assertThat(ordonnanceTraitementDTO1).isNotEqualTo(ordonnanceTraitementDTO2);
    }

    @Test
    @Transactional
    public void testEntityFromId() {
        assertThat(ordonnanceTraitementMapper.fromId(42L).getId()).isEqualTo(42);
        assertThat(ordonnanceTraitementMapper.fromId(null)).isNull();
    }
}
