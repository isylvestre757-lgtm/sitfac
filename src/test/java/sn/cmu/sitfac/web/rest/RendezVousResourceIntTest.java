package sn.cmu.sitfac.web.rest;

import sn.cmu.sitfac.SitfacApp;

import sn.cmu.sitfac.domain.RendezVous;
import sn.cmu.sitfac.repository.RendezVousRepository;
import sn.cmu.sitfac.service.RendezVousService;
import sn.cmu.sitfac.service.dto.RendezVousDTO;
import sn.cmu.sitfac.service.mapper.RendezVousMapper;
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
 * Test class for the RendezVousResource REST controller.
 *
 * @see RendezVousResource
 */
@RunWith(SpringRunner.class)
@SpringBootTest(classes = SitfacApp.class)
public class RendezVousResourceIntTest {

    private static final String DEFAULT_CODE = "AAAAAAAAAA";
    private static final String UPDATED_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_SPECIALITY_CODE = "AAAAAAAAAA";
    private static final String UPDATED_SPECIALITY_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_SERVICE_CODE = "AAAAAAAAAA";
    private static final String UPDATED_SERVICE_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_RECIPIENT_CODE = "AAAAAAAAAA";
    private static final String UPDATED_RECIPIENT_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_INSURED_CODE = "AAAAAAAAAA";
    private static final String UPDATED_INSURED_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_BENEFICIAIRE_CODE = "AAAAAAAAAA";
    private static final String UPDATED_BENEFICIAIRE_CODE = "BBBBBBBBBB";

    private static final LocalDate DEFAULT_PREFERRED_DAY = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_PREFERRED_DAY = LocalDate.now(ZoneId.systemDefault());

    private static final String DEFAULT_PREFERRED_MOMENT = "AAAAAAAAAA";
    private static final String UPDATED_PREFERRED_MOMENT = "BBBBBBBBBB";

    private static final String DEFAULT_START_TIME = "AAAAAAAAAA";
    private static final String UPDATED_START_TIME = "BBBBBBBBBB";

    private static final String DEFAULT_FINISH_TIME = "AAAAAAAAAA";
    private static final String UPDATED_FINISH_TIME = "BBBBBBBBBB";

    private static final Integer DEFAULT_STATUS = 1;
    private static final Integer UPDATED_STATUS = 2;

    @Autowired
    private RendezVousRepository rendezVousRepository;

    @Autowired
    private RendezVousMapper rendezVousMapper;

    @Autowired
    private RendezVousService rendezVousService;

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

    private MockMvc restRendezVousMockMvc;

    private RendezVous rendezVous;

    @Before
    public void setup() {
        MockitoAnnotations.initMocks(this);
        final RendezVousResource rendezVousResource = new RendezVousResource(rendezVousService);
        this.restRendezVousMockMvc = MockMvcBuilders.standaloneSetup(rendezVousResource)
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
    public static RendezVous createEntity(EntityManager em) {
        RendezVous rendezVous = new RendezVous()
            .code(DEFAULT_CODE)
            .specialityCode(DEFAULT_SPECIALITY_CODE)
            .serviceCode(DEFAULT_SERVICE_CODE)
            .recipientCode(DEFAULT_RECIPIENT_CODE)
            .insuredCode(DEFAULT_INSURED_CODE)
            .beneficiaireCode(DEFAULT_BENEFICIAIRE_CODE)
            .preferredDay(DEFAULT_PREFERRED_DAY)
            .preferredMoment(DEFAULT_PREFERRED_MOMENT)
            .startTime(DEFAULT_START_TIME)
            .finishTime(DEFAULT_FINISH_TIME)
            .status(DEFAULT_STATUS);
        return rendezVous;
    }

    @Before
    public void initTest() {
        rendezVous = createEntity(em);
    }

    @Test
    @Transactional
    public void createRendezVous() throws Exception {
        int databaseSizeBeforeCreate = rendezVousRepository.findAll().size();

        // Create the RendezVous
        RendezVousDTO rendezVousDTO = rendezVousMapper.toDto(rendezVous);
        restRendezVousMockMvc.perform(post("/api/rendez-vous")
            .contentType(TestUtil.APPLICATION_JSON_UTF8)
            .content(TestUtil.convertObjectToJsonBytes(rendezVousDTO)))
            .andExpect(status().isCreated());

        // Validate the RendezVous in the database
        List<RendezVous> rendezVousList = rendezVousRepository.findAll();
        assertThat(rendezVousList).hasSize(databaseSizeBeforeCreate + 1);
        RendezVous testRendezVous = rendezVousList.get(rendezVousList.size() - 1);
        assertThat(testRendezVous.getCode()).isEqualTo(DEFAULT_CODE);
        assertThat(testRendezVous.getSpecialityCode()).isEqualTo(DEFAULT_SPECIALITY_CODE);
        assertThat(testRendezVous.getServiceCode()).isEqualTo(DEFAULT_SERVICE_CODE);
        assertThat(testRendezVous.getRecipientCode()).isEqualTo(DEFAULT_RECIPIENT_CODE);
        assertThat(testRendezVous.getInsuredCode()).isEqualTo(DEFAULT_INSURED_CODE);
        assertThat(testRendezVous.getBeneficiaireCode()).isEqualTo(DEFAULT_BENEFICIAIRE_CODE);
        assertThat(testRendezVous.getPreferredDay()).isEqualTo(DEFAULT_PREFERRED_DAY);
        assertThat(testRendezVous.getPreferredMoment()).isEqualTo(DEFAULT_PREFERRED_MOMENT);
        assertThat(testRendezVous.getStartTime()).isEqualTo(DEFAULT_START_TIME);
        assertThat(testRendezVous.getFinishTime()).isEqualTo(DEFAULT_FINISH_TIME);
        assertThat(testRendezVous.getStatus()).isEqualTo(DEFAULT_STATUS);
    }

    @Test
    @Transactional
    public void createRendezVousWithExistingId() throws Exception {
        int databaseSizeBeforeCreate = rendezVousRepository.findAll().size();

        // Create the RendezVous with an existing ID
        rendezVous.setId(1L);
        RendezVousDTO rendezVousDTO = rendezVousMapper.toDto(rendezVous);

        // An entity with an existing ID cannot be created, so this API call must fail
        restRendezVousMockMvc.perform(post("/api/rendez-vous")
            .contentType(TestUtil.APPLICATION_JSON_UTF8)
            .content(TestUtil.convertObjectToJsonBytes(rendezVousDTO)))
            .andExpect(status().isBadRequest());

        // Validate the RendezVous in the database
        List<RendezVous> rendezVousList = rendezVousRepository.findAll();
        assertThat(rendezVousList).hasSize(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    public void getAllRendezVous() throws Exception {
        // Initialize the database
        rendezVousRepository.saveAndFlush(rendezVous);

        // Get all the rendezVousList
        restRendezVousMockMvc.perform(get("/api/rendez-vous?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_UTF8_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(rendezVous.getId().intValue())))
            .andExpect(jsonPath("$.[*].code").value(hasItem(DEFAULT_CODE.toString())))
            .andExpect(jsonPath("$.[*].specialityCode").value(hasItem(DEFAULT_SPECIALITY_CODE.toString())))
            .andExpect(jsonPath("$.[*].serviceCode").value(hasItem(DEFAULT_SERVICE_CODE.toString())))
            .andExpect(jsonPath("$.[*].recipientCode").value(hasItem(DEFAULT_RECIPIENT_CODE.toString())))
            .andExpect(jsonPath("$.[*].insuredCode").value(hasItem(DEFAULT_INSURED_CODE.toString())))
            .andExpect(jsonPath("$.[*].beneficiaireCode").value(hasItem(DEFAULT_BENEFICIAIRE_CODE.toString())))
            .andExpect(jsonPath("$.[*].preferredDay").value(hasItem(DEFAULT_PREFERRED_DAY.toString())))
            .andExpect(jsonPath("$.[*].preferredMoment").value(hasItem(DEFAULT_PREFERRED_MOMENT.toString())))
            .andExpect(jsonPath("$.[*].startTime").value(hasItem(DEFAULT_START_TIME.toString())))
            .andExpect(jsonPath("$.[*].finishTime").value(hasItem(DEFAULT_FINISH_TIME.toString())))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS)));
    }
    
    @Test
    @Transactional
    public void getRendezVous() throws Exception {
        // Initialize the database
        rendezVousRepository.saveAndFlush(rendezVous);

        // Get the rendezVous
        restRendezVousMockMvc.perform(get("/api/rendez-vous/{id}", rendezVous.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_UTF8_VALUE))
            .andExpect(jsonPath("$.id").value(rendezVous.getId().intValue()))
            .andExpect(jsonPath("$.code").value(DEFAULT_CODE.toString()))
            .andExpect(jsonPath("$.specialityCode").value(DEFAULT_SPECIALITY_CODE.toString()))
            .andExpect(jsonPath("$.serviceCode").value(DEFAULT_SERVICE_CODE.toString()))
            .andExpect(jsonPath("$.recipientCode").value(DEFAULT_RECIPIENT_CODE.toString()))
            .andExpect(jsonPath("$.insuredCode").value(DEFAULT_INSURED_CODE.toString()))
            .andExpect(jsonPath("$.beneficiaireCode").value(DEFAULT_BENEFICIAIRE_CODE.toString()))
            .andExpect(jsonPath("$.preferredDay").value(DEFAULT_PREFERRED_DAY.toString()))
            .andExpect(jsonPath("$.preferredMoment").value(DEFAULT_PREFERRED_MOMENT.toString()))
            .andExpect(jsonPath("$.startTime").value(DEFAULT_START_TIME.toString()))
            .andExpect(jsonPath("$.finishTime").value(DEFAULT_FINISH_TIME.toString()))
            .andExpect(jsonPath("$.status").value(DEFAULT_STATUS));
    }

    @Test
    @Transactional
    public void getNonExistingRendezVous() throws Exception {
        // Get the rendezVous
        restRendezVousMockMvc.perform(get("/api/rendez-vous/{id}", Long.MAX_VALUE))
            .andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    public void updateRendezVous() throws Exception {
        // Initialize the database
        rendezVousRepository.saveAndFlush(rendezVous);

        int databaseSizeBeforeUpdate = rendezVousRepository.findAll().size();

        // Update the rendezVous
        RendezVous updatedRendezVous = rendezVousRepository.findById(rendezVous.getId()).get();
        // Disconnect from session so that the updates on updatedRendezVous are not directly saved in db
        em.detach(updatedRendezVous);
        updatedRendezVous
            .code(UPDATED_CODE)
            .specialityCode(UPDATED_SPECIALITY_CODE)
            .serviceCode(UPDATED_SERVICE_CODE)
            .recipientCode(UPDATED_RECIPIENT_CODE)
            .insuredCode(UPDATED_INSURED_CODE)
            .beneficiaireCode(UPDATED_BENEFICIAIRE_CODE)
            .preferredDay(UPDATED_PREFERRED_DAY)
            .preferredMoment(UPDATED_PREFERRED_MOMENT)
            .startTime(UPDATED_START_TIME)
            .finishTime(UPDATED_FINISH_TIME)
            .status(UPDATED_STATUS);
        RendezVousDTO rendezVousDTO = rendezVousMapper.toDto(updatedRendezVous);

        restRendezVousMockMvc.perform(put("/api/rendez-vous")
            .contentType(TestUtil.APPLICATION_JSON_UTF8)
            .content(TestUtil.convertObjectToJsonBytes(rendezVousDTO)))
            .andExpect(status().isOk());

        // Validate the RendezVous in the database
        List<RendezVous> rendezVousList = rendezVousRepository.findAll();
        assertThat(rendezVousList).hasSize(databaseSizeBeforeUpdate);
        RendezVous testRendezVous = rendezVousList.get(rendezVousList.size() - 1);
        assertThat(testRendezVous.getCode()).isEqualTo(UPDATED_CODE);
        assertThat(testRendezVous.getSpecialityCode()).isEqualTo(UPDATED_SPECIALITY_CODE);
        assertThat(testRendezVous.getServiceCode()).isEqualTo(UPDATED_SERVICE_CODE);
        assertThat(testRendezVous.getRecipientCode()).isEqualTo(UPDATED_RECIPIENT_CODE);
        assertThat(testRendezVous.getInsuredCode()).isEqualTo(UPDATED_INSURED_CODE);
        assertThat(testRendezVous.getBeneficiaireCode()).isEqualTo(UPDATED_BENEFICIAIRE_CODE);
        assertThat(testRendezVous.getPreferredDay()).isEqualTo(UPDATED_PREFERRED_DAY);
        assertThat(testRendezVous.getPreferredMoment()).isEqualTo(UPDATED_PREFERRED_MOMENT);
        assertThat(testRendezVous.getStartTime()).isEqualTo(UPDATED_START_TIME);
        assertThat(testRendezVous.getFinishTime()).isEqualTo(UPDATED_FINISH_TIME);
        assertThat(testRendezVous.getStatus()).isEqualTo(UPDATED_STATUS);
    }

    @Test
    @Transactional
    public void updateNonExistingRendezVous() throws Exception {
        int databaseSizeBeforeUpdate = rendezVousRepository.findAll().size();

        // Create the RendezVous
        RendezVousDTO rendezVousDTO = rendezVousMapper.toDto(rendezVous);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restRendezVousMockMvc.perform(put("/api/rendez-vous")
            .contentType(TestUtil.APPLICATION_JSON_UTF8)
            .content(TestUtil.convertObjectToJsonBytes(rendezVousDTO)))
            .andExpect(status().isBadRequest());

        // Validate the RendezVous in the database
        List<RendezVous> rendezVousList = rendezVousRepository.findAll();
        assertThat(rendezVousList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    public void deleteRendezVous() throws Exception {
        // Initialize the database
        rendezVousRepository.saveAndFlush(rendezVous);

        int databaseSizeBeforeDelete = rendezVousRepository.findAll().size();

        // Delete the rendezVous
        restRendezVousMockMvc.perform(delete("/api/rendez-vous/{id}", rendezVous.getId())
            .accept(TestUtil.APPLICATION_JSON_UTF8))
            .andExpect(status().isOk());

        // Validate the database is empty
        List<RendezVous> rendezVousList = rendezVousRepository.findAll();
        assertThat(rendezVousList).hasSize(databaseSizeBeforeDelete - 1);
    }

    @Test
    @Transactional
    public void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(RendezVous.class);
        RendezVous rendezVous1 = new RendezVous();
        rendezVous1.setId(1L);
        RendezVous rendezVous2 = new RendezVous();
        rendezVous2.setId(rendezVous1.getId());
        assertThat(rendezVous1).isEqualTo(rendezVous2);
        rendezVous2.setId(2L);
        assertThat(rendezVous1).isNotEqualTo(rendezVous2);
        rendezVous1.setId(null);
        assertThat(rendezVous1).isNotEqualTo(rendezVous2);
    }

    @Test
    @Transactional
    public void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(RendezVousDTO.class);
        RendezVousDTO rendezVousDTO1 = new RendezVousDTO();
        rendezVousDTO1.setId(1L);
        RendezVousDTO rendezVousDTO2 = new RendezVousDTO();
        assertThat(rendezVousDTO1).isNotEqualTo(rendezVousDTO2);
        rendezVousDTO2.setId(rendezVousDTO1.getId());
        assertThat(rendezVousDTO1).isEqualTo(rendezVousDTO2);
        rendezVousDTO2.setId(2L);
        assertThat(rendezVousDTO1).isNotEqualTo(rendezVousDTO2);
        rendezVousDTO1.setId(null);
        assertThat(rendezVousDTO1).isNotEqualTo(rendezVousDTO2);
    }

    @Test
    @Transactional
    public void testEntityFromId() {
        assertThat(rendezVousMapper.fromId(42L).getId()).isEqualTo(42);
        assertThat(rendezVousMapper.fromId(null)).isNull();
    }
}
