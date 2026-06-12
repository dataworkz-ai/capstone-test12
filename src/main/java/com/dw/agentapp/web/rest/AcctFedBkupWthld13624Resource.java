package com.dw.agentapp.web.rest;

import com.dw.agentapp.domain.AcctFedBkupWthld13624Id;
import com.dw.agentapp.domain.AcctFedBkupWthld13624Id;
import com.dw.agentapp.repository.AcctFedBkupWthld13624Repository;
import com.dw.agentapp.service.AcctFedBkupWthld13624Service;
import com.dw.agentapp.service.dto.AcctFedBkupWthld13624DTO;
import com.dw.agentapp.service.mapper.AcctFedBkupWthld13624Mapper;
import com.dw.agentapp.web.rest.errors.BadRequestAlertException;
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
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.PaginationUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link com.dw.agentapp.domain.AcctFedBkupWthld13624}.
 */
@RestController
@RequestMapping("/api")
public class AcctFedBkupWthld13624Resource {

    private final Logger log = LoggerFactory.getLogger(AcctFedBkupWthld13624Resource.class);

    private static final String ENTITY_NAME = "acctFedBkupWthld13624";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final AcctFedBkupWthld13624Service acctFedBkupWthld13624Service;

    private final AcctFedBkupWthld13624Repository acctFedBkupWthld13624Repository;

    private final AcctFedBkupWthld13624Mapper acctFedBkupWthld13624Mapper;

    public AcctFedBkupWthld13624Resource(
        AcctFedBkupWthld13624Service acctFedBkupWthld13624Service,
        AcctFedBkupWthld13624Repository acctFedBkupWthld13624Repository,
        AcctFedBkupWthld13624Mapper acctFedBkupWthld13624Mapper
    ) {
        this.acctFedBkupWthld13624Service = acctFedBkupWthld13624Service;
        this.acctFedBkupWthld13624Repository = acctFedBkupWthld13624Repository;
        this.acctFedBkupWthld13624Mapper = acctFedBkupWthld13624Mapper;
    }

    private AcctFedBkupWthld13624Id buildAcctFedBkupWthld13624Id(Long acctId, String fedBkupWthldCd) {
        AcctFedBkupWthld13624Id id = new AcctFedBkupWthld13624Id();
        id.setAcctId(acctId);
        id.setFedBkupWthldCd(fedBkupWthldCd);
        return id;
    }

    /**
     * {@code POST  /acct-fed-bkup-wthld-13624-s} : Create a new acctFedBkupWthld13624.
     *
     * @param acctFedBkupWthld13624DTO the acctFedBkupWthld13624DTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new acctFedBkupWthld13624DTO, or with status {@code 400 (Bad Request)} if the acctFedBkupWthld13624 has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("/acct-fed-bkup-wthld-13624-s")
    public ResponseEntity<AcctFedBkupWthld13624DTO> createAcctFedBkupWthld13624(
        @RequestBody AcctFedBkupWthld13624DTO acctFedBkupWthld13624DTO
    ) throws URISyntaxException {
        log.debug("REST request to save AcctFedBkupWthld13624 : {}", acctFedBkupWthld13624DTO);
        AcctFedBkupWthld13624Id id = acctFedBkupWthld13624Mapper.toEntity(acctFedBkupWthld13624DTO).getId();
        if (id == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (acctFedBkupWthld13624Service.findOne(id).isPresent()) {
            throw new BadRequestAlertException("This acctFedBkupWthld13624 already exists", ENTITY_NAME, "idexists");
        }
        AcctFedBkupWthld13624DTO result = acctFedBkupWthld13624Service.save(acctFedBkupWthld13624DTO);
        return ResponseEntity.created(new URI("/api/acct-fed-bkup-wthld-13624-s/" + result.getAcctId() + "/" + result.getFedBkupWthldCd()))
            .headers(
                HeaderUtil.createEntityCreationAlert(
                    applicationName,
                    true,
                    ENTITY_NAME,
                    "acctId=" + result.getAcctId() + ";" + "fedBkupWthldCd=" + result.getFedBkupWthldCd()
                )
            )
            .body(result);
    }

    /**
     * {@code PUT  /acct-fed-bkup-wthld-13624-s} : Updates an existing acctFedBkupWthld13624.
     *
     * @param acctFedBkupWthld13624DTO the acctFedBkupWthld13624DTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated acctFedBkupWthld13624DTO,
     * or with status {@code 400 (Bad Request)} if the acctFedBkupWthld13624DTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the acctFedBkupWthld13624DTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/acct-fed-bkup-wthld-13624-s/{acctId}/{fedBkupWthldCd}")
    public ResponseEntity<AcctFedBkupWthld13624DTO> updateAcctFedBkupWthld13624(
        @PathVariable Long acctId,
        @PathVariable String fedBkupWthldCd,
        @RequestBody AcctFedBkupWthld13624DTO acctFedBkupWthld13624DTO
    ) throws URISyntaxException {
        if (acctFedBkupWthld13624DTO.getAcctId() == null) {
            acctFedBkupWthld13624DTO.setAcctId(acctId);
        }
        if (acctFedBkupWthld13624DTO.getFedBkupWthldCd() == null) {
            acctFedBkupWthld13624DTO.setFedBkupWthldCd(fedBkupWthldCd);
        }
        final AcctFedBkupWthld13624Id id = buildAcctFedBkupWthld13624Id(acctId, fedBkupWthldCd);
        final AcctFedBkupWthld13624Id dtoId = buildAcctFedBkupWthld13624Id(
            acctFedBkupWthld13624DTO.getAcctId(),
            acctFedBkupWthld13624DTO.getFedBkupWthldCd()
        );
        log.debug("REST request to update AcctFedBkupWthld13624 : {}, {}", id, acctFedBkupWthld13624DTO);
        if (!Objects.equals(id, dtoId)) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }
        if (!acctFedBkupWthld13624Repository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }
        AcctFedBkupWthld13624DTO result = acctFedBkupWthld13624Service.save(acctFedBkupWthld13624DTO);
        return ResponseEntity.ok()
            .headers(
                HeaderUtil.createEntityUpdateAlert(
                    applicationName,
                    true,
                    ENTITY_NAME,
                    "acctId=" +
                    acctFedBkupWthld13624DTO.getAcctId() +
                    ";" +
                    "fedBkupWthldCd=" +
                    acctFedBkupWthld13624DTO.getFedBkupWthldCd()
                )
            )
            .body(result);
    }

    /**
     * {@code PATCH  /acct-fed-bkup-wthld-13624-s/:id} : Partial updates given fields of an existing acctFedBkupWthld13624, field will ignore if it is null
     *
     * @param acctFedBkupWthld13624DTO the acctFedBkupWthld13624DTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated acctFedBkupWthld13624DTO,
     * or with status {@code 400 (Bad Request)} if the acctFedBkupWthld13624DTO is not valid,
     * or with status {@code 404 (Not Found)} if the acctFedBkupWthld13624DTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the acctFedBkupWthld13624DTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/acct-fed-bkup-wthld-13624-s/{acctId}/{fedBkupWthldCd}", consumes = "application/merge-patch+json")
    public ResponseEntity<AcctFedBkupWthld13624DTO> partialUpdateAcctFedBkupWthld13624(
        @PathVariable Long acctId,
        @PathVariable String fedBkupWthldCd,
        @RequestBody AcctFedBkupWthld13624DTO acctFedBkupWthld13624DTO
    ) throws URISyntaxException {
        if (acctFedBkupWthld13624DTO.getAcctId() == null) {
            acctFedBkupWthld13624DTO.setAcctId(acctId);
        }
        if (acctFedBkupWthld13624DTO.getFedBkupWthldCd() == null) {
            acctFedBkupWthld13624DTO.setFedBkupWthldCd(fedBkupWthldCd);
        }
        final AcctFedBkupWthld13624Id id = buildAcctFedBkupWthld13624Id(acctId, fedBkupWthldCd);
        final AcctFedBkupWthld13624Id dtoId = buildAcctFedBkupWthld13624Id(
            acctFedBkupWthld13624DTO.getAcctId(),
            acctFedBkupWthld13624DTO.getFedBkupWthldCd()
        );
        log.debug("REST request to partial update AcctFedBkupWthld13624 partially : {}, {}", id, acctFedBkupWthld13624DTO);
        if (!Objects.equals(id, dtoId)) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!acctFedBkupWthld13624Repository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<AcctFedBkupWthld13624DTO> result = acctFedBkupWthld13624Service.partialUpdate(acctFedBkupWthld13624DTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(
                applicationName,
                true,
                ENTITY_NAME,
                "acctId=" + acctFedBkupWthld13624DTO.getAcctId() + ";" + "fedBkupWthldCd=" + acctFedBkupWthld13624DTO.getFedBkupWthldCd()
            )
        );
    }

    /**
     * {@code GET  /acct-fed-bkup-wthld-13624-s} : get all the acctFedBkupWthld13624s.
     *
     * @param pageable the pagination information.
     * @param eagerload flag to eager load entities from relationships (This is applicable for many-to-many).
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of acctFedBkupWthld13624s in body.
     */
    @GetMapping("/acct-fed-bkup-wthld-13624-s")
    public ResponseEntity<List<AcctFedBkupWthld13624DTO>> getAllAcctFedBkupWthld13624s(
        Pageable pageable,
        @RequestParam(required = false, defaultValue = "false") boolean eagerload
    ) {
        log.debug("REST request to get a page of AcctFedBkupWthld13624s");
        Page<AcctFedBkupWthld13624DTO> page;
        if (eagerload) {
            page = acctFedBkupWthld13624Service.findAllWithEagerRelationships(pageable);
        } else {
            page = acctFedBkupWthld13624Service.findAll(pageable);
        }
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /acct-fed-bkup-wthld-13624-s/:id} : get the "id" acctFedBkupWthld13624.
     *
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the acctFedBkupWthld13624DTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/acct-fed-bkup-wthld-13624-s/{acctId}/{fedBkupWthldCd}")
    public ResponseEntity<AcctFedBkupWthld13624DTO> getAcctFedBkupWthld13624(
        @PathVariable Long acctId,
        @PathVariable String fedBkupWthldCd
    ) {
        final AcctFedBkupWthld13624Id id = buildAcctFedBkupWthld13624Id(acctId, fedBkupWthldCd);
        log.debug("REST request to get AcctFedBkupWthld13624 : {}", id);

        Optional<AcctFedBkupWthld13624DTO> acctFedBkupWthld13624DTO = acctFedBkupWthld13624Service.findOne(id);
        return ResponseUtil.wrapOrNotFound(acctFedBkupWthld13624DTO);
    }

    /**
     * {@code DELETE  /acct-fed-bkup-wthld-13624-s/:id} : delete the "id" acctFedBkupWthld13624.
     *
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/acct-fed-bkup-wthld-13624-s/{acctId}/{fedBkupWthldCd}")
    public ResponseEntity<Void> deleteAcctFedBkupWthld13624(@PathVariable Long acctId, @PathVariable String fedBkupWthldCd) {
        final AcctFedBkupWthld13624Id id = buildAcctFedBkupWthld13624Id(acctId, fedBkupWthldCd);
        log.debug("REST request to delete AcctFedBkupWthld13624 : {}", id);
        acctFedBkupWthld13624Repository
            .findById(id)
            .ifPresent(entity -> {
                entity.setLgclDelDa(java.time.Instant.now());
                acctFedBkupWthld13624Repository.save(entity);
            });
        return ResponseEntity.noContent()
            .headers(
                HeaderUtil.createEntityDeletionAlert(
                    applicationName,
                    true,
                    ENTITY_NAME,
                    "acctId=" + id.getAcctId() + ";" + "fedBkupWthldCd=" + id.getFedBkupWthldCd()
                )
            )
            .build();
    }
}
