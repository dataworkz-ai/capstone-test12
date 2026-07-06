package com.dw.agentapp.web.rest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.dw.agentapp.IntegrationTest;
import com.dw.agentapp.domain.AgentTestBooking;
import com.dw.agentapp.repository.AgentTestBookingRepository;
import com.dw.agentapp.service.dto.AgentTestBookingDTO;
import com.dw.agentapp.service.mapper.AgentTestBookingMapper;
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
 * Integration tests for the {@link AgentTestBookingResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
class AgentTestBookingResourceIT {

    private static final Long DEFAULT_BOOKING_ID = 1L;
    private static final Long UPDATED_BOOKING_ID = 2L;

    private static final String DEFAULT_BOOKINGDTL = "AAAAAAAAAA";
    private static final String UPDATED_BOOKINGDTL = "BBBBBBBBBB";

    private static final String DEFAULT_BOOKINGTYPE = "AAAAAAAAAA";
    private static final String UPDATED_BOOKINGTYPE = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATEDAT = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATEDAT = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String DEFAULT_CREATEDBY = "AAAAAAAAAA";
    private static final String UPDATED_CREATEDBY = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/agent-test-bookings";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong count = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private AgentTestBookingRepository agentTestBookingRepository;

    @Autowired
    private AgentTestBookingMapper agentTestBookingMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restAgentTestBookingMockMvc;

    private AgentTestBooking agentTestBooking;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static AgentTestBooking createEntity(EntityManager em) {
        AgentTestBooking agentTestBooking = new AgentTestBooking()
            .bookingId(DEFAULT_BOOKING_ID)
            .bookingdtl(DEFAULT_BOOKINGDTL)
            .bookingtype(DEFAULT_BOOKINGTYPE)
            .createdat(DEFAULT_CREATEDAT)
            .createdby(DEFAULT_CREATEDBY);
        agentTestBooking.setId(count.incrementAndGet());
        return agentTestBooking;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static AgentTestBooking createUpdatedEntity(EntityManager em) {
        AgentTestBooking agentTestBooking = new AgentTestBooking()
            .bookingId(UPDATED_BOOKING_ID)
            .bookingdtl(UPDATED_BOOKINGDTL)
            .bookingtype(UPDATED_BOOKINGTYPE)
            .createdat(UPDATED_CREATEDAT)
            .createdby(UPDATED_CREATEDBY);
        agentTestBooking.setId(count.incrementAndGet());
        return agentTestBooking;
    }

    @BeforeEach
    public void initTest() {
        agentTestBooking = createEntity(em);
    }

    @Test
    @Transactional
    void createAgentTestBooking() throws Exception {
        int databaseSizeBeforeCreate = agentTestBookingRepository.findAll().size();
        // Create the AgentTestBooking
        AgentTestBookingDTO agentTestBookingDTO = agentTestBookingMapper.toDto(agentTestBooking);
        restAgentTestBookingMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(agentTestBookingDTO))
            )
            .andExpect(status().isCreated());

        // Validate the AgentTestBooking in the database
        List<AgentTestBooking> agentTestBookingList = agentTestBookingRepository.findAll();
        assertThat(agentTestBookingList).hasSize(databaseSizeBeforeCreate + 1);
        AgentTestBooking testAgentTestBooking = agentTestBookingList.get(agentTestBookingList.size() - 1);
        assertThat(testAgentTestBooking.getBookingId()).isEqualTo(DEFAULT_BOOKING_ID);
        assertThat(testAgentTestBooking.getBookingdtl()).isEqualTo(DEFAULT_BOOKINGDTL);
        assertThat(testAgentTestBooking.getBookingtype()).isEqualTo(DEFAULT_BOOKINGTYPE);
        assertThat(testAgentTestBooking.getCreatedat()).isEqualTo(DEFAULT_CREATEDAT);
        assertThat(testAgentTestBooking.getCreatedby()).isEqualTo(DEFAULT_CREATEDBY);
    }

    @Test
    @Transactional
    void createAgentTestBookingWithExistingId() throws Exception {
        // Create the AgentTestBooking with an existing ID
        agentTestBookingRepository.saveAndFlush(agentTestBooking);
        AgentTestBookingDTO agentTestBookingDTO = agentTestBookingMapper.toDto(agentTestBooking);

        int databaseSizeBeforeCreate = agentTestBookingRepository.findAll().size();

        // An entity with an existing ID cannot be created, so this API call must fail
        restAgentTestBookingMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(agentTestBookingDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AgentTestBooking in the database
        List<AgentTestBooking> agentTestBookingList = agentTestBookingRepository.findAll();
        assertThat(agentTestBookingList).hasSize(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllAgentTestBookings() throws Exception {
        // Initialize the database
        agentTestBookingRepository.saveAndFlush(agentTestBooking);

        // Get all the agentTestBookingList
        restAgentTestBookingMockMvc
            .perform(get(ENTITY_API_URL))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(agentTestBooking.getId().intValue())))
            .andExpect(jsonPath("$.[*].bookingId").value(hasItem(DEFAULT_BOOKING_ID.intValue())))
            .andExpect(jsonPath("$.[*].bookingdtl").value(hasItem(DEFAULT_BOOKINGDTL)))
            .andExpect(jsonPath("$.[*].bookingtype").value(hasItem(DEFAULT_BOOKINGTYPE)))
            .andExpect(jsonPath("$.[*].createdat").value(hasItem(DEFAULT_CREATEDAT.toString())))
            .andExpect(jsonPath("$.[*].createdby").value(hasItem(DEFAULT_CREATEDBY)));
    }

    @Test
    @Transactional
    void getAgentTestBooking() throws Exception {
        // Initialize the database
        agentTestBookingRepository.saveAndFlush(agentTestBooking);

        // Get the agentTestBooking
        restAgentTestBookingMockMvc
            .perform(get(ENTITY_API_URL_ID, agentTestBooking.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(agentTestBooking.getId().intValue()))
            .andExpect(jsonPath("$.bookingId").value(DEFAULT_BOOKING_ID.intValue()))
            .andExpect(jsonPath("$.bookingdtl").value(DEFAULT_BOOKINGDTL))
            .andExpect(jsonPath("$.bookingtype").value(DEFAULT_BOOKINGTYPE))
            .andExpect(jsonPath("$.createdat").value(DEFAULT_CREATEDAT.toString()))
            .andExpect(jsonPath("$.createdby").value(DEFAULT_CREATEDBY));
    }

    @Test
    @Transactional
    void getNonExistingAgentTestBooking() throws Exception {
        // Get the agentTestBooking
        restAgentTestBookingMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putNewAgentTestBooking() throws Exception {
        // Initialize the database
        agentTestBookingRepository.saveAndFlush(agentTestBooking);

        int databaseSizeBeforeUpdate = agentTestBookingRepository.findAll().size();

        // Update the agentTestBooking
        AgentTestBooking updatedAgentTestBooking = agentTestBookingRepository.findById(agentTestBooking.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedAgentTestBooking are not directly saved in db
        em.detach(updatedAgentTestBooking);
        updatedAgentTestBooking
            .bookingId(UPDATED_BOOKING_ID)
            .bookingdtl(UPDATED_BOOKINGDTL)
            .bookingtype(UPDATED_BOOKINGTYPE)
            .createdat(UPDATED_CREATEDAT)
            .createdby(UPDATED_CREATEDBY);
        AgentTestBookingDTO agentTestBookingDTO = agentTestBookingMapper.toDto(updatedAgentTestBooking);

        restAgentTestBookingMockMvc
            .perform(
                put(ENTITY_API_URL_ID, agentTestBooking.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(agentTestBookingDTO))
            )
            .andExpect(status().isOk());

        // Validate the AgentTestBooking in the database
        List<AgentTestBooking> agentTestBookingList = agentTestBookingRepository.findAll();
        assertThat(agentTestBookingList).hasSize(databaseSizeBeforeUpdate);
        AgentTestBooking testAgentTestBooking = agentTestBookingList.get(agentTestBookingList.size() - 1);
        assertThat(testAgentTestBooking.getBookingId()).isEqualTo(UPDATED_BOOKING_ID);
        assertThat(testAgentTestBooking.getBookingdtl()).isEqualTo(UPDATED_BOOKINGDTL);
        assertThat(testAgentTestBooking.getBookingtype()).isEqualTo(UPDATED_BOOKINGTYPE);
        assertThat(testAgentTestBooking.getCreatedat()).isEqualTo(UPDATED_CREATEDAT);
        assertThat(testAgentTestBooking.getCreatedby()).isEqualTo(UPDATED_CREATEDBY);
    }

    @Test
    @Transactional
    void putNonExistingAgentTestBooking() throws Exception {
        int databaseSizeBeforeUpdate = agentTestBookingRepository.findAll().size();
        agentTestBooking.setId(count.incrementAndGet());

        // Create the AgentTestBooking
        AgentTestBookingDTO agentTestBookingDTO = agentTestBookingMapper.toDto(agentTestBooking);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restAgentTestBookingMockMvc
            .perform(
                put(ENTITY_API_URL_ID, agentTestBooking.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(agentTestBookingDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AgentTestBooking in the database
        List<AgentTestBooking> agentTestBookingList = agentTestBookingRepository.findAll();
        assertThat(agentTestBookingList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchAgentTestBooking() throws Exception {
        int databaseSizeBeforeUpdate = agentTestBookingRepository.findAll().size();
        agentTestBooking.setId(count.incrementAndGet());

        // Create the AgentTestBooking
        AgentTestBookingDTO agentTestBookingDTO = agentTestBookingMapper.toDto(agentTestBooking);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAgentTestBookingMockMvc
            .perform(
                put(ENTITY_API_URL_ID, count.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(agentTestBookingDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AgentTestBooking in the database
        List<AgentTestBooking> agentTestBookingList = agentTestBookingRepository.findAll();
        assertThat(agentTestBookingList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamAgentTestBooking() throws Exception {
        int databaseSizeBeforeUpdate = agentTestBookingRepository.findAll().size();
        agentTestBooking.setId(count.incrementAndGet());

        // Create the AgentTestBooking
        AgentTestBookingDTO agentTestBookingDTO = agentTestBookingMapper.toDto(agentTestBooking);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAgentTestBookingMockMvc
            .perform(
                put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(agentTestBookingDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the AgentTestBooking in the database
        List<AgentTestBooking> agentTestBookingList = agentTestBookingRepository.findAll();
        assertThat(agentTestBookingList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateAgentTestBookingWithPatch() throws Exception {
        // Initialize the database
        agentTestBookingRepository.saveAndFlush(agentTestBooking);

        int databaseSizeBeforeUpdate = agentTestBookingRepository.findAll().size();

        // Update the agentTestBooking using partial update
        AgentTestBooking partialUpdatedAgentTestBooking = new AgentTestBooking();
        partialUpdatedAgentTestBooking.setId(agentTestBooking.getId());

        partialUpdatedAgentTestBooking.createdat(UPDATED_CREATEDAT).createdby(UPDATED_CREATEDBY);

        restAgentTestBookingMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedAgentTestBooking.getId())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedAgentTestBooking))
            )
            .andExpect(status().isOk());

        // Validate the AgentTestBooking in the database
        List<AgentTestBooking> agentTestBookingList = agentTestBookingRepository.findAll();
        assertThat(agentTestBookingList).hasSize(databaseSizeBeforeUpdate);
        AgentTestBooking testAgentTestBooking = agentTestBookingList.get(agentTestBookingList.size() - 1);
        assertThat(testAgentTestBooking.getBookingId()).isEqualTo(DEFAULT_BOOKING_ID);
        assertThat(testAgentTestBooking.getBookingdtl()).isEqualTo(DEFAULT_BOOKINGDTL);
        assertThat(testAgentTestBooking.getBookingtype()).isEqualTo(DEFAULT_BOOKINGTYPE);
        assertThat(testAgentTestBooking.getCreatedat()).isEqualTo(UPDATED_CREATEDAT);
        assertThat(testAgentTestBooking.getCreatedby()).isEqualTo(UPDATED_CREATEDBY);
    }

    @Test
    @Transactional
    void fullUpdateAgentTestBookingWithPatch() throws Exception {
        // Initialize the database
        agentTestBookingRepository.saveAndFlush(agentTestBooking);

        int databaseSizeBeforeUpdate = agentTestBookingRepository.findAll().size();

        // Update the agentTestBooking using partial update
        AgentTestBooking partialUpdatedAgentTestBooking = new AgentTestBooking();
        partialUpdatedAgentTestBooking.setId(agentTestBooking.getId());

        partialUpdatedAgentTestBooking
            .bookingId(UPDATED_BOOKING_ID)
            .bookingdtl(UPDATED_BOOKINGDTL)
            .bookingtype(UPDATED_BOOKINGTYPE)
            .createdat(UPDATED_CREATEDAT)
            .createdby(UPDATED_CREATEDBY);

        restAgentTestBookingMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedAgentTestBooking.getId())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedAgentTestBooking))
            )
            .andExpect(status().isOk());

        // Validate the AgentTestBooking in the database
        List<AgentTestBooking> agentTestBookingList = agentTestBookingRepository.findAll();
        assertThat(agentTestBookingList).hasSize(databaseSizeBeforeUpdate);
        AgentTestBooking testAgentTestBooking = agentTestBookingList.get(agentTestBookingList.size() - 1);
        assertThat(testAgentTestBooking.getBookingId()).isEqualTo(UPDATED_BOOKING_ID);
        assertThat(testAgentTestBooking.getBookingdtl()).isEqualTo(UPDATED_BOOKINGDTL);
        assertThat(testAgentTestBooking.getBookingtype()).isEqualTo(UPDATED_BOOKINGTYPE);
        assertThat(testAgentTestBooking.getCreatedat()).isEqualTo(UPDATED_CREATEDAT);
        assertThat(testAgentTestBooking.getCreatedby()).isEqualTo(UPDATED_CREATEDBY);
    }

    @Test
    @Transactional
    void patchNonExistingAgentTestBooking() throws Exception {
        int databaseSizeBeforeUpdate = agentTestBookingRepository.findAll().size();
        agentTestBooking.setId(count.incrementAndGet());

        // Create the AgentTestBooking
        AgentTestBookingDTO agentTestBookingDTO = agentTestBookingMapper.toDto(agentTestBooking);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restAgentTestBookingMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, count.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(agentTestBookingDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AgentTestBooking in the database
        List<AgentTestBooking> agentTestBookingList = agentTestBookingRepository.findAll();
        assertThat(agentTestBookingList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchAgentTestBooking() throws Exception {
        int databaseSizeBeforeUpdate = agentTestBookingRepository.findAll().size();
        agentTestBooking.setId(count.incrementAndGet());

        // Create the AgentTestBooking
        AgentTestBookingDTO agentTestBookingDTO = agentTestBookingMapper.toDto(agentTestBooking);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAgentTestBookingMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, count.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(agentTestBookingDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AgentTestBooking in the database
        List<AgentTestBooking> agentTestBookingList = agentTestBookingRepository.findAll();
        assertThat(agentTestBookingList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamAgentTestBooking() throws Exception {
        int databaseSizeBeforeUpdate = agentTestBookingRepository.findAll().size();
        agentTestBooking.setId(count.incrementAndGet());

        // Create the AgentTestBooking
        AgentTestBookingDTO agentTestBookingDTO = agentTestBookingMapper.toDto(agentTestBooking);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAgentTestBookingMockMvc
            .perform(
                patch(ENTITY_API_URL)
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(agentTestBookingDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the AgentTestBooking in the database
        List<AgentTestBooking> agentTestBookingList = agentTestBookingRepository.findAll();
        assertThat(agentTestBookingList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteAgentTestBooking() throws Exception {
        // Initialize the database
        agentTestBookingRepository.saveAndFlush(agentTestBooking);

        int databaseSizeBeforeDelete = agentTestBookingRepository.findAll().size();

        // Delete the agentTestBooking
        restAgentTestBookingMockMvc
            .perform(delete(ENTITY_API_URL_ID, agentTestBooking.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        List<AgentTestBooking> agentTestBookingList = agentTestBookingRepository.findAll();
        assertThat(agentTestBookingList).hasSize(databaseSizeBeforeDelete - 1);
    }
}
