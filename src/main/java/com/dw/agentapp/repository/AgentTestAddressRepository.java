package com.dw.agentapp.repository;

import com.dw.agentapp.domain.AgentTestAddress;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data SQL repository for the AgentTestAddress entity.
 */
@SuppressWarnings("unused")
@Repository
public interface AgentTestAddressRepository extends JpaRepository<AgentTestAddress, Long> {}
