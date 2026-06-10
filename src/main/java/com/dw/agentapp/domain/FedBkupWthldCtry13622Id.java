package com.dw.agentapp.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.util.Objects;

@Embeddable
public class FedBkupWthldCtry13622Id implements java.io.Serializable {

    @Column(name = "fed_bkup_wthld_cd")
    private String fedBkupWthldCd;

    @Column(name = "iso_ctry_cd")
    private String isoCtryCd;

    public FedBkupWthldCtry13622Id() {}

    public FedBkupWthldCtry13622Id(String fedBkupWthldCd, String isoCtryCd) {
        this.fedBkupWthldCd = fedBkupWthldCd;
        this.isoCtryCd = isoCtryCd;
    }

    public String getFedBkupWthldCd() {
        return this.fedBkupWthldCd;
    }

    public void setFedBkupWthldCd(String fedBkupWthldCd) {
        this.fedBkupWthldCd = fedBkupWthldCd;
    }

    public String getIsoCtryCd() {
        return this.isoCtryCd;
    }

    public void setIsoCtryCd(String isoCtryCd) {
        this.isoCtryCd = isoCtryCd;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof FedBkupWthldCtry13622Id)) {
            return false;
        }

        FedBkupWthldCtry13622Id fedBkupWthldCtry13622Id = (FedBkupWthldCtry13622Id) o;
        return (
            Objects.equals(fedBkupWthldCd, fedBkupWthldCtry13622Id.fedBkupWthldCd) &&
            Objects.equals(isoCtryCd, fedBkupWthldCtry13622Id.isoCtryCd)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(fedBkupWthldCd, isoCtryCd);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "FedBkupWthldCtry13622Id{" +
            ", fedBkupWthldCd='" + getFedBkupWthldCd() + "'" +
            ", isoCtryCd='" + getIsoCtryCd() + "'" +
            "}";
    }
}
