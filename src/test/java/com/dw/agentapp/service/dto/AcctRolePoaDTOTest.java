package com.dw.agentapp.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.dw.agentapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class AcctRolePoaDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(AcctRolePoaDTO.class);
        AcctRolePoaDTO acctRolePoaDTO1 = new AcctRolePoaDTO();
        acctRolePoaDTO1.setAcctId(1L);
        acctRolePoaDTO1.setOwnConId(1L);
        acctRolePoaDTO1.setPoaConId(1L);
        acctRolePoaDTO1.setRoleCd("id1");
        AcctRolePoaDTO acctRolePoaDTO2 = new AcctRolePoaDTO();
        assertThat(acctRolePoaDTO1).isNotEqualTo(acctRolePoaDTO2);
        acctRolePoaDTO2.setAcctId(acctRolePoaDTO1.getAcctId());
        acctRolePoaDTO2.setOwnConId(acctRolePoaDTO1.getOwnConId());
        acctRolePoaDTO2.setPoaConId(acctRolePoaDTO1.getPoaConId());
        acctRolePoaDTO2.setRoleCd(acctRolePoaDTO1.getRoleCd());
        assertThat(acctRolePoaDTO1).isEqualTo(acctRolePoaDTO2);
        AcctRolePoaDTO acctRolePoaDTO3 = new AcctRolePoaDTO();
        acctRolePoaDTO3.setAcctId(3L);
        acctRolePoaDTO3.setOwnConId(3L);
        acctRolePoaDTO3.setPoaConId(3L);
        acctRolePoaDTO3.setRoleCd("id3");
        assertThat(acctRolePoaDTO1).isNotEqualTo(acctRolePoaDTO3);
        AcctRolePoaDTO acctRolePoaDTO4 = new AcctRolePoaDTO();
        acctRolePoaDTO4.setAcctId(null);
        acctRolePoaDTO4.setOwnConId(null);
        acctRolePoaDTO4.setPoaConId(null);
        acctRolePoaDTO4.setRoleCd(null);
        assertThat(acctRolePoaDTO1).isNotEqualTo(acctRolePoaDTO4);
    }
}
