package com.dw.agentapp.repository;

import com.dw.agentapp.domain.AcctRoleFeatrChgHist;
import com.dw.agentapp.domain.AcctRoleFeatrChgHistId;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data SQL repository for the AcctRoleFeatrChgHist entity.
 */
@SuppressWarnings("unused")
@Repository
public interface AcctRoleFeatrChgHistRepository extends JpaRepository<AcctRoleFeatrChgHist, AcctRoleFeatrChgHistId> {}
