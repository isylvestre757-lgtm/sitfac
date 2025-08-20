package sn.cmu.sitfac.web.rest;

import sn.cmu.sitfac.SitfacApp;

import sn.cmu.sitfac.domain.FactureIndividuel;
import sn.cmu.sitfac.repository.FactureIndividuelRepository;
import sn.cmu.sitfac.service.ClientService;
import sn.cmu.sitfac.service.CorrectionService;
import sn.cmu.sitfac.service.DetailFactureGlobalService;
import sn.cmu.sitfac.service.DetailFactureIndivPrestaService;
import sn.cmu.sitfac.service.FactureGlobaleService;
import sn.cmu.sitfac.service.FactureIndividuelService;
import sn.cmu.sitfac.service.dto.FactureIndividuelDTO;
import sn.cmu.sitfac.service.mapper.FactureIndividuelMapper;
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

import sn.cmu.sitfac.domain.enumeration.NatureFacture;
import sn.cmu.sitfac.domain.enumeration.EtatFactureIndiv;
/**
 * Test class for the FactureIndividuelResource REST controller.
 *
 * @see FactureIndividuelResource
 */
@RunWith(SpringRunner.class)
@SpringBootTest(classes = SitfacApp.class)
public class FactureIndividuelResourceIntTest {

    private static final String DEFAULT_NUMERO = "AAAAAAAAAA";
    private static final String UPDATED_NUMERO = "BBBBBBBBBB";

    private static final Long DEFAULT_INSERT_USER_ID = 1L;
    private static final Long UPDATED_INSERT_USER_ID = 2L;

    private static final Long DEFAULT_UPDATE_USER_ID = 1L;
    private static final Long UPDATED_UPDATE_USER_ID = 2L;

    private static final Long DEFAULT_VERSION = 1L;
    private static final Long UPDATED_VERSION = 2L;

    private static final String DEFAULT_MODE_IDENTIFICATION = "AAAAAAAAAA";
    private static final String UPDATED_MODE_IDENTIFICATION = "BBBBBBBBBB";

    private static final String DEFAULT_TYPE_PIECE = "AAAAAAAAAA";
    private static final String UPDATED_TYPE_PIECE = "BBBBBBBBBB";

    private static final String DEFAULT_NIMERO_PIECE = "AAAAAAAAAA";
    private static final String UPDATED_NIMERO_PIECE = "BBBBBBBBBB";

    private static final Double DEFAULT_MONTANT = 1D;
    private static final Double UPDATED_MONTANT = 2D;

    private static final Long DEFAULT_PERSONNE_PHYSIQUE_ID = 1L;
    private static final Long UPDATED_PERSONNE_PHYSIQUE_ID = 2L;

    private static final Long DEFAULT_PRESTATAIRE_ID = 1L;
    private static final Long UPDATED_PRESTATAIRE_ID = 2L;

    private static final Long DEFAULT_POINT_PRESTATION_ID = 1L;
    private static final Long UPDATED_POINT_PRESTATION_ID = 2L;

    private static final Long DEFAULT_ASSUREUR_ID = 1L;
    private static final Long UPDATED_ASSUREUR_ID = 2L;

    private static final Long DEFAULT_SERVICE_ID = 1L;
    private static final Long UPDATED_SERVICE_ID = 2L;

    private static final String DEFAULT_ACCOMPAGNANT_NOM = "AAAAAAAAAA";
    private static final String UPDATED_ACCOMPAGNANT_NOM = "BBBBBBBBBB";

    private static final String DEFAULT_ACCOMPAGNANT_PRENOM = "AAAAAAAAAA";
    private static final String UPDATED_ACCOMPAGNANT_PRENOM = "BBBBBBBBBB";

    private static final String DEFAULT_ACCOMPAGNANT_CNI = "AAAAAAAAAA";
    private static final String UPDATED_ACCOMPAGNANT_CNI = "BBBBBBBBBB";

    private static final String DEFAULT_ACCOMPAGNANT_RELATION = "AAAAAAAAAA";
    private static final String UPDATED_ACCOMPAGNANT_RELATION = "BBBBBBBBBB";

    private static final String DEFAULT_ACCOMPAGNANT_TEL = "AAAAAAAAAA";
    private static final String UPDATED_ACCOMPAGNANT_TEL = "BBBBBBBBBB";

    private static final String DEFAULT_SERVICE_TRAITANT = "AAAAAAAAAA";
    private static final String UPDATED_SERVICE_TRAITANT = "BBBBBBBBBB";

    private static final Double DEFAULT_TICKET_MODERATEUR = 1D;
    private static final Double UPDATED_TICKET_MODERATEUR = 2D;

    private static final Double DEFAULT_TIERS_PAYANT = 1D;
    private static final Double UPDATED_TIERS_PAYANT = 2D;

    private static final NatureFacture DEFAULT_NATURE_FACTURE = NatureFacture.MEDICAMENT;
    private static final NatureFacture UPDATED_NATURE_FACTURE = NatureFacture.PRESTATION;

    private static final String DEFAULT_DATA_OBJECT = "AAAAAAAAAA";
    private static final String UPDATED_DATA_OBJECT = "BBBBBBBBBB";

    private static final EtatFactureIndiv DEFAULT_ETAT = EtatFactureIndiv.GENERE;
    private static final EtatFactureIndiv UPDATED_ETAT = EtatFactureIndiv.ENVOYE;

    private static final Boolean DEFAULT_IS_ACCEPTED = false;
    private static final Boolean UPDATED_IS_ACCEPTED = true;

    private static final Long DEFAULT_TYPE_BENEFICIAIRE_ID = 1L;
    private static final Long UPDATED_TYPE_BENEFICIAIRE_ID = 2L;

    private static final Long DEFAULT_POINT_FACTURATION_ID = 1L;
    private static final Long UPDATED_POINT_FACTURATION_ID = 2L;

    private static final Instant DEFAULT_INSERT_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_INSERT_DATE = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final Instant DEFAULT_UPDATE_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_UPDATE_DATE = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final Instant DEFAULT_DATE_EMISSION = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_DATE_EMISSION = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final Instant DEFAULT_DATE_RECEPTION = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_DATE_RECEPTION = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    @Autowired
    private FactureIndividuelRepository factureIndividuelRepository;

    @Autowired
    private FactureIndividuelMapper factureIndividuelMapper;

    @Autowired
    private FactureIndividuelService factureIndividuelService;
    
    @Autowired
    private DetailFactureIndivPrestaService detailFactureIndivPrestaService;
    
    @Autowired
    private DetailFactureGlobalService detailFactureGlobalService;

    @Autowired
    private FactureGlobaleService factureGlobaleService;

    @Autowired
    private ClientService clientService;

    @Autowired
    private CorrectionService correctionService;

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

    private MockMvc restFactureIndividuelMockMvc;

    private FactureIndividuel factureIndividuel;

    @Before
    public void setup() {
        MockitoAnnotations.initMocks(this);
        final FactureIndividuelResource factureIndividuelResource = new FactureIndividuelResource(factureIndividuelService, detailFactureIndivPrestaService,detailFactureGlobalService, clientService, factureGlobaleService, correctionService);
        this.restFactureIndividuelMockMvc = MockMvcBuilders.standaloneSetup(factureIndividuelResource)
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
    public static FactureIndividuel createEntity(EntityManager em) {
        FactureIndividuel factureIndividuel = new FactureIndividuel()
            .numero(DEFAULT_NUMERO)
            .insertUserId(DEFAULT_INSERT_USER_ID)
            .updateUserId(DEFAULT_UPDATE_USER_ID)
            .version(DEFAULT_VERSION)
            .modeIdentification(DEFAULT_MODE_IDENTIFICATION)
            .typePiece(DEFAULT_TYPE_PIECE)
            .nimeroPiece(DEFAULT_NIMERO_PIECE)
            .montant(DEFAULT_MONTANT)
            .personnePhysiqueId(DEFAULT_PERSONNE_PHYSIQUE_ID)
            .prestataireId(DEFAULT_PRESTATAIRE_ID)
            .pointPrestationId(DEFAULT_POINT_PRESTATION_ID)
            .assureurId(DEFAULT_ASSUREUR_ID)
            .serviceId(DEFAULT_SERVICE_ID)
            .accompagnantNom(DEFAULT_ACCOMPAGNANT_NOM)
            .accompagnantPrenom(DEFAULT_ACCOMPAGNANT_PRENOM)
            .accompagnantCni(DEFAULT_ACCOMPAGNANT_CNI)
            .accompagnantRelation(DEFAULT_ACCOMPAGNANT_RELATION)
            .accompagnantTel(DEFAULT_ACCOMPAGNANT_TEL)
            .serviceTraitant(DEFAULT_SERVICE_TRAITANT)
            .ticketModerateur(DEFAULT_TICKET_MODERATEUR)
            .tiersPayant(DEFAULT_TIERS_PAYANT)
            .natureFacture(DEFAULT_NATURE_FACTURE)
            .dataObject(DEFAULT_DATA_OBJECT)
            .etat(DEFAULT_ETAT)
            .isAccepted(DEFAULT_IS_ACCEPTED)
            .typeBeneficiaireId(DEFAULT_TYPE_BENEFICIAIRE_ID)
            .pointFacturationId(DEFAULT_POINT_FACTURATION_ID)
            .insertDate(DEFAULT_INSERT_DATE)
            .updateDate(DEFAULT_UPDATE_DATE)
            .dateEmission(DEFAULT_DATE_EMISSION)
            .dateReception(DEFAULT_DATE_RECEPTION);
        return factureIndividuel;
    }

    @Before
    public void initTest() {
        factureIndividuel = createEntity(em);
    }

    @Test
    @Transactional
    public void createFactureIndividuel() throws Exception {
        int databaseSizeBeforeCreate = factureIndividuelRepository.findAll().size();

        // Create the FactureIndividuel
        FactureIndividuelDTO factureIndividuelDTO = factureIndividuelMapper.toDto(factureIndividuel);
        restFactureIndividuelMockMvc.perform(post("/api/facture-individuels")
            .contentType(TestUtil.APPLICATION_JSON_UTF8)
            .content(TestUtil.convertObjectToJsonBytes(factureIndividuelDTO)))
            .andExpect(status().isCreated());

        // Validate the FactureIndividuel in the database
        List<FactureIndividuel> factureIndividuelList = factureIndividuelRepository.findAll();
        assertThat(factureIndividuelList).hasSize(databaseSizeBeforeCreate + 1);
        FactureIndividuel testFactureIndividuel = factureIndividuelList.get(factureIndividuelList.size() - 1);
        assertThat(testFactureIndividuel.getNumero()).isEqualTo(DEFAULT_NUMERO);
        assertThat(testFactureIndividuel.getInsertUserId()).isEqualTo(DEFAULT_INSERT_USER_ID);
        assertThat(testFactureIndividuel.getUpdateUserId()).isEqualTo(DEFAULT_UPDATE_USER_ID);
        assertThat(testFactureIndividuel.getVersion()).isEqualTo(DEFAULT_VERSION);
        assertThat(testFactureIndividuel.getModeIdentification()).isEqualTo(DEFAULT_MODE_IDENTIFICATION);
        assertThat(testFactureIndividuel.getTypePiece()).isEqualTo(DEFAULT_TYPE_PIECE);
        assertThat(testFactureIndividuel.getNimeroPiece()).isEqualTo(DEFAULT_NIMERO_PIECE);
        assertThat(testFactureIndividuel.getMontant()).isEqualTo(DEFAULT_MONTANT);
        assertThat(testFactureIndividuel.getPersonnePhysiqueId()).isEqualTo(DEFAULT_PERSONNE_PHYSIQUE_ID);
        assertThat(testFactureIndividuel.getPrestataireId()).isEqualTo(DEFAULT_PRESTATAIRE_ID);
        assertThat(testFactureIndividuel.getPointPrestationId()).isEqualTo(DEFAULT_POINT_PRESTATION_ID);
        assertThat(testFactureIndividuel.getAssureurId()).isEqualTo(DEFAULT_ASSUREUR_ID);
        assertThat(testFactureIndividuel.getServiceId()).isEqualTo(DEFAULT_SERVICE_ID);
        assertThat(testFactureIndividuel.getAccompagnantNom()).isEqualTo(DEFAULT_ACCOMPAGNANT_NOM);
        assertThat(testFactureIndividuel.getAccompagnantPrenom()).isEqualTo(DEFAULT_ACCOMPAGNANT_PRENOM);
        assertThat(testFactureIndividuel.getAccompagnantCni()).isEqualTo(DEFAULT_ACCOMPAGNANT_CNI);
        assertThat(testFactureIndividuel.getAccompagnantRelation()).isEqualTo(DEFAULT_ACCOMPAGNANT_RELATION);
        assertThat(testFactureIndividuel.getAccompagnantTel()).isEqualTo(DEFAULT_ACCOMPAGNANT_TEL);
        assertThat(testFactureIndividuel.getServiceTraitant()).isEqualTo(DEFAULT_SERVICE_TRAITANT);
        assertThat(testFactureIndividuel.getTicketModerateur()).isEqualTo(DEFAULT_TICKET_MODERATEUR);
        assertThat(testFactureIndividuel.getTiersPayant()).isEqualTo(DEFAULT_TIERS_PAYANT);
        assertThat(testFactureIndividuel.getNatureFacture()).isEqualTo(DEFAULT_NATURE_FACTURE);
        assertThat(testFactureIndividuel.getDataObject()).isEqualTo(DEFAULT_DATA_OBJECT);
        assertThat(testFactureIndividuel.getEtat()).isEqualTo(DEFAULT_ETAT);
        assertThat(testFactureIndividuel.isIsAccepted()).isEqualTo(DEFAULT_IS_ACCEPTED);
        assertThat(testFactureIndividuel.getTypeBeneficiaireId()).isEqualTo(DEFAULT_TYPE_BENEFICIAIRE_ID);
        assertThat(testFactureIndividuel.getPointFacturationId()).isEqualTo(DEFAULT_POINT_FACTURATION_ID);
        assertThat(testFactureIndividuel.getInsertDate()).isEqualTo(DEFAULT_INSERT_DATE);
        assertThat(testFactureIndividuel.getUpdateDate()).isEqualTo(DEFAULT_UPDATE_DATE);
        assertThat(testFactureIndividuel.getDateEmission()).isEqualTo(DEFAULT_DATE_EMISSION);
        assertThat(testFactureIndividuel.getDateReception()).isEqualTo(DEFAULT_DATE_RECEPTION);
    }

    @Test
    @Transactional
    public void createFactureIndividuelWithExistingId() throws Exception {
        int databaseSizeBeforeCreate = factureIndividuelRepository.findAll().size();

        // Create the FactureIndividuel with an existing ID
        factureIndividuel.setId(1L);
        FactureIndividuelDTO factureIndividuelDTO = factureIndividuelMapper.toDto(factureIndividuel);

        // An entity with an existing ID cannot be created, so this API call must fail
        restFactureIndividuelMockMvc.perform(post("/api/facture-individuels")
            .contentType(TestUtil.APPLICATION_JSON_UTF8)
            .content(TestUtil.convertObjectToJsonBytes(factureIndividuelDTO)))
            .andExpect(status().isBadRequest());

        // Validate the FactureIndividuel in the database
        List<FactureIndividuel> factureIndividuelList = factureIndividuelRepository.findAll();
        assertThat(factureIndividuelList).hasSize(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    public void checkNumeroIsRequired() throws Exception {
        int databaseSizeBeforeTest = factureIndividuelRepository.findAll().size();
        // set the field null
        factureIndividuel.setNumero(null);

        // Create the FactureIndividuel, which fails.
        FactureIndividuelDTO factureIndividuelDTO = factureIndividuelMapper.toDto(factureIndividuel);

        restFactureIndividuelMockMvc.perform(post("/api/facture-individuels")
            .contentType(TestUtil.APPLICATION_JSON_UTF8)
            .content(TestUtil.convertObjectToJsonBytes(factureIndividuelDTO)))
            .andExpect(status().isBadRequest());

        List<FactureIndividuel> factureIndividuelList = factureIndividuelRepository.findAll();
        assertThat(factureIndividuelList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    public void getAllFactureIndividuels() throws Exception {
        // Initialize the database
        factureIndividuelRepository.saveAndFlush(factureIndividuel);

        // Get all the factureIndividuelList
        restFactureIndividuelMockMvc.perform(get("/api/facture-individuels?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_UTF8_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(factureIndividuel.getId().intValue())))
            .andExpect(jsonPath("$.[*].numero").value(hasItem(DEFAULT_NUMERO.toString())))
            .andExpect(jsonPath("$.[*].insertUserId").value(hasItem(DEFAULT_INSERT_USER_ID.intValue())))
            .andExpect(jsonPath("$.[*].updateUserId").value(hasItem(DEFAULT_UPDATE_USER_ID.intValue())))
            .andExpect(jsonPath("$.[*].version").value(hasItem(DEFAULT_VERSION.intValue())))
            .andExpect(jsonPath("$.[*].modeIdentification").value(hasItem(DEFAULT_MODE_IDENTIFICATION.toString())))
            .andExpect(jsonPath("$.[*].typePiece").value(hasItem(DEFAULT_TYPE_PIECE.toString())))
            .andExpect(jsonPath("$.[*].nimeroPiece").value(hasItem(DEFAULT_NIMERO_PIECE.toString())))
            .andExpect(jsonPath("$.[*].montant").value(hasItem(DEFAULT_MONTANT.doubleValue())))
            .andExpect(jsonPath("$.[*].personnePhysiqueId").value(hasItem(DEFAULT_PERSONNE_PHYSIQUE_ID.intValue())))
            .andExpect(jsonPath("$.[*].prestataireId").value(hasItem(DEFAULT_PRESTATAIRE_ID.intValue())))
            .andExpect(jsonPath("$.[*].pointPrestationId").value(hasItem(DEFAULT_POINT_PRESTATION_ID.intValue())))
            .andExpect(jsonPath("$.[*].assureurId").value(hasItem(DEFAULT_ASSUREUR_ID.intValue())))
            .andExpect(jsonPath("$.[*].serviceId").value(hasItem(DEFAULT_SERVICE_ID.intValue())))
            .andExpect(jsonPath("$.[*].accompagnantNom").value(hasItem(DEFAULT_ACCOMPAGNANT_NOM.toString())))
            .andExpect(jsonPath("$.[*].accompagnantPrenom").value(hasItem(DEFAULT_ACCOMPAGNANT_PRENOM.toString())))
            .andExpect(jsonPath("$.[*].accompagnantCni").value(hasItem(DEFAULT_ACCOMPAGNANT_CNI.toString())))
            .andExpect(jsonPath("$.[*].accompagnantRelation").value(hasItem(DEFAULT_ACCOMPAGNANT_RELATION.toString())))
            .andExpect(jsonPath("$.[*].accompagnantTel").value(hasItem(DEFAULT_ACCOMPAGNANT_TEL.toString())))
            .andExpect(jsonPath("$.[*].serviceTraitant").value(hasItem(DEFAULT_SERVICE_TRAITANT.toString())))
            .andExpect(jsonPath("$.[*].ticketModerateur").value(hasItem(DEFAULT_TICKET_MODERATEUR.doubleValue())))
            .andExpect(jsonPath("$.[*].tiersPayant").value(hasItem(DEFAULT_TIERS_PAYANT.doubleValue())))
            .andExpect(jsonPath("$.[*].natureFacture").value(hasItem(DEFAULT_NATURE_FACTURE.toString())))
            .andExpect(jsonPath("$.[*].dataObject").value(hasItem(DEFAULT_DATA_OBJECT.toString())))
            .andExpect(jsonPath("$.[*].etat").value(hasItem(DEFAULT_ETAT.toString())))
            .andExpect(jsonPath("$.[*].isAccepted").value(hasItem(DEFAULT_IS_ACCEPTED.booleanValue())))
            .andExpect(jsonPath("$.[*].typeBeneficiaireId").value(hasItem(DEFAULT_TYPE_BENEFICIAIRE_ID.intValue())))
            .andExpect(jsonPath("$.[*].pointFacturationId").value(hasItem(DEFAULT_POINT_FACTURATION_ID.intValue())))
            .andExpect(jsonPath("$.[*].insertDate").value(hasItem(DEFAULT_INSERT_DATE.toString())))
            .andExpect(jsonPath("$.[*].updateDate").value(hasItem(DEFAULT_UPDATE_DATE.toString())))
            .andExpect(jsonPath("$.[*].dateEmission").value(hasItem(DEFAULT_DATE_EMISSION.toString())))
            .andExpect(jsonPath("$.[*].dateReception").value(hasItem(DEFAULT_DATE_RECEPTION.toString())));
    }
    
    @Test
    @Transactional
    public void getFactureIndividuel() throws Exception {
        // Initialize the database
        factureIndividuelRepository.saveAndFlush(factureIndividuel);

        // Get the factureIndividuel
        restFactureIndividuelMockMvc.perform(get("/api/facture-individuels/{id}", factureIndividuel.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_UTF8_VALUE))
            .andExpect(jsonPath("$.id").value(factureIndividuel.getId().intValue()))
            .andExpect(jsonPath("$.numero").value(DEFAULT_NUMERO.toString()))
            .andExpect(jsonPath("$.insertUserId").value(DEFAULT_INSERT_USER_ID.intValue()))
            .andExpect(jsonPath("$.updateUserId").value(DEFAULT_UPDATE_USER_ID.intValue()))
            .andExpect(jsonPath("$.version").value(DEFAULT_VERSION.intValue()))
            .andExpect(jsonPath("$.modeIdentification").value(DEFAULT_MODE_IDENTIFICATION.toString()))
            .andExpect(jsonPath("$.typePiece").value(DEFAULT_TYPE_PIECE.toString()))
            .andExpect(jsonPath("$.nimeroPiece").value(DEFAULT_NIMERO_PIECE.toString()))
            .andExpect(jsonPath("$.montant").value(DEFAULT_MONTANT.doubleValue()))
            .andExpect(jsonPath("$.personnePhysiqueId").value(DEFAULT_PERSONNE_PHYSIQUE_ID.intValue()))
            .andExpect(jsonPath("$.prestataireId").value(DEFAULT_PRESTATAIRE_ID.intValue()))
            .andExpect(jsonPath("$.pointPrestationId").value(DEFAULT_POINT_PRESTATION_ID.intValue()))
            .andExpect(jsonPath("$.assureurId").value(DEFAULT_ASSUREUR_ID.intValue()))
            .andExpect(jsonPath("$.serviceId").value(DEFAULT_SERVICE_ID.intValue()))
            .andExpect(jsonPath("$.accompagnantNom").value(DEFAULT_ACCOMPAGNANT_NOM.toString()))
            .andExpect(jsonPath("$.accompagnantPrenom").value(DEFAULT_ACCOMPAGNANT_PRENOM.toString()))
            .andExpect(jsonPath("$.accompagnantCni").value(DEFAULT_ACCOMPAGNANT_CNI.toString()))
            .andExpect(jsonPath("$.accompagnantRelation").value(DEFAULT_ACCOMPAGNANT_RELATION.toString()))
            .andExpect(jsonPath("$.accompagnantTel").value(DEFAULT_ACCOMPAGNANT_TEL.toString()))
            .andExpect(jsonPath("$.serviceTraitant").value(DEFAULT_SERVICE_TRAITANT.toString()))
            .andExpect(jsonPath("$.ticketModerateur").value(DEFAULT_TICKET_MODERATEUR.doubleValue()))
            .andExpect(jsonPath("$.tiersPayant").value(DEFAULT_TIERS_PAYANT.doubleValue()))
            .andExpect(jsonPath("$.natureFacture").value(DEFAULT_NATURE_FACTURE.toString()))
            .andExpect(jsonPath("$.dataObject").value(DEFAULT_DATA_OBJECT.toString()))
            .andExpect(jsonPath("$.etat").value(DEFAULT_ETAT.toString()))
            .andExpect(jsonPath("$.isAccepted").value(DEFAULT_IS_ACCEPTED.booleanValue()))
            .andExpect(jsonPath("$.typeBeneficiaireId").value(DEFAULT_TYPE_BENEFICIAIRE_ID.intValue()))
            .andExpect(jsonPath("$.pointFacturationId").value(DEFAULT_POINT_FACTURATION_ID.intValue()))
            .andExpect(jsonPath("$.insertDate").value(DEFAULT_INSERT_DATE.toString()))
            .andExpect(jsonPath("$.updateDate").value(DEFAULT_UPDATE_DATE.toString()))
            .andExpect(jsonPath("$.dateEmission").value(DEFAULT_DATE_EMISSION.toString()))
            .andExpect(jsonPath("$.dateReception").value(DEFAULT_DATE_RECEPTION.toString()));
    }

    @Test
    @Transactional
    public void getNonExistingFactureIndividuel() throws Exception {
        // Get the factureIndividuel
        restFactureIndividuelMockMvc.perform(get("/api/facture-individuels/{id}", Long.MAX_VALUE))
            .andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    public void updateFactureIndividuel() throws Exception {
        // Initialize the database
        factureIndividuelRepository.saveAndFlush(factureIndividuel);

        int databaseSizeBeforeUpdate = factureIndividuelRepository.findAll().size();

        // Update the factureIndividuel
        FactureIndividuel updatedFactureIndividuel = factureIndividuelRepository.findById(factureIndividuel.getId()).get();
        // Disconnect from session so that the updates on updatedFactureIndividuel are not directly saved in db
        em.detach(updatedFactureIndividuel);
        updatedFactureIndividuel
            .numero(UPDATED_NUMERO)
            .insertUserId(UPDATED_INSERT_USER_ID)
            .updateUserId(UPDATED_UPDATE_USER_ID)
            .version(UPDATED_VERSION)
            .modeIdentification(UPDATED_MODE_IDENTIFICATION)
            .typePiece(UPDATED_TYPE_PIECE)
            .nimeroPiece(UPDATED_NIMERO_PIECE)
            .montant(UPDATED_MONTANT)
            .personnePhysiqueId(UPDATED_PERSONNE_PHYSIQUE_ID)
            .prestataireId(UPDATED_PRESTATAIRE_ID)
            .pointPrestationId(UPDATED_POINT_PRESTATION_ID)
            .assureurId(UPDATED_ASSUREUR_ID)
            .serviceId(UPDATED_SERVICE_ID)
            .accompagnantNom(UPDATED_ACCOMPAGNANT_NOM)
            .accompagnantPrenom(UPDATED_ACCOMPAGNANT_PRENOM)
            .accompagnantCni(UPDATED_ACCOMPAGNANT_CNI)
            .accompagnantRelation(UPDATED_ACCOMPAGNANT_RELATION)
            .accompagnantTel(UPDATED_ACCOMPAGNANT_TEL)
            .serviceTraitant(UPDATED_SERVICE_TRAITANT)
            .ticketModerateur(UPDATED_TICKET_MODERATEUR)
            .tiersPayant(UPDATED_TIERS_PAYANT)
            .natureFacture(UPDATED_NATURE_FACTURE)
            .dataObject(UPDATED_DATA_OBJECT)
            .etat(UPDATED_ETAT)
            .isAccepted(UPDATED_IS_ACCEPTED)
            .typeBeneficiaireId(UPDATED_TYPE_BENEFICIAIRE_ID)
            .pointFacturationId(UPDATED_POINT_FACTURATION_ID)
            .insertDate(UPDATED_INSERT_DATE)
            .updateDate(UPDATED_UPDATE_DATE)
            .dateEmission(UPDATED_DATE_EMISSION)
            .dateReception(UPDATED_DATE_RECEPTION);
        FactureIndividuelDTO factureIndividuelDTO = factureIndividuelMapper.toDto(updatedFactureIndividuel);

        restFactureIndividuelMockMvc.perform(put("/api/facture-individuels")
            .contentType(TestUtil.APPLICATION_JSON_UTF8)
            .content(TestUtil.convertObjectToJsonBytes(factureIndividuelDTO)))
            .andExpect(status().isOk());

        // Validate the FactureIndividuel in the database
        List<FactureIndividuel> factureIndividuelList = factureIndividuelRepository.findAll();
        assertThat(factureIndividuelList).hasSize(databaseSizeBeforeUpdate);
        FactureIndividuel testFactureIndividuel = factureIndividuelList.get(factureIndividuelList.size() - 1);
        assertThat(testFactureIndividuel.getNumero()).isEqualTo(UPDATED_NUMERO);
        assertThat(testFactureIndividuel.getInsertUserId()).isEqualTo(UPDATED_INSERT_USER_ID);
        assertThat(testFactureIndividuel.getUpdateUserId()).isEqualTo(UPDATED_UPDATE_USER_ID);
        assertThat(testFactureIndividuel.getVersion()).isEqualTo(UPDATED_VERSION);
        assertThat(testFactureIndividuel.getModeIdentification()).isEqualTo(UPDATED_MODE_IDENTIFICATION);
        assertThat(testFactureIndividuel.getTypePiece()).isEqualTo(UPDATED_TYPE_PIECE);
        assertThat(testFactureIndividuel.getNimeroPiece()).isEqualTo(UPDATED_NIMERO_PIECE);
        assertThat(testFactureIndividuel.getMontant()).isEqualTo(UPDATED_MONTANT);
        assertThat(testFactureIndividuel.getPersonnePhysiqueId()).isEqualTo(UPDATED_PERSONNE_PHYSIQUE_ID);
        assertThat(testFactureIndividuel.getPrestataireId()).isEqualTo(UPDATED_PRESTATAIRE_ID);
        assertThat(testFactureIndividuel.getPointPrestationId()).isEqualTo(UPDATED_POINT_PRESTATION_ID);
        assertThat(testFactureIndividuel.getAssureurId()).isEqualTo(UPDATED_ASSUREUR_ID);
        assertThat(testFactureIndividuel.getServiceId()).isEqualTo(UPDATED_SERVICE_ID);
        assertThat(testFactureIndividuel.getAccompagnantNom()).isEqualTo(UPDATED_ACCOMPAGNANT_NOM);
        assertThat(testFactureIndividuel.getAccompagnantPrenom()).isEqualTo(UPDATED_ACCOMPAGNANT_PRENOM);
        assertThat(testFactureIndividuel.getAccompagnantCni()).isEqualTo(UPDATED_ACCOMPAGNANT_CNI);
        assertThat(testFactureIndividuel.getAccompagnantRelation()).isEqualTo(UPDATED_ACCOMPAGNANT_RELATION);
        assertThat(testFactureIndividuel.getAccompagnantTel()).isEqualTo(UPDATED_ACCOMPAGNANT_TEL);
        assertThat(testFactureIndividuel.getServiceTraitant()).isEqualTo(UPDATED_SERVICE_TRAITANT);
        assertThat(testFactureIndividuel.getTicketModerateur()).isEqualTo(UPDATED_TICKET_MODERATEUR);
        assertThat(testFactureIndividuel.getTiersPayant()).isEqualTo(UPDATED_TIERS_PAYANT);
        assertThat(testFactureIndividuel.getNatureFacture()).isEqualTo(UPDATED_NATURE_FACTURE);
        assertThat(testFactureIndividuel.getDataObject()).isEqualTo(UPDATED_DATA_OBJECT);
        assertThat(testFactureIndividuel.getEtat()).isEqualTo(UPDATED_ETAT);
        assertThat(testFactureIndividuel.isIsAccepted()).isEqualTo(UPDATED_IS_ACCEPTED);
        assertThat(testFactureIndividuel.getTypeBeneficiaireId()).isEqualTo(UPDATED_TYPE_BENEFICIAIRE_ID);
        assertThat(testFactureIndividuel.getPointFacturationId()).isEqualTo(UPDATED_POINT_FACTURATION_ID);
        assertThat(testFactureIndividuel.getInsertDate()).isEqualTo(UPDATED_INSERT_DATE);
        assertThat(testFactureIndividuel.getUpdateDate()).isEqualTo(UPDATED_UPDATE_DATE);
        assertThat(testFactureIndividuel.getDateEmission()).isEqualTo(UPDATED_DATE_EMISSION);
        assertThat(testFactureIndividuel.getDateReception()).isEqualTo(UPDATED_DATE_RECEPTION);
    }

    @Test
    @Transactional
    public void updateNonExistingFactureIndividuel() throws Exception {
        int databaseSizeBeforeUpdate = factureIndividuelRepository.findAll().size();

        // Create the FactureIndividuel
        FactureIndividuelDTO factureIndividuelDTO = factureIndividuelMapper.toDto(factureIndividuel);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restFactureIndividuelMockMvc.perform(put("/api/facture-individuels")
            .contentType(TestUtil.APPLICATION_JSON_UTF8)
            .content(TestUtil.convertObjectToJsonBytes(factureIndividuelDTO)))
            .andExpect(status().isBadRequest());

        // Validate the FactureIndividuel in the database
        List<FactureIndividuel> factureIndividuelList = factureIndividuelRepository.findAll();
        assertThat(factureIndividuelList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    public void deleteFactureIndividuel() throws Exception {
        // Initialize the database
        factureIndividuelRepository.saveAndFlush(factureIndividuel);

        int databaseSizeBeforeDelete = factureIndividuelRepository.findAll().size();

        // Delete the factureIndividuel
        restFactureIndividuelMockMvc.perform(delete("/api/facture-individuels/{id}", factureIndividuel.getId())
            .accept(TestUtil.APPLICATION_JSON_UTF8))
            .andExpect(status().isOk());

        // Validate the database is empty
        List<FactureIndividuel> factureIndividuelList = factureIndividuelRepository.findAll();
        assertThat(factureIndividuelList).hasSize(databaseSizeBeforeDelete - 1);
    }

    @Test
    @Transactional
    public void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(FactureIndividuel.class);
        FactureIndividuel factureIndividuel1 = new FactureIndividuel();
        factureIndividuel1.setId(1L);
        FactureIndividuel factureIndividuel2 = new FactureIndividuel();
        factureIndividuel2.setId(factureIndividuel1.getId());
        assertThat(factureIndividuel1).isEqualTo(factureIndividuel2);
        factureIndividuel2.setId(2L);
        assertThat(factureIndividuel1).isNotEqualTo(factureIndividuel2);
        factureIndividuel1.setId(null);
        assertThat(factureIndividuel1).isNotEqualTo(factureIndividuel2);
    }

    @Test
    @Transactional
    public void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(FactureIndividuelDTO.class);
        FactureIndividuelDTO factureIndividuelDTO1 = new FactureIndividuelDTO();
        factureIndividuelDTO1.setId(1L);
        FactureIndividuelDTO factureIndividuelDTO2 = new FactureIndividuelDTO();
        assertThat(factureIndividuelDTO1).isNotEqualTo(factureIndividuelDTO2);
        factureIndividuelDTO2.setId(factureIndividuelDTO1.getId());
        assertThat(factureIndividuelDTO1).isEqualTo(factureIndividuelDTO2);
        factureIndividuelDTO2.setId(2L);
        assertThat(factureIndividuelDTO1).isNotEqualTo(factureIndividuelDTO2);
        factureIndividuelDTO1.setId(null);
        assertThat(factureIndividuelDTO1).isNotEqualTo(factureIndividuelDTO2);
    }

    @Test
    @Transactional
    public void testEntityFromId() {
        assertThat(factureIndividuelMapper.fromId(42L).getId()).isEqualTo(42);
        assertThat(factureIndividuelMapper.fromId(null)).isNull();
    }
}
