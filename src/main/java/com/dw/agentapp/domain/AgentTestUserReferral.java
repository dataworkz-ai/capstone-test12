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
        return this.referrerid;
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
    @Column(name = "referrerid")
    private Long referrerid;

    @Column(name = "createdat")
    private Instant createdat;

    @Column(name = "createdby")
    private String createdby;

    @Column(name = "expiresat")
    private Instant expiresat;

    @Column(name = "isactive")
    private String isactive;

    @Column(name = "referralcode")
    private String referralcode;

    @OneToMany(mappedBy = "referrer")
    @JsonIgnoreProperties(value = { "referrer" }, allowSetters = true)
    private Set<AgentTestBooking> agentTestBookings = new HashSet<>();

    // dw-needle-entity-add-field - dw will add fields here

    public Long getReferrerid() {
        return this.referrerid;
    }

    public AgentTestUserReferral referrerid(Long referrerid) {
        this.referrerid = referrerid;
        return this;
    }

    public void setReferrerid(Long referrerid) {
        this.referrerid = referrerid;
    }

    public Instant getCreatedat() {
        return this.createdat;
    }

    public AgentTestUserReferral createdat(Instant createdat) {
        this.createdat = createdat;
        return this;
    }

    public void setCreatedat(Instant createdat) {
        this.createdat = createdat;
    }

    public String getCreatedby() {
        return this.createdby;
    }

    public AgentTestUserReferral createdby(String createdby) {
        this.createdby = createdby;
        return this;
    }

    public void setCreatedby(String createdby) {
        this.createdby = createdby;
    }

    public Instant getExpiresat() {
        return this.expiresat;
    }

    public AgentTestUserReferral expiresat(Instant expiresat) {
        this.expiresat = expiresat;
        return this;
    }

    public void setExpiresat(Instant expiresat) {
        this.expiresat = expiresat;
    }

    public String getIsactive() {
        return this.isactive;
    }

    public AgentTestUserReferral isactive(String isactive) {
        this.isactive = isactive;
        return this;
    }

    public void setIsactive(String isactive) {
        this.isactive = isactive;
    }

    public String getReferralcode() {
        return this.referralcode;
    }

    public AgentTestUserReferral referralcode(String referralcode) {
        this.referralcode = referralcode;
        return this;
    }

    public void setReferralcode(String referralcode) {
        this.referralcode = referralcode;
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
        return referrerid != null && referrerid.equals(((AgentTestUserReferral) o).referrerid);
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
            "referrerid=" + getReferrerid() +
            ", createdat='" + getCreatedat() + "'" +
            ", createdby='" + getCreatedby() + "'" +
            ", expiresat='" + getExpiresat() + "'" +
            ", isactive='" + getIsactive() + "'" +
            ", referralcode='" + getReferralcode() + "'" +
            "}";
    }
}
