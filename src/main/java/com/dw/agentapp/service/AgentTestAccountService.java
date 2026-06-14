package com.dw.agentapp.service;

import com.dw.agentapp.domain.AgentTestAccount;
import com.dw.agentapp.repository.AgentTestAccountRepository;
import com.dw.agentapp.service.dto.AgentTestAccountDTO;
import com.dw.agentapp.service.mapper.AgentTestAccountMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link AgentTestAccount}.
 */
@Service
@Transactional
public class AgentTestAccountService {

    private final Logger log = LoggerFactory.getLogger(AgentTestAccountService.class);

    private final AgentTestAccountRepository agentTestAccountRepository;

    private final AgentTestAccountMapper agentTestAccountMapper;

    public AgentTestAccountService(AgentTestAccountRepository agentTestAccountRepository, AgentTestAccountMapper agentTestAccountMapper) {
        this.agentTestAccountRepository = agentTestAccountRepository;
        this.agentTestAccountMapper = agentTestAccountMapper;
    }

    /**
     * Save a agentTestAccount.
     *
     * @param agentTestAccountDTO the entity to save.
     * @return the persisted entity.
     */
    public AgentTestAccountDTO save(AgentTestAccountDTO agentTestAccountDTO) {
        log.debug("Request to save AgentTestAccount : {}", agentTestAccountDTO);
        AgentTestAccount agentTestAccount = agentTestAccountMapper.toEntity(agentTestAccountDTO);
        if (agentTestAccount.getId() != null && agentTestAccountRepository.existsById(agentTestAccount.getId())) {
            agentTestAccount = agentTestAccountRepository
                .findById(agentTestAccount.getId())
                .map(existing -> {
                    agentTestAccountMapper.partialUpdate(existing, agentTestAccountDTO);
                    return existing;
                })
                .orElse(agentTestAccount);
        }
        agentTestAccount = agentTestAccountRepository.save(agentTestAccount);
        return agentTestAccountMapper.toDto(agentTestAccount);
    }

    /**
     * Partially update a agentTestAccount.
     *
     * @param agentTestAccountDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<AgentTestAccountDTO> partialUpdate(AgentTestAccountDTO agentTestAccountDTO) {
        log.debug("Request to partially update AgentTestAccount : {}", agentTestAccountDTO);

        return agentTestAccountRepository
            .findById(agentTestAccountMapper.toEntity(agentTestAccountDTO).getId())
            .map(existingAgentTestAccount -> {
                agentTestAccountMapper.partialUpdate(existingAgentTestAccount, agentTestAccountDTO);
                return existingAgentTestAccount;
            })
            .map(agentTestAccountRepository::save)
            .map(agentTestAccountMapper::toDto);
    }

    /**
     * Get all the agentTestAccounts.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<AgentTestAccountDTO> findAll(Pageable pageable) {
        log.debug("Request to get all AgentTestAccounts");
        return agentTestAccountRepository.findAll(pageable).map(agentTestAccountMapper::toDto);
    }

    /**
     * Get one agentTestAccount by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<AgentTestAccountDTO> findOne(Long id) {
        log.debug("Request to get AgentTestAccount : {}", id);
        return agentTestAccountRepository.findById(id).map(agentTestAccountMapper::toDto);
    }

    /**
     * Delete the agentTestAccount by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        log.debug("Request to delete AgentTestAccount : {}", id);
        agentTestAccountRepository.deleteById(id);
    }
}
