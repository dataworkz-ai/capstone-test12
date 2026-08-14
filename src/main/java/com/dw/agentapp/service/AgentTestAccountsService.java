package com.dw.agentapp.service;

import com.dw.agentapp.domain.AgentTestAccounts;
import com.dw.agentapp.repository.AgentTestAccountsRepository;
import com.dw.agentapp.service.dto.AgentTestAccountsDTO;
import com.dw.agentapp.service.mapper.AgentTestAccountsMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link AgentTestAccounts}.
 */
@Service
@Transactional
public class AgentTestAccountsService {

    private final Logger log = LoggerFactory.getLogger(AgentTestAccountsService.class);

    private final AgentTestAccountsRepository agentTestAccountsRepository;

    private final AgentTestAccountsMapper agentTestAccountsMapper;

    public AgentTestAccountsService(
        AgentTestAccountsRepository agentTestAccountsRepository,
        AgentTestAccountsMapper agentTestAccountsMapper
    ) {
        this.agentTestAccountsRepository = agentTestAccountsRepository;
        this.agentTestAccountsMapper = agentTestAccountsMapper;
    }

    /**
     * Save a agentTestAccounts.
     *
     * @param agentTestAccountsDTO the entity to save.
     * @return the persisted entity.
     */
    public AgentTestAccountsDTO save(AgentTestAccountsDTO agentTestAccountsDTO) {
        log.debug("Request to save AgentTestAccounts : {}", agentTestAccountsDTO);
        AgentTestAccounts agentTestAccounts = agentTestAccountsMapper.toEntity(agentTestAccountsDTO);
        if (agentTestAccounts.getId() != null && agentTestAccountsRepository.existsById(agentTestAccounts.getId())) {
            agentTestAccounts = agentTestAccountsRepository
                .findById(agentTestAccounts.getId())
                .map(existing -> {
                    agentTestAccountsMapper.partialUpdate(existing, agentTestAccountsDTO);
                    return existing;
                })
                .orElse(agentTestAccounts);
        }
        agentTestAccounts = agentTestAccountsRepository.save(agentTestAccounts);
        return agentTestAccountsMapper.toDto(agentTestAccounts);
    }

    /**
     * Partially update a agentTestAccounts.
     *
     * @param agentTestAccountsDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<AgentTestAccountsDTO> partialUpdate(AgentTestAccountsDTO agentTestAccountsDTO) {
        log.debug("Request to partially update AgentTestAccounts : {}", agentTestAccountsDTO);

        return agentTestAccountsRepository
            .findById(agentTestAccountsMapper.toEntity(agentTestAccountsDTO).getId())
            .map(existingAgentTestAccounts -> {
                agentTestAccountsMapper.partialUpdate(existingAgentTestAccounts, agentTestAccountsDTO);
                return existingAgentTestAccounts;
            })
            .map(agentTestAccountsRepository::save)
            .map(agentTestAccountsMapper::toDto);
    }

    /**
     * Get all the agentTestAccounts.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<AgentTestAccountsDTO> findAll(Pageable pageable) {
        log.debug("Request to get all AgentTestAccounts");
        return agentTestAccountsRepository.findAll(pageable).map(agentTestAccountsMapper::toDto);
    }

    /**
     * Get one agentTestAccounts by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<AgentTestAccountsDTO> findOne(Long id) {
        log.debug("Request to get AgentTestAccounts : {}", id);
        return agentTestAccountsRepository.findById(id).map(agentTestAccountsMapper::toDto);
    }

    /**
     * Delete the agentTestAccounts by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        log.debug("Request to delete AgentTestAccounts : {}", id);
        agentTestAccountsRepository.deleteById(id);
    }
}
