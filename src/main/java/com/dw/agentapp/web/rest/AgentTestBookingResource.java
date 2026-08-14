package com.dw.agentapp.web.rest;

import com.dw.agentapp.model.SuccessResponse;
import com.dw.agentapp.repository.AgentTestBookingRepository;
import com.dw.agentapp.service.AgentTestBookingService;
import com.dw.agentapp.service.dto.AgentTestBookingDTO;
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
 * REST controller for managing {@link com.dw.agentapp.domain.AgentTestBooking}.
 */
@RestController
@RequestMapping("/api/v1")
public class AgentTestBookingResource {

    private final Logger log = LoggerFactory.getLogger(AgentTestBookingResource.class);

    private static final String ENTITY_NAME = "agentTestBooking";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final AgentTestBookingService agentTestBookingService;

    private final AgentTestBookingRepository agentTestBookingRepository;

    public AgentTestBookingResource(
        AgentTestBookingService agentTestBookingService,
        AgentTestBookingRepository agentTestBookingRepository
    ) {
        this.agentTestBookingService = agentTestBookingService;
        this.agentTestBookingRepository = agentTestBookingRepository;
    }

    /**
     * {@code POST  /agent-test-bookings} : Create a new agentTestBooking.
     *
     * @param agentTestBookingDTO the agentTestBookingDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new agentTestBookingDTO, or with status {@code 400 (Bad Request)} if the agentTestBooking has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping(value = "/agent-test-bookings", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<SuccessResponse<AgentTestBookingDTO>> createAgentTestBooking(
        @Valid @RequestBody AgentTestBookingDTO agentTestBookingDTO
    ) throws URISyntaxException {
        log.debug("REST request to save AgentTestBooking : {}", agentTestBookingDTO);
        if (agentTestBookingDTO.getBookingId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (agentTestBookingService.findOne(agentTestBookingDTO.getBookingId()).isPresent()) {
            throw new BadRequestAlertException("This agentTestBooking already exists", ENTITY_NAME, "idexists");
        }
        AgentTestBookingDTO result = agentTestBookingService.save(agentTestBookingDTO);
        return ResponseEntity.created(new URI("/api/v1/agent-test-bookings/" + result.getBookingId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, result.getBookingId().toString()))
            .body(SuccessResponse.of(result));
    }

    /**
     * {@code PUT  /agent-test-bookings} : Updates an existing agentTestBooking.
     *
     * @param agentTestBookingDTO the agentTestBookingDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated agentTestBookingDTO,
     * or with status {@code 400 (Bad Request)} if the agentTestBookingDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the agentTestBookingDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping(
        value = "/agent-test-bookings/{id}",
        consumes = MediaType.APPLICATION_JSON_VALUE,
        produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<SuccessResponse<AgentTestBookingDTO>> updateAgentTestBooking(
        @PathVariable Long id,
        @Valid @RequestBody AgentTestBookingDTO agentTestBookingDTO
    ) throws URISyntaxException {
        log.debug("REST request to update AgentTestBooking : {}, {}", id, agentTestBookingDTO);
        if (agentTestBookingDTO.getBookingId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, agentTestBookingDTO.getBookingId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }
        if (!agentTestBookingRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }
        AgentTestBookingDTO result = agentTestBookingService.save(agentTestBookingDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, agentTestBookingDTO.getBookingId().toString()))
            .body(SuccessResponse.of(result));
    }

    /**
     * {@code PATCH  /agent-test-bookings/:bookingId} : Partial updates given fields of an existing agentTestBooking, field will ignore if it is null
     *
     * @param agentTestBookingDTO the agentTestBookingDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated agentTestBookingDTO,
     * or with status {@code 400 (Bad Request)} if the agentTestBookingDTO is not valid,
     * or with status {@code 404 (Not Found)} if the agentTestBookingDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the agentTestBookingDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(
        value = "/agent-test-bookings/{id}",
        consumes = "application/merge-patch+json",
        produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<SuccessResponse<AgentTestBookingDTO>> partialUpdateAgentTestBooking(
        @PathVariable Long id,
        @RequestBody AgentTestBookingDTO agentTestBookingDTO
    ) throws URISyntaxException {
        log.debug("REST request to partial update AgentTestBooking partially : {}, {}", id, agentTestBookingDTO);
        if (agentTestBookingDTO.getBookingId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, agentTestBookingDTO.getBookingId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!agentTestBookingRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<AgentTestBookingDTO> result = agentTestBookingService.partialUpdate(agentTestBookingDTO);

        return result
            .map(value ->
                ResponseEntity.ok()
                    .headers(
                        HeaderUtil.createEntityUpdateAlert(
                            applicationName,
                            true,
                            ENTITY_NAME,
                            agentTestBookingDTO.getBookingId().toString()
                        )
                    )
                    .body(SuccessResponse.of(value))
            )
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "AgentTestBooking not found"));
    }

    /**
     * {@code GET  /agent-test-bookings} : get all the agentTestBookings.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of agentTestBookings in body.
     */
    @GetMapping(value = "/agent-test-bookings", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<SuccessResponse<List<AgentTestBookingDTO>>> getAllAgentTestBookings(Pageable pageable) {
        log.debug("REST request to get a page of AgentTestBookings");
        Page<AgentTestBookingDTO> page = agentTestBookingService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(SuccessResponse.of(page.getContent()));
    }

    /**
     * {@code GET  /agent-test-bookings/:id} : get the "id" agentTestBooking.
     *
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the agentTestBookingDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping(value = "/agent-test-bookings/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<SuccessResponse<AgentTestBookingDTO>> getAgentTestBooking(@PathVariable Long id) {
        log.debug("REST request to get AgentTestBooking : {}", id);

        Optional<AgentTestBookingDTO> agentTestBookingDTO = agentTestBookingService.findOne(id);
        return agentTestBookingDTO
            .map(value -> ResponseEntity.ok(SuccessResponse.of(value)))
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "AgentTestBooking not found"));
    }

    /**
     * {@code DELETE  /agent-test-bookings/:id} : delete the "id" agentTestBooking.
     *
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/agent-test-bookings/{id}")
    public ResponseEntity<Void> deleteAgentTestBooking(@PathVariable Long id) {
        log.debug("REST request to delete AgentTestBooking : {}", id);
        agentTestBookingService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
