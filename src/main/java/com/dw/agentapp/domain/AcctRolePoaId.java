package com.dw.agentapp.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.util.Objects;

@Embeddable
public class AcctRolePoaId implements java.io.Serializable {

    @Column(name = "acct_id")
    private Long acctId;

    @Column(name = "own_con_id")
    private Long ownConId;

    @Column(name = "poa_con_id")
    private Long poaConId;

    @Column(name = "role_cd")
    private String roleCd;

    public AcctRolePoaId() {}

    public AcctRolePoaId(Long acctId, Long ownConId, Long poaConId, String roleCd) {
        this.acctId = acctId;
        this.ownConId = ownConId;
        this.poaConId = poaConId;
        this.roleCd = roleCd;
    }

    public Long getAcctId() {
        return this.acctId;
    }

    public void setAcctId(Long acctId) {
        this.acctId = acctId;
    }

    public Long getOwnConId() {
        return this.ownConId;
    }

    public void setOwnConId(Long ownConId) {
        this.ownConId = ownConId;
    }

    public Long getPoaConId() {
        return this.poaConId;
    }

    public void setPoaConId(Long poaConId) {
        this.poaConId = poaConId;
    }

    public String getRoleCd() {
        return this.roleCd;
    }

    public void setRoleCd(String roleCd) {
        this.roleCd = roleCd;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof AcctRolePoaId)) {
            return false;
        }

        AcctRolePoaId acctRolePoaId = (AcctRolePoaId) o;
        return (
            Objects.equals(acctId, acctRolePoaId.acctId) &&
            Objects.equals(ownConId, acctRolePoaId.ownConId) &&
            Objects.equals(poaConId, acctRolePoaId.poaConId) &&
            Objects.equals(roleCd, acctRolePoaId.roleCd)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(acctId, ownConId, poaConId, roleCd);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "AcctRolePoaId{" +
            ", acctId=" + getAcctId() +
            ", ownConId=" + getOwnConId() +
            ", poaConId=" + getPoaConId() +
            ", roleCd='" + getRoleCd() + "'" +
            "}";
    }
}
