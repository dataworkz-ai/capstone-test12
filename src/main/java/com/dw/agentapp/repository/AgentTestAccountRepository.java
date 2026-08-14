package com.dw.agentapp.repository;

import com.dw.agentapp.domain.AgentTestAccount;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data SQL repository for the AgentTestAccount entity.
 */
@SuppressWarnings("unused")
@Repository
public interface AgentTestAccountRepository extends JpaRepository<AgentTestAccount, Long> {}
