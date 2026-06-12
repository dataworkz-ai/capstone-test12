package com.dw.agentapp.domain;

import static org.assertj.core.api.Assertions.assertThat;

import com.dw.agentapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class FedBkupWthldCtry13622Test {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(FedBkupWthldCtry13622.class);
        FedBkupWthldCtry13622 fedBkupWthldCtry136221 = new FedBkupWthldCtry13622();
        fedBkupWthldCtry136221.setId(new FedBkupWthldCtry13622Id("id1", "id1"));
        FedBkupWthldCtry13622 fedBkupWthldCtry136222 = new FedBkupWthldCtry13622();
        fedBkupWthldCtry136222.setId(fedBkupWthldCtry136221.getId());
        assertThat(fedBkupWthldCtry136221).isEqualTo(fedBkupWthldCtry136222);
        fedBkupWthldCtry136222.setId(new FedBkupWthldCtry13622Id("id2", "id2"));
        assertThat(fedBkupWthldCtry136221).isNotEqualTo(fedBkupWthldCtry136222);
        fedBkupWthldCtry136221.setId(null);
        assertThat(fedBkupWthldCtry136221).isNotEqualTo(fedBkupWthldCtry136222);
    }
}
