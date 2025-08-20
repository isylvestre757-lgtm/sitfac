package sn.cmu.sitfac.web.rest;

import sn.cmu.sitfac.SitfacApp;
import sn.cmu.sitfac.domain.Services;
import sn.cmu.sitfac.repository.ServicesRepository;
import sn.cmu.sitfac.service.ServicesService;
import sn.cmu.sitfac.service.dto.ServicesDTO;
import sn.cmu.sitfac.service.mapper.ServicesMapper;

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
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import sn.cmu.sitfac.domain.enumeration.EtatServices;
/**
 * Integration tests for the {@link ServicesResource} REST controller.
 */
@SpringBootTest(classes = SitfacApp.class)
@AutoConfigureMockMvc
@WithMockUser
public class ServicesResourceIT {

    private static final String DEFAULT_CODE = "AAAAAAAAAA";
    private static final String UPDATED_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_LIBELLE = "AAAAAAAAAA";
    private static final String UPDATED_LIBELLE = "BBBBBBBBBB";

    private static final EtatServices DEFAULT_ETAT = EtatServices.ACTIF;
    private static final EtatServices UPDATED_ETAT = EtatServices.DESACTIF;

    private static final Instant DEFAULT_DATE_CREATION = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_DATE_CREATION = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final Long DEFAULT_ID_USER_INSERT = 1L;
    private static final Long UPDATED_ID_USER_INSERT = 2L;

    private static final Instant DEFAULT_DATE_LAST_UPDATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_DATE_LAST_UPDATE = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final Long DEFAULT_ID_LAST_USER_UPDATE = 1L;
    private static final Long UPDATED_ID_LAST_USER_UPDATE = 2L;

    private static final Long DEFAULT_STRUCTURE_ID = 1L;
    private static final Long UPDATED_STRUCTURE_ID = 2L;

    @Autowired
    private ServicesRepository servicesRepository;

    @Autowired
    private ServicesMapper servicesMapper;

    @Autowired
    private ServicesService servicesService;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restServicesMockMvc;

    private Services services;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Services createEntity(EntityManager em) {
        Services services = new Services()
            .code(DEFAULT_CODE)
            .libelle(DEFAULT_LIBELLE)
            .etat(DEFAULT_ETAT)
            .date_creation(DEFAULT_DATE_CREATION)
            .id_user_insert(DEFAULT_ID_USER_INSERT)
            .date_last_update(DEFAULT_DATE_LAST_UPDATE)
            .id_last_user_update(DEFAULT_ID_LAST_USER_UPDATE)
            .structure_id(DEFAULT_STRUCTURE_ID);
        return services;
    }
    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Services createUpdatedEntity(EntityManager em) {
        Services services = new Services()
            .code(UPDATED_CODE)
            .libelle(UPDATED_LIBELLE)
            .etat(UPDATED_ETAT)
            .date_creation(UPDATED_DATE_CREATION)
            .id_user_insert(UPDATED_ID_USER_INSERT)
            .date_last_update(UPDATED_DATE_LAST_UPDATE)
            .id_last_user_update(UPDATED_ID_LAST_USER_UPDATE)
            .structure_id(UPDATED_STRUCTURE_ID);
        return services;
    }

    @Before
    public void initTest() {
        services = createEntity(em);
    }

    @Test
    @Transactional
    public void createServices() throws Exception {
        int databaseSizeBeforeCreate = servicesRepository.findAll().size();
        // Create the Services
        ServicesDTO servicesDTO = servicesMapper.toDto(services);
        restServicesMockMvc.perform(post("/api/services")
            .contentType(MediaType.APPLICATION_JSON)
            .content(TestUtil.convertObjectToJsonBytes(servicesDTO)))
            .andExpect(status().isCreated());

        // Validate the Services in the database
        List<Services> servicesList = servicesRepository.findAll();
        assertThat(servicesList).hasSize(databaseSizeBeforeCreate + 1);
        Services testServices = servicesList.get(servicesList.size() - 1);
        assertThat(testServices.getCode()).isEqualTo(DEFAULT_CODE);
        assertThat(testServices.getLibelle()).isEqualTo(DEFAULT_LIBELLE);
        assertThat(testServices.getEtat()).isEqualTo(DEFAULT_ETAT);
        assertThat(testServices.getDate_creation()).isEqualTo(DEFAULT_DATE_CREATION);
        assertThat(testServices.getId_user_insert()).isEqualTo(DEFAULT_ID_USER_INSERT);
        assertThat(testServices.getDate_last_update()).isEqualTo(DEFAULT_DATE_LAST_UPDATE);
        assertThat(testServices.getId_last_user_update()).isEqualTo(DEFAULT_ID_LAST_USER_UPDATE);
        assertThat(testServices.getStructure_id()).isEqualTo(DEFAULT_STRUCTURE_ID);
    }

    @Test
    @Transactional
    public void createServicesWithExistingId() throws Exception {
        int databaseSizeBeforeCreate = servicesRepository.findAll().size();

        // Create the Services with an existing ID
        services.setId(1L);
        ServicesDTO servicesDTO = servicesMapper.toDto(services);

        // An entity with an existing ID cannot be created, so this API call must fail
        restServicesMockMvc.perform(post("/api/services")
            .contentType(MediaType.APPLICATION_JSON)
            .content(TestUtil.convertObjectToJsonBytes(servicesDTO)))
            .andExpect(status().isBadRequest());

        // Validate the Services in the database
        List<Services> servicesList = servicesRepository.findAll();
        assertThat(servicesList).hasSize(databaseSizeBeforeCreate);
    }


    @Test
    @Transactional
    public void getAllServices() throws Exception {
        // Initialize the database
        servicesRepository.saveAndFlush(services);

        // Get all the servicesList
        restServicesMockMvc.perform(get("/api/services?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(services.getId().intValue())))
            .andExpect(jsonPath("$.[*].code").value(hasItem(DEFAULT_CODE)))
            .andExpect(jsonPath("$.[*].libelle").value(hasItem(DEFAULT_LIBELLE)))
            .andExpect(jsonPath("$.[*].etat").value(hasItem(DEFAULT_ETAT.toString())))
            .andExpect(jsonPath("$.[*].date_creation").value(hasItem(DEFAULT_DATE_CREATION.toString())))
            .andExpect(jsonPath("$.[*].id_user_insert").value(hasItem(DEFAULT_ID_USER_INSERT.intValue())))
            .andExpect(jsonPath("$.[*].date_last_update").value(hasItem(DEFAULT_DATE_LAST_UPDATE.toString())))
            .andExpect(jsonPath("$.[*].id_last_user_update").value(hasItem(DEFAULT_ID_LAST_USER_UPDATE.intValue())))
            .andExpect(jsonPath("$.[*].structure_id").value(hasItem(DEFAULT_STRUCTURE_ID.intValue())));
    }
    
    @Test
    @Transactional
    public void getServices() throws Exception {
        // Initialize the database
        servicesRepository.saveAndFlush(services);

        // Get the services
        restServicesMockMvc.perform(get("/api/services/{id}", services.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(services.getId().intValue()))
            .andExpect(jsonPath("$.code").value(DEFAULT_CODE))
            .andExpect(jsonPath("$.libelle").value(DEFAULT_LIBELLE))
            .andExpect(jsonPath("$.etat").value(DEFAULT_ETAT.toString()))
            .andExpect(jsonPath("$.date_creation").value(DEFAULT_DATE_CREATION.toString()))
            .andExpect(jsonPath("$.id_user_insert").value(DEFAULT_ID_USER_INSERT.intValue()))
            .andExpect(jsonPath("$.date_last_update").value(DEFAULT_DATE_LAST_UPDATE.toString()))
            .andExpect(jsonPath("$.id_last_user_update").value(DEFAULT_ID_LAST_USER_UPDATE.intValue()))
            .andExpect(jsonPath("$.structure_id").value(DEFAULT_STRUCTURE_ID.intValue()));
    }
    @Test
    @Transactional
    public void getNonExistingServices() throws Exception {
        // Get the services
        restServicesMockMvc.perform(get("/api/services/{id}", Long.MAX_VALUE))
            .andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    public void updateServices() throws Exception {
        // Initialize the database
        servicesRepository.saveAndFlush(services);

        int databaseSizeBeforeUpdate = servicesRepository.findAll().size();

        // Update the services
        Services updatedServices = servicesRepository.findById(services.getId()).get();
        // Disconnect from session so that the updates on updatedServices are not directly saved in db
        em.detach(updatedServices);
        updatedServices
            .code(UPDATED_CODE)
            .libelle(UPDATED_LIBELLE)
            .etat(UPDATED_ETAT)
            .date_creation(UPDATED_DATE_CREATION)
            .id_user_insert(UPDATED_ID_USER_INSERT)
            .date_last_update(UPDATED_DATE_LAST_UPDATE)
            .id_last_user_update(UPDATED_ID_LAST_USER_UPDATE)
            .structure_id(UPDATED_STRUCTURE_ID);
        ServicesDTO servicesDTO = servicesMapper.toDto(updatedServices);

        restServicesMockMvc.perform(put("/api/services")
            .contentType(MediaType.APPLICATION_JSON)
            .content(TestUtil.convertObjectToJsonBytes(servicesDTO)))
            .andExpect(status().isOk());

        // Validate the Services in the database
        List<Services> servicesList = servicesRepository.findAll();
        assertThat(servicesList).hasSize(databaseSizeBeforeUpdate);
        Services testServices = servicesList.get(servicesList.size() - 1);
        assertThat(testServices.getCode()).isEqualTo(UPDATED_CODE);
        assertThat(testServices.getLibelle()).isEqualTo(UPDATED_LIBELLE);
        assertThat(testServices.getEtat()).isEqualTo(UPDATED_ETAT);
        assertThat(testServices.getDate_creation()).isEqualTo(UPDATED_DATE_CREATION);
        assertThat(testServices.getId_user_insert()).isEqualTo(UPDATED_ID_USER_INSERT);
        assertThat(testServices.getDate_last_update()).isEqualTo(UPDATED_DATE_LAST_UPDATE);
        assertThat(testServices.getId_last_user_update()).isEqualTo(UPDATED_ID_LAST_USER_UPDATE);
        assertThat(testServices.getStructure_id()).isEqualTo(UPDATED_STRUCTURE_ID);
    }

    @Test
    @Transactional
    public void updateNonExistingServices() throws Exception {
        int databaseSizeBeforeUpdate = servicesRepository.findAll().size();

        // Create the Services
        ServicesDTO servicesDTO = servicesMapper.toDto(services);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restServicesMockMvc.perform(put("/api/services")
            .contentType(MediaType.APPLICATION_JSON)
            .content(TestUtil.convertObjectToJsonBytes(servicesDTO)))
            .andExpect(status().isBadRequest());

        // Validate the Services in the database
        List<Services> servicesList = servicesRepository.findAll();
        assertThat(servicesList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    public void deleteServices() throws Exception {
        // Initialize the database
        servicesRepository.saveAndFlush(services);

        int databaseSizeBeforeDelete = servicesRepository.findAll().size();

        // Delete the services
        restServicesMockMvc.perform(delete("/api/services/{id}", services.getId())
            .accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        List<Services> servicesList = servicesRepository.findAll();
        assertThat(servicesList).hasSize(databaseSizeBeforeDelete - 1);
    }
}
