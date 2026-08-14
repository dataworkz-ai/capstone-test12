package com.dw.agentapp.web.rest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.dw.agentapp.IntegrationTest;
import com.dw.agentapp.domain.TestUserReferral;
import com.dw.agentapp.repository.TestUserReferralRepository;
import com.dw.agentapp.service.dto.TestUserReferralDTO;
import com.dw.agentapp.service.mapper.TestUserReferralMapper;
import jakarta.persistence.EntityManager;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

/**
 * Integration tests for the {@link TestUserReferralResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
class TestUserReferralResourceIT {

    private static final Instant DEFAULT_CREATED_AT = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_AT = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_EXPIRES_AT = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_EXPIRES_AT = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final Long DEFAULT_IS_ACTIVE = 1L;
    private static final Long UPDATED_IS_ACTIVE = 2L;

    private static final String DEFAULT_REFERRAL_CODE = "AAAAAAAAAA";
    private static final String UPDATED_REFERRAL_CODE = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/v1/test-user-referrals";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{referrerId}";

    private static Random random = new Random();
    private static AtomicLong count = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private TestUserReferralRepository testUserReferralRepository;

    @Autowired
    private TestUserReferralMapper testUserReferralMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restTestUserReferralMockMvc;

    private TestUserReferral testUserReferral;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static TestUserReferral createEntity(EntityManager em) {
        TestUserReferral testUserReferral = new TestUserReferral()
            .createdAt(DEFAULT_CREATED_AT)
            .createdBy(DEFAULT_CREATED_BY)
            .expiresAt(DEFAULT_EXPIRES_AT)
            .isActive(DEFAULT_IS_ACTIVE)
            .referralCode(DEFAULT_REFERRAL_CODE);
        testUserReferral.setReferrerId(count.incrementAndGet());
        return testUserReferral;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static TestUserReferral createUpdatedEntity(EntityManager em) {
        TestUserReferral testUserReferral = new TestUserReferral()
            .createdAt(UPDATED_CREATED_AT)
            .createdBy(UPDATED_CREATED_BY)
            .expiresAt(UPDATED_EXPIRES_AT)
            .isActive(UPDATED_IS_ACTIVE)
            .referralCode(UPDATED_REFERRAL_CODE);
        testUserReferral.setReferrerId(count.incrementAndGet());
        return testUserReferral;
    }

    @BeforeEach
    public void initTest() {
        testUserReferral = createEntity(em);
    }

    @Test
    @Transactional
    void createTestUserReferral() throws Exception {
        int databaseSizeBeforeCreate = testUserReferralRepository.findAll().size();
        // Create the TestUserReferral
        TestUserReferralDTO testUserReferralDTO = testUserReferralMapper.toDto(testUserReferral);
        restTestUserReferralMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(testUserReferralDTO))
            )
            .andExpect(status().isCreated());

        // Validate the TestUserReferral in the database
        List<TestUserReferral> testUserReferralList = testUserReferralRepository.findAll();
        assertThat(testUserReferralList).hasSize(databaseSizeBeforeCreate + 1);
        TestUserReferral testTestUserReferral = testUserReferralList.get(testUserReferralList.size() - 1);
        assertThat(testTestUserReferral.getCreatedAt()).isEqualTo(DEFAULT_CREATED_AT);
        assertThat(testTestUserReferral.getCreatedBy()).isEqualTo(DEFAULT_CREATED_BY);
        assertThat(testTestUserReferral.getExpiresAt()).isEqualTo(DEFAULT_EXPIRES_AT);
        assertThat(testTestUserReferral.getIsActive()).isEqualTo(DEFAULT_IS_ACTIVE);
        assertThat(testTestUserReferral.getReferralCode()).isEqualTo(DEFAULT_REFERRAL_CODE);
    }

    @Test
    @Transactional
    void createTestUserReferralWithExistingId() throws Exception {
        // Create the TestUserReferral with an existing ID
        testUserReferralRepository.saveAndFlush(testUserReferral);
        TestUserReferralDTO testUserReferralDTO = testUserReferralMapper.toDto(testUserReferral);

        int databaseSizeBeforeCreate = testUserReferralRepository.findAll().size();

        // An entity with an existing ID cannot be created, so this API call must fail
        restTestUserReferralMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(testUserReferralDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TestUserReferral in the database
        List<TestUserReferral> testUserReferralList = testUserReferralRepository.findAll();
        assertThat(testUserReferralList).hasSize(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllTestUserReferrals() throws Exception {
        // Initialize the database
        testUserReferralRepository.saveAndFlush(testUserReferral);

        // Get all the testUserReferralList
        restTestUserReferralMockMvc
            .perform(get(ENTITY_API_URL))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].referrerId").value(hasItem(testUserReferral.getReferrerId().intValue())))
            .andExpect(jsonPath("$.[*].createdAt").value(hasItem(DEFAULT_CREATED_AT.toString())))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].expiresAt").value(hasItem(DEFAULT_EXPIRES_AT.toString())))
            .andExpect(jsonPath("$.[*].isActive").value(hasItem(DEFAULT_IS_ACTIVE.intValue())))
            .andExpect(jsonPath("$.[*].referralCode").value(hasItem(DEFAULT_REFERRAL_CODE)));
    }

    @Test
    @Transactional
    void getTestUserReferral() throws Exception {
        // Initialize the database
        testUserReferralRepository.saveAndFlush(testUserReferral);

        // Get the testUserReferral
        restTestUserReferralMockMvc
            .perform(get(ENTITY_API_URL_ID, testUserReferral.getReferrerId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.referrerId").value(testUserReferral.getReferrerId().intValue()))
            .andExpect(jsonPath("$.createdAt").value(DEFAULT_CREATED_AT.toString()))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.expiresAt").value(DEFAULT_EXPIRES_AT.toString()))
            .andExpect(jsonPath("$.isActive").value(DEFAULT_IS_ACTIVE.intValue()))
            .andExpect(jsonPath("$.referralCode").value(DEFAULT_REFERRAL_CODE));
    }

    @Test
    @Transactional
    void getNonExistingTestUserReferral() throws Exception {
        // Get the testUserReferral
        restTestUserReferralMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putNewTestUserReferral() throws Exception {
        // Initialize the database
        testUserReferralRepository.saveAndFlush(testUserReferral);

        int databaseSizeBeforeUpdate = testUserReferralRepository.findAll().size();

        // Update the testUserReferral
        TestUserReferral updatedTestUserReferral = testUserReferralRepository.findById(testUserReferral.getReferrerId()).orElseThrow();
        // Disconnect from session so that the updates on updatedTestUserReferral are not directly saved in db
        em.detach(updatedTestUserReferral);
        updatedTestUserReferral
            .createdAt(UPDATED_CREATED_AT)
            .createdBy(UPDATED_CREATED_BY)
            .expiresAt(UPDATED_EXPIRES_AT)
            .isActive(UPDATED_IS_ACTIVE)
            .referralCode(UPDATED_REFERRAL_CODE);
        TestUserReferralDTO testUserReferralDTO = testUserReferralMapper.toDto(updatedTestUserReferral);

        restTestUserReferralMockMvc
            .perform(
                put(ENTITY_API_URL_ID, testUserReferral.getReferrerId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(testUserReferralDTO))
            )
            .andExpect(status().isOk());

        // Validate the TestUserReferral in the database
        List<TestUserReferral> testUserReferralList = testUserReferralRepository.findAll();
        assertThat(testUserReferralList).hasSize(databaseSizeBeforeUpdate);
        TestUserReferral testTestUserReferral = testUserReferralList.get(testUserReferralList.size() - 1);
        assertThat(testTestUserReferral.getCreatedAt()).isEqualTo(UPDATED_CREATED_AT);
        assertThat(testTestUserReferral.getCreatedBy()).isEqualTo(UPDATED_CREATED_BY);
        assertThat(testTestUserReferral.getExpiresAt()).isEqualTo(UPDATED_EXPIRES_AT);
        assertThat(testTestUserReferral.getIsActive()).isEqualTo(UPDATED_IS_ACTIVE);
        assertThat(testTestUserReferral.getReferralCode()).isEqualTo(UPDATED_REFERRAL_CODE);
    }

    @Test
    @Transactional
    void putNonExistingTestUserReferral() throws Exception {
        int databaseSizeBeforeUpdate = testUserReferralRepository.findAll().size();
        testUserReferral.setReferrerId(count.incrementAndGet());

        // Create the TestUserReferral
        TestUserReferralDTO testUserReferralDTO = testUserReferralMapper.toDto(testUserReferral);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restTestUserReferralMockMvc
            .perform(
                put(ENTITY_API_URL_ID, testUserReferral.getReferrerId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(testUserReferralDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TestUserReferral in the database
        List<TestUserReferral> testUserReferralList = testUserReferralRepository.findAll();
        assertThat(testUserReferralList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchTestUserReferral() throws Exception {
        int databaseSizeBeforeUpdate = testUserReferralRepository.findAll().size();
        testUserReferral.setReferrerId(count.incrementAndGet());

        // Create the TestUserReferral
        TestUserReferralDTO testUserReferralDTO = testUserReferralMapper.toDto(testUserReferral);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTestUserReferralMockMvc
            .perform(
                put(ENTITY_API_URL_ID, count.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(testUserReferralDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TestUserReferral in the database
        List<TestUserReferral> testUserReferralList = testUserReferralRepository.findAll();
        assertThat(testUserReferralList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamTestUserReferral() throws Exception {
        int databaseSizeBeforeUpdate = testUserReferralRepository.findAll().size();
        testUserReferral.setReferrerId(count.incrementAndGet());

        // Create the TestUserReferral
        TestUserReferralDTO testUserReferralDTO = testUserReferralMapper.toDto(testUserReferral);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTestUserReferralMockMvc
            .perform(
                put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(testUserReferralDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the TestUserReferral in the database
        List<TestUserReferral> testUserReferralList = testUserReferralRepository.findAll();
        assertThat(testUserReferralList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateTestUserReferralWithPatch() throws Exception {
        // Initialize the database
        testUserReferralRepository.saveAndFlush(testUserReferral);

        int databaseSizeBeforeUpdate = testUserReferralRepository.findAll().size();

        // Update the testUserReferral using partial update
        TestUserReferral partialUpdatedTestUserReferral = new TestUserReferral();
        partialUpdatedTestUserReferral.setReferrerId(testUserReferral.getReferrerId());

        partialUpdatedTestUserReferral.createdBy(UPDATED_CREATED_BY).isActive(UPDATED_IS_ACTIVE).referralCode(UPDATED_REFERRAL_CODE);

        restTestUserReferralMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedTestUserReferral.getReferrerId())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedTestUserReferral))
            )
            .andExpect(status().isOk());

        // Validate the TestUserReferral in the database
        List<TestUserReferral> testUserReferralList = testUserReferralRepository.findAll();
        assertThat(testUserReferralList).hasSize(databaseSizeBeforeUpdate);
        TestUserReferral testTestUserReferral = testUserReferralList.get(testUserReferralList.size() - 1);
        assertThat(testTestUserReferral.getCreatedAt()).isEqualTo(DEFAULT_CREATED_AT);
        assertThat(testTestUserReferral.getCreatedBy()).isEqualTo(UPDATED_CREATED_BY);
        assertThat(testTestUserReferral.getExpiresAt()).isEqualTo(DEFAULT_EXPIRES_AT);
        assertThat(testTestUserReferral.getIsActive()).isEqualTo(UPDATED_IS_ACTIVE);
        assertThat(testTestUserReferral.getReferralCode()).isEqualTo(UPDATED_REFERRAL_CODE);
    }

    @Test
    @Transactional
    void fullUpdateTestUserReferralWithPatch() throws Exception {
        // Initialize the database
        testUserReferralRepository.saveAndFlush(testUserReferral);

        int databaseSizeBeforeUpdate = testUserReferralRepository.findAll().size();

        // Update the testUserReferral using partial update
        TestUserReferral partialUpdatedTestUserReferral = new TestUserReferral();
        partialUpdatedTestUserReferral.setReferrerId(testUserReferral.getReferrerId());

        partialUpdatedTestUserReferral
            .createdAt(UPDATED_CREATED_AT)
            .createdBy(UPDATED_CREATED_BY)
            .expiresAt(UPDATED_EXPIRES_AT)
            .isActive(UPDATED_IS_ACTIVE)
            .referralCode(UPDATED_REFERRAL_CODE);

        restTestUserReferralMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedTestUserReferral.getReferrerId())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedTestUserReferral))
            )
            .andExpect(status().isOk());

        // Validate the TestUserReferral in the database
        List<TestUserReferral> testUserReferralList = testUserReferralRepository.findAll();
        assertThat(testUserReferralList).hasSize(databaseSizeBeforeUpdate);
        TestUserReferral testTestUserReferral = testUserReferralList.get(testUserReferralList.size() - 1);
        assertThat(testTestUserReferral.getCreatedAt()).isEqualTo(UPDATED_CREATED_AT);
        assertThat(testTestUserReferral.getCreatedBy()).isEqualTo(UPDATED_CREATED_BY);
        assertThat(testTestUserReferral.getExpiresAt()).isEqualTo(UPDATED_EXPIRES_AT);
        assertThat(testTestUserReferral.getIsActive()).isEqualTo(UPDATED_IS_ACTIVE);
        assertThat(testTestUserReferral.getReferralCode()).isEqualTo(UPDATED_REFERRAL_CODE);
    }

    @Test
    @Transactional
    void patchNonExistingTestUserReferral() throws Exception {
        int databaseSizeBeforeUpdate = testUserReferralRepository.findAll().size();
        testUserReferral.setReferrerId(count.incrementAndGet());

        // Create the TestUserReferral
        TestUserReferralDTO testUserReferralDTO = testUserReferralMapper.toDto(testUserReferral);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restTestUserReferralMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, count.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(testUserReferralDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TestUserReferral in the database
        List<TestUserReferral> testUserReferralList = testUserReferralRepository.findAll();
        assertThat(testUserReferralList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchTestUserReferral() throws Exception {
        int databaseSizeBeforeUpdate = testUserReferralRepository.findAll().size();
        testUserReferral.setReferrerId(count.incrementAndGet());

        // Create the TestUserReferral
        TestUserReferralDTO testUserReferralDTO = testUserReferralMapper.toDto(testUserReferral);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTestUserReferralMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, count.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(testUserReferralDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TestUserReferral in the database
        List<TestUserReferral> testUserReferralList = testUserReferralRepository.findAll();
        assertThat(testUserReferralList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamTestUserReferral() throws Exception {
        int databaseSizeBeforeUpdate = testUserReferralRepository.findAll().size();
        testUserReferral.setReferrerId(count.incrementAndGet());

        // Create the TestUserReferral
        TestUserReferralDTO testUserReferralDTO = testUserReferralMapper.toDto(testUserReferral);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTestUserReferralMockMvc
            .perform(
                patch(ENTITY_API_URL)
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(testUserReferralDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the TestUserReferral in the database
        List<TestUserReferral> testUserReferralList = testUserReferralRepository.findAll();
        assertThat(testUserReferralList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteTestUserReferral() throws Exception {
        // Initialize the database
        testUserReferralRepository.saveAndFlush(testUserReferral);

        int databaseSizeBeforeDelete = testUserReferralRepository.findAll().size();

        // Delete the testUserReferral
        restTestUserReferralMockMvc
            .perform(delete(ENTITY_API_URL_ID, testUserReferral.getReferrerId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        List<TestUserReferral> testUserReferralList = testUserReferralRepository.findAll();
        assertThat(testUserReferralList).hasSize(databaseSizeBeforeDelete - 1);
    }
}
