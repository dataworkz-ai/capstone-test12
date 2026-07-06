package com.dw.agentapp.service.dto;

import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;

/**
 * A DTO for the {@link com.dw.agentapp.domain.AgentTestUserReferral} entity.
 */
public class AgentTestUserReferralDTO implements Serializable {

    private Long referrerid;

    private Instant createdat;

    private String createdby;

    private Instant expiresat;

    private String isactive;

    private String referralcode;

    public Long getReferrerid() {
        return referrerid;
    }

    public void setReferrerid(Long referrerid) {
        this.referrerid = referrerid;
    }

    public Instant getCreatedat() {
        return createdat;
    }

    public void setCreatedat(Instant createdat) {
        this.createdat = createdat;
    }

    public String getCreatedby() {
        return createdby;
    }

    public void setCreatedby(String createdby) {
        this.createdby = createdby;
    }

    public Instant getExpiresat() {
        return expiresat;
    }

    public void setExpiresat(Instant expiresat) {
        this.expiresat = expiresat;
    }

    public String getIsactive() {
        return isactive;
    }

    public void setIsactive(String isactive) {
        this.isactive = isactive;
    }

    public String getReferralcode() {
        return referralcode;
    }

    public void setReferralcode(String referralcode) {
        this.referralcode = referralcode;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof AgentTestUserReferralDTO)) {
            return false;
        }

        AgentTestUserReferralDTO agentTestUserReferralDTO = (AgentTestUserReferralDTO) o;
        if (this.referrerid == null) {
            return false;
        }
        return Objects.equals(this.referrerid, agentTestUserReferralDTO.referrerid);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.referrerid);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "AgentTestUserReferralDTO{" +
            "referrerid=" + getReferrerid() +
            ", createdat='" + getCreatedat() + "'" +
            ", createdby='" + getCreatedby() + "'" +
            ", expiresat='" + getExpiresat() + "'" +
            ", isactive='" + getIsactive() + "'" +
            ", referralcode='" + getReferralcode() + "'" +
            "}";
    }
}
