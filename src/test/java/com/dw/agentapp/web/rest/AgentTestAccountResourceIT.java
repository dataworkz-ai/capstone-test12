package com.dw.agentapp.web.rest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.dw.agentapp.IntegrationTest;
import com.dw.agentapp.domain.AgentTestAccount;
import com.dw.agentapp.repository.AgentTestAccountRepository;
import com.dw.agentapp.service.dto.AgentTestAccountDTO;
import com.dw.agentapp.service.mapper.AgentTestAccountMapper;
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
 * Integration tests for the {@link AgentTestAccountResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
class AgentTestAccountResourceIT {

    private static final String DEFAULT_DOMAIN = "AAAAAAAAAA";
    private static final String UPDATED_DOMAIN = "BBBBBBBBBB";

    private static final String DEFAULT_ORGANIZATION = "AAAAAAAAAA";
    private static final String UPDATED_ORGANIZATION = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/v1/agent-test-accounts";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong count = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private AgentTestAccountRepository agentTestAccountRepository;

    @Autowired
    private AgentTestAccountMapper agentTestAccountMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restAgentTestAccountMockMvc;

    private AgentTestAccount agentTestAccount;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static AgentTestAccount createEntity(EntityManager em) {
        AgentTestAccount agentTestAccount = new AgentTestAccount().domain(DEFAULT_DOMAIN).organization(DEFAULT_ORGANIZATION);
        agentTestAccount.setId(count.incrementAndGet());
        return agentTestAccount;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static AgentTestAccount createUpdatedEntity(EntityManager em) {
        AgentTestAccount agentTestAccount = new AgentTestAccount().domain(UPDATED_DOMAIN).organization(UPDATED_ORGANIZATION);
        agentTestAccount.setId(count.incrementAndGet());
        return agentTestAccount;
    }

    @BeforeEach
    public void initTest() {
        agentTestAccount = createEntity(em);
    }

    @Test
    @Transactional
    void createAgentTestAccount() throws Exception {
        int databaseSizeBeforeCreate = agentTestAccountRepository.findAll().size();
        // Create the AgentTestAccount
        AgentTestAccountDTO agentTestAccountDTO = agentTestAccountMapper.toDto(agentTestAccount);
        restAgentTestAccountMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(agentTestAccountDTO))
            )
            .andExpect(status().isCreated());

        // Validate the AgentTestAccount in the database
        List<AgentTestAccount> agentTestAccountList = agentTestAccountRepository.findAll();
        assertThat(agentTestAccountList).hasSize(databaseSizeBeforeCreate + 1);
        AgentTestAccount testAgentTestAccount = agentTestAccountList.get(agentTestAccountList.size() - 1);
        assertThat(testAgentTestAccount.getDomain()).isEqualTo(DEFAULT_DOMAIN);
        assertThat(testAgentTestAccount.getOrganization()).isEqualTo(DEFAULT_ORGANIZATION);
    }

    @Test
    @Transactional
    void createAgentTestAccountWithExistingId() throws Exception {
        // Create the AgentTestAccount with an existing ID
        agentTestAccountRepository.saveAndFlush(agentTestAccount);
        AgentTestAccountDTO agentTestAccountDTO = agentTestAccountMapper.toDto(agentTestAccount);

        int databaseSizeBeforeCreate = agentTestAccountRepository.findAll().size();

        // An entity with an existing ID cannot be created, so this API call must fail
        restAgentTestAccountMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(agentTestAccountDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AgentTestAccount in the database
        List<AgentTestAccount> agentTestAccountList = agentTestAccountRepository.findAll();
        assertThat(agentTestAccountList).hasSize(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllAgentTestAccounts() throws Exception {
        // Initialize the database
        agentTestAccountRepository.saveAndFlush(agentTestAccount);

        // Get all the agentTestAccountList
        restAgentTestAccountMockMvc
            .perform(get(ENTITY_API_URL))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(agentTestAccount.getId().intValue())))
            .andExpect(jsonPath("$.[*].domain").value(hasItem(DEFAULT_DOMAIN)))
            .andExpect(jsonPath("$.[*].organization").value(hasItem(DEFAULT_ORGANIZATION)));
    }

    @Test
    @Transactional
    void getAgentTestAccount() throws Exception {
        // Initialize the database
        agentTestAccountRepository.saveAndFlush(agentTestAccount);

        // Get the agentTestAccount
        restAgentTestAccountMockMvc
            .perform(get(ENTITY_API_URL_ID, agentTestAccount.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(agentTestAccount.getId().intValue()))
            .andExpect(jsonPath("$.domain").value(DEFAULT_DOMAIN))
            .andExpect(jsonPath("$.organization").value(DEFAULT_ORGANIZATION));
    }

    @Test
    @Transactional
    void getNonExistingAgentTestAccount() throws Exception {
        // Get the agentTestAccount
        restAgentTestAccountMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putNewAgentTestAccount() throws Exception {
        // Initialize the database
        agentTestAccountRepository.saveAndFlush(agentTestAccount);

        int databaseSizeBeforeUpdate = agentTestAccountRepository.findAll().size();

        // Update the agentTestAccount
        AgentTestAccount updatedAgentTestAccount = agentTestAccountRepository.findById(agentTestAccount.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedAgentTestAccount are not directly saved in db
        em.detach(updatedAgentTestAccount);
        updatedAgentTestAccount.domain(UPDATED_DOMAIN).organization(UPDATED_ORGANIZATION);
        AgentTestAccountDTO agentTestAccountDTO = agentTestAccountMapper.toDto(updatedAgentTestAccount);

        restAgentTestAccountMockMvc
            .perform(
                put(ENTITY_API_URL_ID, agentTestAccount.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(agentTestAccountDTO))
            )
            .andExpect(status().isOk());

        // Validate the AgentTestAccount in the database
        List<AgentTestAccount> agentTestAccountList = agentTestAccountRepository.findAll();
        assertThat(agentTestAccountList).hasSize(databaseSizeBeforeUpdate);
        AgentTestAccount testAgentTestAccount = agentTestAccountList.get(agentTestAccountList.size() - 1);
        assertThat(testAgentTestAccount.getDomain()).isEqualTo(UPDATED_DOMAIN);
        assertThat(testAgentTestAccount.getOrganization()).isEqualTo(UPDATED_ORGANIZATION);
    }

    @Test
    @Transactional
    void putNonExistingAgentTestAccount() throws Exception {
        int databaseSizeBeforeUpdate = agentTestAccountRepository.findAll().size();
        agentTestAccount.setId(count.incrementAndGet());

        // Create the AgentTestAccount
        AgentTestAccountDTO agentTestAccountDTO = agentTestAccountMapper.toDto(agentTestAccount);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restAgentTestAccountMockMvc
            .perform(
                put(ENTITY_API_URL_ID, agentTestAccount.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(agentTestAccountDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AgentTestAccount in the database
        List<AgentTestAccount> agentTestAccountList = agentTestAccountRepository.findAll();
        assertThat(agentTestAccountList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchAgentTestAccount() throws Exception {
        int databaseSizeBeforeUpdate = agentTestAccountRepository.findAll().size();
        agentTestAccount.setId(count.incrementAndGet());

        // Create the AgentTestAccount
        AgentTestAccountDTO agentTestAccountDTO = agentTestAccountMapper.toDto(agentTestAccount);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAgentTestAccountMockMvc
            .perform(
                put(ENTITY_API_URL_ID, count.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(agentTestAccountDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AgentTestAccount in the database
        List<AgentTestAccount> agentTestAccountList = agentTestAccountRepository.findAll();
        assertThat(agentTestAccountList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamAgentTestAccount() throws Exception {
        int databaseSizeBeforeUpdate = agentTestAccountRepository.findAll().size();
        agentTestAccount.setId(count.incrementAndGet());

        // Create the AgentTestAccount
        AgentTestAccountDTO agentTestAccountDTO = agentTestAccountMapper.toDto(agentTestAccount);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAgentTestAccountMockMvc
            .perform(
                put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(agentTestAccountDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the AgentTestAccount in the database
        List<AgentTestAccount> agentTestAccountList = agentTestAccountRepository.findAll();
        assertThat(agentTestAccountList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateAgentTestAccountWithPatch() throws Exception {
        // Initialize the database
        agentTestAccountRepository.saveAndFlush(agentTestAccount);

        int databaseSizeBeforeUpdate = agentTestAccountRepository.findAll().size();

        // Update the agentTestAccount using partial update
        AgentTestAccount partialUpdatedAgentTestAccount = new AgentTestAccount();
        partialUpdatedAgentTestAccount.setId(agentTestAccount.getId());

        partialUpdatedAgentTestAccount.organization(UPDATED_ORGANIZATION);

        restAgentTestAccountMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedAgentTestAccount.getId())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedAgentTestAccount))
            )
            .andExpect(status().isOk());

        // Validate the AgentTestAccount in the database
        List<AgentTestAccount> agentTestAccountList = agentTestAccountRepository.findAll();
        assertThat(agentTestAccountList).hasSize(databaseSizeBeforeUpdate);
        AgentTestAccount testAgentTestAccount = agentTestAccountList.get(agentTestAccountList.size() - 1);
        assertThat(testAgentTestAccount.getDomain()).isEqualTo(DEFAULT_DOMAIN);
        assertThat(testAgentTestAccount.getOrganization()).isEqualTo(UPDATED_ORGANIZATION);
    }

    @Test
    @Transactional
    void fullUpdateAgentTestAccountWithPatch() throws Exception {
        // Initialize the database
        agentTestAccountRepository.saveAndFlush(agentTestAccount);

        int databaseSizeBeforeUpdate = agentTestAccountRepository.findAll().size();

        // Update the agentTestAccount using partial update
        AgentTestAccount partialUpdatedAgentTestAccount = new AgentTestAccount();
        partialUpdatedAgentTestAccount.setId(agentTestAccount.getId());

        partialUpdatedAgentTestAccount.domain(UPDATED_DOMAIN).organization(UPDATED_ORGANIZATION);

        restAgentTestAccountMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedAgentTestAccount.getId())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedAgentTestAccount))
            )
            .andExpect(status().isOk());

        // Validate the AgentTestAccount in the database
        List<AgentTestAccount> agentTestAccountList = agentTestAccountRepository.findAll();
        assertThat(agentTestAccountList).hasSize(databaseSizeBeforeUpdate);
        AgentTestAccount testAgentTestAccount = agentTestAccountList.get(agentTestAccountList.size() - 1);
        assertThat(testAgentTestAccount.getDomain()).isEqualTo(UPDATED_DOMAIN);
        assertThat(testAgentTestAccount.getOrganization()).isEqualTo(UPDATED_ORGANIZATION);
    }

    @Test
    @Transactional
    void patchNonExistingAgentTestAccount() throws Exception {
        int databaseSizeBeforeUpdate = agentTestAccountRepository.findAll().size();
        agentTestAccount.setId(count.incrementAndGet());

        // Create the AgentTestAccount
        AgentTestAccountDTO agentTestAccountDTO = agentTestAccountMapper.toDto(agentTestAccount);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restAgentTestAccountMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, count.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(agentTestAccountDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AgentTestAccount in the database
        List<AgentTestAccount> agentTestAccountList = agentTestAccountRepository.findAll();
        assertThat(agentTestAccountList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchAgentTestAccount() throws Exception {
        int databaseSizeBeforeUpdate = agentTestAccountRepository.findAll().size();
        agentTestAccount.setId(count.incrementAndGet());

        // Create the AgentTestAccount
        AgentTestAccountDTO agentTestAccountDTO = agentTestAccountMapper.toDto(agentTestAccount);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAgentTestAccountMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, count.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(agentTestAccountDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AgentTestAccount in the database
        List<AgentTestAccount> agentTestAccountList = agentTestAccountRepository.findAll();
        assertThat(agentTestAccountList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamAgentTestAccount() throws Exception {
        int databaseSizeBeforeUpdate = agentTestAccountRepository.findAll().size();
        agentTestAccount.setId(count.incrementAndGet());

        // Create the AgentTestAccount
        AgentTestAccountDTO agentTestAccountDTO = agentTestAccountMapper.toDto(agentTestAccount);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAgentTestAccountMockMvc
            .perform(
                patch(ENTITY_API_URL)
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(agentTestAccountDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the AgentTestAccount in the database
        List<AgentTestAccount> agentTestAccountList = agentTestAccountRepository.findAll();
        assertThat(agentTestAccountList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteAgentTestAccount() throws Exception {
        // Initialize the database
        agentTestAccountRepository.saveAndFlush(agentTestAccount);

        int databaseSizeBeforeDelete = agentTestAccountRepository.findAll().size();

        // Delete the agentTestAccount
        restAgentTestAccountMockMvc
            .perform(delete(ENTITY_API_URL_ID, agentTestAccount.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        List<AgentTestAccount> agentTestAccountList = agentTestAccountRepository.findAll();
        assertThat(agentTestAccountList).hasSize(databaseSizeBeforeDelete - 1);
    }
}
