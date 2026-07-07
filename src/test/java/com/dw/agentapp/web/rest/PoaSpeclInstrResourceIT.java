package com.dw.agentapp.web.rest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.dw.agentapp.IntegrationTest;
import com.dw.agentapp.domain.PoaSpeclInstr;
import com.dw.agentapp.domain.PoaSpeclInstrId;
import com.dw.agentapp.repository.PoaSpeclInstrRepository;
import com.dw.agentapp.service.dto.PoaSpeclInstrDTO;
import com.dw.agentapp.service.mapper.PoaSpeclInstrMapper;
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
 * Integration tests for the {@link PoaSpeclInstrResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
class PoaSpeclInstrResourceIT {

    private static final Long DEFAULT_ACCT_ID = 1L;
    private static final Long UPDATED_ACCT_ID = 2L;

    private static final Long DEFAULT_OWN_CON_ID = 1L;
    private static final Long UPDATED_OWN_CON_ID = 2L;

    private static final Long DEFAULT_POA_CON_ID = 1L;
    private static final Long UPDATED_POA_CON_ID = 2L;

    private static final String DEFAULT_ROLE_CD = "AAAAAAAAAA";
    private static final String UPDATED_ROLE_CD = "BBBBBBBBBB";

    private static final Long DEFAULT_SPECL_INSTR_SER_NO = 1L;
    private static final Long UPDATED_SPECL_INSTR_SER_NO = 2L;

    private static final String DEFAULT_SPECL_INSTR_TXT = "AAAAAAAAAA";
    private static final String UPDATED_SPECL_INSTR_TXT = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/poa-specl-instrs";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{acctId}/{ownConId}/{poaConId}/{roleCd}/{speclInstrSerNo}";

    private static Random random = new Random();
    private static AtomicLong count = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private PoaSpeclInstrRepository poaSpeclInstrRepository;

    @Autowired
    private PoaSpeclInstrMapper poaSpeclInstrMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restPoaSpeclInstrMockMvc;

    private PoaSpeclInstr poaSpeclInstr;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static PoaSpeclInstr createEntity(EntityManager em) {
        PoaSpeclInstr poaSpeclInstr = new PoaSpeclInstr()
            .acctId(DEFAULT_ACCT_ID)
            .ownConId(DEFAULT_OWN_CON_ID)
            .poaConId(DEFAULT_POA_CON_ID)
            .roleCd(DEFAULT_ROLE_CD)
            .speclInstrSerNo(DEFAULT_SPECL_INSTR_SER_NO)
            .speclInstrTxt(DEFAULT_SPECL_INSTR_TXT);
        poaSpeclInstr.setId(
            new PoaSpeclInstrId(
                poaSpeclInstr.getAcctId(),
                poaSpeclInstr.getOwnConId(),
                poaSpeclInstr.getPoaConId(),
                poaSpeclInstr.getRoleCd(),
                poaSpeclInstr.getSpeclInstrSerNo()
            )
        );
        return poaSpeclInstr;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static PoaSpeclInstr createUpdatedEntity(EntityManager em) {
        PoaSpeclInstr poaSpeclInstr = new PoaSpeclInstr()
            .acctId(UPDATED_ACCT_ID)
            .ownConId(UPDATED_OWN_CON_ID)
            .poaConId(UPDATED_POA_CON_ID)
            .roleCd(UPDATED_ROLE_CD)
            .speclInstrSerNo(UPDATED_SPECL_INSTR_SER_NO)
            .speclInstrTxt(UPDATED_SPECL_INSTR_TXT);
        poaSpeclInstr.setId(
            new PoaSpeclInstrId(
                poaSpeclInstr.getAcctId(),
                poaSpeclInstr.getOwnConId(),
                poaSpeclInstr.getPoaConId(),
                poaSpeclInstr.getRoleCd(),
                poaSpeclInstr.getSpeclInstrSerNo()
            )
        );
        return poaSpeclInstr;
    }

    @BeforeEach
    public void initTest() {
        poaSpeclInstr = createEntity(em);
    }

    @Test
    @Transactional
    void createPoaSpeclInstr() throws Exception {
        int databaseSizeBeforeCreate = poaSpeclInstrRepository.findAll().size();
        // Create the PoaSpeclInstr
        PoaSpeclInstrDTO poaSpeclInstrDTO = poaSpeclInstrMapper.toDto(poaSpeclInstr);
        restPoaSpeclInstrMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(poaSpeclInstrDTO))
            )
            .andExpect(status().isCreated());

        // Validate the PoaSpeclInstr in the database
        List<PoaSpeclInstr> poaSpeclInstrList = poaSpeclInstrRepository.findAll();
        assertThat(poaSpeclInstrList).hasSize(databaseSizeBeforeCreate + 1);
        PoaSpeclInstr testPoaSpeclInstr = poaSpeclInstrList.get(poaSpeclInstrList.size() - 1);
        assertThat(testPoaSpeclInstr.getAcctId()).isEqualTo(DEFAULT_ACCT_ID);
        assertThat(testPoaSpeclInstr.getOwnConId()).isEqualTo(DEFAULT_OWN_CON_ID);
        assertThat(testPoaSpeclInstr.getPoaConId()).isEqualTo(DEFAULT_POA_CON_ID);
        assertThat(testPoaSpeclInstr.getRoleCd()).isEqualTo(DEFAULT_ROLE_CD);
        assertThat(testPoaSpeclInstr.getSpeclInstrSerNo()).isEqualTo(DEFAULT_SPECL_INSTR_SER_NO);
        assertThat(testPoaSpeclInstr.getSpeclInstrTxt()).isEqualTo(DEFAULT_SPECL_INSTR_TXT);
    }

    @Test
    @Transactional
    void createPoaSpeclInstrWithExistingId() throws Exception {
        // Create the PoaSpeclInstr with an existing ID
        poaSpeclInstrRepository.saveAndFlush(poaSpeclInstr);
        PoaSpeclInstrDTO poaSpeclInstrDTO = poaSpeclInstrMapper.toDto(poaSpeclInstr);

        int databaseSizeBeforeCreate = poaSpeclInstrRepository.findAll().size();

        // An entity with an existing ID cannot be created, so this API call must fail
        restPoaSpeclInstrMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(poaSpeclInstrDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the PoaSpeclInstr in the database
        List<PoaSpeclInstr> poaSpeclInstrList = poaSpeclInstrRepository.findAll();
        assertThat(poaSpeclInstrList).hasSize(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllPoaSpeclInstrs() throws Exception {
        // Initialize the database
        poaSpeclInstrRepository.saveAndFlush(poaSpeclInstr);

        // Get all the poaSpeclInstrList
        restPoaSpeclInstrMockMvc
            .perform(get(ENTITY_API_URL))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].acctId").value(hasItem(DEFAULT_ACCT_ID.intValue())))
            .andExpect(jsonPath("$.[*].ownConId").value(hasItem(DEFAULT_OWN_CON_ID.intValue())))
            .andExpect(jsonPath("$.[*].poaConId").value(hasItem(DEFAULT_POA_CON_ID.intValue())))
            .andExpect(jsonPath("$.[*].roleCd").value(hasItem(DEFAULT_ROLE_CD)))
            .andExpect(jsonPath("$.[*].speclInstrSerNo").value(hasItem(DEFAULT_SPECL_INSTR_SER_NO.intValue())))
            .andExpect(jsonPath("$.[*].speclInstrTxt").value(hasItem(DEFAULT_SPECL_INSTR_TXT)));
    }

    @Test
    @Transactional
    void getPoaSpeclInstr() throws Exception {
        // Initialize the database
        poaSpeclInstrRepository.saveAndFlush(poaSpeclInstr);

        // Get the poaSpeclInstr
        restPoaSpeclInstrMockMvc
            .perform(
                get(
                    ENTITY_API_URL_ID,
                    poaSpeclInstr.getId().getAcctId(),
                    poaSpeclInstr.getId().getOwnConId(),
                    poaSpeclInstr.getId().getPoaConId(),
                    poaSpeclInstr.getId().getRoleCd(),
                    poaSpeclInstr.getId().getSpeclInstrSerNo()
                )
            )
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.acctId").value(DEFAULT_ACCT_ID.intValue()))
            .andExpect(jsonPath("$.ownConId").value(DEFAULT_OWN_CON_ID.intValue()))
            .andExpect(jsonPath("$.poaConId").value(DEFAULT_POA_CON_ID.intValue()))
            .andExpect(jsonPath("$.roleCd").value(DEFAULT_ROLE_CD))
            .andExpect(jsonPath("$.speclInstrSerNo").value(DEFAULT_SPECL_INSTR_SER_NO.intValue()))
            .andExpect(jsonPath("$.speclInstrTxt").value(DEFAULT_SPECL_INSTR_TXT));
    }

    @Test
    @Transactional
    void getNonExistingPoaSpeclInstr() throws Exception {
        // Get the poaSpeclInstr
        restPoaSpeclInstrMockMvc
            .perform(
                get(
                    ENTITY_API_URL_ID,
                    poaSpeclInstr.getId().getAcctId(),
                    poaSpeclInstr.getId().getOwnConId(),
                    poaSpeclInstr.getId().getPoaConId(),
                    poaSpeclInstr.getId().getRoleCd(),
                    poaSpeclInstr.getId().getSpeclInstrSerNo()
                )
            )
            .andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putNewPoaSpeclInstr() throws Exception {
        // Initialize the database
        poaSpeclInstrRepository.saveAndFlush(poaSpeclInstr);

        int databaseSizeBeforeUpdate = poaSpeclInstrRepository.findAll().size();

        // Update the poaSpeclInstr
        PoaSpeclInstr updatedPoaSpeclInstr = poaSpeclInstrRepository.findById(poaSpeclInstr.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedPoaSpeclInstr are not directly saved in db
        em.detach(updatedPoaSpeclInstr);
        updatedPoaSpeclInstr.speclInstrTxt(UPDATED_SPECL_INSTR_TXT);
        PoaSpeclInstrDTO poaSpeclInstrDTO = poaSpeclInstrMapper.toDto(updatedPoaSpeclInstr);

        restPoaSpeclInstrMockMvc
            .perform(
                put(
                    ENTITY_API_URL_ID,
                    poaSpeclInstr.getId().getAcctId(),
                    poaSpeclInstr.getId().getOwnConId(),
                    poaSpeclInstr.getId().getPoaConId(),
                    poaSpeclInstr.getId().getRoleCd(),
                    poaSpeclInstr.getId().getSpeclInstrSerNo()
                )
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(poaSpeclInstrDTO))
            )
            .andExpect(status().isOk());

        // Validate the PoaSpeclInstr in the database
        List<PoaSpeclInstr> poaSpeclInstrList = poaSpeclInstrRepository.findAll();
        assertThat(poaSpeclInstrList).hasSize(databaseSizeBeforeUpdate);
        PoaSpeclInstr testPoaSpeclInstr = poaSpeclInstrList.get(poaSpeclInstrList.size() - 1);
        assertThat(testPoaSpeclInstr.getSpeclInstrTxt()).isEqualTo(UPDATED_SPECL_INSTR_TXT);
    }

    @Test
    @Transactional
    void putNonExistingPoaSpeclInstr() throws Exception {
        int databaseSizeBeforeUpdate = poaSpeclInstrRepository.findAll().size();
        poaSpeclInstr.setId(
            new PoaSpeclInstrId(
                count.incrementAndGet(),
                count.incrementAndGet(),
                count.incrementAndGet(),
                UUID.randomUUID().toString(),
                count.incrementAndGet()
            )
        );

        // Create the PoaSpeclInstr
        PoaSpeclInstrDTO poaSpeclInstrDTO = poaSpeclInstrMapper.toDto(poaSpeclInstr);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restPoaSpeclInstrMockMvc
            .perform(
                put(
                    ENTITY_API_URL_ID,
                    poaSpeclInstr.getId().getAcctId(),
                    poaSpeclInstr.getId().getOwnConId(),
                    poaSpeclInstr.getId().getPoaConId(),
                    poaSpeclInstr.getId().getRoleCd(),
                    poaSpeclInstr.getId().getSpeclInstrSerNo()
                )
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(poaSpeclInstrDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the PoaSpeclInstr in the database
        List<PoaSpeclInstr> poaSpeclInstrList = poaSpeclInstrRepository.findAll();
        assertThat(poaSpeclInstrList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchPoaSpeclInstr() throws Exception {
        int databaseSizeBeforeUpdate = poaSpeclInstrRepository.findAll().size();
        poaSpeclInstr.setId(
            new PoaSpeclInstrId(
                count.incrementAndGet(),
                count.incrementAndGet(),
                count.incrementAndGet(),
                UUID.randomUUID().toString(),
                count.incrementAndGet()
            )
        );

        // Create the PoaSpeclInstr
        PoaSpeclInstrDTO poaSpeclInstrDTO = poaSpeclInstrMapper.toDto(poaSpeclInstr);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restPoaSpeclInstrMockMvc
            .perform(
                put(
                    ENTITY_API_URL_ID,
                    count.incrementAndGet(),
                    count.incrementAndGet(),
                    count.incrementAndGet(),
                    UUID.randomUUID().toString(),
                    count.incrementAndGet()
                )
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(poaSpeclInstrDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the PoaSpeclInstr in the database
        List<PoaSpeclInstr> poaSpeclInstrList = poaSpeclInstrRepository.findAll();
        assertThat(poaSpeclInstrList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamPoaSpeclInstr() throws Exception {
        int databaseSizeBeforeUpdate = poaSpeclInstrRepository.findAll().size();
        poaSpeclInstr.setId(
            new PoaSpeclInstrId(
                count.incrementAndGet(),
                count.incrementAndGet(),
                count.incrementAndGet(),
                UUID.randomUUID().toString(),
                count.incrementAndGet()
            )
        );

        // Create the PoaSpeclInstr
        PoaSpeclInstrDTO poaSpeclInstrDTO = poaSpeclInstrMapper.toDto(poaSpeclInstr);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restPoaSpeclInstrMockMvc
            .perform(
                put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(poaSpeclInstrDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the PoaSpeclInstr in the database
        List<PoaSpeclInstr> poaSpeclInstrList = poaSpeclInstrRepository.findAll();
        assertThat(poaSpeclInstrList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdatePoaSpeclInstrWithPatch() throws Exception {
        // Initialize the database
        poaSpeclInstrRepository.saveAndFlush(poaSpeclInstr);

        int databaseSizeBeforeUpdate = poaSpeclInstrRepository.findAll().size();

        // Update the poaSpeclInstr using partial update
        PoaSpeclInstr partialUpdatedPoaSpeclInstr = new PoaSpeclInstr();
        partialUpdatedPoaSpeclInstr.setId(poaSpeclInstr.getId());
        partialUpdatedPoaSpeclInstr.setAcctId(poaSpeclInstr.getAcctId());
        partialUpdatedPoaSpeclInstr.setOwnConId(poaSpeclInstr.getOwnConId());
        partialUpdatedPoaSpeclInstr.setPoaConId(poaSpeclInstr.getPoaConId());
        partialUpdatedPoaSpeclInstr.setRoleCd(poaSpeclInstr.getRoleCd());
        partialUpdatedPoaSpeclInstr.setSpeclInstrSerNo(poaSpeclInstr.getSpeclInstrSerNo());

        partialUpdatedPoaSpeclInstr.speclInstrTxt(UPDATED_SPECL_INSTR_TXT);

        restPoaSpeclInstrMockMvc
            .perform(
                patch(
                    ENTITY_API_URL_ID,
                    partialUpdatedPoaSpeclInstr.getId().getAcctId(),
                    partialUpdatedPoaSpeclInstr.getId().getOwnConId(),
                    partialUpdatedPoaSpeclInstr.getId().getPoaConId(),
                    partialUpdatedPoaSpeclInstr.getId().getRoleCd(),
                    partialUpdatedPoaSpeclInstr.getId().getSpeclInstrSerNo()
                )
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedPoaSpeclInstr))
            )
            .andExpect(status().isOk());

        // Validate the PoaSpeclInstr in the database
        List<PoaSpeclInstr> poaSpeclInstrList = poaSpeclInstrRepository.findAll();
        assertThat(poaSpeclInstrList).hasSize(databaseSizeBeforeUpdate);
        PoaSpeclInstr testPoaSpeclInstr = poaSpeclInstrList.get(poaSpeclInstrList.size() - 1);
        assertThat(testPoaSpeclInstr.getSpeclInstrTxt()).isEqualTo(UPDATED_SPECL_INSTR_TXT);
    }

    @Test
    @Transactional
    void fullUpdatePoaSpeclInstrWithPatch() throws Exception {
        // Initialize the database
        poaSpeclInstrRepository.saveAndFlush(poaSpeclInstr);

        int databaseSizeBeforeUpdate = poaSpeclInstrRepository.findAll().size();

        // Update the poaSpeclInstr using partial update
        PoaSpeclInstr partialUpdatedPoaSpeclInstr = new PoaSpeclInstr();
        partialUpdatedPoaSpeclInstr.setId(poaSpeclInstr.getId());
        partialUpdatedPoaSpeclInstr.setAcctId(poaSpeclInstr.getAcctId());
        partialUpdatedPoaSpeclInstr.setOwnConId(poaSpeclInstr.getOwnConId());
        partialUpdatedPoaSpeclInstr.setPoaConId(poaSpeclInstr.getPoaConId());
        partialUpdatedPoaSpeclInstr.setRoleCd(poaSpeclInstr.getRoleCd());
        partialUpdatedPoaSpeclInstr.setSpeclInstrSerNo(poaSpeclInstr.getSpeclInstrSerNo());

        partialUpdatedPoaSpeclInstr.speclInstrTxt(UPDATED_SPECL_INSTR_TXT);

        restPoaSpeclInstrMockMvc
            .perform(
                patch(
                    ENTITY_API_URL_ID,
                    partialUpdatedPoaSpeclInstr.getId().getAcctId(),
                    partialUpdatedPoaSpeclInstr.getId().getOwnConId(),
                    partialUpdatedPoaSpeclInstr.getId().getPoaConId(),
                    partialUpdatedPoaSpeclInstr.getId().getRoleCd(),
                    partialUpdatedPoaSpeclInstr.getId().getSpeclInstrSerNo()
                )
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedPoaSpeclInstr))
            )
            .andExpect(status().isOk());

        // Validate the PoaSpeclInstr in the database
        List<PoaSpeclInstr> poaSpeclInstrList = poaSpeclInstrRepository.findAll();
        assertThat(poaSpeclInstrList).hasSize(databaseSizeBeforeUpdate);
        PoaSpeclInstr testPoaSpeclInstr = poaSpeclInstrList.get(poaSpeclInstrList.size() - 1);
        assertThat(testPoaSpeclInstr.getSpeclInstrTxt()).isEqualTo(UPDATED_SPECL_INSTR_TXT);
    }

    @Test
    @Transactional
    void patchNonExistingPoaSpeclInstr() throws Exception {
        int databaseSizeBeforeUpdate = poaSpeclInstrRepository.findAll().size();
        poaSpeclInstr.setId(
            new PoaSpeclInstrId(
                count.incrementAndGet(),
                count.incrementAndGet(),
                count.incrementAndGet(),
                UUID.randomUUID().toString(),
                count.incrementAndGet()
            )
        );

        // Create the PoaSpeclInstr
        PoaSpeclInstrDTO poaSpeclInstrDTO = poaSpeclInstrMapper.toDto(poaSpeclInstr);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restPoaSpeclInstrMockMvc
            .perform(
                patch(
                    ENTITY_API_URL_ID,
                    count.incrementAndGet(),
                    count.incrementAndGet(),
                    count.incrementAndGet(),
                    UUID.randomUUID().toString(),
                    count.incrementAndGet()
                )
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(poaSpeclInstrDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the PoaSpeclInstr in the database
        List<PoaSpeclInstr> poaSpeclInstrList = poaSpeclInstrRepository.findAll();
        assertThat(poaSpeclInstrList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchPoaSpeclInstr() throws Exception {
        int databaseSizeBeforeUpdate = poaSpeclInstrRepository.findAll().size();
        poaSpeclInstr.setId(
            new PoaSpeclInstrId(
                count.incrementAndGet(),
                count.incrementAndGet(),
                count.incrementAndGet(),
                UUID.randomUUID().toString(),
                count.incrementAndGet()
            )
        );

        // Create the PoaSpeclInstr
        PoaSpeclInstrDTO poaSpeclInstrDTO = poaSpeclInstrMapper.toDto(poaSpeclInstr);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restPoaSpeclInstrMockMvc
            .perform(
                patch(
                    ENTITY_API_URL_ID,
                    count.incrementAndGet(),
                    count.incrementAndGet(),
                    count.incrementAndGet(),
                    UUID.randomUUID().toString(),
                    count.incrementAndGet()
                )
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(poaSpeclInstrDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the PoaSpeclInstr in the database
        List<PoaSpeclInstr> poaSpeclInstrList = poaSpeclInstrRepository.findAll();
        assertThat(poaSpeclInstrList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamPoaSpeclInstr() throws Exception {
        int databaseSizeBeforeUpdate = poaSpeclInstrRepository.findAll().size();
        poaSpeclInstr.setId(
            new PoaSpeclInstrId(
                count.incrementAndGet(),
                count.incrementAndGet(),
                count.incrementAndGet(),
                UUID.randomUUID().toString(),
                count.incrementAndGet()
            )
        );

        // Create the PoaSpeclInstr
        PoaSpeclInstrDTO poaSpeclInstrDTO = poaSpeclInstrMapper.toDto(poaSpeclInstr);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restPoaSpeclInstrMockMvc
            .perform(
                patch(ENTITY_API_URL)
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(poaSpeclInstrDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the PoaSpeclInstr in the database
        List<PoaSpeclInstr> poaSpeclInstrList = poaSpeclInstrRepository.findAll();
        assertThat(poaSpeclInstrList).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deletePoaSpeclInstr() throws Exception {
        // Initialize the database
        poaSpeclInstrRepository.saveAndFlush(poaSpeclInstr);

        int databaseSizeBeforeDelete = poaSpeclInstrRepository.findAll().size();

        // Delete the poaSpeclInstr
        restPoaSpeclInstrMockMvc
            .perform(
                delete(
                    ENTITY_API_URL_ID,
                    poaSpeclInstr.getId().getAcctId(),
                    poaSpeclInstr.getId().getOwnConId(),
                    poaSpeclInstr.getId().getPoaConId(),
                    poaSpeclInstr.getId().getRoleCd(),
                    poaSpeclInstr.getId().getSpeclInstrSerNo()
                ).accept(MediaType.APPLICATION_JSON)
            )
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        List<PoaSpeclInstr> poaSpeclInstrList = poaSpeclInstrRepository.findAll();
        assertThat(poaSpeclInstrList).hasSize(databaseSizeBeforeDelete - 1);
    }
}
