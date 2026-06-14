package com.dw.agentapp.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.io.Serializable;
import java.time.Instant;
import org.springframework.data.domain.Persistable;

/**
 * A AgentTestBooking.
 */
@Entity
@Table(name = "agent_test_booking")
public class AgentTestBooking implements Serializable, Persistable<Long> {

    private static final long serialVersionUID = 1L;

    // Persistable support: tells Spring Data JPA to always call persist() (INSERT)
    // instead of merge() (UPDATE) when the entity is new, even when an ID is already set.
    @Transient
    private boolean isNew = true;

    @Override
    public Long getId() {
        return this.bookingId;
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
    @Column(name = "booking_id")
    private Long bookingId;

    @Column(name = "booking_dtl")
    private String bookingDtl;

    @Column(name = "bookingtype")
    private String bookingtype;

    @Column(name = "created_at")
    private Instant createdAt;

    @Column(name = "created_by")
    private String createdBy;

    @ManyToOne
    @JsonIgnoreProperties(value = { "user", "agentTestBookings" }, allowSetters = true)
    @JoinColumn(name = "referrer_id")
    private AgentTestUserReferral referrer;

    // dw-needle-entity-add-field - dw will add fields here

    public Long getBookingId() {
        return this.bookingId;
    }

    public AgentTestBooking bookingId(Long bookingId) {
        this.bookingId = bookingId;
        return this;
    }

    public void setBookingId(Long bookingId) {
        this.bookingId = bookingId;
    }

    public String getBookingDtl() {
        return this.bookingDtl;
    }

    public AgentTestBooking bookingDtl(String bookingDtl) {
        this.bookingDtl = bookingDtl;
        return this;
    }

    public void setBookingDtl(String bookingDtl) {
        this.bookingDtl = bookingDtl;
    }

    public String getBookingtype() {
        return this.bookingtype;
    }

    public AgentTestBooking bookingtype(String bookingtype) {
        this.bookingtype = bookingtype;
        return this;
    }

    public void setBookingtype(String bookingtype) {
        this.bookingtype = bookingtype;
    }

    public Instant getCreatedAt() {
        return this.createdAt;
    }

    public AgentTestBooking createdAt(Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public AgentTestBooking createdBy(String createdBy) {
        this.createdBy = createdBy;
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public AgentTestUserReferral getReferrer() {
        return this.referrer;
    }

    public AgentTestBooking referrer(AgentTestUserReferral agentTestUserReferral) {
        this.setReferrer(agentTestUserReferral);
        return this;
    }

    public void setReferrer(AgentTestUserReferral agentTestUserReferral) {
        this.referrer = agentTestUserReferral;
    }

    // dw-needle-entity-add-getters-setters - dw will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof AgentTestBooking)) {
            return false;
        }
        return bookingId != null && bookingId.equals(((AgentTestBooking) o).bookingId);
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "AgentTestBooking{" +
            "bookingId=" + getBookingId() +
            ", bookingDtl='" + getBookingDtl() + "'" +
            ", bookingtype='" + getBookingtype() + "'" +
            ", createdAt='" + getCreatedAt() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            "}";
    }
}
