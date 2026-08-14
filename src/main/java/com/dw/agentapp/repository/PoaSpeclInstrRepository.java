package com.dw.agentapp.repository;

import java.util.List;

import com.dw.agentapp.domain.PoaSpeclInstr;
import com.dw.agentapp.domain.PoaSpeclInstrId;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data SQL repository for the PoaSpeclInstr entity.
 */
@SuppressWarnings("unused")
@Repository
public interface PoaSpeclInstrRepository extends JpaRepository<PoaSpeclInstr, PoaSpeclInstrId> {
    List<PoaSpeclInstr> findById_AcctIdAndId_PoaConIdAndId_RoleCd(Long acctId, Long poaConId, String roleCd);
}
