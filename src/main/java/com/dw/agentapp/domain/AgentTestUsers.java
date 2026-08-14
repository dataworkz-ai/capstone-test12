package com.dw.agentapp.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;
import org.springframework.data.domain.Persistable;

/**
 * A AgentTestUsers.
 */
@Entity
@Table(name = "api_agent_test_users")
public class AgentTestUsers implements Serializable, Persistable<Long> {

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

    @Column(name = "billing_address_id")
    private Long billingAddressId;

    @Column(name = "email")
    private String email;

    @Column(name = "first_name")
    private String firstName;

    @Column(name = "last_name")
    private String lastName;

    @Column(name = "shipping_address_id")
    private Long shippingAddressId;

    @OneToMany(mappedBy = "user")
    @JsonIgnoreProperties(value = { "user", "testBookings" }, allowSetters = true)
    private Set<TestUserReferral> testUserReferrals = new HashSet<>();

    // dw-needle-entity-add-field - dw will add fields here

    public AgentTestUsers id(Long id) {
        this.id = id;
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getBillingAddressId() {
        return this.billingAddressId;
    }

    public AgentTestUsers billingAddressId(Long billingAddressId) {
        this.billingAddressId = billingAddressId;
        return this;
    }

    public void setBillingAddressId(Long billingAddressId) {
        this.billingAddressId = billingAddressId;
    }

    public String getEmail() {
        return this.email;
    }

    public AgentTestUsers email(String email) {
        this.email = email;
        return this;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getFirstName() {
        return this.firstName;
    }

    public AgentTestUsers firstName(String firstName) {
        this.firstName = firstName;
        return this;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return this.lastName;
    }

    public AgentTestUsers lastName(String lastName) {
        this.lastName = lastName;
        return this;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public Long getShippingAddressId() {
        return this.shippingAddressId;
    }

    public AgentTestUsers shippingAddressId(Long shippingAddressId) {
        this.shippingAddressId = shippingAddressId;
        return this;
    }

    public void setShippingAddressId(Long shippingAddressId) {
        this.shippingAddressId = shippingAddressId;
    }

    public Set<TestUserReferral> getTestUserReferrals() {
        return this.testUserReferrals;
    }

    public AgentTestUsers testUserReferrals(Set<TestUserReferral> testUserReferrals) {
        this.setTestUserReferrals(testUserReferrals);
        return this;
    }

    public AgentTestUsers addTestUserReferrals(TestUserReferral testUserReferral) {
        this.testUserReferrals.add(testUserReferral);
        testUserReferral.setUser(this);
        return this;
    }

    public AgentTestUsers removeTestUserReferrals(TestUserReferral testUserReferral) {
        this.testUserReferrals.remove(testUserReferral);
        testUserReferral.setUser(null);
        return this;
    }

    public void setTestUserReferrals(Set<TestUserReferral> testUserReferrals) {
        if (this.testUserReferrals != null) {
            this.testUserReferrals.forEach(i -> i.setUser(null));
        }
        if (testUserReferrals != null) {
            testUserReferrals.forEach(i -> i.setUser(this));
        }
        this.testUserReferrals = testUserReferrals;
    }

    // dw-needle-entity-add-getters-setters - dw will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof AgentTestUsers)) {
            return false;
        }
        return id != null && id.equals(((AgentTestUsers) o).id);
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "AgentTestUsers{" +
            "id=" + getId() +
            ", billingAddressId=" + getBillingAddressId() +
            ", email='" + getEmail() + "'" +
            ", firstName='" + getFirstName() + "'" +
            ", lastName='" + getLastName() + "'" +
            ", shippingAddressId=" + getShippingAddressId() +
            "}";
    }
}
