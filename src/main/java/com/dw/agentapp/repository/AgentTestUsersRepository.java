package com.dw.agentapp.repository;

import com.dw.agentapp.domain.AgentTestUsers;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data SQL repository for the AgentTestUsers entity.
 */
@SuppressWarnings("unused")
@Repository
public interface AgentTestUsersRepository extends JpaRepository<AgentTestUsers, Long> {}
