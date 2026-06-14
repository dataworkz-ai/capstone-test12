package com.dw.agentapp.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;
import org.springframework.data.domain.Persistable;

/**
 * A AgentTestUser.
 */
@Entity
@Table(name = "agent_test_user")
public class AgentTestUser implements Serializable, Persistable<Long> {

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

    @Column(name = "email")
    private String email;

    @Column(name = "first_name")
    private String firstName;

    @Column(name = "last_name")
    private String lastName;

    @ManyToOne
    @JsonIgnoreProperties(value = { "agentTestUsers" }, allowSetters = true)
    @JoinColumn(name = "account_id")
    private AgentTestAccount account;

    @ManyToOne
    @JsonIgnoreProperties(value = { "billingAgentTestUsers", "agentTestUsers" }, allowSetters = true)
    @JoinColumn(name = "billing_address_id")
    private AgentTestAddress billingAddress;

    @ManyToOne
    @JsonIgnoreProperties(value = { "billingAgentTestUsers", "agentTestUsers" }, allowSetters = true)
    @JoinColumn(name = "shipping_address_id")
    private AgentTestAddress shippingAddress;

    @OneToMany(mappedBy = "user")
    @JsonIgnoreProperties(value = { "user", "agentTestBookings" }, allowSetters = true)
    private Set<AgentTestUserReferral> agentTestUserReferrals = new HashSet<>();

    // dw-needle-entity-add-field - dw will add fields here

    public AgentTestUser id(Long id) {
        this.id = id;
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEmail() {
        return this.email;
    }

    public AgentTestUser email(String email) {
        this.email = email;
        return this;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getFirstName() {
        return this.firstName;
    }

    public AgentTestUser firstName(String firstName) {
        this.firstName = firstName;
        return this;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return this.lastName;
    }

    public AgentTestUser lastName(String lastName) {
        this.lastName = lastName;
        return this;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public AgentTestAccount getAccount() {
        return this.account;
    }

    public AgentTestUser account(AgentTestAccount agentTestAccount) {
        this.setAccount(agentTestAccount);
        return this;
    }

    public void setAccount(AgentTestAccount agentTestAccount) {
        this.account = agentTestAccount;
    }

    public AgentTestAddress getBillingAddress() {
        return this.billingAddress;
    }

    public AgentTestUser billingAddress(AgentTestAddress agentTestAddress) {
        this.setBillingAddress(agentTestAddress);
        return this;
    }

    public void setBillingAddress(AgentTestAddress agentTestAddress) {
        this.billingAddress = agentTestAddress;
    }

    public AgentTestAddress getShippingAddress() {
        return this.shippingAddress;
    }

    public AgentTestUser shippingAddress(AgentTestAddress agentTestAddress) {
        this.setShippingAddress(agentTestAddress);
        return this;
    }

    public void setShippingAddress(AgentTestAddress agentTestAddress) {
        this.shippingAddress = agentTestAddress;
    }

    public Set<AgentTestUserReferral> getAgentTestUserReferrals() {
        return this.agentTestUserReferrals;
    }

    public AgentTestUser agentTestUserReferrals(Set<AgentTestUserReferral> agentTestUserReferrals) {
        this.setAgentTestUserReferrals(agentTestUserReferrals);
        return this;
    }

    public AgentTestUser addAgentTestUserReferrals(AgentTestUserReferral agentTestUserReferral) {
        this.agentTestUserReferrals.add(agentTestUserReferral);
        agentTestUserReferral.setUser(this);
        return this;
    }

    public AgentTestUser removeAgentTestUserReferrals(AgentTestUserReferral agentTestUserReferral) {
        this.agentTestUserReferrals.remove(agentTestUserReferral);
        agentTestUserReferral.setUser(null);
        return this;
    }

    public void setAgentTestUserReferrals(Set<AgentTestUserReferral> agentTestUserReferrals) {
        if (this.agentTestUserReferrals != null) {
            this.agentTestUserReferrals.forEach(i -> i.setUser(null));
        }
        if (agentTestUserReferrals != null) {
            agentTestUserReferrals.forEach(i -> i.setUser(this));
        }
        this.agentTestUserReferrals = agentTestUserReferrals;
    }

    // dw-needle-entity-add-getters-setters - dw will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof AgentTestUser)) {
            return false;
        }
        return id != null && id.equals(((AgentTestUser) o).id);
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "AgentTestUser{" +
            "id=" + getId() +
            ", email='" + getEmail() + "'" +
            ", firstName='" + getFirstName() + "'" +
            ", lastName='" + getLastName() + "'" +
            "}";
    }
}
