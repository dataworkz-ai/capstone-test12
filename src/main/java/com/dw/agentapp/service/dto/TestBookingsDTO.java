package com.dw.agentapp.service.dto;

import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;

/**
 * A DTO for the {@link com.dw.agentapp.domain.TestBookings} entity.
 */
public class TestBookingsDTO implements Serializable {

    private Long bookingId;

    private String bookingDtl;

    private String bookingtype;

    private Instant createdAt;

    private String createdBy;

    private TestUserReferralDTO referrer;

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

    public TestUserReferralDTO getReferrer() {
        return referrer;
    }

    public void setReferrer(TestUserReferralDTO referrer) {
        this.referrer = referrer;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TestBookingsDTO)) {
            return false;
        }

        TestBookingsDTO testBookingsDTO = (TestBookingsDTO) o;
        if (this.bookingId == null) {
            return false;
        }
        return Objects.equals(this.bookingId, testBookingsDTO.bookingId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.bookingId);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "TestBookingsDTO{" +
            "bookingId=" + getBookingId() +
            ", bookingDtl='" + getBookingDtl() + "'" +
            ", bookingtype='" + getBookingtype() + "'" +
            ", createdAt='" + getCreatedAt() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", referrer=" + getReferrer() +
            "}";
    }
}
