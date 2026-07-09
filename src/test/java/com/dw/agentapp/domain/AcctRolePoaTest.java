package com.dw.agentapp.domain;

import static org.assertj.core.api.Assertions.assertThat;

import com.dw.agentapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class AcctRolePoaTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(AcctRolePoa.class);
        AcctRolePoa acctRolePoa1 = new AcctRolePoa();
        acctRolePoa1.setId(new AcctRolePoaId(1L, 1L, 1L, "id1"));
        AcctRolePoa acctRolePoa2 = new AcctRolePoa();
        acctRolePoa2.setId(acctRolePoa1.getId());
        assertThat(acctRolePoa1).isEqualTo(acctRolePoa2);
        acctRolePoa2.setId(new AcctRolePoaId(2L, 2L, 2L, "id2"));
        assertThat(acctRolePoa1).isNotEqualTo(acctRolePoa2);
        acctRolePoa1.setId(null);
        assertThat(acctRolePoa1).isNotEqualTo(acctRolePoa2);
    }
}
