package com.dw.agentapp.domain;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.Objects;

/**
 * A AcctRolePoa.
 */
@Entity
@Table(name = "acct_role_poa")
public class AcctRolePoa implements Serializable {

    private static final long serialVersionUID = 1L;

    @EmbeddedId
    AcctRolePoaId id;

    @Column(name = "acct_id", insertable = false, updatable = false)
    private Long acctId;

    @Column(name = "own_con_id", insertable = false, updatable = false)
    private Long ownConId;

    @Column(name = "poa_con_id", insertable = false, updatable = false)
    private Long poaConId;

    @Column(name = "role_cd", insertable = false, updatable = false)
    private String roleCd;

    @Column(name = "poa_ty_cd")
    private String poaTyCd;

    @Column(name = "specl_instr_ind")
    private String speclInstrInd;

    @Column(name = "springing_poa_trgr_evt_cd")
    private String springingPoaTrgrEvtCd;

    @Column(name = "springing_poa_trgr_oth_evt_txt")
    private String springingPoaTrgrOthEvtTxt;

    // dw-needle-entity-add-field - dw will add fields here
    public AcctRolePoaId getId() {
        return id;
    }

    public void setId(AcctRolePoaId id) {
        this.id = id;
    }

    public AcctRolePoa id(AcctRolePoaId id) {
        this.id = id;
        return this;
    }

    public Long getAcctId() {
        return this.acctId;
    }

    public AcctRolePoa acctId(Long acctId) {
        this.acctId = acctId;
        return this;
    }

    public void setAcctId(Long acctId) {
        this.acctId = acctId;
    }

    public Long getOwnConId() {
        return this.ownConId;
    }

    public AcctRolePoa ownConId(Long ownConId) {
        this.ownConId = ownConId;
        return this;
    }

    public void setOwnConId(Long ownConId) {
        this.ownConId = ownConId;
    }

    public Long getPoaConId() {
        return this.poaConId;
    }

    public AcctRolePoa poaConId(Long poaConId) {
        this.poaConId = poaConId;
        return this;
    }

    public void setPoaConId(Long poaConId) {
        this.poaConId = poaConId;
    }

    public String getRoleCd() {
        return this.roleCd;
    }

    public AcctRolePoa roleCd(String roleCd) {
        this.roleCd = roleCd;
        return this;
    }

    public void setRoleCd(String roleCd) {
        this.roleCd = roleCd;
    }

    public String getPoaTyCd() {
        return this.poaTyCd;
    }

    public AcctRolePoa poaTyCd(String poaTyCd) {
        this.poaTyCd = poaTyCd;
        return this;
    }

    public void setPoaTyCd(String poaTyCd) {
        this.poaTyCd = poaTyCd;
    }

    public String getSpeclInstrInd() {
        return this.speclInstrInd;
    }

    public AcctRolePoa speclInstrInd(String speclInstrInd) {
        this.speclInstrInd = speclInstrInd;
        return this;
    }

    public void setSpeclInstrInd(String speclInstrInd) {
        this.speclInstrInd = speclInstrInd;
    }

    public String getSpringingPoaTrgrEvtCd() {
        return this.springingPoaTrgrEvtCd;
    }

    public AcctRolePoa springingPoaTrgrEvtCd(String springingPoaTrgrEvtCd) {
        this.springingPoaTrgrEvtCd = springingPoaTrgrEvtCd;
        return this;
    }

    public void setSpringingPoaTrgrEvtCd(String springingPoaTrgrEvtCd) {
        this.springingPoaTrgrEvtCd = springingPoaTrgrEvtCd;
    }

    public String getSpringingPoaTrgrOthEvtTxt() {
        return this.springingPoaTrgrOthEvtTxt;
    }

    public AcctRolePoa springingPoaTrgrOthEvtTxt(String springingPoaTrgrOthEvtTxt) {
        this.springingPoaTrgrOthEvtTxt = springingPoaTrgrOthEvtTxt;
        return this;
    }

    public void setSpringingPoaTrgrOthEvtTxt(String springingPoaTrgrOthEvtTxt) {
        this.springingPoaTrgrOthEvtTxt = springingPoaTrgrOthEvtTxt;
    }

    // dw-needle-entity-add-getters-setters - dw will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof AcctRolePoa)) {
            return false;
        }
        return id != null && id.equals(((AcctRolePoa) o).id);
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return Objects.hashCode(id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "AcctRolePoa{" +
            "id=" + getId() +
            ", acctId=" + getAcctId() +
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
