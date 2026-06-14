package com.dw.agentapp.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;
import org.springframework.data.domain.Persistable;

/**
 * A AgentTestAccount.
 */
@Entity
@Table(name = "agent_test_account")
public class AgentTestAccount implements Serializable, Persistable<Long> {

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
    @JsonIgnoreProperties(value = { "account", "billingAddress", "shippingAddress", "agentTestUserReferrals" }, allowSetters = true)
    private Set<AgentTestUser> agentTestUsers = new HashSet<>();

    // dw-needle-entity-add-field - dw will add fields here

    public AgentTestAccount id(Long id) {
        this.id = id;
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDomain() {
        return this.domain;
    }

    public AgentTestAccount domain(String domain) {
        this.domain = domain;
        return this;
    }

    public void setDomain(String domain) {
        this.domain = domain;
    }

    public String getOrganization() {
        return this.organization;
    }

    public AgentTestAccount organization(String organization) {
        this.organization = organization;
        return this;
    }

    public void setOrganization(String organization) {
        this.organization = organization;
    }

    public Set<AgentTestUser> getAgentTestUsers() {
        return this.agentTestUsers;
    }

    public AgentTestAccount agentTestUsers(Set<AgentTestUser> agentTestUsers) {
        this.setAgentTestUsers(agentTestUsers);
        return this;
    }

    public AgentTestAccount addAgentTestUsers(AgentTestUser agentTestUser) {
        this.agentTestUsers.add(agentTestUser);
        agentTestUser.setAccount(this);
        return this;
    }

    public AgentTestAccount removeAgentTestUsers(AgentTestUser agentTestUser) {
        this.agentTestUsers.remove(agentTestUser);
        agentTestUser.setAccount(null);
        return this;
    }

    public void setAgentTestUsers(Set<AgentTestUser> agentTestUsers) {
        if (this.agentTestUsers != null) {
            this.agentTestUsers.forEach(i -> i.setAccount(null));
        }
        if (agentTestUsers != null) {
            agentTestUsers.forEach(i -> i.setAccount(this));
        }
        this.agentTestUsers = agentTestUsers;
    }

    // dw-needle-entity-add-getters-setters - dw will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof AgentTestAccount)) {
            return false;
        }
        return id != null && id.equals(((AgentTestAccount) o).id);
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "AgentTestAccount{" +
            "id=" + getId() +
            ", domain='" + getDomain() + "'" +
            ", organization='" + getOrganization() + "'" +
            "}";
    }
}
