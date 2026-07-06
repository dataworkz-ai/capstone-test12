package com.dw.agentapp.web.rest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.dw.agentapp.IntegrationTest;
import com.dw.agentapp.domain.AcctRolePoa;
import com.dw.agentapp.domain.AcctRolePoaId;
import com.dw.agentapp.repository.AcctRolePoaRepository;
import com.dw.agentapp.service.dto.AcctRolePoaDTO;
import com.dw.agentapp.service.mapper.AcctRolePoaMapper;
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
 * Integration tests for the {@link AcctRolePoaResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
class AcctRolePoaResourceIT {

    private static final Long DEFAULT_ACCT_ID = 1L;
    private static final Long UPDATED_ACCT_ID = 2L;

    private static final Long DEFAULT_OWN_CON_ID = 1L;
    private static final Long UPDATED_OWN_CON_ID = 2L;

    private static final Long DEFAULT_POA_CON_ID = 1L;
    private static final Long UPDATED_POA_CON_ID = 2L;

    private static final String DEFAULT_ROLE_CD = "AAAAAAAAAA";
    private static final String UPDATED_ROLE_CD = "BBBBBBBBBB";

    private static final String DEFAULT_POA_TY_CD = "AAAAAAAAAA";
    private static final String UPDATED_POA_TY_CD = "BBBBBBBBBB";

    private static final String DEFAULT_SPECL_INSTR_IND = "AAAAAAAAAA";
    private static final String UPDATED_SPECL_INSTR_IND = "BBBBBBBBBB";

    private static final String DEFAULT_SPRINGING_POA_TRGR_EVT_CD = "AAAAAAAAAA";
    private static final String UPDATED_SPRINGING_POA_TRGR_EVT_CD = "BBBBBBBBBB";

    private static final String DEFAULT_SPRINGING_POA_TRGR_OTH_EVT_TXT = "AAAAAAAAAA";
    private static final String UPDATED_SPRINGING_POA_TRGR_OTH_EVT_TXT = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/acct-role-poas";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{acctId}/{ownConId}/{poaConId}/{roleCd}";

    private static Random random = new Random();
    private static AtomicLong count = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private AcctRolePoaRepository acctRolePoaRepository;

    @Autowired
    private AcctRolePoaMapper acctRolePoaMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restAcctRolePoaMockMvc;

    private AcctRolePoa acctRolePoa;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static AcctRolePoa createEntity(EntityManager em) {
        AcctRolePoa acctRolePoa = new AcctRolePoa()
            .acctId(DEFAULT_ACCT_ID)
            .ownConId(DEFAULT_OWN_CON_ID)
            .poaConId(DEFAULT_POA_CON_ID)
            .roleCd(DEFAULT_ROLE_CD)
            .poaTyCd(DEFAULT_POA_TY_CD)
            .speclInstrInd(DEFAULT_SPECL_INSTR_IND)
            .springingPoaTrgrEvtCd(DEFAULT_SPRINGING_POA_TRGR_EVT_CD)
            .springingPoaTrgrOthEvtTxt(DEFAULT_SPRINGING_POA_TRGR_OTH_EVT_TXT);
        acctRolePoa.setId(
            new AcctRolePoaId(acctRolePoa.getAcctId(), acctRolePoa.getOwnConId(), acctRolePoa.getPoaConId(), acctRolePoa.getRoleCd())
        );
        return acctRolePoa;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static AcctRolePoa createUpdatedEntity(EntityManager em) {
        AcctRolePoa acctRolePoa = new AcctRolePoa()
            .acctId(UPDATED_ACCT_ID)
            .ownConId(UPDATED_OWN_CON_ID)
            .poaConId(UPDATED_POA_CON_ID)
            .roleCd(UPDATED_ROLE_CD)
            .poaTyCd(UPDATED_POA_TY_CD)
            .speclInstrInd(UPDATED_SPECL_INSTR_IND)
            .springingPoaTrgrEvtCd(UPDATED_SPRINGING_POA_TRGR_EVT_CD)
            .springingPoaTrgrOthEvtTxt(UPDATED_SPRINGING_POA_TRGR_OTH_EVT_TXT);
        acctRolePoa.setId(
            new AcctRolePoaId(acctRolePoa.getAcctId(), acctRolePoa.getOwnConId(), acctRolePoa.getPoaConId(), acctRolePoa.getRoleCd())
        );
        return acctRolePoa;
    }

    @BeforeEach
    public void initTest() {
        acctRolePoa = createEntity(em);
    }

    @Test
    @Transactional
    void createAcctRolePoa() throws Exception {
        int databaseSizeBeforeCreate = acctRolePoaRepository.findAll().size();
        // Create the AcctRolePoa
        AcctRolePoaDTO acctRolePoaDTO = acctRolePoaMapper.toDto(acctRolePoa);
        restAcctRolePoaMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(acctRolePoaDTO))
            )
            .andExpect(status().isCreated());

        // Validate the AcctRolePoa in the database
        List<AcctRolePoa> acctRolePoaList = acctRolePoaRepository.findAll();
        assertThat(acctRolePoaList).hasSize(databaseSizeBeforeCreate + 1);
        AcctRolePoa testAcctRolePoa = acctRolePoaList.get(acctRolePoaList.size() - 1);
        assertThat(testAcctRolePoa.getAcctId()).isEqualTo(DEFAULT_ACCT_ID);
        assertThat(testAcctRolePoa.getOwnConId()).isEqualTo(DEFAULT_OWN_CON_ID);
        assertThat(testAcctRolePoa.getPoaConId()).isEqualTo(DEFAULT_POA_CON_ID);
        assertThat(testAcctRolePoa.getRoleCd()).isEqualTo(DEFAULT_ROLE_CD);
        assertThat(testAcctRolePoa.getPoaTyCd()).isEqualTo(DEFAULT_POA_TY_CD);
        assertThat(testAcctRolePoa.getSpeclInstrInd()).isEqualTo(DEFAULT_SPECL_INSTR_IND);
        assertThat(testAcctRolePoa.getSpringingPoaTrgrEvtCd()).isEqualTo(DEFAULT_SPRINGING_POA_TRGR_EVT_CD);
        assertThat(testAcctRolePoa.getSpringingPoaTrgrOthEvtTxt()).isEqualTo(DEFAULT_SPRINGING_POA_TRGR_OTH_EVT_TXT);
    }

    @Test
    @Transactional
    void createAcctRolePoaWithExistingId() throws Exception {
        // Create the AcctRolePoa with an existing ID
        acctRolePoaRepository.saveAndFlush(acctRolePoa);
        AcctRolePoaDTO acctRolePoaDTO = acctRolePoaMapper.toDto(acctRolePoa);

        int databaseSizeBeforeCreate = acctRolePoaRepository.findAll().size();

        // An entity with an existing ID cannot be created, so this API call must fail
        restAcctRolePoaMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(acctRolePoaDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AcctRolePoa in the database
        List<AcctRolePoa> acctRolePoaList = acctRolePoaRepository.findAll();
        assertThat(acctRolePoaList).hasSize(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllAcctRolePoas() throws Exception {
        // Initialize the database
        acctRolePoaRepository.saveAndFlush(acctRolePoa);

        // Get all the acctRolePoaList
        restAcctRolePoaMockMvc
            .perform(get(ENTITY_API_URL))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].acctId").value(hasItem(DEFAULT_ACCT_ID.intValue())))
            .andExpect(jsonPath("$.[*].ownConId").value(hasItem(DEFAULT_OWN_CON_ID.intValue())))
            .andExpect(jsonPath("$.[*].poaConId").value(hasItem(DEFAULT_POA_CON_ID.intValue())))
            .andExpect(jsonPath("$.[*].roleCd").value(hasItem(DEFAULT_ROLE_CD)))
            .andExpect(jsonPath("$.[*].poaTyCd").value(hasItem(DEFAULT_POA_TY_CD)))
            .andExpect(jsonPath("$.[*].speclInstrInd").value(hasItem(DEFAULT_SPECL_INSTR_IND)))
            .andExpect(jsonPath("$.[*].springingPoaTrgrEvtCd").value(hasItem(DEFAULT_SPRINGING_POA_TRGR_EVT_CD)))
            .andExpect(jsonPath("$.[*].springingPoaTrgrOthEvtTxt").value(hasItem(DEFAULT_SPRINGING_POA_TRGR_OTH_EVT_TXT)));
    }

    @Test
    @Transactional
    void getAcctRolePoa() throws Exception {
        // Initialize the database
        acctRolePoaRepository.saveAndFlush(acctRolePoa);

        // Get the acctRolePoa
        restAcctRolePoaMockMvc
            .perform(
                get(
                    ENTITY_API_URL_ID,
                    acctRolePoa.getId().getAcctId(),
                    acctRolePoa.getId().getOwnConId(),
                    acctRolePoa.getId().getPoaConId(),
                    acctRolePoa.getId().getRoleCd()
                )
            )
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.acctId").value(DEFAULT_ACCT_ID.intValue()))
            .andExpect(jsonPath("$.ownConId").value(DEFAULT_OWN_CON_ID.intValue()))
            .andExpect(jsonPath("$.poaConId").value(DEFAULT_POA_CON_ID.intValue()))
            .andExpect(jsonPath("$.roleCd").value(DEFAULT_ROLE_CD))
            .andExpect(jsonPath("$.poaTyCd").value(DEFAULT_POA_TY_CD))
            .andExpect(jsonPath("$.speclInstrInd").value(DEFAULT_SPECL_INSTR_IND))
            .andExpect(jsonPath("$.springingPoaTrgrEvtCd").value(DEFAULT_SPRINGING_POA_TRGR_EVT_CD))
            .andExpect(jsonPath("$.springingPoaTrgrOthEvtTxt").value(DEFAULT_SPRINGING_POA_TRGR_OTH_EVT_TXT));
    }

    @Test
    @Transactional
    void getNonExistingAcctRolePoa() throws Exception {
        // Get the acctRolePoa
        restAcctRolePoaMockMvc
            .perform(
                get(
                    ENTITY_API_URL_ID,
                    acctRolePoa.getId().getAcctId(),
                    acctRolePoa.getId().getOwnConId(),
                    acctRolePoa.getId().getPoaConId(),
                    acctRolePoa.getId().getRoleCd()
                )
            )
            .andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putNewAcctRolePoa() throws Exception {
        // Initialize the database
        acctRolePoaRepository.saveAndFlush(acctRolePoa);

        int databaseSizeBeforeUpdate = acctRolePoaRepository.findAll().size();

        // Update the acctRolePoa
        AcctRolePoa updatedAcctRolePoa = acctRolePoaRepository.findById(acctRolePoa.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedAcctRolePoa are not directly saved in db
        em.detach(updatedAcctRolePoa);
        updatedAcctRolePoa
            .poaTyCd(UPDATED_POA_TY_CD)
            .speclInstrInd(UPDATED_SPECL_INSTR_IND)
            .springingPoaTrgrEvtCd(UPDATED_SPRINGING_POA_TRGR_EVT_CD)
            .springingPoaTrgrOthEvtTxt(UPDATED_SPRINGING_POA_TRGR_OTH_EVT_TXT);
        AcctRolePoaDTO acctRolePoaDTO = acctRolePoaMapper.toDto(updatedAcctRolePoa);

        restAcctRolePoaMockMvc
            .perform(
                put(
                    ENTITY_API_URL_ID,
                    acctRolePoa.getId().getAcctId(),
                    acctRolePoa.getId().getOwnConId(),
                    acctRolePoa.getId().getPoaConId(),
                    acctRolePoa.getId().getRoleCd()
                )
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(acctRolePoaDTO))
            )
            .andExpect(status().isOk());

        // Validate the AcctRolePoa in the database
        List<AcctRolePoa> acctRolePoaList = acctRolePoaRepository.findAll();
        assertThat(acctRolePoaList).hasSize(databaseSizeBeforeUpdate);
        AcctRolePoa testAcctRolePoa = acctRolePoaList.get(acctRolePoaList.size() - 1);
        assertThat(testAcctRolePoa.getPoaTyCd()).isEqualTo(UPDATED_POA_TY_CD);
        assertThat(testAcctRolePoa.getSpeclInstrInd()).isEqualTo(UPDATED_SPECL_INSTR_IND);
        assertThat(testAcctRolePoa.getSpringingPoaTrgrEvtCd()).isEqualTo(UPDATED_SPRINGING_POA_TRGR_EVT_CD);
        assertThat(testAcctRolePoa.getSpringingPoaTrgrOthEvtTxt()).isEqualTo(UPDATED_SPRINGING_POA_TRGR_OTH_EVT_TXT);
    }

    @Test
    @Transactional
    void putNonExistingAcctRolePoa() throws Exception {
        int databaseSizeBeforeUpdate = acctRolePoaRepository.findAll().size();
        acctRolePoa.setId(
            new AcctRolePoaId(count.incrementAndGet(), count.incrementAndGet(), count.incrementAndGet(), UUID.randomUUID().toString())
        );

        // Create the AcctRolePoa
        AcctRolePoaDTO acctRolePoaDTO = acctRolePoaMapper.toDto(acctRolePoa);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restAcctRolePoaMockMvc
            .perform(
                put(
                    ENTITY_API_URL_ID,
                    acctRolePoa.getId().getAcctId(),
                    acctRolePoa.getId().getOwnConId(),
                    acctRolePoa.getId().getPoaConId(),
                    acctRolePoa.getId().getRoleCd()
                )
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(acctRolePoaDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AcctRolePoa in the database
        List<AcctRolePoa> acctRolePoaList = acctRolePoaRepository.findAll();
        assertThat(acctRolePoaList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchAcctRolePoa() throws Exception {
        int databaseSizeBeforeUpdate = acctRolePoaRepository.findAll().size();
        acctRolePoa.setId(
            new AcctRolePoaId(count.incrementAndGet(), count.incrementAndGet(), count.incrementAndGet(), UUID.randomUUID().toString())
        );

        // Create the AcctRolePoa
        AcctRolePoaDTO acctRolePoaDTO = acctRolePoaMapper.toDto(acctRolePoa);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAcctRolePoaMockMvc
            .perform(
                put(
                    ENTITY_API_URL_ID,
                    count.incrementAndGet(),
                    count.incrementAndGet(),
                    count.incrementAndGet(),
                    UUID.randomUUID().toString()
                )
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(acctRolePoaDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AcctRolePoa in the database
        List<AcctRolePoa> acctRolePoaList = acctRolePoaRepository.findAll();
        assertThat(acctRolePoaList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamAcctRolePoa() throws Exception {
        int databaseSizeBeforeUpdate = acctRolePoaRepository.findAll().size();
        acctRolePoa.setId(
            new AcctRolePoaId(count.incrementAndGet(), count.incrementAndGet(), count.incrementAndGet(), UUID.randomUUID().toString())
        );

        // Create the AcctRolePoa
        AcctRolePoaDTO acctRolePoaDTO = acctRolePoaMapper.toDto(acctRolePoa);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAcctRolePoaMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(acctRolePoaDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the AcctRolePoa in the database
        List<AcctRolePoa> acctRolePoaList = acctRolePoaRepository.findAll();
        assertThat(acctRolePoaList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateAcctRolePoaWithPatch() throws Exception {
        // Initialize the database
        acctRolePoaRepository.saveAndFlush(acctRolePoa);

        int databaseSizeBeforeUpdate = acctRolePoaRepository.findAll().size();

        // Update the acctRolePoa using partial update
        AcctRolePoa partialUpdatedAcctRolePoa = new AcctRolePoa();
        partialUpdatedAcctRolePoa.setId(acctRolePoa.getId());
        partialUpdatedAcctRolePoa.setAcctId(acctRolePoa.getAcctId());
        partialUpdatedAcctRolePoa.setOwnConId(acctRolePoa.getOwnConId());
        partialUpdatedAcctRolePoa.setPoaConId(acctRolePoa.getPoaConId());
        partialUpdatedAcctRolePoa.setRoleCd(acctRolePoa.getRoleCd());

        partialUpdatedAcctRolePoa
            .speclInstrInd(UPDATED_SPECL_INSTR_IND)
            .springingPoaTrgrEvtCd(UPDATED_SPRINGING_POA_TRGR_EVT_CD)
            .springingPoaTrgrOthEvtTxt(UPDATED_SPRINGING_POA_TRGR_OTH_EVT_TXT);

        restAcctRolePoaMockMvc
            .perform(
                patch(
                    ENTITY_API_URL_ID,
                    partialUpdatedAcctRolePoa.getId().getAcctId(),
                    partialUpdatedAcctRolePoa.getId().getOwnConId(),
                    partialUpdatedAcctRolePoa.getId().getPoaConId(),
                    partialUpdatedAcctRolePoa.getId().getRoleCd()
                )
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedAcctRolePoa))
            )
            .andExpect(status().isOk());

        // Validate the AcctRolePoa in the database
        List<AcctRolePoa> acctRolePoaList = acctRolePoaRepository.findAll();
        assertThat(acctRolePoaList).hasSize(databaseSizeBeforeUpdate);
        AcctRolePoa testAcctRolePoa = acctRolePoaList.get(acctRolePoaList.size() - 1);
        assertThat(testAcctRolePoa.getPoaTyCd()).isEqualTo(DEFAULT_POA_TY_CD);
        assertThat(testAcctRolePoa.getSpeclInstrInd()).isEqualTo(UPDATED_SPECL_INSTR_IND);
        assertThat(testAcctRolePoa.getSpringingPoaTrgrEvtCd()).isEqualTo(UPDATED_SPRINGING_POA_TRGR_EVT_CD);
        assertThat(testAcctRolePoa.getSpringingPoaTrgrOthEvtTxt()).isEqualTo(UPDATED_SPRINGING_POA_TRGR_OTH_EVT_TXT);
    }

    @Test
    @Transactional
    void fullUpdateAcctRolePoaWithPatch() throws Exception {
        // Initialize the database
        acctRolePoaRepository.saveAndFlush(acctRolePoa);

        int databaseSizeBeforeUpdate = acctRolePoaRepository.findAll().size();

        // Update the acctRolePoa using partial update
        AcctRolePoa partialUpdatedAcctRolePoa = new AcctRolePoa();
        partialUpdatedAcctRolePoa.setId(acctRolePoa.getId());
        partialUpdatedAcctRolePoa.setAcctId(acctRolePoa.getAcctId());
        partialUpdatedAcctRolePoa.setOwnConId(acctRolePoa.getOwnConId());
        partialUpdatedAcctRolePoa.setPoaConId(acctRolePoa.getPoaConId());
        partialUpdatedAcctRolePoa.setRoleCd(acctRolePoa.getRoleCd());

        partialUpdatedAcctRolePoa
            .poaTyCd(UPDATED_POA_TY_CD)
            .speclInstrInd(UPDATED_SPECL_INSTR_IND)
            .springingPoaTrgrEvtCd(UPDATED_SPRINGING_POA_TRGR_EVT_CD)
            .springingPoaTrgrOthEvtTxt(UPDATED_SPRINGING_POA_TRGR_OTH_EVT_TXT);

        restAcctRolePoaMockMvc
            .perform(
                patch(
                    ENTITY_API_URL_ID,
                    partialUpdatedAcctRolePoa.getId().getAcctId(),
                    partialUpdatedAcctRolePoa.getId().getOwnConId(),
                    partialUpdatedAcctRolePoa.getId().getPoaConId(),
                    partialUpdatedAcctRolePoa.getId().getRoleCd()
                )
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedAcctRolePoa))
            )
            .andExpect(status().isOk());

        // Validate the AcctRolePoa in the database
        List<AcctRolePoa> acctRolePoaList = acctRolePoaRepository.findAll();
        assertThat(acctRolePoaList).hasSize(databaseSizeBeforeUpdate);
        AcctRolePoa testAcctRolePoa = acctRolePoaList.get(acctRolePoaList.size() - 1);
        assertThat(testAcctRolePoa.getPoaTyCd()).isEqualTo(UPDATED_POA_TY_CD);
        assertThat(testAcctRolePoa.getSpeclInstrInd()).isEqualTo(UPDATED_SPECL_INSTR_IND);
        assertThat(testAcctRolePoa.getSpringingPoaTrgrEvtCd()).isEqualTo(UPDATED_SPRINGING_POA_TRGR_EVT_CD);
        assertThat(testAcctRolePoa.getSpringingPoaTrgrOthEvtTxt()).isEqualTo(UPDATED_SPRINGING_POA_TRGR_OTH_EVT_TXT);
    }

    @Test
    @Transactional
    void patchNonExistingAcctRolePoa() throws Exception {
        int databaseSizeBeforeUpdate = acctRolePoaRepository.findAll().size();
        acctRolePoa.setId(
            new AcctRolePoaId(count.incrementAndGet(), count.incrementAndGet(), count.incrementAndGet(), UUID.randomUUID().toString())
        );

        // Create the AcctRolePoa
        AcctRolePoaDTO acctRolePoaDTO = acctRolePoaMapper.toDto(acctRolePoa);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restAcctRolePoaMockMvc
            .perform(
                patch(
                    ENTITY_API_URL_ID,
                    count.incrementAndGet(),
                    count.incrementAndGet(),
                    count.incrementAndGet(),
                    UUID.randomUUID().toString()
                )
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(acctRolePoaDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AcctRolePoa in the database
        List<AcctRolePoa> acctRolePoaList = acctRolePoaRepository.findAll();
        assertThat(acctRolePoaList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchAcctRolePoa() throws Exception {
        int databaseSizeBeforeUpdate = acctRolePoaRepository.findAll().size();
        acctRolePoa.setId(
            new AcctRolePoaId(count.incrementAndGet(), count.incrementAndGet(), count.incrementAndGet(), UUID.randomUUID().toString())
        );

        // Create the AcctRolePoa
        AcctRolePoaDTO acctRolePoaDTO = acctRolePoaMapper.toDto(acctRolePoa);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAcctRolePoaMockMvc
            .perform(
                patch(
                    ENTITY_API_URL_ID,
                    count.incrementAndGet(),
                    count.incrementAndGet(),
                    count.incrementAndGet(),
                    UUID.randomUUID().toString()
                )
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(acctRolePoaDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AcctRolePoa in the database
        List<AcctRolePoa> acctRolePoaList = acctRolePoaRepository.findAll();
        assertThat(acctRolePoaList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamAcctRolePoa() throws Exception {
        int databaseSizeBeforeUpdate = acctRolePoaRepository.findAll().size();
        acctRolePoa.setId(
            new AcctRolePoaId(count.incrementAndGet(), count.incrementAndGet(), count.incrementAndGet(), UUID.randomUUID().toString())
        );

        // Create the AcctRolePoa
        AcctRolePoaDTO acctRolePoaDTO = acctRolePoaMapper.toDto(acctRolePoa);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAcctRolePoaMockMvc
            .perform(
                patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(TestUtil.convertObjectToJsonBytes(acctRolePoaDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the AcctRolePoa in the database
        List<AcctRolePoa> acctRolePoaList = acctRolePoaRepository.findAll();
        assertThat(acctRolePoaList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteAcctRolePoa() throws Exception {
        // Initialize the database
        acctRolePoaRepository.saveAndFlush(acctRolePoa);

        int databaseSizeBeforeDelete = acctRolePoaRepository.findAll().size();

        // Delete the acctRolePoa
        restAcctRolePoaMockMvc
            .perform(
                delete(
                    ENTITY_API_URL_ID,
                    acctRolePoa.getId().getAcctId(),
                    acctRolePoa.getId().getOwnConId(),
                    acctRolePoa.getId().getPoaConId(),
                    acctRolePoa.getId().getRoleCd()
                ).accept(MediaType.APPLICATION_JSON)
            )
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        List<AcctRolePoa> acctRolePoaList = acctRolePoaRepository.findAll();
        assertThat(acctRolePoaList).hasSize(databaseSizeBeforeDelete - 1);
    }
}
