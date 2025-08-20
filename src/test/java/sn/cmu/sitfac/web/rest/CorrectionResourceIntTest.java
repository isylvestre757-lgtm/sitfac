package sn.cmu.sitfac.web.rest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;
import javax.persistence.EntityManager;

import org.junit.Before;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import sn.cmu.sitfac.SitfacApp;
import sn.cmu.sitfac.domain.Correction;
import sn.cmu.sitfac.repository.CorrectionRepository;
import sn.cmu.sitfac.service.dto.CorrectionDTO;
import sn.cmu.sitfac.service.mapper.CorrectionMapper;

/**
 * Integration tests for the {@link CorrectionResource} REST controller.
 */
@SpringBootTest(classes = SitfacApp.class)
@AutoConfigureMockMvc
@WithMockUser
class CorrectionResourceIntTest {

    private static final Long DEFAULT_FACTURE_GLOBALE_ID = 1L;
    private static final Long UPDATED_FACTURE_GLOBALE_ID = 2L;

    private static final Long DEFAULT_FACTURE_INDIVIDUEL_ID = 1L;
    private static final Long UPDATED_FACTURE_INDIVIDUEL_ID = 2L;

    private static final Long DEFAULT_NOUVELLE_FACTURE_INDIV_ID = 1L;
    private static final Long UPDATED_NOUVELLE_FACTURE_INDIV_ID = 2L;

    private static final Long DEFAULT_USER_INSERT = 1L;
    private static final Long UPDATED_USER_INSERT = 2L;

    private static final Instant DEFAULT_DATE_INSERT = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_DATE_INSERT = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String ENTITY_API_URL = "/api/corrections";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong count = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private CorrectionRepository correctionRepository;

    @Autowired
    private CorrectionMapper correctionMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restCorrectionMockMvc;

    private Correction correction;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Correction createEntity(EntityManager em) {
        Correction correction = new Correction()
            .factureGlobaleId(DEFAULT_FACTURE_GLOBALE_ID)
            .factureIndividuelId(DEFAULT_FACTURE_INDIVIDUEL_ID)
            .nouvelleFactureIndivId(DEFAULT_NOUVELLE_FACTURE_INDIV_ID)
            .userInsert(DEFAULT_USER_INSERT)
            .dateInsert(DEFAULT_DATE_INSERT);
        return correction;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Correction createUpdatedEntity(EntityManager em) {
        Correction correction = new Correction()
            .factureGlobaleId(UPDATED_FACTURE_GLOBALE_ID)
            .factureIndividuelId(UPDATED_FACTURE_INDIVIDUEL_ID)
            .nouvelleFactureIndivId(UPDATED_NOUVELLE_FACTURE_INDIV_ID)
            .userInsert(UPDATED_USER_INSERT)
            .dateInsert(UPDATED_DATE_INSERT);
        return correction;
    }

    @Before
    public void initTest() {
        correction = createEntity(em);
    }

    @Test
    @Transactional
    void createCorrection() throws Exception {
        int databaseSizeBeforeCreate = correctionRepository.findAll().size();
        // Create the Correction
        CorrectionDTO correctionDTO = correctionMapper.toDto(correction);
        restCorrectionMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(correctionDTO)))
            .andExpect(status().isCreated());

        // Validate the Correction in the database
        List<Correction> correctionList = correctionRepository.findAll();
        assertThat(correctionList).hasSize(databaseSizeBeforeCreate + 1);
        Correction testCorrection = correctionList.get(correctionList.size() - 1);
        assertThat(testCorrection.getFactureGlobaleId()).isEqualTo(DEFAULT_FACTURE_GLOBALE_ID);
        assertThat(testCorrection.getFactureIndividuelId()).isEqualTo(DEFAULT_FACTURE_INDIVIDUEL_ID);
        assertThat(testCorrection.getNouvelleFactureIndivId()).isEqualTo(DEFAULT_NOUVELLE_FACTURE_INDIV_ID);
        assertThat(testCorrection.getUserInsert()).isEqualTo(DEFAULT_USER_INSERT);
        assertThat(testCorrection.getDateInsert()).isEqualTo(DEFAULT_DATE_INSERT);
    }

    @Test
    @Transactional
    void createCorrectionWithExistingId() throws Exception {
        // Create the Correction with an existing ID
        correction.setId(1L);
        CorrectionDTO correctionDTO = correctionMapper.toDto(correction);

        int databaseSizeBeforeCreate = correctionRepository.findAll().size();

        // An entity with an existing ID cannot be created, so this API call must fail
        restCorrectionMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(correctionDTO)))
            .andExpect(status().isBadRequest());

        // Validate the Correction in the database
        List<Correction> correctionList = correctionRepository.findAll();
        assertThat(correctionList).hasSize(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllCorrections() throws Exception {
        // Initialize the database
        correctionRepository.saveAndFlush(correction);

        // Get all the correctionList
        restCorrectionMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(correction.getId().intValue())))
            .andExpect(jsonPath("$.[*].factureGlobaleId").value(hasItem(DEFAULT_FACTURE_GLOBALE_ID.intValue())))
            .andExpect(jsonPath("$.[*].factureIndividuelId").value(hasItem(DEFAULT_FACTURE_INDIVIDUEL_ID.intValue())))
            .andExpect(jsonPath("$.[*].nouvelleFactureIndivId").value(hasItem(DEFAULT_NOUVELLE_FACTURE_INDIV_ID.intValue())))
            .andExpect(jsonPath("$.[*].userInsert").value(hasItem(DEFAULT_USER_INSERT.intValue())))
            .andExpect(jsonPath("$.[*].dateInsert").value(hasItem(DEFAULT_DATE_INSERT.toString())));
    }

    @Test
    @Transactional
    void getCorrection() throws Exception {
        // Initialize the database
        correctionRepository.saveAndFlush(correction);

        // Get the correction
        restCorrectionMockMvc
            .perform(get(ENTITY_API_URL_ID, correction.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(correction.getId().intValue()))
            .andExpect(jsonPath("$.factureGlobaleId").value(DEFAULT_FACTURE_GLOBALE_ID.intValue()))
            .andExpect(jsonPath("$.factureIndividuelId").value(DEFAULT_FACTURE_INDIVIDUEL_ID.intValue()))
            .andExpect(jsonPath("$.nouvelleFactureIndivId").value(DEFAULT_NOUVELLE_FACTURE_INDIV_ID.intValue()))
            .andExpect(jsonPath("$.userInsert").value(DEFAULT_USER_INSERT.intValue()))
            .andExpect(jsonPath("$.dateInsert").value(DEFAULT_DATE_INSERT.toString()));
    }

    @Test
    @Transactional
    void getNonExistingCorrection() throws Exception {
        // Get the correction
        restCorrectionMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putNewCorrection() throws Exception {
        // Initialize the database
        correctionRepository.saveAndFlush(correction);

        int databaseSizeBeforeUpdate = correctionRepository.findAll().size();

        // Update the correction
        Correction updatedCorrection = correctionRepository.findById(correction.getId()).get();
        // Disconnect from session so that the updates on updatedCorrection are not directly saved in db
        em.detach(updatedCorrection);
        updatedCorrection
            .factureGlobaleId(UPDATED_FACTURE_GLOBALE_ID)
            .factureIndividuelId(UPDATED_FACTURE_INDIVIDUEL_ID)
            .nouvelleFactureIndivId(UPDATED_NOUVELLE_FACTURE_INDIV_ID)
            .userInsert(UPDATED_USER_INSERT)
            .dateInsert(UPDATED_DATE_INSERT);
        CorrectionDTO correctionDTO = correctionMapper.toDto(updatedCorrection);

        restCorrectionMockMvc
            .perform(
                put(ENTITY_API_URL_ID, correctionDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(correctionDTO))
            )
            .andExpect(status().isOk());

        // Validate the Correction in the database
        List<Correction> correctionList = correctionRepository.findAll();
        assertThat(correctionList).hasSize(databaseSizeBeforeUpdate);
        Correction testCorrection = correctionList.get(correctionList.size() - 1);
        assertThat(testCorrection.getFactureGlobaleId()).isEqualTo(UPDATED_FACTURE_GLOBALE_ID);
        assertThat(testCorrection.getFactureIndividuelId()).isEqualTo(UPDATED_FACTURE_INDIVIDUEL_ID);
        assertThat(testCorrection.getNouvelleFactureIndivId()).isEqualTo(UPDATED_NOUVELLE_FACTURE_INDIV_ID);
        assertThat(testCorrection.getUserInsert()).isEqualTo(UPDATED_USER_INSERT);
        assertThat(testCorrection.getDateInsert()).isEqualTo(UPDATED_DATE_INSERT);
    }

    @Test
    @Transactional
    void putNonExistingCorrection() throws Exception {
        int databaseSizeBeforeUpdate = correctionRepository.findAll().size();
        correction.setId(count.incrementAndGet());

        // Create the Correction
        CorrectionDTO correctionDTO = correctionMapper.toDto(correction);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restCorrectionMockMvc
            .perform(
                put(ENTITY_API_URL_ID, correctionDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(correctionDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Correction in the database
        List<Correction> correctionList = correctionRepository.findAll();
        assertThat(correctionList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchCorrection() throws Exception {
        int databaseSizeBeforeUpdate = correctionRepository.findAll().size();
        correction.setId(count.incrementAndGet());

        // Create the Correction
        CorrectionDTO correctionDTO = correctionMapper.toDto(correction);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCorrectionMockMvc
            .perform(
                put(ENTITY_API_URL_ID, count.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(correctionDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Correction in the database
        List<Correction> correctionList = correctionRepository.findAll();
        assertThat(correctionList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamCorrection() throws Exception {
        int databaseSizeBeforeUpdate = correctionRepository.findAll().size();
        correction.setId(count.incrementAndGet());

        // Create the Correction
        CorrectionDTO correctionDTO = correctionMapper.toDto(correction);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCorrectionMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(correctionDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Correction in the database
        List<Correction> correctionList = correctionRepository.findAll();
        assertThat(correctionList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateCorrectionWithPatch() throws Exception {
        // Initialize the database
        correctionRepository.saveAndFlush(correction);

        int databaseSizeBeforeUpdate = correctionRepository.findAll().size();

        // Update the correction using partial update
        Correction partialUpdatedCorrection = new Correction();
        partialUpdatedCorrection.setId(correction.getId());

        partialUpdatedCorrection.factureIndividuelId(UPDATED_FACTURE_INDIVIDUEL_ID);

        restCorrectionMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedCorrection.getId())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedCorrection))
            )
            .andExpect(status().isOk());

        // Validate the Correction in the database
        List<Correction> correctionList = correctionRepository.findAll();
        assertThat(correctionList).hasSize(databaseSizeBeforeUpdate);
        Correction testCorrection = correctionList.get(correctionList.size() - 1);
        assertThat(testCorrection.getFactureGlobaleId()).isEqualTo(DEFAULT_FACTURE_GLOBALE_ID);
        assertThat(testCorrection.getFactureIndividuelId()).isEqualTo(UPDATED_FACTURE_INDIVIDUEL_ID);
        assertThat(testCorrection.getNouvelleFactureIndivId()).isEqualTo(DEFAULT_NOUVELLE_FACTURE_INDIV_ID);
        assertThat(testCorrection.getUserInsert()).isEqualTo(DEFAULT_USER_INSERT);
        assertThat(testCorrection.getDateInsert()).isEqualTo(DEFAULT_DATE_INSERT);
    }

    @Test
    @Transactional
    void fullUpdateCorrectionWithPatch() throws Exception {
        // Initialize the database
        correctionRepository.saveAndFlush(correction);

        int databaseSizeBeforeUpdate = correctionRepository.findAll().size();

        // Update the correction using partial update
        Correction partialUpdatedCorrection = new Correction();
        partialUpdatedCorrection.setId(correction.getId());

        partialUpdatedCorrection
            .factureGlobaleId(UPDATED_FACTURE_GLOBALE_ID)
            .factureIndividuelId(UPDATED_FACTURE_INDIVIDUEL_ID)
            .nouvelleFactureIndivId(UPDATED_NOUVELLE_FACTURE_INDIV_ID)
            .userInsert(UPDATED_USER_INSERT)
            .dateInsert(UPDATED_DATE_INSERT);

        restCorrectionMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedCorrection.getId())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedCorrection))
            )
            .andExpect(status().isOk());

        // Validate the Correction in the database
        List<Correction> correctionList = correctionRepository.findAll();
        assertThat(correctionList).hasSize(databaseSizeBeforeUpdate);
        Correction testCorrection = correctionList.get(correctionList.size() - 1);
        assertThat(testCorrection.getFactureGlobaleId()).isEqualTo(UPDATED_FACTURE_GLOBALE_ID);
        assertThat(testCorrection.getFactureIndividuelId()).isEqualTo(UPDATED_FACTURE_INDIVIDUEL_ID);
        assertThat(testCorrection.getNouvelleFactureIndivId()).isEqualTo(UPDATED_NOUVELLE_FACTURE_INDIV_ID);
        assertThat(testCorrection.getUserInsert()).isEqualTo(UPDATED_USER_INSERT);
        assertThat(testCorrection.getDateInsert()).isEqualTo(UPDATED_DATE_INSERT);
    }

    @Test
    @Transactional
    void patchNonExistingCorrection() throws Exception {
        int databaseSizeBeforeUpdate = correctionRepository.findAll().size();
        correction.setId(count.incrementAndGet());

        // Create the Correction
        CorrectionDTO correctionDTO = correctionMapper.toDto(correction);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restCorrectionMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, correctionDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(correctionDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Correction in the database
        List<Correction> correctionList = correctionRepository.findAll();
        assertThat(correctionList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchCorrection() throws Exception {
        int databaseSizeBeforeUpdate = correctionRepository.findAll().size();
        correction.setId(count.incrementAndGet());

        // Create the Correction
        CorrectionDTO correctionDTO = correctionMapper.toDto(correction);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCorrectionMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, count.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(correctionDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Correction in the database
        List<Correction> correctionList = correctionRepository.findAll();
        assertThat(correctionList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamCorrection() throws Exception {
        int databaseSizeBeforeUpdate = correctionRepository.findAll().size();
        correction.setId(count.incrementAndGet());

        // Create the Correction
        CorrectionDTO correctionDTO = correctionMapper.toDto(correction);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCorrectionMockMvc
            .perform(
                patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(TestUtil.convertObjectToJsonBytes(correctionDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the Correction in the database
        List<Correction> correctionList = correctionRepository.findAll();
        assertThat(correctionList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteCorrection() throws Exception {
        // Initialize the database
        correctionRepository.saveAndFlush(correction);

        int databaseSizeBeforeDelete = correctionRepository.findAll().size();

        // Delete the correction
        restCorrectionMockMvc
            .perform(delete(ENTITY_API_URL_ID, correction.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        List<Correction> correctionList = correctionRepository.findAll();
        assertThat(correctionList).hasSize(databaseSizeBeforeDelete - 1);
    }
}
