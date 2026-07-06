package com.dw.agentapp.service.dto;

import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the {@link com.dw.agentapp.domain.AgentTestUser} entity.
 */
public class AgentTestUserDTO implements Serializable {

    private Long id;

    private String email;

    private String firstname;

    private String lastname;

    private AgentTestAccountDTO account;

    private AgentTestAddressDTO billingAddress;

    private AgentTestAddressDTO shippingAddress;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public AgentTestAccountDTO getAccount() {
        return account;
    }

    public void setAccount(AgentTestAccountDTO account) {
        this.account = account;
    }

    public AgentTestAddressDTO getBillingAddress() {
        return billingAddress;
    }

    public void setBillingAddress(AgentTestAddressDTO billingAddress) {
        this.billingAddress = billingAddress;
    }

    public AgentTestAddressDTO getShippingAddress() {
        return shippingAddress;
    }

    public void setShippingAddress(AgentTestAddressDTO shippingAddress) {
        this.shippingAddress = shippingAddress;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof AgentTestUserDTO)) {
            return false;
        }

        AgentTestUserDTO agentTestUserDTO = (AgentTestUserDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, agentTestUserDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "AgentTestUserDTO{" +
            "id=" + getId() +
            ", email='" + getEmail() + "'" +
            ", firstname='" + getFirstname() + "'" +
            ", lastname='" + getLastname() + "'" +
            ", account=" + getAccount() +
            ", billingAddress=" + getBillingAddress() +
            ", shippingAddress=" + getShippingAddress() +
            "}";
    }
}
