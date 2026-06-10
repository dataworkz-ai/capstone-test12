package com.dw.agentapp.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.dw.agentapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class AcctFedBkupWthld13624DTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(AcctFedBkupWthld13624DTO.class);
        AcctFedBkupWthld13624DTO acctFedBkupWthld13624DTO1 = new AcctFedBkupWthld13624DTO();
        acctFedBkupWthld13624DTO1.setAcctId(1L);
        acctFedBkupWthld13624DTO1.setFedBkupWthldCd("id1");
        AcctFedBkupWthld13624DTO acctFedBkupWthld13624DTO2 = new AcctFedBkupWthld13624DTO();
        assertThat(acctFedBkupWthld13624DTO1).isNotEqualTo(acctFedBkupWthld13624DTO2);
        acctFedBkupWthld13624DTO2.setAcctId(acctFedBkupWthld13624DTO1.getAcctId());
        acctFedBkupWthld13624DTO2.setFedBkupWthldCd(acctFedBkupWthld13624DTO1.getFedBkupWthldCd());
        assertThat(acctFedBkupWthld13624DTO1).isEqualTo(acctFedBkupWthld13624DTO2);
        AcctFedBkupWthld13624DTO acctFedBkupWthld13624DTO3 = new AcctFedBkupWthld13624DTO();
        acctFedBkupWthld13624DTO3.setAcctId(3L);
        acctFedBkupWthld13624DTO3.setFedBkupWthldCd("id3");
        assertThat(acctFedBkupWthld13624DTO1).isNotEqualTo(acctFedBkupWthld13624DTO3);
        AcctFedBkupWthld13624DTO acctFedBkupWthld13624DTO4 = new AcctFedBkupWthld13624DTO();
        acctFedBkupWthld13624DTO4.setAcctId(null);
        acctFedBkupWthld13624DTO4.setFedBkupWthldCd(null);
        assertThat(acctFedBkupWthld13624DTO1).isNotEqualTo(acctFedBkupWthld13624DTO4);
    }
}
