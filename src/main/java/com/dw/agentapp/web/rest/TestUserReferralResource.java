package com.dw.agentapp.web.rest;

import com.dw.agentapp.model.SuccessResponse;
import com.dw.agentapp.repository.TestUserReferralRepository;
import com.dw.agentapp.service.TestUserReferralService;
import com.dw.agentapp.service.dto.TestUserReferralDTO;
import com.dw.agentapp.errors.BadRequestAlertException;
import jakarta.validation.Valid;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.PaginationUtil;

/**
 * REST controller for managing {@link com.dw.agentapp.domain.TestUserReferral}.
 */
@RestController
@RequestMapping("/api/v1")
public class TestUserReferralResource {

    private final Logger log = LoggerFactory.getLogger(TestUserReferralResource.class);

    private static final String ENTITY_NAME = "testUserReferral";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final TestUserReferralService testUserReferralService;

    private final TestUserReferralRepository testUserReferralRepository;

    public TestUserReferralResource(
        TestUserReferralService testUserReferralService,
        TestUserReferralRepository testUserReferralRepository
    ) {
        this.testUserReferralService = testUserReferralService;
        this.testUserReferralRepository = testUserReferralRepository;
    }

    /**
     * {@code POST  /test-user-referrals} : Create a new testUserReferral.
     *
     * @param testUserReferralDTO the testUserReferralDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new testUserReferralDTO, or with status {@code 400 (Bad Request)} if the testUserReferral has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping(value = "/test-user-referrals", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<SuccessResponse<TestUserReferralDTO>> createTestUserReferral(
        @Valid @RequestBody TestUserReferralDTO testUserReferralDTO
    ) throws URISyntaxException {
        log.debug("REST request to save TestUserReferral : {}", testUserReferralDTO);
        if (testUserReferralDTO.getReferrerId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (testUserReferralService.findOne(testUserReferralDTO.getReferrerId()).isPresent()) {
            throw new BadRequestAlertException("This testUserReferral already exists", ENTITY_NAME, "idexists");
        }
        TestUserReferralDTO result = testUserReferralService.save(testUserReferralDTO);
        return ResponseEntity.created(new URI("/api/v1/test-user-referrals/" + result.getReferrerId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, result.getReferrerId().toString()))
            .body(SuccessResponse.of(result));
    }

    /**
     * {@code PUT  /test-user-referrals} : Updates an existing testUserReferral.
     *
     * @param testUserReferralDTO the testUserReferralDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated testUserReferralDTO,
     * or with status {@code 400 (Bad Request)} if the testUserReferralDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the testUserReferralDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping(
        value = "/test-user-referrals/{id}",
        consumes = MediaType.APPLICATION_JSON_VALUE,
        produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<SuccessResponse<TestUserReferralDTO>> updateTestUserReferral(
        @PathVariable Long id,
        @Valid @RequestBody TestUserReferralDTO testUserReferralDTO
    ) throws URISyntaxException {
        log.debug("REST request to update TestUserReferral : {}, {}", id, testUserReferralDTO);
        if (testUserReferralDTO.getReferrerId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, testUserReferralDTO.getReferrerId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }
        if (!testUserReferralRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }
        TestUserReferralDTO result = testUserReferralService.save(testUserReferralDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, testUserReferralDTO.getReferrerId().toString()))
            .body(SuccessResponse.of(result));
    }

    /**
     * {@code PATCH  /test-user-referrals/:referrerId} : Partial updates given fields of an existing testUserReferral, field will ignore if it is null
     *
     * @param testUserReferralDTO the testUserReferralDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated testUserReferralDTO,
     * or with status {@code 400 (Bad Request)} if the testUserReferralDTO is not valid,
     * or with status {@code 404 (Not Found)} if the testUserReferralDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the testUserReferralDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(
        value = "/test-user-referrals/{id}",
        consumes = "application/merge-patch+json",
        produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<SuccessResponse<TestUserReferralDTO>> partialUpdateTestUserReferral(
        @PathVariable Long id,
        @RequestBody TestUserReferralDTO testUserReferralDTO
    ) throws URISyntaxException {
        log.debug("REST request to partial update TestUserReferral partially : {}, {}", id, testUserReferralDTO);
        if (testUserReferralDTO.getReferrerId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, testUserReferralDTO.getReferrerId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!testUserReferralRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<TestUserReferralDTO> result = testUserReferralService.partialUpdate(testUserReferralDTO);

        return result
            .map(value ->
                ResponseEntity.ok()
                    .headers(
                        HeaderUtil.createEntityUpdateAlert(
                            applicationName,
                            true,
                            ENTITY_NAME,
                            testUserReferralDTO.getReferrerId().toString()
                        )
                    )
                    .body(SuccessResponse.of(value))
            )
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "TestUserReferral not found"));
    }

    /**
     * {@code GET  /test-user-referrals} : get all the testUserReferrals.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of testUserReferrals in body.
     */
    @GetMapping(value = "/test-user-referrals", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<SuccessResponse<List<TestUserReferralDTO>>> getAllTestUserReferrals(Pageable pageable) {
        log.debug("REST request to get a page of TestUserReferrals");
        Page<TestUserReferralDTO> page = testUserReferralService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(SuccessResponse.of(page.getContent()));
    }

    /**
     * {@code GET  /test-user-referrals/:id} : get the "id" testUserReferral.
     *
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the testUserReferralDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping(value = "/test-user-referrals/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<SuccessResponse<TestUserReferralDTO>> getTestUserReferral(@PathVariable Long id) {
        log.debug("REST request to get TestUserReferral : {}", id);

        Optional<TestUserReferralDTO> testUserReferralDTO = testUserReferralService.findOne(id);
        return testUserReferralDTO
            .map(value -> ResponseEntity.ok(SuccessResponse.of(value)))
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "TestUserReferral not found"));
    }

    /**
     * {@code DELETE  /test-user-referrals/:id} : delete the "id" testUserReferral.
     *
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/test-user-referrals/{id}")
    public ResponseEntity<Void> deleteTestUserReferral(@PathVariable Long id) {
        log.debug("REST request to delete TestUserReferral : {}", id);
        testUserReferralService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
