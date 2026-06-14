package com.dw.agentapp.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.util.Objects;

@Embeddable
public class AcctFedBkupWthld13624Id implements java.io.Serializable {

    @Column(name = "acct_id")
    private Long acctId;

    @Column(name = "fed_bkup_wthld_cd")
    private String fedBkupWthldCd;

    public AcctFedBkupWthld13624Id() {}

    public AcctFedBkupWthld13624Id(Long acctId, String fedBkupWthldCd) {
        this.acctId = acctId;
        this.fedBkupWthldCd = fedBkupWthldCd;
    }

    public Long getAcctId() {
        return this.acctId;
    }

    public void setAcctId(Long acctId) {
        this.acctId = acctId;
    }

    public String getFedBkupWthldCd() {
        return this.fedBkupWthldCd;
    }

    public void setFedBkupWthldCd(String fedBkupWthldCd) {
        this.fedBkupWthldCd = fedBkupWthldCd;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof AcctFedBkupWthld13624Id)) {
            return false;
        }

        AcctFedBkupWthld13624Id acctFedBkupWthld13624Id = (AcctFedBkupWthld13624Id) o;
        return (
            Objects.equals(acctId, acctFedBkupWthld13624Id.acctId) && Objects.equals(fedBkupWthldCd, acctFedBkupWthld13624Id.fedBkupWthldCd)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(acctId, fedBkupWthldCd);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "AcctFedBkupWthld13624Id{" +
            ", acctId=" + getAcctId() +
            ", fedBkupWthldCd='" + getFedBkupWthldCd() + "'" +
            "}";
    }
}
