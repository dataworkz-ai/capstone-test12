package com.dw.agentapp.service.dto;

import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the {@link com.dw.agentapp.domain.AgentTestAccounts} entity.
 */
public class AgentTestAccountsDTO implements Serializable {

    private Long id;

    private String domain;

    private String organization;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDomain() {
        return domain;
    }

    public void setDomain(String domain) {
        this.domain = domain;
    }

    public String getOrganization() {
        return organization;
    }

    public void setOrganization(String organization) {
        this.organization = organization;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof AgentTestAccountsDTO)) {
            return false;
        }

        AgentTestAccountsDTO agentTestAccountsDTO = (AgentTestAccountsDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, agentTestAccountsDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "AgentTestAccountsDTO{" +
            "id=" + getId() +
            ", domain='" + getDomain() + "'" +
            ", organization='" + getOrganization() + "'" +
            "}";
    }
}
