package com.dw.agentapp.domain;

import static org.assertj.core.api.Assertions.assertThat;

import com.dw.agentapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class AcctFedBkupWthld13624Test {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(AcctFedBkupWthld13624.class);
        AcctFedBkupWthld13624 acctFedBkupWthld136241 = new AcctFedBkupWthld13624();
        acctFedBkupWthld136241.setId(new AcctFedBkupWthld13624Id(1L, "id1"));
        AcctFedBkupWthld13624 acctFedBkupWthld136242 = new AcctFedBkupWthld13624();
        acctFedBkupWthld136242.setId(acctFedBkupWthld136241.getId());
        assertThat(acctFedBkupWthld136241).isEqualTo(acctFedBkupWthld136242);
        acctFedBkupWthld136242.setId(new AcctFedBkupWthld13624Id(2L, "id2"));
        assertThat(acctFedBkupWthld136241).isNotEqualTo(acctFedBkupWthld136242);
        acctFedBkupWthld136241.setId(null);
        assertThat(acctFedBkupWthld136241).isNotEqualTo(acctFedBkupWthld136242);
    }
}
