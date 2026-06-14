package com.dw.agentapp.service.dto;

import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;

/**
 * A DTO for the {@link com.dw.agentapp.domain.AgentTestBooking} entity.
 */
public class AgentTestBookingDTO implements Serializable {

    private Long bookingId;

    private String bookingDtl;

    private String bookingtype;

    private Instant createdAt;

    private String createdBy;

    private AgentTestUserReferralDTO referrer;

    public Long getBookingId() {
        return bookingId;
    }

    public void setBookingId(Long bookingId) {
        this.bookingId = bookingId;
    }

    public String getBookingDtl() {
        return bookingDtl;
    }

    public void setBookingDtl(String bookingDtl) {
        this.bookingDtl = bookingDtl;
    }

    public String getBookingtype() {
        return bookingtype;
    }

    public void setBookingtype(String bookingtype) {
        this.bookingtype = bookingtype;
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

    public AgentTestUserReferralDTO getReferrer() {
        return referrer;
    }

    public void setReferrer(AgentTestUserReferralDTO referrer) {
        this.referrer = referrer;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof AgentTestBookingDTO)) {
            return false;
        }

        AgentTestBookingDTO agentTestBookingDTO = (AgentTestBookingDTO) o;
        if (this.bookingId == null) {
            return false;
        }
        return Objects.equals(this.bookingId, agentTestBookingDTO.bookingId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.bookingId);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "AgentTestBookingDTO{" +
            "bookingId=" + getBookingId() +
            ", bookingDtl='" + getBookingDtl() + "'" +
            ", bookingtype='" + getBookingtype() + "'" +
            ", createdAt='" + getCreatedAt() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", referrer=" + getReferrer() +
            "}";
    }
}
