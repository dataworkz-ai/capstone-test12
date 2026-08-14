package com.dw.agentapp.web.rest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.dw.agentapp.IntegrationTest;
import com.dw.agentapp.domain.AgentTestUser;
import com.dw.agentapp.repository.AgentTestUserRepository;
import com.dw.agentapp.service.dto.AgentTestUserDTO;
import com.dw.agentapp.service.mapper.AgentTestUserMapper;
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
 * Integration tests for the {@link AgentTestUserResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
class AgentTestUserResourceIT {

    private static final String DEFAULT_EMAIL = "AAAAAAAAAA";
    private static final String UPDATED_EMAIL = "BBBBBBBBBB";

    private static final String DEFAULT_FIRST_NAME = "AAAAAAAAAA";
    private static final String UPDATED_FIRST_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_LAST_NAME = "AAAAAAAAAA";
    private static final String UPDATED_LAST_NAME = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/v1/agent-test-users";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong count = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private AgentTestUserRepository agentTestUserRepository;

    @Autowired
    private AgentTestUserMapper agentTestUserMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restAgentTestUserMockMvc;

    private AgentTestUser agentTestUser;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static AgentTestUser createEntity(EntityManager em) {
        AgentTestUser agentTestUser = new AgentTestUser().email(DEFAULT_EMAIL).firstName(DEFAULT_FIRST_NAME).lastName(DEFAULT_LAST_NAME);
        agentTestUser.setId(count.incrementAndGet());
        return agentTestUser;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static AgentTestUser createUpdatedEntity(EntityManager em) {
        AgentTestUser agentTestUser = new AgentTestUser().email(UPDATED_EMAIL).firstName(UPDATED_FIRST_NAME).lastName(UPDATED_LAST_NAME);
        agentTestUser.setId(count.incrementAndGet());
        return agentTestUser;
    }

    @BeforeEach
    public void initTest() {
        agentTestUser = createEntity(em);
    }

    @Test
    @Transactional
    void createAgentTestUser() throws Exception {
        int databaseSizeBeforeCreate = agentTestUserRepository.findAll().size();
        // Create the AgentTestUser
        AgentTestUserDTO agentTestUserDTO = agentTestUserMapper.toDto(agentTestUser);
        restAgentTestUserMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(agentTestUserDTO))
            )
            .andExpect(status().isCreated());

        // Validate the AgentTestUser in the database
        List<AgentTestUser> agentTestUserList = agentTestUserRepository.findAll();
        assertThat(agentTestUserList).hasSize(databaseSizeBeforeCreate + 1);
        AgentTestUser testAgentTestUser = agentTestUserList.get(agentTestUserList.size() - 1);
        assertThat(testAgentTestUser.getEmail()).isEqualTo(DEFAULT_EMAIL);
        assertThat(testAgentTestUser.getFirstName()).isEqualTo(DEFAULT_FIRST_NAME);
        assertThat(testAgentTestUser.getLastName()).isEqualTo(DEFAULT_LAST_NAME);
    }

    @Test
    @Transactional
    void createAgentTestUserWithExistingId() throws Exception {
        // Create the AgentTestUser with an existing ID
        agentTestUserRepository.saveAndFlush(agentTestUser);
        AgentTestUserDTO agentTestUserDTO = agentTestUserMapper.toDto(agentTestUser);

        int databaseSizeBeforeCreate = agentTestUserRepository.findAll().size();

        // An entity with an existing ID cannot be created, so this API call must fail
        restAgentTestUserMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(agentTestUserDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AgentTestUser in the database
        List<AgentTestUser> agentTestUserList = agentTestUserRepository.findAll();
        assertThat(agentTestUserList).hasSize(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllAgentTestUsers() throws Exception {
        // Initialize the database
        agentTestUserRepository.saveAndFlush(agentTestUser);

        // Get all the agentTestUserList
        restAgentTestUserMockMvc
            .perform(get(ENTITY_API_URL))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(agentTestUser.getId().intValue())))
            .andExpect(jsonPath("$.[*].email").value(hasItem(DEFAULT_EMAIL)))
            .andExpect(jsonPath("$.[*].firstName").value(hasItem(DEFAULT_FIRST_NAME)))
            .andExpect(jsonPath("$.[*].lastName").value(hasItem(DEFAULT_LAST_NAME)));
    }

    @Test
    @Transactional
    void getAgentTestUser() throws Exception {
        // Initialize the database
        agentTestUserRepository.saveAndFlush(agentTestUser);

        // Get the agentTestUser
        restAgentTestUserMockMvc
            .perform(get(ENTITY_API_URL_ID, agentTestUser.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(agentTestUser.getId().intValue()))
            .andExpect(jsonPath("$.email").value(DEFAULT_EMAIL))
            .andExpect(jsonPath("$.firstName").value(DEFAULT_FIRST_NAME))
            .andExpect(jsonPath("$.lastName").value(DEFAULT_LAST_NAME));
    }

    @Test
    @Transactional
    void getNonExistingAgentTestUser() throws Exception {
        // Get the agentTestUser
        restAgentTestUserMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putNewAgentTestUser() throws Exception {
        // Initialize the database
        agentTestUserRepository.saveAndFlush(agentTestUser);

        int databaseSizeBeforeUpdate = agentTestUserRepository.findAll().size();

        // Update the agentTestUser
        AgentTestUser updatedAgentTestUser = agentTestUserRepository.findById(agentTestUser.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedAgentTestUser are not directly saved in db
        em.detach(updatedAgentTestUser);
        updatedAgentTestUser.email(UPDATED_EMAIL).firstName(UPDATED_FIRST_NAME).lastName(UPDATED_LAST_NAME);
        AgentTestUserDTO agentTestUserDTO = agentTestUserMapper.toDto(updatedAgentTestUser);

        restAgentTestUserMockMvc
            .perform(
                put(ENTITY_API_URL_ID, agentTestUser.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(agentTestUserDTO))
            )
            .andExpect(status().isOk());

        // Validate the AgentTestUser in the database
        List<AgentTestUser> agentTestUserList = agentTestUserRepository.findAll();
        assertThat(agentTestUserList).hasSize(databaseSizeBeforeUpdate);
        AgentTestUser testAgentTestUser = agentTestUserList.get(agentTestUserList.size() - 1);
        assertThat(testAgentTestUser.getEmail()).isEqualTo(UPDATED_EMAIL);
        assertThat(testAgentTestUser.getFirstName()).isEqualTo(UPDATED_FIRST_NAME);
        assertThat(testAgentTestUser.getLastName()).isEqualTo(UPDATED_LAST_NAME);
    }

    @Test
    @Transactional
    void putNonExistingAgentTestUser() throws Exception {
        int databaseSizeBeforeUpdate = agentTestUserRepository.findAll().size();
        agentTestUser.setId(count.incrementAndGet());

        // Create the AgentTestUser
        AgentTestUserDTO agentTestUserDTO = agentTestUserMapper.toDto(agentTestUser);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restAgentTestUserMockMvc
            .perform(
                put(ENTITY_API_URL_ID, agentTestUser.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(agentTestUserDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AgentTestUser in the database
        List<AgentTestUser> agentTestUserList = agentTestUserRepository.findAll();
        assertThat(agentTestUserList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchAgentTestUser() throws Exception {
        int databaseSizeBeforeUpdate = agentTestUserRepository.findAll().size();
        agentTestUser.setId(count.incrementAndGet());

        // Create the AgentTestUser
        AgentTestUserDTO agentTestUserDTO = agentTestUserMapper.toDto(agentTestUser);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAgentTestUserMockMvc
            .perform(
                put(ENTITY_API_URL_ID, count.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(agentTestUserDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AgentTestUser in the database
        List<AgentTestUser> agentTestUserList = agentTestUserRepository.findAll();
        assertThat(agentTestUserList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamAgentTestUser() throws Exception {
        int databaseSizeBeforeUpdate = agentTestUserRepository.findAll().size();
        agentTestUser.setId(count.incrementAndGet());

        // Create the AgentTestUser
        AgentTestUserDTO agentTestUserDTO = agentTestUserMapper.toDto(agentTestUser);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAgentTestUserMockMvc
            .perform(
                put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(agentTestUserDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the AgentTestUser in the database
        List<AgentTestUser> agentTestUserList = agentTestUserRepository.findAll();
        assertThat(agentTestUserList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateAgentTestUserWithPatch() throws Exception {
        // Initialize the database
        agentTestUserRepository.saveAndFlush(agentTestUser);

        int databaseSizeBeforeUpdate = agentTestUserRepository.findAll().size();

        // Update the agentTestUser using partial update
        AgentTestUser partialUpdatedAgentTestUser = new AgentTestUser();
        partialUpdatedAgentTestUser.setId(agentTestUser.getId());

        partialUpdatedAgentTestUser.firstName(UPDATED_FIRST_NAME).lastName(UPDATED_LAST_NAME);

        restAgentTestUserMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedAgentTestUser.getId())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedAgentTestUser))
            )
            .andExpect(status().isOk());

        // Validate the AgentTestUser in the database
        List<AgentTestUser> agentTestUserList = agentTestUserRepository.findAll();
        assertThat(agentTestUserList).hasSize(databaseSizeBeforeUpdate);
        AgentTestUser testAgentTestUser = agentTestUserList.get(agentTestUserList.size() - 1);
        assertThat(testAgentTestUser.getEmail()).isEqualTo(DEFAULT_EMAIL);
        assertThat(testAgentTestUser.getFirstName()).isEqualTo(UPDATED_FIRST_NAME);
        assertThat(testAgentTestUser.getLastName()).isEqualTo(UPDATED_LAST_NAME);
    }

    @Test
    @Transactional
    void fullUpdateAgentTestUserWithPatch() throws Exception {
        // Initialize the database
        agentTestUserRepository.saveAndFlush(agentTestUser);

        int databaseSizeBeforeUpdate = agentTestUserRepository.findAll().size();

        // Update the agentTestUser using partial update
        AgentTestUser partialUpdatedAgentTestUser = new AgentTestUser();
        partialUpdatedAgentTestUser.setId(agentTestUser.getId());

        partialUpdatedAgentTestUser.email(UPDATED_EMAIL).firstName(UPDATED_FIRST_NAME).lastName(UPDATED_LAST_NAME);

        restAgentTestUserMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedAgentTestUser.getId())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedAgentTestUser))
            )
            .andExpect(status().isOk());

        // Validate the AgentTestUser in the database
        List<AgentTestUser> agentTestUserList = agentTestUserRepository.findAll();
        assertThat(agentTestUserList).hasSize(databaseSizeBeforeUpdate);
        AgentTestUser testAgentTestUser = agentTestUserList.get(agentTestUserList.size() - 1);
        assertThat(testAgentTestUser.getEmail()).isEqualTo(UPDATED_EMAIL);
        assertThat(testAgentTestUser.getFirstName()).isEqualTo(UPDATED_FIRST_NAME);
        assertThat(testAgentTestUser.getLastName()).isEqualTo(UPDATED_LAST_NAME);
    }

    @Test
    @Transactional
    void patchNonExistingAgentTestUser() throws Exception {
        int databaseSizeBeforeUpdate = agentTestUserRepository.findAll().size();
        agentTestUser.setId(count.incrementAndGet());

        // Create the AgentTestUser
        AgentTestUserDTO agentTestUserDTO = agentTestUserMapper.toDto(agentTestUser);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restAgentTestUserMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, count.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(agentTestUserDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AgentTestUser in the database
        List<AgentTestUser> agentTestUserList = agentTestUserRepository.findAll();
        assertThat(agentTestUserList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchAgentTestUser() throws Exception {
        int databaseSizeBeforeUpdate = agentTestUserRepository.findAll().size();
        agentTestUser.setId(count.incrementAndGet());

        // Create the AgentTestUser
        AgentTestUserDTO agentTestUserDTO = agentTestUserMapper.toDto(agentTestUser);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAgentTestUserMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, count.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(agentTestUserDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AgentTestUser in the database
        List<AgentTestUser> agentTestUserList = agentTestUserRepository.findAll();
        assertThat(agentTestUserList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamAgentTestUser() throws Exception {
        int databaseSizeBeforeUpdate = agentTestUserRepository.findAll().size();
        agentTestUser.setId(count.incrementAndGet());

        // Create the AgentTestUser
        AgentTestUserDTO agentTestUserDTO = agentTestUserMapper.toDto(agentTestUser);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAgentTestUserMockMvc
            .perform(
                patch(ENTITY_API_URL)
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(agentTestUserDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the AgentTestUser in the database
        List<AgentTestUser> agentTestUserList = agentTestUserRepository.findAll();
        assertThat(agentTestUserList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteAgentTestUser() throws Exception {
        // Initialize the database
        agentTestUserRepository.saveAndFlush(agentTestUser);

        int databaseSizeBeforeDelete = agentTestUserRepository.findAll().size();

        // Delete the agentTestUser
        restAgentTestUserMockMvc
            .perform(delete(ENTITY_API_URL_ID, agentTestUser.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        List<AgentTestUser> agentTestUserList = agentTestUserRepository.findAll();
        assertThat(agentTestUserList).hasSize(databaseSizeBeforeDelete - 1);
    }
}
