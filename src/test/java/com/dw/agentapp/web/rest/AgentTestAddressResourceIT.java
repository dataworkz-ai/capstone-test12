package com.dw.agentapp.web.rest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.dw.agentapp.IntegrationTest;
import com.dw.agentapp.domain.AgentTestAddress;
import com.dw.agentapp.repository.AgentTestAddressRepository;
import com.dw.agentapp.service.dto.AgentTestAddressDTO;
import com.dw.agentapp.service.mapper.AgentTestAddressMapper;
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
 * Integration tests for the {@link AgentTestAddressResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
class AgentTestAddressResourceIT {

    private static final String DEFAULT_CITY = "AAAAAAAAAA";
    private static final String UPDATED_CITY = "BBBBBBBBBB";

    private static final String DEFAULT_COUNTRY = "AAAAAAAAAA";
    private static final String UPDATED_COUNTRY = "BBBBBBBBBB";

    private static final String DEFAULT_LINE_1 = "AAAAAAAAAA";
    private static final String UPDATED_LINE_1 = "BBBBBBBBBB";

    private static final String DEFAULT_LINE_2 = "AAAAAAAAAA";
    private static final String UPDATED_LINE_2 = "BBBBBBBBBB";

    private static final String DEFAULT_STATE = "AAAAAAAAAA";
    private static final String UPDATED_STATE = "BBBBBBBBBB";

    private static final String DEFAULT_ZIP = "AAAAAAAAAA";
    private static final String UPDATED_ZIP = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/v1/agent-test-addresses";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong count = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private AgentTestAddressRepository agentTestAddressRepository;

    @Autowired
    private AgentTestAddressMapper agentTestAddressMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restAgentTestAddressMockMvc;

    private AgentTestAddress agentTestAddress;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static AgentTestAddress createEntity(EntityManager em) {
        AgentTestAddress agentTestAddress = new AgentTestAddress()
            .city(DEFAULT_CITY)
            .country(DEFAULT_COUNTRY)
            .line1(DEFAULT_LINE_1)
            .line2(DEFAULT_LINE_2)
            .state(DEFAULT_STATE)
            .zip(DEFAULT_ZIP);
        agentTestAddress.setId(count.incrementAndGet());
        return agentTestAddress;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static AgentTestAddress createUpdatedEntity(EntityManager em) {
        AgentTestAddress agentTestAddress = new AgentTestAddress()
            .city(UPDATED_CITY)
            .country(UPDATED_COUNTRY)
            .line1(UPDATED_LINE_1)
            .line2(UPDATED_LINE_2)
            .state(UPDATED_STATE)
            .zip(UPDATED_ZIP);
        agentTestAddress.setId(count.incrementAndGet());
        return agentTestAddress;
    }

    @BeforeEach
    public void initTest() {
        agentTestAddress = createEntity(em);
    }

    @Test
    @Transactional
    void createAgentTestAddress() throws Exception {
        int databaseSizeBeforeCreate = agentTestAddressRepository.findAll().size();
        // Create the AgentTestAddress
        AgentTestAddressDTO agentTestAddressDTO = agentTestAddressMapper.toDto(agentTestAddress);
        restAgentTestAddressMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(agentTestAddressDTO))
            )
            .andExpect(status().isCreated());

        // Validate the AgentTestAddress in the database
        List<AgentTestAddress> agentTestAddressList = agentTestAddressRepository.findAll();
        assertThat(agentTestAddressList).hasSize(databaseSizeBeforeCreate + 1);
        AgentTestAddress testAgentTestAddress = agentTestAddressList.get(agentTestAddressList.size() - 1);
        assertThat(testAgentTestAddress.getCity()).isEqualTo(DEFAULT_CITY);
        assertThat(testAgentTestAddress.getCountry()).isEqualTo(DEFAULT_COUNTRY);
        assertThat(testAgentTestAddress.getLine1()).isEqualTo(DEFAULT_LINE_1);
        assertThat(testAgentTestAddress.getLine2()).isEqualTo(DEFAULT_LINE_2);
        assertThat(testAgentTestAddress.getState()).isEqualTo(DEFAULT_STATE);
        assertThat(testAgentTestAddress.getZip()).isEqualTo(DEFAULT_ZIP);
    }

    @Test
    @Transactional
    void createAgentTestAddressWithExistingId() throws Exception {
        // Create the AgentTestAddress with an existing ID
        agentTestAddressRepository.saveAndFlush(agentTestAddress);
        AgentTestAddressDTO agentTestAddressDTO = agentTestAddressMapper.toDto(agentTestAddress);

        int databaseSizeBeforeCreate = agentTestAddressRepository.findAll().size();

        // An entity with an existing ID cannot be created, so this API call must fail
        restAgentTestAddressMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(agentTestAddressDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AgentTestAddress in the database
        List<AgentTestAddress> agentTestAddressList = agentTestAddressRepository.findAll();
        assertThat(agentTestAddressList).hasSize(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllAgentTestAddresses() throws Exception {
        // Initialize the database
        agentTestAddressRepository.saveAndFlush(agentTestAddress);

        // Get all the agentTestAddressList
        restAgentTestAddressMockMvc
            .perform(get(ENTITY_API_URL))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(agentTestAddress.getId().intValue())))
            .andExpect(jsonPath("$.[*].city").value(hasItem(DEFAULT_CITY)))
            .andExpect(jsonPath("$.[*].country").value(hasItem(DEFAULT_COUNTRY)))
            .andExpect(jsonPath("$.[*].line1").value(hasItem(DEFAULT_LINE_1)))
            .andExpect(jsonPath("$.[*].line2").value(hasItem(DEFAULT_LINE_2)))
            .andExpect(jsonPath("$.[*].state").value(hasItem(DEFAULT_STATE)))
            .andExpect(jsonPath("$.[*].zip").value(hasItem(DEFAULT_ZIP)));
    }

    @Test
    @Transactional
    void getAgentTestAddress() throws Exception {
        // Initialize the database
        agentTestAddressRepository.saveAndFlush(agentTestAddress);

        // Get the agentTestAddress
        restAgentTestAddressMockMvc
            .perform(get(ENTITY_API_URL_ID, agentTestAddress.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(agentTestAddress.getId().intValue()))
            .andExpect(jsonPath("$.city").value(DEFAULT_CITY))
            .andExpect(jsonPath("$.country").value(DEFAULT_COUNTRY))
            .andExpect(jsonPath("$.line1").value(DEFAULT_LINE_1))
            .andExpect(jsonPath("$.line2").value(DEFAULT_LINE_2))
            .andExpect(jsonPath("$.state").value(DEFAULT_STATE))
            .andExpect(jsonPath("$.zip").value(DEFAULT_ZIP));
    }

    @Test
    @Transactional
    void getNonExistingAgentTestAddress() throws Exception {
        // Get the agentTestAddress
        restAgentTestAddressMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putNewAgentTestAddress() throws Exception {
        // Initialize the database
        agentTestAddressRepository.saveAndFlush(agentTestAddress);

        int databaseSizeBeforeUpdate = agentTestAddressRepository.findAll().size();

        // Update the agentTestAddress
        AgentTestAddress updatedAgentTestAddress = agentTestAddressRepository.findById(agentTestAddress.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedAgentTestAddress are not directly saved in db
        em.detach(updatedAgentTestAddress);
        updatedAgentTestAddress
            .city(UPDATED_CITY)
            .country(UPDATED_COUNTRY)
            .line1(UPDATED_LINE_1)
            .line2(UPDATED_LINE_2)
            .state(UPDATED_STATE)
            .zip(UPDATED_ZIP);
        AgentTestAddressDTO agentTestAddressDTO = agentTestAddressMapper.toDto(updatedAgentTestAddress);

        restAgentTestAddressMockMvc
            .perform(
                put(ENTITY_API_URL_ID, agentTestAddress.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(agentTestAddressDTO))
            )
            .andExpect(status().isOk());

        // Validate the AgentTestAddress in the database
        List<AgentTestAddress> agentTestAddressList = agentTestAddressRepository.findAll();
        assertThat(agentTestAddressList).hasSize(databaseSizeBeforeUpdate);
        AgentTestAddress testAgentTestAddress = agentTestAddressList.get(agentTestAddressList.size() - 1);
        assertThat(testAgentTestAddress.getCity()).isEqualTo(UPDATED_CITY);
        assertThat(testAgentTestAddress.getCountry()).isEqualTo(UPDATED_COUNTRY);
        assertThat(testAgentTestAddress.getLine1()).isEqualTo(UPDATED_LINE_1);
        assertThat(testAgentTestAddress.getLine2()).isEqualTo(UPDATED_LINE_2);
        assertThat(testAgentTestAddress.getState()).isEqualTo(UPDATED_STATE);
        assertThat(testAgentTestAddress.getZip()).isEqualTo(UPDATED_ZIP);
    }

    @Test
    @Transactional
    void putNonExistingAgentTestAddress() throws Exception {
        int databaseSizeBeforeUpdate = agentTestAddressRepository.findAll().size();
        agentTestAddress.setId(count.incrementAndGet());

        // Create the AgentTestAddress
        AgentTestAddressDTO agentTestAddressDTO = agentTestAddressMapper.toDto(agentTestAddress);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restAgentTestAddressMockMvc
            .perform(
                put(ENTITY_API_URL_ID, agentTestAddress.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(agentTestAddressDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AgentTestAddress in the database
        List<AgentTestAddress> agentTestAddressList = agentTestAddressRepository.findAll();
        assertThat(agentTestAddressList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchAgentTestAddress() throws Exception {
        int databaseSizeBeforeUpdate = agentTestAddressRepository.findAll().size();
        agentTestAddress.setId(count.incrementAndGet());

        // Create the AgentTestAddress
        AgentTestAddressDTO agentTestAddressDTO = agentTestAddressMapper.toDto(agentTestAddress);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAgentTestAddressMockMvc
            .perform(
                put(ENTITY_API_URL_ID, count.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(agentTestAddressDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AgentTestAddress in the database
        List<AgentTestAddress> agentTestAddressList = agentTestAddressRepository.findAll();
        assertThat(agentTestAddressList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamAgentTestAddress() throws Exception {
        int databaseSizeBeforeUpdate = agentTestAddressRepository.findAll().size();
        agentTestAddress.setId(count.incrementAndGet());

        // Create the AgentTestAddress
        AgentTestAddressDTO agentTestAddressDTO = agentTestAddressMapper.toDto(agentTestAddress);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAgentTestAddressMockMvc
            .perform(
                put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(agentTestAddressDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the AgentTestAddress in the database
        List<AgentTestAddress> agentTestAddressList = agentTestAddressRepository.findAll();
        assertThat(agentTestAddressList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateAgentTestAddressWithPatch() throws Exception {
        // Initialize the database
        agentTestAddressRepository.saveAndFlush(agentTestAddress);

        int databaseSizeBeforeUpdate = agentTestAddressRepository.findAll().size();

        // Update the agentTestAddress using partial update
        AgentTestAddress partialUpdatedAgentTestAddress = new AgentTestAddress();
        partialUpdatedAgentTestAddress.setId(agentTestAddress.getId());

        partialUpdatedAgentTestAddress.city(UPDATED_CITY).country(UPDATED_COUNTRY).line1(UPDATED_LINE_1);

        restAgentTestAddressMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedAgentTestAddress.getId())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedAgentTestAddress))
            )
            .andExpect(status().isOk());

        // Validate the AgentTestAddress in the database
        List<AgentTestAddress> agentTestAddressList = agentTestAddressRepository.findAll();
        assertThat(agentTestAddressList).hasSize(databaseSizeBeforeUpdate);
        AgentTestAddress testAgentTestAddress = agentTestAddressList.get(agentTestAddressList.size() - 1);
        assertThat(testAgentTestAddress.getCity()).isEqualTo(UPDATED_CITY);
        assertThat(testAgentTestAddress.getCountry()).isEqualTo(UPDATED_COUNTRY);
        assertThat(testAgentTestAddress.getLine1()).isEqualTo(UPDATED_LINE_1);
        assertThat(testAgentTestAddress.getLine2()).isEqualTo(DEFAULT_LINE_2);
        assertThat(testAgentTestAddress.getState()).isEqualTo(DEFAULT_STATE);
        assertThat(testAgentTestAddress.getZip()).isEqualTo(DEFAULT_ZIP);
    }

    @Test
    @Transactional
    void fullUpdateAgentTestAddressWithPatch() throws Exception {
        // Initialize the database
        agentTestAddressRepository.saveAndFlush(agentTestAddress);

        int databaseSizeBeforeUpdate = agentTestAddressRepository.findAll().size();

        // Update the agentTestAddress using partial update
        AgentTestAddress partialUpdatedAgentTestAddress = new AgentTestAddress();
        partialUpdatedAgentTestAddress.setId(agentTestAddress.getId());

        partialUpdatedAgentTestAddress
            .city(UPDATED_CITY)
            .country(UPDATED_COUNTRY)
            .line1(UPDATED_LINE_1)
            .line2(UPDATED_LINE_2)
            .state(UPDATED_STATE)
            .zip(UPDATED_ZIP);

        restAgentTestAddressMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedAgentTestAddress.getId())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedAgentTestAddress))
            )
            .andExpect(status().isOk());

        // Validate the AgentTestAddress in the database
        List<AgentTestAddress> agentTestAddressList = agentTestAddressRepository.findAll();
        assertThat(agentTestAddressList).hasSize(databaseSizeBeforeUpdate);
        AgentTestAddress testAgentTestAddress = agentTestAddressList.get(agentTestAddressList.size() - 1);
        assertThat(testAgentTestAddress.getCity()).isEqualTo(UPDATED_CITY);
        assertThat(testAgentTestAddress.getCountry()).isEqualTo(UPDATED_COUNTRY);
        assertThat(testAgentTestAddress.getLine1()).isEqualTo(UPDATED_LINE_1);
        assertThat(testAgentTestAddress.getLine2()).isEqualTo(UPDATED_LINE_2);
        assertThat(testAgentTestAddress.getState()).isEqualTo(UPDATED_STATE);
        assertThat(testAgentTestAddress.getZip()).isEqualTo(UPDATED_ZIP);
    }

    @Test
    @Transactional
    void patchNonExistingAgentTestAddress() throws Exception {
        int databaseSizeBeforeUpdate = agentTestAddressRepository.findAll().size();
        agentTestAddress.setId(count.incrementAndGet());

        // Create the AgentTestAddress
        AgentTestAddressDTO agentTestAddressDTO = agentTestAddressMapper.toDto(agentTestAddress);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restAgentTestAddressMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, count.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(agentTestAddressDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AgentTestAddress in the database
        List<AgentTestAddress> agentTestAddressList = agentTestAddressRepository.findAll();
        assertThat(agentTestAddressList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchAgentTestAddress() throws Exception {
        int databaseSizeBeforeUpdate = agentTestAddressRepository.findAll().size();
        agentTestAddress.setId(count.incrementAndGet());

        // Create the AgentTestAddress
        AgentTestAddressDTO agentTestAddressDTO = agentTestAddressMapper.toDto(agentTestAddress);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAgentTestAddressMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, count.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(agentTestAddressDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AgentTestAddress in the database
        List<AgentTestAddress> agentTestAddressList = agentTestAddressRepository.findAll();
        assertThat(agentTestAddressList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamAgentTestAddress() throws Exception {
        int databaseSizeBeforeUpdate = agentTestAddressRepository.findAll().size();
        agentTestAddress.setId(count.incrementAndGet());

        // Create the AgentTestAddress
        AgentTestAddressDTO agentTestAddressDTO = agentTestAddressMapper.toDto(agentTestAddress);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAgentTestAddressMockMvc
            .perform(
                patch(ENTITY_API_URL)
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(agentTestAddressDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the AgentTestAddress in the database
        List<AgentTestAddress> agentTestAddressList = agentTestAddressRepository.findAll();
        assertThat(agentTestAddressList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteAgentTestAddress() throws Exception {
        // Initialize the database
        agentTestAddressRepository.saveAndFlush(agentTestAddress);

        int databaseSizeBeforeDelete = agentTestAddressRepository.findAll().size();

        // Delete the agentTestAddress
        restAgentTestAddressMockMvc
            .perform(delete(ENTITY_API_URL_ID, agentTestAddress.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        List<AgentTestAddress> agentTestAddressList = agentTestAddressRepository.findAll();
        assertThat(agentTestAddressList).hasSize(databaseSizeBeforeDelete - 1);
    }
}
