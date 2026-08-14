package com.dw.agentapp.web.rest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.dw.agentapp.IntegrationTest;
import com.dw.agentapp.domain.AgentTestAccounts;
import com.dw.agentapp.repository.AgentTestAccountsRepository;
import com.dw.agentapp.service.dto.AgentTestAccountsDTO;
import com.dw.agentapp.service.mapper.AgentTestAccountsMapper;
import jakarta.persistence.EntityManager;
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
 * Integration tests for the {@link AgentTestAccountsResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
class AgentTestAccountsResourceIT {

    private static final String DEFAULT_DOMAIN = "AAAAAAAAAA";
    private static final String UPDATED_DOMAIN = "BBBBBBBBBB";

    private static final String DEFAULT_ORGANIZATION = "AAAAAAAAAA";
    private static final String UPDATED_ORGANIZATION = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/v1/agent-test-accounts";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong count = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private AgentTestAccountsRepository agentTestAccountsRepository;

    @Autowired
    private AgentTestAccountsMapper agentTestAccountsMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restAgentTestAccountsMockMvc;

    private AgentTestAccounts agentTestAccounts;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static AgentTestAccounts createEntity(EntityManager em) {
        AgentTestAccounts agentTestAccounts = new AgentTestAccounts().domain(DEFAULT_DOMAIN).organization(DEFAULT_ORGANIZATION);
        agentTestAccounts.setId(count.incrementAndGet());
        return agentTestAccounts;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static AgentTestAccounts createUpdatedEntity(EntityManager em) {
        AgentTestAccounts agentTestAccounts = new AgentTestAccounts().domain(UPDATED_DOMAIN).organization(UPDATED_ORGANIZATION);
        agentTestAccounts.setId(count.incrementAndGet());
        return agentTestAccounts;
    }

    @BeforeEach
    public void initTest() {
        agentTestAccounts = createEntity(em);
    }

    @Test
    @Transactional
    void createAgentTestAccounts() throws Exception {
        int databaseSizeBeforeCreate = agentTestAccountsRepository.findAll().size();
        // Create the AgentTestAccounts
        AgentTestAccountsDTO agentTestAccountsDTO = agentTestAccountsMapper.toDto(agentTestAccounts);
        restAgentTestAccountsMockMvc
            .perform(
                post(ENTITY_API_URL)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(agentTestAccountsDTO))
            )
            .andExpect(status().isCreated());

        // Validate the AgentTestAccounts in the database
        List<AgentTestAccounts> agentTestAccountsList = agentTestAccountsRepository.findAll();
        assertThat(agentTestAccountsList).hasSize(databaseSizeBeforeCreate + 1);
        AgentTestAccounts testAgentTestAccounts = agentTestAccountsList.get(agentTestAccountsList.size() - 1);
        assertThat(testAgentTestAccounts.getDomain()).isEqualTo(DEFAULT_DOMAIN);
        assertThat(testAgentTestAccounts.getOrganization()).isEqualTo(DEFAULT_ORGANIZATION);
    }

    @Test
    @Transactional
    void createAgentTestAccountsWithExistingId() throws Exception {
        // Create the AgentTestAccounts with an existing ID
        agentTestAccountsRepository.saveAndFlush(agentTestAccounts);
        AgentTestAccountsDTO agentTestAccountsDTO = agentTestAccountsMapper.toDto(agentTestAccounts);

        int databaseSizeBeforeCreate = agentTestAccountsRepository.findAll().size();

        // An entity with an existing ID cannot be created, so this API call must fail
        restAgentTestAccountsMockMvc
            .perform(
                post(ENTITY_API_URL)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(agentTestAccountsDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AgentTestAccounts in the database
        List<AgentTestAccounts> agentTestAccountsList = agentTestAccountsRepository.findAll();
        assertThat(agentTestAccountsList).hasSize(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllAgentTestAccounts() throws Exception {
        // Initialize the database
        agentTestAccountsRepository.saveAndFlush(agentTestAccounts);

        // Get all the agentTestAccountsList
        restAgentTestAccountsMockMvc
            .perform(get(ENTITY_API_URL))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(agentTestAccounts.getId().intValue())))
            .andExpect(jsonPath("$.[*].domain").value(hasItem(DEFAULT_DOMAIN)))
            .andExpect(jsonPath("$.[*].organization").value(hasItem(DEFAULT_ORGANIZATION)));
    }

    @Test
    @Transactional
    void getAgentTestAccounts() throws Exception {
        // Initialize the database
        agentTestAccountsRepository.saveAndFlush(agentTestAccounts);

        // Get the agentTestAccounts
        restAgentTestAccountsMockMvc
            .perform(get(ENTITY_API_URL_ID, agentTestAccounts.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(agentTestAccounts.getId().intValue()))
            .andExpect(jsonPath("$.domain").value(DEFAULT_DOMAIN))
            .andExpect(jsonPath("$.organization").value(DEFAULT_ORGANIZATION));
    }

    @Test
    @Transactional
    void getNonExistingAgentTestAccounts() throws Exception {
        // Get the agentTestAccounts
        restAgentTestAccountsMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putNewAgentTestAccounts() throws Exception {
        // Initialize the database
        agentTestAccountsRepository.saveAndFlush(agentTestAccounts);

        int databaseSizeBeforeUpdate = agentTestAccountsRepository.findAll().size();

        // Update the agentTestAccounts
        AgentTestAccounts updatedAgentTestAccounts = agentTestAccountsRepository.findById(agentTestAccounts.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedAgentTestAccounts are not directly saved in db
        em.detach(updatedAgentTestAccounts);
        updatedAgentTestAccounts.domain(UPDATED_DOMAIN).organization(UPDATED_ORGANIZATION);
        AgentTestAccountsDTO agentTestAccountsDTO = agentTestAccountsMapper.toDto(updatedAgentTestAccounts);

        restAgentTestAccountsMockMvc
            .perform(
                put(ENTITY_API_URL_ID, agentTestAccounts.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(agentTestAccountsDTO))
            )
            .andExpect(status().isOk());

        // Validate the AgentTestAccounts in the database
        List<AgentTestAccounts> agentTestAccountsList = agentTestAccountsRepository.findAll();
        assertThat(agentTestAccountsList).hasSize(databaseSizeBeforeUpdate);
        AgentTestAccounts testAgentTestAccounts = agentTestAccountsList.get(agentTestAccountsList.size() - 1);
        assertThat(testAgentTestAccounts.getDomain()).isEqualTo(UPDATED_DOMAIN);
        assertThat(testAgentTestAccounts.getOrganization()).isEqualTo(UPDATED_ORGANIZATION);
    }

    @Test
    @Transactional
    void putNonExistingAgentTestAccounts() throws Exception {
        int databaseSizeBeforeUpdate = agentTestAccountsRepository.findAll().size();
        agentTestAccounts.setId(count.incrementAndGet());

        // Create the AgentTestAccounts
        AgentTestAccountsDTO agentTestAccountsDTO = agentTestAccountsMapper.toDto(agentTestAccounts);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restAgentTestAccountsMockMvc
            .perform(
                put(ENTITY_API_URL_ID, agentTestAccounts.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(agentTestAccountsDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AgentTestAccounts in the database
        List<AgentTestAccounts> agentTestAccountsList = agentTestAccountsRepository.findAll();
        assertThat(agentTestAccountsList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchAgentTestAccounts() throws Exception {
        int databaseSizeBeforeUpdate = agentTestAccountsRepository.findAll().size();
        agentTestAccounts.setId(count.incrementAndGet());

        // Create the AgentTestAccounts
        AgentTestAccountsDTO agentTestAccountsDTO = agentTestAccountsMapper.toDto(agentTestAccounts);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAgentTestAccountsMockMvc
            .perform(
                put(ENTITY_API_URL_ID, count.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(agentTestAccountsDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AgentTestAccounts in the database
        List<AgentTestAccounts> agentTestAccountsList = agentTestAccountsRepository.findAll();
        assertThat(agentTestAccountsList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamAgentTestAccounts() throws Exception {
        int databaseSizeBeforeUpdate = agentTestAccountsRepository.findAll().size();
        agentTestAccounts.setId(count.incrementAndGet());

        // Create the AgentTestAccounts
        AgentTestAccountsDTO agentTestAccountsDTO = agentTestAccountsMapper.toDto(agentTestAccounts);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAgentTestAccountsMockMvc
            .perform(
                put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(agentTestAccountsDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the AgentTestAccounts in the database
        List<AgentTestAccounts> agentTestAccountsList = agentTestAccountsRepository.findAll();
        assertThat(agentTestAccountsList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateAgentTestAccountsWithPatch() throws Exception {
        // Initialize the database
        agentTestAccountsRepository.saveAndFlush(agentTestAccounts);

        int databaseSizeBeforeUpdate = agentTestAccountsRepository.findAll().size();

        // Update the agentTestAccounts using partial update
        AgentTestAccounts partialUpdatedAgentTestAccounts = new AgentTestAccounts();
        partialUpdatedAgentTestAccounts.setId(agentTestAccounts.getId());

        partialUpdatedAgentTestAccounts.domain(UPDATED_DOMAIN).organization(UPDATED_ORGANIZATION);

        restAgentTestAccountsMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedAgentTestAccounts.getId())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedAgentTestAccounts))
            )
            .andExpect(status().isOk());

        // Validate the AgentTestAccounts in the database
        List<AgentTestAccounts> agentTestAccountsList = agentTestAccountsRepository.findAll();
        assertThat(agentTestAccountsList).hasSize(databaseSizeBeforeUpdate);
        AgentTestAccounts testAgentTestAccounts = agentTestAccountsList.get(agentTestAccountsList.size() - 1);
        assertThat(testAgentTestAccounts.getDomain()).isEqualTo(UPDATED_DOMAIN);
        assertThat(testAgentTestAccounts.getOrganization()).isEqualTo(UPDATED_ORGANIZATION);
    }

    @Test
    @Transactional
    void fullUpdateAgentTestAccountsWithPatch() throws Exception {
        // Initialize the database
        agentTestAccountsRepository.saveAndFlush(agentTestAccounts);

        int databaseSizeBeforeUpdate = agentTestAccountsRepository.findAll().size();

        // Update the agentTestAccounts using partial update
        AgentTestAccounts partialUpdatedAgentTestAccounts = new AgentTestAccounts();
        partialUpdatedAgentTestAccounts.setId(agentTestAccounts.getId());

        partialUpdatedAgentTestAccounts.domain(UPDATED_DOMAIN).organization(UPDATED_ORGANIZATION);

        restAgentTestAccountsMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedAgentTestAccounts.getId())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedAgentTestAccounts))
            )
            .andExpect(status().isOk());

        // Validate the AgentTestAccounts in the database
        List<AgentTestAccounts> agentTestAccountsList = agentTestAccountsRepository.findAll();
        assertThat(agentTestAccountsList).hasSize(databaseSizeBeforeUpdate);
        AgentTestAccounts testAgentTestAccounts = agentTestAccountsList.get(agentTestAccountsList.size() - 1);
        assertThat(testAgentTestAccounts.getDomain()).isEqualTo(UPDATED_DOMAIN);
        assertThat(testAgentTestAccounts.getOrganization()).isEqualTo(UPDATED_ORGANIZATION);
    }

    @Test
    @Transactional
    void patchNonExistingAgentTestAccounts() throws Exception {
        int databaseSizeBeforeUpdate = agentTestAccountsRepository.findAll().size();
        agentTestAccounts.setId(count.incrementAndGet());

        // Create the AgentTestAccounts
        AgentTestAccountsDTO agentTestAccountsDTO = agentTestAccountsMapper.toDto(agentTestAccounts);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restAgentTestAccountsMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, count.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(agentTestAccountsDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AgentTestAccounts in the database
        List<AgentTestAccounts> agentTestAccountsList = agentTestAccountsRepository.findAll();
        assertThat(agentTestAccountsList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchAgentTestAccounts() throws Exception {
        int databaseSizeBeforeUpdate = agentTestAccountsRepository.findAll().size();
        agentTestAccounts.setId(count.incrementAndGet());

        // Create the AgentTestAccounts
        AgentTestAccountsDTO agentTestAccountsDTO = agentTestAccountsMapper.toDto(agentTestAccounts);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAgentTestAccountsMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, count.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(agentTestAccountsDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AgentTestAccounts in the database
        List<AgentTestAccounts> agentTestAccountsList = agentTestAccountsRepository.findAll();
        assertThat(agentTestAccountsList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamAgentTestAccounts() throws Exception {
        int databaseSizeBeforeUpdate = agentTestAccountsRepository.findAll().size();
        agentTestAccounts.setId(count.incrementAndGet());

        // Create the AgentTestAccounts
        AgentTestAccountsDTO agentTestAccountsDTO = agentTestAccountsMapper.toDto(agentTestAccounts);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAgentTestAccountsMockMvc
            .perform(
                patch(ENTITY_API_URL)
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(agentTestAccountsDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the AgentTestAccounts in the database
        List<AgentTestAccounts> agentTestAccountsList = agentTestAccountsRepository.findAll();
        assertThat(agentTestAccountsList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteAgentTestAccounts() throws Exception {
        // Initialize the database
        agentTestAccountsRepository.saveAndFlush(agentTestAccounts);

        int databaseSizeBeforeDelete = agentTestAccountsRepository.findAll().size();

        // Delete the agentTestAccounts
        restAgentTestAccountsMockMvc
            .perform(delete(ENTITY_API_URL_ID, agentTestAccounts.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        List<AgentTestAccounts> agentTestAccountsList = agentTestAccountsRepository.findAll();
        assertThat(agentTestAccountsList).hasSize(databaseSizeBeforeDelete - 1);
    }
}
