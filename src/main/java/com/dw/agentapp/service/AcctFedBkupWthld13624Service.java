package com.dw.agentapp.service;

import com.dw.agentapp.domain.AcctFedBkupWthld13624;
import com.dw.agentapp.domain.AcctFedBkupWthld13624Id;
import com.dw.agentapp.repository.AcctFedBkupWthld13624Repository;
import com.dw.agentapp.service.dto.AcctFedBkupWthld13624DTO;
import com.dw.agentapp.service.mapper.AcctFedBkupWthld13624Mapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link AcctFedBkupWthld13624}.
 */
@Service
@Transactional
public class AcctFedBkupWthld13624Service {

    private final Logger log = LoggerFactory.getLogger(AcctFedBkupWthld13624Service.class);

    private final AcctFedBkupWthld13624Repository acctFedBkupWthld13624Repository;

    private final AcctFedBkupWthld13624Mapper acctFedBkupWthld13624Mapper;

    public AcctFedBkupWthld13624Service(
        AcctFedBkupWthld13624Repository acctFedBkupWthld13624Repository,
        AcctFedBkupWthld13624Mapper acctFedBkupWthld13624Mapper
    ) {
        this.acctFedBkupWthld13624Repository = acctFedBkupWthld13624Repository;
        this.acctFedBkupWthld13624Mapper = acctFedBkupWthld13624Mapper;
    }

    /**
     * Save a acctFedBkupWthld13624.
     *
     * @param acctFedBkupWthld13624DTO the entity to save.
     * @return the persisted entity.
     */
    public AcctFedBkupWthld13624DTO save(AcctFedBkupWthld13624DTO acctFedBkupWthld13624DTO) {
        log.debug("Request to save AcctFedBkupWthld13624 : {}", acctFedBkupWthld13624DTO);
        AcctFedBkupWthld13624 acctFedBkupWthld13624 = acctFedBkupWthld13624Mapper.toEntity(acctFedBkupWthld13624DTO);
        acctFedBkupWthld13624 = acctFedBkupWthld13624Repository.save(acctFedBkupWthld13624);
        return acctFedBkupWthld13624Mapper.toDto(acctFedBkupWthld13624);
    }

    /**
     * Partially update a acctFedBkupWthld13624.
     *
     * @param acctFedBkupWthld13624DTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<AcctFedBkupWthld13624DTO> partialUpdate(AcctFedBkupWthld13624DTO acctFedBkupWthld13624DTO) {
        log.debug("Request to partially update AcctFedBkupWthld13624 : {}", acctFedBkupWthld13624DTO);

        return acctFedBkupWthld13624Repository
            .findById(acctFedBkupWthld13624Mapper.toEntity(acctFedBkupWthld13624DTO).getId())
            .map(existingAcctFedBkupWthld13624 -> {
                acctFedBkupWthld13624Mapper.partialUpdate(existingAcctFedBkupWthld13624, acctFedBkupWthld13624DTO);
                return existingAcctFedBkupWthld13624;
            })
            .map(acctFedBkupWthld13624Repository::save)
            .map(acctFedBkupWthld13624Mapper::toDto);
    }

    /**
     * Get all the acctFedBkupWthld13624s.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<AcctFedBkupWthld13624DTO> findAll(Pageable pageable) {
        log.debug("Request to get all AcctFedBkupWthld13624s");
        return acctFedBkupWthld13624Repository.findAll(pageable).map(acctFedBkupWthld13624Mapper::toDto);
    }

    /**
     * Get all the acctFedBkupWthld13624s with eager load of many-to-many relationships.
     *
     * @return the list of entities.
     */
    public Page<AcctFedBkupWthld13624DTO> findAllWithEagerRelationships(Pageable pageable) {
        return acctFedBkupWthld13624Repository.findAllWithEagerRelationships(pageable).map(acctFedBkupWthld13624Mapper::toDto);
    }

    /**
     * Get one acctFedBkupWthld13624 by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<AcctFedBkupWthld13624DTO> findOne(AcctFedBkupWthld13624Id id) {
        log.debug("Request to get AcctFedBkupWthld13624 : {}", id);
        return acctFedBkupWthld13624Repository.findOneWithEagerRelationships(id).map(acctFedBkupWthld13624Mapper::toDto);
    }

    /**
     * Delete the acctFedBkupWthld13624 by id.
     *
     * @param id the id of the entity.
     */
    public void delete(AcctFedBkupWthld13624Id id) {
        log.debug("Request to delete AcctFedBkupWthld13624 : {}", id);
        acctFedBkupWthld13624Repository.deleteById(id);
    }
}
