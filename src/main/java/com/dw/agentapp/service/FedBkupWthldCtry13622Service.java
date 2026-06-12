package com.dw.agentapp.service;

import com.dw.agentapp.domain.FedBkupWthldCtry13622;
import com.dw.agentapp.domain.FedBkupWthldCtry13622Id;
import com.dw.agentapp.repository.FedBkupWthldCtry13622Repository;
import com.dw.agentapp.service.dto.FedBkupWthldCtry13622DTO;
import com.dw.agentapp.service.mapper.FedBkupWthldCtry13622Mapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link FedBkupWthldCtry13622}.
 */
@Service
@Transactional
public class FedBkupWthldCtry13622Service {

    private final Logger log = LoggerFactory.getLogger(FedBkupWthldCtry13622Service.class);

    private final FedBkupWthldCtry13622Repository fedBkupWthldCtry13622Repository;

    private final FedBkupWthldCtry13622Mapper fedBkupWthldCtry13622Mapper;

    public FedBkupWthldCtry13622Service(
        FedBkupWthldCtry13622Repository fedBkupWthldCtry13622Repository,
        FedBkupWthldCtry13622Mapper fedBkupWthldCtry13622Mapper
    ) {
        this.fedBkupWthldCtry13622Repository = fedBkupWthldCtry13622Repository;
        this.fedBkupWthldCtry13622Mapper = fedBkupWthldCtry13622Mapper;
    }

    /**
     * Save a fedBkupWthldCtry13622.
     *
     * @param fedBkupWthldCtry13622DTO the entity to save.
     * @return the persisted entity.
     */
    public FedBkupWthldCtry13622DTO save(FedBkupWthldCtry13622DTO fedBkupWthldCtry13622DTO) {
        log.debug("Request to save FedBkupWthldCtry13622 : {}", fedBkupWthldCtry13622DTO);
        FedBkupWthldCtry13622 fedBkupWthldCtry13622 = fedBkupWthldCtry13622Mapper.toEntity(fedBkupWthldCtry13622DTO);
        fedBkupWthldCtry13622 = fedBkupWthldCtry13622Repository.save(fedBkupWthldCtry13622);
        return fedBkupWthldCtry13622Mapper.toDto(fedBkupWthldCtry13622);
    }

    /**
     * Partially update a fedBkupWthldCtry13622.
     *
     * @param fedBkupWthldCtry13622DTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<FedBkupWthldCtry13622DTO> partialUpdate(FedBkupWthldCtry13622DTO fedBkupWthldCtry13622DTO) {
        log.debug("Request to partially update FedBkupWthldCtry13622 : {}", fedBkupWthldCtry13622DTO);

        return fedBkupWthldCtry13622Repository
            .findById(fedBkupWthldCtry13622Mapper.toEntity(fedBkupWthldCtry13622DTO).getId())
            .map(existingFedBkupWthldCtry13622 -> {
                fedBkupWthldCtry13622Mapper.partialUpdate(existingFedBkupWthldCtry13622, fedBkupWthldCtry13622DTO);
                return existingFedBkupWthldCtry13622;
            })
            .map(fedBkupWthldCtry13622Repository::save)
            .map(fedBkupWthldCtry13622Mapper::toDto);
    }

    /**
     * Get all the fedBkupWthldCtry13622s.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<FedBkupWthldCtry13622DTO> findAll(Pageable pageable) {
        log.debug("Request to get all FedBkupWthldCtry13622s");
        return fedBkupWthldCtry13622Repository.findAll(pageable).map(fedBkupWthldCtry13622Mapper::toDto);
    }

    /**
     * Get one fedBkupWthldCtry13622 by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<FedBkupWthldCtry13622DTO> findOne(FedBkupWthldCtry13622Id id) {
        log.debug("Request to get FedBkupWthldCtry13622 : {}", id);
        return fedBkupWthldCtry13622Repository.findById(id).map(fedBkupWthldCtry13622Mapper::toDto);
    }

    /**
     * Delete the fedBkupWthldCtry13622 by id.
     *
     * @param id the id of the entity.
     */
    public void delete(FedBkupWthldCtry13622Id id) {
        log.debug("Request to delete FedBkupWthldCtry13622 : {}", id);
        fedBkupWthldCtry13622Repository.deleteById(id);
    }
}
