package com.dw.agentapp.web.rest;

import com.dw.agentapp.model.SuccessResponse;
import com.dw.agentapp.repository.TestBookingsRepository;
import com.dw.agentapp.service.TestBookingsService;
import com.dw.agentapp.service.dto.TestBookingsDTO;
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
 * REST controller for managing {@link com.dw.agentapp.domain.TestBookings}.
 */
@RestController
@RequestMapping("/api/v1")
public class TestBookingsResource {

    private final Logger log = LoggerFactory.getLogger(TestBookingsResource.class);

    private static final String ENTITY_NAME = "testBookings";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final TestBookingsService testBookingsService;

    private final TestBookingsRepository testBookingsRepository;

    public TestBookingsResource(TestBookingsService testBookingsService, TestBookingsRepository testBookingsRepository) {
        this.testBookingsService = testBookingsService;
        this.testBookingsRepository = testBookingsRepository;
    }

    /**
     * {@code POST  /test-bookings} : Create a new testBookings.
     *
     * @param testBookingsDTO the testBookingsDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new testBookingsDTO, or with status {@code 400 (Bad Request)} if the testBookings has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping(value = "/test-bookings", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<SuccessResponse<TestBookingsDTO>> createTestBookings(@Valid @RequestBody TestBookingsDTO testBookingsDTO)
        throws URISyntaxException {
        log.debug("REST request to save TestBookings : {}", testBookingsDTO);
        if (testBookingsDTO.getBookingId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (testBookingsService.findOne(testBookingsDTO.getBookingId()).isPresent()) {
            throw new BadRequestAlertException("This testBookings already exists", ENTITY_NAME, "idexists");
        }
        TestBookingsDTO result = testBookingsService.save(testBookingsDTO);
        return ResponseEntity.created(new URI("/api/v1/test-bookings/" + result.getBookingId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, result.getBookingId().toString()))
            .body(SuccessResponse.of(result));
    }

    /**
     * {@code PUT  /test-bookings} : Updates an existing testBookings.
     *
     * @param testBookingsDTO the testBookingsDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated testBookingsDTO,
     * or with status {@code 400 (Bad Request)} if the testBookingsDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the testBookingsDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping(value = "/test-bookings/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<SuccessResponse<TestBookingsDTO>> updateTestBookings(
        @PathVariable Long id,
        @Valid @RequestBody TestBookingsDTO testBookingsDTO
    ) throws URISyntaxException {
        log.debug("REST request to update TestBookings : {}, {}", id, testBookingsDTO);
        if (testBookingsDTO.getBookingId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, testBookingsDTO.getBookingId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }
        if (!testBookingsRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }
        TestBookingsDTO result = testBookingsService.save(testBookingsDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, testBookingsDTO.getBookingId().toString()))
            .body(SuccessResponse.of(result));
    }

    /**
     * {@code PATCH  /test-bookings/:bookingId} : Partial updates given fields of an existing testBookings, field will ignore if it is null
     *
     * @param testBookingsDTO the testBookingsDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated testBookingsDTO,
     * or with status {@code 400 (Bad Request)} if the testBookingsDTO is not valid,
     * or with status {@code 404 (Not Found)} if the testBookingsDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the testBookingsDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/test-bookings/{id}", consumes = "application/merge-patch+json", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<SuccessResponse<TestBookingsDTO>> partialUpdateTestBookings(
        @PathVariable Long id,
        @RequestBody TestBookingsDTO testBookingsDTO
    ) throws URISyntaxException {
        log.debug("REST request to partial update TestBookings partially : {}, {}", id, testBookingsDTO);
        if (testBookingsDTO.getBookingId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, testBookingsDTO.getBookingId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!testBookingsRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<TestBookingsDTO> result = testBookingsService.partialUpdate(testBookingsDTO);

        return result
            .map(value ->
                ResponseEntity.ok()
                    .headers(
                        HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, testBookingsDTO.getBookingId().toString())
                    )
                    .body(SuccessResponse.of(value))
            )
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "TestBookings not found"));
    }

    /**
     * {@code GET  /test-bookings} : get all the testBookings.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of testBookings in body.
     */
    @GetMapping(value = "/test-bookings", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<SuccessResponse<List<TestBookingsDTO>>> getAllTestBookings(Pageable pageable) {
        log.debug("REST request to get a page of TestBookings");
        Page<TestBookingsDTO> page = testBookingsService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(SuccessResponse.of(page.getContent()));
    }

    /**
     * {@code GET  /test-bookings/:id} : get the "id" testBookings.
     *
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the testBookingsDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping(value = "/test-bookings/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<SuccessResponse<TestBookingsDTO>> getTestBookings(@PathVariable Long id) {
        log.debug("REST request to get TestBookings : {}", id);

        Optional<TestBookingsDTO> testBookingsDTO = testBookingsService.findOne(id);
        return testBookingsDTO
            .map(value -> ResponseEntity.ok(SuccessResponse.of(value)))
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "TestBookings not found"));
    }

    /**
     * {@code DELETE  /test-bookings/:id} : delete the "id" testBookings.
     *
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/test-bookings/{id}")
    public ResponseEntity<Void> deleteTestBookings(@PathVariable Long id) {
        log.debug("REST request to delete TestBookings : {}", id);
        testBookingsService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
