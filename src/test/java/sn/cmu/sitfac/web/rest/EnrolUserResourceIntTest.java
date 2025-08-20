package sn.cmu.sitfac.web.rest;

import sn.cmu.sitfac.SitfacApp;

import sn.cmu.sitfac.domain.EnrolUser;
import sn.cmu.sitfac.repository.EnrolUserRepository;
import sn.cmu.sitfac.service.ClientService;
import sn.cmu.sitfac.service.EnrolUserService;
import sn.cmu.sitfac.service.dto.EnrolUserDTO;
import sn.cmu.sitfac.service.mapper.EnrolUserMapper;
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
 * Test class for the EnrolUserResource REST controller.
 *
 * @see EnrolUserResource
 */
@RunWith(SpringRunner.class)
@SpringBootTest(classes = SitfacApp.class)
public class EnrolUserResourceIntTest {

    private static final String DEFAULT_NUMERO_ENROLEMENT = "AAAAAAAAAA";
    private static final String UPDATED_NUMERO_ENROLEMENT = "BBBBBBBBBB";

    private static final LocalDate DEFAULT_DATE_ENROLEMENT = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_DATE_ENROLEMENT = LocalDate.now(ZoneId.systemDefault());

    private static final Long DEFAULT_USER_ENROLEMENT_ID = 1L;
    private static final Long UPDATED_USER_ENROLEMENT_ID = 2L;

    private static final Long DEFAULT_STRUCTURE_ID = 1L;
    private static final Long UPDATED_STRUCTURE_ID = 2L;

    private static final String DEFAULT_NUMERO_LECTEUR_CARTE = "AAAAAAAAAA";
    private static final String UPDATED_NUMERO_LECTEUR_CARTE = "BBBBBBBBBB";

    private static final String DEFAULT_NUMERO_LECTEUR_EMPREINTE = "AAAAAAAAAA";
    private static final String UPDATED_NUMERO_LECTEUR_EMPREINTE = "BBBBBBBBBB";

    private static final String DEFAULT_MODE_LECTURE = "AAAAAAAAAA";
    private static final String UPDATED_MODE_LECTURE = "BBBBBBBBBB";

    private static final String DEFAULT_MODE_IDENTIFICATION = "AAAAAAAAAA";
    private static final String UPDATED_MODE_IDENTIFICATION = "BBBBBBBBBB";

    private static final String DEFAULT_TYPE_PIECE = "AAAAAAAAAA";
    private static final String UPDATED_TYPE_PIECE = "BBBBBBBBBB";

    private static final String DEFAULT_NUMERO_PIECE = "AAAAAAAAAA";
    private static final String UPDATED_NUMERO_PIECE = "BBBBBBBBBB";

    private static final String DEFAULT_DATA_OBJECT = "AAAAAAAAAA";
    private static final String UPDATED_DATA_OBJECT = "BBBBBBBBBB";

    private static final String DEFAULT_ETAT = "AAAAAAAAAA";
    private static final String UPDATED_ETAT = "BBBBBBBBBB";

    private static final String DEFAULT_LOGIN = "AAAAAAAAAA";
    private static final String UPDATED_LOGIN = "BBBBBBBBBB";

    private static final String DEFAULT_PRENOM = "AAAAAAAAAA";
    private static final String UPDATED_PRENOM = "BBBBBBBBBB";

    private static final String DEFAULT_NOM = "AAAAAAAAAA";
    private static final String UPDATED_NOM = "BBBBBBBBBB";

    private static final String DEFAULT_ADRESSE = "AAAAAAAAAA";
    private static final String UPDATED_ADRESSE = "BBBBBBBBBB";

    private static final LocalDate DEFAULT_DATE_EXPIRATION = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_DATE_EXPIRATION = LocalDate.now(ZoneId.systemDefault());

    private static final LocalDate DEFAULT_DATE_DELIVRANCE = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_DATE_DELIVRANCE = LocalDate.now(ZoneId.systemDefault());

    private static final LocalDate DEFAULT_DATE_NAISSANCE = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_DATE_NAISSANCE = LocalDate.now(ZoneId.systemDefault());

    private static final String DEFAULT_GENRE = "AAAAAAAAAA";
    private static final String UPDATED_GENRE = "BBBBBBBBBB";

    @Autowired
    private EnrolUserRepository enrolUserRepository;

    @Autowired
    private EnrolUserMapper enrolUserMapper;

    @Autowired
    private EnrolUserService enrolUserService;
    
    @Autowired
    private ClientService clientService;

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

    private MockMvc restEnrolUserMockMvc;

    private EnrolUser enrolUser;

    @Before
    public void setup() {
        MockitoAnnotations.initMocks(this);
        final EnrolUserResource enrolUserResource = new EnrolUserResource(enrolUserService,clientService);
        this.restEnrolUserMockMvc = MockMvcBuilders.standaloneSetup(enrolUserResource)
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
    public static EnrolUser createEntity(EntityManager em) {
        EnrolUser enrolUser = new EnrolUser()
            .numeroEnrolement(DEFAULT_NUMERO_ENROLEMENT)
            .dateEnrolement(DEFAULT_DATE_ENROLEMENT)
            .userEnrolementId(DEFAULT_USER_ENROLEMENT_ID)
            .structureId(DEFAULT_STRUCTURE_ID)
            .numeroLecteurCarte(DEFAULT_NUMERO_LECTEUR_CARTE)
            .numeroLecteurEmpreinte(DEFAULT_NUMERO_LECTEUR_EMPREINTE)
            .modeLecture(DEFAULT_MODE_LECTURE)
            .modeIdentification(DEFAULT_MODE_IDENTIFICATION)
            .typePiece(DEFAULT_TYPE_PIECE)
            .numeroPiece(DEFAULT_NUMERO_PIECE)
            .dataObject(DEFAULT_DATA_OBJECT)
            .etat(DEFAULT_ETAT)
            .login(DEFAULT_LOGIN)
            .prenom(DEFAULT_PRENOM)
            .nom(DEFAULT_NOM)
            .adresse(DEFAULT_ADRESSE)
            .dateExpiration(DEFAULT_DATE_EXPIRATION)
            .dateDelivrance(DEFAULT_DATE_DELIVRANCE)
            .dateNaissance(DEFAULT_DATE_NAISSANCE)
            .genre(DEFAULT_GENRE);
        return enrolUser;
    }

    @Before
    public void initTest() {
        enrolUser = createEntity(em);
    }

    @Test
    @Transactional
    public void createEnrolUser() throws Exception {
        int databaseSizeBeforeCreate = enrolUserRepository.findAll().size();

        // Create the EnrolUser
        EnrolUserDTO enrolUserDTO = enrolUserMapper.toDto(enrolUser);
        restEnrolUserMockMvc.perform(post("/api/enrol-users")
            .contentType(TestUtil.APPLICATION_JSON_UTF8)
            .content(TestUtil.convertObjectToJsonBytes(enrolUserDTO)))
            .andExpect(status().isCreated());

        // Validate the EnrolUser in the database
        List<EnrolUser> enrolUserList = enrolUserRepository.findAll();
        assertThat(enrolUserList).hasSize(databaseSizeBeforeCreate + 1);
        EnrolUser testEnrolUser = enrolUserList.get(enrolUserList.size() - 1);
        assertThat(testEnrolUser.getNumeroEnrolement()).isEqualTo(DEFAULT_NUMERO_ENROLEMENT);
        assertThat(testEnrolUser.getDateEnrolement()).isEqualTo(DEFAULT_DATE_ENROLEMENT);
        assertThat(testEnrolUser.getUserEnrolementId()).isEqualTo(DEFAULT_USER_ENROLEMENT_ID);
        assertThat(testEnrolUser.getStructureId()).isEqualTo(DEFAULT_STRUCTURE_ID);
        assertThat(testEnrolUser.getNumeroLecteurCarte()).isEqualTo(DEFAULT_NUMERO_LECTEUR_CARTE);
        assertThat(testEnrolUser.getNumeroLecteurEmpreinte()).isEqualTo(DEFAULT_NUMERO_LECTEUR_EMPREINTE);
        assertThat(testEnrolUser.getModeLecture()).isEqualTo(DEFAULT_MODE_LECTURE);
        assertThat(testEnrolUser.getModeIdentification()).isEqualTo(DEFAULT_MODE_IDENTIFICATION);
        assertThat(testEnrolUser.getTypePiece()).isEqualTo(DEFAULT_TYPE_PIECE);
        assertThat(testEnrolUser.getNumeroPiece()).isEqualTo(DEFAULT_NUMERO_PIECE);
        assertThat(testEnrolUser.getDataObject()).isEqualTo(DEFAULT_DATA_OBJECT);
        assertThat(testEnrolUser.getEtat()).isEqualTo(DEFAULT_ETAT);
        assertThat(testEnrolUser.getLogin()).isEqualTo(DEFAULT_LOGIN);
        assertThat(testEnrolUser.getPrenom()).isEqualTo(DEFAULT_PRENOM);
        assertThat(testEnrolUser.getNom()).isEqualTo(DEFAULT_NOM);
        assertThat(testEnrolUser.getAdresse()).isEqualTo(DEFAULT_ADRESSE);
        assertThat(testEnrolUser.getDateExpiration()).isEqualTo(DEFAULT_DATE_EXPIRATION);
        assertThat(testEnrolUser.getDateDelivrance()).isEqualTo(DEFAULT_DATE_DELIVRANCE);
        assertThat(testEnrolUser.getDateNaissance()).isEqualTo(DEFAULT_DATE_NAISSANCE);
        assertThat(testEnrolUser.getGenre()).isEqualTo(DEFAULT_GENRE);
    }

    @Test
    @Transactional
    public void createEnrolUserWithExistingId() throws Exception {
        int databaseSizeBeforeCreate = enrolUserRepository.findAll().size();

        // Create the EnrolUser with an existing ID
        enrolUser.setId(1L);
        EnrolUserDTO enrolUserDTO = enrolUserMapper.toDto(enrolUser);

        // An entity with an existing ID cannot be created, so this API call must fail
        restEnrolUserMockMvc.perform(post("/api/enrol-users")
            .contentType(TestUtil.APPLICATION_JSON_UTF8)
            .content(TestUtil.convertObjectToJsonBytes(enrolUserDTO)))
            .andExpect(status().isBadRequest());

        // Validate the EnrolUser in the database
        List<EnrolUser> enrolUserList = enrolUserRepository.findAll();
        assertThat(enrolUserList).hasSize(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    public void getAllEnrolUsers() throws Exception {
        // Initialize the database
        enrolUserRepository.saveAndFlush(enrolUser);

        // Get all the enrolUserList
        restEnrolUserMockMvc.perform(get("/api/enrol-users?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_UTF8_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(enrolUser.getId().intValue())))
            .andExpect(jsonPath("$.[*].numeroEnrolement").value(hasItem(DEFAULT_NUMERO_ENROLEMENT.toString())))
            .andExpect(jsonPath("$.[*].dateEnrolement").value(hasItem(DEFAULT_DATE_ENROLEMENT.toString())))
            .andExpect(jsonPath("$.[*].userEnrolementId").value(hasItem(DEFAULT_USER_ENROLEMENT_ID.intValue())))
            .andExpect(jsonPath("$.[*].structureId").value(hasItem(DEFAULT_STRUCTURE_ID.intValue())))
            .andExpect(jsonPath("$.[*].numeroLecteurCarte").value(hasItem(DEFAULT_NUMERO_LECTEUR_CARTE.toString())))
            .andExpect(jsonPath("$.[*].numeroLecteurEmpreinte").value(hasItem(DEFAULT_NUMERO_LECTEUR_EMPREINTE.toString())))
            .andExpect(jsonPath("$.[*].modeLecture").value(hasItem(DEFAULT_MODE_LECTURE.toString())))
            .andExpect(jsonPath("$.[*].modeIdentification").value(hasItem(DEFAULT_MODE_IDENTIFICATION.toString())))
            .andExpect(jsonPath("$.[*].typePiece").value(hasItem(DEFAULT_TYPE_PIECE.toString())))
            .andExpect(jsonPath("$.[*].numeroPiece").value(hasItem(DEFAULT_NUMERO_PIECE.toString())))
            .andExpect(jsonPath("$.[*].dataObject").value(hasItem(DEFAULT_DATA_OBJECT.toString())))
            .andExpect(jsonPath("$.[*].etat").value(hasItem(DEFAULT_ETAT.toString())))
            .andExpect(jsonPath("$.[*].login").value(hasItem(DEFAULT_LOGIN.toString())))
            .andExpect(jsonPath("$.[*].prenom").value(hasItem(DEFAULT_PRENOM.toString())))
            .andExpect(jsonPath("$.[*].nom").value(hasItem(DEFAULT_NOM.toString())))
            .andExpect(jsonPath("$.[*].adresse").value(hasItem(DEFAULT_ADRESSE.toString())))
            .andExpect(jsonPath("$.[*].dateExpiration").value(hasItem(DEFAULT_DATE_EXPIRATION.toString())))
            .andExpect(jsonPath("$.[*].dateDelivrance").value(hasItem(DEFAULT_DATE_DELIVRANCE.toString())))
            .andExpect(jsonPath("$.[*].dateNaissance").value(hasItem(DEFAULT_DATE_NAISSANCE.toString())))
            .andExpect(jsonPath("$.[*].genre").value(hasItem(DEFAULT_GENRE.toString())));
    }
    
    @Test
    @Transactional
    public void getEnrolUser() throws Exception {
        // Initialize the database
        enrolUserRepository.saveAndFlush(enrolUser);

        // Get the enrolUser
        restEnrolUserMockMvc.perform(get("/api/enrol-users/{id}", enrolUser.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_UTF8_VALUE))
            .andExpect(jsonPath("$.id").value(enrolUser.getId().intValue()))
            .andExpect(jsonPath("$.numeroEnrolement").value(DEFAULT_NUMERO_ENROLEMENT.toString()))
            .andExpect(jsonPath("$.dateEnrolement").value(DEFAULT_DATE_ENROLEMENT.toString()))
            .andExpect(jsonPath("$.userEnrolementId").value(DEFAULT_USER_ENROLEMENT_ID.intValue()))
            .andExpect(jsonPath("$.structureId").value(DEFAULT_STRUCTURE_ID.intValue()))
            .andExpect(jsonPath("$.numeroLecteurCarte").value(DEFAULT_NUMERO_LECTEUR_CARTE.toString()))
            .andExpect(jsonPath("$.numeroLecteurEmpreinte").value(DEFAULT_NUMERO_LECTEUR_EMPREINTE.toString()))
            .andExpect(jsonPath("$.modeLecture").value(DEFAULT_MODE_LECTURE.toString()))
            .andExpect(jsonPath("$.modeIdentification").value(DEFAULT_MODE_IDENTIFICATION.toString()))
            .andExpect(jsonPath("$.typePiece").value(DEFAULT_TYPE_PIECE.toString()))
            .andExpect(jsonPath("$.numeroPiece").value(DEFAULT_NUMERO_PIECE.toString()))
            .andExpect(jsonPath("$.dataObject").value(DEFAULT_DATA_OBJECT.toString()))
            .andExpect(jsonPath("$.etat").value(DEFAULT_ETAT.toString()))
            .andExpect(jsonPath("$.login").value(DEFAULT_LOGIN.toString()))
            .andExpect(jsonPath("$.prenom").value(DEFAULT_PRENOM.toString()))
            .andExpect(jsonPath("$.nom").value(DEFAULT_NOM.toString()))
            .andExpect(jsonPath("$.adresse").value(DEFAULT_ADRESSE.toString()))
            .andExpect(jsonPath("$.dateExpiration").value(DEFAULT_DATE_EXPIRATION.toString()))
            .andExpect(jsonPath("$.dateDelivrance").value(DEFAULT_DATE_DELIVRANCE.toString()))
            .andExpect(jsonPath("$.dateNaissance").value(DEFAULT_DATE_NAISSANCE.toString()))
            .andExpect(jsonPath("$.genre").value(DEFAULT_GENRE.toString()));
    }

    @Test
    @Transactional
    public void getNonExistingEnrolUser() throws Exception {
        // Get the enrolUser
        restEnrolUserMockMvc.perform(get("/api/enrol-users/{id}", Long.MAX_VALUE))
            .andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    public void updateEnrolUser() throws Exception {
        // Initialize the database
        enrolUserRepository.saveAndFlush(enrolUser);

        int databaseSizeBeforeUpdate = enrolUserRepository.findAll().size();

        // Update the enrolUser
        EnrolUser updatedEnrolUser = enrolUserRepository.findById(enrolUser.getId()).get();
        // Disconnect from session so that the updates on updatedEnrolUser are not directly saved in db
        em.detach(updatedEnrolUser);
        updatedEnrolUser
            .numeroEnrolement(UPDATED_NUMERO_ENROLEMENT)
            .dateEnrolement(UPDATED_DATE_ENROLEMENT)
            .userEnrolementId(UPDATED_USER_ENROLEMENT_ID)
            .structureId(UPDATED_STRUCTURE_ID)
            .numeroLecteurCarte(UPDATED_NUMERO_LECTEUR_CARTE)
            .numeroLecteurEmpreinte(UPDATED_NUMERO_LECTEUR_EMPREINTE)
            .modeLecture(UPDATED_MODE_LECTURE)
            .modeIdentification(UPDATED_MODE_IDENTIFICATION)
            .typePiece(UPDATED_TYPE_PIECE)
            .numeroPiece(UPDATED_NUMERO_PIECE)
            .dataObject(UPDATED_DATA_OBJECT)
            .etat(UPDATED_ETAT)
            .login(UPDATED_LOGIN)
            .prenom(UPDATED_PRENOM)
            .nom(UPDATED_NOM)
            .adresse(UPDATED_ADRESSE)
            .dateExpiration(UPDATED_DATE_EXPIRATION)
            .dateDelivrance(UPDATED_DATE_DELIVRANCE)
            .dateNaissance(UPDATED_DATE_NAISSANCE)
            .genre(UPDATED_GENRE);
        EnrolUserDTO enrolUserDTO = enrolUserMapper.toDto(updatedEnrolUser);

        restEnrolUserMockMvc.perform(put("/api/enrol-users")
            .contentType(TestUtil.APPLICATION_JSON_UTF8)
            .content(TestUtil.convertObjectToJsonBytes(enrolUserDTO)))
            .andExpect(status().isOk());

        // Validate the EnrolUser in the database
        List<EnrolUser> enrolUserList = enrolUserRepository.findAll();
        assertThat(enrolUserList).hasSize(databaseSizeBeforeUpdate);
        EnrolUser testEnrolUser = enrolUserList.get(enrolUserList.size() - 1);
        assertThat(testEnrolUser.getNumeroEnrolement()).isEqualTo(UPDATED_NUMERO_ENROLEMENT);
        assertThat(testEnrolUser.getDateEnrolement()).isEqualTo(UPDATED_DATE_ENROLEMENT);
        assertThat(testEnrolUser.getUserEnrolementId()).isEqualTo(UPDATED_USER_ENROLEMENT_ID);
        assertThat(testEnrolUser.getStructureId()).isEqualTo(UPDATED_STRUCTURE_ID);
        assertThat(testEnrolUser.getNumeroLecteurCarte()).isEqualTo(UPDATED_NUMERO_LECTEUR_CARTE);
        assertThat(testEnrolUser.getNumeroLecteurEmpreinte()).isEqualTo(UPDATED_NUMERO_LECTEUR_EMPREINTE);
        assertThat(testEnrolUser.getModeLecture()).isEqualTo(UPDATED_MODE_LECTURE);
        assertThat(testEnrolUser.getModeIdentification()).isEqualTo(UPDATED_MODE_IDENTIFICATION);
        assertThat(testEnrolUser.getTypePiece()).isEqualTo(UPDATED_TYPE_PIECE);
        assertThat(testEnrolUser.getNumeroPiece()).isEqualTo(UPDATED_NUMERO_PIECE);
        assertThat(testEnrolUser.getDataObject()).isEqualTo(UPDATED_DATA_OBJECT);
        assertThat(testEnrolUser.getEtat()).isEqualTo(UPDATED_ETAT);
        assertThat(testEnrolUser.getLogin()).isEqualTo(UPDATED_LOGIN);
        assertThat(testEnrolUser.getPrenom()).isEqualTo(UPDATED_PRENOM);
        assertThat(testEnrolUser.getNom()).isEqualTo(UPDATED_NOM);
        assertThat(testEnrolUser.getAdresse()).isEqualTo(UPDATED_ADRESSE);
        assertThat(testEnrolUser.getDateExpiration()).isEqualTo(UPDATED_DATE_EXPIRATION);
        assertThat(testEnrolUser.getDateDelivrance()).isEqualTo(UPDATED_DATE_DELIVRANCE);
        assertThat(testEnrolUser.getDateNaissance()).isEqualTo(UPDATED_DATE_NAISSANCE);
        assertThat(testEnrolUser.getGenre()).isEqualTo(UPDATED_GENRE);
    }

    @Test
    @Transactional
    public void updateNonExistingEnrolUser() throws Exception {
        int databaseSizeBeforeUpdate = enrolUserRepository.findAll().size();

        // Create the EnrolUser
        EnrolUserDTO enrolUserDTO = enrolUserMapper.toDto(enrolUser);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restEnrolUserMockMvc.perform(put("/api/enrol-users")
            .contentType(TestUtil.APPLICATION_JSON_UTF8)
            .content(TestUtil.convertObjectToJsonBytes(enrolUserDTO)))
            .andExpect(status().isBadRequest());

        // Validate the EnrolUser in the database
        List<EnrolUser> enrolUserList = enrolUserRepository.findAll();
        assertThat(enrolUserList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    public void deleteEnrolUser() throws Exception {
        // Initialize the database
        enrolUserRepository.saveAndFlush(enrolUser);

        int databaseSizeBeforeDelete = enrolUserRepository.findAll().size();

        // Delete the enrolUser
        restEnrolUserMockMvc.perform(delete("/api/enrol-users/{id}", enrolUser.getId())
            .accept(TestUtil.APPLICATION_JSON_UTF8))
            .andExpect(status().isOk());

        // Validate the database is empty
        List<EnrolUser> enrolUserList = enrolUserRepository.findAll();
        assertThat(enrolUserList).hasSize(databaseSizeBeforeDelete - 1);
    }

    @Test
    @Transactional
    public void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(EnrolUser.class);
        EnrolUser enrolUser1 = new EnrolUser();
        enrolUser1.setId(1L);
        EnrolUser enrolUser2 = new EnrolUser();
        enrolUser2.setId(enrolUser1.getId());
        assertThat(enrolUser1).isEqualTo(enrolUser2);
        enrolUser2.setId(2L);
        assertThat(enrolUser1).isNotEqualTo(enrolUser2);
        enrolUser1.setId(null);
        assertThat(enrolUser1).isNotEqualTo(enrolUser2);
    }

    @Test
    @Transactional
    public void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(EnrolUserDTO.class);
        EnrolUserDTO enrolUserDTO1 = new EnrolUserDTO();
        enrolUserDTO1.setId(1L);
        EnrolUserDTO enrolUserDTO2 = new EnrolUserDTO();
        assertThat(enrolUserDTO1).isNotEqualTo(enrolUserDTO2);
        enrolUserDTO2.setId(enrolUserDTO1.getId());
        assertThat(enrolUserDTO1).isEqualTo(enrolUserDTO2);
        enrolUserDTO2.setId(2L);
        assertThat(enrolUserDTO1).isNotEqualTo(enrolUserDTO2);
        enrolUserDTO1.setId(null);
        assertThat(enrolUserDTO1).isNotEqualTo(enrolUserDTO2);
    }

    @Test
    @Transactional
    public void testEntityFromId() {
        assertThat(enrolUserMapper.fromId(42L).getId()).isEqualTo(42);
        assertThat(enrolUserMapper.fromId(null)).isNull();
    }
}
