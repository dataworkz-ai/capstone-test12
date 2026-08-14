package com.dw.agentapp.domain;

import jakarta.persistence.*;
import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;

/**
 * A AcctRoleFeatrChgHist.
 */
@Entity
@Table(name = "acct_role_featr_chg_hist")
public class AcctRoleFeatrChgHist implements Serializable {

    private static final long serialVersionUID = 1L;

    @EmbeddedId
    AcctRoleFeatrChgHistId id;

    @Column(name = "acct_id", insertable = false, updatable = false)
    private Long acctId;

    @Column(name = "role_con_id", insertable = false, updatable = false)
    private Long roleConId;

    @Column(name = "acct_role_cd", insertable = false, updatable = false)
    private String acctRoleCd;

    @Column(name = "chg_ser_no", insertable = false, updatable = false)
    private Long chgSerNo;

    @Column(name = "acct_role_featr_chgrsn_cd")
    private String acctRoleFeatrChgrsnCd;

    @Column(name = "acct_featr_chg_doc_da")
    private Instant acctFeatrChgDocDa;

    @Column(name = "own_con_id")
    private Long ownConId;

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
    public AcctRoleFeatrChgHistId getId() {
        return id;
    }

    public void setId(AcctRoleFeatrChgHistId id) {
        this.id = id;
    }

    public AcctRoleFeatrChgHist id(AcctRoleFeatrChgHistId id) {
        this.id = id;
        return this;
    }

    public Long getAcctId() {
        return this.acctId;
    }

    public AcctRoleFeatrChgHist acctId(Long acctId) {
        this.acctId = acctId;
        // Composite-PK mirror column: JPA maps it insertable/updatable = false, so assigning it alone
        // changes nothing at save time and can silently diverge from the real key. Write through to the
        // @EmbeddedId so setting this field actually updates the primary key.
        if (this.id == null) {
            this.id = new AcctRoleFeatrChgHistId();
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
            this.id = new AcctRoleFeatrChgHistId();
        }
        this.id.setAcctId(acctId);
    }

    public Long getRoleConId() {
        return this.roleConId;
    }

    public AcctRoleFeatrChgHist roleConId(Long roleConId) {
        this.roleConId = roleConId;
        // Composite-PK mirror column: JPA maps it insertable/updatable = false, so assigning it alone
        // changes nothing at save time and can silently diverge from the real key. Write through to the
        // @EmbeddedId so setting this field actually updates the primary key.
        if (this.id == null) {
            this.id = new AcctRoleFeatrChgHistId();
        }
        this.id.setRoleConId(roleConId);
        return this;
    }

    public void setRoleConId(Long roleConId) {
        this.roleConId = roleConId;
        // Composite-PK mirror column: JPA maps it insertable/updatable = false, so assigning it alone
        // changes nothing at save time and can silently diverge from the real key. Write through to the
        // @EmbeddedId so setting this field actually updates the primary key.
        if (this.id == null) {
            this.id = new AcctRoleFeatrChgHistId();
        }
        this.id.setRoleConId(roleConId);
    }

    public String getAcctRoleCd() {
        return this.acctRoleCd;
    }

    public AcctRoleFeatrChgHist acctRoleCd(String acctRoleCd) {
        this.acctRoleCd = acctRoleCd;
        // Composite-PK mirror column: JPA maps it insertable/updatable = false, so assigning it alone
        // changes nothing at save time and can silently diverge from the real key. Write through to the
        // @EmbeddedId so setting this field actually updates the primary key.
        if (this.id == null) {
            this.id = new AcctRoleFeatrChgHistId();
        }
        this.id.setAcctRoleCd(acctRoleCd);
        return this;
    }

    public void setAcctRoleCd(String acctRoleCd) {
        this.acctRoleCd = acctRoleCd;
        // Composite-PK mirror column: JPA maps it insertable/updatable = false, so assigning it alone
        // changes nothing at save time and can silently diverge from the real key. Write through to the
        // @EmbeddedId so setting this field actually updates the primary key.
        if (this.id == null) {
            this.id = new AcctRoleFeatrChgHistId();
        }
        this.id.setAcctRoleCd(acctRoleCd);
    }

    public Long getChgSerNo() {
        return this.chgSerNo;
    }

    public AcctRoleFeatrChgHist chgSerNo(Long chgSerNo) {
        this.chgSerNo = chgSerNo;
        // Composite-PK mirror column: JPA maps it insertable/updatable = false, so assigning it alone
        // changes nothing at save time and can silently diverge from the real key. Write through to the
        // @EmbeddedId so setting this field actually updates the primary key.
        if (this.id == null) {
            this.id = new AcctRoleFeatrChgHistId();
        }
        this.id.setChgSerNo(chgSerNo);
        return this;
    }

    public void setChgSerNo(Long chgSerNo) {
        this.chgSerNo = chgSerNo;
        // Composite-PK mirror column: JPA maps it insertable/updatable = false, so assigning it alone
        // changes nothing at save time and can silently diverge from the real key. Write through to the
        // @EmbeddedId so setting this field actually updates the primary key.
        if (this.id == null) {
            this.id = new AcctRoleFeatrChgHistId();
        }
        this.id.setChgSerNo(chgSerNo);
    }

    public String getAcctRoleFeatrChgrsnCd() {
        return this.acctRoleFeatrChgrsnCd;
    }

    public AcctRoleFeatrChgHist acctRoleFeatrChgrsnCd(String acctRoleFeatrChgrsnCd) {
        this.acctRoleFeatrChgrsnCd = acctRoleFeatrChgrsnCd;
        return this;
    }

    public void setAcctRoleFeatrChgrsnCd(String acctRoleFeatrChgrsnCd) {
        this.acctRoleFeatrChgrsnCd = acctRoleFeatrChgrsnCd;
    }

    public Instant getAcctFeatrChgDocDa() {
        return this.acctFeatrChgDocDa;
    }

    public AcctRoleFeatrChgHist acctFeatrChgDocDa(Instant acctFeatrChgDocDa) {
        this.acctFeatrChgDocDa = acctFeatrChgDocDa;
        return this;
    }

    public void setAcctFeatrChgDocDa(Instant acctFeatrChgDocDa) {
        this.acctFeatrChgDocDa = acctFeatrChgDocDa;
    }

    public Long getOwnConId() {
        return this.ownConId;
    }

    public AcctRoleFeatrChgHist ownConId(Long ownConId) {
        this.ownConId = ownConId;
        return this;
    }

    public void setOwnConId(Long ownConId) {
        this.ownConId = ownConId;
    }

    public Instant getCreTs() {
        return this.creTs;
    }

    public AcctRoleFeatrChgHist creTs(Instant creTs) {
        this.creTs = creTs;
        return this;
    }

    public void setCreTs(Instant creTs) {
        this.creTs = creTs;
    }

    public String getCrePgmNa() {
        return this.crePgmNa;
    }

    public AcctRoleFeatrChgHist crePgmNa(String crePgmNa) {
        this.crePgmNa = crePgmNa;
        return this;
    }

    public void setCrePgmNa(String crePgmNa) {
        this.crePgmNa = crePgmNa;
    }

    public String getCreUidCd() {
        return this.creUidCd;
    }

    public AcctRoleFeatrChgHist creUidCd(String creUidCd) {
        this.creUidCd = creUidCd;
        return this;
    }

    public void setCreUidCd(String creUidCd) {
        this.creUidCd = creUidCd;
    }

    public Instant getRevsnTs() {
        return this.revsnTs;
    }

    public AcctRoleFeatrChgHist revsnTs(Instant revsnTs) {
        this.revsnTs = revsnTs;
        return this;
    }

    public void setRevsnTs(Instant revsnTs) {
        this.revsnTs = revsnTs;
    }

    public String getRevsnPgmNa() {
        return this.revsnPgmNa;
    }

    public AcctRoleFeatrChgHist revsnPgmNa(String revsnPgmNa) {
        this.revsnPgmNa = revsnPgmNa;
        return this;
    }

    public void setRevsnPgmNa(String revsnPgmNa) {
        this.revsnPgmNa = revsnPgmNa;
    }

    public String getRevsnUidCd() {
        return this.revsnUidCd;
    }

    public AcctRoleFeatrChgHist revsnUidCd(String revsnUidCd) {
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
        if (!(o instanceof AcctRoleFeatrChgHist)) {
            return false;
        }
        return id != null && id.equals(((AcctRoleFeatrChgHist) o).id);
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return Objects.hashCode(id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "AcctRoleFeatrChgHist{" +
            "id=" + getId() +
            ", acctId=" + getAcctId() +
            ", roleConId=" + getRoleConId() +
            ", acctRoleCd='" + getAcctRoleCd() + "'" +
            ", chgSerNo=" + getChgSerNo() +
            ", acctRoleFeatrChgrsnCd='" + getAcctRoleFeatrChgrsnCd() + "'" +
            ", acctFeatrChgDocDa='" + getAcctFeatrChgDocDa() + "'" +
            ", ownConId=" + getOwnConId() +
            ", creTs='" + getCreTs() + "'" +
            ", crePgmNa='" + getCrePgmNa() + "'" +
            ", creUidCd='" + getCreUidCd() + "'" +
            ", revsnTs='" + getRevsnTs() + "'" +
            ", revsnPgmNa='" + getRevsnPgmNa() + "'" +
            ", revsnUidCd='" + getRevsnUidCd() + "'" +
            "}";
    }
}
