package com.dw.agentapp.web.rest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.dw.agentapp.IntegrationTest;
import com.dw.agentapp.domain.FedBkupWthldCtry13622;
import com.dw.agentapp.domain.FedBkupWthldCtry13622Id;
import com.dw.agentapp.repository.FedBkupWthldCtry13622Repository;
import com.dw.agentapp.service.dto.FedBkupWthldCtry13622DTO;
import com.dw.agentapp.service.mapper.FedBkupWthldCtry13622Mapper;
import jakarta.persistence.EntityManager;
import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

/**
 * Integration tests for the {@link FedBkupWthldCtry13622Resource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
class FedBkupWthldCtry13622ResourceIT {

    private static final String DEFAULT_FED_BKUP_WTHLD_CD = "AAAAAAAAAA";
    private static final String UPDATED_FED_BKUP_WTHLD_CD = "BBBBBBBBBB";

    private static final String DEFAULT_ISO_CTRY_CD = "AAAAAAAAAA";
    private static final String UPDATED_ISO_CTRY_CD = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/fed-bkup-wthld-ctry-13622-s";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{fedBkupWthldCd}/{isoCtryCd}";

    @Autowired
    private FedBkupWthldCtry13622Repository fedBkupWthldCtry13622Repository;

    @Autowired
    private FedBkupWthldCtry13622Mapper fedBkupWthldCtry13622Mapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restFedBkupWthldCtry13622MockMvc;

    private FedBkupWthldCtry13622 fedBkupWthldCtry13622;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static FedBkupWthldCtry13622 createEntity(EntityManager em) {
        FedBkupWthldCtry13622 fedBkupWthldCtry13622 = new FedBkupWthldCtry13622()
            .fedBkupWthldCd(DEFAULT_FED_BKUP_WTHLD_CD)
            .isoCtryCd(DEFAULT_ISO_CTRY_CD);
        fedBkupWthldCtry13622.setId(
            new FedBkupWthldCtry13622Id(fedBkupWthldCtry13622.getFedBkupWthldCd(), fedBkupWthldCtry13622.getIsoCtryCd())
        );
        return fedBkupWthldCtry13622;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static FedBkupWthldCtry13622 createUpdatedEntity(EntityManager em) {
        FedBkupWthldCtry13622 fedBkupWthldCtry13622 = new FedBkupWthldCtry13622()
            .fedBkupWthldCd(UPDATED_FED_BKUP_WTHLD_CD)
            .isoCtryCd(UPDATED_ISO_CTRY_CD);
        fedBkupWthldCtry13622.setId(
            new FedBkupWthldCtry13622Id(fedBkupWthldCtry13622.getFedBkupWthldCd(), fedBkupWthldCtry13622.getIsoCtryCd())
        );
        return fedBkupWthldCtry13622;
    }

    @BeforeEach
    public void initTest() {
        fedBkupWthldCtry13622 = createEntity(em);
    }

    @Test
    @Transactional
    void createFedBkupWthldCtry13622() throws Exception {
        int databaseSizeBeforeCreate = fedBkupWthldCtry13622Repository.findAll().size();
        // Create the FedBkupWthldCtry13622
        FedBkupWthldCtry13622DTO fedBkupWthldCtry13622DTO = fedBkupWthldCtry13622Mapper.toDto(fedBkupWthldCtry13622);
        restFedBkupWthldCtry13622MockMvc
            .perform(
                post(ENTITY_API_URL)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(fedBkupWthldCtry13622DTO))
            )
            .andExpect(status().isCreated());

        // Validate the FedBkupWthldCtry13622 in the database
        List<FedBkupWthldCtry13622> fedBkupWthldCtry13622List = fedBkupWthldCtry13622Repository.findAll();
        assertThat(fedBkupWthldCtry13622List).hasSize(databaseSizeBeforeCreate + 1);
        FedBkupWthldCtry13622 testFedBkupWthldCtry13622 = fedBkupWthldCtry13622List.get(fedBkupWthldCtry13622List.size() - 1);
        assertThat(testFedBkupWthldCtry13622.getFedBkupWthldCd()).isEqualTo(DEFAULT_FED_BKUP_WTHLD_CD);
        assertThat(testFedBkupWthldCtry13622.getIsoCtryCd()).isEqualTo(DEFAULT_ISO_CTRY_CD);
    }

    @Test
    @Transactional
    void createFedBkupWthldCtry13622WithExistingId() throws Exception {
        // Create the FedBkupWthldCtry13622 with an existing ID
        fedBkupWthldCtry13622Repository.saveAndFlush(fedBkupWthldCtry13622);
        FedBkupWthldCtry13622DTO fedBkupWthldCtry13622DTO = fedBkupWthldCtry13622Mapper.toDto(fedBkupWthldCtry13622);

        int databaseSizeBeforeCreate = fedBkupWthldCtry13622Repository.findAll().size();

        // An entity with an existing ID cannot be created, so this API call must fail
        restFedBkupWthldCtry13622MockMvc
            .perform(
                post(ENTITY_API_URL)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(fedBkupWthldCtry13622DTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the FedBkupWthldCtry13622 in the database
        List<FedBkupWthldCtry13622> fedBkupWthldCtry13622List = fedBkupWthldCtry13622Repository.findAll();
        assertThat(fedBkupWthldCtry13622List).hasSize(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllFedBkupWthldCtry13622s() throws Exception {
        // Initialize the database
        fedBkupWthldCtry13622Repository.saveAndFlush(fedBkupWthldCtry13622);

        // Get all the fedBkupWthldCtry13622List
        restFedBkupWthldCtry13622MockMvc
            .perform(get(ENTITY_API_URL))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].fedBkupWthldCd").value(hasItem(DEFAULT_FED_BKUP_WTHLD_CD)))
            .andExpect(jsonPath("$.[*].isoCtryCd").value(hasItem(DEFAULT_ISO_CTRY_CD)));
    }

    @Test
    @Transactional
    void getFedBkupWthldCtry13622() throws Exception {
        // Initialize the database
        fedBkupWthldCtry13622Repository.saveAndFlush(fedBkupWthldCtry13622);

        // Get the fedBkupWthldCtry13622
        restFedBkupWthldCtry13622MockMvc
            .perform(
                get(ENTITY_API_URL_ID, fedBkupWthldCtry13622.getId().getFedBkupWthldCd(), fedBkupWthldCtry13622.getId().getIsoCtryCd())
            )
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.fedBkupWthldCd").value(DEFAULT_FED_BKUP_WTHLD_CD))
            .andExpect(jsonPath("$.isoCtryCd").value(DEFAULT_ISO_CTRY_CD));
    }

    @Test
    @Transactional
    void getNonExistingFedBkupWthldCtry13622() throws Exception {
        // Get the fedBkupWthldCtry13622
        restFedBkupWthldCtry13622MockMvc
            .perform(
                get(ENTITY_API_URL_ID, fedBkupWthldCtry13622.getId().getFedBkupWthldCd(), fedBkupWthldCtry13622.getId().getIsoCtryCd())
            )
            .andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putNewFedBkupWthldCtry13622() throws Exception {
        // Initialize the database
        fedBkupWthldCtry13622Repository.saveAndFlush(fedBkupWthldCtry13622);

        int databaseSizeBeforeUpdate = fedBkupWthldCtry13622Repository.findAll().size();

        // Update the fedBkupWthldCtry13622
        FedBkupWthldCtry13622 updatedFedBkupWthldCtry13622 = fedBkupWthldCtry13622Repository
            .findById(fedBkupWthldCtry13622.getId())
            .orElseThrow();
        // Disconnect from session so that the updates on updatedFedBkupWthldCtry13622 are not directly saved in db
        em.detach(updatedFedBkupWthldCtry13622);
        FedBkupWthldCtry13622DTO fedBkupWthldCtry13622DTO = fedBkupWthldCtry13622Mapper.toDto(updatedFedBkupWthldCtry13622);

        restFedBkupWthldCtry13622MockMvc
            .perform(
                put(ENTITY_API_URL_ID, fedBkupWthldCtry13622.getId().getFedBkupWthldCd(), fedBkupWthldCtry13622.getId().getIsoCtryCd())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(fedBkupWthldCtry13622DTO))
            )
            .andExpect(status().isOk());

        // Validate the FedBkupWthldCtry13622 in the database
        List<FedBkupWthldCtry13622> fedBkupWthldCtry13622List = fedBkupWthldCtry13622Repository.findAll();
        assertThat(fedBkupWthldCtry13622List).hasSize(databaseSizeBeforeUpdate);
        FedBkupWthldCtry13622 testFedBkupWthldCtry13622 = fedBkupWthldCtry13622List.get(fedBkupWthldCtry13622List.size() - 1);
    }

    @Test
    @Transactional
    void putNonExistingFedBkupWthldCtry13622() throws Exception {
        int databaseSizeBeforeUpdate = fedBkupWthldCtry13622Repository.findAll().size();
        fedBkupWthldCtry13622.setId(new FedBkupWthldCtry13622Id(UUID.randomUUID().toString(), UUID.randomUUID().toString()));

        // Create the FedBkupWthldCtry13622
        FedBkupWthldCtry13622DTO fedBkupWthldCtry13622DTO = fedBkupWthldCtry13622Mapper.toDto(fedBkupWthldCtry13622);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restFedBkupWthldCtry13622MockMvc
            .perform(
                put(ENTITY_API_URL_ID, fedBkupWthldCtry13622.getId().getFedBkupWthldCd(), fedBkupWthldCtry13622.getId().getIsoCtryCd())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(fedBkupWthldCtry13622DTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the FedBkupWthldCtry13622 in the database
        List<FedBkupWthldCtry13622> fedBkupWthldCtry13622List = fedBkupWthldCtry13622Repository.findAll();
        assertThat(fedBkupWthldCtry13622List).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchFedBkupWthldCtry13622() throws Exception {
        int databaseSizeBeforeUpdate = fedBkupWthldCtry13622Repository.findAll().size();
        fedBkupWthldCtry13622.setId(new FedBkupWthldCtry13622Id(UUID.randomUUID().toString(), UUID.randomUUID().toString()));

        // Create the FedBkupWthldCtry13622
        FedBkupWthldCtry13622DTO fedBkupWthldCtry13622DTO = fedBkupWthldCtry13622Mapper.toDto(fedBkupWthldCtry13622);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFedBkupWthldCtry13622MockMvc
            .perform(
                put(ENTITY_API_URL_ID, UUID.randomUUID().toString(), UUID.randomUUID().toString())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(fedBkupWthldCtry13622DTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the FedBkupWthldCtry13622 in the database
        List<FedBkupWthldCtry13622> fedBkupWthldCtry13622List = fedBkupWthldCtry13622Repository.findAll();
        assertThat(fedBkupWthldCtry13622List).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamFedBkupWthldCtry13622() throws Exception {
        int databaseSizeBeforeUpdate = fedBkupWthldCtry13622Repository.findAll().size();
        fedBkupWthldCtry13622.setId(new FedBkupWthldCtry13622Id(UUID.randomUUID().toString(), UUID.randomUUID().toString()));

        // Create the FedBkupWthldCtry13622
        FedBkupWthldCtry13622DTO fedBkupWthldCtry13622DTO = fedBkupWthldCtry13622Mapper.toDto(fedBkupWthldCtry13622);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFedBkupWthldCtry13622MockMvc
            .perform(
                put(ENTITY_API_URL)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(TestUtil.convertObjectToJsonBytes(fedBkupWthldCtry13622DTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the FedBkupWthldCtry13622 in the database
        List<FedBkupWthldCtry13622> fedBkupWthldCtry13622List = fedBkupWthldCtry13622Repository.findAll();
        assertThat(fedBkupWthldCtry13622List).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateFedBkupWthldCtry13622WithPatch() throws Exception {
        // Initialize the database
        fedBkupWthldCtry13622Repository.saveAndFlush(fedBkupWthldCtry13622);

        int databaseSizeBeforeUpdate = fedBkupWthldCtry13622Repository.findAll().size();

        // Update the fedBkupWthldCtry13622 using partial update
        FedBkupWthldCtry13622 partialUpdatedFedBkupWthldCtry13622 = new FedBkupWthldCtry13622();
        partialUpdatedFedBkupWthldCtry13622.setId(fedBkupWthldCtry13622.getId());
        partialUpdatedFedBkupWthldCtry13622.setFedBkupWthldCd(fedBkupWthldCtry13622.getFedBkupWthldCd());
        partialUpdatedFedBkupWthldCtry13622.setIsoCtryCd(fedBkupWthldCtry13622.getIsoCtryCd());

        restFedBkupWthldCtry13622MockMvc
            .perform(
                patch(
                    ENTITY_API_URL_ID,
                    partialUpdatedFedBkupWthldCtry13622.getId().getFedBkupWthldCd(),
                    partialUpdatedFedBkupWthldCtry13622.getId().getIsoCtryCd()
                )
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedFedBkupWthldCtry13622))
            )
            .andExpect(status().isOk());

        // Validate the FedBkupWthldCtry13622 in the database
        List<FedBkupWthldCtry13622> fedBkupWthldCtry13622List = fedBkupWthldCtry13622Repository.findAll();
        assertThat(fedBkupWthldCtry13622List).hasSize(databaseSizeBeforeUpdate);
        FedBkupWthldCtry13622 testFedBkupWthldCtry13622 = fedBkupWthldCtry13622List.get(fedBkupWthldCtry13622List.size() - 1);
    }

    @Test
    @Transactional
    void fullUpdateFedBkupWthldCtry13622WithPatch() throws Exception {
        // Initialize the database
        fedBkupWthldCtry13622Repository.saveAndFlush(fedBkupWthldCtry13622);

        int databaseSizeBeforeUpdate = fedBkupWthldCtry13622Repository.findAll().size();

        // Update the fedBkupWthldCtry13622 using partial update
        FedBkupWthldCtry13622 partialUpdatedFedBkupWthldCtry13622 = new FedBkupWthldCtry13622();
        partialUpdatedFedBkupWthldCtry13622.setId(fedBkupWthldCtry13622.getId());
        partialUpdatedFedBkupWthldCtry13622.setFedBkupWthldCd(fedBkupWthldCtry13622.getFedBkupWthldCd());
        partialUpdatedFedBkupWthldCtry13622.setIsoCtryCd(fedBkupWthldCtry13622.getIsoCtryCd());

        restFedBkupWthldCtry13622MockMvc
            .perform(
                patch(
                    ENTITY_API_URL_ID,
                    partialUpdatedFedBkupWthldCtry13622.getId().getFedBkupWthldCd(),
                    partialUpdatedFedBkupWthldCtry13622.getId().getIsoCtryCd()
                )
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedFedBkupWthldCtry13622))
            )
            .andExpect(status().isOk());

        // Validate the FedBkupWthldCtry13622 in the database
        List<FedBkupWthldCtry13622> fedBkupWthldCtry13622List = fedBkupWthldCtry13622Repository.findAll();
        assertThat(fedBkupWthldCtry13622List).hasSize(databaseSizeBeforeUpdate);
        FedBkupWthldCtry13622 testFedBkupWthldCtry13622 = fedBkupWthldCtry13622List.get(fedBkupWthldCtry13622List.size() - 1);
    }

    @Test
    @Transactional
    void patchNonExistingFedBkupWthldCtry13622() throws Exception {
        int databaseSizeBeforeUpdate = fedBkupWthldCtry13622Repository.findAll().size();
        fedBkupWthldCtry13622.setId(new FedBkupWthldCtry13622Id(UUID.randomUUID().toString(), UUID.randomUUID().toString()));

        // Create the FedBkupWthldCtry13622
        FedBkupWthldCtry13622DTO fedBkupWthldCtry13622DTO = fedBkupWthldCtry13622Mapper.toDto(fedBkupWthldCtry13622);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restFedBkupWthldCtry13622MockMvc
            .perform(
                patch(ENTITY_API_URL_ID, UUID.randomUUID().toString(), UUID.randomUUID().toString())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(fedBkupWthldCtry13622DTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the FedBkupWthldCtry13622 in the database
        List<FedBkupWthldCtry13622> fedBkupWthldCtry13622List = fedBkupWthldCtry13622Repository.findAll();
        assertThat(fedBkupWthldCtry13622List).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchFedBkupWthldCtry13622() throws Exception {
        int databaseSizeBeforeUpdate = fedBkupWthldCtry13622Repository.findAll().size();
        fedBkupWthldCtry13622.setId(new FedBkupWthldCtry13622Id(UUID.randomUUID().toString(), UUID.randomUUID().toString()));

        // Create the FedBkupWthldCtry13622
        FedBkupWthldCtry13622DTO fedBkupWthldCtry13622DTO = fedBkupWthldCtry13622Mapper.toDto(fedBkupWthldCtry13622);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFedBkupWthldCtry13622MockMvc
            .perform(
                patch(ENTITY_API_URL_ID, UUID.randomUUID().toString(), UUID.randomUUID().toString())
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(fedBkupWthldCtry13622DTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the FedBkupWthldCtry13622 in the database
        List<FedBkupWthldCtry13622> fedBkupWthldCtry13622List = fedBkupWthldCtry13622Repository.findAll();
        assertThat(fedBkupWthldCtry13622List).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamFedBkupWthldCtry13622() throws Exception {
        int databaseSizeBeforeUpdate = fedBkupWthldCtry13622Repository.findAll().size();
        fedBkupWthldCtry13622.setId(new FedBkupWthldCtry13622Id(UUID.randomUUID().toString(), UUID.randomUUID().toString()));

        // Create the FedBkupWthldCtry13622
        FedBkupWthldCtry13622DTO fedBkupWthldCtry13622DTO = fedBkupWthldCtry13622Mapper.toDto(fedBkupWthldCtry13622);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFedBkupWthldCtry13622MockMvc
            .perform(
                patch(ENTITY_API_URL)
                    .contentType("application/merge-patch+json")
                    .content(TestUtil.convertObjectToJsonBytes(fedBkupWthldCtry13622DTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the FedBkupWthldCtry13622 in the database
        List<FedBkupWthldCtry13622> fedBkupWthldCtry13622List = fedBkupWthldCtry13622Repository.findAll();
        assertThat(fedBkupWthldCtry13622List).hasSize(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteFedBkupWthldCtry13622() throws Exception {
        // Initialize the database
        fedBkupWthldCtry13622Repository.saveAndFlush(fedBkupWthldCtry13622);

        int databaseSizeBeforeDelete = fedBkupWthldCtry13622Repository.findAll().size();

        // Delete the fedBkupWthldCtry13622
        restFedBkupWthldCtry13622MockMvc
            .perform(
                delete(
                    ENTITY_API_URL_ID,
                    fedBkupWthldCtry13622.getId().getFedBkupWthldCd(),
                    fedBkupWthldCtry13622.getId().getIsoCtryCd()
                ).accept(MediaType.APPLICATION_JSON)
            )
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        List<FedBkupWthldCtry13622> fedBkupWthldCtry13622List = fedBkupWthldCtry13622Repository.findAll();
        assertThat(fedBkupWthldCtry13622List).hasSize(databaseSizeBeforeDelete - 1);
    }
}
