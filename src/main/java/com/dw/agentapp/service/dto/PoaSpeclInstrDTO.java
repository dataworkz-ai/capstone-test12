package com.dw.agentapp.service.dto;

import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the {@link com.dw.agentapp.domain.PoaSpeclInstr} entity.
 */
public class PoaSpeclInstrDTO implements Serializable {

    private Long acctId;

    private Long ownConId;

    private Long poaConId;

    private String roleCd;

    private Long speclInstrSerNo;

    private String speclInstrTxt;

    public Long getAcctId() {
        return acctId;
    }

    public void setAcctId(Long acctId) {
        this.acctId = acctId;
    }

    public Long getOwnConId() {
        return ownConId;
    }

    public void setOwnConId(Long ownConId) {
        this.ownConId = ownConId;
    }

    public Long getPoaConId() {
        return poaConId;
    }

    public void setPoaConId(Long poaConId) {
        this.poaConId = poaConId;
    }

    public String getRoleCd() {
        return roleCd;
    }

    public void setRoleCd(String roleCd) {
        this.roleCd = roleCd;
    }

    public Long getSpeclInstrSerNo() {
        return speclInstrSerNo;
    }

    public void setSpeclInstrSerNo(Long speclInstrSerNo) {
        this.speclInstrSerNo = speclInstrSerNo;
    }

    public String getSpeclInstrTxt() {
        return speclInstrTxt;
    }

    public void setSpeclInstrTxt(String speclInstrTxt) {
        this.speclInstrTxt = speclInstrTxt;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof PoaSpeclInstrDTO)) {
            return false;
        }

        PoaSpeclInstrDTO poaSpeclInstrDTO = (PoaSpeclInstrDTO) o;
        if (this.acctId == null && this.ownConId == null && this.poaConId == null && this.roleCd == null && this.speclInstrSerNo == null) {
            return false;
        }
        return (
            Objects.equals(this.acctId, poaSpeclInstrDTO.acctId) &&
            Objects.equals(this.ownConId, poaSpeclInstrDTO.ownConId) &&
            Objects.equals(this.poaConId, poaSpeclInstrDTO.poaConId) &&
            Objects.equals(this.roleCd, poaSpeclInstrDTO.roleCd) &&
            Objects.equals(this.speclInstrSerNo, poaSpeclInstrDTO.speclInstrSerNo)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.acctId, this.ownConId, this.poaConId, this.roleCd, this.speclInstrSerNo);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "PoaSpeclInstrDTO{" +
            "acctId=" + getAcctId() +
            ", ownConId=" + getOwnConId() +
            ", poaConId=" + getPoaConId() +
            ", roleCd='" + getRoleCd() + "'" +
            ", speclInstrSerNo=" + getSpeclInstrSerNo() +
            ", speclInstrTxt='" + getSpeclInstrTxt() + "'" +
            "}";
    }
}
