package com.dw.agentapp.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.dw.agentapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class FedBkupWthldCtry13622DTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(FedBkupWthldCtry13622DTO.class);
        FedBkupWthldCtry13622DTO fedBkupWthldCtry13622DTO1 = new FedBkupWthldCtry13622DTO();
        fedBkupWthldCtry13622DTO1.setFedBkupWthldCd("id1");
        fedBkupWthldCtry13622DTO1.setIsoCtryCd("id1");
        FedBkupWthldCtry13622DTO fedBkupWthldCtry13622DTO2 = new FedBkupWthldCtry13622DTO();
        assertThat(fedBkupWthldCtry13622DTO1).isNotEqualTo(fedBkupWthldCtry13622DTO2);
        fedBkupWthldCtry13622DTO2.setFedBkupWthldCd(fedBkupWthldCtry13622DTO1.getFedBkupWthldCd());
        fedBkupWthldCtry13622DTO2.setIsoCtryCd(fedBkupWthldCtry13622DTO1.getIsoCtryCd());
        assertThat(fedBkupWthldCtry13622DTO1).isEqualTo(fedBkupWthldCtry13622DTO2);
        FedBkupWthldCtry13622DTO fedBkupWthldCtry13622DTO3 = new FedBkupWthldCtry13622DTO();
        fedBkupWthldCtry13622DTO3.setFedBkupWthldCd("id3");
        fedBkupWthldCtry13622DTO3.setIsoCtryCd("id3");
        assertThat(fedBkupWthldCtry13622DTO1).isNotEqualTo(fedBkupWthldCtry13622DTO3);
        FedBkupWthldCtry13622DTO fedBkupWthldCtry13622DTO4 = new FedBkupWthldCtry13622DTO();
        fedBkupWthldCtry13622DTO4.setFedBkupWthldCd(null);
        fedBkupWthldCtry13622DTO4.setIsoCtryCd(null);
        assertThat(fedBkupWthldCtry13622DTO1).isNotEqualTo(fedBkupWthldCtry13622DTO4);
    }
}
