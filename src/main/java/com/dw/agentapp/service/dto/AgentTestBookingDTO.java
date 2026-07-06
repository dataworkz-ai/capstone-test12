package com.dw.agentapp.service.dto;

import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;

/**
 * A DTO for the {@link com.dw.agentapp.domain.AgentTestBooking} entity.
 */
public class AgentTestBookingDTO implements Serializable {

    private Long id;

    private Long bookingId;

    private String bookingdtl;

    private String bookingtype;

    private Instant createdat;

    private String createdby;

    private AgentTestUserReferralDTO referrer;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getBookingId() {
        return bookingId;
    }

    public void setBookingId(Long bookingId) {
        this.bookingId = bookingId;
    }

    public String getBookingdtl() {
        return bookingdtl;
    }

    public void setBookingdtl(String bookingdtl) {
        this.bookingdtl = bookingdtl;
    }

    public String getBookingtype() {
        return bookingtype;
    }

    public void setBookingtype(String bookingtype) {
        this.bookingtype = bookingtype;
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
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, agentTestBookingDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "AgentTestBookingDTO{" +
            "id=" + getId() +
            ", bookingId=" + getBookingId() +
            ", bookingdtl='" + getBookingdtl() + "'" +
            ", bookingtype='" + getBookingtype() + "'" +
            ", createdat='" + getCreatedat() + "'" +
            ", createdby='" + getCreatedby() + "'" +
            ", referrer=" + getReferrer() +
            "}";
    }
}
