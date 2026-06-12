package com.dw.agentapp.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;
import org.hibernate.annotations.SQLRestriction;

/**
 * A AcctFedBkupWthld13624.
 */
@Entity
@Table(name = "acct_fed_bkup_wthld_13624")
@SQLRestriction("lgcl_del_da IS NULL")
public class AcctFedBkupWthld13624 implements Serializable {

    private static final long serialVersionUID = 1L;

    @EmbeddedId
    AcctFedBkupWthld13624Id id;

    @Column(name = "acct_id", insertable = false, updatable = false)
    private Long acctId;

    @Column(name = "fed_bkup_wthld_cd", insertable = false, updatable = false)
    private String fedBkupWthldCd;

    @Column(name = "acct_part_key")
    private Long acctPartKey;

    @Column(name = "cre_pgm_na")
    private String crePgmNa;

    @Column(name = "cre_uid_cd")
    private String creUidCd;

    @Column(name = "iso_ctry_cd")
    private String isoCtryCd;

    @Column(name = "lgcl_del_da")
    private Instant lgclDelDa;

    @Column(name = "revsn_pgm_na")
    private String revsnPgmNa;

    @Column(name = "revsn_uid_cd")
    private String revsnUidCd;

    @Column(name = "revsn_ut")
    private Instant revsnUt;

    @ManyToOne
    @JoinColumns(
        { @JoinColumn(name = "fed_bkup_wthld_cd", referencedColumnName = "fed_bkup_wthld_cd"), @JoinColumn(name = "iso_ctry_cd", referencedColumnName = "iso_ctry_cd") }
    )
    @JsonIgnoreProperties(value = { "acctFedBkupWthld13624s" }, allowSetters = true)
    private FedBkupWthldCtry13622 fedBkupWthldCtry13622;

    // dw-needle-entity-add-field - dw will add fields here
    public AcctFedBkupWthld13624Id getId() {
        return id;
    }

    public void setId(AcctFedBkupWthld13624Id id) {
        this.id = id;
    }

    public AcctFedBkupWthld13624 id(AcctFedBkupWthld13624Id id) {
        this.id = id;
        return this;
    }

    public Long getAcctId() {
        return this.acctId;
    }

    public AcctFedBkupWthld13624 acctId(Long acctId) {
        this.acctId = acctId;
        return this;
    }

    public void setAcctId(Long acctId) {
        this.acctId = acctId;
    }

    public String getFedBkupWthldCd() {
        return this.fedBkupWthldCd;
    }

    public AcctFedBkupWthld13624 fedBkupWthldCd(String fedBkupWthldCd) {
        this.fedBkupWthldCd = fedBkupWthldCd;
        return this;
    }

    public void setFedBkupWthldCd(String fedBkupWthldCd) {
        this.fedBkupWthldCd = fedBkupWthldCd;
    }

    public Long getAcctPartKey() {
        return this.acctPartKey;
    }

    public AcctFedBkupWthld13624 acctPartKey(Long acctPartKey) {
        this.acctPartKey = acctPartKey;
        return this;
    }

    public void setAcctPartKey(Long acctPartKey) {
        this.acctPartKey = acctPartKey;
    }

    public String getCrePgmNa() {
        return this.crePgmNa;
    }

    public AcctFedBkupWthld13624 crePgmNa(String crePgmNa) {
        this.crePgmNa = crePgmNa;
        return this;
    }

    public void setCrePgmNa(String crePgmNa) {
        this.crePgmNa = crePgmNa;
    }

    public String getCreUidCd() {
        return this.creUidCd;
    }

    public AcctFedBkupWthld13624 creUidCd(String creUidCd) {
        this.creUidCd = creUidCd;
        return this;
    }

    public void setCreUidCd(String creUidCd) {
        this.creUidCd = creUidCd;
    }

    public String getIsoCtryCd() {
        return this.isoCtryCd;
    }

    public AcctFedBkupWthld13624 isoCtryCd(String isoCtryCd) {
        this.isoCtryCd = isoCtryCd;
        return this;
    }

    public void setIsoCtryCd(String isoCtryCd) {
        this.isoCtryCd = isoCtryCd;
    }

    public Instant getLgclDelDa() {
        return this.lgclDelDa;
    }

    public AcctFedBkupWthld13624 lgclDelDa(Instant lgclDelDa) {
        this.lgclDelDa = lgclDelDa;
        return this;
    }

    public void setLgclDelDa(Instant lgclDelDa) {
        this.lgclDelDa = lgclDelDa;
    }

    public String getRevsnPgmNa() {
        return this.revsnPgmNa;
    }

    public AcctFedBkupWthld13624 revsnPgmNa(String revsnPgmNa) {
        this.revsnPgmNa = revsnPgmNa;
        return this;
    }

    public void setRevsnPgmNa(String revsnPgmNa) {
        this.revsnPgmNa = revsnPgmNa;
    }

    public String getRevsnUidCd() {
        return this.revsnUidCd;
    }

    public AcctFedBkupWthld13624 revsnUidCd(String revsnUidCd) {
        this.revsnUidCd = revsnUidCd;
        return this;
    }

    public void setRevsnUidCd(String revsnUidCd) {
        this.revsnUidCd = revsnUidCd;
    }

    public Instant getRevsnUt() {
        return this.revsnUt;
    }

    public AcctFedBkupWthld13624 revsnUt(Instant revsnUt) {
        this.revsnUt = revsnUt;
        return this;
    }

    public void setRevsnUt(Instant revsnUt) {
        this.revsnUt = revsnUt;
    }

    public FedBkupWthldCtry13622 getFedBkupWthldCtry13622() {
        return this.fedBkupWthldCtry13622;
    }

    public AcctFedBkupWthld13624 fedBkupWthldCtry13622(FedBkupWthldCtry13622 fedBkupWthldCtry13622) {
        this.setFedBkupWthldCtry13622(fedBkupWthldCtry13622);
        return this;
    }

    public void setFedBkupWthldCtry13622(FedBkupWthldCtry13622 fedBkupWthldCtry13622) {
        this.fedBkupWthldCtry13622 = fedBkupWthldCtry13622;
    }

    // dw-needle-entity-add-getters-setters - dw will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof AcctFedBkupWthld13624)) {
            return false;
        }
        return id != null && id.equals(((AcctFedBkupWthld13624) o).id);
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return Objects.hashCode(id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "AcctFedBkupWthld13624{" +
            "id=" + getId() +
            ", acctId=" + getAcctId() +
            ", fedBkupWthldCd='" + getFedBkupWthldCd() + "'" +
            ", acctPartKey=" + getAcctPartKey() +
            ", crePgmNa='" + getCrePgmNa() + "'" +
            ", creUidCd='" + getCreUidCd() + "'" +
            ", isoCtryCd='" + getIsoCtryCd() + "'" +
            ", lgclDelDa='" + getLgclDelDa() + "'" +
            ", revsnPgmNa='" + getRevsnPgmNa() + "'" +
            ", revsnUidCd='" + getRevsnUidCd() + "'" +
            ", revsnUt='" + getRevsnUt() + "'" +
            "}";
    }
}
