package com.dw.agentapp.service.dto;

import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the {@link com.dw.agentapp.domain.FedBkupWthldCtry13622} entity.
 */
public class FedBkupWthldCtry13622DTO implements Serializable {

    private String fedBkupWthldCd;

    private String isoCtryCd;

    public String getFedBkupWthldCd() {
        return fedBkupWthldCd;
    }

    public void setFedBkupWthldCd(String fedBkupWthldCd) {
        this.fedBkupWthldCd = fedBkupWthldCd;
    }

    public String getIsoCtryCd() {
        return isoCtryCd;
    }

    public void setIsoCtryCd(String isoCtryCd) {
        this.isoCtryCd = isoCtryCd;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof FedBkupWthldCtry13622DTO)) {
            return false;
        }

        FedBkupWthldCtry13622DTO fedBkupWthldCtry13622DTO = (FedBkupWthldCtry13622DTO) o;
        if (this.fedBkupWthldCd == null && this.isoCtryCd == null) {
            return false;
        }
        return (
            Objects.equals(this.fedBkupWthldCd, fedBkupWthldCtry13622DTO.fedBkupWthldCd) &&
            Objects.equals(this.isoCtryCd, fedBkupWthldCtry13622DTO.isoCtryCd)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.fedBkupWthldCd, this.isoCtryCd);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "FedBkupWthldCtry13622DTO{" +
            "fedBkupWthldCd='" + getFedBkupWthldCd() + "'" +
            ", isoCtryCd='" + getIsoCtryCd() + "'" +
            "}";
    }
}
