package com.dw.agentapp.domain;

import jakarta.persistence.*;
import java.io.Serializable;
import java.time.Instant;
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
        // Composite-PK mirror column: JPA maps it insertable/updatable = false, so assigning it alone
        // changes nothing at save time and can silently diverge from the real key. Write through to the
        // @EmbeddedId so setting this field actually updates the primary key.
        if (this.id == null) {
            this.id = new AcctRolePoaId();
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
            this.id = new AcctRolePoaId();
        }
        this.id.setAcctId(acctId);
    }

    public Long getOwnConId() {
        return this.ownConId;
    }

    public AcctRolePoa ownConId(Long ownConId) {
        this.ownConId = ownConId;
        // Composite-PK mirror column: JPA maps it insertable/updatable = false, so assigning it alone
        // changes nothing at save time and can silently diverge from the real key. Write through to the
        // @EmbeddedId so setting this field actually updates the primary key.
        if (this.id == null) {
            this.id = new AcctRolePoaId();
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
            this.id = new AcctRolePoaId();
        }
        this.id.setOwnConId(ownConId);
    }

    public Long getPoaConId() {
        return this.poaConId;
    }

    public AcctRolePoa poaConId(Long poaConId) {
        this.poaConId = poaConId;
        // Composite-PK mirror column: JPA maps it insertable/updatable = false, so assigning it alone
        // changes nothing at save time and can silently diverge from the real key. Write through to the
        // @EmbeddedId so setting this field actually updates the primary key.
        if (this.id == null) {
            this.id = new AcctRolePoaId();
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
            this.id = new AcctRolePoaId();
        }
        this.id.setPoaConId(poaConId);
    }

    public String getRoleCd() {
        return this.roleCd;
    }

    public AcctRolePoa roleCd(String roleCd) {
        this.roleCd = roleCd;
        // Composite-PK mirror column: JPA maps it insertable/updatable = false, so assigning it alone
        // changes nothing at save time and can silently diverge from the real key. Write through to the
        // @EmbeddedId so setting this field actually updates the primary key.
        if (this.id == null) {
            this.id = new AcctRolePoaId();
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
            this.id = new AcctRolePoaId();
        }
        this.id.setRoleCd(roleCd);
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

    public Instant getCreTs() {
        return this.creTs;
    }

    public AcctRolePoa creTs(Instant creTs) {
        this.creTs = creTs;
        return this;
    }

    public void setCreTs(Instant creTs) {
        this.creTs = creTs;
    }

    public String getCrePgmNa() {
        return this.crePgmNa;
    }

    public AcctRolePoa crePgmNa(String crePgmNa) {
        this.crePgmNa = crePgmNa;
        return this;
    }

    public void setCrePgmNa(String crePgmNa) {
        this.crePgmNa = crePgmNa;
    }

    public String getCreUidCd() {
        return this.creUidCd;
    }

    public AcctRolePoa creUidCd(String creUidCd) {
        this.creUidCd = creUidCd;
        return this;
    }

    public void setCreUidCd(String creUidCd) {
        this.creUidCd = creUidCd;
    }

    public Instant getRevsnTs() {
        return this.revsnTs;
    }

    public AcctRolePoa revsnTs(Instant revsnTs) {
        this.revsnTs = revsnTs;
        return this;
    }

    public void setRevsnTs(Instant revsnTs) {
        this.revsnTs = revsnTs;
    }

    public String getRevsnPgmNa() {
        return this.revsnPgmNa;
    }

    public AcctRolePoa revsnPgmNa(String revsnPgmNa) {
        this.revsnPgmNa = revsnPgmNa;
        return this;
    }

    public void setRevsnPgmNa(String revsnPgmNa) {
        this.revsnPgmNa = revsnPgmNa;
    }

    public String getRevsnUidCd() {
        return this.revsnUidCd;
    }

    public AcctRolePoa revsnUidCd(String revsnUidCd) {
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
            ", creTs='" + getCreTs() + "'" +
            ", crePgmNa='" + getCrePgmNa() + "'" +
            ", creUidCd='" + getCreUidCd() + "'" +
            ", revsnTs='" + getRevsnTs() + "'" +
            ", revsnPgmNa='" + getRevsnPgmNa() + "'" +
            ", revsnUidCd='" + getRevsnUidCd() + "'" +
            "}";
    }
}
