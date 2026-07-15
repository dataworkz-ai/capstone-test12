package com.dw.agentapp.domain;

import static org.assertj.core.api.Assertions.assertThat;

import com.dw.agentapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class AcctRoleFeatrChgHistTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(AcctRoleFeatrChgHist.class);
        AcctRoleFeatrChgHist acctRoleFeatrChgHist1 = new AcctRoleFeatrChgHist();
        acctRoleFeatrChgHist1.setId(new AcctRoleFeatrChgHistId(1L, 1L, "id1", 1L));
        AcctRoleFeatrChgHist acctRoleFeatrChgHist2 = new AcctRoleFeatrChgHist();
        acctRoleFeatrChgHist2.setId(acctRoleFeatrChgHist1.getId());
        assertThat(acctRoleFeatrChgHist1).isEqualTo(acctRoleFeatrChgHist2);
        acctRoleFeatrChgHist2.setId(new AcctRoleFeatrChgHistId(2L, 2L, "id2", 2L));
        assertThat(acctRoleFeatrChgHist1).isNotEqualTo(acctRoleFeatrChgHist2);
        acctRoleFeatrChgHist1.setId(null);
        assertThat(acctRoleFeatrChgHist1).isNotEqualTo(acctRoleFeatrChgHist2);
    }
}
