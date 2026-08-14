package com.dw.agentapp.domain;

import jakarta.persistence.*;
import java.io.Serializable;
import java.time.Instant;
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

    @Column(name = "cre_ts")
    private Instant creTs;

    @Column(name = "cre_pgm_na")
    private String crePgmNa;

    @Column(name = "cre_uid_cd")
    private String creUidCd;

    @Column(name = "revsn_ts")
    private Instant revsnTs;

    @Column(name = "revsn_pgm_na")
    private String revsnPgmNa;

    @Column(name = "revsn_uid_cd")
    private String revsnUidCd;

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
        // Composite-PK mirror column: JPA maps it insertable/updatable = false, so assigning it alone
        // changes nothing at save time and can silently diverge from the real key. Write through to the
        // @EmbeddedId so setting this field actually updates the primary key.
        if (this.id == null) {
            this.id = new PoaSpeclInstrId();
        }
        this.id.setAcctId(acctId);
        return this;
    }

    public void setAcctId(Long acctId) {
        this.acctId = acctId;
        // Composite-PK mirror column: JPA maps it insertable/updatable = false, so assigning it alone
        // changes nothing at save time and can silently diverge from the real key. Write through to the
        // @EmbeddedId so setting this field actually updates the primary key.
        if (this.id == null) {
            this.id = new PoaSpeclInstrId();
        }
        this.id.setAcctId(acctId);
    }

    public Long getOwnConId() {
        return this.ownConId;
    }

    public PoaSpeclInstr ownConId(Long ownConId) {
        this.ownConId = ownConId;
        // Composite-PK mirror column: JPA maps it insertable/updatable = false, so assigning it alone
        // changes nothing at save time and can silently diverge from the real key. Write through to the
        // @EmbeddedId so setting this field actually updates the primary key.
        if (this.id == null) {
            this.id = new PoaSpeclInstrId();
        }
        this.id.setOwnConId(ownConId);
        return this;
    }

    public void setOwnConId(Long ownConId) {
        this.ownConId = ownConId;
        // Composite-PK mirror column: JPA maps it insertable/updatable = false, so assigning it alone
        // changes nothing at save time and can silently diverge from the real key. Write through to the
        // @EmbeddedId so setting this field actually updates the primary key.
        if (this.id == null) {
            this.id = new PoaSpeclInstrId();
        }
        this.id.setOwnConId(ownConId);
    }

    public Long getPoaConId() {
        return this.poaConId;
    }

    public PoaSpeclInstr poaConId(Long poaConId) {
        this.poaConId = poaConId;
        // Composite-PK mirror column: JPA maps it insertable/updatable = false, so assigning it alone
        // changes nothing at save time and can silently diverge from the real key. Write through to the
        // @EmbeddedId so setting this field actually updates the primary key.
        if (this.id == null) {
            this.id = new PoaSpeclInstrId();
        }
        this.id.setPoaConId(poaConId);
        return this;
    }

    public void setPoaConId(Long poaConId) {
        this.poaConId = poaConId;
        // Composite-PK mirror column: JPA maps it insertable/updatable = false, so assigning it alone
        // changes nothing at save time and can silently diverge from the real key. Write through to the
        // @EmbeddedId so setting this field actually updates the primary key.
        if (this.id == null) {
            this.id = new PoaSpeclInstrId();
        }
        this.id.setPoaConId(poaConId);
    }

    public String getRoleCd() {
        return this.roleCd;
    }

    public PoaSpeclInstr roleCd(String roleCd) {
        this.roleCd = roleCd;
        // Composite-PK mirror column: JPA maps it insertable/updatable = false, so assigning it alone
        // changes nothing at save time and can silently diverge from the real key. Write through to the
        // @EmbeddedId so setting this field actually updates the primary key.
        if (this.id == null) {
            this.id = new PoaSpeclInstrId();
        }
        this.id.setRoleCd(roleCd);
        return this;
    }

    public void setRoleCd(String roleCd) {
        this.roleCd = roleCd;
        // Composite-PK mirror column: JPA maps it insertable/updatable = false, so assigning it alone
        // changes nothing at save time and can silently diverge from the real key. Write through to the
        // @EmbeddedId so setting this field actually updates the primary key.
        if (this.id == null) {
            this.id = new PoaSpeclInstrId();
        }
        this.id.setRoleCd(roleCd);
    }

    public Long getSpeclInstrSerNo() {
        return this.speclInstrSerNo;
    }

    public PoaSpeclInstr speclInstrSerNo(Long speclInstrSerNo) {
        this.speclInstrSerNo = speclInstrSerNo;
        // Composite-PK mirror column: JPA maps it insertable/updatable = false, so assigning it alone
        // changes nothing at save time and can silently diverge from the real key. Write through to the
        // @EmbeddedId so setting this field actually updates the primary key.
        if (this.id == null) {
            this.id = new PoaSpeclInstrId();
        }
        this.id.setSpeclInstrSerNo(speclInstrSerNo);
        return this;
    }

    public void setSpeclInstrSerNo(Long speclInstrSerNo) {
        this.speclInstrSerNo = speclInstrSerNo;
        // Composite-PK mirror column: JPA maps it insertable/updatable = false, so assigning it alone
        // changes nothing at save time and can silently diverge from the real key. Write through to the
        // @EmbeddedId so setting this field actually updates the primary key.
        if (this.id == null) {
            this.id = new PoaSpeclInstrId();
        }
        this.id.setSpeclInstrSerNo(speclInstrSerNo);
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

    public Instant getCreTs() {
        return this.creTs;
    }

    public PoaSpeclInstr creTs(Instant creTs) {
        this.creTs = creTs;
        return this;
    }

    public void setCreTs(Instant creTs) {
        this.creTs = creTs;
    }

    public String getCrePgmNa() {
        return this.crePgmNa;
    }

    public PoaSpeclInstr crePgmNa(String crePgmNa) {
        this.crePgmNa = crePgmNa;
        return this;
    }

    public void setCrePgmNa(String crePgmNa) {
        this.crePgmNa = crePgmNa;
    }

    public String getCreUidCd() {
        return this.creUidCd;
    }

    public PoaSpeclInstr creUidCd(String creUidCd) {
        this.creUidCd = creUidCd;
        return this;
    }

    public void setCreUidCd(String creUidCd) {
        this.creUidCd = creUidCd;
    }

    public Instant getRevsnTs() {
        return this.revsnTs;
    }

    public PoaSpeclInstr revsnTs(Instant revsnTs) {
        this.revsnTs = revsnTs;
        return this;
    }

    public void setRevsnTs(Instant revsnTs) {
        this.revsnTs = revsnTs;
    }

    public String getRevsnPgmNa() {
        return this.revsnPgmNa;
    }

    public PoaSpeclInstr revsnPgmNa(String revsnPgmNa) {
        this.revsnPgmNa = revsnPgmNa;
        return this;
    }

    public void setRevsnPgmNa(String revsnPgmNa) {
        this.revsnPgmNa = revsnPgmNa;
    }

    public String getRevsnUidCd() {
        return this.revsnUidCd;
    }

    public PoaSpeclInstr revsnUidCd(String revsnUidCd) {
        this.revsnUidCd = revsnUidCd;
        return this;
    }

    public void setRevsnUidCd(String revsnUidCd) {
        this.revsnUidCd = revsnUidCd;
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
            ", creTs='" + getCreTs() + "'" +
            ", crePgmNa='" + getCrePgmNa() + "'" +
            ", creUidCd='" + getCreUidCd() + "'" +
            ", revsnTs='" + getRevsnTs() + "'" +
            ", revsnPgmNa='" + getRevsnPgmNa() + "'" +
            ", revsnUidCd='" + getRevsnUidCd() + "'" +
            "}";
    }
}
