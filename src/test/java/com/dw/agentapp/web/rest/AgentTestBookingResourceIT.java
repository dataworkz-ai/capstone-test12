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

    private static final String DEFAULT_BOOKING_DTL = "AAAAAAAAAA";
    private static final String UPDATED_BOOKING_DTL = "BBBBBBBBBB";

    private static final String DEFAULT_BOOKINGTYPE = "AAAAAAAAAA";
    private static final String UPDATED_BOOKINGTYPE = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_AT = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_AT = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/v1/agent-test-bookings";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{bookingId}";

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
            .bookingDtl(DEFAULT_BOOKING_DTL)
            .bookingtype(DEFAULT_BOOKINGTYPE)
            .createdAt(DEFAULT_CREATED_AT)
            .createdBy(DEFAULT_CREATED_BY);
        agentTestBooking.setBookingId(count.incrementAndGet());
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
            .bookingDtl(UPDATED_BOOKING_DTL)
            .bookingtype(UPDATED_BOOKINGTYPE)
            .createdAt(UPDATED_CREATED_AT)
            .createdBy(UPDATED_CREATED_BY);
        agentTestBooking.setBookingId(count.incrementAndGet());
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
        assertThat(testAgentTestBooking.getBookingDtl()).isEqualTo(DEFAULT_BOOKING_DTL);
        assertThat(testAgentTestBooking.getBookingtype()).isEqualTo(DEFAULT_BOOKINGTYPE);
        assertThat(testAgentTestBooking.getCreatedAt()).isEqualTo(DEFAULT_CREATED_AT);
        assertThat(testAgentTestBooking.getCreatedBy()).isEqualTo(DEFAULT_CREATED_BY);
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
            .andExpect(jsonPath("$.[*].bookingId").value(hasItem(agentTestBooking.getBookingId().intValue())))
            .andExpect(jsonPath("$.[*].bookingDtl").value(hasItem(DEFAULT_BOOKING_DTL)))
            .andExpect(jsonPath("$.[*].bookingtype").value(hasItem(DEFAULT_BOOKINGTYPE)))
            .andExpect(jsonPath("$.[*].createdAt").value(hasItem(DEFAULT_CREATED_AT.toString())))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)));
    }

    @Test
    @Transactional
    void getAgentTestBooking() throws Exception {
        // Initialize the database
        agentTestBookingRepository.saveAndFlush(agentTestBooking);

        // Get the agentTestBooking
        restAgentTestBookingMockMvc
            .perform(get(ENTITY_API_URL_ID, agentTestBooking.getBookingId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.bookingId").value(agentTestBooking.getBookingId().intValue()))
            .andExpect(jsonPath("$.bookingDtl").value(DEFAULT_BOOKING_DTL))
            .andExpect(jsonPath("$.bookingtype").value(DEFAULT_BOOKINGTYPE))
            .andExpect(jsonPath("$.createdAt").value(DEFAULT_CREATED_AT.toString()))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY));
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
        AgentTestBooking updatedAgentTestBooking = agentTestBookingRepository.findById(agentTestBooking.getBookingId()).orElseThrow();
        // Disconnect from session so that the updates on updatedAgentTestBooking are not directly saved in db
        em.detach(updatedAgentTestBooking);
        updatedAgentTestBooking
            .bookingDtl(UPDATED_BOOKING_DTL)
            .bookingtype(UPDATED_BOOKINGTYPE)
            .createdAt(UPDATED_CREATED_AT)
            .createdBy(UPDATED_CREATED_BY);
        AgentTestBookingDTO agentTestBookingDTO = agentTestBookingMapper.toDto(updatedAgentTestBooking);

        restAgentTestBookingMockMvc
            .perform(
                put(ENTITY_API_URL_ID, agentTestBooking.getBookingId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(agentTestBookingDTO))
            )
            .andExpect(status().isOk());

        // Validate the AgentTestBooking in the database
        List<AgentTestBooking> agentTestBookingList = agentTestBookingRepository.findAll();
        assertThat(agentTestBookingList).hasSize(databaseSizeBeforeUpdate);
        AgentTestBooking testAgentTestBooking = agentTestBookingList.get(agentTestBookingList.size() - 1);
        assertThat(testAgentTestBooking.getBookingDtl()).isEqualTo(UPDATED_BOOKING_DTL);
        assertThat(testAgentTestBooking.getBookingtype()).isEqualTo(UPDATED_BOOKINGTYPE);
        assertThat(testAgentTestBooking.getCreatedAt()).isEqualTo(UPDATED_CREATED_AT);
        assertThat(testAgentTestBooking.getCreatedBy()).isEqualTo(UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void putNonExistingAgentTestBooking() throws Exception {
        int databaseSizeBeforeUpdate = agentTestBookingRepository.findAll().size();
        agentTestBooking.setBookingId(count.incrementAndGet());

        // Create the AgentTestBooking
        AgentTestBookingDTO agentTestBookingDTO = agentTestBookingMapper.toDto(agentTestBooking);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restAgentTestBookingMockMvc
            .perform(
                put(ENTITY_API_URL_ID, agentTestBooking.getBookingId())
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
        agentTestBooking.setBookingId(count.incrementAndGet());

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
        agentTestBooking.setBookingId(count.incrementAndGet());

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
        partialUpdatedAgentTestBooking.setBookingId(agentTestBooking.getBookingId());

        partialUpdatedAgentTestBooking.createdBy(UPDATED_CREATED_BY);

        restAgentTestBookingMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedAgentTestBooking.getBookingId())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedAgentTestBooking))
            )
            .andExpect(status().isOk());

        // Validate the AgentTestBooking in the database
        List<AgentTestBooking> agentTestBookingList = agentTestBookingRepository.findAll();
        assertThat(agentTestBookingList).hasSize(databaseSizeBeforeUpdate);
        AgentTestBooking testAgentTestBooking = agentTestBookingList.get(agentTestBookingList.size() - 1);
        assertThat(testAgentTestBooking.getBookingDtl()).isEqualTo(DEFAULT_BOOKING_DTL);
        assertThat(testAgentTestBooking.getBookingtype()).isEqualTo(DEFAULT_BOOKINGTYPE);
        assertThat(testAgentTestBooking.getCreatedAt()).isEqualTo(DEFAULT_CREATED_AT);
        assertThat(testAgentTestBooking.getCreatedBy()).isEqualTo(UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void fullUpdateAgentTestBookingWithPatch() throws Exception {
        // Initialize the database
        agentTestBookingRepository.saveAndFlush(agentTestBooking);

        int databaseSizeBeforeUpdate = agentTestBookingRepository.findAll().size();

        // Update the agentTestBooking using partial update
        AgentTestBooking partialUpdatedAgentTestBooking = new AgentTestBooking();
        partialUpdatedAgentTestBooking.setBookingId(agentTestBooking.getBookingId());

        partialUpdatedAgentTestBooking
            .bookingDtl(UPDATED_BOOKING_DTL)
            .bookingtype(UPDATED_BOOKINGTYPE)
            .createdAt(UPDATED_CREATED_AT)
            .createdBy(UPDATED_CREATED_BY);

        restAgentTestBookingMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedAgentTestBooking.getBookingId())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedAgentTestBooking))
            )
            .andExpect(status().isOk());

        // Validate the AgentTestBooking in the database
        List<AgentTestBooking> agentTestBookingList = agentTestBookingRepository.findAll();
        assertThat(agentTestBookingList).hasSize(databaseSizeBeforeUpdate);
        AgentTestBooking testAgentTestBooking = agentTestBookingList.get(agentTestBookingList.size() - 1);
        assertThat(testAgentTestBooking.getBookingDtl()).isEqualTo(UPDATED_BOOKING_DTL);
        assertThat(testAgentTestBooking.getBookingtype()).isEqualTo(UPDATED_BOOKINGTYPE);
        assertThat(testAgentTestBooking.getCreatedAt()).isEqualTo(UPDATED_CREATED_AT);
        assertThat(testAgentTestBooking.getCreatedBy()).isEqualTo(UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void patchNonExistingAgentTestBooking() throws Exception {
        int databaseSizeBeforeUpdate = agentTestBookingRepository.findAll().size();
        agentTestBooking.setBookingId(count.incrementAndGet());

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
        agentTestBooking.setBookingId(count.incrementAndGet());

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
        agentTestBooking.setBookingId(count.incrementAndGet());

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
            .perform(delete(ENTITY_API_URL_ID, agentTestBooking.getBookingId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        List<AgentTestBooking> agentTestBookingList = agentTestBookingRepository.findAll();
        assertThat(agentTestBookingList).hasSize(databaseSizeBeforeDelete - 1);
    }
}
