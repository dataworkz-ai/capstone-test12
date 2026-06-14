package com.dw.agentapp.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.io.Serializable;
import java.time.Instant;
import java.util.HashSet;
import java.util.Set;
import org.springframework.data.domain.Persistable;

/**
 * A AgentTestUserReferral.
 */
@Entity
@Table(name = "agent_test_user_referral")
public class AgentTestUserReferral implements Serializable, Persistable<Long> {

    private static final long serialVersionUID = 1L;

    // Persistable support: tells Spring Data JPA to always call persist() (INSERT)
    // instead of merge() (UPDATE) when the entity is new, even when an ID is already set.
    @Transient
    private boolean isNew = true;

    @Override
    public Long getId() {
        return this.referrerId;
    }

    @Override
    public boolean isNew() {
        return isNew;
    }

    @PostPersist
    @PostLoad
    void markNotNew() {
        this.isNew = false;
    }

    @Id
    @Column(name = "referrer_id")
    private Long referrerId;

    @Column(name = "created_at")
    private Instant createdAt;

    @Column(name = "created_by")
    private String createdBy;

    @Column(name = "expires_at")
    private Instant expiresAt;

    @Column(name = "is_active")
    private Boolean isActive;

    @Column(name = "referral_code")
    private String referralCode;

    @ManyToOne
    @JsonIgnoreProperties(value = { "account", "billingAddress", "shippingAddress", "agentTestUserReferrals" }, allowSetters = true)
    @JoinColumn(name = "user_id")
    private AgentTestUser user;

    @OneToMany(mappedBy = "referrer")
    @JsonIgnoreProperties(value = { "referrer" }, allowSetters = true)
    private Set<AgentTestBooking> agentTestBookings = new HashSet<>();

    // dw-needle-entity-add-field - dw will add fields here

    public Long getReferrerId() {
        return this.referrerId;
    }

    public AgentTestUserReferral referrerId(Long referrerId) {
        this.referrerId = referrerId;
        return this;
    }

    public void setReferrerId(Long referrerId) {
        this.referrerId = referrerId;
    }

    public Instant getCreatedAt() {
        return this.createdAt;
    }

    public AgentTestUserReferral createdAt(Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public AgentTestUserReferral createdBy(String createdBy) {
        this.createdBy = createdBy;
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getExpiresAt() {
        return this.expiresAt;
    }

    public AgentTestUserReferral expiresAt(Instant expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public void setExpiresAt(Instant expiresAt) {
        this.expiresAt = expiresAt;
    }

    public Boolean getIsActive() {
        return this.isActive;
    }

    public AgentTestUserReferral isActive(Boolean isActive) {
        this.isActive = isActive;
        return this;
    }

    public void setIsActive(Boolean isActive) {
        this.isActive = isActive;
    }

    public String getReferralCode() {
        return this.referralCode;
    }

    public AgentTestUserReferral referralCode(String referralCode) {
        this.referralCode = referralCode;
        return this;
    }

    public void setReferralCode(String referralCode) {
        this.referralCode = referralCode;
    }

    public AgentTestUser getUser() {
        return this.user;
    }

    public AgentTestUserReferral user(AgentTestUser agentTestUser) {
        this.setUser(agentTestUser);
        return this;
    }

    public void setUser(AgentTestUser agentTestUser) {
        this.user = agentTestUser;
    }

    public Set<AgentTestBooking> getAgentTestBookings() {
        return this.agentTestBookings;
    }

    public AgentTestUserReferral agentTestBookings(Set<AgentTestBooking> agentTestBookings) {
        this.setAgentTestBookings(agentTestBookings);
        return this;
    }

    public AgentTestUserReferral addAgentTestBookings(AgentTestBooking agentTestBooking) {
        this.agentTestBookings.add(agentTestBooking);
        agentTestBooking.setReferrer(this);
        return this;
    }

    public AgentTestUserReferral removeAgentTestBookings(AgentTestBooking agentTestBooking) {
        this.agentTestBookings.remove(agentTestBooking);
        agentTestBooking.setReferrer(null);
        return this;
    }

    public void setAgentTestBookings(Set<AgentTestBooking> agentTestBookings) {
        if (this.agentTestBookings != null) {
            this.agentTestBookings.forEach(i -> i.setReferrer(null));
        }
        if (agentTestBookings != null) {
            agentTestBookings.forEach(i -> i.setReferrer(this));
        }
        this.agentTestBookings = agentTestBookings;
    }

    // dw-needle-entity-add-getters-setters - dw will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof AgentTestUserReferral)) {
            return false;
        }
        return referrerId != null && referrerId.equals(((AgentTestUserReferral) o).referrerId);
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "AgentTestUserReferral{" +
            "referrerId=" + getReferrerId() +
            ", createdAt='" + getCreatedAt() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", expiresAt='" + getExpiresAt() + "'" +
            ", isActive='" + getIsActive() + "'" +
            ", referralCode='" + getReferralCode() + "'" +
            "}";
    }
}
