package com.dw.agentapp.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;
import org.springframework.data.domain.Persistable;

/**
 * A AgentTestAddress.
 */
@Entity
@Table(name = "agent_test_address")
public class AgentTestAddress implements Serializable, Persistable<Long> {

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

    @Column(name = "city")
    private String city;

    @Column(name = "country")
    private String country;

    @Column(name = "line_1")
    private String line1;

    @Column(name = "line_2")
    private String line2;

    @Column(name = "state")
    private String state;

    @Column(name = "zip")
    private String zip;

    @OneToMany(mappedBy = "billingAddress")
    @JsonIgnoreProperties(value = { "account", "billingAddress", "shippingAddress", "agentTestUserReferrals" }, allowSetters = true)
    private Set<AgentTestUser> billingAgentTestUsers = new HashSet<>();

    @OneToMany(mappedBy = "shippingAddress")
    @JsonIgnoreProperties(value = { "account", "billingAddress", "shippingAddress", "agentTestUserReferrals" }, allowSetters = true)
    private Set<AgentTestUser> agentTestUsers = new HashSet<>();

    // dw-needle-entity-add-field - dw will add fields here

    public AgentTestAddress id(Long id) {
        this.id = id;
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCity() {
        return this.city;
    }

    public AgentTestAddress city(String city) {
        this.city = city;
        return this;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getCountry() {
        return this.country;
    }

    public AgentTestAddress country(String country) {
        this.country = country;
        return this;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getLine1() {
        return this.line1;
    }

    public AgentTestAddress line1(String line1) {
        this.line1 = line1;
        return this;
    }

    public void setLine1(String line1) {
        this.line1 = line1;
    }

    public String getLine2() {
        return this.line2;
    }

    public AgentTestAddress line2(String line2) {
        this.line2 = line2;
        return this;
    }

    public void setLine2(String line2) {
        this.line2 = line2;
    }

    public String getState() {
        return this.state;
    }

    public AgentTestAddress state(String state) {
        this.state = state;
        return this;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getZip() {
        return this.zip;
    }

    public AgentTestAddress zip(String zip) {
        this.zip = zip;
        return this;
    }

    public void setZip(String zip) {
        this.zip = zip;
    }

    public Set<AgentTestUser> getBillingAgentTestUsers() {
        return this.billingAgentTestUsers;
    }

    public AgentTestAddress billingAgentTestUsers(Set<AgentTestUser> agentTestUsers) {
        this.setBillingAgentTestUsers(agentTestUsers);
        return this;
    }

    public AgentTestAddress addBillingAgentTestUsers(AgentTestUser agentTestUser) {
        this.billingAgentTestUsers.add(agentTestUser);
        agentTestUser.setBillingAddress(this);
        return this;
    }

    public AgentTestAddress removeBillingAgentTestUsers(AgentTestUser agentTestUser) {
        this.billingAgentTestUsers.remove(agentTestUser);
        agentTestUser.setBillingAddress(null);
        return this;
    }

    public void setBillingAgentTestUsers(Set<AgentTestUser> agentTestUsers) {
        if (this.billingAgentTestUsers != null) {
            this.billingAgentTestUsers.forEach(i -> i.setBillingAddress(null));
        }
        if (agentTestUsers != null) {
            agentTestUsers.forEach(i -> i.setBillingAddress(this));
        }
        this.billingAgentTestUsers = agentTestUsers;
    }

    public Set<AgentTestUser> getAgentTestUsers() {
        return this.agentTestUsers;
    }

    public AgentTestAddress agentTestUsers(Set<AgentTestUser> agentTestUsers) {
        this.setAgentTestUsers(agentTestUsers);
        return this;
    }

    public AgentTestAddress addAgentTestUsers(AgentTestUser agentTestUser) {
        this.agentTestUsers.add(agentTestUser);
        agentTestUser.setShippingAddress(this);
        return this;
    }

    public AgentTestAddress removeAgentTestUsers(AgentTestUser agentTestUser) {
        this.agentTestUsers.remove(agentTestUser);
        agentTestUser.setShippingAddress(null);
        return this;
    }

    public void setAgentTestUsers(Set<AgentTestUser> agentTestUsers) {
        if (this.agentTestUsers != null) {
            this.agentTestUsers.forEach(i -> i.setShippingAddress(null));
        }
        if (agentTestUsers != null) {
            agentTestUsers.forEach(i -> i.setShippingAddress(this));
        }
        this.agentTestUsers = agentTestUsers;
    }

    // dw-needle-entity-add-getters-setters - dw will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof AgentTestAddress)) {
            return false;
        }
        return id != null && id.equals(((AgentTestAddress) o).id);
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "AgentTestAddress{" +
            "id=" + getId() +
            ", city='" + getCity() + "'" +
            ", country='" + getCountry() + "'" +
            ", line1='" + getLine1() + "'" +
            ", line2='" + getLine2() + "'" +
            ", state='" + getState() + "'" +
            ", zip='" + getZip() + "'" +
            "}";
    }
}
