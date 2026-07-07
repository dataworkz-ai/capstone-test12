package com.dw.agentapp.web.rest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.dw.agentapp.IntegrationTest;
import com.dw.agentapp.domain.AcctRoleFeatrChgHist;
import com.dw.agentapp.domain.AcctRoleFeatrChgHistId;
import com.dw.agentapp.repository.AcctRoleFeatrChgHistRepository;
import com.dw.agentapp.service.dto.AcctRoleFeatrChgHistDTO;
import com.dw.agentapp.service.mapper.AcctRoleFeatrChgHistMapper;
import jakarta.persistence.EntityManager;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

/**
 * Integration tests for the {@link AcctRoleFeatrChgHistResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
class AcctRoleFeatrChgHistResourceIT {

    private static final Long DEFAULT_ACCT_ID = 1L;
    private static final Long UPDATED_ACCT_ID = 2L;

    private static final Long DEFAULT_ROLE_CON_ID = 1L;
    private static final Long UPDATED_ROLE_CON_ID = 2L;

    private static final String DEFAULT_ACCT_ROLE_CD = "AAAAAAAAAA";
    private static final String UPDATED_ACCT_ROLE_CD = "BBBBBBBBBB";

    private static final Long DEFAULT_CHG_SER_NO = 1L;
    private static final Long UPDATED_CHG_SER_NO = 2L;

    private static final Long DEFAULT_OWN_CON_ID = 1L;
    private static final Long UPDATED_OWN_CON_ID = 2L;

    private static final String DEFAULT_ACCT_ROLE_FEATR_CHGRSN_CD = "AAAAAAAAAA";
    private static final String UPDATED_ACCT_ROLE_FEATR_CHGRSN_CD = "BBBBBBBBBB";

    private static final Instant DEFAULT_ACCT_FEATR_CHG_DOC_DA = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_ACCT_FEATR_CHG_DOC_DA = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String ENTITY_API_URL = "/api/acct-role-featr-chg-hists";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{acctId}/{roleConId}/{acctRoleCd}/{chgSerNo}";

    private static Random random = new Random();
    private static AtomicLong count = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private AcctRoleFeatrChgHistRepository acctRoleFeatrChgHistRepository;

    @Autowired
    private AcctRoleFeatrChgHistMapper acctRoleFeatrChgHistMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restAcctRoleFeatrChgHistMockMvc;

    private AcctRoleFeatrChgHist acctRoleFeatrChgHist;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static AcctRoleFeatrChgHist createEntity(EntityManager em) {
        AcctRoleFeatrChgHist acctRoleFeatrChgHist = new AcctRoleFeatrChgHist()
            .acctId(DEFAULT_ACCT_ID)
            .roleConId(DEFAULT_ROLE_CON_ID)
            .acctRoleCd(DEFAULT_ACCT_ROLE_CD)
            .chgSerNo(DEFAULT_CHG_SER_NO)
            .ownConId(DEFAULT_OWN_CON_ID)
            .acctRoleFeatrChgrsnCd(DEFAULT_ACCT_ROLE_FEATR_CHGRSN_CD)
            .acctFeatrChgDocDa(DEFAULT_ACCT_FEATR_CHG_DOC_DA);
        acctRoleFeatrChgHist.setId(
            new AcctRoleFeatrChgHistId(
                acctRoleFeatrChgHist.getAcctId(),
                acctRoleFeatrChgHist.getRoleConId(),
                acctRoleFeatrChgHist.getAcctRoleCd(),
                acctRoleFeatrChgHist.getChgSerNo()
            )
        );
        return acctRoleFeatrChgHist;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static AcctRoleFeatrChgHist createUpdatedEntity(EntityManager em) {
        AcctRoleFeatrChgHist acctRoleFeatrChgHist = new AcctRoleFeatrChgHist()
            .acctId(UPDATED_ACCT_ID)
            .roleConId(UPDATED_ROLE_CON_ID)
            .acctRoleCd(UPDATED_ACCT_ROLE_CD)
            .chgSerNo(UPDATED_CHG_SER_NO)
            .ownConId(UPDATED_OWN_CON_ID)
            .acctRoleFeatrChgrsnCd(UPDATED_ACCT_ROLE_FEATR_CHGRSN_CD)
            .acctFeatrChgDocDa(UPDATED_ACCT_FEATR_CHG_DOC_DA);
        acctRoleFeatrChgHist.setId(
            new AcctRoleFeatrChgHistId(
                acctRoleFeatrChgHist.getAcctId(),
                acctRoleFeatrChgHist.getRoleConId(),
                acctRoleFeatrChgHist.getAcctRoleCd(),
                acctRoleFeatrChgHist.getChgSerNo()
            )
        );
        return acctRoleFeatrChgHist;
    }

    @BeforeEach
    public void initTest() {
        acctRoleFeatrChgHist = createEntity(em);
    }

    @Test
    @Transactional
    void createAcctRoleFeatrChgHist() throws Exception {
        int databaseSizeBeforeCreate = acctRoleFeatrChgHistRepository.findAll().size();
        // Create the AcctRoleFeatrChgHist
        AcctRoleFeatrChgHistDTO acctRoleFeatrChgHistDTO = acctRoleFeatrChgHistMapper.toDto(acctRoleFeatrChgHist);
        restAcctRoleFeatrChgHistMockMvc
            .perform(
                post(ENTITY_API_URL)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(acctRoleFeatrChgHistDTO))
            )
            .andExpect(status().isCreated());

        // Validate the AcctRoleFeatrChgHist in the database
        List<AcctRoleFeatrChgHist> acctRoleFeatrChgHistList = acctRoleFeatrChgHistRepository.findAll();
        assertThat(acctRoleFeatrChgHistList).hasSize(databaseSizeBeforeCreate + 1);
        AcctRoleFeatrChgHist testAcctRoleFeatrChgHist = acctRoleFeatrChgHistList.get(acctRoleFeatrChgHistList.size() - 1);
        assertThat(testAcctRoleFeatrChgHist.getAcctId()).isEqualTo(DEFAULT_ACCT_ID);
        assertThat(testAcctRoleFeatrChgHist.getRoleConId()).isEqualTo(DEFAULT_ROLE_CON_ID);
        assertThat(testAcctRoleFeatrChgHist.getAcctRoleCd()).isEqualTo(DEFAULT_ACCT_ROLE_CD);
        assertThat(testAcctRoleFeatrChgHist.getChgSerNo()).isEqualTo(DEFAULT_CHG_SER_NO);
        assertThat(testAcctRoleFeatrChgHist.getOwnConId()).isEqualTo(DEFAULT_OWN_CON_ID);
        assertThat(testAcctRoleFeatrChgHist.getAcctRoleFeatrChgrsnCd()).isEqualTo(DEFAULT_ACCT_ROLE_FEATR_CHGRSN_CD);
        assertThat(testAcctRoleFeatrChgHist.getAcctFeatrChgDocDa()).isEqualTo(DEFAULT_ACCT_FEATR_CHG_DOC_DA);
    }

    @Test
    @Transactional
    void createAcctRoleFeatrChgHistWithExistingId() throws Exception {
        // Create the AcctRoleFeatrChgHist with an existing ID
        acctRoleFeatrChgHistRepository.saveAndFlush(acctRoleFeatrChgHist);
        AcctRoleFeatrChgHistDTO acctRoleFeatrChgHistDTO = acctRoleFeatrChgHistMapper.toDto(acctRoleFeatrChgHist);

        int databaseSizeBeforeCreate = acctRoleFeatrChgHistRepository.findAll().size();

        // An entity with an existing ID cannot be created, so this API call must fail
        restAcctRoleFeatrChgHistMockMvc
            .perform(
                post(ENTITY_API_URL)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(acctRoleFeatrChgHistDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AcctRoleFeatrChgHist in the database
        List<AcctRoleFeatrChgHist> acctRoleFeatrChgHistList = acctRoleFeatrChgHistRepository.findAll();
        assertThat(acctRoleFeatrChgHistList).hasSize(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllAcctRoleFeatrChgHists() throws Exception {
        // Initialize the database
        acctRoleFeatrChgHistRepository.saveAndFlush(acctRoleFeatrChgHist);

        // Get all the acctRoleFeatrChgHistList
        restAcctRoleFeatrChgHistMockMvc
            .perform(get(ENTITY_API_URL))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].acctId").value(hasItem(DEFAULT_ACCT_ID.intValue())))
            .andExpect(jsonPath("$.[*].roleConId").value(hasItem(DEFAULT_ROLE_CON_ID.intValue())))
            .andExpect(jsonPath("$.[*].acctRoleCd").value(hasItem(DEFAULT_ACCT_ROLE_CD)))
            .andExpect(jsonPath("$.[*].chgSerNo").value(hasItem(DEFAULT_CHG_SER_NO.intValue())))
            .andExpect(jsonPath("$.[*].ownConId").value(hasItem(DEFAULT_OWN_CON_ID.intValue())))
            .andExpect(jsonPath("$.[*].acctRoleFeatrChgrsnCd").value(hasItem(DEFAULT_ACCT_ROLE_FEATR_CHGRSN_CD)))
            .andExpect(jsonPath("$.[*].acctFeatrChgDocDa").value(hasItem(DEFAULT_ACCT_FEATR_CHG_DOC_DA.toString())));
    }

    @Test
    @Transactional
    void getAcctRoleFeatrChgHist() throws Exception {
        // Initialize the database
        acctRoleFeatrChgHistRepository.saveAndFlush(acctRoleFeatrChgHist);

        // Get the acctRoleFeatrChgHist
        restAcctRoleFeatrChgHistMockMvc
            .perform(
                get(
                    ENTITY_API_URL_ID,
                    acctRoleFeatrChgHist.getId().getAcctId(),
                    acctRoleFeatrChgHist.getId().getRoleConId(),
                    acctRoleFeatrChgHist.getId().getAcctRoleCd(),
                    acctRoleFeatrChgHist.getId().getChgSerNo()
                )
            )
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.acctId").value(DEFAULT_ACCT_ID.intValue()))
            .andExpect(jsonPath("$.roleConId").value(DEFAULT_ROLE_CON_ID.intValue()))
            .andExpect(jsonPath("$.acctRoleCd").value(DEFAULT_ACCT_ROLE_CD))
            .andExpect(jsonPath("$.chgSerNo").value(DEFAULT_CHG_SER_NO.intValue()))
            .andExpect(jsonPath("$.ownConId").value(DEFAULT_OWN_CON_ID.intValue()))
            .andExpect(jsonPath("$.acctRoleFeatrChgrsnCd").value(DEFAULT_ACCT_ROLE_FEATR_CHGRSN_CD))
            .andExpect(jsonPath("$.acctFeatrChgDocDa").value(DEFAULT_ACCT_FEATR_CHG_DOC_DA.toString()));
    }

    @Test
    @Transactional
    void getNonExistingAcctRoleFeatrChgHist() throws Exception {
        // Get the acctRoleFeatrChgHist
        restAcctRoleFeatrChgHistMockMvc
            .perform(
                get(
                    ENTITY_API_URL_ID,
                    acctRoleFeatrChgHist.getId().getAcctId(),
                    acctRoleFeatrChgHist.getId().getRoleConId(),
                    acctRoleFeatrChgHist.getId().getAcctRoleCd(),
                    acctRoleFeatrChgHist.getId().getChgSerNo()
                )
            )
            .andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putNewAcctRoleFeatrChgHist() throws Exception {
        // Initialize the database
        acctRoleFeatrChgHistRepository.saveAndFlush(acctRoleFeatrChgHist);

        int databaseSizeBeforeUpdate = acctRoleFeatrChgHistRepository.findAll().size();

        // Update the acctRoleFeatrChgHist
        AcctRoleFeatrChgHist updatedAcctRoleFeatrChgHist = acctRoleFeatrChgHistRepository
            .findById(acctRoleFeatrChgHist.getId())
            .orElseThrow();
        // Disconnect from session so that the updates on updatedAcctRoleFeatrChgHist are not directly saved in db
        em.detach(updatedAcctRoleFeatrChgHist);
        updatedAcctRoleFeatrChgHist
            .ownConId(UPDATED_OWN_CON_ID)
            .acctRoleFeatrChgrsnCd(UPDATED_ACCT_ROLE_FEATR_CHGRSN_CD)
            .acctFeatrChgDocDa(UPDATED_ACCT_FEATR_CHG_DOC_DA);
        AcctRoleFeatrChgHistDTO acctRoleFeatrChgHistDTO = acctRoleFeatrChgHistMapper.toDto(updatedAcctRoleFeatrChgHist);

        restAcctRoleFeatrChgHistMockMvc
            .perform(
                put(
                    ENTITY_API_URL_ID,
                    acctRoleFeatrChgHist.getId().getAcctId(),
                    acctRoleFeatrChgHist.getId().getRoleConId(),
                    acctRoleFeatrChgHist.getId().getAcctRoleCd(),
                    acctRoleFeatrChgHist.getId().getChgSerNo()
                )
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(acctRoleFeatrChgHistDTO))
            )
            .andExpect(status().isOk());

        // Validate the AcctRoleFeatrChgHist in the database
        List<AcctRoleFeatrChgHist> acctRoleFeatrChgHistList = acctRoleFeatrChgHistRepository.findAll();
        assertThat(acctRoleFeatrChgHistList).hasSize(databaseSizeBeforeUpdate);
        AcctRoleFeatrChgHist testAcctRoleFeatrChgHist = acctRoleFeatrChgHistList.get(acctRoleFeatrChgHistList.size() - 1);
        assertThat(testAcctRoleFeatrChgHist.getOwnConId()).isEqualTo(UPDATED_OWN_CON_ID);
        assertThat(testAcctRoleFeatrChgHist.getAcctRoleFeatrChgrsnCd()).isEqualTo(UPDATED_ACCT_ROLE_FEATR_CHGRSN_CD);
        assertThat(testAcctRoleFeatrChgHist.getAcctFeatrChgDocDa()).isEqualTo(UPDATED_ACCT_FEATR_CHG_DOC_DA);
    }

    @Test
    @Transactional
    void putNonExistingAcctRoleFeatrChgHist() throws Exception {
        int databaseSizeBeforeUpdate = acctRoleFeatrChgHistRepository.findAll().size();
        acctRoleFeatrChgHist.setId(
            new AcctRoleFeatrChgHistId(
                count.incrementAndGet(),
                count.incrementAndGet(),
                UUID.randomUUID().toString(),
                count.incrementAndGet()
            )
        );

        // Create the AcctRoleFeatrChgHist
        AcctRoleFeatrChgHistDTO acctRoleFeatrChgHistDTO = acctRoleFeatrChgHistMapper.toDto(acctRoleFeatrChgHist);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restAcctRoleFeatrChgHistMockMvc
            .perform(
                put(
                    ENTITY_API_URL_ID,
                    acctRoleFeatrChgHist.getId().getAcctId(),
                    acctRoleFeatrChgHist.getId().getRoleConId(),
                    acctRoleFeatrChgHist.getId().getAcctRoleCd(),
                    acctRoleFeatrChgHist.getId().getChgSerNo()
                )
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(acctRoleFeatrChgHistDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AcctRoleFeatrChgHist in the database
        List<AcctRoleFeatrChgHist> acctRoleFeatrChgHistList = acctRoleFeatrChgHistRepository.findAll();
        assertThat(acctRoleFeatrChgHistList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchAcctRoleFeatrChgHist() throws Exception {
        int databaseSizeBeforeUpdate = acctRoleFeatrChgHistRepository.findAll().size();
        acctRoleFeatrChgHist.setId(
            new AcctRoleFeatrChgHistId(
                count.incrementAndGet(),
                count.incrementAndGet(),
                UUID.randomUUID().toString(),
                count.incrementAndGet()
            )
        );

        // Create the AcctRoleFeatrChgHist
        AcctRoleFeatrChgHistDTO acctRoleFeatrChgHistDTO = acctRoleFeatrChgHistMapper.toDto(acctRoleFeatrChgHist);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAcctRoleFeatrChgHistMockMvc
            .perform(
                put(
                    ENTITY_API_URL_ID,
                    count.incrementAndGet(),
                    count.incrementAndGet(),
                    UUID.randomUUID().toString(),
                    count.incrementAndGet()
                )
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(acctRoleFeatrChgHistDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AcctRoleFeatrChgHist in the database
        List<AcctRoleFeatrChgHist> acctRoleFeatrChgHistList = acctRoleFeatrChgHistRepository.findAll();
        assertThat(acctRoleFeatrChgHistList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamAcctRoleFeatrChgHist() throws Exception {
        int databaseSizeBeforeUpdate = acctRoleFeatrChgHistRepository.findAll().size();
        acctRoleFeatrChgHist.setId(
            new AcctRoleFeatrChgHistId(
                count.incrementAndGet(),
                count.incrementAndGet(),
                UUID.randomUUID().toString(),
                count.incrementAndGet()
            )
        );

        // Create the AcctRoleFeatrChgHist
        AcctRoleFeatrChgHistDTO acctRoleFeatrChgHistDTO = acctRoleFeatrChgHistMapper.toDto(acctRoleFeatrChgHist);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAcctRoleFeatrChgHistMockMvc
            .perform(
                put(ENTITY_API_URL)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(acctRoleFeatrChgHistDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the AcctRoleFeatrChgHist in the database
        List<AcctRoleFeatrChgHist> acctRoleFeatrChgHistList = acctRoleFeatrChgHistRepository.findAll();
        assertThat(acctRoleFeatrChgHistList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateAcctRoleFeatrChgHistWithPatch() throws Exception {
        // Initialize the database
        acctRoleFeatrChgHistRepository.saveAndFlush(acctRoleFeatrChgHist);

        int databaseSizeBeforeUpdate = acctRoleFeatrChgHistRepository.findAll().size();

        // Update the acctRoleFeatrChgHist using partial update
        AcctRoleFeatrChgHist partialUpdatedAcctRoleFeatrChgHist = new AcctRoleFeatrChgHist();
        partialUpdatedAcctRoleFeatrChgHist.setId(acctRoleFeatrChgHist.getId());
        partialUpdatedAcctRoleFeatrChgHist.setAcctId(acctRoleFeatrChgHist.getAcctId());
        partialUpdatedAcctRoleFeatrChgHist.setRoleConId(acctRoleFeatrChgHist.getRoleConId());
        partialUpdatedAcctRoleFeatrChgHist.setAcctRoleCd(acctRoleFeatrChgHist.getAcctRoleCd());
        partialUpdatedAcctRoleFeatrChgHist.setChgSerNo(acctRoleFeatrChgHist.getChgSerNo());

        restAcctRoleFeatrChgHistMockMvc
            .perform(
                patch(
                    ENTITY_API_URL_ID,
                    partialUpdatedAcctRoleFeatrChgHist.getId().getAcctId(),
                    partialUpdatedAcctRoleFeatrChgHist.getId().getRoleConId(),
                    partialUpdatedAcctRoleFeatrChgHist.getId().getAcctRoleCd(),
                    partialUpdatedAcctRoleFeatrChgHist.getId().getChgSerNo()
                )
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedAcctRoleFeatrChgHist))
            )
            .andExpect(status().isOk());

        // Validate the AcctRoleFeatrChgHist in the database
        List<AcctRoleFeatrChgHist> acctRoleFeatrChgHistList = acctRoleFeatrChgHistRepository.findAll();
        assertThat(acctRoleFeatrChgHistList).hasSize(databaseSizeBeforeUpdate);
        AcctRoleFeatrChgHist testAcctRoleFeatrChgHist = acctRoleFeatrChgHistList.get(acctRoleFeatrChgHistList.size() - 1);
        assertThat(testAcctRoleFeatrChgHist.getOwnConId()).isEqualTo(DEFAULT_OWN_CON_ID);
        assertThat(testAcctRoleFeatrChgHist.getAcctRoleFeatrChgrsnCd()).isEqualTo(DEFAULT_ACCT_ROLE_FEATR_CHGRSN_CD);
        assertThat(testAcctRoleFeatrChgHist.getAcctFeatrChgDocDa()).isEqualTo(DEFAULT_ACCT_FEATR_CHG_DOC_DA);
    }

    @Test
    @Transactional
    void fullUpdateAcctRoleFeatrChgHistWithPatch() throws Exception {
        // Initialize the database
        acctRoleFeatrChgHistRepository.saveAndFlush(acctRoleFeatrChgHist);

        int databaseSizeBeforeUpdate = acctRoleFeatrChgHistRepository.findAll().size();

        // Update the acctRoleFeatrChgHist using partial update
        AcctRoleFeatrChgHist partialUpdatedAcctRoleFeatrChgHist = new AcctRoleFeatrChgHist();
        partialUpdatedAcctRoleFeatrChgHist.setId(acctRoleFeatrChgHist.getId());
        partialUpdatedAcctRoleFeatrChgHist.setAcctId(acctRoleFeatrChgHist.getAcctId());
        partialUpdatedAcctRoleFeatrChgHist.setRoleConId(acctRoleFeatrChgHist.getRoleConId());
        partialUpdatedAcctRoleFeatrChgHist.setAcctRoleCd(acctRoleFeatrChgHist.getAcctRoleCd());
        partialUpdatedAcctRoleFeatrChgHist.setChgSerNo(acctRoleFeatrChgHist.getChgSerNo());

        partialUpdatedAcctRoleFeatrChgHist
            .ownConId(UPDATED_OWN_CON_ID)
            .acctRoleFeatrChgrsnCd(UPDATED_ACCT_ROLE_FEATR_CHGRSN_CD)
            .acctFeatrChgDocDa(UPDATED_ACCT_FEATR_CHG_DOC_DA);

        restAcctRoleFeatrChgHistMockMvc
            .perform(
                patch(
                    ENTITY_API_URL_ID,
                    partialUpdatedAcctRoleFeatrChgHist.getId().getAcctId(),
                    partialUpdatedAcctRoleFeatrChgHist.getId().getRoleConId(),
                    partialUpdatedAcctRoleFeatrChgHist.getId().getAcctRoleCd(),
                    partialUpdatedAcctRoleFeatrChgHist.getId().getChgSerNo()
                )
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedAcctRoleFeatrChgHist))
            )
            .andExpect(status().isOk());

        // Validate the AcctRoleFeatrChgHist in the database
        List<AcctRoleFeatrChgHist> acctRoleFeatrChgHistList = acctRoleFeatrChgHistRepository.findAll();
        assertThat(acctRoleFeatrChgHistList).hasSize(databaseSizeBeforeUpdate);
        AcctRoleFeatrChgHist testAcctRoleFeatrChgHist = acctRoleFeatrChgHistList.get(acctRoleFeatrChgHistList.size() - 1);
        assertThat(testAcctRoleFeatrChgHist.getOwnConId()).isEqualTo(UPDATED_OWN_CON_ID);
        assertThat(testAcctRoleFeatrChgHist.getAcctRoleFeatrChgrsnCd()).isEqualTo(UPDATED_ACCT_ROLE_FEATR_CHGRSN_CD);
        assertThat(testAcctRoleFeatrChgHist.getAcctFeatrChgDocDa()).isEqualTo(UPDATED_ACCT_FEATR_CHG_DOC_DA);
    }

    @Test
    @Transactional
    void patchNonExistingAcctRoleFeatrChgHist() throws Exception {
        int databaseSizeBeforeUpdate = acctRoleFeatrChgHistRepository.findAll().size();
        acctRoleFeatrChgHist.setId(
            new AcctRoleFeatrChgHistId(
                count.incrementAndGet(),
                count.incrementAndGet(),
                UUID.randomUUID().toString(),
                count.incrementAndGet()
            )
        );

        // Create the AcctRoleFeatrChgHist
        AcctRoleFeatrChgHistDTO acctRoleFeatrChgHistDTO = acctRoleFeatrChgHistMapper.toDto(acctRoleFeatrChgHist);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restAcctRoleFeatrChgHistMockMvc
            .perform(
                patch(
                    ENTITY_API_URL_ID,
                    count.incrementAndGet(),
                    count.incrementAndGet(),
                    UUID.randomUUID().toString(),
                    count.incrementAndGet()
                )
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(acctRoleFeatrChgHistDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AcctRoleFeatrChgHist in the database
        List<AcctRoleFeatrChgHist> acctRoleFeatrChgHistList = acctRoleFeatrChgHistRepository.findAll();
        assertThat(acctRoleFeatrChgHistList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchAcctRoleFeatrChgHist() throws Exception {
        int databaseSizeBeforeUpdate = acctRoleFeatrChgHistRepository.findAll().size();
        acctRoleFeatrChgHist.setId(
            new AcctRoleFeatrChgHistId(
                count.incrementAndGet(),
                count.incrementAndGet(),
                UUID.randomUUID().toString(),
                count.incrementAndGet()
            )
        );

        // Create the AcctRoleFeatrChgHist
        AcctRoleFeatrChgHistDTO acctRoleFeatrChgHistDTO = acctRoleFeatrChgHistMapper.toDto(acctRoleFeatrChgHist);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAcctRoleFeatrChgHistMockMvc
            .perform(
                patch(
                    ENTITY_API_URL_ID,
                    count.incrementAndGet(),
                    count.incrementAndGet(),
                    UUID.randomUUID().toString(),
                    count.incrementAndGet()
                )
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(acctRoleFeatrChgHistDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AcctRoleFeatrChgHist in the database
        List<AcctRoleFeatrChgHist> acctRoleFeatrChgHistList = acctRoleFeatrChgHistRepository.findAll();
        assertThat(acctRoleFeatrChgHistList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamAcctRoleFeatrChgHist() throws Exception {
        int databaseSizeBeforeUpdate = acctRoleFeatrChgHistRepository.findAll().size();
        acctRoleFeatrChgHist.setId(
            new AcctRoleFeatrChgHistId(
                count.incrementAndGet(),
                count.incrementAndGet(),
                UUID.randomUUID().toString(),
                count.incrementAndGet()
            )
        );

        // Create the AcctRoleFeatrChgHist
        AcctRoleFeatrChgHistDTO acctRoleFeatrChgHistDTO = acctRoleFeatrChgHistMapper.toDto(acctRoleFeatrChgHist);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAcctRoleFeatrChgHistMockMvc
            .perform(
                patch(ENTITY_API_URL)
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(acctRoleFeatrChgHistDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the AcctRoleFeatrChgHist in the database
        List<AcctRoleFeatrChgHist> acctRoleFeatrChgHistList = acctRoleFeatrChgHistRepository.findAll();
        assertThat(acctRoleFeatrChgHistList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteAcctRoleFeatrChgHist() throws Exception {
        // Initialize the database
        acctRoleFeatrChgHistRepository.saveAndFlush(acctRoleFeatrChgHist);

        int databaseSizeBeforeDelete = acctRoleFeatrChgHistRepository.findAll().size();

        // Delete the acctRoleFeatrChgHist
        restAcctRoleFeatrChgHistMockMvc
            .perform(
                delete(
                    ENTITY_API_URL_ID,
                    acctRoleFeatrChgHist.getId().getAcctId(),
                    acctRoleFeatrChgHist.getId().getRoleConId(),
                    acctRoleFeatrChgHist.getId().getAcctRoleCd(),
                    acctRoleFeatrChgHist.getId().getChgSerNo()
                ).accept(MediaType.APPLICATION_JSON)
            )
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        List<AcctRoleFeatrChgHist> acctRoleFeatrChgHistList = acctRoleFeatrChgHistRepository.findAll();
        assertThat(acctRoleFeatrChgHistList).hasSize(databaseSizeBeforeDelete - 1);
    }
}
