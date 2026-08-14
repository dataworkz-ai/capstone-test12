package com.dw.agentapp.service.dto;

import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;

/**
 * A DTO for the {@link com.dw.agentapp.domain.TestUserReferral} entity.
 */
public class TestUserReferralDTO implements Serializable {

    private Long referrerId;

    private Instant createdAt;

    private String createdBy;

    private Instant expiresAt;

    private Long isActive;

    private String referralCode;

    private AgentTestUsersDTO user;

    public Long getReferrerId() {
        return referrerId;
    }

    public void setReferrerId(Long referrerId) {
        this.referrerId = referrerId;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(Instant expiresAt) {
        this.expiresAt = expiresAt;
    }

    public Long getIsActive() {
        return isActive;
    }

    public void setIsActive(Long isActive) {
        this.isActive = isActive;
    }

    public String getReferralCode() {
        return referralCode;
    }

    public void setReferralCode(String referralCode) {
        this.referralCode = referralCode;
    }

    public AgentTestUsersDTO getUser() {
        return user;
    }

    public void setUser(AgentTestUsersDTO user) {
        this.user = user;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TestUserReferralDTO)) {
            return false;
        }

        TestUserReferralDTO testUserReferralDTO = (TestUserReferralDTO) o;
        if (this.referrerId == null) {
            return false;
        }
        return Objects.equals(this.referrerId, testUserReferralDTO.referrerId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.referrerId);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "TestUserReferralDTO{" +
            "referrerId=" + getReferrerId() +
            ", createdAt='" + getCreatedAt() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", expiresAt='" + getExpiresAt() + "'" +
            ", isActive=" + getIsActive() +
            ", referralCode='" + getReferralCode() + "'" +
            ", user=" + getUser() +
            "}";
    }
}
