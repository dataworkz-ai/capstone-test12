package com.dw.agentapp.repository;

import com.dw.agentapp.domain.AgentTestUser;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data SQL repository for the AgentTestUser entity.
 */
@SuppressWarnings("unused")
@Repository
public interface AgentTestUserRepository extends JpaRepository<AgentTestUser, Long> {}
