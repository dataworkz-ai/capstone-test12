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
        return this.id;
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
    @Column(name = "id")
    private Long id;

    @Column(name = "booking_id")
    private Long bookingId;

    @Column(name = "bookingdtl")
    private String bookingdtl;

    @Column(name = "bookingtype")
    private String bookingtype;

    @Column(name = "createdat")
    private Instant createdat;

    @Column(name = "createdby")
    private String createdby;

    @ManyToOne
    @JsonIgnoreProperties(value = { "agentTestBookings" }, allowSetters = true)
    @JoinColumn(name = "referrerid")
    private AgentTestUserReferral referrer;

    // dw-needle-entity-add-field - dw will add fields here

    public AgentTestBooking id(Long id) {
        this.id = id;
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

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

    public String getBookingdtl() {
        return this.bookingdtl;
    }

    public AgentTestBooking bookingdtl(String bookingdtl) {
        this.bookingdtl = bookingdtl;
        return this;
    }

    public void setBookingdtl(String bookingdtl) {
        this.bookingdtl = bookingdtl;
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

    public Instant getCreatedat() {
        return this.createdat;
    }

    public AgentTestBooking createdat(Instant createdat) {
        this.createdat = createdat;
        return this;
    }

    public void setCreatedat(Instant createdat) {
        this.createdat = createdat;
    }

    public String getCreatedby() {
        return this.createdby;
    }

    public AgentTestBooking createdby(String createdby) {
        this.createdby = createdby;
        return this;
    }

    public void setCreatedby(String createdby) {
        this.createdby = createdby;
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
        return id != null && id.equals(((AgentTestBooking) o).id);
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
            "id=" + getId() +
            ", bookingId=" + getBookingId() +
            ", bookingdtl='" + getBookingdtl() + "'" +
            ", bookingtype='" + getBookingtype() + "'" +
            ", createdat='" + getCreatedat() + "'" +
            ", createdby='" + getCreatedby() + "'" +
            "}";
    }
}
