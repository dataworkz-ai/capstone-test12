package com.dw.agentapp.web.rest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.dw.agentapp.IntegrationTest;
import com.dw.agentapp.domain.AgentTestUserReferral;
import com.dw.agentapp.repository.AgentTestUserReferralRepository;
import com.dw.agentapp.service.dto.AgentTestUserReferralDTO;
import com.dw.agentapp.service.mapper.AgentTestUserReferralMapper;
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
 * Integration tests for the {@link AgentTestUserReferralResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
class AgentTestUserReferralResourceIT {

    private static final Instant DEFAULT_CREATED_AT = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_AT = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_EXPIRES_AT = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_EXPIRES_AT = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final Boolean DEFAULT_IS_ACTIVE = false;
    private static final Boolean UPDATED_IS_ACTIVE = true;

    private static final String DEFAULT_REFERRAL_CODE = "AAAAAAAAAA";
    private static final String UPDATED_REFERRAL_CODE = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/agent-test-user-referrals";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{referrerId}";

    private static Random random = new Random();
    private static AtomicLong count = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private AgentTestUserReferralRepository agentTestUserReferralRepository;

    @Autowired
    private AgentTestUserReferralMapper agentTestUserReferralMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restAgentTestUserReferralMockMvc;

    private AgentTestUserReferral agentTestUserReferral;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static AgentTestUserReferral createEntity(EntityManager em) {
        AgentTestUserReferral agentTestUserReferral = new AgentTestUserReferral()
            .createdAt(DEFAULT_CREATED_AT)
            .createdBy(DEFAULT_CREATED_BY)
            .expiresAt(DEFAULT_EXPIRES_AT)
            .isActive(DEFAULT_IS_ACTIVE)
            .referralCode(DEFAULT_REFERRAL_CODE);
        agentTestUserReferral.setReferrerId(count.incrementAndGet());
        return agentTestUserReferral;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static AgentTestUserReferral createUpdatedEntity(EntityManager em) {
        AgentTestUserReferral agentTestUserReferral = new AgentTestUserReferral()
            .createdAt(UPDATED_CREATED_AT)
            .createdBy(UPDATED_CREATED_BY)
            .expiresAt(UPDATED_EXPIRES_AT)
            .isActive(UPDATED_IS_ACTIVE)
            .referralCode(UPDATED_REFERRAL_CODE);
        agentTestUserReferral.setReferrerId(count.incrementAndGet());
        return agentTestUserReferral;
    }

    @BeforeEach
    public void initTest() {
        agentTestUserReferral = createEntity(em);
    }

    @Test
    @Transactional
    void createAgentTestUserReferral() throws Exception {
        int databaseSizeBeforeCreate = agentTestUserReferralRepository.findAll().size();
        // Create the AgentTestUserReferral
        AgentTestUserReferralDTO agentTestUserReferralDTO = agentTestUserReferralMapper.toDto(agentTestUserReferral);
        restAgentTestUserReferralMockMvc
            .perform(
                post(ENTITY_API_URL)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(agentTestUserReferralDTO))
            )
            .andExpect(status().isCreated());

        // Validate the AgentTestUserReferral in the database
        List<AgentTestUserReferral> agentTestUserReferralList = agentTestUserReferralRepository.findAll();
        assertThat(agentTestUserReferralList).hasSize(databaseSizeBeforeCreate + 1);
        AgentTestUserReferral testAgentTestUserReferral = agentTestUserReferralList.get(agentTestUserReferralList.size() - 1);
        assertThat(testAgentTestUserReferral.getCreatedAt()).isEqualTo(DEFAULT_CREATED_AT);
        assertThat(testAgentTestUserReferral.getCreatedBy()).isEqualTo(DEFAULT_CREATED_BY);
        assertThat(testAgentTestUserReferral.getExpiresAt()).isEqualTo(DEFAULT_EXPIRES_AT);
        assertThat(testAgentTestUserReferral.getIsActive()).isEqualTo(DEFAULT_IS_ACTIVE);
        assertThat(testAgentTestUserReferral.getReferralCode()).isEqualTo(DEFAULT_REFERRAL_CODE);
    }

    @Test
    @Transactional
    void createAgentTestUserReferralWithExistingId() throws Exception {
        // Create the AgentTestUserReferral with an existing ID
        agentTestUserReferralRepository.saveAndFlush(agentTestUserReferral);
        AgentTestUserReferralDTO agentTestUserReferralDTO = agentTestUserReferralMapper.toDto(agentTestUserReferral);

        int databaseSizeBeforeCreate = agentTestUserReferralRepository.findAll().size();

        // An entity with an existing ID cannot be created, so this API call must fail
        restAgentTestUserReferralMockMvc
            .perform(
                post(ENTITY_API_URL)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(agentTestUserReferralDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AgentTestUserReferral in the database
        List<AgentTestUserReferral> agentTestUserReferralList = agentTestUserReferralRepository.findAll();
        assertThat(agentTestUserReferralList).hasSize(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllAgentTestUserReferrals() throws Exception {
        // Initialize the database
        agentTestUserReferralRepository.saveAndFlush(agentTestUserReferral);

        // Get all the agentTestUserReferralList
        restAgentTestUserReferralMockMvc
            .perform(get(ENTITY_API_URL))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].referrerId").value(hasItem(agentTestUserReferral.getReferrerId().intValue())))
            .andExpect(jsonPath("$.[*].createdAt").value(hasItem(DEFAULT_CREATED_AT.toString())))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].expiresAt").value(hasItem(DEFAULT_EXPIRES_AT.toString())))
            .andExpect(jsonPath("$.[*].isActive").value(hasItem(DEFAULT_IS_ACTIVE.booleanValue())))
            .andExpect(jsonPath("$.[*].referralCode").value(hasItem(DEFAULT_REFERRAL_CODE)));
    }

    @Test
    @Transactional
    void getAgentTestUserReferral() throws Exception {
        // Initialize the database
        agentTestUserReferralRepository.saveAndFlush(agentTestUserReferral);

        // Get the agentTestUserReferral
        restAgentTestUserReferralMockMvc
            .perform(get(ENTITY_API_URL_ID, agentTestUserReferral.getReferrerId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.referrerId").value(agentTestUserReferral.getReferrerId().intValue()))
            .andExpect(jsonPath("$.createdAt").value(DEFAULT_CREATED_AT.toString()))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.expiresAt").value(DEFAULT_EXPIRES_AT.toString()))
            .andExpect(jsonPath("$.isActive").value(DEFAULT_IS_ACTIVE.booleanValue()))
            .andExpect(jsonPath("$.referralCode").value(DEFAULT_REFERRAL_CODE));
    }

    @Test
    @Transactional
    void getNonExistingAgentTestUserReferral() throws Exception {
        // Get the agentTestUserReferral
        restAgentTestUserReferralMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putNewAgentTestUserReferral() throws Exception {
        // Initialize the database
        agentTestUserReferralRepository.saveAndFlush(agentTestUserReferral);

        int databaseSizeBeforeUpdate = agentTestUserReferralRepository.findAll().size();

        // Update the agentTestUserReferral
        AgentTestUserReferral updatedAgentTestUserReferral = agentTestUserReferralRepository
            .findById(agentTestUserReferral.getReferrerId())
            .orElseThrow();
        // Disconnect from session so that the updates on updatedAgentTestUserReferral are not directly saved in db
        em.detach(updatedAgentTestUserReferral);
        updatedAgentTestUserReferral
            .createdAt(UPDATED_CREATED_AT)
            .createdBy(UPDATED_CREATED_BY)
            .expiresAt(UPDATED_EXPIRES_AT)
            .isActive(UPDATED_IS_ACTIVE)
            .referralCode(UPDATED_REFERRAL_CODE);
        AgentTestUserReferralDTO agentTestUserReferralDTO = agentTestUserReferralMapper.toDto(updatedAgentTestUserReferral);

        restAgentTestUserReferralMockMvc
            .perform(
                put(ENTITY_API_URL_ID, agentTestUserReferral.getReferrerId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(agentTestUserReferralDTO))
            )
            .andExpect(status().isOk());

        // Validate the AgentTestUserReferral in the database
        List<AgentTestUserReferral> agentTestUserReferralList = agentTestUserReferralRepository.findAll();
        assertThat(agentTestUserReferralList).hasSize(databaseSizeBeforeUpdate);
        AgentTestUserReferral testAgentTestUserReferral = agentTestUserReferralList.get(agentTestUserReferralList.size() - 1);
        assertThat(testAgentTestUserReferral.getCreatedAt()).isEqualTo(UPDATED_CREATED_AT);
        assertThat(testAgentTestUserReferral.getCreatedBy()).isEqualTo(UPDATED_CREATED_BY);
        assertThat(testAgentTestUserReferral.getExpiresAt()).isEqualTo(UPDATED_EXPIRES_AT);
        assertThat(testAgentTestUserReferral.getIsActive()).isEqualTo(UPDATED_IS_ACTIVE);
        assertThat(testAgentTestUserReferral.getReferralCode()).isEqualTo(UPDATED_REFERRAL_CODE);
    }

    @Test
    @Transactional
    void putNonExistingAgentTestUserReferral() throws Exception {
        int databaseSizeBeforeUpdate = agentTestUserReferralRepository.findAll().size();
        agentTestUserReferral.setReferrerId(count.incrementAndGet());

        // Create the AgentTestUserReferral
        AgentTestUserReferralDTO agentTestUserReferralDTO = agentTestUserReferralMapper.toDto(agentTestUserReferral);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restAgentTestUserReferralMockMvc
            .perform(
                put(ENTITY_API_URL_ID, agentTestUserReferral.getReferrerId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(agentTestUserReferralDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AgentTestUserReferral in the database
        List<AgentTestUserReferral> agentTestUserReferralList = agentTestUserReferralRepository.findAll();
        assertThat(agentTestUserReferralList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchAgentTestUserReferral() throws Exception {
        int databaseSizeBeforeUpdate = agentTestUserReferralRepository.findAll().size();
        agentTestUserReferral.setReferrerId(count.incrementAndGet());

        // Create the AgentTestUserReferral
        AgentTestUserReferralDTO agentTestUserReferralDTO = agentTestUserReferralMapper.toDto(agentTestUserReferral);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAgentTestUserReferralMockMvc
            .perform(
                put(ENTITY_API_URL_ID, count.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(agentTestUserReferralDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AgentTestUserReferral in the database
        List<AgentTestUserReferral> agentTestUserReferralList = agentTestUserReferralRepository.findAll();
        assertThat(agentTestUserReferralList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamAgentTestUserReferral() throws Exception {
        int databaseSizeBeforeUpdate = agentTestUserReferralRepository.findAll().size();
        agentTestUserReferral.setReferrerId(count.incrementAndGet());

        // Create the AgentTestUserReferral
        AgentTestUserReferralDTO agentTestUserReferralDTO = agentTestUserReferralMapper.toDto(agentTestUserReferral);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAgentTestUserReferralMockMvc
            .perform(
                put(ENTITY_API_URL)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(agentTestUserReferralDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the AgentTestUserReferral in the database
        List<AgentTestUserReferral> agentTestUserReferralList = agentTestUserReferralRepository.findAll();
        assertThat(agentTestUserReferralList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateAgentTestUserReferralWithPatch() throws Exception {
        // Initialize the database
        agentTestUserReferralRepository.saveAndFlush(agentTestUserReferral);

        int databaseSizeBeforeUpdate = agentTestUserReferralRepository.findAll().size();

        // Update the agentTestUserReferral using partial update
        AgentTestUserReferral partialUpdatedAgentTestUserReferral = new AgentTestUserReferral();
        partialUpdatedAgentTestUserReferral.setReferrerId(agentTestUserReferral.getReferrerId());

        partialUpdatedAgentTestUserReferral.createdAt(UPDATED_CREATED_AT);

        restAgentTestUserReferralMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedAgentTestUserReferral.getReferrerId())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedAgentTestUserReferral))
            )
            .andExpect(status().isOk());

        // Validate the AgentTestUserReferral in the database
        List<AgentTestUserReferral> agentTestUserReferralList = agentTestUserReferralRepository.findAll();
        assertThat(agentTestUserReferralList).hasSize(databaseSizeBeforeUpdate);
        AgentTestUserReferral testAgentTestUserReferral = agentTestUserReferralList.get(agentTestUserReferralList.size() - 1);
        assertThat(testAgentTestUserReferral.getCreatedAt()).isEqualTo(UPDATED_CREATED_AT);
        assertThat(testAgentTestUserReferral.getCreatedBy()).isEqualTo(DEFAULT_CREATED_BY);
        assertThat(testAgentTestUserReferral.getExpiresAt()).isEqualTo(DEFAULT_EXPIRES_AT);
        assertThat(testAgentTestUserReferral.getIsActive()).isEqualTo(DEFAULT_IS_ACTIVE);
        assertThat(testAgentTestUserReferral.getReferralCode()).isEqualTo(DEFAULT_REFERRAL_CODE);
    }

    @Test
    @Transactional
    void fullUpdateAgentTestUserReferralWithPatch() throws Exception {
        // Initialize the database
        agentTestUserReferralRepository.saveAndFlush(agentTestUserReferral);

        int databaseSizeBeforeUpdate = agentTestUserReferralRepository.findAll().size();

        // Update the agentTestUserReferral using partial update
        AgentTestUserReferral partialUpdatedAgentTestUserReferral = new AgentTestUserReferral();
        partialUpdatedAgentTestUserReferral.setReferrerId(agentTestUserReferral.getReferrerId());

        partialUpdatedAgentTestUserReferral
            .createdAt(UPDATED_CREATED_AT)
            .createdBy(UPDATED_CREATED_BY)
            .expiresAt(UPDATED_EXPIRES_AT)
            .isActive(UPDATED_IS_ACTIVE)
            .referralCode(UPDATED_REFERRAL_CODE);

        restAgentTestUserReferralMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedAgentTestUserReferral.getReferrerId())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedAgentTestUserReferral))
            )
            .andExpect(status().isOk());

        // Validate the AgentTestUserReferral in the database
        List<AgentTestUserReferral> agentTestUserReferralList = agentTestUserReferralRepository.findAll();
        assertThat(agentTestUserReferralList).hasSize(databaseSizeBeforeUpdate);
        AgentTestUserReferral testAgentTestUserReferral = agentTestUserReferralList.get(agentTestUserReferralList.size() - 1);
        assertThat(testAgentTestUserReferral.getCreatedAt()).isEqualTo(UPDATED_CREATED_AT);
        assertThat(testAgentTestUserReferral.getCreatedBy()).isEqualTo(UPDATED_CREATED_BY);
        assertThat(testAgentTestUserReferral.getExpiresAt()).isEqualTo(UPDATED_EXPIRES_AT);
        assertThat(testAgentTestUserReferral.getIsActive()).isEqualTo(UPDATED_IS_ACTIVE);
        assertThat(testAgentTestUserReferral.getReferralCode()).isEqualTo(UPDATED_REFERRAL_CODE);
    }

    @Test
    @Transactional
    void patchNonExistingAgentTestUserReferral() throws Exception {
        int databaseSizeBeforeUpdate = agentTestUserReferralRepository.findAll().size();
        agentTestUserReferral.setReferrerId(count.incrementAndGet());

        // Create the AgentTestUserReferral
        AgentTestUserReferralDTO agentTestUserReferralDTO = agentTestUserReferralMapper.toDto(agentTestUserReferral);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restAgentTestUserReferralMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, count.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(agentTestUserReferralDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AgentTestUserReferral in the database
        List<AgentTestUserReferral> agentTestUserReferralList = agentTestUserReferralRepository.findAll();
        assertThat(agentTestUserReferralList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchAgentTestUserReferral() throws Exception {
        int databaseSizeBeforeUpdate = agentTestUserReferralRepository.findAll().size();
        agentTestUserReferral.setReferrerId(count.incrementAndGet());

        // Create the AgentTestUserReferral
        AgentTestUserReferralDTO agentTestUserReferralDTO = agentTestUserReferralMapper.toDto(agentTestUserReferral);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAgentTestUserReferralMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, count.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(agentTestUserReferralDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AgentTestUserReferral in the database
        List<AgentTestUserReferral> agentTestUserReferralList = agentTestUserReferralRepository.findAll();
        assertThat(agentTestUserReferralList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamAgentTestUserReferral() throws Exception {
        int databaseSizeBeforeUpdate = agentTestUserReferralRepository.findAll().size();
        agentTestUserReferral.setReferrerId(count.incrementAndGet());

        // Create the AgentTestUserReferral
        AgentTestUserReferralDTO agentTestUserReferralDTO = agentTestUserReferralMapper.toDto(agentTestUserReferral);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAgentTestUserReferralMockMvc
            .perform(
                patch(ENTITY_API_URL)
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(agentTestUserReferralDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the AgentTestUserReferral in the database
        List<AgentTestUserReferral> agentTestUserReferralList = agentTestUserReferralRepository.findAll();
        assertThat(agentTestUserReferralList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteAgentTestUserReferral() throws Exception {
        // Initialize the database
        agentTestUserReferralRepository.saveAndFlush(agentTestUserReferral);

        int databaseSizeBeforeDelete = agentTestUserReferralRepository.findAll().size();

        // Delete the agentTestUserReferral
        restAgentTestUserReferralMockMvc
            .perform(delete(ENTITY_API_URL_ID, agentTestUserReferral.getReferrerId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        List<AgentTestUserReferral> agentTestUserReferralList = agentTestUserReferralRepository.findAll();
        assertThat(agentTestUserReferralList).hasSize(databaseSizeBeforeDelete - 1);
    }
}
