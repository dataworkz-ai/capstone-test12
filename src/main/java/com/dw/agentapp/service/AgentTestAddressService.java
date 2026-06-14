package com.dw.agentapp.service;

import com.dw.agentapp.domain.AgentTestAddress;
import com.dw.agentapp.repository.AgentTestAddressRepository;
import com.dw.agentapp.service.dto.AgentTestAddressDTO;
import com.dw.agentapp.service.mapper.AgentTestAddressMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link AgentTestAddress}.
 */
@Service
@Transactional
public class AgentTestAddressService {

    private final Logger log = LoggerFactory.getLogger(AgentTestAddressService.class);

    private final AgentTestAddressRepository agentTestAddressRepository;

    private final AgentTestAddressMapper agentTestAddressMapper;

    public AgentTestAddressService(AgentTestAddressRepository agentTestAddressRepository, AgentTestAddressMapper agentTestAddressMapper) {
        this.agentTestAddressRepository = agentTestAddressRepository;
        this.agentTestAddressMapper = agentTestAddressMapper;
    }

    /**
     * Save a agentTestAddress.
     *
     * @param agentTestAddressDTO the entity to save.
     * @return the persisted entity.
     */
    public AgentTestAddressDTO save(AgentTestAddressDTO agentTestAddressDTO) {
        log.debug("Request to save AgentTestAddress : {}", agentTestAddressDTO);
        AgentTestAddress agentTestAddress = agentTestAddressMapper.toEntity(agentTestAddressDTO);
        if (agentTestAddress.getId() != null && agentTestAddressRepository.existsById(agentTestAddress.getId())) {
            agentTestAddress = agentTestAddressRepository
                .findById(agentTestAddress.getId())
                .map(existing -> {
                    agentTestAddressMapper.partialUpdate(existing, agentTestAddressDTO);
                    return existing;
                })
                .orElse(agentTestAddress);
        }
        agentTestAddress = agentTestAddressRepository.save(agentTestAddress);
        return agentTestAddressMapper.toDto(agentTestAddress);
    }

    /**
     * Partially update a agentTestAddress.
     *
     * @param agentTestAddressDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<AgentTestAddressDTO> partialUpdate(AgentTestAddressDTO agentTestAddressDTO) {
        log.debug("Request to partially update AgentTestAddress : {}", agentTestAddressDTO);

        return agentTestAddressRepository
            .findById(agentTestAddressMapper.toEntity(agentTestAddressDTO).getId())
            .map(existingAgentTestAddress -> {
                agentTestAddressMapper.partialUpdate(existingAgentTestAddress, agentTestAddressDTO);
                return existingAgentTestAddress;
            })
            .map(agentTestAddressRepository::save)
            .map(agentTestAddressMapper::toDto);
    }

    /**
     * Get all the agentTestAddresses.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<AgentTestAddressDTO> findAll(Pageable pageable) {
        log.debug("Request to get all AgentTestAddresses");
        return agentTestAddressRepository.findAll(pageable).map(agentTestAddressMapper::toDto);
    }

    /**
     * Get one agentTestAddress by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<AgentTestAddressDTO> findOne(Long id) {
        log.debug("Request to get AgentTestAddress : {}", id);
        return agentTestAddressRepository.findById(id).map(agentTestAddressMapper::toDto);
    }

    /**
     * Delete the agentTestAddress by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        log.debug("Request to delete AgentTestAddress : {}", id);
        agentTestAddressRepository.deleteById(id);
    }
}
