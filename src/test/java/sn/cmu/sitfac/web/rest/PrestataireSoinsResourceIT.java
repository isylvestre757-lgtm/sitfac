package sn.cmu.sitfac.web.rest;

import sn.cmu.sitfac.SitfacApp;
import sn.cmu.sitfac.domain.PrestataireSoins;
import sn.cmu.sitfac.repository.PrestataireSoinsRepository;
import sn.cmu.sitfac.service.PrestataireSoinsService;
import sn.cmu.sitfac.service.dto.PrestataireSoinsDTO;
import sn.cmu.sitfac.service.mapper.PrestataireSoinsMapper;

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

import sn.cmu.sitfac.domain.enumeration.Sexe;
import sn.cmu.sitfac.domain.enumeration.TypePiece;
import sn.cmu.sitfac.domain.enumeration.EtatPrestataireSoins;
/**
 * Integration tests for the {@link PrestataireSoinsResource} REST controller.
 */
@SpringBootTest(classes = SitfacApp.class)
@AutoConfigureMockMvc
@WithMockUser
public class PrestataireSoinsResourceIT {

    private static final String DEFAULT_NOM = "AAAAAAAAAA";
    private static final String UPDATED_NOM = "BBBBBBBBBB";

    private static final String DEFAULT_PRENOM = "AAAAAAAAAA";
    private static final String UPDATED_PRENOM = "BBBBBBBBBB";

    private static final Sexe DEFAULT_SEXE = Sexe.MASCULIN;
    private static final Sexe UPDATED_SEXE = Sexe.FEMININ;

    private static final String DEFAULT_ADRESSE = "AAAAAAAAAA";
    private static final String UPDATED_ADRESSE = "BBBBBBBBBB";

    private static final String DEFAULT_TELEPHONE = "AAAAAAAAAA";
    private static final String UPDATED_TELEPHONE = "BBBBBBBBBB";

    private static final LocalDate DEFAULT_DATE_NAISSANCE = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_DATE_NAISSANCE = LocalDate.now(ZoneId.systemDefault());

    private static final String DEFAULT_EMAIL = "AAAAAAAAAA";
    private static final String UPDATED_EMAIL = "BBBBBBBBBB";

    private static final TypePiece DEFAULT_TYPE_PIECE = TypePiece.CNI;
    private static final TypePiece UPDATED_TYPE_PIECE = TypePiece.PASSEPORT;

    private static final String DEFAULT_PIECE = "AAAAAAAAAA";
    private static final String UPDATED_PIECE = "BBBBBBBBBB";

    private static final EtatPrestataireSoins DEFAULT_ETAT = EtatPrestataireSoins.ACTIF;
    private static final EtatPrestataireSoins UPDATED_ETAT = EtatPrestataireSoins.DESACTIF;

    private static final Instant DEFAULT_DATE_CREATION = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_DATE_CREATION = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final Long DEFAULT_ID_USER_INSERT = 1L;
    private static final Long UPDATED_ID_USER_INSERT = 2L;

    private static final Instant DEFAULT_DATE_LAST_UPDATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_DATE_LAST_UPDATE = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final Long DEFAULT_ID_LAST_USER_UPDATE = 1L;
    private static final Long UPDATED_ID_LAST_USER_UPDATE = 2L;

    private static final Long DEFAULT_SPECIALITE_ID = 1L;
    private static final Long UPDATED_SPECIALITE_ID = 2L;

    private static final String DEFAULT_SPECIALITE = "AAAAAAAAAA";
    private static final String UPDATED_SPECIALITE = "BBBBBBBBBB";

    @Autowired
    private PrestataireSoinsRepository prestataireSoinsRepository;

    @Autowired
    private PrestataireSoinsMapper prestataireSoinsMapper;

    @Autowired
    private PrestataireSoinsService prestataireSoinsService;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restPrestataireSoinsMockMvc;

    private PrestataireSoins prestataireSoins;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static PrestataireSoins createEntity(EntityManager em) {
        PrestataireSoins prestataireSoins = new PrestataireSoins()
            .nom(DEFAULT_NOM)
            .prenom(DEFAULT_PRENOM)
            .sexe(DEFAULT_SEXE)
            .adresse(DEFAULT_ADRESSE)
            .telephone(DEFAULT_TELEPHONE)
            .dateNaissance(DEFAULT_DATE_NAISSANCE)
            .email(DEFAULT_EMAIL)
            .typePiece(DEFAULT_TYPE_PIECE)
            .piece(DEFAULT_PIECE)
            .etat(DEFAULT_ETAT)
            .dateCreation(DEFAULT_DATE_CREATION)
            .idUserInsert(DEFAULT_ID_USER_INSERT)
            .dateLastUpdate(DEFAULT_DATE_LAST_UPDATE)
            .idLastUserUpdate(DEFAULT_ID_LAST_USER_UPDATE)
            .specialiteId(DEFAULT_SPECIALITE_ID)
            .specialite(DEFAULT_SPECIALITE);
        return prestataireSoins;
    }
    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static PrestataireSoins createUpdatedEntity(EntityManager em) {
        PrestataireSoins prestataireSoins = new PrestataireSoins()
            .nom(UPDATED_NOM)
            .prenom(UPDATED_PRENOM)
            .sexe(UPDATED_SEXE)
            .adresse(UPDATED_ADRESSE)
            .telephone(UPDATED_TELEPHONE)
            .dateNaissance(UPDATED_DATE_NAISSANCE)
            .email(UPDATED_EMAIL)
            .typePiece(UPDATED_TYPE_PIECE)
            .piece(UPDATED_PIECE)
            .etat(UPDATED_ETAT)
            .dateCreation(UPDATED_DATE_CREATION)
            .idUserInsert(UPDATED_ID_USER_INSERT)
            .dateLastUpdate(UPDATED_DATE_LAST_UPDATE)
            .idLastUserUpdate(UPDATED_ID_LAST_USER_UPDATE)
            .specialiteId(UPDATED_SPECIALITE_ID)
            .specialite(UPDATED_SPECIALITE);
        return prestataireSoins;
    }

    @Before
    public void initTest() {
        prestataireSoins = createEntity(em);
    }

    @Test
    @Transactional
    public void createPrestataireSoins() throws Exception {
        int databaseSizeBeforeCreate = prestataireSoinsRepository.findAll().size();
        // Create the PrestataireSoins
        PrestataireSoinsDTO prestataireSoinsDTO = prestataireSoinsMapper.toDto(prestataireSoins);
        restPrestataireSoinsMockMvc.perform(post("/api/prestataire-soins")
            .contentType(MediaType.APPLICATION_JSON)
            .content(TestUtil.convertObjectToJsonBytes(prestataireSoinsDTO)))
            .andExpect(status().isCreated());

        // Validate the PrestataireSoins in the database
        List<PrestataireSoins> prestataireSoinsList = prestataireSoinsRepository.findAll();
        assertThat(prestataireSoinsList).hasSize(databaseSizeBeforeCreate + 1);
        PrestataireSoins testPrestataireSoins = prestataireSoinsList.get(prestataireSoinsList.size() - 1);
        assertThat(testPrestataireSoins.getNom()).isEqualTo(DEFAULT_NOM);
        assertThat(testPrestataireSoins.getPrenom()).isEqualTo(DEFAULT_PRENOM);
        assertThat(testPrestataireSoins.getSexe()).isEqualTo(DEFAULT_SEXE);
        assertThat(testPrestataireSoins.getAdresse()).isEqualTo(DEFAULT_ADRESSE);
        assertThat(testPrestataireSoins.getTelephone()).isEqualTo(DEFAULT_TELEPHONE);
        assertThat(testPrestataireSoins.getDateNaissance()).isEqualTo(DEFAULT_DATE_NAISSANCE);
        assertThat(testPrestataireSoins.getEmail()).isEqualTo(DEFAULT_EMAIL);
        assertThat(testPrestataireSoins.getTypePiece()).isEqualTo(DEFAULT_TYPE_PIECE);
        assertThat(testPrestataireSoins.getPiece()).isEqualTo(DEFAULT_PIECE);
        assertThat(testPrestataireSoins.getEtat()).isEqualTo(DEFAULT_ETAT);
        assertThat(testPrestataireSoins.getDateCreation()).isEqualTo(DEFAULT_DATE_CREATION);
        assertThat(testPrestataireSoins.getIdUserInsert()).isEqualTo(DEFAULT_ID_USER_INSERT);
        assertThat(testPrestataireSoins.getDateLastUpdate()).isEqualTo(DEFAULT_DATE_LAST_UPDATE);
        assertThat(testPrestataireSoins.getIdLastUserUpdate()).isEqualTo(DEFAULT_ID_LAST_USER_UPDATE);
        assertThat(testPrestataireSoins.getSpecialiteId()).isEqualTo(DEFAULT_SPECIALITE_ID);
        assertThat(testPrestataireSoins.getSpecialite()).isEqualTo(DEFAULT_SPECIALITE);
    }

    @Test
    @Transactional
    public void createPrestataireSoinsWithExistingId() throws Exception {
        int databaseSizeBeforeCreate = prestataireSoinsRepository.findAll().size();

        // Create the PrestataireSoins with an existing ID
        prestataireSoins.setId(1L);
        PrestataireSoinsDTO prestataireSoinsDTO = prestataireSoinsMapper.toDto(prestataireSoins);

        // An entity with an existing ID cannot be created, so this API call must fail
        restPrestataireSoinsMockMvc.perform(post("/api/prestataire-soins")
            .contentType(MediaType.APPLICATION_JSON)
            .content(TestUtil.convertObjectToJsonBytes(prestataireSoinsDTO)))
            .andExpect(status().isBadRequest());

        // Validate the PrestataireSoins in the database
        List<PrestataireSoins> prestataireSoinsList = prestataireSoinsRepository.findAll();
        assertThat(prestataireSoinsList).hasSize(databaseSizeBeforeCreate);
    }


    @Test
    @Transactional
    public void getAllPrestataireSoins() throws Exception {
        // Initialize the database
        prestataireSoinsRepository.saveAndFlush(prestataireSoins);

        // Get all the prestataireSoinsList
        restPrestataireSoinsMockMvc.perform(get("/api/prestataire-soins?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(prestataireSoins.getId().intValue())))
            .andExpect(jsonPath("$.[*].nom").value(hasItem(DEFAULT_NOM)))
            .andExpect(jsonPath("$.[*].prenom").value(hasItem(DEFAULT_PRENOM)))
            .andExpect(jsonPath("$.[*].sexe").value(hasItem(DEFAULT_SEXE.toString())))
            .andExpect(jsonPath("$.[*].adresse").value(hasItem(DEFAULT_ADRESSE)))
            .andExpect(jsonPath("$.[*].telephone").value(hasItem(DEFAULT_TELEPHONE)))
            .andExpect(jsonPath("$.[*].dateNaissance").value(hasItem(DEFAULT_DATE_NAISSANCE.toString())))
            .andExpect(jsonPath("$.[*].email").value(hasItem(DEFAULT_EMAIL)))
            .andExpect(jsonPath("$.[*].typePiece").value(hasItem(DEFAULT_TYPE_PIECE.toString())))
            .andExpect(jsonPath("$.[*].piece").value(hasItem(DEFAULT_PIECE)))
            .andExpect(jsonPath("$.[*].etat").value(hasItem(DEFAULT_ETAT.toString())))
            .andExpect(jsonPath("$.[*].dateCreation").value(hasItem(DEFAULT_DATE_CREATION.toString())))
            .andExpect(jsonPath("$.[*].idUserInsert").value(hasItem(DEFAULT_ID_USER_INSERT.intValue())))
            .andExpect(jsonPath("$.[*].dateLastUpdate").value(hasItem(DEFAULT_DATE_LAST_UPDATE.toString())))
            .andExpect(jsonPath("$.[*].idLastUserUpdate").value(hasItem(DEFAULT_ID_LAST_USER_UPDATE.intValue())))
            .andExpect(jsonPath("$.[*].specialiteId").value(hasItem(DEFAULT_SPECIALITE_ID.intValue())))
            .andExpect(jsonPath("$.[*].specialite").value(hasItem(DEFAULT_SPECIALITE)));
    }
    
    @Test
    @Transactional
    public void getPrestataireSoins() throws Exception {
        // Initialize the database
        prestataireSoinsRepository.saveAndFlush(prestataireSoins);

        // Get the prestataireSoins
        restPrestataireSoinsMockMvc.perform(get("/api/prestataire-soins/{id}", prestataireSoins.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(prestataireSoins.getId().intValue()))
            .andExpect(jsonPath("$.nom").value(DEFAULT_NOM))
            .andExpect(jsonPath("$.prenom").value(DEFAULT_PRENOM))
            .andExpect(jsonPath("$.sexe").value(DEFAULT_SEXE.toString()))
            .andExpect(jsonPath("$.adresse").value(DEFAULT_ADRESSE))
            .andExpect(jsonPath("$.telephone").value(DEFAULT_TELEPHONE))
            .andExpect(jsonPath("$.dateNaissance").value(DEFAULT_DATE_NAISSANCE.toString()))
            .andExpect(jsonPath("$.email").value(DEFAULT_EMAIL))
            .andExpect(jsonPath("$.typePiece").value(DEFAULT_TYPE_PIECE.toString()))
            .andExpect(jsonPath("$.piece").value(DEFAULT_PIECE))
            .andExpect(jsonPath("$.etat").value(DEFAULT_ETAT.toString()))
            .andExpect(jsonPath("$.dateCreation").value(DEFAULT_DATE_CREATION.toString()))
            .andExpect(jsonPath("$.idUserInsert").value(DEFAULT_ID_USER_INSERT.intValue()))
            .andExpect(jsonPath("$.dateLastUpdate").value(DEFAULT_DATE_LAST_UPDATE.toString()))
            .andExpect(jsonPath("$.idLastUserUpdate").value(DEFAULT_ID_LAST_USER_UPDATE.intValue()))
            .andExpect(jsonPath("$.specialiteId").value(DEFAULT_SPECIALITE_ID.intValue()))
            .andExpect(jsonPath("$.specialite").value(DEFAULT_SPECIALITE));
    }
    @Test
    @Transactional
    public void getNonExistingPrestataireSoins() throws Exception {
        // Get the prestataireSoins
        restPrestataireSoinsMockMvc.perform(get("/api/prestataire-soins/{id}", Long.MAX_VALUE))
            .andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    public void updatePrestataireSoins() throws Exception {
        // Initialize the database
        prestataireSoinsRepository.saveAndFlush(prestataireSoins);

        int databaseSizeBeforeUpdate = prestataireSoinsRepository.findAll().size();

        // Update the prestataireSoins
        PrestataireSoins updatedPrestataireSoins = prestataireSoinsRepository.findById(prestataireSoins.getId()).get();
        // Disconnect from session so that the updates on updatedPrestataireSoins are not directly saved in db
        em.detach(updatedPrestataireSoins);
        updatedPrestataireSoins
            .nom(UPDATED_NOM)
            .prenom(UPDATED_PRENOM)
            .sexe(UPDATED_SEXE)
            .adresse(UPDATED_ADRESSE)
            .telephone(UPDATED_TELEPHONE)
            .dateNaissance(UPDATED_DATE_NAISSANCE)
            .email(UPDATED_EMAIL)
            .typePiece(UPDATED_TYPE_PIECE)
            .piece(UPDATED_PIECE)
            .etat(UPDATED_ETAT)
            .dateCreation(UPDATED_DATE_CREATION)
            .idUserInsert(UPDATED_ID_USER_INSERT)
            .dateLastUpdate(UPDATED_DATE_LAST_UPDATE)
            .idLastUserUpdate(UPDATED_ID_LAST_USER_UPDATE)
            .specialiteId(UPDATED_SPECIALITE_ID)
            .specialite(UPDATED_SPECIALITE);
        PrestataireSoinsDTO prestataireSoinsDTO = prestataireSoinsMapper.toDto(updatedPrestataireSoins);

        restPrestataireSoinsMockMvc.perform(put("/api/prestataire-soins")
            .contentType(MediaType.APPLICATION_JSON)
            .content(TestUtil.convertObjectToJsonBytes(prestataireSoinsDTO)))
            .andExpect(status().isOk());

        // Validate the PrestataireSoins in the database
        List<PrestataireSoins> prestataireSoinsList = prestataireSoinsRepository.findAll();
        assertThat(prestataireSoinsList).hasSize(databaseSizeBeforeUpdate);
        PrestataireSoins testPrestataireSoins = prestataireSoinsList.get(prestataireSoinsList.size() - 1);
        assertThat(testPrestataireSoins.getNom()).isEqualTo(UPDATED_NOM);
        assertThat(testPrestataireSoins.getPrenom()).isEqualTo(UPDATED_PRENOM);
        assertThat(testPrestataireSoins.getSexe()).isEqualTo(UPDATED_SEXE);
        assertThat(testPrestataireSoins.getAdresse()).isEqualTo(UPDATED_ADRESSE);
        assertThat(testPrestataireSoins.getTelephone()).isEqualTo(UPDATED_TELEPHONE);
        assertThat(testPrestataireSoins.getDateNaissance()).isEqualTo(UPDATED_DATE_NAISSANCE);
        assertThat(testPrestataireSoins.getEmail()).isEqualTo(UPDATED_EMAIL);
        assertThat(testPrestataireSoins.getTypePiece()).isEqualTo(UPDATED_TYPE_PIECE);
        assertThat(testPrestataireSoins.getPiece()).isEqualTo(UPDATED_PIECE);
        assertThat(testPrestataireSoins.getEtat()).isEqualTo(UPDATED_ETAT);
        assertThat(testPrestataireSoins.getDateCreation()).isEqualTo(UPDATED_DATE_CREATION);
        assertThat(testPrestataireSoins.getIdUserInsert()).isEqualTo(UPDATED_ID_USER_INSERT);
        assertThat(testPrestataireSoins.getDateLastUpdate()).isEqualTo(UPDATED_DATE_LAST_UPDATE);
        assertThat(testPrestataireSoins.getIdLastUserUpdate()).isEqualTo(UPDATED_ID_LAST_USER_UPDATE);
        assertThat(testPrestataireSoins.getSpecialiteId()).isEqualTo(UPDATED_SPECIALITE_ID);
        assertThat(testPrestataireSoins.getSpecialite()).isEqualTo(UPDATED_SPECIALITE);
    }

    @Test
    @Transactional
    public void updateNonExistingPrestataireSoins() throws Exception {
        int databaseSizeBeforeUpdate = prestataireSoinsRepository.findAll().size();

        // Create the PrestataireSoins
        PrestataireSoinsDTO prestataireSoinsDTO = prestataireSoinsMapper.toDto(prestataireSoins);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restPrestataireSoinsMockMvc.perform(put("/api/prestataire-soins")
            .contentType(MediaType.APPLICATION_JSON)
            .content(TestUtil.convertObjectToJsonBytes(prestataireSoinsDTO)))
            .andExpect(status().isBadRequest());

        // Validate the PrestataireSoins in the database
        List<PrestataireSoins> prestataireSoinsList = prestataireSoinsRepository.findAll();
        assertThat(prestataireSoinsList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    public void deletePrestataireSoins() throws Exception {
        // Initialize the database
        prestataireSoinsRepository.saveAndFlush(prestataireSoins);

        int databaseSizeBeforeDelete = prestataireSoinsRepository.findAll().size();

        // Delete the prestataireSoins
        restPrestataireSoinsMockMvc.perform(delete("/api/prestataire-soins/{id}", prestataireSoins.getId())
            .accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        List<PrestataireSoins> prestataireSoinsList = prestataireSoinsRepository.findAll();
        assertThat(prestataireSoinsList).hasSize(databaseSizeBeforeDelete - 1);
    }
}
