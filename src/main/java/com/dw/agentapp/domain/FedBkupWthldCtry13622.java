package com.dw.agentapp.domain;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.Objects;

/**
 * A FedBkupWthldCtry13622.
 */
@Entity
@Table(name = "fed_bkup_wthld_ctry_13622")
public class FedBkupWthldCtry13622 implements Serializable {

    private static final long serialVersionUID = 1L;

    @EmbeddedId
    FedBkupWthldCtry13622Id id;

    @Column(name = "fed_bkup_wthld_cd", insertable = false, updatable = false)
    private String fedBkupWthldCd;

    @Column(name = "iso_ctry_cd", insertable = false, updatable = false)
    private String isoCtryCd;

    // dw-needle-entity-add-field - dw will add fields here
    public FedBkupWthldCtry13622Id getId() {
        return id;
    }

    public void setId(FedBkupWthldCtry13622Id id) {
        this.id = id;
    }

    public FedBkupWthldCtry13622 id(FedBkupWthldCtry13622Id id) {
        this.id = id;
        return this;
    }

    public String getFedBkupWthldCd() {
        return this.fedBkupWthldCd;
    }

    public FedBkupWthldCtry13622 fedBkupWthldCd(String fedBkupWthldCd) {
        this.fedBkupWthldCd = fedBkupWthldCd;
        return this;
    }

    public void setFedBkupWthldCd(String fedBkupWthldCd) {
        this.fedBkupWthldCd = fedBkupWthldCd;
    }

    public String getIsoCtryCd() {
        return this.isoCtryCd;
    }

    public FedBkupWthldCtry13622 isoCtryCd(String isoCtryCd) {
        this.isoCtryCd = isoCtryCd;
        return this;
    }

    public void setIsoCtryCd(String isoCtryCd) {
        this.isoCtryCd = isoCtryCd;
    }

    // dw-needle-entity-add-getters-setters - dw will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof FedBkupWthldCtry13622)) {
            return false;
        }
        return id != null && id.equals(((FedBkupWthldCtry13622) o).id);
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return Objects.hashCode(id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "FedBkupWthldCtry13622{" +
            "id=" + getId() +
            ", fedBkupWthldCd='" + getFedBkupWthldCd() + "'" +
            ", isoCtryCd='" + getIsoCtryCd() + "'" +
            "}";
    }
}
