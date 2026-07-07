package com.dw.agentapp.service.dto;

import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;

/**
 * A DTO for the {@link com.dw.agentapp.domain.AcctRoleFeatrChgHist} entity.
 */
public class AcctRoleFeatrChgHistDTO implements Serializable {

    private Long acctId;

    private Long roleConId;

    private String acctRoleCd;

    private Long chgSerNo;

    private Long ownConId;

    private String acctRoleFeatrChgrsnCd;

    private Instant acctFeatrChgDocDa;

    public Long getAcctId() {
        return acctId;
    }

    public void setAcctId(Long acctId) {
        this.acctId = acctId;
    }

    public Long getRoleConId() {
        return roleConId;
    }

    public void setRoleConId(Long roleConId) {
        this.roleConId = roleConId;
    }

    public String getAcctRoleCd() {
        return acctRoleCd;
    }

    public void setAcctRoleCd(String acctRoleCd) {
        this.acctRoleCd = acctRoleCd;
    }

    public Long getChgSerNo() {
        return chgSerNo;
    }

    public void setChgSerNo(Long chgSerNo) {
        this.chgSerNo = chgSerNo;
    }

    public Long getOwnConId() {
        return ownConId;
    }

    public void setOwnConId(Long ownConId) {
        this.ownConId = ownConId;
    }

    public String getAcctRoleFeatrChgrsnCd() {
        return acctRoleFeatrChgrsnCd;
    }

    public void setAcctRoleFeatrChgrsnCd(String acctRoleFeatrChgrsnCd) {
        this.acctRoleFeatrChgrsnCd = acctRoleFeatrChgrsnCd;
    }

    public Instant getAcctFeatrChgDocDa() {
        return acctFeatrChgDocDa;
    }

    public void setAcctFeatrChgDocDa(Instant acctFeatrChgDocDa) {
        this.acctFeatrChgDocDa = acctFeatrChgDocDa;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof AcctRoleFeatrChgHistDTO)) {
            return false;
        }

        AcctRoleFeatrChgHistDTO acctRoleFeatrChgHistDTO = (AcctRoleFeatrChgHistDTO) o;
        if (this.acctId == null && this.roleConId == null && this.acctRoleCd == null && this.chgSerNo == null) {
            return false;
        }
        return (
            Objects.equals(this.acctId, acctRoleFeatrChgHistDTO.acctId) &&
            Objects.equals(this.roleConId, acctRoleFeatrChgHistDTO.roleConId) &&
            Objects.equals(this.acctRoleCd, acctRoleFeatrChgHistDTO.acctRoleCd) &&
            Objects.equals(this.chgSerNo, acctRoleFeatrChgHistDTO.chgSerNo)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.acctId, this.roleConId, this.acctRoleCd, this.chgSerNo);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "AcctRoleFeatrChgHistDTO{" +
            "acctId=" + getAcctId() +
            ", roleConId=" + getRoleConId() +
            ", acctRoleCd='" + getAcctRoleCd() + "'" +
            ", chgSerNo=" + getChgSerNo() +
            ", ownConId=" + getOwnConId() +
            ", acctRoleFeatrChgrsnCd='" + getAcctRoleFeatrChgrsnCd() + "'" +
            ", acctFeatrChgDocDa='" + getAcctFeatrChgDocDa() + "'" +
            "}";
    }
}
