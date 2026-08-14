package com.dw.agentapp.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.util.Objects;

@Embeddable
public class AcctRoleFeatrChgHistId implements java.io.Serializable {

    @Column(name = "acct_id")
    private Long acctId;

    @Column(name = "role_con_id")
    private Long roleConId;

    @Column(name = "acct_role_cd")
    private String acctRoleCd;

    @Column(name = "chg_ser_no")
    private Long chgSerNo;

    public AcctRoleFeatrChgHistId() {}

    public AcctRoleFeatrChgHistId(Long acctId, Long roleConId, String acctRoleCd, Long chgSerNo) {
        this.acctId = acctId;
        this.roleConId = roleConId;
        this.acctRoleCd = acctRoleCd;
        this.chgSerNo = chgSerNo;
    }

    public Long getAcctId() {
        return this.acctId;
    }

    public void setAcctId(Long acctId) {
        this.acctId = acctId;
    }

    public Long getRoleConId() {
        return this.roleConId;
    }

    public void setRoleConId(Long roleConId) {
        this.roleConId = roleConId;
    }

    public String getAcctRoleCd() {
        return this.acctRoleCd;
    }

    public void setAcctRoleCd(String acctRoleCd) {
        this.acctRoleCd = acctRoleCd;
    }

    public Long getChgSerNo() {
        return this.chgSerNo;
    }

    public void setChgSerNo(Long chgSerNo) {
        this.chgSerNo = chgSerNo;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof AcctRoleFeatrChgHistId)) {
            return false;
        }

        AcctRoleFeatrChgHistId acctRoleFeatrChgHistId = (AcctRoleFeatrChgHistId) o;
        return (
            Objects.equals(acctId, acctRoleFeatrChgHistId.acctId) &&
            Objects.equals(roleConId, acctRoleFeatrChgHistId.roleConId) &&
            Objects.equals(acctRoleCd, acctRoleFeatrChgHistId.acctRoleCd) &&
            Objects.equals(chgSerNo, acctRoleFeatrChgHistId.chgSerNo)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(acctId, roleConId, acctRoleCd, chgSerNo);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "AcctRoleFeatrChgHistId{" +
            ", acctId=" + getAcctId() +
            ", roleConId=" + getRoleConId() +
            ", acctRoleCd='" + getAcctRoleCd() + "'" +
            ", chgSerNo=" + getChgSerNo() +
            "}";
    }
}
