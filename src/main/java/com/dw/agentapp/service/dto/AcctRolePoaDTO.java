package com.dw.agentapp.service.dto;

import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the {@link com.dw.agentapp.domain.AcctRolePoa} entity.
 */
public class AcctRolePoaDTO implements Serializable {

    private Long acctId;

    private Long ownConId;

    private Long poaConId;

    private String roleCd;

    private String poaTyCd;

    private String speclInstrInd;

    private String springingPoaTrgrEvtCd;

    private String springingPoaTrgrOthEvtTxt;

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

    public String getPoaTyCd() {
        return poaTyCd;
    }

    public void setPoaTyCd(String poaTyCd) {
        this.poaTyCd = poaTyCd;
    }

    public String getSpeclInstrInd() {
        return speclInstrInd;
    }

    public void setSpeclInstrInd(String speclInstrInd) {
        this.speclInstrInd = speclInstrInd;
    }

    public String getSpringingPoaTrgrEvtCd() {
        return springingPoaTrgrEvtCd;
    }

    public void setSpringingPoaTrgrEvtCd(String springingPoaTrgrEvtCd) {
        this.springingPoaTrgrEvtCd = springingPoaTrgrEvtCd;
    }

    public String getSpringingPoaTrgrOthEvtTxt() {
        return springingPoaTrgrOthEvtTxt;
    }

    public void setSpringingPoaTrgrOthEvtTxt(String springingPoaTrgrOthEvtTxt) {
        this.springingPoaTrgrOthEvtTxt = springingPoaTrgrOthEvtTxt;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof AcctRolePoaDTO)) {
            return false;
        }

        AcctRolePoaDTO acctRolePoaDTO = (AcctRolePoaDTO) o;
        if (this.acctId == null && this.ownConId == null && this.poaConId == null && this.roleCd == null) {
            return false;
        }
        return (
            Objects.equals(this.acctId, acctRolePoaDTO.acctId) &&
            Objects.equals(this.ownConId, acctRolePoaDTO.ownConId) &&
            Objects.equals(this.poaConId, acctRolePoaDTO.poaConId) &&
            Objects.equals(this.roleCd, acctRolePoaDTO.roleCd)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.acctId, this.ownConId, this.poaConId, this.roleCd);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "AcctRolePoaDTO{" +
            "acctId=" + getAcctId() +
            ", ownConId=" + getOwnConId() +
            ", poaConId=" + getPoaConId() +
            ", roleCd='" + getRoleCd() + "'" +
            ", poaTyCd='" + getPoaTyCd() + "'" +
            ", speclInstrInd='" + getSpeclInstrInd() + "'" +
            ", springingPoaTrgrEvtCd='" + getSpringingPoaTrgrEvtCd() + "'" +
            ", springingPoaTrgrOthEvtTxt='" + getSpringingPoaTrgrOthEvtTxt() + "'" +
            "}";
    }
}
