package com.dw.agentapp.service.dto;

import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the {@link com.dw.agentapp.domain.AgentTestAddress} entity.
 */
public class AgentTestAddressDTO implements Serializable {

    private Long id;

    private String city;

    private String country;

    private String line1;

    private String line2;

    private String state;

    private String zip;

    private AgentTestAccountsDTO account;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getLine1() {
        return line1;
    }

    public void setLine1(String line1) {
        this.line1 = line1;
    }

    public String getLine2() {
        return line2;
    }

    public void setLine2(String line2) {
        this.line2 = line2;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getZip() {
        return zip;
    }

    public void setZip(String zip) {
        this.zip = zip;
    }

    public AgentTestAccountsDTO getAccount() {
        return account;
    }

    public void setAccount(AgentTestAccountsDTO account) {
        this.account = account;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof AgentTestAddressDTO)) {
            return false;
        }

        AgentTestAddressDTO agentTestAddressDTO = (AgentTestAddressDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, agentTestAddressDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "AgentTestAddressDTO{" +
            "id=" + getId() +
            ", city='" + getCity() + "'" +
            ", country='" + getCountry() + "'" +
            ", line1='" + getLine1() + "'" +
            ", line2='" + getLine2() + "'" +
            ", state='" + getState() + "'" +
            ", zip='" + getZip() + "'" +
            ", account=" + getAccount() +
            "}";
    }
}
