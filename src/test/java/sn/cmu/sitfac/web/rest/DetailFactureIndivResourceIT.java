package sn.cmu.sitfac.web.rest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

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
import sn.cmu.sitfac.domain.DetailFactureIndiv;
import sn.cmu.sitfac.repository.DetailFactureIndivRepository;
import sn.cmu.sitfac.service.dto.DetailFactureIndivDTO;
import sn.cmu.sitfac.service.mapper.DetailFactureIndivMapper;

/**
 * Integration tests for the {@link DetailFactureIndivResource} REST controller.
 */
@SpringBootTest(classes = SitfacApp.class)
@AutoConfigureMockMvc
@WithMockUser
class DetailFactureIndivResourceIT {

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

    private static final String ENTITY_API_URL = "/api/detail-facture-indivs";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong count = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private DetailFactureIndivRepository detailFactureIndivRepository;

    @Autowired
    private DetailFactureIndivMapper detailFactureIndivMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restDetailFactureIndivMockMvc;

    private DetailFactureIndiv detailFactureIndiv;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static DetailFactureIndiv createEntity(EntityManager em) {
        DetailFactureIndiv detailFactureIndiv = new DetailFactureIndiv()
            .accompagnantNom(DEFAULT_ACCOMPAGNANT_NOM)
            .accompagnantPrenom(DEFAULT_ACCOMPAGNANT_PRENOM)
            .accompagnantCni(DEFAULT_ACCOMPAGNANT_CNI)
            .accompagnantRelation(DEFAULT_ACCOMPAGNANT_RELATION)
            .accompagnantTel(DEFAULT_ACCOMPAGNANT_TEL);
        return detailFactureIndiv;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static DetailFactureIndiv createUpdatedEntity(EntityManager em) {
        DetailFactureIndiv detailFactureIndiv = new DetailFactureIndiv()
            .accompagnantNom(UPDATED_ACCOMPAGNANT_NOM)
            .accompagnantPrenom(UPDATED_ACCOMPAGNANT_PRENOM)
            .accompagnantCni(UPDATED_ACCOMPAGNANT_CNI)
            .accompagnantRelation(UPDATED_ACCOMPAGNANT_RELATION)
            .accompagnantTel(UPDATED_ACCOMPAGNANT_TEL);
        return detailFactureIndiv;
    }

    @Before
    public void initTest() {
        detailFactureIndiv = createEntity(em);
    }

    @Test
    @Transactional
    void createDetailFactureIndiv() throws Exception {
        int databaseSizeBeforeCreate = detailFactureIndivRepository.findAll().size();
        // Create the DetailFactureIndiv
        DetailFactureIndivDTO detailFactureIndivDTO = detailFactureIndivMapper.toDto(detailFactureIndiv);
        restDetailFactureIndivMockMvc
            .perform(
                post(ENTITY_API_URL)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(detailFactureIndivDTO))
            )
            .andExpect(status().isCreated());

        // Validate the DetailFactureIndiv in the database
        List<DetailFactureIndiv> detailFactureIndivList = detailFactureIndivRepository.findAll();
        assertThat(detailFactureIndivList).hasSize(databaseSizeBeforeCreate + 1);
        DetailFactureIndiv testDetailFactureIndiv = detailFactureIndivList.get(detailFactureIndivList.size() - 1);
        assertThat(testDetailFactureIndiv.getAccompagnantNom()).isEqualTo(DEFAULT_ACCOMPAGNANT_NOM);
        assertThat(testDetailFactureIndiv.getAccompagnantPrenom()).isEqualTo(DEFAULT_ACCOMPAGNANT_PRENOM);
        assertThat(testDetailFactureIndiv.getAccompagnantCni()).isEqualTo(DEFAULT_ACCOMPAGNANT_CNI);
        assertThat(testDetailFactureIndiv.getAccompagnantRelation()).isEqualTo(DEFAULT_ACCOMPAGNANT_RELATION);
        assertThat(testDetailFactureIndiv.getAccompagnantTel()).isEqualTo(DEFAULT_ACCOMPAGNANT_TEL);
    }

    @Test
    @Transactional
    void createDetailFactureIndivWithExistingId() throws Exception {
        // Create the DetailFactureIndiv with an existing ID
        detailFactureIndiv.setId(1L);
        DetailFactureIndivDTO detailFactureIndivDTO = detailFactureIndivMapper.toDto(detailFactureIndiv);

        int databaseSizeBeforeCreate = detailFactureIndivRepository.findAll().size();

        // An entity with an existing ID cannot be created, so this API call must fail
        restDetailFactureIndivMockMvc
            .perform(
                post(ENTITY_API_URL)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(detailFactureIndivDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the DetailFactureIndiv in the database
        List<DetailFactureIndiv> detailFactureIndivList = detailFactureIndivRepository.findAll();
        assertThat(detailFactureIndivList).hasSize(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllDetailFactureIndivs() throws Exception {
        // Initialize the database
        detailFactureIndivRepository.saveAndFlush(detailFactureIndiv);

        // Get all the detailFactureIndivList
        restDetailFactureIndivMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(detailFactureIndiv.getId().intValue())))
            .andExpect(jsonPath("$.[*].accompagnantNom").value(hasItem(DEFAULT_ACCOMPAGNANT_NOM)))
            .andExpect(jsonPath("$.[*].accompagnantPrenom").value(hasItem(DEFAULT_ACCOMPAGNANT_PRENOM)))
            .andExpect(jsonPath("$.[*].accompagnantCni").value(hasItem(DEFAULT_ACCOMPAGNANT_CNI)))
            .andExpect(jsonPath("$.[*].accompagnantRelation").value(hasItem(DEFAULT_ACCOMPAGNANT_RELATION)))
            .andExpect(jsonPath("$.[*].accompagnantTel").value(hasItem(DEFAULT_ACCOMPAGNANT_TEL)));
    }

    @Test
    @Transactional
    void getDetailFactureIndiv() throws Exception {
        // Initialize the database
        detailFactureIndivRepository.saveAndFlush(detailFactureIndiv);

        // Get the detailFactureIndiv
        restDetailFactureIndivMockMvc
            .perform(get(ENTITY_API_URL_ID, detailFactureIndiv.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(detailFactureIndiv.getId().intValue()))
            .andExpect(jsonPath("$.accompagnantNom").value(DEFAULT_ACCOMPAGNANT_NOM))
            .andExpect(jsonPath("$.accompagnantPrenom").value(DEFAULT_ACCOMPAGNANT_PRENOM))
            .andExpect(jsonPath("$.accompagnantCni").value(DEFAULT_ACCOMPAGNANT_CNI))
            .andExpect(jsonPath("$.accompagnantRelation").value(DEFAULT_ACCOMPAGNANT_RELATION))
            .andExpect(jsonPath("$.accompagnantTel").value(DEFAULT_ACCOMPAGNANT_TEL));
    }

    @Test
    @Transactional
    void getNonExistingDetailFactureIndiv() throws Exception {
        // Get the detailFactureIndiv
        restDetailFactureIndivMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putNewDetailFactureIndiv() throws Exception {
        // Initialize the database
        detailFactureIndivRepository.saveAndFlush(detailFactureIndiv);

        int databaseSizeBeforeUpdate = detailFactureIndivRepository.findAll().size();

        // Update the detailFactureIndiv
        DetailFactureIndiv updatedDetailFactureIndiv = detailFactureIndivRepository.findById(detailFactureIndiv.getId()).get();
        // Disconnect from session so that the updates on updatedDetailFactureIndiv are not directly saved in db
        em.detach(updatedDetailFactureIndiv);
        updatedDetailFactureIndiv
            .accompagnantNom(UPDATED_ACCOMPAGNANT_NOM)
            .accompagnantPrenom(UPDATED_ACCOMPAGNANT_PRENOM)
            .accompagnantCni(UPDATED_ACCOMPAGNANT_CNI)
            .accompagnantRelation(UPDATED_ACCOMPAGNANT_RELATION)
            .accompagnantTel(UPDATED_ACCOMPAGNANT_TEL);
        DetailFactureIndivDTO detailFactureIndivDTO = detailFactureIndivMapper.toDto(updatedDetailFactureIndiv);

        restDetailFactureIndivMockMvc
            .perform(
                put(ENTITY_API_URL_ID, detailFactureIndivDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(detailFactureIndivDTO))
            )
            .andExpect(status().isOk());

        // Validate the DetailFactureIndiv in the database
        List<DetailFactureIndiv> detailFactureIndivList = detailFactureIndivRepository.findAll();
        assertThat(detailFactureIndivList).hasSize(databaseSizeBeforeUpdate);
        DetailFactureIndiv testDetailFactureIndiv = detailFactureIndivList.get(detailFactureIndivList.size() - 1);
        assertThat(testDetailFactureIndiv.getAccompagnantNom()).isEqualTo(UPDATED_ACCOMPAGNANT_NOM);
        assertThat(testDetailFactureIndiv.getAccompagnantPrenom()).isEqualTo(UPDATED_ACCOMPAGNANT_PRENOM);
        assertThat(testDetailFactureIndiv.getAccompagnantCni()).isEqualTo(UPDATED_ACCOMPAGNANT_CNI);
        assertThat(testDetailFactureIndiv.getAccompagnantRelation()).isEqualTo(UPDATED_ACCOMPAGNANT_RELATION);
        assertThat(testDetailFactureIndiv.getAccompagnantTel()).isEqualTo(UPDATED_ACCOMPAGNANT_TEL);
    }

    @Test
    @Transactional
    void putNonExistingDetailFactureIndiv() throws Exception {
        int databaseSizeBeforeUpdate = detailFactureIndivRepository.findAll().size();
        detailFactureIndiv.setId(count.incrementAndGet());

        // Create the DetailFactureIndiv
        DetailFactureIndivDTO detailFactureIndivDTO = detailFactureIndivMapper.toDto(detailFactureIndiv);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restDetailFactureIndivMockMvc
            .perform(
                put(ENTITY_API_URL_ID, detailFactureIndivDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(detailFactureIndivDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the DetailFactureIndiv in the database
        List<DetailFactureIndiv> detailFactureIndivList = detailFactureIndivRepository.findAll();
        assertThat(detailFactureIndivList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchDetailFactureIndiv() throws Exception {
        int databaseSizeBeforeUpdate = detailFactureIndivRepository.findAll().size();
        detailFactureIndiv.setId(count.incrementAndGet());

        // Create the DetailFactureIndiv
        DetailFactureIndivDTO detailFactureIndivDTO = detailFactureIndivMapper.toDto(detailFactureIndiv);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDetailFactureIndivMockMvc
            .perform(
                put(ENTITY_API_URL_ID, count.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(detailFactureIndivDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the DetailFactureIndiv in the database
        List<DetailFactureIndiv> detailFactureIndivList = detailFactureIndivRepository.findAll();
        assertThat(detailFactureIndivList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamDetailFactureIndiv() throws Exception {
        int databaseSizeBeforeUpdate = detailFactureIndivRepository.findAll().size();
        detailFactureIndiv.setId(count.incrementAndGet());

        // Create the DetailFactureIndiv
        DetailFactureIndivDTO detailFactureIndivDTO = detailFactureIndivMapper.toDto(detailFactureIndiv);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDetailFactureIndivMockMvc
            .perform(
                put(ENTITY_API_URL)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(detailFactureIndivDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the DetailFactureIndiv in the database
        List<DetailFactureIndiv> detailFactureIndivList = detailFactureIndivRepository.findAll();
        assertThat(detailFactureIndivList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateDetailFactureIndivWithPatch() throws Exception {
        // Initialize the database
        detailFactureIndivRepository.saveAndFlush(detailFactureIndiv);

        int databaseSizeBeforeUpdate = detailFactureIndivRepository.findAll().size();

        // Update the detailFactureIndiv using partial update
        DetailFactureIndiv partialUpdatedDetailFactureIndiv = new DetailFactureIndiv();
        partialUpdatedDetailFactureIndiv.setId(detailFactureIndiv.getId());

        partialUpdatedDetailFactureIndiv.accompagnantRelation(UPDATED_ACCOMPAGNANT_RELATION).accompagnantTel(UPDATED_ACCOMPAGNANT_TEL);

        restDetailFactureIndivMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedDetailFactureIndiv.getId())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedDetailFactureIndiv))
            )
            .andExpect(status().isOk());

        // Validate the DetailFactureIndiv in the database
        List<DetailFactureIndiv> detailFactureIndivList = detailFactureIndivRepository.findAll();
        assertThat(detailFactureIndivList).hasSize(databaseSizeBeforeUpdate);
        DetailFactureIndiv testDetailFactureIndiv = detailFactureIndivList.get(detailFactureIndivList.size() - 1);
        assertThat(testDetailFactureIndiv.getAccompagnantNom()).isEqualTo(DEFAULT_ACCOMPAGNANT_NOM);
        assertThat(testDetailFactureIndiv.getAccompagnantPrenom()).isEqualTo(DEFAULT_ACCOMPAGNANT_PRENOM);
        assertThat(testDetailFactureIndiv.getAccompagnantCni()).isEqualTo(DEFAULT_ACCOMPAGNANT_CNI);
        assertThat(testDetailFactureIndiv.getAccompagnantRelation()).isEqualTo(UPDATED_ACCOMPAGNANT_RELATION);
        assertThat(testDetailFactureIndiv.getAccompagnantTel()).isEqualTo(UPDATED_ACCOMPAGNANT_TEL);
    }

    @Test
    @Transactional
    void fullUpdateDetailFactureIndivWithPatch() throws Exception {
        // Initialize the database
        detailFactureIndivRepository.saveAndFlush(detailFactureIndiv);

        int databaseSizeBeforeUpdate = detailFactureIndivRepository.findAll().size();

        // Update the detailFactureIndiv using partial update
        DetailFactureIndiv partialUpdatedDetailFactureIndiv = new DetailFactureIndiv();
        partialUpdatedDetailFactureIndiv.setId(detailFactureIndiv.getId());

        partialUpdatedDetailFactureIndiv
            .accompagnantNom(UPDATED_ACCOMPAGNANT_NOM)
            .accompagnantPrenom(UPDATED_ACCOMPAGNANT_PRENOM)
            .accompagnantCni(UPDATED_ACCOMPAGNANT_CNI)
            .accompagnantRelation(UPDATED_ACCOMPAGNANT_RELATION)
            .accompagnantTel(UPDATED_ACCOMPAGNANT_TEL);

        restDetailFactureIndivMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedDetailFactureIndiv.getId())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedDetailFactureIndiv))
            )
            .andExpect(status().isOk());

        // Validate the DetailFactureIndiv in the database
        List<DetailFactureIndiv> detailFactureIndivList = detailFactureIndivRepository.findAll();
        assertThat(detailFactureIndivList).hasSize(databaseSizeBeforeUpdate);
        DetailFactureIndiv testDetailFactureIndiv = detailFactureIndivList.get(detailFactureIndivList.size() - 1);
        assertThat(testDetailFactureIndiv.getAccompagnantNom()).isEqualTo(UPDATED_ACCOMPAGNANT_NOM);
        assertThat(testDetailFactureIndiv.getAccompagnantPrenom()).isEqualTo(UPDATED_ACCOMPAGNANT_PRENOM);
        assertThat(testDetailFactureIndiv.getAccompagnantCni()).isEqualTo(UPDATED_ACCOMPAGNANT_CNI);
        assertThat(testDetailFactureIndiv.getAccompagnantRelation()).isEqualTo(UPDATED_ACCOMPAGNANT_RELATION);
        assertThat(testDetailFactureIndiv.getAccompagnantTel()).isEqualTo(UPDATED_ACCOMPAGNANT_TEL);
    }

    @Test
    @Transactional
    void patchNonExistingDetailFactureIndiv() throws Exception {
        int databaseSizeBeforeUpdate = detailFactureIndivRepository.findAll().size();
        detailFactureIndiv.setId(count.incrementAndGet());

        // Create the DetailFactureIndiv
        DetailFactureIndivDTO detailFactureIndivDTO = detailFactureIndivMapper.toDto(detailFactureIndiv);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restDetailFactureIndivMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, detailFactureIndivDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(detailFactureIndivDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the DetailFactureIndiv in the database
        List<DetailFactureIndiv> detailFactureIndivList = detailFactureIndivRepository.findAll();
        assertThat(detailFactureIndivList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchDetailFactureIndiv() throws Exception {
        int databaseSizeBeforeUpdate = detailFactureIndivRepository.findAll().size();
        detailFactureIndiv.setId(count.incrementAndGet());

        // Create the DetailFactureIndiv
        DetailFactureIndivDTO detailFactureIndivDTO = detailFactureIndivMapper.toDto(detailFactureIndiv);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDetailFactureIndivMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, count.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(detailFactureIndivDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the DetailFactureIndiv in the database
        List<DetailFactureIndiv> detailFactureIndivList = detailFactureIndivRepository.findAll();
        assertThat(detailFactureIndivList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamDetailFactureIndiv() throws Exception {
        int databaseSizeBeforeUpdate = detailFactureIndivRepository.findAll().size();
        detailFactureIndiv.setId(count.incrementAndGet());

        // Create the DetailFactureIndiv
        DetailFactureIndivDTO detailFactureIndivDTO = detailFactureIndivMapper.toDto(detailFactureIndiv);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDetailFactureIndivMockMvc
            .perform(
                patch(ENTITY_API_URL)
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(detailFactureIndivDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the DetailFactureIndiv in the database
        List<DetailFactureIndiv> detailFactureIndivList = detailFactureIndivRepository.findAll();
        assertThat(detailFactureIndivList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteDetailFactureIndiv() throws Exception {
        // Initialize the database
        detailFactureIndivRepository.saveAndFlush(detailFactureIndiv);

        int databaseSizeBeforeDelete = detailFactureIndivRepository.findAll().size();

        // Delete the detailFactureIndiv
        restDetailFactureIndivMockMvc
            .perform(delete(ENTITY_API_URL_ID, detailFactureIndiv.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        List<DetailFactureIndiv> detailFactureIndivList = detailFactureIndivRepository.findAll();
        assertThat(detailFactureIndivList).hasSize(databaseSizeBeforeDelete - 1);
    }
}
