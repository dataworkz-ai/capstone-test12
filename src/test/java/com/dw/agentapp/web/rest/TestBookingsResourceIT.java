package com.dw.agentapp.web.rest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.dw.agentapp.IntegrationTest;
import com.dw.agentapp.domain.TestBookings;
import com.dw.agentapp.repository.TestBookingsRepository;
import com.dw.agentapp.service.dto.TestBookingsDTO;
import com.dw.agentapp.service.mapper.TestBookingsMapper;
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
 * Integration tests for the {@link TestBookingsResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
class TestBookingsResourceIT {

    private static final String DEFAULT_BOOKING_DTL = "AAAAAAAAAA";
    private static final String UPDATED_BOOKING_DTL = "BBBBBBBBBB";

    private static final String DEFAULT_BOOKINGTYPE = "AAAAAAAAAA";
    private static final String UPDATED_BOOKINGTYPE = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_AT = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_AT = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/v1/test-bookings";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{bookingId}";

    private static Random random = new Random();
    private static AtomicLong count = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private TestBookingsRepository testBookingsRepository;

    @Autowired
    private TestBookingsMapper testBookingsMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restTestBookingsMockMvc;

    private TestBookings testBookings;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static TestBookings createEntity(EntityManager em) {
        TestBookings testBookings = new TestBookings()
            .bookingDtl(DEFAULT_BOOKING_DTL)
            .bookingtype(DEFAULT_BOOKINGTYPE)
            .createdAt(DEFAULT_CREATED_AT)
            .createdBy(DEFAULT_CREATED_BY);
        testBookings.setBookingId(count.incrementAndGet());
        return testBookings;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static TestBookings createUpdatedEntity(EntityManager em) {
        TestBookings testBookings = new TestBookings()
            .bookingDtl(UPDATED_BOOKING_DTL)
            .bookingtype(UPDATED_BOOKINGTYPE)
            .createdAt(UPDATED_CREATED_AT)
            .createdBy(UPDATED_CREATED_BY);
        testBookings.setBookingId(count.incrementAndGet());
        return testBookings;
    }

    @BeforeEach
    public void initTest() {
        testBookings = createEntity(em);
    }

    @Test
    @Transactional
    void createTestBookings() throws Exception {
        int databaseSizeBeforeCreate = testBookingsRepository.findAll().size();
        // Create the TestBookings
        TestBookingsDTO testBookingsDTO = testBookingsMapper.toDto(testBookings);
        restTestBookingsMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(testBookingsDTO))
            )
            .andExpect(status().isCreated());

        // Validate the TestBookings in the database
        List<TestBookings> testBookingsList = testBookingsRepository.findAll();
        assertThat(testBookingsList).hasSize(databaseSizeBeforeCreate + 1);
        TestBookings testTestBookings = testBookingsList.get(testBookingsList.size() - 1);
        assertThat(testTestBookings.getBookingDtl()).isEqualTo(DEFAULT_BOOKING_DTL);
        assertThat(testTestBookings.getBookingtype()).isEqualTo(DEFAULT_BOOKINGTYPE);
        assertThat(testTestBookings.getCreatedAt()).isEqualTo(DEFAULT_CREATED_AT);
        assertThat(testTestBookings.getCreatedBy()).isEqualTo(DEFAULT_CREATED_BY);
    }

    @Test
    @Transactional
    void createTestBookingsWithExistingId() throws Exception {
        // Create the TestBookings with an existing ID
        testBookingsRepository.saveAndFlush(testBookings);
        TestBookingsDTO testBookingsDTO = testBookingsMapper.toDto(testBookings);

        int databaseSizeBeforeCreate = testBookingsRepository.findAll().size();

        // An entity with an existing ID cannot be created, so this API call must fail
        restTestBookingsMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(testBookingsDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TestBookings in the database
        List<TestBookings> testBookingsList = testBookingsRepository.findAll();
        assertThat(testBookingsList).hasSize(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllTestBookings() throws Exception {
        // Initialize the database
        testBookingsRepository.saveAndFlush(testBookings);

        // Get all the testBookingsList
        restTestBookingsMockMvc
            .perform(get(ENTITY_API_URL))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].bookingId").value(hasItem(testBookings.getBookingId().intValue())))
            .andExpect(jsonPath("$.[*].bookingDtl").value(hasItem(DEFAULT_BOOKING_DTL)))
            .andExpect(jsonPath("$.[*].bookingtype").value(hasItem(DEFAULT_BOOKINGTYPE)))
            .andExpect(jsonPath("$.[*].createdAt").value(hasItem(DEFAULT_CREATED_AT.toString())))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)));
    }

    @Test
    @Transactional
    void getTestBookings() throws Exception {
        // Initialize the database
        testBookingsRepository.saveAndFlush(testBookings);

        // Get the testBookings
        restTestBookingsMockMvc
            .perform(get(ENTITY_API_URL_ID, testBookings.getBookingId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.bookingId").value(testBookings.getBookingId().intValue()))
            .andExpect(jsonPath("$.bookingDtl").value(DEFAULT_BOOKING_DTL))
            .andExpect(jsonPath("$.bookingtype").value(DEFAULT_BOOKINGTYPE))
            .andExpect(jsonPath("$.createdAt").value(DEFAULT_CREATED_AT.toString()))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY));
    }

    @Test
    @Transactional
    void getNonExistingTestBookings() throws Exception {
        // Get the testBookings
        restTestBookingsMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putNewTestBookings() throws Exception {
        // Initialize the database
        testBookingsRepository.saveAndFlush(testBookings);

        int databaseSizeBeforeUpdate = testBookingsRepository.findAll().size();

        // Update the testBookings
        TestBookings updatedTestBookings = testBookingsRepository.findById(testBookings.getBookingId()).orElseThrow();
        // Disconnect from session so that the updates on updatedTestBookings are not directly saved in db
        em.detach(updatedTestBookings);
        updatedTestBookings
            .bookingDtl(UPDATED_BOOKING_DTL)
            .bookingtype(UPDATED_BOOKINGTYPE)
            .createdAt(UPDATED_CREATED_AT)
            .createdBy(UPDATED_CREATED_BY);
        TestBookingsDTO testBookingsDTO = testBookingsMapper.toDto(updatedTestBookings);

        restTestBookingsMockMvc
            .perform(
                put(ENTITY_API_URL_ID, testBookings.getBookingId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(testBookingsDTO))
            )
            .andExpect(status().isOk());

        // Validate the TestBookings in the database
        List<TestBookings> testBookingsList = testBookingsRepository.findAll();
        assertThat(testBookingsList).hasSize(databaseSizeBeforeUpdate);
        TestBookings testTestBookings = testBookingsList.get(testBookingsList.size() - 1);
        assertThat(testTestBookings.getBookingDtl()).isEqualTo(UPDATED_BOOKING_DTL);
        assertThat(testTestBookings.getBookingtype()).isEqualTo(UPDATED_BOOKINGTYPE);
        assertThat(testTestBookings.getCreatedAt()).isEqualTo(UPDATED_CREATED_AT);
        assertThat(testTestBookings.getCreatedBy()).isEqualTo(UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void putNonExistingTestBookings() throws Exception {
        int databaseSizeBeforeUpdate = testBookingsRepository.findAll().size();
        testBookings.setBookingId(count.incrementAndGet());

        // Create the TestBookings
        TestBookingsDTO testBookingsDTO = testBookingsMapper.toDto(testBookings);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restTestBookingsMockMvc
            .perform(
                put(ENTITY_API_URL_ID, testBookings.getBookingId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(testBookingsDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TestBookings in the database
        List<TestBookings> testBookingsList = testBookingsRepository.findAll();
        assertThat(testBookingsList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchTestBookings() throws Exception {
        int databaseSizeBeforeUpdate = testBookingsRepository.findAll().size();
        testBookings.setBookingId(count.incrementAndGet());

        // Create the TestBookings
        TestBookingsDTO testBookingsDTO = testBookingsMapper.toDto(testBookings);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTestBookingsMockMvc
            .perform(
                put(ENTITY_API_URL_ID, count.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(testBookingsDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TestBookings in the database
        List<TestBookings> testBookingsList = testBookingsRepository.findAll();
        assertThat(testBookingsList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamTestBookings() throws Exception {
        int databaseSizeBeforeUpdate = testBookingsRepository.findAll().size();
        testBookings.setBookingId(count.incrementAndGet());

        // Create the TestBookings
        TestBookingsDTO testBookingsDTO = testBookingsMapper.toDto(testBookings);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTestBookingsMockMvc
            .perform(
                put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(testBookingsDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the TestBookings in the database
        List<TestBookings> testBookingsList = testBookingsRepository.findAll();
        assertThat(testBookingsList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateTestBookingsWithPatch() throws Exception {
        // Initialize the database
        testBookingsRepository.saveAndFlush(testBookings);

        int databaseSizeBeforeUpdate = testBookingsRepository.findAll().size();

        // Update the testBookings using partial update
        TestBookings partialUpdatedTestBookings = new TestBookings();
        partialUpdatedTestBookings.setBookingId(testBookings.getBookingId());

        partialUpdatedTestBookings.bookingtype(UPDATED_BOOKINGTYPE).createdAt(UPDATED_CREATED_AT).createdBy(UPDATED_CREATED_BY);

        restTestBookingsMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedTestBookings.getBookingId())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedTestBookings))
            )
            .andExpect(status().isOk());

        // Validate the TestBookings in the database
        List<TestBookings> testBookingsList = testBookingsRepository.findAll();
        assertThat(testBookingsList).hasSize(databaseSizeBeforeUpdate);
        TestBookings testTestBookings = testBookingsList.get(testBookingsList.size() - 1);
        assertThat(testTestBookings.getBookingDtl()).isEqualTo(DEFAULT_BOOKING_DTL);
        assertThat(testTestBookings.getBookingtype()).isEqualTo(UPDATED_BOOKINGTYPE);
        assertThat(testTestBookings.getCreatedAt()).isEqualTo(UPDATED_CREATED_AT);
        assertThat(testTestBookings.getCreatedBy()).isEqualTo(UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void fullUpdateTestBookingsWithPatch() throws Exception {
        // Initialize the database
        testBookingsRepository.saveAndFlush(testBookings);

        int databaseSizeBeforeUpdate = testBookingsRepository.findAll().size();

        // Update the testBookings using partial update
        TestBookings partialUpdatedTestBookings = new TestBookings();
        partialUpdatedTestBookings.setBookingId(testBookings.getBookingId());

        partialUpdatedTestBookings
            .bookingDtl(UPDATED_BOOKING_DTL)
            .bookingtype(UPDATED_BOOKINGTYPE)
            .createdAt(UPDATED_CREATED_AT)
            .createdBy(UPDATED_CREATED_BY);

        restTestBookingsMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedTestBookings.getBookingId())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedTestBookings))
            )
            .andExpect(status().isOk());

        // Validate the TestBookings in the database
        List<TestBookings> testBookingsList = testBookingsRepository.findAll();
        assertThat(testBookingsList).hasSize(databaseSizeBeforeUpdate);
        TestBookings testTestBookings = testBookingsList.get(testBookingsList.size() - 1);
        assertThat(testTestBookings.getBookingDtl()).isEqualTo(UPDATED_BOOKING_DTL);
        assertThat(testTestBookings.getBookingtype()).isEqualTo(UPDATED_BOOKINGTYPE);
        assertThat(testTestBookings.getCreatedAt()).isEqualTo(UPDATED_CREATED_AT);
        assertThat(testTestBookings.getCreatedBy()).isEqualTo(UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void patchNonExistingTestBookings() throws Exception {
        int databaseSizeBeforeUpdate = testBookingsRepository.findAll().size();
        testBookings.setBookingId(count.incrementAndGet());

        // Create the TestBookings
        TestBookingsDTO testBookingsDTO = testBookingsMapper.toDto(testBookings);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restTestBookingsMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, count.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(testBookingsDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TestBookings in the database
        List<TestBookings> testBookingsList = testBookingsRepository.findAll();
        assertThat(testBookingsList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchTestBookings() throws Exception {
        int databaseSizeBeforeUpdate = testBookingsRepository.findAll().size();
        testBookings.setBookingId(count.incrementAndGet());

        // Create the TestBookings
        TestBookingsDTO testBookingsDTO = testBookingsMapper.toDto(testBookings);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTestBookingsMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, count.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(testBookingsDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TestBookings in the database
        List<TestBookings> testBookingsList = testBookingsRepository.findAll();
        assertThat(testBookingsList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamTestBookings() throws Exception {
        int databaseSizeBeforeUpdate = testBookingsRepository.findAll().size();
        testBookings.setBookingId(count.incrementAndGet());

        // Create the TestBookings
        TestBookingsDTO testBookingsDTO = testBookingsMapper.toDto(testBookings);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTestBookingsMockMvc
            .perform(
                patch(ENTITY_API_URL)
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(testBookingsDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the TestBookings in the database
        List<TestBookings> testBookingsList = testBookingsRepository.findAll();
        assertThat(testBookingsList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteTestBookings() throws Exception {
        // Initialize the database
        testBookingsRepository.saveAndFlush(testBookings);

        int databaseSizeBeforeDelete = testBookingsRepository.findAll().size();

        // Delete the testBookings
        restTestBookingsMockMvc
            .perform(delete(ENTITY_API_URL_ID, testBookings.getBookingId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        List<TestBookings> testBookingsList = testBookingsRepository.findAll();
        assertThat(testBookingsList).hasSize(databaseSizeBeforeDelete - 1);
    }
}
