package com.dw.agentapp.repository;

import java.util.List;

import com.dw.agentapp.domain.AcctRolePoa;
import com.dw.agentapp.domain.AcctRolePoaId;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data SQL repository for the AcctRolePoa entity.
 */
@SuppressWarnings("unused")
@Repository
public interface AcctRolePoaRepository extends JpaRepository<AcctRolePoa, AcctRolePoaId> {
    List<AcctRolePoa> findById_AcctIdAndId_PoaConIdAndId_RoleCd(Long acctId, Long poaConId, String roleCd);
}
