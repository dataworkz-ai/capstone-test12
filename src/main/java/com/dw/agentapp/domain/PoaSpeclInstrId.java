package com.dw.agentapp.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.util.Objects;

@Embeddable
public class PoaSpeclInstrId implements java.io.Serializable {

    @Column(name = "acct_id")
    private Long acctId;

    @Column(name = "own_con_id")
    private Long ownConId;

    @Column(name = "poa_con_id")
    private Long poaConId;

    @Column(name = "role_cd")
    private String roleCd;

    @Column(name = "specl_instr_ser_no")
    private Long speclInstrSerNo;

    public PoaSpeclInstrId() {}

    public PoaSpeclInstrId(Long acctId, Long ownConId, Long poaConId, String roleCd, Long speclInstrSerNo) {
        this.acctId = acctId;
        this.ownConId = ownConId;
        this.poaConId = poaConId;
        this.roleCd = roleCd;
        this.speclInstrSerNo = speclInstrSerNo;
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

    public Long getSpeclInstrSerNo() {
        return this.speclInstrSerNo;
    }

    public void setSpeclInstrSerNo(Long speclInstrSerNo) {
        this.speclInstrSerNo = speclInstrSerNo;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof PoaSpeclInstrId)) {
            return false;
        }

        PoaSpeclInstrId poaSpeclInstrId = (PoaSpeclInstrId) o;
        return (
            Objects.equals(acctId, poaSpeclInstrId.acctId) &&
            Objects.equals(ownConId, poaSpeclInstrId.ownConId) &&
            Objects.equals(poaConId, poaSpeclInstrId.poaConId) &&
            Objects.equals(roleCd, poaSpeclInstrId.roleCd) &&
            Objects.equals(speclInstrSerNo, poaSpeclInstrId.speclInstrSerNo)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(acctId, ownConId, poaConId, roleCd, speclInstrSerNo);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "PoaSpeclInstrId{" +
            ", acctId=" + getAcctId() +
            ", ownConId=" + getOwnConId() +
            ", poaConId=" + getPoaConId() +
            ", roleCd='" + getRoleCd() + "'" +
            ", speclInstrSerNo=" + getSpeclInstrSerNo() +
            "}";
    }
}
