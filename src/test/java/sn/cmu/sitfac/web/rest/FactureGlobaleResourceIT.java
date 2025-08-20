package sn.cmu.sitfac.web.rest;

import sn.cmu.sitfac.SitfacApp;
import sn.cmu.sitfac.domain.FactureGlobale;
import sn.cmu.sitfac.repository.FactureGlobaleRepository;
import sn.cmu.sitfac.service.FactureGlobaleService;
import sn.cmu.sitfac.service.dto.FactureGlobaleDTO;
import sn.cmu.sitfac.service.mapper.FactureGlobaleMapper;

import org.junit.Before;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import javax.persistence.EntityManager;
import java.time.LocalDate;
import java.time.Instant;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import sn.cmu.sitfac.domain.enumeration.EtatFactureGlobale;

/**
 * Integration tests for the {@link FactureGlobaleResource} REST controller.
 */
@SpringBootTest(classes = SitfacApp.class)
@AutoConfigureMockMvc
@WithMockUser
public class FactureGlobaleResourceIT {

    private static final String DEFAULT_CODE = "AAAAAAAAAA";
    private static final String UPDATED_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_NUMERO = "AAAAAAAAAA";
    private static final String UPDATED_NUMERO = "BBBBBBBBBB";

    private static final Long DEFAULT_INSERT_USER_ID = 1L;
    private static final Long UPDATED_INSERT_USER_ID = 2L;

    private static final Long DEFAULT_UPDATE_USER_ID = 1L;
    private static final Long UPDATED_UPDATE_USER_ID = 2L;

    private static final Long DEFAULT_VERSION = 1L;
    private static final Long UPDATED_VERSION = 2L;

    private static final Double DEFAULT_MONTANT = 1D;
    private static final Double UPDATED_MONTANT = 2D;

    private static final LocalDate DEFAULT_DATE_DEBUT = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_DATE_DEBUT = LocalDate.now(ZoneId.systemDefault());

    private static final LocalDate DEFAULT_DATE_FIN = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_DATE_FIN = LocalDate.now(ZoneId.systemDefault());

    private static final Long DEFAULT_PRESTATAIRE_ID = 1L;
    private static final Long UPDATED_PRESTATAIRE_ID = 2L;

    private static final Long DEFAULT_ASSUREUR_ID = 1L;
    private static final Long UPDATED_ASSUREUR_ID = 2L;

    private static final Integer DEFAULT_NBR_FACTURES_INDIV = 1;
    private static final Integer UPDATED_NBR_FACTURES_INDIV = 2;

    private static final String DEFAULT_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_DESCRIPTION = "BBBBBBBBBB";

    private static final EtatFactureGlobale DEFAULT_ETAT = EtatFactureGlobale.SAISIE;
    private static final EtatFactureGlobale UPDATED_ETAT = EtatFactureGlobale.GENERE;

    private static final Integer DEFAULT_NBR_PATIENT = 1;
    private static final Integer UPDATED_NBR_PATIENT = 2;

    private static final Double DEFAULT_TIERS_PAYANT = 1D;
    private static final Double UPDATED_TIERS_PAYANT = 2D;

    private static final Double DEFAULT_TICKET_MODERATEUR = 1D;
    private static final Double UPDATED_TICKET_MODERATEUR = 2D;

    private static final Long DEFAULT_TYPE_BENEFICIAIRE_ID = 1L;
    private static final Long UPDATED_TYPE_BENEFICIAIRE_ID = 2L;

    private static final Instant DEFAULT_INSERT_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_INSERT_DATE = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final Instant DEFAULT_UPDATE_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_UPDATE_DATE = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final Instant DEFAULT_DATE_EMISSION = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_DATE_EMISSION = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final Instant DEFAULT_DATE_RECEPTION = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_DATE_RECEPTION = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final Long DEFAULT_TYPE_STRUCTURE_ID = 1L;
    private static final Long UPDATED_TYPE_STRUCTURE_ID = 2L;

    private static final Long DEFAULT_REGION_ID = 1L;
    private static final Long UPDATED_REGION_ID = 2L;

    private static final Long DEFAULT_DEPARTEMENT_ID = 1L;
    private static final Long UPDATED_DEPARTEMENT_ID = 2L;

    private static final Long DEFAULT_COMMUNE_ID = 1L;
    private static final Long UPDATED_COMMUNE_ID = 2L;

    private static final String DEFAULT_CODE_DISTRICT = "AAAAAAAAAA";
    private static final String UPDATED_CODE_DISTRICT = "BBBBBBBBBB";

    private static final Long DEFAULT_ID_USER_INTERVENTION_DISTRICT = 1L;
    private static final Long UPDATED_ID_USER_INTERVENTION_DISTRICT = 2L;

    private static final Instant DEFAULT_DATE_INTERVENTION_DISTRICT = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_DATE_INTERVENTION_DISTRICT = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    @Autowired
    private FactureGlobaleRepository factureGlobaleRepository;

    @Autowired
    private FactureGlobaleMapper factureGlobaleMapper;

    @Autowired
    private FactureGlobaleService factureGlobaleService;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restFactureGlobaleMockMvc;

    private FactureGlobale factureGlobale;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static FactureGlobale createEntity(EntityManager em) {
        FactureGlobale factureGlobale = new FactureGlobale()
            .code(DEFAULT_CODE)
            .numero(DEFAULT_NUMERO)
            .insertUserId(DEFAULT_INSERT_USER_ID)
            .updateUserId(DEFAULT_UPDATE_USER_ID)
            .version(DEFAULT_VERSION)
            .montant(DEFAULT_MONTANT)
            .dateDebut(DEFAULT_DATE_DEBUT)
            .dateFin(DEFAULT_DATE_FIN)
            .prestataireId(DEFAULT_PRESTATAIRE_ID)
            .assureurId(DEFAULT_ASSUREUR_ID)
            .nbrFacturesIndiv(DEFAULT_NBR_FACTURES_INDIV)
            .description(DEFAULT_DESCRIPTION)
            .etat(DEFAULT_ETAT)
            .nbrPatient(DEFAULT_NBR_PATIENT)
            .tiersPayant(DEFAULT_TIERS_PAYANT)
            .ticketModerateur(DEFAULT_TICKET_MODERATEUR)
            .typeBeneficiaireId(DEFAULT_TYPE_BENEFICIAIRE_ID)
            .insertDate(DEFAULT_INSERT_DATE)
            .updateDate(DEFAULT_UPDATE_DATE)
            .dateEmission(DEFAULT_DATE_EMISSION)
            .dateReception(DEFAULT_DATE_RECEPTION)
            .typeStructureId(DEFAULT_TYPE_STRUCTURE_ID)
            .regionId(DEFAULT_REGION_ID)
            .departementId(DEFAULT_DEPARTEMENT_ID)
            .communeId(DEFAULT_COMMUNE_ID)
            .codeDistrict(DEFAULT_CODE_DISTRICT)
            .idUserInterventionDistrict(DEFAULT_ID_USER_INTERVENTION_DISTRICT)
            .dateInterventionDistrict(DEFAULT_DATE_INTERVENTION_DISTRICT);
        return factureGlobale;
    }
    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static FactureGlobale createUpdatedEntity(EntityManager em) {
        FactureGlobale factureGlobale = new FactureGlobale()
            .code(UPDATED_CODE)
            .numero(UPDATED_NUMERO)
            .insertUserId(UPDATED_INSERT_USER_ID)
            .updateUserId(UPDATED_UPDATE_USER_ID)
            .version(UPDATED_VERSION)
            .montant(UPDATED_MONTANT)
            .dateDebut(UPDATED_DATE_DEBUT)
            .dateFin(UPDATED_DATE_FIN)
            .prestataireId(UPDATED_PRESTATAIRE_ID)
            .assureurId(UPDATED_ASSUREUR_ID)
            .nbrFacturesIndiv(UPDATED_NBR_FACTURES_INDIV)
            .description(UPDATED_DESCRIPTION)
            .etat(UPDATED_ETAT)
            .nbrPatient(UPDATED_NBR_PATIENT)
            .tiersPayant(UPDATED_TIERS_PAYANT)
            .ticketModerateur(UPDATED_TICKET_MODERATEUR)
            .typeBeneficiaireId(UPDATED_TYPE_BENEFICIAIRE_ID)
            .insertDate(UPDATED_INSERT_DATE)
            .updateDate(UPDATED_UPDATE_DATE)
            .dateEmission(UPDATED_DATE_EMISSION)
            .dateReception(UPDATED_DATE_RECEPTION)
            .typeStructureId(UPDATED_TYPE_STRUCTURE_ID)
            .regionId(UPDATED_REGION_ID)
            .departementId(UPDATED_DEPARTEMENT_ID)
            .communeId(UPDATED_COMMUNE_ID)
            .codeDistrict(UPDATED_CODE_DISTRICT)
            .idUserInterventionDistrict(UPDATED_ID_USER_INTERVENTION_DISTRICT)
            .dateInterventionDistrict(UPDATED_DATE_INTERVENTION_DISTRICT);
        return factureGlobale;
    }

    @Before
    public void initTest() {
        factureGlobale = createEntity(em);
    }

    @Test
    @Transactional
    public void createFactureGlobale() throws Exception {
        int databaseSizeBeforeCreate = factureGlobaleRepository.findAll().size();
        // Create the FactureGlobale
        FactureGlobaleDTO factureGlobaleDTO = factureGlobaleMapper.toDto(factureGlobale);
        restFactureGlobaleMockMvc.perform(post("/api/facture-globales")
            .contentType(MediaType.APPLICATION_JSON)
            .content(TestUtil.convertObjectToJsonBytes(factureGlobaleDTO)))
            .andExpect(status().isCreated());

        // Validate the FactureGlobale in the database
        List<FactureGlobale> factureGlobaleList = factureGlobaleRepository.findAll();
        assertThat(factureGlobaleList).hasSize(databaseSizeBeforeCreate + 1);
        FactureGlobale testFactureGlobale = factureGlobaleList.get(factureGlobaleList.size() - 1);
        assertThat(testFactureGlobale.getCode()).isEqualTo(DEFAULT_CODE);
        assertThat(testFactureGlobale.getNumero()).isEqualTo(DEFAULT_NUMERO);
        assertThat(testFactureGlobale.getInsertUserId()).isEqualTo(DEFAULT_INSERT_USER_ID);
        assertThat(testFactureGlobale.getUpdateUserId()).isEqualTo(DEFAULT_UPDATE_USER_ID);
        assertThat(testFactureGlobale.getVersion()).isEqualTo(DEFAULT_VERSION);
        assertThat(testFactureGlobale.getMontant()).isEqualTo(DEFAULT_MONTANT);
        assertThat(testFactureGlobale.getDateDebut()).isEqualTo(DEFAULT_DATE_DEBUT);
        assertThat(testFactureGlobale.getDateFin()).isEqualTo(DEFAULT_DATE_FIN);
        assertThat(testFactureGlobale.getPrestataireId()).isEqualTo(DEFAULT_PRESTATAIRE_ID);
        assertThat(testFactureGlobale.getAssureurId()).isEqualTo(DEFAULT_ASSUREUR_ID);
        assertThat(testFactureGlobale.getNbrFacturesIndiv()).isEqualTo(DEFAULT_NBR_FACTURES_INDIV);
        assertThat(testFactureGlobale.getDescription()).isEqualTo(DEFAULT_DESCRIPTION);
        assertThat(testFactureGlobale.getEtat()).isEqualTo(DEFAULT_ETAT);
        assertThat(testFactureGlobale.getNbrPatient()).isEqualTo(DEFAULT_NBR_PATIENT);
        assertThat(testFactureGlobale.getTiersPayant()).isEqualTo(DEFAULT_TIERS_PAYANT);
        assertThat(testFactureGlobale.getTicketModerateur()).isEqualTo(DEFAULT_TICKET_MODERATEUR);
        assertThat(testFactureGlobale.getTypeBeneficiaireId()).isEqualTo(DEFAULT_TYPE_BENEFICIAIRE_ID);
        assertThat(testFactureGlobale.getInsertDate()).isEqualTo(DEFAULT_INSERT_DATE);
        assertThat(testFactureGlobale.getUpdateDate()).isEqualTo(DEFAULT_UPDATE_DATE);
        assertThat(testFactureGlobale.getDateEmission()).isEqualTo(DEFAULT_DATE_EMISSION);
        assertThat(testFactureGlobale.getDateReception()).isEqualTo(DEFAULT_DATE_RECEPTION);
        assertThat(testFactureGlobale.getTypeStructureId()).isEqualTo(DEFAULT_TYPE_STRUCTURE_ID);
        assertThat(testFactureGlobale.getRegionId()).isEqualTo(DEFAULT_REGION_ID);
        assertThat(testFactureGlobale.getDepartementId()).isEqualTo(DEFAULT_DEPARTEMENT_ID);
        assertThat(testFactureGlobale.getCommuneId()).isEqualTo(DEFAULT_COMMUNE_ID);
        assertThat(testFactureGlobale.getCodeDistrict()).isEqualTo(DEFAULT_CODE_DISTRICT);
        assertThat(testFactureGlobale.getIdUserInterventionDistrict()).isEqualTo(DEFAULT_ID_USER_INTERVENTION_DISTRICT);
        assertThat(testFactureGlobale.getDateInterventionDistrict()).isEqualTo(DEFAULT_DATE_INTERVENTION_DISTRICT);
    }

    @Test
    @Transactional
    public void createFactureGlobaleWithExistingId() throws Exception {
        int databaseSizeBeforeCreate = factureGlobaleRepository.findAll().size();

        // Create the FactureGlobale with an existing ID
        factureGlobale.setId(1L);
        FactureGlobaleDTO factureGlobaleDTO = factureGlobaleMapper.toDto(factureGlobale);

        // An entity with an existing ID cannot be created, so this API call must fail
        restFactureGlobaleMockMvc.perform(post("/api/facture-globales")
            .contentType(MediaType.APPLICATION_JSON)
            .content(TestUtil.convertObjectToJsonBytes(factureGlobaleDTO)))
            .andExpect(status().isBadRequest());

        // Validate the FactureGlobale in the database
        List<FactureGlobale> factureGlobaleList = factureGlobaleRepository.findAll();
        assertThat(factureGlobaleList).hasSize(databaseSizeBeforeCreate);
    }


    @Test
    @Transactional
    public void checkCodeIsRequired() throws Exception {
        int databaseSizeBeforeTest = factureGlobaleRepository.findAll().size();
        // set the field null
        factureGlobale.setCode(null);

        // Create the FactureGlobale, which fails.
        FactureGlobaleDTO factureGlobaleDTO = factureGlobaleMapper.toDto(factureGlobale);


        restFactureGlobaleMockMvc.perform(post("/api/facture-globales")
            .contentType(MediaType.APPLICATION_JSON)
            .content(TestUtil.convertObjectToJsonBytes(factureGlobaleDTO)))
            .andExpect(status().isBadRequest());

        List<FactureGlobale> factureGlobaleList = factureGlobaleRepository.findAll();
        assertThat(factureGlobaleList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    public void checkNumeroIsRequired() throws Exception {
        int databaseSizeBeforeTest = factureGlobaleRepository.findAll().size();
        // set the field null
        factureGlobale.setNumero(null);

        // Create the FactureGlobale, which fails.
        FactureGlobaleDTO factureGlobaleDTO = factureGlobaleMapper.toDto(factureGlobale);


        restFactureGlobaleMockMvc.perform(post("/api/facture-globales")
            .contentType(MediaType.APPLICATION_JSON)
            .content(TestUtil.convertObjectToJsonBytes(factureGlobaleDTO)))
            .andExpect(status().isBadRequest());

        List<FactureGlobale> factureGlobaleList = factureGlobaleRepository.findAll();
        assertThat(factureGlobaleList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    public void checkNbrFacturesIndivIsRequired() throws Exception {
        int databaseSizeBeforeTest = factureGlobaleRepository.findAll().size();
        // set the field null
        factureGlobale.setNbrFacturesIndiv(null);

        // Create the FactureGlobale, which fails.
        FactureGlobaleDTO factureGlobaleDTO = factureGlobaleMapper.toDto(factureGlobale);


        restFactureGlobaleMockMvc.perform(post("/api/facture-globales")
            .contentType(MediaType.APPLICATION_JSON)
            .content(TestUtil.convertObjectToJsonBytes(factureGlobaleDTO)))
            .andExpect(status().isBadRequest());

        List<FactureGlobale> factureGlobaleList = factureGlobaleRepository.findAll();
        assertThat(factureGlobaleList).hasSize(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    public void getAllFactureGlobales() throws Exception {
        // Initialize the database
        factureGlobaleRepository.saveAndFlush(factureGlobale);

        // Get all the factureGlobaleList
        restFactureGlobaleMockMvc.perform(get("/api/facture-globales?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(factureGlobale.getId().intValue())))
            .andExpect(jsonPath("$.[*].code").value(hasItem(DEFAULT_CODE)))
            .andExpect(jsonPath("$.[*].numero").value(hasItem(DEFAULT_NUMERO)))
            .andExpect(jsonPath("$.[*].insertUserId").value(hasItem(DEFAULT_INSERT_USER_ID.intValue())))
            .andExpect(jsonPath("$.[*].updateUserId").value(hasItem(DEFAULT_UPDATE_USER_ID.intValue())))
            .andExpect(jsonPath("$.[*].version").value(hasItem(DEFAULT_VERSION.intValue())))
            .andExpect(jsonPath("$.[*].montant").value(hasItem(DEFAULT_MONTANT.doubleValue())))
            .andExpect(jsonPath("$.[*].dateDebut").value(hasItem(DEFAULT_DATE_DEBUT.toString())))
            .andExpect(jsonPath("$.[*].dateFin").value(hasItem(DEFAULT_DATE_FIN.toString())))
            .andExpect(jsonPath("$.[*].prestataireId").value(hasItem(DEFAULT_PRESTATAIRE_ID.intValue())))
            .andExpect(jsonPath("$.[*].assureurId").value(hasItem(DEFAULT_ASSUREUR_ID.intValue())))
            .andExpect(jsonPath("$.[*].nbrFacturesIndiv").value(hasItem(DEFAULT_NBR_FACTURES_INDIV)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].etat").value(hasItem(DEFAULT_ETAT.toString())))
            .andExpect(jsonPath("$.[*].nbrPatient").value(hasItem(DEFAULT_NBR_PATIENT)))
            .andExpect(jsonPath("$.[*].tiersPayant").value(hasItem(DEFAULT_TIERS_PAYANT.doubleValue())))
            .andExpect(jsonPath("$.[*].ticketModerateur").value(hasItem(DEFAULT_TICKET_MODERATEUR.doubleValue())))
            .andExpect(jsonPath("$.[*].typeBeneficiaireId").value(hasItem(DEFAULT_TYPE_BENEFICIAIRE_ID.intValue())))
            .andExpect(jsonPath("$.[*].insertDate").value(hasItem(DEFAULT_INSERT_DATE.toString())))
            .andExpect(jsonPath("$.[*].updateDate").value(hasItem(DEFAULT_UPDATE_DATE.toString())))
            .andExpect(jsonPath("$.[*].dateEmission").value(hasItem(DEFAULT_DATE_EMISSION.toString())))
            .andExpect(jsonPath("$.[*].dateReception").value(hasItem(DEFAULT_DATE_RECEPTION.toString())))
            .andExpect(jsonPath("$.[*].typeStructureId").value(hasItem(DEFAULT_TYPE_STRUCTURE_ID.intValue())))
            .andExpect(jsonPath("$.[*].regionId").value(hasItem(DEFAULT_REGION_ID.intValue())))
            .andExpect(jsonPath("$.[*].departementId").value(hasItem(DEFAULT_DEPARTEMENT_ID.intValue())))
            .andExpect(jsonPath("$.[*].communeId").value(hasItem(DEFAULT_COMMUNE_ID.intValue())))
            .andExpect(jsonPath("$.[*].codeDistrict").value(hasItem(DEFAULT_CODE_DISTRICT)))
            .andExpect(jsonPath("$.[*].idUserInterventionDistrict").value(hasItem(DEFAULT_ID_USER_INTERVENTION_DISTRICT.intValue())))
            .andExpect(jsonPath("$.[*].dateInterventionDistrict").value(hasItem(DEFAULT_DATE_INTERVENTION_DISTRICT.toString())));
    }
    
    @Test
    @Transactional
    public void getFactureGlobale() throws Exception {
        // Initialize the database
        factureGlobaleRepository.saveAndFlush(factureGlobale);

        // Get the factureGlobale
        restFactureGlobaleMockMvc.perform(get("/api/facture-globales/{id}", factureGlobale.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(factureGlobale.getId().intValue()))
            .andExpect(jsonPath("$.code").value(DEFAULT_CODE))
            .andExpect(jsonPath("$.numero").value(DEFAULT_NUMERO))
            .andExpect(jsonPath("$.insertUserId").value(DEFAULT_INSERT_USER_ID.intValue()))
            .andExpect(jsonPath("$.updateUserId").value(DEFAULT_UPDATE_USER_ID.intValue()))
            .andExpect(jsonPath("$.version").value(DEFAULT_VERSION.intValue()))
            .andExpect(jsonPath("$.montant").value(DEFAULT_MONTANT.doubleValue()))
            .andExpect(jsonPath("$.dateDebut").value(DEFAULT_DATE_DEBUT.toString()))
            .andExpect(jsonPath("$.dateFin").value(DEFAULT_DATE_FIN.toString()))
            .andExpect(jsonPath("$.prestataireId").value(DEFAULT_PRESTATAIRE_ID.intValue()))
            .andExpect(jsonPath("$.assureurId").value(DEFAULT_ASSUREUR_ID.intValue()))
            .andExpect(jsonPath("$.nbrFacturesIndiv").value(DEFAULT_NBR_FACTURES_INDIV))
            .andExpect(jsonPath("$.description").value(DEFAULT_DESCRIPTION))
            .andExpect(jsonPath("$.etat").value(DEFAULT_ETAT.toString()))
            .andExpect(jsonPath("$.nbrPatient").value(DEFAULT_NBR_PATIENT))
            .andExpect(jsonPath("$.tiersPayant").value(DEFAULT_TIERS_PAYANT.doubleValue()))
            .andExpect(jsonPath("$.ticketModerateur").value(DEFAULT_TICKET_MODERATEUR.doubleValue()))
            .andExpect(jsonPath("$.typeBeneficiaireId").value(DEFAULT_TYPE_BENEFICIAIRE_ID.intValue()))
            .andExpect(jsonPath("$.insertDate").value(DEFAULT_INSERT_DATE.toString()))
            .andExpect(jsonPath("$.updateDate").value(DEFAULT_UPDATE_DATE.toString()))
            .andExpect(jsonPath("$.dateEmission").value(DEFAULT_DATE_EMISSION.toString()))
            .andExpect(jsonPath("$.dateReception").value(DEFAULT_DATE_RECEPTION.toString()))
            .andExpect(jsonPath("$.typeStructureId").value(DEFAULT_TYPE_STRUCTURE_ID.intValue()))
            .andExpect(jsonPath("$.regionId").value(DEFAULT_REGION_ID.intValue()))
            .andExpect(jsonPath("$.departementId").value(DEFAULT_DEPARTEMENT_ID.intValue()))
            .andExpect(jsonPath("$.communeId").value(DEFAULT_COMMUNE_ID.intValue()))
            .andExpect(jsonPath("$.codeDistrict").value(DEFAULT_CODE_DISTRICT))
            .andExpect(jsonPath("$.idUserInterventionDistrict").value(DEFAULT_ID_USER_INTERVENTION_DISTRICT.intValue()))
            .andExpect(jsonPath("$.dateInterventionDistrict").value(DEFAULT_DATE_INTERVENTION_DISTRICT.toString()));
    }
    @Test
    @Transactional
    public void getNonExistingFactureGlobale() throws Exception {
        // Get the factureGlobale
        restFactureGlobaleMockMvc.perform(get("/api/facture-globales/{id}", Long.MAX_VALUE))
            .andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    public void updateFactureGlobale() throws Exception {
        // Initialize the database
        factureGlobaleRepository.saveAndFlush(factureGlobale);

        int databaseSizeBeforeUpdate = factureGlobaleRepository.findAll().size();

        // Update the factureGlobale
        FactureGlobale updatedFactureGlobale = factureGlobaleRepository.findById(factureGlobale.getId()).get();
        // Disconnect from session so that the updates on updatedFactureGlobale are not directly saved in db
        em.detach(updatedFactureGlobale);
        updatedFactureGlobale
            .code(UPDATED_CODE)
            .numero(UPDATED_NUMERO)
            .insertUserId(UPDATED_INSERT_USER_ID)
            .updateUserId(UPDATED_UPDATE_USER_ID)
            .version(UPDATED_VERSION)
            .montant(UPDATED_MONTANT)
            .dateDebut(UPDATED_DATE_DEBUT)
            .dateFin(UPDATED_DATE_FIN)
            .prestataireId(UPDATED_PRESTATAIRE_ID)
            .assureurId(UPDATED_ASSUREUR_ID)
            .nbrFacturesIndiv(UPDATED_NBR_FACTURES_INDIV)
            .description(UPDATED_DESCRIPTION)
            .etat(UPDATED_ETAT)
            .nbrPatient(UPDATED_NBR_PATIENT)
            .tiersPayant(UPDATED_TIERS_PAYANT)
            .ticketModerateur(UPDATED_TICKET_MODERATEUR)
            .typeBeneficiaireId(UPDATED_TYPE_BENEFICIAIRE_ID)
            .insertDate(UPDATED_INSERT_DATE)
            .updateDate(UPDATED_UPDATE_DATE)
            .dateEmission(UPDATED_DATE_EMISSION)
            .dateReception(UPDATED_DATE_RECEPTION)
            .typeStructureId(UPDATED_TYPE_STRUCTURE_ID)
            .regionId(UPDATED_REGION_ID)
            .departementId(UPDATED_DEPARTEMENT_ID)
            .communeId(UPDATED_COMMUNE_ID)
            .codeDistrict(UPDATED_CODE_DISTRICT)
            .idUserInterventionDistrict(UPDATED_ID_USER_INTERVENTION_DISTRICT)
            .dateInterventionDistrict(UPDATED_DATE_INTERVENTION_DISTRICT);
        FactureGlobaleDTO factureGlobaleDTO = factureGlobaleMapper.toDto(updatedFactureGlobale);

        restFactureGlobaleMockMvc.perform(put("/api/facture-globales")
            .contentType(MediaType.APPLICATION_JSON)
            .content(TestUtil.convertObjectToJsonBytes(factureGlobaleDTO)))
            .andExpect(status().isOk());

        // Validate the FactureGlobale in the database
        List<FactureGlobale> factureGlobaleList = factureGlobaleRepository.findAll();
        assertThat(factureGlobaleList).hasSize(databaseSizeBeforeUpdate);
        FactureGlobale testFactureGlobale = factureGlobaleList.get(factureGlobaleList.size() - 1);
        assertThat(testFactureGlobale.getCode()).isEqualTo(UPDATED_CODE);
        assertThat(testFactureGlobale.getNumero()).isEqualTo(UPDATED_NUMERO);
        assertThat(testFactureGlobale.getInsertUserId()).isEqualTo(UPDATED_INSERT_USER_ID);
        assertThat(testFactureGlobale.getUpdateUserId()).isEqualTo(UPDATED_UPDATE_USER_ID);
        assertThat(testFactureGlobale.getVersion()).isEqualTo(UPDATED_VERSION);
        assertThat(testFactureGlobale.getMontant()).isEqualTo(UPDATED_MONTANT);
        assertThat(testFactureGlobale.getDateDebut()).isEqualTo(UPDATED_DATE_DEBUT);
        assertThat(testFactureGlobale.getDateFin()).isEqualTo(UPDATED_DATE_FIN);
        assertThat(testFactureGlobale.getPrestataireId()).isEqualTo(UPDATED_PRESTATAIRE_ID);
        assertThat(testFactureGlobale.getAssureurId()).isEqualTo(UPDATED_ASSUREUR_ID);
        assertThat(testFactureGlobale.getNbrFacturesIndiv()).isEqualTo(UPDATED_NBR_FACTURES_INDIV);
        assertThat(testFactureGlobale.getDescription()).isEqualTo(UPDATED_DESCRIPTION);
        assertThat(testFactureGlobale.getEtat()).isEqualTo(UPDATED_ETAT);
        assertThat(testFactureGlobale.getNbrPatient()).isEqualTo(UPDATED_NBR_PATIENT);
        assertThat(testFactureGlobale.getTiersPayant()).isEqualTo(UPDATED_TIERS_PAYANT);
        assertThat(testFactureGlobale.getTicketModerateur()).isEqualTo(UPDATED_TICKET_MODERATEUR);
        assertThat(testFactureGlobale.getTypeBeneficiaireId()).isEqualTo(UPDATED_TYPE_BENEFICIAIRE_ID);
        assertThat(testFactureGlobale.getInsertDate()).isEqualTo(UPDATED_INSERT_DATE);
        assertThat(testFactureGlobale.getUpdateDate()).isEqualTo(UPDATED_UPDATE_DATE);
        assertThat(testFactureGlobale.getDateEmission()).isEqualTo(UPDATED_DATE_EMISSION);
        assertThat(testFactureGlobale.getDateReception()).isEqualTo(UPDATED_DATE_RECEPTION);
        assertThat(testFactureGlobale.getTypeStructureId()).isEqualTo(UPDATED_TYPE_STRUCTURE_ID);
        assertThat(testFactureGlobale.getRegionId()).isEqualTo(UPDATED_REGION_ID);
        assertThat(testFactureGlobale.getDepartementId()).isEqualTo(UPDATED_DEPARTEMENT_ID);
        assertThat(testFactureGlobale.getCommuneId()).isEqualTo(UPDATED_COMMUNE_ID);
        assertThat(testFactureGlobale.getCodeDistrict()).isEqualTo(UPDATED_CODE_DISTRICT);
        assertThat(testFactureGlobale.getIdUserInterventionDistrict()).isEqualTo(UPDATED_ID_USER_INTERVENTION_DISTRICT);
        assertThat(testFactureGlobale.getDateInterventionDistrict()).isEqualTo(UPDATED_DATE_INTERVENTION_DISTRICT);
    }

    @Test
    @Transactional
    public void updateNonExistingFactureGlobale() throws Exception {
        int databaseSizeBeforeUpdate = factureGlobaleRepository.findAll().size();

        // Create the FactureGlobale
        FactureGlobaleDTO factureGlobaleDTO = factureGlobaleMapper.toDto(factureGlobale);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restFactureGlobaleMockMvc.perform(put("/api/facture-globales")
            .contentType(MediaType.APPLICATION_JSON)
            .content(TestUtil.convertObjectToJsonBytes(factureGlobaleDTO)))
            .andExpect(status().isBadRequest());

        // Validate the FactureGlobale in the database
        List<FactureGlobale> factureGlobaleList = factureGlobaleRepository.findAll();
        assertThat(factureGlobaleList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    public void deleteFactureGlobale() throws Exception {
        // Initialize the database
        factureGlobaleRepository.saveAndFlush(factureGlobale);

        int databaseSizeBeforeDelete = factureGlobaleRepository.findAll().size();

        // Delete the factureGlobale
        restFactureGlobaleMockMvc.perform(delete("/api/facture-globales/{id}", factureGlobale.getId())
            .accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        List<FactureGlobale> factureGlobaleList = factureGlobaleRepository.findAll();
        assertThat(factureGlobaleList).hasSize(databaseSizeBeforeDelete - 1);
    }
}
