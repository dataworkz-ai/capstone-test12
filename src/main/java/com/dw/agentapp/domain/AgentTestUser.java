package com.dw.agentapp.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.io.Serializable;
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

    @Column(name = "firstname")
    private String firstname;

    @Column(name = "lastname")
    private String lastname;

    @ManyToOne
    @JsonIgnoreProperties(value = { "agentTestUsers" }, allowSetters = true)
    @JoinColumn(name = "accountid")
    private AgentTestAccount account;

    @ManyToOne
    @JsonIgnoreProperties(value = { "billingAgentTestUsers", "agentTestUsers" }, allowSetters = true)
    @JoinColumn(name = "billing_address_id")
    private AgentTestAddress billingAddress;

    @ManyToOne
    @JsonIgnoreProperties(value = { "billingAgentTestUsers", "agentTestUsers" }, allowSetters = true)
    @JoinColumn(name = "shipping_address_id")
    private AgentTestAddress shippingAddress;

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

    public String getFirstname() {
        return this.firstname;
    }

    public AgentTestUser firstname(String firstname) {
        this.firstname = firstname;
        return this;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public String getLastname() {
        return this.lastname;
    }

    public AgentTestUser lastname(String lastname) {
        this.lastname = lastname;
        return this;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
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
            ", firstname='" + getFirstname() + "'" +
            ", lastname='" + getLastname() + "'" +
            "}";
    }
}
