package com.dw.agentapp.domain;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.Objects;

/**
 * A PoaSpeclInstr.
 */
@Entity
@Table(name = "poa_specl_instr")
public class PoaSpeclInstr implements Serializable {

    private static final long serialVersionUID = 1L;

    @EmbeddedId
    PoaSpeclInstrId id;

    @Column(name = "acct_id", insertable = false, updatable = false)
    private Long acctId;

    @Column(name = "own_con_id", insertable = false, updatable = false)
    private Long ownConId;

    @Column(name = "poa_con_id", insertable = false, updatable = false)
    private Long poaConId;

    @Column(name = "role_cd", insertable = false, updatable = false)
    private String roleCd;

    @Column(name = "specl_instr_ser_no", insertable = false, updatable = false)
    private Long speclInstrSerNo;

    @Column(name = "specl_instr_txt")
    private String speclInstrTxt;

    // dw-needle-entity-add-field - dw will add fields here
    public PoaSpeclInstrId getId() {
        return id;
    }

    public void setId(PoaSpeclInstrId id) {
        this.id = id;
    }

    public PoaSpeclInstr id(PoaSpeclInstrId id) {
        this.id = id;
        return this;
    }

    public Long getAcctId() {
        return this.acctId;
    }

    public PoaSpeclInstr acctId(Long acctId) {
        this.acctId = acctId;
        return this;
    }

    public void setAcctId(Long acctId) {
        this.acctId = acctId;
    }

    public Long getOwnConId() {
        return this.ownConId;
    }

    public PoaSpeclInstr ownConId(Long ownConId) {
        this.ownConId = ownConId;
        return this;
    }

    public void setOwnConId(Long ownConId) {
        this.ownConId = ownConId;
    }

    public Long getPoaConId() {
        return this.poaConId;
    }

    public PoaSpeclInstr poaConId(Long poaConId) {
        this.poaConId = poaConId;
        return this;
    }

    public void setPoaConId(Long poaConId) {
        this.poaConId = poaConId;
    }

    public String getRoleCd() {
        return this.roleCd;
    }

    public PoaSpeclInstr roleCd(String roleCd) {
        this.roleCd = roleCd;
        return this;
    }

    public void setRoleCd(String roleCd) {
        this.roleCd = roleCd;
    }

    public Long getSpeclInstrSerNo() {
        return this.speclInstrSerNo;
    }

    public PoaSpeclInstr speclInstrSerNo(Long speclInstrSerNo) {
        this.speclInstrSerNo = speclInstrSerNo;
        return this;
    }

    public void setSpeclInstrSerNo(Long speclInstrSerNo) {
        this.speclInstrSerNo = speclInstrSerNo;
    }

    public String getSpeclInstrTxt() {
        return this.speclInstrTxt;
    }

    public PoaSpeclInstr speclInstrTxt(String speclInstrTxt) {
        this.speclInstrTxt = speclInstrTxt;
        return this;
    }

    public void setSpeclInstrTxt(String speclInstrTxt) {
        this.speclInstrTxt = speclInstrTxt;
    }

    // dw-needle-entity-add-getters-setters - dw will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof PoaSpeclInstr)) {
            return false;
        }
        return id != null && id.equals(((PoaSpeclInstr) o).id);
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return Objects.hashCode(id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "PoaSpeclInstr{" +
            "id=" + getId() +
            ", acctId=" + getAcctId() +
            ", ownConId=" + getOwnConId() +
            ", poaConId=" + getPoaConId() +
            ", roleCd='" + getRoleCd() + "'" +
            ", speclInstrSerNo=" + getSpeclInstrSerNo() +
            ", speclInstrTxt='" + getSpeclInstrTxt() + "'" +
            "}";
    }
}
