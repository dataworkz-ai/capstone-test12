package com.dw.agentapp.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.dw.agentapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class AcctRoleFeatrChgHistDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(AcctRoleFeatrChgHistDTO.class);
        AcctRoleFeatrChgHistDTO acctRoleFeatrChgHistDTO1 = new AcctRoleFeatrChgHistDTO();
        acctRoleFeatrChgHistDTO1.setAcctId(1L);
        acctRoleFeatrChgHistDTO1.setRoleConId(1L);
        acctRoleFeatrChgHistDTO1.setAcctRoleCd("id1");
        acctRoleFeatrChgHistDTO1.setChgSerNo(1L);
        AcctRoleFeatrChgHistDTO acctRoleFeatrChgHistDTO2 = new AcctRoleFeatrChgHistDTO();
        assertThat(acctRoleFeatrChgHistDTO1).isNotEqualTo(acctRoleFeatrChgHistDTO2);
        acctRoleFeatrChgHistDTO2.setAcctId(acctRoleFeatrChgHistDTO1.getAcctId());
        acctRoleFeatrChgHistDTO2.setRoleConId(acctRoleFeatrChgHistDTO1.getRoleConId());
        acctRoleFeatrChgHistDTO2.setAcctRoleCd(acctRoleFeatrChgHistDTO1.getAcctRoleCd());
        acctRoleFeatrChgHistDTO2.setChgSerNo(acctRoleFeatrChgHistDTO1.getChgSerNo());
        assertThat(acctRoleFeatrChgHistDTO1).isEqualTo(acctRoleFeatrChgHistDTO2);
        AcctRoleFeatrChgHistDTO acctRoleFeatrChgHistDTO3 = new AcctRoleFeatrChgHistDTO();
        acctRoleFeatrChgHistDTO3.setAcctId(3L);
        acctRoleFeatrChgHistDTO3.setRoleConId(3L);
        acctRoleFeatrChgHistDTO3.setAcctRoleCd("id3");
        acctRoleFeatrChgHistDTO3.setChgSerNo(3L);
        assertThat(acctRoleFeatrChgHistDTO1).isNotEqualTo(acctRoleFeatrChgHistDTO3);
        AcctRoleFeatrChgHistDTO acctRoleFeatrChgHistDTO4 = new AcctRoleFeatrChgHistDTO();
        acctRoleFeatrChgHistDTO4.setAcctId(null);
        acctRoleFeatrChgHistDTO4.setRoleConId(null);
        acctRoleFeatrChgHistDTO4.setAcctRoleCd(null);
        acctRoleFeatrChgHistDTO4.setChgSerNo(null);
        assertThat(acctRoleFeatrChgHistDTO1).isNotEqualTo(acctRoleFeatrChgHistDTO4);
    }
}
