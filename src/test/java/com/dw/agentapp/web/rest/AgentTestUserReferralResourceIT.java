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

    private static final Instant DEFAULT_CREATEDAT = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATEDAT = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String DEFAULT_CREATEDBY = "AAAAAAAAAA";
    private static final String UPDATED_CREATEDBY = "BBBBBBBBBB";

    private static final Instant DEFAULT_EXPIRESAT = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_EXPIRESAT = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String DEFAULT_ISACTIVE = "AAAAAAAAAA";
    private static final String UPDATED_ISACTIVE = "BBBBBBBBBB";

    private static final String DEFAULT_REFERRALCODE = "AAAAAAAAAA";
    private static final String UPDATED_REFERRALCODE = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/agent-test-user-referrals";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{referrerid}";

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
            .createdat(DEFAULT_CREATEDAT)
            .createdby(DEFAULT_CREATEDBY)
            .expiresat(DEFAULT_EXPIRESAT)
            .isactive(DEFAULT_ISACTIVE)
            .referralcode(DEFAULT_REFERRALCODE);
        agentTestUserReferral.setReferrerid(count.incrementAndGet());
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
            .createdat(UPDATED_CREATEDAT)
            .createdby(UPDATED_CREATEDBY)
            .expiresat(UPDATED_EXPIRESAT)
            .isactive(UPDATED_ISACTIVE)
            .referralcode(UPDATED_REFERRALCODE);
        agentTestUserReferral.setReferrerid(count.incrementAndGet());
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
        assertThat(testAgentTestUserReferral.getCreatedat()).isEqualTo(DEFAULT_CREATEDAT);
        assertThat(testAgentTestUserReferral.getCreatedby()).isEqualTo(DEFAULT_CREATEDBY);
        assertThat(testAgentTestUserReferral.getExpiresat()).isEqualTo(DEFAULT_EXPIRESAT);
        assertThat(testAgentTestUserReferral.getIsactive()).isEqualTo(DEFAULT_ISACTIVE);
        assertThat(testAgentTestUserReferral.getReferralcode()).isEqualTo(DEFAULT_REFERRALCODE);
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
            .andExpect(jsonPath("$.[*].referrerid").value(hasItem(agentTestUserReferral.getReferrerid().intValue())))
            .andExpect(jsonPath("$.[*].createdat").value(hasItem(DEFAULT_CREATEDAT.toString())))
            .andExpect(jsonPath("$.[*].createdby").value(hasItem(DEFAULT_CREATEDBY)))
            .andExpect(jsonPath("$.[*].expiresat").value(hasItem(DEFAULT_EXPIRESAT.toString())))
            .andExpect(jsonPath("$.[*].isactive").value(hasItem(DEFAULT_ISACTIVE)))
            .andExpect(jsonPath("$.[*].referralcode").value(hasItem(DEFAULT_REFERRALCODE)));
    }

    @Test
    @Transactional
    void getAgentTestUserReferral() throws Exception {
        // Initialize the database
        agentTestUserReferralRepository.saveAndFlush(agentTestUserReferral);

        // Get the agentTestUserReferral
        restAgentTestUserReferralMockMvc
            .perform(get(ENTITY_API_URL_ID, agentTestUserReferral.getReferrerid()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.referrerid").value(agentTestUserReferral.getReferrerid().intValue()))
            .andExpect(jsonPath("$.createdat").value(DEFAULT_CREATEDAT.toString()))
            .andExpect(jsonPath("$.createdby").value(DEFAULT_CREATEDBY))
            .andExpect(jsonPath("$.expiresat").value(DEFAULT_EXPIRESAT.toString()))
            .andExpect(jsonPath("$.isactive").value(DEFAULT_ISACTIVE))
            .andExpect(jsonPath("$.referralcode").value(DEFAULT_REFERRALCODE));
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
            .findById(agentTestUserReferral.getReferrerid())
            .orElseThrow();
        // Disconnect from session so that the updates on updatedAgentTestUserReferral are not directly saved in db
        em.detach(updatedAgentTestUserReferral);
        updatedAgentTestUserReferral
            .createdat(UPDATED_CREATEDAT)
            .createdby(UPDATED_CREATEDBY)
            .expiresat(UPDATED_EXPIRESAT)
            .isactive(UPDATED_ISACTIVE)
            .referralcode(UPDATED_REFERRALCODE);
        AgentTestUserReferralDTO agentTestUserReferralDTO = agentTestUserReferralMapper.toDto(updatedAgentTestUserReferral);

        restAgentTestUserReferralMockMvc
            .perform(
                put(ENTITY_API_URL_ID, agentTestUserReferral.getReferrerid())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(agentTestUserReferralDTO))
            )
            .andExpect(status().isOk());

        // Validate the AgentTestUserReferral in the database
        List<AgentTestUserReferral> agentTestUserReferralList = agentTestUserReferralRepository.findAll();
        assertThat(agentTestUserReferralList).hasSize(databaseSizeBeforeUpdate);
        AgentTestUserReferral testAgentTestUserReferral = agentTestUserReferralList.get(agentTestUserReferralList.size() - 1);
        assertThat(testAgentTestUserReferral.getCreatedat()).isEqualTo(UPDATED_CREATEDAT);
        assertThat(testAgentTestUserReferral.getCreatedby()).isEqualTo(UPDATED_CREATEDBY);
        assertThat(testAgentTestUserReferral.getExpiresat()).isEqualTo(UPDATED_EXPIRESAT);
        assertThat(testAgentTestUserReferral.getIsactive()).isEqualTo(UPDATED_ISACTIVE);
        assertThat(testAgentTestUserReferral.getReferralcode()).isEqualTo(UPDATED_REFERRALCODE);
    }

    @Test
    @Transactional
    void putNonExistingAgentTestUserReferral() throws Exception {
        int databaseSizeBeforeUpdate = agentTestUserReferralRepository.findAll().size();
        agentTestUserReferral.setReferrerid(count.incrementAndGet());

        // Create the AgentTestUserReferral
        AgentTestUserReferralDTO agentTestUserReferralDTO = agentTestUserReferralMapper.toDto(agentTestUserReferral);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restAgentTestUserReferralMockMvc
            .perform(
                put(ENTITY_API_URL_ID, agentTestUserReferral.getReferrerid())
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
        agentTestUserReferral.setReferrerid(count.incrementAndGet());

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
        agentTestUserReferral.setReferrerid(count.incrementAndGet());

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
        partialUpdatedAgentTestUserReferral.setReferrerid(agentTestUserReferral.getReferrerid());

        partialUpdatedAgentTestUserReferral.createdat(UPDATED_CREATEDAT);

        restAgentTestUserReferralMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedAgentTestUserReferral.getReferrerid())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedAgentTestUserReferral))
            )
            .andExpect(status().isOk());

        // Validate the AgentTestUserReferral in the database
        List<AgentTestUserReferral> agentTestUserReferralList = agentTestUserReferralRepository.findAll();
        assertThat(agentTestUserReferralList).hasSize(databaseSizeBeforeUpdate);
        AgentTestUserReferral testAgentTestUserReferral = agentTestUserReferralList.get(agentTestUserReferralList.size() - 1);
        assertThat(testAgentTestUserReferral.getCreatedat()).isEqualTo(UPDATED_CREATEDAT);
        assertThat(testAgentTestUserReferral.getCreatedby()).isEqualTo(DEFAULT_CREATEDBY);
        assertThat(testAgentTestUserReferral.getExpiresat()).isEqualTo(DEFAULT_EXPIRESAT);
        assertThat(testAgentTestUserReferral.getIsactive()).isEqualTo(DEFAULT_ISACTIVE);
        assertThat(testAgentTestUserReferral.getReferralcode()).isEqualTo(DEFAULT_REFERRALCODE);
    }

    @Test
    @Transactional
    void fullUpdateAgentTestUserReferralWithPatch() throws Exception {
        // Initialize the database
        agentTestUserReferralRepository.saveAndFlush(agentTestUserReferral);

        int databaseSizeBeforeUpdate = agentTestUserReferralRepository.findAll().size();

        // Update the agentTestUserReferral using partial update
        AgentTestUserReferral partialUpdatedAgentTestUserReferral = new AgentTestUserReferral();
        partialUpdatedAgentTestUserReferral.setReferrerid(agentTestUserReferral.getReferrerid());

        partialUpdatedAgentTestUserReferral
            .createdat(UPDATED_CREATEDAT)
            .createdby(UPDATED_CREATEDBY)
            .expiresat(UPDATED_EXPIRESAT)
            .isactive(UPDATED_ISACTIVE)
            .referralcode(UPDATED_REFERRALCODE);

        restAgentTestUserReferralMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedAgentTestUserReferral.getReferrerid())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedAgentTestUserReferral))
            )
            .andExpect(status().isOk());

        // Validate the AgentTestUserReferral in the database
        List<AgentTestUserReferral> agentTestUserReferralList = agentTestUserReferralRepository.findAll();
        assertThat(agentTestUserReferralList).hasSize(databaseSizeBeforeUpdate);
        AgentTestUserReferral testAgentTestUserReferral = agentTestUserReferralList.get(agentTestUserReferralList.size() - 1);
        assertThat(testAgentTestUserReferral.getCreatedat()).isEqualTo(UPDATED_CREATEDAT);
        assertThat(testAgentTestUserReferral.getCreatedby()).isEqualTo(UPDATED_CREATEDBY);
        assertThat(testAgentTestUserReferral.getExpiresat()).isEqualTo(UPDATED_EXPIRESAT);
        assertThat(testAgentTestUserReferral.getIsactive()).isEqualTo(UPDATED_ISACTIVE);
        assertThat(testAgentTestUserReferral.getReferralcode()).isEqualTo(UPDATED_REFERRALCODE);
    }

    @Test
    @Transactional
    void patchNonExistingAgentTestUserReferral() throws Exception {
        int databaseSizeBeforeUpdate = agentTestUserReferralRepository.findAll().size();
        agentTestUserReferral.setReferrerid(count.incrementAndGet());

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
        agentTestUserReferral.setReferrerid(count.incrementAndGet());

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
        agentTestUserReferral.setReferrerid(count.incrementAndGet());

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
            .perform(delete(ENTITY_API_URL_ID, agentTestUserReferral.getReferrerid()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        List<AgentTestUserReferral> agentTestUserReferralList = agentTestUserReferralRepository.findAll();
        assertThat(agentTestUserReferralList).hasSize(databaseSizeBeforeDelete - 1);
    }
}
