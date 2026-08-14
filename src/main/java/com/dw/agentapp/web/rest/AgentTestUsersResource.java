package com.dw.agentapp.web.rest;

import com.dw.agentapp.model.SuccessResponse;
import com.dw.agentapp.repository.AgentTestUsersRepository;
import com.dw.agentapp.service.AgentTestUsersService;
import com.dw.agentapp.service.dto.AgentTestUsersDTO;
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
 * REST controller for managing {@link com.dw.agentapp.domain.AgentTestUsers}.
 */
@RestController
@RequestMapping("/api/v1")
public class AgentTestUsersResource {

    private final Logger log = LoggerFactory.getLogger(AgentTestUsersResource.class);

    private static final String ENTITY_NAME = "agentTestUsers";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final AgentTestUsersService agentTestUsersService;

    private final AgentTestUsersRepository agentTestUsersRepository;

    public AgentTestUsersResource(AgentTestUsersService agentTestUsersService, AgentTestUsersRepository agentTestUsersRepository) {
        this.agentTestUsersService = agentTestUsersService;
        this.agentTestUsersRepository = agentTestUsersRepository;
    }

    /**
     * {@code POST  /agent-test-users} : Create a new agentTestUsers.
     *
     * @param agentTestUsersDTO the agentTestUsersDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new agentTestUsersDTO, or with status {@code 400 (Bad Request)} if the agentTestUsers has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping(value = "/agent-test-users", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<SuccessResponse<AgentTestUsersDTO>> createAgentTestUsers(@Valid @RequestBody AgentTestUsersDTO agentTestUsersDTO)
        throws URISyntaxException {
        log.debug("REST request to save AgentTestUsers : {}", agentTestUsersDTO);
        if (agentTestUsersDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (agentTestUsersService.findOne(agentTestUsersDTO.getId()).isPresent()) {
            throw new BadRequestAlertException("This agentTestUsers already exists", ENTITY_NAME, "idexists");
        }
        AgentTestUsersDTO result = agentTestUsersService.save(agentTestUsersDTO);
        return ResponseEntity.created(new URI("/api/v1/agent-test-users/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
            .body(SuccessResponse.of(result));
    }

    /**
     * {@code PUT  /agent-test-users} : Updates an existing agentTestUsers.
     *
     * @param agentTestUsersDTO the agentTestUsersDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated agentTestUsersDTO,
     * or with status {@code 400 (Bad Request)} if the agentTestUsersDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the agentTestUsersDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping(value = "/agent-test-users/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<SuccessResponse<AgentTestUsersDTO>> updateAgentTestUsers(
        @PathVariable Long id,
        @Valid @RequestBody AgentTestUsersDTO agentTestUsersDTO
    ) throws URISyntaxException {
        log.debug("REST request to update AgentTestUsers : {}, {}", id, agentTestUsersDTO);
        if (agentTestUsersDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, agentTestUsersDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }
        if (!agentTestUsersRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }
        AgentTestUsersDTO result = agentTestUsersService.save(agentTestUsersDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, agentTestUsersDTO.getId().toString()))
            .body(SuccessResponse.of(result));
    }

    /**
     * {@code PATCH  /agent-test-users/:id} : Partial updates given fields of an existing agentTestUsers, field will ignore if it is null
     *
     * @param agentTestUsersDTO the agentTestUsersDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated agentTestUsersDTO,
     * or with status {@code 400 (Bad Request)} if the agentTestUsersDTO is not valid,
     * or with status {@code 404 (Not Found)} if the agentTestUsersDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the agentTestUsersDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/agent-test-users/{id}", consumes = "application/merge-patch+json", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<SuccessResponse<AgentTestUsersDTO>> partialUpdateAgentTestUsers(
        @PathVariable Long id,
        @RequestBody AgentTestUsersDTO agentTestUsersDTO
    ) throws URISyntaxException {
        log.debug("REST request to partial update AgentTestUsers partially : {}, {}", id, agentTestUsersDTO);
        if (agentTestUsersDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, agentTestUsersDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!agentTestUsersRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<AgentTestUsersDTO> result = agentTestUsersService.partialUpdate(agentTestUsersDTO);

        return result
            .map(value ->
                ResponseEntity.ok()
                    .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, agentTestUsersDTO.getId().toString()))
                    .body(SuccessResponse.of(value))
            )
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "AgentTestUsers not found"));
    }

    /**
     * {@code GET  /agent-test-users} : get all the agentTestUsers.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of agentTestUsers in body.
     */
    @GetMapping(value = "/agent-test-users", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<SuccessResponse<List<AgentTestUsersDTO>>> getAllAgentTestUsers(Pageable pageable) {
        log.debug("REST request to get a page of AgentTestUsers");
        Page<AgentTestUsersDTO> page = agentTestUsersService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(SuccessResponse.of(page.getContent()));
    }

    /**
     * {@code GET  /agent-test-users/:id} : get the "id" agentTestUsers.
     *
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the agentTestUsersDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping(value = "/agent-test-users/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<SuccessResponse<AgentTestUsersDTO>> getAgentTestUsers(@PathVariable Long id) {
        log.debug("REST request to get AgentTestUsers : {}", id);

        Optional<AgentTestUsersDTO> agentTestUsersDTO = agentTestUsersService.findOne(id);
        return agentTestUsersDTO
            .map(value -> ResponseEntity.ok(SuccessResponse.of(value)))
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "AgentTestUsers not found"));
    }

    /**
     * {@code DELETE  /agent-test-users/:id} : delete the "id" agentTestUsers.
     *
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/agent-test-users/{id}")
    public ResponseEntity<Void> deleteAgentTestUsers(@PathVariable Long id) {
        log.debug("REST request to delete AgentTestUsers : {}", id);
        agentTestUsersService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
