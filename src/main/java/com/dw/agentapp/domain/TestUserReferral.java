package com.dw.agentapp.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.io.Serializable;
import java.time.Instant;
import java.util.HashSet;
import java.util.Set;
import org.springframework.data.domain.Persistable;

/**
 * A TestUserReferral.
 */
@Entity
@Table(name = "api_test_user_referral")
public class TestUserReferral implements Serializable, Persistable<Long> {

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
    private Long isActive;

    @Column(name = "referral_code")
    private String referralCode;

    @ManyToOne
    @JsonIgnoreProperties(value = { "testUserReferrals" }, allowSetters = true)
    @JoinColumn(name = "user_id")
    private AgentTestUsers user;

    @OneToMany(mappedBy = "referrer")
    @JsonIgnoreProperties(value = { "referrer" }, allowSetters = true)
    private Set<TestBookings> testBookings = new HashSet<>();

    // dw-needle-entity-add-field - dw will add fields here

    public Long getReferrerId() {
        return this.referrerId;
    }

    public TestUserReferral referrerId(Long referrerId) {
        this.referrerId = referrerId;
        return this;
    }

    public void setReferrerId(Long referrerId) {
        this.referrerId = referrerId;
    }

    public Instant getCreatedAt() {
        return this.createdAt;
    }

    public TestUserReferral createdAt(Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public TestUserReferral createdBy(String createdBy) {
        this.createdBy = createdBy;
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getExpiresAt() {
        return this.expiresAt;
    }

    public TestUserReferral expiresAt(Instant expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public void setExpiresAt(Instant expiresAt) {
        this.expiresAt = expiresAt;
    }

    public Long getIsActive() {
        return this.isActive;
    }

    public TestUserReferral isActive(Long isActive) {
        this.isActive = isActive;
        return this;
    }

    public void setIsActive(Long isActive) {
        this.isActive = isActive;
    }

    public String getReferralCode() {
        return this.referralCode;
    }

    public TestUserReferral referralCode(String referralCode) {
        this.referralCode = referralCode;
        return this;
    }

    public void setReferralCode(String referralCode) {
        this.referralCode = referralCode;
    }

    public AgentTestUsers getUser() {
        return this.user;
    }

    public TestUserReferral user(AgentTestUsers agentTestUsers) {
        this.setUser(agentTestUsers);
        return this;
    }

    public void setUser(AgentTestUsers agentTestUsers) {
        this.user = agentTestUsers;
    }

    public Set<TestBookings> getTestBookings() {
        return this.testBookings;
    }

    public TestUserReferral testBookings(Set<TestBookings> testBookings) {
        this.setTestBookings(testBookings);
        return this;
    }

    public TestUserReferral addTestBookings(TestBookings testBookings) {
        this.testBookings.add(testBookings);
        testBookings.setReferrer(this);
        return this;
    }

    public TestUserReferral removeTestBookings(TestBookings testBookings) {
        this.testBookings.remove(testBookings);
        testBookings.setReferrer(null);
        return this;
    }

    public void setTestBookings(Set<TestBookings> testBookings) {
        if (this.testBookings != null) {
            this.testBookings.forEach(i -> i.setReferrer(null));
        }
        if (testBookings != null) {
            testBookings.forEach(i -> i.setReferrer(this));
        }
        this.testBookings = testBookings;
    }

    // dw-needle-entity-add-getters-setters - dw will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TestUserReferral)) {
            return false;
        }
        return referrerId != null && referrerId.equals(((TestUserReferral) o).referrerId);
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "TestUserReferral{" +
            "referrerId=" + getReferrerId() +
            ", createdAt='" + getCreatedAt() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", expiresAt='" + getExpiresAt() + "'" +
            ", isActive=" + getIsActive() +
            ", referralCode='" + getReferralCode() + "'" +
            "}";
    }
}
