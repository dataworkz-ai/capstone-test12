package com.dw.agentapp.repository;

import com.dw.agentapp.domain.AgentTestAccounts;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data SQL repository for the AgentTestAccounts entity.
 */
@SuppressWarnings("unused")
@Repository
public interface AgentTestAccountsRepository extends JpaRepository<AgentTestAccounts, Long> {}
