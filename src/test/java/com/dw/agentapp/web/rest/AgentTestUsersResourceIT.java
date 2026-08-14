package com.dw.agentapp.web.rest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.dw.agentapp.IntegrationTest;
import com.dw.agentapp.domain.AgentTestUsers;
import com.dw.agentapp.repository.AgentTestUsersRepository;
import com.dw.agentapp.service.dto.AgentTestUsersDTO;
import com.dw.agentapp.service.mapper.AgentTestUsersMapper;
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
 * Integration tests for the {@link AgentTestUsersResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
class AgentTestUsersResourceIT {

    private static final Long DEFAULT_BILLING_ADDRESS_ID = 1L;
    private static final Long UPDATED_BILLING_ADDRESS_ID = 2L;

    private static final String DEFAULT_EMAIL = "AAAAAAAAAA";
    private static final String UPDATED_EMAIL = "BBBBBBBBBB";

    private static final String DEFAULT_FIRST_NAME = "AAAAAAAAAA";
    private static final String UPDATED_FIRST_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_LAST_NAME = "AAAAAAAAAA";
    private static final String UPDATED_LAST_NAME = "BBBBBBBBBB";

    private static final Long DEFAULT_SHIPPING_ADDRESS_ID = 1L;
    private static final Long UPDATED_SHIPPING_ADDRESS_ID = 2L;

    private static final String ENTITY_API_URL = "/api/v1/agent-test-users";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong count = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private AgentTestUsersRepository agentTestUsersRepository;

    @Autowired
    private AgentTestUsersMapper agentTestUsersMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restAgentTestUsersMockMvc;

    private AgentTestUsers agentTestUsers;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static AgentTestUsers createEntity(EntityManager em) {
        AgentTestUsers agentTestUsers = new AgentTestUsers()
            .billingAddressId(DEFAULT_BILLING_ADDRESS_ID)
            .email(DEFAULT_EMAIL)
            .firstName(DEFAULT_FIRST_NAME)
            .lastName(DEFAULT_LAST_NAME)
            .shippingAddressId(DEFAULT_SHIPPING_ADDRESS_ID);
        agentTestUsers.setId(count.incrementAndGet());
        return agentTestUsers;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static AgentTestUsers createUpdatedEntity(EntityManager em) {
        AgentTestUsers agentTestUsers = new AgentTestUsers()
            .billingAddressId(UPDATED_BILLING_ADDRESS_ID)
            .email(UPDATED_EMAIL)
            .firstName(UPDATED_FIRST_NAME)
            .lastName(UPDATED_LAST_NAME)
            .shippingAddressId(UPDATED_SHIPPING_ADDRESS_ID);
        agentTestUsers.setId(count.incrementAndGet());
        return agentTestUsers;
    }

    @BeforeEach
    public void initTest() {
        agentTestUsers = createEntity(em);
    }

    @Test
    @Transactional
    void createAgentTestUsers() throws Exception {
        int databaseSizeBeforeCreate = agentTestUsersRepository.findAll().size();
        // Create the AgentTestUsers
        AgentTestUsersDTO agentTestUsersDTO = agentTestUsersMapper.toDto(agentTestUsers);
        restAgentTestUsersMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(agentTestUsersDTO))
            )
            .andExpect(status().isCreated());

        // Validate the AgentTestUsers in the database
        List<AgentTestUsers> agentTestUsersList = agentTestUsersRepository.findAll();
        assertThat(agentTestUsersList).hasSize(databaseSizeBeforeCreate + 1);
        AgentTestUsers testAgentTestUsers = agentTestUsersList.get(agentTestUsersList.size() - 1);
        assertThat(testAgentTestUsers.getBillingAddressId()).isEqualTo(DEFAULT_BILLING_ADDRESS_ID);
        assertThat(testAgentTestUsers.getEmail()).isEqualTo(DEFAULT_EMAIL);
        assertThat(testAgentTestUsers.getFirstName()).isEqualTo(DEFAULT_FIRST_NAME);
        assertThat(testAgentTestUsers.getLastName()).isEqualTo(DEFAULT_LAST_NAME);
        assertThat(testAgentTestUsers.getShippingAddressId()).isEqualTo(DEFAULT_SHIPPING_ADDRESS_ID);
    }

    @Test
    @Transactional
    void createAgentTestUsersWithExistingId() throws Exception {
        // Create the AgentTestUsers with an existing ID
        agentTestUsersRepository.saveAndFlush(agentTestUsers);
        AgentTestUsersDTO agentTestUsersDTO = agentTestUsersMapper.toDto(agentTestUsers);

        int databaseSizeBeforeCreate = agentTestUsersRepository.findAll().size();

        // An entity with an existing ID cannot be created, so this API call must fail
        restAgentTestUsersMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(agentTestUsersDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AgentTestUsers in the database
        List<AgentTestUsers> agentTestUsersList = agentTestUsersRepository.findAll();
        assertThat(agentTestUsersList).hasSize(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllAgentTestUsers() throws Exception {
        // Initialize the database
        agentTestUsersRepository.saveAndFlush(agentTestUsers);

        // Get all the agentTestUsersList
        restAgentTestUsersMockMvc
            .perform(get(ENTITY_API_URL))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(agentTestUsers.getId().intValue())))
            .andExpect(jsonPath("$.[*].billingAddressId").value(hasItem(DEFAULT_BILLING_ADDRESS_ID.intValue())))
            .andExpect(jsonPath("$.[*].email").value(hasItem(DEFAULT_EMAIL)))
            .andExpect(jsonPath("$.[*].firstName").value(hasItem(DEFAULT_FIRST_NAME)))
            .andExpect(jsonPath("$.[*].lastName").value(hasItem(DEFAULT_LAST_NAME)))
            .andExpect(jsonPath("$.[*].shippingAddressId").value(hasItem(DEFAULT_SHIPPING_ADDRESS_ID.intValue())));
    }

    @Test
    @Transactional
    void getAgentTestUsers() throws Exception {
        // Initialize the database
        agentTestUsersRepository.saveAndFlush(agentTestUsers);

        // Get the agentTestUsers
        restAgentTestUsersMockMvc
            .perform(get(ENTITY_API_URL_ID, agentTestUsers.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(agentTestUsers.getId().intValue()))
            .andExpect(jsonPath("$.billingAddressId").value(DEFAULT_BILLING_ADDRESS_ID.intValue()))
            .andExpect(jsonPath("$.email").value(DEFAULT_EMAIL))
            .andExpect(jsonPath("$.firstName").value(DEFAULT_FIRST_NAME))
            .andExpect(jsonPath("$.lastName").value(DEFAULT_LAST_NAME))
            .andExpect(jsonPath("$.shippingAddressId").value(DEFAULT_SHIPPING_ADDRESS_ID.intValue()));
    }

    @Test
    @Transactional
    void getNonExistingAgentTestUsers() throws Exception {
        // Get the agentTestUsers
        restAgentTestUsersMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putNewAgentTestUsers() throws Exception {
        // Initialize the database
        agentTestUsersRepository.saveAndFlush(agentTestUsers);

        int databaseSizeBeforeUpdate = agentTestUsersRepository.findAll().size();

        // Update the agentTestUsers
        AgentTestUsers updatedAgentTestUsers = agentTestUsersRepository.findById(agentTestUsers.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedAgentTestUsers are not directly saved in db
        em.detach(updatedAgentTestUsers);
        updatedAgentTestUsers
            .billingAddressId(UPDATED_BILLING_ADDRESS_ID)
            .email(UPDATED_EMAIL)
            .firstName(UPDATED_FIRST_NAME)
            .lastName(UPDATED_LAST_NAME)
            .shippingAddressId(UPDATED_SHIPPING_ADDRESS_ID);
        AgentTestUsersDTO agentTestUsersDTO = agentTestUsersMapper.toDto(updatedAgentTestUsers);

        restAgentTestUsersMockMvc
            .perform(
                put(ENTITY_API_URL_ID, agentTestUsers.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(agentTestUsersDTO))
            )
            .andExpect(status().isOk());

        // Validate the AgentTestUsers in the database
        List<AgentTestUsers> agentTestUsersList = agentTestUsersRepository.findAll();
        assertThat(agentTestUsersList).hasSize(databaseSizeBeforeUpdate);
        AgentTestUsers testAgentTestUsers = agentTestUsersList.get(agentTestUsersList.size() - 1);
        assertThat(testAgentTestUsers.getBillingAddressId()).isEqualTo(UPDATED_BILLING_ADDRESS_ID);
        assertThat(testAgentTestUsers.getEmail()).isEqualTo(UPDATED_EMAIL);
        assertThat(testAgentTestUsers.getFirstName()).isEqualTo(UPDATED_FIRST_NAME);
        assertThat(testAgentTestUsers.getLastName()).isEqualTo(UPDATED_LAST_NAME);
        assertThat(testAgentTestUsers.getShippingAddressId()).isEqualTo(UPDATED_SHIPPING_ADDRESS_ID);
    }

    @Test
    @Transactional
    void putNonExistingAgentTestUsers() throws Exception {
        int databaseSizeBeforeUpdate = agentTestUsersRepository.findAll().size();
        agentTestUsers.setId(count.incrementAndGet());

        // Create the AgentTestUsers
        AgentTestUsersDTO agentTestUsersDTO = agentTestUsersMapper.toDto(agentTestUsers);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restAgentTestUsersMockMvc
            .perform(
                put(ENTITY_API_URL_ID, agentTestUsers.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(agentTestUsersDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AgentTestUsers in the database
        List<AgentTestUsers> agentTestUsersList = agentTestUsersRepository.findAll();
        assertThat(agentTestUsersList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchAgentTestUsers() throws Exception {
        int databaseSizeBeforeUpdate = agentTestUsersRepository.findAll().size();
        agentTestUsers.setId(count.incrementAndGet());

        // Create the AgentTestUsers
        AgentTestUsersDTO agentTestUsersDTO = agentTestUsersMapper.toDto(agentTestUsers);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAgentTestUsersMockMvc
            .perform(
                put(ENTITY_API_URL_ID, count.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(agentTestUsersDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AgentTestUsers in the database
        List<AgentTestUsers> agentTestUsersList = agentTestUsersRepository.findAll();
        assertThat(agentTestUsersList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamAgentTestUsers() throws Exception {
        int databaseSizeBeforeUpdate = agentTestUsersRepository.findAll().size();
        agentTestUsers.setId(count.incrementAndGet());

        // Create the AgentTestUsers
        AgentTestUsersDTO agentTestUsersDTO = agentTestUsersMapper.toDto(agentTestUsers);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAgentTestUsersMockMvc
            .perform(
                put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(agentTestUsersDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the AgentTestUsers in the database
        List<AgentTestUsers> agentTestUsersList = agentTestUsersRepository.findAll();
        assertThat(agentTestUsersList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateAgentTestUsersWithPatch() throws Exception {
        // Initialize the database
        agentTestUsersRepository.saveAndFlush(agentTestUsers);

        int databaseSizeBeforeUpdate = agentTestUsersRepository.findAll().size();

        // Update the agentTestUsers using partial update
        AgentTestUsers partialUpdatedAgentTestUsers = new AgentTestUsers();
        partialUpdatedAgentTestUsers.setId(agentTestUsers.getId());

        partialUpdatedAgentTestUsers.billingAddressId(UPDATED_BILLING_ADDRESS_ID).email(UPDATED_EMAIL).lastName(UPDATED_LAST_NAME);

        restAgentTestUsersMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedAgentTestUsers.getId())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedAgentTestUsers))
            )
            .andExpect(status().isOk());

        // Validate the AgentTestUsers in the database
        List<AgentTestUsers> agentTestUsersList = agentTestUsersRepository.findAll();
        assertThat(agentTestUsersList).hasSize(databaseSizeBeforeUpdate);
        AgentTestUsers testAgentTestUsers = agentTestUsersList.get(agentTestUsersList.size() - 1);
        assertThat(testAgentTestUsers.getBillingAddressId()).isEqualTo(UPDATED_BILLING_ADDRESS_ID);
        assertThat(testAgentTestUsers.getEmail()).isEqualTo(UPDATED_EMAIL);
        assertThat(testAgentTestUsers.getFirstName()).isEqualTo(DEFAULT_FIRST_NAME);
        assertThat(testAgentTestUsers.getLastName()).isEqualTo(UPDATED_LAST_NAME);
        assertThat(testAgentTestUsers.getShippingAddressId()).isEqualTo(DEFAULT_SHIPPING_ADDRESS_ID);
    }

    @Test
    @Transactional
    void fullUpdateAgentTestUsersWithPatch() throws Exception {
        // Initialize the database
        agentTestUsersRepository.saveAndFlush(agentTestUsers);

        int databaseSizeBeforeUpdate = agentTestUsersRepository.findAll().size();

        // Update the agentTestUsers using partial update
        AgentTestUsers partialUpdatedAgentTestUsers = new AgentTestUsers();
        partialUpdatedAgentTestUsers.setId(agentTestUsers.getId());

        partialUpdatedAgentTestUsers
            .billingAddressId(UPDATED_BILLING_ADDRESS_ID)
            .email(UPDATED_EMAIL)
            .firstName(UPDATED_FIRST_NAME)
            .lastName(UPDATED_LAST_NAME)
            .shippingAddressId(UPDATED_SHIPPING_ADDRESS_ID);

        restAgentTestUsersMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedAgentTestUsers.getId())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedAgentTestUsers))
            )
            .andExpect(status().isOk());

        // Validate the AgentTestUsers in the database
        List<AgentTestUsers> agentTestUsersList = agentTestUsersRepository.findAll();
        assertThat(agentTestUsersList).hasSize(databaseSizeBeforeUpdate);
        AgentTestUsers testAgentTestUsers = agentTestUsersList.get(agentTestUsersList.size() - 1);
        assertThat(testAgentTestUsers.getBillingAddressId()).isEqualTo(UPDATED_BILLING_ADDRESS_ID);
        assertThat(testAgentTestUsers.getEmail()).isEqualTo(UPDATED_EMAIL);
        assertThat(testAgentTestUsers.getFirstName()).isEqualTo(UPDATED_FIRST_NAME);
        assertThat(testAgentTestUsers.getLastName()).isEqualTo(UPDATED_LAST_NAME);
        assertThat(testAgentTestUsers.getShippingAddressId()).isEqualTo(UPDATED_SHIPPING_ADDRESS_ID);
    }

    @Test
    @Transactional
    void patchNonExistingAgentTestUsers() throws Exception {
        int databaseSizeBeforeUpdate = agentTestUsersRepository.findAll().size();
        agentTestUsers.setId(count.incrementAndGet());

        // Create the AgentTestUsers
        AgentTestUsersDTO agentTestUsersDTO = agentTestUsersMapper.toDto(agentTestUsers);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restAgentTestUsersMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, count.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(agentTestUsersDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AgentTestUsers in the database
        List<AgentTestUsers> agentTestUsersList = agentTestUsersRepository.findAll();
        assertThat(agentTestUsersList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchAgentTestUsers() throws Exception {
        int databaseSizeBeforeUpdate = agentTestUsersRepository.findAll().size();
        agentTestUsers.setId(count.incrementAndGet());

        // Create the AgentTestUsers
        AgentTestUsersDTO agentTestUsersDTO = agentTestUsersMapper.toDto(agentTestUsers);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAgentTestUsersMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, count.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(agentTestUsersDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AgentTestUsers in the database
        List<AgentTestUsers> agentTestUsersList = agentTestUsersRepository.findAll();
        assertThat(agentTestUsersList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamAgentTestUsers() throws Exception {
        int databaseSizeBeforeUpdate = agentTestUsersRepository.findAll().size();
        agentTestUsers.setId(count.incrementAndGet());

        // Create the AgentTestUsers
        AgentTestUsersDTO agentTestUsersDTO = agentTestUsersMapper.toDto(agentTestUsers);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAgentTestUsersMockMvc
            .perform(
                patch(ENTITY_API_URL)
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(agentTestUsersDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the AgentTestUsers in the database
        List<AgentTestUsers> agentTestUsersList = agentTestUsersRepository.findAll();
        assertThat(agentTestUsersList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteAgentTestUsers() throws Exception {
        // Initialize the database
        agentTestUsersRepository.saveAndFlush(agentTestUsers);

        int databaseSizeBeforeDelete = agentTestUsersRepository.findAll().size();

        // Delete the agentTestUsers
        restAgentTestUsersMockMvc
            .perform(delete(ENTITY_API_URL_ID, agentTestUsers.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        List<AgentTestUsers> agentTestUsersList = agentTestUsersRepository.findAll();
        assertThat(agentTestUsersList).hasSize(databaseSizeBeforeDelete - 1);
    }
}
