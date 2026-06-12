package com.dw.agentapp.web.rest;

import com.dw.agentapp.domain.FedBkupWthldCtry13622Id;
import com.dw.agentapp.domain.FedBkupWthldCtry13622Id;
import com.dw.agentapp.repository.FedBkupWthldCtry13622Repository;
import com.dw.agentapp.service.FedBkupWthldCtry13622Service;
import com.dw.agentapp.service.dto.FedBkupWthldCtry13622DTO;
import com.dw.agentapp.service.mapper.FedBkupWthldCtry13622Mapper;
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
 * REST controller for managing {@link com.dw.agentapp.domain.FedBkupWthldCtry13622}.
 */
@RestController
@RequestMapping("/api")
public class FedBkupWthldCtry13622Resource {

    private final Logger log = LoggerFactory.getLogger(FedBkupWthldCtry13622Resource.class);

    private static final String ENTITY_NAME = "fedBkupWthldCtry13622";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final FedBkupWthldCtry13622Service fedBkupWthldCtry13622Service;

    private final FedBkupWthldCtry13622Repository fedBkupWthldCtry13622Repository;

    private final FedBkupWthldCtry13622Mapper fedBkupWthldCtry13622Mapper;

    public FedBkupWthldCtry13622Resource(
        FedBkupWthldCtry13622Service fedBkupWthldCtry13622Service,
        FedBkupWthldCtry13622Repository fedBkupWthldCtry13622Repository,
        FedBkupWthldCtry13622Mapper fedBkupWthldCtry13622Mapper
    ) {
        this.fedBkupWthldCtry13622Service = fedBkupWthldCtry13622Service;
        this.fedBkupWthldCtry13622Repository = fedBkupWthldCtry13622Repository;
        this.fedBkupWthldCtry13622Mapper = fedBkupWthldCtry13622Mapper;
    }

    private FedBkupWthldCtry13622Id buildFedBkupWthldCtry13622Id(String fedBkupWthldCd, String isoCtryCd) {
        FedBkupWthldCtry13622Id id = new FedBkupWthldCtry13622Id();
        id.setFedBkupWthldCd(fedBkupWthldCd);
        id.setIsoCtryCd(isoCtryCd);
        return id;
    }

    /**
     * {@code POST  /fed-bkup-wthld-ctry-13622-s} : Create a new fedBkupWthldCtry13622.
     *
     * @param fedBkupWthldCtry13622DTO the fedBkupWthldCtry13622DTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new fedBkupWthldCtry13622DTO, or with status {@code 400 (Bad Request)} if the fedBkupWthldCtry13622 has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("/fed-bkup-wthld-ctry-13622-s")
    public ResponseEntity<FedBkupWthldCtry13622DTO> createFedBkupWthldCtry13622(
        @RequestBody FedBkupWthldCtry13622DTO fedBkupWthldCtry13622DTO
    ) throws URISyntaxException {
        log.debug("REST request to save FedBkupWthldCtry13622 : {}", fedBkupWthldCtry13622DTO);
        FedBkupWthldCtry13622Id id = fedBkupWthldCtry13622Mapper.toEntity(fedBkupWthldCtry13622DTO).getId();
        if (id == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (fedBkupWthldCtry13622Service.findOne(id).isPresent()) {
            throw new BadRequestAlertException("This fedBkupWthldCtry13622 already exists", ENTITY_NAME, "idexists");
        }
        FedBkupWthldCtry13622DTO result = fedBkupWthldCtry13622Service.save(fedBkupWthldCtry13622DTO);
        return ResponseEntity.created(
            new URI("/api/fed-bkup-wthld-ctry-13622-s/" + result.getFedBkupWthldCd() + "/" + result.getIsoCtryCd())
        )
            .headers(
                HeaderUtil.createEntityCreationAlert(
                    applicationName,
                    true,
                    ENTITY_NAME,
                    "fedBkupWthldCd=" + result.getFedBkupWthldCd() + ";" + "isoCtryCd=" + result.getIsoCtryCd()
                )
            )
            .body(result);
    }

    /**
     * {@code PUT  /fed-bkup-wthld-ctry-13622-s} : Updates an existing fedBkupWthldCtry13622.
     *
     * @param fedBkupWthldCtry13622DTO the fedBkupWthldCtry13622DTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated fedBkupWthldCtry13622DTO,
     * or with status {@code 400 (Bad Request)} if the fedBkupWthldCtry13622DTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the fedBkupWthldCtry13622DTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/fed-bkup-wthld-ctry-13622-s/{fedBkupWthldCd}/{isoCtryCd}")
    public ResponseEntity<FedBkupWthldCtry13622DTO> updateFedBkupWthldCtry13622(
        @PathVariable String fedBkupWthldCd,
        @PathVariable String isoCtryCd,
        @RequestBody FedBkupWthldCtry13622DTO fedBkupWthldCtry13622DTO
    ) throws URISyntaxException {
        if (fedBkupWthldCtry13622DTO.getFedBkupWthldCd() == null) {
            fedBkupWthldCtry13622DTO.setFedBkupWthldCd(fedBkupWthldCd);
        }
        if (fedBkupWthldCtry13622DTO.getIsoCtryCd() == null) {
            fedBkupWthldCtry13622DTO.setIsoCtryCd(isoCtryCd);
        }
        final FedBkupWthldCtry13622Id id = buildFedBkupWthldCtry13622Id(fedBkupWthldCd, isoCtryCd);
        final FedBkupWthldCtry13622Id dtoId = buildFedBkupWthldCtry13622Id(
            fedBkupWthldCtry13622DTO.getFedBkupWthldCd(),
            fedBkupWthldCtry13622DTO.getIsoCtryCd()
        );
        log.debug("REST request to update FedBkupWthldCtry13622 : {}, {}", id, fedBkupWthldCtry13622DTO);
        if (!Objects.equals(id, dtoId)) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }
        if (!fedBkupWthldCtry13622Repository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }
        FedBkupWthldCtry13622DTO result = fedBkupWthldCtry13622Service.save(fedBkupWthldCtry13622DTO);
        return ResponseEntity.ok()
            .headers(
                HeaderUtil.createEntityUpdateAlert(
                    applicationName,
                    true,
                    ENTITY_NAME,
                    "fedBkupWthldCd=" +
                    fedBkupWthldCtry13622DTO.getFedBkupWthldCd() +
                    ";" +
                    "isoCtryCd=" +
                    fedBkupWthldCtry13622DTO.getIsoCtryCd()
                )
            )
            .body(result);
    }

    /**
     * {@code PATCH  /fed-bkup-wthld-ctry-13622-s/:id} : Partial updates given fields of an existing fedBkupWthldCtry13622, field will ignore if it is null
     *
     * @param fedBkupWthldCtry13622DTO the fedBkupWthldCtry13622DTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated fedBkupWthldCtry13622DTO,
     * or with status {@code 400 (Bad Request)} if the fedBkupWthldCtry13622DTO is not valid,
     * or with status {@code 404 (Not Found)} if the fedBkupWthldCtry13622DTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the fedBkupWthldCtry13622DTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/fed-bkup-wthld-ctry-13622-s/{fedBkupWthldCd}/{isoCtryCd}", consumes = "application/merge-patch+json")
    public ResponseEntity<FedBkupWthldCtry13622DTO> partialUpdateFedBkupWthldCtry13622(
        @PathVariable String fedBkupWthldCd,
        @PathVariable String isoCtryCd,
        @RequestBody FedBkupWthldCtry13622DTO fedBkupWthldCtry13622DTO
    ) throws URISyntaxException {
        if (fedBkupWthldCtry13622DTO.getFedBkupWthldCd() == null) {
            fedBkupWthldCtry13622DTO.setFedBkupWthldCd(fedBkupWthldCd);
        }
        if (fedBkupWthldCtry13622DTO.getIsoCtryCd() == null) {
            fedBkupWthldCtry13622DTO.setIsoCtryCd(isoCtryCd);
        }
        final FedBkupWthldCtry13622Id id = buildFedBkupWthldCtry13622Id(fedBkupWthldCd, isoCtryCd);
        final FedBkupWthldCtry13622Id dtoId = buildFedBkupWthldCtry13622Id(
            fedBkupWthldCtry13622DTO.getFedBkupWthldCd(),
            fedBkupWthldCtry13622DTO.getIsoCtryCd()
        );
        log.debug("REST request to partial update FedBkupWthldCtry13622 partially : {}, {}", id, fedBkupWthldCtry13622DTO);
        if (!Objects.equals(id, dtoId)) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!fedBkupWthldCtry13622Repository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<FedBkupWthldCtry13622DTO> result = fedBkupWthldCtry13622Service.partialUpdate(fedBkupWthldCtry13622DTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(
                applicationName,
                true,
                ENTITY_NAME,
                "fedBkupWthldCd=" +
                fedBkupWthldCtry13622DTO.getFedBkupWthldCd() +
                ";" +
                "isoCtryCd=" +
                fedBkupWthldCtry13622DTO.getIsoCtryCd()
            )
        );
    }

    /**
     * {@code GET  /fed-bkup-wthld-ctry-13622-s} : get all the fedBkupWthldCtry13622s.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of fedBkupWthldCtry13622s in body.
     */
    @GetMapping("/fed-bkup-wthld-ctry-13622-s")
    public ResponseEntity<List<FedBkupWthldCtry13622DTO>> getAllFedBkupWthldCtry13622s(Pageable pageable) {
        log.debug("REST request to get a page of FedBkupWthldCtry13622s");
        Page<FedBkupWthldCtry13622DTO> page = fedBkupWthldCtry13622Service.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /fed-bkup-wthld-ctry-13622-s/:id} : get the "id" fedBkupWthldCtry13622.
     *
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the fedBkupWthldCtry13622DTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/fed-bkup-wthld-ctry-13622-s/{fedBkupWthldCd}/{isoCtryCd}")
    public ResponseEntity<FedBkupWthldCtry13622DTO> getFedBkupWthldCtry13622(
        @PathVariable String fedBkupWthldCd,
        @PathVariable String isoCtryCd
    ) {
        final FedBkupWthldCtry13622Id id = buildFedBkupWthldCtry13622Id(fedBkupWthldCd, isoCtryCd);
        log.debug("REST request to get FedBkupWthldCtry13622 : {}", id);

        Optional<FedBkupWthldCtry13622DTO> fedBkupWthldCtry13622DTO = fedBkupWthldCtry13622Service.findOne(id);
        return ResponseUtil.wrapOrNotFound(fedBkupWthldCtry13622DTO);
    }

    /**
     * {@code DELETE  /fed-bkup-wthld-ctry-13622-s/:id} : delete the "id" fedBkupWthldCtry13622.
     *
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/fed-bkup-wthld-ctry-13622-s/{fedBkupWthldCd}/{isoCtryCd}")
    public ResponseEntity<Void> deleteFedBkupWthldCtry13622(@PathVariable String fedBkupWthldCd, @PathVariable String isoCtryCd) {
        final FedBkupWthldCtry13622Id id = buildFedBkupWthldCtry13622Id(fedBkupWthldCd, isoCtryCd);
        log.debug("REST request to delete FedBkupWthldCtry13622 : {}", id);
        fedBkupWthldCtry13622Service.delete(id);
        return ResponseEntity.noContent()
            .headers(
                HeaderUtil.createEntityDeletionAlert(
                    applicationName,
                    true,
                    ENTITY_NAME,
                    "fedBkupWthldCd=" + id.getFedBkupWthldCd() + ";" + "isoCtryCd=" + id.getIsoCtryCd()
                )
            )
            .build();
    }
}
