package com.dw.agentapp.service.dto;

import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;

/**
 * A DTO for the {@link com.dw.agentapp.domain.AcctFedBkupWthld13624} entity.
 */
public class AcctFedBkupWthld13624DTO implements Serializable {

    private Long acctId;

    private String fedBkupWthldCd;

    private Long acctPartKey;

    private String crePgmNa;

    private String creUidCd;

    private String isoCtryCd;

    private Instant lgclDelDa;

    private String revsnPgmNa;

    private String revsnUidCd;

    private Instant revsnUt;

    private FedBkupWthldCtry13622DTO fedBkupWthldCtry13622;

    public Long getAcctId() {
        return acctId;
    }

    public void setAcctId(Long acctId) {
        this.acctId = acctId;
    }

    public String getFedBkupWthldCd() {
        return fedBkupWthldCd;
    }

    public void setFedBkupWthldCd(String fedBkupWthldCd) {
        this.fedBkupWthldCd = fedBkupWthldCd;
    }

    public Long getAcctPartKey() {
        return acctPartKey;
    }

    public void setAcctPartKey(Long acctPartKey) {
        this.acctPartKey = acctPartKey;
    }

    public String getCrePgmNa() {
        return crePgmNa;
    }

    public void setCrePgmNa(String crePgmNa) {
        this.crePgmNa = crePgmNa;
    }

    public String getCreUidCd() {
        return creUidCd;
    }

    public void setCreUidCd(String creUidCd) {
        this.creUidCd = creUidCd;
    }

    public String getIsoCtryCd() {
        return isoCtryCd;
    }

    public void setIsoCtryCd(String isoCtryCd) {
        this.isoCtryCd = isoCtryCd;
    }

    public Instant getLgclDelDa() {
        return lgclDelDa;
    }

    public void setLgclDelDa(Instant lgclDelDa) {
        this.lgclDelDa = lgclDelDa;
    }

    public String getRevsnPgmNa() {
        return revsnPgmNa;
    }

    public void setRevsnPgmNa(String revsnPgmNa) {
        this.revsnPgmNa = revsnPgmNa;
    }

    public String getRevsnUidCd() {
        return revsnUidCd;
    }

    public void setRevsnUidCd(String revsnUidCd) {
        this.revsnUidCd = revsnUidCd;
    }

    public Instant getRevsnUt() {
        return revsnUt;
    }

    public void setRevsnUt(Instant revsnUt) {
        this.revsnUt = revsnUt;
    }

    public FedBkupWthldCtry13622DTO getFedBkupWthldCtry13622() {
        return fedBkupWthldCtry13622;
    }

    public void setFedBkupWthldCtry13622(FedBkupWthldCtry13622DTO fedBkupWthldCtry13622) {
        this.fedBkupWthldCtry13622 = fedBkupWthldCtry13622;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof AcctFedBkupWthld13624DTO)) {
            return false;
        }

        AcctFedBkupWthld13624DTO acctFedBkupWthld13624DTO = (AcctFedBkupWthld13624DTO) o;
        if (this.acctId == null && this.fedBkupWthldCd == null) {
            return false;
        }
        return (
            Objects.equals(this.acctId, acctFedBkupWthld13624DTO.acctId) &&
            Objects.equals(this.fedBkupWthldCd, acctFedBkupWthld13624DTO.fedBkupWthldCd)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.acctId, this.fedBkupWthldCd);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "AcctFedBkupWthld13624DTO{" +
            "acctId=" + getAcctId() +
            ", fedBkupWthldCd='" + getFedBkupWthldCd() + "'" +
            ", acctPartKey=" + getAcctPartKey() +
            ", crePgmNa='" + getCrePgmNa() + "'" +
            ", creUidCd='" + getCreUidCd() + "'" +
            ", isoCtryCd='" + getIsoCtryCd() + "'" +
            ", lgclDelDa='" + getLgclDelDa() + "'" +
            ", revsnPgmNa='" + getRevsnPgmNa() + "'" +
            ", revsnUidCd='" + getRevsnUidCd() + "'" +
            ", revsnUt='" + getRevsnUt() + "'" +
            ", fedBkupWthldCtry13622='" + getFedBkupWthldCtry13622() + "'" +
            "}";
    }
}
