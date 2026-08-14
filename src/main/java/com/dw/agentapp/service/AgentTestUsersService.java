package com.dw.agentapp.service;

import com.dw.agentapp.domain.AgentTestUsers;
import com.dw.agentapp.repository.AgentTestUsersRepository;
import com.dw.agentapp.service.dto.AgentTestUsersDTO;
import com.dw.agentapp.service.mapper.AgentTestUsersMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link AgentTestUsers}.
 */
@Service
@Transactional
public class AgentTestUsersService {

    private final Logger log = LoggerFactory.getLogger(AgentTestUsersService.class);

    private final AgentTestUsersRepository agentTestUsersRepository;

    private final AgentTestUsersMapper agentTestUsersMapper;

    public AgentTestUsersService(AgentTestUsersRepository agentTestUsersRepository, AgentTestUsersMapper agentTestUsersMapper) {
        this.agentTestUsersRepository = agentTestUsersRepository;
        this.agentTestUsersMapper = agentTestUsersMapper;
    }

    /**
     * Save a agentTestUsers.
     *
     * @param agentTestUsersDTO the entity to save.
     * @return the persisted entity.
     */
    public AgentTestUsersDTO save(AgentTestUsersDTO agentTestUsersDTO) {
        log.debug("Request to save AgentTestUsers : {}", agentTestUsersDTO);
        AgentTestUsers agentTestUsers = agentTestUsersMapper.toEntity(agentTestUsersDTO);
        if (agentTestUsers.getId() != null && agentTestUsersRepository.existsById(agentTestUsers.getId())) {
            agentTestUsers = agentTestUsersRepository
                .findById(agentTestUsers.getId())
                .map(existing -> {
                    agentTestUsersMapper.partialUpdate(existing, agentTestUsersDTO);
                    return existing;
                })
                .orElse(agentTestUsers);
        }
        agentTestUsers = agentTestUsersRepository.save(agentTestUsers);
        return agentTestUsersMapper.toDto(agentTestUsers);
    }

    /**
     * Partially update a agentTestUsers.
     *
     * @param agentTestUsersDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<AgentTestUsersDTO> partialUpdate(AgentTestUsersDTO agentTestUsersDTO) {
        log.debug("Request to partially update AgentTestUsers : {}", agentTestUsersDTO);

        return agentTestUsersRepository
            .findById(agentTestUsersMapper.toEntity(agentTestUsersDTO).getId())
            .map(existingAgentTestUsers -> {
                agentTestUsersMapper.partialUpdate(existingAgentTestUsers, agentTestUsersDTO);
                return existingAgentTestUsers;
            })
            .map(agentTestUsersRepository::save)
            .map(agentTestUsersMapper::toDto);
    }

    /**
     * Get all the agentTestUsers.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<AgentTestUsersDTO> findAll(Pageable pageable) {
        log.debug("Request to get all AgentTestUsers");
        return agentTestUsersRepository.findAll(pageable).map(agentTestUsersMapper::toDto);
    }

    /**
     * Get one agentTestUsers by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<AgentTestUsersDTO> findOne(Long id) {
        log.debug("Request to get AgentTestUsers : {}", id);
        return agentTestUsersRepository.findById(id).map(agentTestUsersMapper::toDto);
    }

    /**
     * Delete the agentTestUsers by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        log.debug("Request to delete AgentTestUsers : {}", id);
        agentTestUsersRepository.deleteById(id);
    }
}
