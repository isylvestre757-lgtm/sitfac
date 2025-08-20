package sn.cmu.sitfac.web.rest;

import sn.cmu.sitfac.SitfacApp;

import sn.cmu.sitfac.domain.Client;
import sn.cmu.sitfac.repository.ClientRepository;
import sn.cmu.sitfac.service.ClientService;
import sn.cmu.sitfac.service.dto.ClientDTO;
import sn.cmu.sitfac.service.mapper.ClientMapper;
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
import java.time.Instant;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.List;


import static sn.cmu.sitfac.web.rest.TestUtil.createFormattingConversionService;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import sn.cmu.sitfac.domain.enumeration.Genre;
import sn.cmu.sitfac.domain.enumeration.TypePiece;
/**
 * Test class for the ClientResource REST controller.
 *
 * @see ClientResource
 */
@RunWith(SpringRunner.class)
@SpringBootTest(classes = SitfacApp.class)
public class ClientResourceIntTest {

    private static final String DEFAULT_NOM = "AAAAAAAAAA";
    private static final String UPDATED_NOM = "BBBBBBBBBB";

    private static final String DEFAULT_PRENOM = "AAAAAAAAAA";
    private static final String UPDATED_PRENOM = "BBBBBBBBBB";

    private static final String DEFAULT_TELEPHONE = "AAAAAAAAAA";
    private static final String UPDATED_TELEPHONE = "BBBBBBBBBB";

    private static final String DEFAULT_EMAIL = "AAAAAAAAAA";
    private static final String UPDATED_EMAIL = "BBBBBBBBBB";

    private static final String DEFAULT_ADRESSE = "AAAAAAAAAA";
    private static final String UPDATED_ADRESSE = "BBBBBBBBBB";

    private static final String DEFAULT_PROFESSION = "AAAAAAAAAA";
    private static final String UPDATED_PROFESSION = "BBBBBBBBBB";

    private static final Long DEFAULT_PERSONNE_PHYSIQUE_ID = 1L;
    private static final Long UPDATED_PERSONNE_PHYSIQUE_ID = 2L;

    private static final Long DEFAULT_PRESTATAIRE_ID = 1L;
    private static final Long UPDATED_PRESTATAIRE_ID = 2L;

    private static final Long DEFAULT_TYPE_BENEFICIAIRE_ID = 1L;
    private static final Long UPDATED_TYPE_BENEFICIAIRE_ID = 2L;

    private static final Long DEFAULT_USER_ID_INSERT = 1L;
    private static final Long UPDATED_USER_ID_INSERT = 2L;

    private static final Instant DEFAULT_DATE_INSERT = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_DATE_INSERT = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final Long DEFAULT_USER_ID_UPDATE = 1L;
    private static final Long UPDATED_USER_ID_UPDATE = 2L;

    private static final Instant DEFAULT_LAST_DATE_UPDATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_LAST_DATE_UPDATE = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String DEFAULT_NUMERO = "AAAAAAAAAA";
    private static final String UPDATED_NUMERO = "BBBBBBBBBB";

    private static final Genre DEFAULT_GENRE = Genre.MASCULIN;
    private static final Genre UPDATED_GENRE = Genre.FEMININ;

    private static final LocalDate DEFAULT_DATE_NAISSANCE = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_DATE_NAISSANCE = LocalDate.now(ZoneId.systemDefault());

    private static final String DEFAULT_NOM_MERE = "AAAAAAAAAA";
    private static final String UPDATED_NOM_MERE = "BBBBBBBBBB";

    private static final String DEFAULT_PRENOM_MERE = "AAAAAAAAAA";
    private static final String UPDATED_PRENOM_MERE = "BBBBBBBBBB";

    private static final String DEFAULT_PRENOM_PERE = "AAAAAAAAAA";
    private static final String UPDATED_PRENOM_PERE = "BBBBBBBBBB";

    private static final String DEFAULT_CNI_PERE = "AAAAAAAAAA";
    private static final String UPDATED_CNI_PERE = "BBBBBBBBBB";

    private static final String DEFAULT_CNI_MERE = "AAAAAAAAAA";
    private static final String UPDATED_CNI_MERE = "BBBBBBBBBB";

    private static final String DEFAULT_PIECE = "AAAAAAAAAA";
    private static final String UPDATED_PIECE = "BBBBBBBBBB";

    private static final TypePiece DEFAULT_TYPE_PIECE = TypePiece.CNI;
    private static final TypePiece UPDATED_TYPE_PIECE = TypePiece.PASSEPORT;

    @Autowired
    private ClientRepository clientRepository;

    @Autowired
    private ClientMapper clientMapper;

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

    private MockMvc restClientMockMvc;

    private Client client;

    @Before
    public void setup() {
        MockitoAnnotations.initMocks(this);
        final ClientResource clientResource = new ClientResource(clientService);
        this.restClientMockMvc = MockMvcBuilders.standaloneSetup(clientResource)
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
    public static Client createEntity(EntityManager em) {
        Client client = new Client()
            .nom(DEFAULT_NOM)
            .prenom(DEFAULT_PRENOM)
            .telephone(DEFAULT_TELEPHONE)
            .email(DEFAULT_EMAIL)
            .adresse(DEFAULT_ADRESSE)
            .profession(DEFAULT_PROFESSION)
            .personnePhysiqueId(DEFAULT_PERSONNE_PHYSIQUE_ID)
            .prestataireId(DEFAULT_PRESTATAIRE_ID)
            .typeBeneficiaireId(DEFAULT_TYPE_BENEFICIAIRE_ID)
            .userIdInsert(DEFAULT_USER_ID_INSERT)
            .dateInsert(DEFAULT_DATE_INSERT)
            .userIdUpdate(DEFAULT_USER_ID_UPDATE)
            .lastDateUpdate(DEFAULT_LAST_DATE_UPDATE)
            .numero(DEFAULT_NUMERO)
            .genre(DEFAULT_GENRE)
            .dateNaissance(DEFAULT_DATE_NAISSANCE)
            .nomMere(DEFAULT_NOM_MERE)
            .prenomMere(DEFAULT_PRENOM_MERE)
            .prenomPere(DEFAULT_PRENOM_PERE)
            .cniPere(DEFAULT_CNI_PERE)
            .cniMere(DEFAULT_CNI_MERE)
            .piece(DEFAULT_PIECE)
            .typePiece(DEFAULT_TYPE_PIECE);
        return client;
    }

    @Before
    public void initTest() {
        client = createEntity(em);
    }

    @Test
    @Transactional
    public void createClient() throws Exception {
        int databaseSizeBeforeCreate = clientRepository.findAll().size();

        // Create the Client
        ClientDTO clientDTO = clientMapper.toDto(client);
        restClientMockMvc.perform(post("/api/clients")
            .contentType(TestUtil.APPLICATION_JSON_UTF8)
            .content(TestUtil.convertObjectToJsonBytes(clientDTO)))
            .andExpect(status().isCreated());

        // Validate the Client in the database
        List<Client> clientList = clientRepository.findAll();
        assertThat(clientList).hasSize(databaseSizeBeforeCreate + 1);
        Client testClient = clientList.get(clientList.size() - 1);
        assertThat(testClient.getNom()).isEqualTo(DEFAULT_NOM);
        assertThat(testClient.getPrenom()).isEqualTo(DEFAULT_PRENOM);
        assertThat(testClient.getTelephone()).isEqualTo(DEFAULT_TELEPHONE);
        assertThat(testClient.getEmail()).isEqualTo(DEFAULT_EMAIL);
        assertThat(testClient.getAdresse()).isEqualTo(DEFAULT_ADRESSE);
        assertThat(testClient.getProfession()).isEqualTo(DEFAULT_PROFESSION);
        assertThat(testClient.getPersonnePhysiqueId()).isEqualTo(DEFAULT_PERSONNE_PHYSIQUE_ID);
        assertThat(testClient.getPrestataireId()).isEqualTo(DEFAULT_PRESTATAIRE_ID);
        assertThat(testClient.getTypeBeneficiaireId()).isEqualTo(DEFAULT_TYPE_BENEFICIAIRE_ID);
        assertThat(testClient.getUserIdInsert()).isEqualTo(DEFAULT_USER_ID_INSERT);
        assertThat(testClient.getDateInsert()).isEqualTo(DEFAULT_DATE_INSERT);
        assertThat(testClient.getUserIdUpdate()).isEqualTo(DEFAULT_USER_ID_UPDATE);
        assertThat(testClient.getLastDateUpdate()).isEqualTo(DEFAULT_LAST_DATE_UPDATE);
        assertThat(testClient.getNumero()).isEqualTo(DEFAULT_NUMERO);
        assertThat(testClient.getGenre()).isEqualTo(DEFAULT_GENRE);
        assertThat(testClient.getDateNaissance()).isEqualTo(DEFAULT_DATE_NAISSANCE);
        assertThat(testClient.getNomMere()).isEqualTo(DEFAULT_NOM_MERE);
        assertThat(testClient.getPrenomMere()).isEqualTo(DEFAULT_PRENOM_MERE);
        assertThat(testClient.getPrenomPere()).isEqualTo(DEFAULT_PRENOM_PERE);
        assertThat(testClient.getCniPere()).isEqualTo(DEFAULT_CNI_PERE);
        assertThat(testClient.getCniMere()).isEqualTo(DEFAULT_CNI_MERE);
        assertThat(testClient.getPiece()).isEqualTo(DEFAULT_PIECE);
        assertThat(testClient.getTypePiece()).isEqualTo(DEFAULT_TYPE_PIECE);
    }

    @Test
    @Transactional
    public void createClientWithExistingId() throws Exception {
        int databaseSizeBeforeCreate = clientRepository.findAll().size();

        // Create the Client with an existing ID
        client.setId(1L);
        ClientDTO clientDTO = clientMapper.toDto(client);

        // An entity with an existing ID cannot be created, so this API call must fail
        restClientMockMvc.perform(post("/api/clients")
            .contentType(TestUtil.APPLICATION_JSON_UTF8)
            .content(TestUtil.convertObjectToJsonBytes(clientDTO)))
            .andExpect(status().isBadRequest());

        // Validate the Client in the database
        List<Client> clientList = clientRepository.findAll();
        assertThat(clientList).hasSize(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    public void getAllClients() throws Exception {
        // Initialize the database
        clientRepository.saveAndFlush(client);

        // Get all the clientList
        restClientMockMvc.perform(get("/api/clients?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_UTF8_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(client.getId().intValue())))
            .andExpect(jsonPath("$.[*].nom").value(hasItem(DEFAULT_NOM.toString())))
            .andExpect(jsonPath("$.[*].prenom").value(hasItem(DEFAULT_PRENOM.toString())))
            .andExpect(jsonPath("$.[*].telephone").value(hasItem(DEFAULT_TELEPHONE.toString())))
            .andExpect(jsonPath("$.[*].email").value(hasItem(DEFAULT_EMAIL.toString())))
            .andExpect(jsonPath("$.[*].adresse").value(hasItem(DEFAULT_ADRESSE.toString())))
            .andExpect(jsonPath("$.[*].profession").value(hasItem(DEFAULT_PROFESSION.toString())))
            .andExpect(jsonPath("$.[*].personnePhysiqueId").value(hasItem(DEFAULT_PERSONNE_PHYSIQUE_ID.intValue())))
            .andExpect(jsonPath("$.[*].prestataireId").value(hasItem(DEFAULT_PRESTATAIRE_ID.intValue())))
            .andExpect(jsonPath("$.[*].typeBeneficiaireId").value(hasItem(DEFAULT_TYPE_BENEFICIAIRE_ID.intValue())))
            .andExpect(jsonPath("$.[*].userIdInsert").value(hasItem(DEFAULT_USER_ID_INSERT.intValue())))
            .andExpect(jsonPath("$.[*].dateInsert").value(hasItem(DEFAULT_DATE_INSERT.toString())))
            .andExpect(jsonPath("$.[*].userIdUpdate").value(hasItem(DEFAULT_USER_ID_UPDATE.intValue())))
            .andExpect(jsonPath("$.[*].lastDateUpdate").value(hasItem(DEFAULT_LAST_DATE_UPDATE.toString())))
            .andExpect(jsonPath("$.[*].numero").value(hasItem(DEFAULT_NUMERO.toString())))
            .andExpect(jsonPath("$.[*].genre").value(hasItem(DEFAULT_GENRE.toString())))
            .andExpect(jsonPath("$.[*].dateNaissance").value(hasItem(DEFAULT_DATE_NAISSANCE.toString())))
            .andExpect(jsonPath("$.[*].nomMere").value(hasItem(DEFAULT_NOM_MERE.toString())))
            .andExpect(jsonPath("$.[*].prenomMere").value(hasItem(DEFAULT_PRENOM_MERE.toString())))
            .andExpect(jsonPath("$.[*].prenomPere").value(hasItem(DEFAULT_PRENOM_PERE.toString())))
            .andExpect(jsonPath("$.[*].cniPere").value(hasItem(DEFAULT_CNI_PERE.toString())))
            .andExpect(jsonPath("$.[*].cniMere").value(hasItem(DEFAULT_CNI_MERE.toString())))
            .andExpect(jsonPath("$.[*].piece").value(hasItem(DEFAULT_PIECE.toString())))
            .andExpect(jsonPath("$.[*].typePiece").value(hasItem(DEFAULT_TYPE_PIECE.toString())));
    }
    
    @Test
    @Transactional
    public void getClient() throws Exception {
        // Initialize the database
        clientRepository.saveAndFlush(client);

        // Get the client
        restClientMockMvc.perform(get("/api/clients/{id}", client.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_UTF8_VALUE))
            .andExpect(jsonPath("$.id").value(client.getId().intValue()))
            .andExpect(jsonPath("$.nom").value(DEFAULT_NOM.toString()))
            .andExpect(jsonPath("$.prenom").value(DEFAULT_PRENOM.toString()))
            .andExpect(jsonPath("$.telephone").value(DEFAULT_TELEPHONE.toString()))
            .andExpect(jsonPath("$.email").value(DEFAULT_EMAIL.toString()))
            .andExpect(jsonPath("$.adresse").value(DEFAULT_ADRESSE.toString()))
            .andExpect(jsonPath("$.profession").value(DEFAULT_PROFESSION.toString()))
            .andExpect(jsonPath("$.personnePhysiqueId").value(DEFAULT_PERSONNE_PHYSIQUE_ID.intValue()))
            .andExpect(jsonPath("$.prestataireId").value(DEFAULT_PRESTATAIRE_ID.intValue()))
            .andExpect(jsonPath("$.typeBeneficiaireId").value(DEFAULT_TYPE_BENEFICIAIRE_ID.intValue()))
            .andExpect(jsonPath("$.userIdInsert").value(DEFAULT_USER_ID_INSERT.intValue()))
            .andExpect(jsonPath("$.dateInsert").value(DEFAULT_DATE_INSERT.toString()))
            .andExpect(jsonPath("$.userIdUpdate").value(DEFAULT_USER_ID_UPDATE.intValue()))
            .andExpect(jsonPath("$.lastDateUpdate").value(DEFAULT_LAST_DATE_UPDATE.toString()))
            .andExpect(jsonPath("$.numero").value(DEFAULT_NUMERO.toString()))
            .andExpect(jsonPath("$.genre").value(DEFAULT_GENRE.toString()))
            .andExpect(jsonPath("$.dateNaissance").value(DEFAULT_DATE_NAISSANCE.toString()))
            .andExpect(jsonPath("$.nomMere").value(DEFAULT_NOM_MERE.toString()))
            .andExpect(jsonPath("$.prenomMere").value(DEFAULT_PRENOM_MERE.toString()))
            .andExpect(jsonPath("$.prenomPere").value(DEFAULT_PRENOM_PERE.toString()))
            .andExpect(jsonPath("$.cniPere").value(DEFAULT_CNI_PERE.toString()))
            .andExpect(jsonPath("$.cniMere").value(DEFAULT_CNI_MERE.toString()))
            .andExpect(jsonPath("$.piece").value(DEFAULT_PIECE.toString()))
            .andExpect(jsonPath("$.typePiece").value(DEFAULT_TYPE_PIECE.toString()));
    }

    @Test
    @Transactional
    public void getNonExistingClient() throws Exception {
        // Get the client
        restClientMockMvc.perform(get("/api/clients/{id}", Long.MAX_VALUE))
            .andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    public void updateClient() throws Exception {
        // Initialize the database
        clientRepository.saveAndFlush(client);

        int databaseSizeBeforeUpdate = clientRepository.findAll().size();

        // Update the client
        Client updatedClient = clientRepository.findById(client.getId()).get();
        // Disconnect from session so that the updates on updatedClient are not directly saved in db
        em.detach(updatedClient);
        updatedClient
            .nom(UPDATED_NOM)
            .prenom(UPDATED_PRENOM)
            .telephone(UPDATED_TELEPHONE)
            .email(UPDATED_EMAIL)
            .adresse(UPDATED_ADRESSE)
            .profession(UPDATED_PROFESSION)
            .personnePhysiqueId(UPDATED_PERSONNE_PHYSIQUE_ID)
            .prestataireId(UPDATED_PRESTATAIRE_ID)
            .typeBeneficiaireId(UPDATED_TYPE_BENEFICIAIRE_ID)
            .userIdInsert(UPDATED_USER_ID_INSERT)
            .dateInsert(UPDATED_DATE_INSERT)
            .userIdUpdate(UPDATED_USER_ID_UPDATE)
            .lastDateUpdate(UPDATED_LAST_DATE_UPDATE)
            .numero(UPDATED_NUMERO)
            .genre(UPDATED_GENRE)
            .dateNaissance(UPDATED_DATE_NAISSANCE)
            .nomMere(UPDATED_NOM_MERE)
            .prenomMere(UPDATED_PRENOM_MERE)
            .prenomPere(UPDATED_PRENOM_PERE)
            .cniPere(UPDATED_CNI_PERE)
            .cniMere(UPDATED_CNI_MERE)
            .piece(UPDATED_PIECE)
            .typePiece(UPDATED_TYPE_PIECE);
        ClientDTO clientDTO = clientMapper.toDto(updatedClient);

        restClientMockMvc.perform(put("/api/clients")
            .contentType(TestUtil.APPLICATION_JSON_UTF8)
            .content(TestUtil.convertObjectToJsonBytes(clientDTO)))
            .andExpect(status().isOk());

        // Validate the Client in the database
        List<Client> clientList = clientRepository.findAll();
        assertThat(clientList).hasSize(databaseSizeBeforeUpdate);
        Client testClient = clientList.get(clientList.size() - 1);
        assertThat(testClient.getNom()).isEqualTo(UPDATED_NOM);
        assertThat(testClient.getPrenom()).isEqualTo(UPDATED_PRENOM);
        assertThat(testClient.getTelephone()).isEqualTo(UPDATED_TELEPHONE);
        assertThat(testClient.getEmail()).isEqualTo(UPDATED_EMAIL);
        assertThat(testClient.getAdresse()).isEqualTo(UPDATED_ADRESSE);
        assertThat(testClient.getProfession()).isEqualTo(UPDATED_PROFESSION);
        assertThat(testClient.getPersonnePhysiqueId()).isEqualTo(UPDATED_PERSONNE_PHYSIQUE_ID);
        assertThat(testClient.getPrestataireId()).isEqualTo(UPDATED_PRESTATAIRE_ID);
        assertThat(testClient.getTypeBeneficiaireId()).isEqualTo(UPDATED_TYPE_BENEFICIAIRE_ID);
        assertThat(testClient.getUserIdInsert()).isEqualTo(UPDATED_USER_ID_INSERT);
        assertThat(testClient.getDateInsert()).isEqualTo(UPDATED_DATE_INSERT);
        assertThat(testClient.getUserIdUpdate()).isEqualTo(UPDATED_USER_ID_UPDATE);
        assertThat(testClient.getLastDateUpdate()).isEqualTo(UPDATED_LAST_DATE_UPDATE);
        assertThat(testClient.getNumero()).isEqualTo(UPDATED_NUMERO);
        assertThat(testClient.getGenre()).isEqualTo(UPDATED_GENRE);
        assertThat(testClient.getDateNaissance()).isEqualTo(UPDATED_DATE_NAISSANCE);
        assertThat(testClient.getNomMere()).isEqualTo(UPDATED_NOM_MERE);
        assertThat(testClient.getPrenomMere()).isEqualTo(UPDATED_PRENOM_MERE);
        assertThat(testClient.getPrenomPere()).isEqualTo(UPDATED_PRENOM_PERE);
        assertThat(testClient.getCniPere()).isEqualTo(UPDATED_CNI_PERE);
        assertThat(testClient.getCniMere()).isEqualTo(UPDATED_CNI_MERE);
        assertThat(testClient.getPiece()).isEqualTo(UPDATED_PIECE);
        assertThat(testClient.getTypePiece()).isEqualTo(UPDATED_TYPE_PIECE);
    }

    @Test
    @Transactional
    public void updateNonExistingClient() throws Exception {
        int databaseSizeBeforeUpdate = clientRepository.findAll().size();

        // Create the Client
        ClientDTO clientDTO = clientMapper.toDto(client);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restClientMockMvc.perform(put("/api/clients")
            .contentType(TestUtil.APPLICATION_JSON_UTF8)
            .content(TestUtil.convertObjectToJsonBytes(clientDTO)))
            .andExpect(status().isBadRequest());

        // Validate the Client in the database
        List<Client> clientList = clientRepository.findAll();
        assertThat(clientList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    public void deleteClient() throws Exception {
        // Initialize the database
        clientRepository.saveAndFlush(client);

        int databaseSizeBeforeDelete = clientRepository.findAll().size();

        // Delete the client
        restClientMockMvc.perform(delete("/api/clients/{id}", client.getId())
            .accept(TestUtil.APPLICATION_JSON_UTF8))
            .andExpect(status().isOk());

        // Validate the database is empty
        List<Client> clientList = clientRepository.findAll();
        assertThat(clientList).hasSize(databaseSizeBeforeDelete - 1);
    }

    @Test
    @Transactional
    public void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Client.class);
        Client client1 = new Client();
        client1.setId(1L);
        Client client2 = new Client();
        client2.setId(client1.getId());
        assertThat(client1).isEqualTo(client2);
        client2.setId(2L);
        assertThat(client1).isNotEqualTo(client2);
        client1.setId(null);
        assertThat(client1).isNotEqualTo(client2);
    }

    @Test
    @Transactional
    public void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(ClientDTO.class);
        ClientDTO clientDTO1 = new ClientDTO();
        clientDTO1.setId(1L);
        ClientDTO clientDTO2 = new ClientDTO();
        assertThat(clientDTO1).isNotEqualTo(clientDTO2);
        clientDTO2.setId(clientDTO1.getId());
        assertThat(clientDTO1).isEqualTo(clientDTO2);
        clientDTO2.setId(2L);
        assertThat(clientDTO1).isNotEqualTo(clientDTO2);
        clientDTO1.setId(null);
        assertThat(clientDTO1).isNotEqualTo(clientDTO2);
    }

    @Test
    @Transactional
    public void testEntityFromId() {
        assertThat(clientMapper.fromId(42L).getId()).isEqualTo(42);
        assertThat(clientMapper.fromId(null)).isNull();
    }
}
