package sn.cmu.sitfac.web.rest;

import sn.cmu.sitfac.SitfacApp;

import sn.cmu.sitfac.domain.DetailOrdonnanceMedic;
import sn.cmu.sitfac.repository.DetailOrdonnanceMedicRepository;
import sn.cmu.sitfac.service.DetailOrdonnanceMedicService;
import sn.cmu.sitfac.service.dto.DetailOrdonnanceMedicDTO;
import sn.cmu.sitfac.service.mapper.DetailOrdonnanceMedicMapper;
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
import java.util.List;


import static sn.cmu.sitfac.web.rest.TestUtil.createFormattingConversionService;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Test class for the DetailOrdonnanceMedicResource REST controller.
 *
 * @see DetailOrdonnanceMedicResource
 */
@RunWith(SpringRunner.class)
@SpringBootTest(classes = SitfacApp.class)
public class DetailOrdonnanceMedicResourceIntTest {

    private static final Double DEFAULT_MONTANT = 1D;
    private static final Double UPDATED_MONTANT = 2D;

    private static final Long DEFAULT_MEDICAMENT_ID = 1L;
    private static final Long UPDATED_MEDICAMENT_ID = 2L;

    private static final Integer DEFAULT_QUANTITE_PRESCRITE = 1;
    private static final Integer UPDATED_QUANTITE_PRESCRITE = 2;

    private static final Integer DEFAULT_QUANTITE_FOURNIE = 1;
    private static final Integer UPDATED_QUANTITE_FOURNIE = 2;

    private static final String DEFAULT_POSOLOGIE = "AAAAAAAAAA";
    private static final String UPDATED_POSOLOGIE = "BBBBBBBBBB";

    @Autowired
    private DetailOrdonnanceMedicRepository detailOrdonnanceMedicRepository;

    @Autowired
    private DetailOrdonnanceMedicMapper detailOrdonnanceMedicMapper;

    @Autowired
    private DetailOrdonnanceMedicService detailOrdonnanceMedicService;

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

    private MockMvc restDetailOrdonnanceMedicMockMvc;

    private DetailOrdonnanceMedic detailOrdonnanceMedic;

    @Before
    public void setup() {
        MockitoAnnotations.initMocks(this);
        final DetailOrdonnanceMedicResource detailOrdonnanceMedicResource = new DetailOrdonnanceMedicResource(detailOrdonnanceMedicService);
        this.restDetailOrdonnanceMedicMockMvc = MockMvcBuilders.standaloneSetup(detailOrdonnanceMedicResource)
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
    public static DetailOrdonnanceMedic createEntity(EntityManager em) {
        DetailOrdonnanceMedic detailOrdonnanceMedic = new DetailOrdonnanceMedic()
            .montant(DEFAULT_MONTANT)
            .medicamentId(DEFAULT_MEDICAMENT_ID)
            .quantitePrescrite(DEFAULT_QUANTITE_PRESCRITE)
            .quantiteFournie(DEFAULT_QUANTITE_FOURNIE)
            .posologie(DEFAULT_POSOLOGIE);
        return detailOrdonnanceMedic;
    }

    @Before
    public void initTest() {
        detailOrdonnanceMedic = createEntity(em);
    }

    @Test
    @Transactional
    public void createDetailOrdonnanceMedic() throws Exception {
        int databaseSizeBeforeCreate = detailOrdonnanceMedicRepository.findAll().size();

        // Create the DetailOrdonnanceMedic
        DetailOrdonnanceMedicDTO detailOrdonnanceMedicDTO = detailOrdonnanceMedicMapper.toDto(detailOrdonnanceMedic);
        restDetailOrdonnanceMedicMockMvc.perform(post("/api/detail-ordonnance-medics")
            .contentType(TestUtil.APPLICATION_JSON_UTF8)
            .content(TestUtil.convertObjectToJsonBytes(detailOrdonnanceMedicDTO)))
            .andExpect(status().isCreated());

        // Validate the DetailOrdonnanceMedic in the database
        List<DetailOrdonnanceMedic> detailOrdonnanceMedicList = detailOrdonnanceMedicRepository.findAll();
        assertThat(detailOrdonnanceMedicList).hasSize(databaseSizeBeforeCreate + 1);
        DetailOrdonnanceMedic testDetailOrdonnanceMedic = detailOrdonnanceMedicList.get(detailOrdonnanceMedicList.size() - 1);
        assertThat(testDetailOrdonnanceMedic.getMontant()).isEqualTo(DEFAULT_MONTANT);
        assertThat(testDetailOrdonnanceMedic.getMedicamentId()).isEqualTo(DEFAULT_MEDICAMENT_ID);
        assertThat(testDetailOrdonnanceMedic.getQuantitePrescrite()).isEqualTo(DEFAULT_QUANTITE_PRESCRITE);
        assertThat(testDetailOrdonnanceMedic.getQuantiteFournie()).isEqualTo(DEFAULT_QUANTITE_FOURNIE);
        assertThat(testDetailOrdonnanceMedic.getPosologie()).isEqualTo(DEFAULT_POSOLOGIE);
    }

    @Test
    @Transactional
    public void createDetailOrdonnanceMedicWithExistingId() throws Exception {
        int databaseSizeBeforeCreate = detailOrdonnanceMedicRepository.findAll().size();

        // Create the DetailOrdonnanceMedic with an existing ID
        detailOrdonnanceMedic.setId(1L);
        DetailOrdonnanceMedicDTO detailOrdonnanceMedicDTO = detailOrdonnanceMedicMapper.toDto(detailOrdonnanceMedic);

        // An entity with an existing ID cannot be created, so this API call must fail
        restDetailOrdonnanceMedicMockMvc.perform(post("/api/detail-ordonnance-medics")
            .contentType(TestUtil.APPLICATION_JSON_UTF8)
            .content(TestUtil.convertObjectToJsonBytes(detailOrdonnanceMedicDTO)))
            .andExpect(status().isBadRequest());

        // Validate the DetailOrdonnanceMedic in the database
        List<DetailOrdonnanceMedic> detailOrdonnanceMedicList = detailOrdonnanceMedicRepository.findAll();
        assertThat(detailOrdonnanceMedicList).hasSize(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    public void getAllDetailOrdonnanceMedics() throws Exception {
        // Initialize the database
        detailOrdonnanceMedicRepository.saveAndFlush(detailOrdonnanceMedic);

        // Get all the detailOrdonnanceMedicList
        restDetailOrdonnanceMedicMockMvc.perform(get("/api/detail-ordonnance-medics?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_UTF8_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(detailOrdonnanceMedic.getId().intValue())))
            .andExpect(jsonPath("$.[*].montant").value(hasItem(DEFAULT_MONTANT.doubleValue())))
            .andExpect(jsonPath("$.[*].medicamentId").value(hasItem(DEFAULT_MEDICAMENT_ID.intValue())))
            .andExpect(jsonPath("$.[*].quantitePrescrite").value(hasItem(DEFAULT_QUANTITE_PRESCRITE)))
            .andExpect(jsonPath("$.[*].quantiteFournie").value(hasItem(DEFAULT_QUANTITE_FOURNIE)))
            .andExpect(jsonPath("$.[*].posologie").value(hasItem(DEFAULT_POSOLOGIE.toString())));
    }
    
    @Test
    @Transactional
    public void getDetailOrdonnanceMedic() throws Exception {
        // Initialize the database
        detailOrdonnanceMedicRepository.saveAndFlush(detailOrdonnanceMedic);

        // Get the detailOrdonnanceMedic
        restDetailOrdonnanceMedicMockMvc.perform(get("/api/detail-ordonnance-medics/{id}", detailOrdonnanceMedic.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_UTF8_VALUE))
            .andExpect(jsonPath("$.id").value(detailOrdonnanceMedic.getId().intValue()))
            .andExpect(jsonPath("$.montant").value(DEFAULT_MONTANT.doubleValue()))
            .andExpect(jsonPath("$.medicamentId").value(DEFAULT_MEDICAMENT_ID.intValue()))
            .andExpect(jsonPath("$.quantitePrescrite").value(DEFAULT_QUANTITE_PRESCRITE))
            .andExpect(jsonPath("$.quantiteFournie").value(DEFAULT_QUANTITE_FOURNIE))
            .andExpect(jsonPath("$.posologie").value(DEFAULT_POSOLOGIE.toString()));
    }

    @Test
    @Transactional
    public void getNonExistingDetailOrdonnanceMedic() throws Exception {
        // Get the detailOrdonnanceMedic
        restDetailOrdonnanceMedicMockMvc.perform(get("/api/detail-ordonnance-medics/{id}", Long.MAX_VALUE))
            .andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    public void updateDetailOrdonnanceMedic() throws Exception {
        // Initialize the database
        detailOrdonnanceMedicRepository.saveAndFlush(detailOrdonnanceMedic);

        int databaseSizeBeforeUpdate = detailOrdonnanceMedicRepository.findAll().size();

        // Update the detailOrdonnanceMedic
        DetailOrdonnanceMedic updatedDetailOrdonnanceMedic = detailOrdonnanceMedicRepository.findById(detailOrdonnanceMedic.getId()).get();
        // Disconnect from session so that the updates on updatedDetailOrdonnanceMedic are not directly saved in db
        em.detach(updatedDetailOrdonnanceMedic);
        updatedDetailOrdonnanceMedic
            .montant(UPDATED_MONTANT)
            .medicamentId(UPDATED_MEDICAMENT_ID)
            .quantitePrescrite(UPDATED_QUANTITE_PRESCRITE)
            .quantiteFournie(UPDATED_QUANTITE_FOURNIE)
            .posologie(UPDATED_POSOLOGIE);
        DetailOrdonnanceMedicDTO detailOrdonnanceMedicDTO = detailOrdonnanceMedicMapper.toDto(updatedDetailOrdonnanceMedic);

        restDetailOrdonnanceMedicMockMvc.perform(put("/api/detail-ordonnance-medics")
            .contentType(TestUtil.APPLICATION_JSON_UTF8)
            .content(TestUtil.convertObjectToJsonBytes(detailOrdonnanceMedicDTO)))
            .andExpect(status().isOk());

        // Validate the DetailOrdonnanceMedic in the database
        List<DetailOrdonnanceMedic> detailOrdonnanceMedicList = detailOrdonnanceMedicRepository.findAll();
        assertThat(detailOrdonnanceMedicList).hasSize(databaseSizeBeforeUpdate);
        DetailOrdonnanceMedic testDetailOrdonnanceMedic = detailOrdonnanceMedicList.get(detailOrdonnanceMedicList.size() - 1);
        assertThat(testDetailOrdonnanceMedic.getMontant()).isEqualTo(UPDATED_MONTANT);
        assertThat(testDetailOrdonnanceMedic.getMedicamentId()).isEqualTo(UPDATED_MEDICAMENT_ID);
        assertThat(testDetailOrdonnanceMedic.getQuantitePrescrite()).isEqualTo(UPDATED_QUANTITE_PRESCRITE);
        assertThat(testDetailOrdonnanceMedic.getQuantiteFournie()).isEqualTo(UPDATED_QUANTITE_FOURNIE);
        assertThat(testDetailOrdonnanceMedic.getPosologie()).isEqualTo(UPDATED_POSOLOGIE);
    }

    @Test
    @Transactional
    public void updateNonExistingDetailOrdonnanceMedic() throws Exception {
        int databaseSizeBeforeUpdate = detailOrdonnanceMedicRepository.findAll().size();

        // Create the DetailOrdonnanceMedic
        DetailOrdonnanceMedicDTO detailOrdonnanceMedicDTO = detailOrdonnanceMedicMapper.toDto(detailOrdonnanceMedic);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restDetailOrdonnanceMedicMockMvc.perform(put("/api/detail-ordonnance-medics")
            .contentType(TestUtil.APPLICATION_JSON_UTF8)
            .content(TestUtil.convertObjectToJsonBytes(detailOrdonnanceMedicDTO)))
            .andExpect(status().isBadRequest());

        // Validate the DetailOrdonnanceMedic in the database
        List<DetailOrdonnanceMedic> detailOrdonnanceMedicList = detailOrdonnanceMedicRepository.findAll();
        assertThat(detailOrdonnanceMedicList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    public void deleteDetailOrdonnanceMedic() throws Exception {
        // Initialize the database
        detailOrdonnanceMedicRepository.saveAndFlush(detailOrdonnanceMedic);

        int databaseSizeBeforeDelete = detailOrdonnanceMedicRepository.findAll().size();

        // Delete the detailOrdonnanceMedic
        restDetailOrdonnanceMedicMockMvc.perform(delete("/api/detail-ordonnance-medics/{id}", detailOrdonnanceMedic.getId())
            .accept(TestUtil.APPLICATION_JSON_UTF8))
            .andExpect(status().isOk());

        // Validate the database is empty
        List<DetailOrdonnanceMedic> detailOrdonnanceMedicList = detailOrdonnanceMedicRepository.findAll();
        assertThat(detailOrdonnanceMedicList).hasSize(databaseSizeBeforeDelete - 1);
    }

    @Test
    @Transactional
    public void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(DetailOrdonnanceMedic.class);
        DetailOrdonnanceMedic detailOrdonnanceMedic1 = new DetailOrdonnanceMedic();
        detailOrdonnanceMedic1.setId(1L);
        DetailOrdonnanceMedic detailOrdonnanceMedic2 = new DetailOrdonnanceMedic();
        detailOrdonnanceMedic2.setId(detailOrdonnanceMedic1.getId());
        assertThat(detailOrdonnanceMedic1).isEqualTo(detailOrdonnanceMedic2);
        detailOrdonnanceMedic2.setId(2L);
        assertThat(detailOrdonnanceMedic1).isNotEqualTo(detailOrdonnanceMedic2);
        detailOrdonnanceMedic1.setId(null);
        assertThat(detailOrdonnanceMedic1).isNotEqualTo(detailOrdonnanceMedic2);
    }

    @Test
    @Transactional
    public void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(DetailOrdonnanceMedicDTO.class);
        DetailOrdonnanceMedicDTO detailOrdonnanceMedicDTO1 = new DetailOrdonnanceMedicDTO();
        detailOrdonnanceMedicDTO1.setId(1L);
        DetailOrdonnanceMedicDTO detailOrdonnanceMedicDTO2 = new DetailOrdonnanceMedicDTO();
        assertThat(detailOrdonnanceMedicDTO1).isNotEqualTo(detailOrdonnanceMedicDTO2);
        detailOrdonnanceMedicDTO2.setId(detailOrdonnanceMedicDTO1.getId());
        assertThat(detailOrdonnanceMedicDTO1).isEqualTo(detailOrdonnanceMedicDTO2);
        detailOrdonnanceMedicDTO2.setId(2L);
        assertThat(detailOrdonnanceMedicDTO1).isNotEqualTo(detailOrdonnanceMedicDTO2);
        detailOrdonnanceMedicDTO1.setId(null);
        assertThat(detailOrdonnanceMedicDTO1).isNotEqualTo(detailOrdonnanceMedicDTO2);
    }

    @Test
    @Transactional
    public void testEntityFromId() {
        assertThat(detailOrdonnanceMedicMapper.fromId(42L).getId()).isEqualTo(42);
        assertThat(detailOrdonnanceMedicMapper.fromId(null)).isNull();
    }
}
