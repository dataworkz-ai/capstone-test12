package com.dw.agentapp.web.rest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.dw.agentapp.IntegrationTest;
import com.dw.agentapp.domain.AcctFedBkupWthld13624;
import com.dw.agentapp.domain.AcctFedBkupWthld13624Id;
import com.dw.agentapp.repository.AcctFedBkupWthld13624Repository;
import com.dw.agentapp.service.dto.AcctFedBkupWthld13624DTO;
import com.dw.agentapp.service.mapper.AcctFedBkupWthld13624Mapper;
import jakarta.persistence.EntityManager;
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
 * Integration tests for the {@link AcctFedBkupWthld13624Resource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
class AcctFedBkupWthld13624ResourceIT {

    private static final Long DEFAULT_ACCT_ID = 1L;
    private static final Long UPDATED_ACCT_ID = 2L;

    private static final String DEFAULT_FED_BKUP_WTHLD_CD = "AAAAAAAAAA";
    private static final String UPDATED_FED_BKUP_WTHLD_CD = "BBBBBBBBBB";

    private static final Long DEFAULT_ACCT_PART_KEY = 1L;
    private static final Long UPDATED_ACCT_PART_KEY = 2L;

    private static final String DEFAULT_CRE_PGM_NA = "AAAAAAAAAA";
    private static final String UPDATED_CRE_PGM_NA = "BBBBBBBBBB";

    private static final String DEFAULT_CRE_UID_CD = "AAAAAAAAAA";
    private static final String UPDATED_CRE_UID_CD = "BBBBBBBBBB";

    private static final String DEFAULT_ISO_CTRY_CD = "AAAAAAAAAA";
    private static final String UPDATED_ISO_CTRY_CD = "BBBBBBBBBB";

    private static final String DEFAULT_LGCL_DEL_DA = "AAAAAAAAAA";
    private static final String UPDATED_LGCL_DEL_DA = "BBBBBBBBBB";

    private static final String DEFAULT_REVSN_PGM_NA = "AAAAAAAAAA";
    private static final String UPDATED_REVSN_PGM_NA = "BBBBBBBBBB";

    private static final String DEFAULT_REVSN_UID_CD = "AAAAAAAAAA";
    private static final String UPDATED_REVSN_UID_CD = "BBBBBBBBBB";

    private static final String DEFAULT_REVSN_UT = "AAAAAAAAAA";
    private static final String UPDATED_REVSN_UT = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/acct-fed-bkup-wthld-13624-s";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{acctId}/{fedBkupWthldCd}";

    private static Random random = new Random();
    private static AtomicLong count = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private AcctFedBkupWthld13624Repository acctFedBkupWthld13624Repository;

    @Autowired
    private AcctFedBkupWthld13624Mapper acctFedBkupWthld13624Mapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restAcctFedBkupWthld13624MockMvc;

    private AcctFedBkupWthld13624 acctFedBkupWthld13624;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static AcctFedBkupWthld13624 createEntity(EntityManager em) {
        AcctFedBkupWthld13624 acctFedBkupWthld13624 = new AcctFedBkupWthld13624()
            .acctId(DEFAULT_ACCT_ID)
            .fedBkupWthldCd(DEFAULT_FED_BKUP_WTHLD_CD)
            .acctPartKey(DEFAULT_ACCT_PART_KEY)
            .crePgmNa(DEFAULT_CRE_PGM_NA)
            .creUidCd(DEFAULT_CRE_UID_CD)
            .isoCtryCd(DEFAULT_ISO_CTRY_CD)
            .lgclDelDa(DEFAULT_LGCL_DEL_DA)
            .revsnPgmNa(DEFAULT_REVSN_PGM_NA)
            .revsnUidCd(DEFAULT_REVSN_UID_CD)
            .revsnUt(DEFAULT_REVSN_UT);
        acctFedBkupWthld13624.setId(
            new AcctFedBkupWthld13624Id(acctFedBkupWthld13624.getAcctId(), acctFedBkupWthld13624.getFedBkupWthldCd())
        );
        return acctFedBkupWthld13624;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static AcctFedBkupWthld13624 createUpdatedEntity(EntityManager em) {
        AcctFedBkupWthld13624 acctFedBkupWthld13624 = new AcctFedBkupWthld13624()
            .acctId(UPDATED_ACCT_ID)
            .fedBkupWthldCd(UPDATED_FED_BKUP_WTHLD_CD)
            .acctPartKey(UPDATED_ACCT_PART_KEY)
            .crePgmNa(UPDATED_CRE_PGM_NA)
            .creUidCd(UPDATED_CRE_UID_CD)
            .isoCtryCd(UPDATED_ISO_CTRY_CD)
            .lgclDelDa(UPDATED_LGCL_DEL_DA)
            .revsnPgmNa(UPDATED_REVSN_PGM_NA)
            .revsnUidCd(UPDATED_REVSN_UID_CD)
            .revsnUt(UPDATED_REVSN_UT);
        acctFedBkupWthld13624.setId(
            new AcctFedBkupWthld13624Id(acctFedBkupWthld13624.getAcctId(), acctFedBkupWthld13624.getFedBkupWthldCd())
        );
        return acctFedBkupWthld13624;
    }

    @BeforeEach
    public void initTest() {
        acctFedBkupWthld13624 = createEntity(em);
    }

    @Test
    @Transactional
    void createAcctFedBkupWthld13624() throws Exception {
        int databaseSizeBeforeCreate = acctFedBkupWthld13624Repository.findAll().size();
        // Create the AcctFedBkupWthld13624
        AcctFedBkupWthld13624DTO acctFedBkupWthld13624DTO = acctFedBkupWthld13624Mapper.toDto(acctFedBkupWthld13624);
        restAcctFedBkupWthld13624MockMvc
            .perform(
                post(ENTITY_API_URL)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(acctFedBkupWthld13624DTO))
            )
            .andExpect(status().isCreated());

        // Validate the AcctFedBkupWthld13624 in the database
        List<AcctFedBkupWthld13624> acctFedBkupWthld13624List = acctFedBkupWthld13624Repository.findAll();
        assertThat(acctFedBkupWthld13624List).hasSize(databaseSizeBeforeCreate + 1);
        AcctFedBkupWthld13624 testAcctFedBkupWthld13624 = acctFedBkupWthld13624List.get(acctFedBkupWthld13624List.size() - 1);
        assertThat(testAcctFedBkupWthld13624.getAcctId()).isEqualTo(DEFAULT_ACCT_ID);
        assertThat(testAcctFedBkupWthld13624.getFedBkupWthldCd()).isEqualTo(DEFAULT_FED_BKUP_WTHLD_CD);
        assertThat(testAcctFedBkupWthld13624.getAcctPartKey()).isEqualTo(DEFAULT_ACCT_PART_KEY);
        assertThat(testAcctFedBkupWthld13624.getCrePgmNa()).isEqualTo(DEFAULT_CRE_PGM_NA);
        assertThat(testAcctFedBkupWthld13624.getCreUidCd()).isEqualTo(DEFAULT_CRE_UID_CD);
        assertThat(testAcctFedBkupWthld13624.getIsoCtryCd()).isEqualTo(DEFAULT_ISO_CTRY_CD);
        assertThat(testAcctFedBkupWthld13624.getLgclDelDa()).isEqualTo(DEFAULT_LGCL_DEL_DA);
        assertThat(testAcctFedBkupWthld13624.getRevsnPgmNa()).isEqualTo(DEFAULT_REVSN_PGM_NA);
        assertThat(testAcctFedBkupWthld13624.getRevsnUidCd()).isEqualTo(DEFAULT_REVSN_UID_CD);
        assertThat(testAcctFedBkupWthld13624.getRevsnUt()).isEqualTo(DEFAULT_REVSN_UT);
    }

    @Test
    @Transactional
    void createAcctFedBkupWthld13624WithExistingId() throws Exception {
        // Create the AcctFedBkupWthld13624 with an existing ID
        acctFedBkupWthld13624Repository.saveAndFlush(acctFedBkupWthld13624);
        AcctFedBkupWthld13624DTO acctFedBkupWthld13624DTO = acctFedBkupWthld13624Mapper.toDto(acctFedBkupWthld13624);

        int databaseSizeBeforeCreate = acctFedBkupWthld13624Repository.findAll().size();

        // An entity with an existing ID cannot be created, so this API call must fail
        restAcctFedBkupWthld13624MockMvc
            .perform(
                post(ENTITY_API_URL)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(acctFedBkupWthld13624DTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AcctFedBkupWthld13624 in the database
        List<AcctFedBkupWthld13624> acctFedBkupWthld13624List = acctFedBkupWthld13624Repository.findAll();
        assertThat(acctFedBkupWthld13624List).hasSize(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllAcctFedBkupWthld13624s() throws Exception {
        // Initialize the database
        acctFedBkupWthld13624Repository.saveAndFlush(acctFedBkupWthld13624);

        // Get all the acctFedBkupWthld13624List
        restAcctFedBkupWthld13624MockMvc
            .perform(get(ENTITY_API_URL))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].acctId").value(hasItem(DEFAULT_ACCT_ID.intValue())))
            .andExpect(jsonPath("$.[*].fedBkupWthldCd").value(hasItem(DEFAULT_FED_BKUP_WTHLD_CD)))
            .andExpect(jsonPath("$.[*].acctPartKey").value(hasItem(DEFAULT_ACCT_PART_KEY.intValue())))
            .andExpect(jsonPath("$.[*].crePgmNa").value(hasItem(DEFAULT_CRE_PGM_NA)))
            .andExpect(jsonPath("$.[*].creUidCd").value(hasItem(DEFAULT_CRE_UID_CD)))
            .andExpect(jsonPath("$.[*].isoCtryCd").value(hasItem(DEFAULT_ISO_CTRY_CD)))
            .andExpect(jsonPath("$.[*].lgclDelDa").value(hasItem(DEFAULT_LGCL_DEL_DA)))
            .andExpect(jsonPath("$.[*].revsnPgmNa").value(hasItem(DEFAULT_REVSN_PGM_NA)))
            .andExpect(jsonPath("$.[*].revsnUidCd").value(hasItem(DEFAULT_REVSN_UID_CD)))
            .andExpect(jsonPath("$.[*].revsnUt").value(hasItem(DEFAULT_REVSN_UT)));
    }

    @Test
    @Transactional
    void getAcctFedBkupWthld13624() throws Exception {
        // Initialize the database
        acctFedBkupWthld13624Repository.saveAndFlush(acctFedBkupWthld13624);

        // Get the acctFedBkupWthld13624
        restAcctFedBkupWthld13624MockMvc
            .perform(get(ENTITY_API_URL_ID, acctFedBkupWthld13624.getId().getAcctId(), acctFedBkupWthld13624.getId().getFedBkupWthldCd()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.acctId").value(DEFAULT_ACCT_ID.intValue()))
            .andExpect(jsonPath("$.fedBkupWthldCd").value(DEFAULT_FED_BKUP_WTHLD_CD))
            .andExpect(jsonPath("$.acctPartKey").value(DEFAULT_ACCT_PART_KEY.intValue()))
            .andExpect(jsonPath("$.crePgmNa").value(DEFAULT_CRE_PGM_NA))
            .andExpect(jsonPath("$.creUidCd").value(DEFAULT_CRE_UID_CD))
            .andExpect(jsonPath("$.isoCtryCd").value(DEFAULT_ISO_CTRY_CD))
            .andExpect(jsonPath("$.lgclDelDa").value(DEFAULT_LGCL_DEL_DA))
            .andExpect(jsonPath("$.revsnPgmNa").value(DEFAULT_REVSN_PGM_NA))
            .andExpect(jsonPath("$.revsnUidCd").value(DEFAULT_REVSN_UID_CD))
            .andExpect(jsonPath("$.revsnUt").value(DEFAULT_REVSN_UT));
    }

    @Test
    @Transactional
    void getNonExistingAcctFedBkupWthld13624() throws Exception {
        // Get the acctFedBkupWthld13624
        restAcctFedBkupWthld13624MockMvc
            .perform(get(ENTITY_API_URL_ID, acctFedBkupWthld13624.getId().getAcctId(), acctFedBkupWthld13624.getId().getFedBkupWthldCd()))
            .andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putNewAcctFedBkupWthld13624() throws Exception {
        // Initialize the database
        acctFedBkupWthld13624Repository.saveAndFlush(acctFedBkupWthld13624);

        int databaseSizeBeforeUpdate = acctFedBkupWthld13624Repository.findAll().size();

        // Update the acctFedBkupWthld13624
        AcctFedBkupWthld13624 updatedAcctFedBkupWthld13624 = acctFedBkupWthld13624Repository
            .findById(acctFedBkupWthld13624.getId())
            .orElseThrow();
        // Disconnect from session so that the updates on updatedAcctFedBkupWthld13624 are not directly saved in db
        em.detach(updatedAcctFedBkupWthld13624);
        updatedAcctFedBkupWthld13624
            .acctPartKey(UPDATED_ACCT_PART_KEY)
            .crePgmNa(UPDATED_CRE_PGM_NA)
            .creUidCd(UPDATED_CRE_UID_CD)
            .isoCtryCd(UPDATED_ISO_CTRY_CD)
            .lgclDelDa(UPDATED_LGCL_DEL_DA)
            .revsnPgmNa(UPDATED_REVSN_PGM_NA)
            .revsnUidCd(UPDATED_REVSN_UID_CD)
            .revsnUt(UPDATED_REVSN_UT);
        AcctFedBkupWthld13624DTO acctFedBkupWthld13624DTO = acctFedBkupWthld13624Mapper.toDto(updatedAcctFedBkupWthld13624);

        restAcctFedBkupWthld13624MockMvc
            .perform(
                put(ENTITY_API_URL_ID, acctFedBkupWthld13624.getId().getAcctId(), acctFedBkupWthld13624.getId().getFedBkupWthldCd())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(acctFedBkupWthld13624DTO))
            )
            .andExpect(status().isOk());

        // Validate the AcctFedBkupWthld13624 in the database
        List<AcctFedBkupWthld13624> acctFedBkupWthld13624List = acctFedBkupWthld13624Repository.findAll();
        assertThat(acctFedBkupWthld13624List).hasSize(databaseSizeBeforeUpdate);
        AcctFedBkupWthld13624 testAcctFedBkupWthld13624 = acctFedBkupWthld13624List.get(acctFedBkupWthld13624List.size() - 1);
        assertThat(testAcctFedBkupWthld13624.getAcctPartKey()).isEqualTo(UPDATED_ACCT_PART_KEY);
        assertThat(testAcctFedBkupWthld13624.getCrePgmNa()).isEqualTo(UPDATED_CRE_PGM_NA);
        assertThat(testAcctFedBkupWthld13624.getCreUidCd()).isEqualTo(UPDATED_CRE_UID_CD);
        assertThat(testAcctFedBkupWthld13624.getIsoCtryCd()).isEqualTo(UPDATED_ISO_CTRY_CD);
        assertThat(testAcctFedBkupWthld13624.getLgclDelDa()).isEqualTo(UPDATED_LGCL_DEL_DA);
        assertThat(testAcctFedBkupWthld13624.getRevsnPgmNa()).isEqualTo(UPDATED_REVSN_PGM_NA);
        assertThat(testAcctFedBkupWthld13624.getRevsnUidCd()).isEqualTo(UPDATED_REVSN_UID_CD);
        assertThat(testAcctFedBkupWthld13624.getRevsnUt()).isEqualTo(UPDATED_REVSN_UT);
    }

    @Test
    @Transactional
    void putNonExistingAcctFedBkupWthld13624() throws Exception {
        int databaseSizeBeforeUpdate = acctFedBkupWthld13624Repository.findAll().size();
        acctFedBkupWthld13624.setId(new AcctFedBkupWthld13624Id(count.incrementAndGet(), UUID.randomUUID().toString()));

        // Create the AcctFedBkupWthld13624
        AcctFedBkupWthld13624DTO acctFedBkupWthld13624DTO = acctFedBkupWthld13624Mapper.toDto(acctFedBkupWthld13624);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restAcctFedBkupWthld13624MockMvc
            .perform(
                put(ENTITY_API_URL_ID, acctFedBkupWthld13624.getId().getAcctId(), acctFedBkupWthld13624.getId().getFedBkupWthldCd())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(acctFedBkupWthld13624DTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AcctFedBkupWthld13624 in the database
        List<AcctFedBkupWthld13624> acctFedBkupWthld13624List = acctFedBkupWthld13624Repository.findAll();
        assertThat(acctFedBkupWthld13624List).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchAcctFedBkupWthld13624() throws Exception {
        int databaseSizeBeforeUpdate = acctFedBkupWthld13624Repository.findAll().size();
        acctFedBkupWthld13624.setId(new AcctFedBkupWthld13624Id(count.incrementAndGet(), UUID.randomUUID().toString()));

        // Create the AcctFedBkupWthld13624
        AcctFedBkupWthld13624DTO acctFedBkupWthld13624DTO = acctFedBkupWthld13624Mapper.toDto(acctFedBkupWthld13624);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAcctFedBkupWthld13624MockMvc
            .perform(
                put(ENTITY_API_URL_ID, count.incrementAndGet(), UUID.randomUUID().toString())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(acctFedBkupWthld13624DTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AcctFedBkupWthld13624 in the database
        List<AcctFedBkupWthld13624> acctFedBkupWthld13624List = acctFedBkupWthld13624Repository.findAll();
        assertThat(acctFedBkupWthld13624List).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamAcctFedBkupWthld13624() throws Exception {
        int databaseSizeBeforeUpdate = acctFedBkupWthld13624Repository.findAll().size();
        acctFedBkupWthld13624.setId(new AcctFedBkupWthld13624Id(count.incrementAndGet(), UUID.randomUUID().toString()));

        // Create the AcctFedBkupWthld13624
        AcctFedBkupWthld13624DTO acctFedBkupWthld13624DTO = acctFedBkupWthld13624Mapper.toDto(acctFedBkupWthld13624);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAcctFedBkupWthld13624MockMvc
            .perform(
                put(ENTITY_API_URL)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(acctFedBkupWthld13624DTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the AcctFedBkupWthld13624 in the database
        List<AcctFedBkupWthld13624> acctFedBkupWthld13624List = acctFedBkupWthld13624Repository.findAll();
        assertThat(acctFedBkupWthld13624List).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateAcctFedBkupWthld13624WithPatch() throws Exception {
        // Initialize the database
        acctFedBkupWthld13624Repository.saveAndFlush(acctFedBkupWthld13624);

        int databaseSizeBeforeUpdate = acctFedBkupWthld13624Repository.findAll().size();

        // Update the acctFedBkupWthld13624 using partial update
        AcctFedBkupWthld13624 partialUpdatedAcctFedBkupWthld13624 = new AcctFedBkupWthld13624();
        partialUpdatedAcctFedBkupWthld13624.setId(acctFedBkupWthld13624.getId());
        partialUpdatedAcctFedBkupWthld13624.setAcctId(acctFedBkupWthld13624.getAcctId());
        partialUpdatedAcctFedBkupWthld13624.setFedBkupWthldCd(acctFedBkupWthld13624.getFedBkupWthldCd());

        partialUpdatedAcctFedBkupWthld13624
            .acctPartKey(UPDATED_ACCT_PART_KEY)
            .creUidCd(UPDATED_CRE_UID_CD)
            .isoCtryCd(UPDATED_ISO_CTRY_CD)
            .lgclDelDa(UPDATED_LGCL_DEL_DA)
            .revsnUidCd(UPDATED_REVSN_UID_CD)
            .revsnUt(UPDATED_REVSN_UT);

        restAcctFedBkupWthld13624MockMvc
            .perform(
                patch(
                    ENTITY_API_URL_ID,
                    partialUpdatedAcctFedBkupWthld13624.getId().getAcctId(),
                    partialUpdatedAcctFedBkupWthld13624.getId().getFedBkupWthldCd()
                )
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedAcctFedBkupWthld13624))
            )
            .andExpect(status().isOk());

        // Validate the AcctFedBkupWthld13624 in the database
        List<AcctFedBkupWthld13624> acctFedBkupWthld13624List = acctFedBkupWthld13624Repository.findAll();
        assertThat(acctFedBkupWthld13624List).hasSize(databaseSizeBeforeUpdate);
        AcctFedBkupWthld13624 testAcctFedBkupWthld13624 = acctFedBkupWthld13624List.get(acctFedBkupWthld13624List.size() - 1);
        assertThat(testAcctFedBkupWthld13624.getAcctPartKey()).isEqualTo(UPDATED_ACCT_PART_KEY);
        assertThat(testAcctFedBkupWthld13624.getCrePgmNa()).isEqualTo(DEFAULT_CRE_PGM_NA);
        assertThat(testAcctFedBkupWthld13624.getCreUidCd()).isEqualTo(UPDATED_CRE_UID_CD);
        assertThat(testAcctFedBkupWthld13624.getIsoCtryCd()).isEqualTo(UPDATED_ISO_CTRY_CD);
        assertThat(testAcctFedBkupWthld13624.getLgclDelDa()).isEqualTo(UPDATED_LGCL_DEL_DA);
        assertThat(testAcctFedBkupWthld13624.getRevsnPgmNa()).isEqualTo(DEFAULT_REVSN_PGM_NA);
        assertThat(testAcctFedBkupWthld13624.getRevsnUidCd()).isEqualTo(UPDATED_REVSN_UID_CD);
        assertThat(testAcctFedBkupWthld13624.getRevsnUt()).isEqualTo(UPDATED_REVSN_UT);
    }

    @Test
    @Transactional
    void fullUpdateAcctFedBkupWthld13624WithPatch() throws Exception {
        // Initialize the database
        acctFedBkupWthld13624Repository.saveAndFlush(acctFedBkupWthld13624);

        int databaseSizeBeforeUpdate = acctFedBkupWthld13624Repository.findAll().size();

        // Update the acctFedBkupWthld13624 using partial update
        AcctFedBkupWthld13624 partialUpdatedAcctFedBkupWthld13624 = new AcctFedBkupWthld13624();
        partialUpdatedAcctFedBkupWthld13624.setId(acctFedBkupWthld13624.getId());
        partialUpdatedAcctFedBkupWthld13624.setAcctId(acctFedBkupWthld13624.getAcctId());
        partialUpdatedAcctFedBkupWthld13624.setFedBkupWthldCd(acctFedBkupWthld13624.getFedBkupWthldCd());

        partialUpdatedAcctFedBkupWthld13624
            .acctPartKey(UPDATED_ACCT_PART_KEY)
            .crePgmNa(UPDATED_CRE_PGM_NA)
            .creUidCd(UPDATED_CRE_UID_CD)
            .isoCtryCd(UPDATED_ISO_CTRY_CD)
            .lgclDelDa(UPDATED_LGCL_DEL_DA)
            .revsnPgmNa(UPDATED_REVSN_PGM_NA)
            .revsnUidCd(UPDATED_REVSN_UID_CD)
            .revsnUt(UPDATED_REVSN_UT);

        restAcctFedBkupWthld13624MockMvc
            .perform(
                patch(
                    ENTITY_API_URL_ID,
                    partialUpdatedAcctFedBkupWthld13624.getId().getAcctId(),
                    partialUpdatedAcctFedBkupWthld13624.getId().getFedBkupWthldCd()
                )
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedAcctFedBkupWthld13624))
            )
            .andExpect(status().isOk());

        // Validate the AcctFedBkupWthld13624 in the database
        List<AcctFedBkupWthld13624> acctFedBkupWthld13624List = acctFedBkupWthld13624Repository.findAll();
        assertThat(acctFedBkupWthld13624List).hasSize(databaseSizeBeforeUpdate);
        AcctFedBkupWthld13624 testAcctFedBkupWthld13624 = acctFedBkupWthld13624List.get(acctFedBkupWthld13624List.size() - 1);
        assertThat(testAcctFedBkupWthld13624.getAcctPartKey()).isEqualTo(UPDATED_ACCT_PART_KEY);
        assertThat(testAcctFedBkupWthld13624.getCrePgmNa()).isEqualTo(UPDATED_CRE_PGM_NA);
        assertThat(testAcctFedBkupWthld13624.getCreUidCd()).isEqualTo(UPDATED_CRE_UID_CD);
        assertThat(testAcctFedBkupWthld13624.getIsoCtryCd()).isEqualTo(UPDATED_ISO_CTRY_CD);
        assertThat(testAcctFedBkupWthld13624.getLgclDelDa()).isEqualTo(UPDATED_LGCL_DEL_DA);
        assertThat(testAcctFedBkupWthld13624.getRevsnPgmNa()).isEqualTo(UPDATED_REVSN_PGM_NA);
        assertThat(testAcctFedBkupWthld13624.getRevsnUidCd()).isEqualTo(UPDATED_REVSN_UID_CD);
        assertThat(testAcctFedBkupWthld13624.getRevsnUt()).isEqualTo(UPDATED_REVSN_UT);
    }

    @Test
    @Transactional
    void patchNonExistingAcctFedBkupWthld13624() throws Exception {
        int databaseSizeBeforeUpdate = acctFedBkupWthld13624Repository.findAll().size();
        acctFedBkupWthld13624.setId(new AcctFedBkupWthld13624Id(count.incrementAndGet(), UUID.randomUUID().toString()));

        // Create the AcctFedBkupWthld13624
        AcctFedBkupWthld13624DTO acctFedBkupWthld13624DTO = acctFedBkupWthld13624Mapper.toDto(acctFedBkupWthld13624);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restAcctFedBkupWthld13624MockMvc
            .perform(
                patch(ENTITY_API_URL_ID, count.incrementAndGet(), UUID.randomUUID().toString())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(acctFedBkupWthld13624DTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AcctFedBkupWthld13624 in the database
        List<AcctFedBkupWthld13624> acctFedBkupWthld13624List = acctFedBkupWthld13624Repository.findAll();
        assertThat(acctFedBkupWthld13624List).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchAcctFedBkupWthld13624() throws Exception {
        int databaseSizeBeforeUpdate = acctFedBkupWthld13624Repository.findAll().size();
        acctFedBkupWthld13624.setId(new AcctFedBkupWthld13624Id(count.incrementAndGet(), UUID.randomUUID().toString()));

        // Create the AcctFedBkupWthld13624
        AcctFedBkupWthld13624DTO acctFedBkupWthld13624DTO = acctFedBkupWthld13624Mapper.toDto(acctFedBkupWthld13624);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAcctFedBkupWthld13624MockMvc
            .perform(
                patch(ENTITY_API_URL_ID, count.incrementAndGet(), UUID.randomUUID().toString())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(acctFedBkupWthld13624DTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AcctFedBkupWthld13624 in the database
        List<AcctFedBkupWthld13624> acctFedBkupWthld13624List = acctFedBkupWthld13624Repository.findAll();
        assertThat(acctFedBkupWthld13624List).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamAcctFedBkupWthld13624() throws Exception {
        int databaseSizeBeforeUpdate = acctFedBkupWthld13624Repository.findAll().size();
        acctFedBkupWthld13624.setId(new AcctFedBkupWthld13624Id(count.incrementAndGet(), UUID.randomUUID().toString()));

        // Create the AcctFedBkupWthld13624
        AcctFedBkupWthld13624DTO acctFedBkupWthld13624DTO = acctFedBkupWthld13624Mapper.toDto(acctFedBkupWthld13624);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAcctFedBkupWthld13624MockMvc
            .perform(
                patch(ENTITY_API_URL)
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(acctFedBkupWthld13624DTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the AcctFedBkupWthld13624 in the database
        List<AcctFedBkupWthld13624> acctFedBkupWthld13624List = acctFedBkupWthld13624Repository.findAll();
        assertThat(acctFedBkupWthld13624List).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteAcctFedBkupWthld13624() throws Exception {
        // Initialize the database
        acctFedBkupWthld13624Repository.saveAndFlush(acctFedBkupWthld13624);

        int databaseSizeBeforeDelete = acctFedBkupWthld13624Repository.findAll().size();

        // Delete the acctFedBkupWthld13624
        restAcctFedBkupWthld13624MockMvc
            .perform(
                delete(
                    ENTITY_API_URL_ID,
                    acctFedBkupWthld13624.getId().getAcctId(),
                    acctFedBkupWthld13624.getId().getFedBkupWthldCd()
                ).accept(MediaType.APPLICATION_JSON)
            )
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        List<AcctFedBkupWthld13624> acctFedBkupWthld13624List = acctFedBkupWthld13624Repository.findAll();
        assertThat(acctFedBkupWthld13624List).hasSize(databaseSizeBeforeDelete - 1);
    }
}
