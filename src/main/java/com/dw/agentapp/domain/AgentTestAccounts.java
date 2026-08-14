package com.dw.agentapp.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;
import org.springframework.data.domain.Persistable;

/**
 * A AgentTestAccounts.
 */
@Entity
@Table(name = "api_agent_test_accounts")
public class AgentTestAccounts implements Serializable, Persistable<Long> {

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

    @Column(name = "domain")
    private String domain;

    @Column(name = "organization")
    private String organization;

    @OneToMany(mappedBy = "account")
    @JsonIgnoreProperties(value = { "account" }, allowSetters = true)
    private Set<AgentTestAddress> agentTestAddresses = new HashSet<>();

    // dw-needle-entity-add-field - dw will add fields here

    public AgentTestAccounts id(Long id) {
        this.id = id;
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDomain() {
        return this.domain;
    }

    public AgentTestAccounts domain(String domain) {
        this.domain = domain;
        return this;
    }

    public void setDomain(String domain) {
        this.domain = domain;
    }

    public String getOrganization() {
        return this.organization;
    }

    public AgentTestAccounts organization(String organization) {
        this.organization = organization;
        return this;
    }

    public void setOrganization(String organization) {
        this.organization = organization;
    }

    public Set<AgentTestAddress> getAgentTestAddresses() {
        return this.agentTestAddresses;
    }

    public AgentTestAccounts agentTestAddresses(Set<AgentTestAddress> agentTestAddresses) {
        this.setAgentTestAddresses(agentTestAddresses);
        return this;
    }

    public AgentTestAccounts addAgentTestAddresses(AgentTestAddress agentTestAddress) {
        this.agentTestAddresses.add(agentTestAddress);
        agentTestAddress.setAccount(this);
        return this;
    }

    public AgentTestAccounts removeAgentTestAddresses(AgentTestAddress agentTestAddress) {
        this.agentTestAddresses.remove(agentTestAddress);
        agentTestAddress.setAccount(null);
        return this;
    }

    public void setAgentTestAddresses(Set<AgentTestAddress> agentTestAddresses) {
        if (this.agentTestAddresses != null) {
            this.agentTestAddresses.forEach(i -> i.setAccount(null));
        }
        if (agentTestAddresses != null) {
            agentTestAddresses.forEach(i -> i.setAccount(this));
        }
        this.agentTestAddresses = agentTestAddresses;
    }

    // dw-needle-entity-add-getters-setters - dw will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof AgentTestAccounts)) {
            return false;
        }
        return id != null && id.equals(((AgentTestAccounts) o).id);
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "AgentTestAccounts{" +
            "id=" + getId() +
            ", domain='" + getDomain() + "'" +
            ", organization='" + getOrganization() + "'" +
            "}";
    }
}
